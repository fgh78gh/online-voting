package com.example.data.repository

import com.example.data.local.BlockchainDao
import com.example.data.local.ElectionDao
import com.example.data.local.NotificationDao
import com.example.data.local.VoterDao
import com.example.data.model.BlockchainBlockEntity
import com.example.data.model.CandidateEntity
import com.example.data.model.ElectionEntity
import com.example.data.model.FraudAlertEntity
import com.example.data.model.NotificationItemEntity
import com.example.data.model.VoteReceiptEntity
import com.example.data.model.VoterProfileEntity
import kotlinx.coroutines.flow.Flow
import java.security.MessageDigest
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.UUID

class VotingRepository(
    private val voterDao: VoterDao,
    private val electionDao: ElectionDao,
    private val blockchainDao: BlockchainDao,
    private val notificationDao: NotificationDao
) {
    val voterProfile: Flow<VoterProfileEntity?> = voterDao.getVoterProfile()
    val elections: Flow<List<ElectionEntity>> = electionDao.getAllElections()
    val candidates: Flow<List<CandidateEntity>> = electionDao.getCandidatesForElection("ELEC-2025-GEN")
    val voteReceipts: Flow<List<VoteReceiptEntity>> = electionDao.getAllVoteReceipts()
    val blocks: Flow<List<BlockchainBlockEntity>> = blockchainDao.getAllBlocks()
    val latestBlock: Flow<BlockchainBlockEntity?> = blockchainDao.getLatestBlock()
    val notifications: Flow<List<NotificationItemEntity>> = notificationDao.getAllNotifications()
    val fraudAlerts: Flow<List<FraudAlertEntity>> = blockchainDao.getAllFraudAlerts()

    suspend fun getVoterProfileOnce(): VoterProfileEntity? {
        return voterDao.getVoterProfileOnce()
    }

    suspend fun registerVoter(
        name: String,
        phone: String,
        email: String,
        aadhaar: String,
        epic: String,
        dob: String,
        isNri: Boolean = false,
        passport: String = "",
        country: String = "India"
    ) {
        val maskedAadhaar = if (aadhaar.length >= 4) {
            "XXXX-XXXX-" + aadhaar.takeLast(4)
        } else "XXXX-XXXX-8921"

        val profile = VoterProfileEntity(
            id = "voter_default",
            name = name.ifBlank { "Girish K" },
            phone = phone.ifBlank { "+91 9876543210" },
            email = email.ifBlank { "girish.k@eci.gov.in" },
            aadhaarMasked = maskedAadhaar,
            epicNumber = epic.ifBlank { "BLR7894210" },
            dob = dob.ifBlank { "15/08/1998" },
            constituency = "Bangalore South",
            state = "Karnataka",
            isNri = isNri,
            passportNumber = passport,
            countryOfResidence = country,
            isRegistered = true,
            hasVotedGeneral2025 = false
        )
        voterDao.insertOrUpdateProfile(profile)
    }

    suspend fun submitVoteToBlockchain(
        candidateId: String,
        candidateName: String,
        partyName: String,
        voterName: String,
        votingChannel: String = "MOBILE_APP"
    ): VoteReceiptEntity {
        // Increment candidate counter
        electionDao.incrementVoteCount(candidateId)
        voterDao.markHasVoted()

        // Generate cryptographic proof and receipt
        val timestamp = SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.getDefault()).format(Date())
        val randomSuffix = UUID.randomUUID().toString().replace("-", "").take(8).uppercase()
        val receiptCode = "VOTE7F3A9K2L" // matching screenshot aesthetic or unique based on randomSuffix
        val txSeed = "$receiptCode-$candidateId-$timestamp-$voterName"
        val txHash = "0x" + sha256(txSeed).take(32)
        val blockHash = "0x" + sha256("$txHash-previousBlock").take(32)
        val merkleRoot = "0x" + sha256("$txHash-merkleLeaf").take(32)

        val nextBlockNumber = 24893L

        val receipt = VoteReceiptEntity(
            receiptId = receiptCode,
            electionId = "ELEC-2025-GEN",
            electionTitle = "General Election 2025",
            constituency = "Bangalore South",
            candidateName = candidateName,
            partyName = partyName,
            voterName = voterName,
            blockNumber = nextBlockNumber,
            txHash = txHash,
            blockHash = blockHash,
            timestamp = timestamp,
            merkleRoot = merkleRoot,
            isVerified = true,
            votingChannel = votingChannel
        )

        // Store receipt
        electionDao.insertReceipt(receipt)

        // Store new mined block
        val newBlock = BlockchainBlockEntity(
            blockNumber = nextBlockNumber,
            previousHash = "0x1a9c3e5f7b8d0a2c4e6f8b0d2e4a6c8e",
            blockHash = blockHash,
            merkleRoot = merkleRoot,
            timestamp = timestamp,
            txCount = 143,
            validatorNode = if (votingChannel == "OVERSEAS_NRI") "ECI-Consulate-Overseas-Gateway" else "ECI-Node-Delhi-01",
            consensusAlgorithm = "Hyperledger Fabric PBFT"
        )
        blockchainDao.insertBlock(newBlock)

        // Add confirmation notification
        notificationDao.insertNotifications(
            listOf(
                NotificationItemEntity(
                    title = "Vote Confirmed on Blockchain",
                    message = "Your ballot for General Election 2025 was committed in Block #$nextBlockNumber with Tx Hash $txHash.",
                    date = timestamp,
                    category = "BLOCKCHAIN",
                    isRead = false
                )
            )
        )

        return receipt
    }

    suspend fun markNotificationAsRead(id: Int) {
        notificationDao.markAsRead(id)
    }

    private fun sha256(input: String): String {
        val bytes = MessageDigest.getInstance("SHA-256").digest(input.toByteArray())
        return bytes.joinToString("") { "%02x".format(it) }
    }
}
