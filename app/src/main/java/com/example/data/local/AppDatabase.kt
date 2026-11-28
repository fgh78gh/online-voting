package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import com.example.data.model.BlockchainBlockEntity
import com.example.data.model.CandidateEntity
import com.example.data.model.ElectionEntity
import com.example.data.model.FraudAlertEntity
import com.example.data.model.NotificationItemEntity
import com.example.data.model.VoteReceiptEntity
import com.example.data.model.VoterProfileEntity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(
    entities = [
        VoterProfileEntity::class,
        ElectionEntity::class,
        CandidateEntity::class,
        VoteReceiptEntity::class,
        BlockchainBlockEntity::class,
        NotificationItemEntity::class,
        FraudAlertEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun voterDao(): VoterDao
    abstract fun electionDao(): ElectionDao
    abstract fun blockchainDao(): BlockchainDao
    abstract fun notificationDao(): NotificationDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context, scope: CoroutineScope): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "secure_vote_database"
                )
                    .addCallback(DatabaseCallback(scope))
                    .fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }

        private class DatabaseCallback(
            private val scope: CoroutineScope
        ) : RoomDatabase.Callback() {
            override fun onCreate(db: SupportSQLiteDatabase) {
                super.onCreate(db)
                INSTANCE?.let { database ->
                    scope.launch(Dispatchers.IO) {
                        populateInitialData(database)
                    }
                }
            }
        }

        suspend fun populateInitialData(database: AppDatabase) {
            val voterDao = database.voterDao()
            val electionDao = database.electionDao()
            val blockchainDao = database.blockchainDao()
            val notificationDao = database.notificationDao()

            // Default profile (matching screenshot name "Girish")
            voterDao.insertOrUpdateProfile(
                VoterProfileEntity(
                    id = "voter_default",
                    name = "Girish K",
                    phone = "+91 9876543210",
                    email = "girish.k@eci.gov.in",
                    aadhaarMasked = "XXXX-XXXX-8921",
                    epicNumber = "BLR7894210",
                    dob = "15/08/1998",
                    constituency = "Bangalore South",
                    state = "Karnataka",
                    isNri = false,
                    passportNumber = "",
                    hasVotedGeneral2025 = false
                )
            )

            // Elections
            electionDao.insertElections(
                listOf(
                    ElectionEntity(
                        id = "ELEC-2025-GEN",
                        title = "General Election 2025",
                        date = "25 May 2025",
                        votingTime = "7:00 AM – 6:00 PM",
                        constituency = "Bangalore South",
                        totalCandidates = 5,
                        status = "ACTIVE",
                        description = "18th Lok Sabha General Parliamentary Election. End-to-end encrypted with zero-knowledge proof ballots."
                    ),
                    ElectionEntity(
                        id = "ELEC-2023-STATE",
                        title = "State Assembly Election 2023",
                        date = "10 May 2023",
                        votingTime = "7:00 AM – 6:00 PM",
                        constituency = "Bangalore South",
                        totalCandidates = 8,
                        status = "COMPLETED",
                        description = "Karnataka Legislative Assembly Election 2023."
                    ),
                    ElectionEntity(
                        id = "ELEC-2021-LOCAL",
                        title = "Local Municipal Election 2021",
                        date = "12 Dec 2021",
                        votingTime = "8:00 AM – 5:00 PM",
                        constituency = "Bangalore South",
                        totalCandidates = 6,
                        status = "COMPLETED",
                        description = "BBMP Ward 170 Civic Body Election."
                    )
                )
            )

            // Candidates
            electionDao.insertCandidates(
                listOf(
                    CandidateEntity(
                        id = "CAND-01",
                        electionId = "ELEC-2025-GEN",
                        name = "Rajesh Sharma",
                        party = "Candidate A (National Democratic Alliance)",
                        symbolEmoji = "🪷",
                        symbolDescription = "Lotus Symbol",
                        education = "M.Tech, Public Policy",
                        voteCount = 4210
                    ),
                    CandidateEntity(
                        id = "CAND-02",
                        electionId = "ELEC-2025-GEN",
                        name = "Priya Nair",
                        party = "Candidate B (United Progressive Alliance)",
                        symbolEmoji = "✋",
                        symbolDescription = "Hand Symbol",
                        education = "LL.M, Constitutional Law",
                        voteCount = 3890
                    ),
                    CandidateEntity(
                        id = "CAND-03",
                        electionId = "ELEC-2025-GEN",
                        name = "Arjun Gowda",
                        party = "Candidate C (Janata Dal Secular)",
                        symbolEmoji = "🌾",
                        symbolDescription = "Paddy Straw & Farmer",
                        education = "B.Sc Agriculture",
                        voteCount = 1240
                    ),
                    CandidateEntity(
                        id = "CAND-04",
                        electionId = "ELEC-2025-GEN",
                        name = "Dr. Vikram Roy",
                        party = "Candidate D (Aam Aadmi Front)",
                        symbolEmoji = "🧹",
                        symbolDescription = "Broom Symbol",
                        education = "Ph.D, Economics",
                        voteCount = 980
                    ),
                    CandidateEntity(
                        id = "CAND-NOTA",
                        electionId = "ELEC-2025-GEN",
                        name = "None of the Above",
                        party = "NOTA",
                        symbolEmoji = "🚫",
                        symbolDescription = "NOTA Symbol",
                        education = "Electoral Option",
                        voteCount = 312
                    )
                )
            )

            // Past receipts for election history
            electionDao.insertReceipt(
                VoteReceiptEntity(
                    receiptId = "VOTE2023ST8K1",
                    electionId = "ELEC-2023-STATE",
                    electionTitle = "State Election 2023",
                    constituency = "Bangalore South",
                    candidateName = "Encrypted Ballot (ZKP)",
                    partyName = "Verified Vote Record",
                    voterName = "Girish K",
                    blockNumber = 18450,
                    txHash = "0x4b78912c3f81e90a562df90123cbba45",
                    blockHash = "0x892a4bc102938475f6e7d8c9b0a1f2e3",
                    timestamp = "10 May 2023, 11:15 AM",
                    merkleRoot = "0x39a0c1f2e3b4a5d6c7e8f9a0b1c2d3e4",
                    isVerified = true,
                    votingChannel = "MOBILE_APP"
                )
            )
            electionDao.insertReceipt(
                VoteReceiptEntity(
                    receiptId = "VOTE2021LC4P9",
                    electionId = "ELEC-2021-LOCAL",
                    electionTitle = "Local Election 2021",
                    constituency = "Bangalore South",
                    candidateName = "Encrypted Ballot (ZKP)",
                    partyName = "Verified Vote Record",
                    voterName = "Girish K",
                    blockNumber = 12890,
                    txHash = "0x78901234abcd5678ef90123456789abc",
                    blockHash = "0x1234567890abcdef1234567890abcdef",
                    timestamp = "12 Dec 2021, 02:40 PM",
                    merkleRoot = "0xfeedbeefc001cafe1234567890abcdef",
                    isVerified = true,
                    votingChannel = "RURAL_BOOTH"
                )
            )

            // Blockchain blocks
            blockchainDao.insertBlocks(
                listOf(
                    BlockchainBlockEntity(
                        blockNumber = 24892,
                        previousHash = "0x8e1a7b4f5c2d9e0a3b6f8c1d4e7a0b3c",
                        blockHash = "0x1a9c3e5f7b8d0a2c4e6f8b0d2e4a6c8e",
                        merkleRoot = "0x7c4e9a1b3d5f8e0a2c4b6d8f0a2c4e6f",
                        timestamp = "05 Oct 2026, 10:45:12 AM",
                        txCount = 142,
                        validatorNode = "ECI-Node-Delhi-01",
                        consensusAlgorithm = "Hyperledger PBFT"
                    ),
                    BlockchainBlockEntity(
                        blockNumber = 24891,
                        previousHash = "0x3d5f8e0a2c4b6d8f0a2c4e6f8b0d2e4a",
                        blockHash = "0x8e1a7b4f5c2d9e0a3b6f8c1d4e7a0b3c",
                        merkleRoot = "0x4e6f8b0d2e4a6c8e1a9c3e5f7b8d0a2c",
                        timestamp = "05 Oct 2026, 10:40:08 AM",
                        txCount = 188,
                        validatorNode = "IIT-Madras-Auditor-Node",
                        consensusAlgorithm = "Hyperledger PBFT"
                    ),
                    BlockchainBlockEntity(
                        blockNumber = 24890,
                        previousHash = "0x0a2c4e6f8b0d2e4a6c8e1a9c3e5f7b8d",
                        blockHash = "0x3d5f8e0a2c4b6d8f0a2c4e6f8b0d2e4a",
                        merkleRoot = "0x1a9c3e5f7b8d0a2c4e6f8b0d2e4a6c8e",
                        timestamp = "05 Oct 2026, 10:35:00 AM",
                        txCount = 205,
                        validatorNode = "NIC-Gov-Node-Bangalore",
                        consensusAlgorithm = "Hyperledger PBFT"
                    )
                )
            )

            // Notifications
            notificationDao.insertNotifications(
                listOf(
                    NotificationItemEntity(
                        title = "Election Date Announced",
                        message = "Election Commission of India has officially announced General Election 2025 on 25 May 2025.",
                        date = "10 May 2025",
                        category = "ELECTION",
                        isRead = true
                    ),
                    NotificationItemEntity(
                        title = "Your Constituency Updated",
                        message = "Your voter record is mapped to Bangalore South (AC-170). Booth details and digital credentials refreshed.",
                        date = "05 May 2025",
                        category = "SECURITY",
                        isRead = true
                    ),
                    NotificationItemEntity(
                        title = "Voting Reminder",
                        message = "Voting portal opens at 7:00 AM IST. Ensure your Face ID biometric verification is prepared.",
                        date = "24 May 2025",
                        category = "REMINDER",
                        isRead = false
                    ),
                    NotificationItemEntity(
                        title = "New Candidate Added",
                        message = "Affidavits and candidate profiles for Bangalore South constituency are finalized on the public ledger.",
                        date = "20 May 2025",
                        category = "ELECTION",
                        isRead = false
                    ),
                    NotificationItemEntity(
                        title = "Hyperledger Consensus Audited",
                        message = "Independent cryptography audit report by academic consortium verified 0% tampering across 24,890 blocks.",
                        date = "22 May 2025",
                        category = "BLOCKCHAIN",
                        isRead = false
                    )
                )
            )

            // AI Fraud alerts for Admin & Security view
            blockchainDao.insertFraudAlert(
                FraudAlertEntity(
                    timestamp = "05 Oct 2026, 09:22 AM",
                    alertType = "Biometric Spoof Attempt",
                    description = "2D screen photo playback detected on device #IN-9082. Liveness depth test failed.",
                    severity = "HIGH",
                    status = "PREVENTED"
                )
            )
            blockchainDao.insertFraudAlert(
                FraudAlertEntity(
                    timestamp = "05 Oct 2026, 08:45 AM",
                    alertType = "Duplicate Aadhaar Sybil Flag",
                    description = "Simultaneous OTP request from conflicting IP addresses (Mumbai / Toronto). Secondary IP geoblocked.",
                    severity = "CRITICAL",
                    status = "PREVENTED"
                )
            )
        }
    }
}
