package com.example.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "voter_profile")
data class VoterProfileEntity(
    @PrimaryKey val id: String = "voter_default",
    val name: String = "Girish K",
    val phone: String = "+91 9876543210",
    val email: String = "girish.k@example.com",
    val aadhaarMasked: String = "XXXX-XXXX-8921",
    val epicNumber: String = "BLR7894210",
    val dob: String = "15/08/1998",
    val constituency: String = "Bangalore South (AC-170)",
    val state: String = "Karnataka",
    val isNri: Boolean = false,
    val passportNumber: String = "",
    val countryOfResidence: String = "India",
    val faceHash: String = "a8f3b9c7d4e210567f89acbd",
    val isRegistered: Boolean = true,
    val hasVotedGeneral2025: Boolean = false
)

@Entity(tableName = "elections")
data class ElectionEntity(
    @PrimaryKey val id: String,
    val title: String,
    val date: String,
    val votingTime: String,
    val constituency: String,
    val totalCandidates: Int,
    val status: String, // "UPCOMING", "ACTIVE", "COMPLETED"
    val description: String,
    val isGeneralElection: Boolean = true
)

@Entity(tableName = "candidates")
data class CandidateEntity(
    @PrimaryKey val id: String,
    val electionId: String,
    val name: String,
    val party: String,
    val symbolEmoji: String,
    val symbolDescription: String,
    val education: String,
    val voteCount: Int = 0
)

@Entity(tableName = "vote_receipts")
data class VoteReceiptEntity(
    @PrimaryKey val receiptId: String, // e.g. VOTE7F3A9K2L
    val electionId: String,
    val electionTitle: String,
    val constituency: String,
    val candidateName: String,
    val partyName: String,
    val voterName: String,
    val blockNumber: Long,
    val txHash: String,
    val blockHash: String,
    val timestamp: String,
    val merkleRoot: String,
    val isVerified: Boolean = true,
    val votingChannel: String = "MOBILE_APP" // "MOBILE_APP", "OVERSEAS_NRI", "RURAL_BOOTH"
)

@Entity(tableName = "blockchain_blocks")
data class BlockchainBlockEntity(
    @PrimaryKey val blockNumber: Long,
    val previousHash: String,
    val blockHash: String,
    val merkleRoot: String,
    val timestamp: String,
    val txCount: Int,
    val validatorNode: String,
    val consensusAlgorithm: String = "Hyperledger PBFT"
)

@Entity(tableName = "notifications")
data class NotificationItemEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val message: String,
    val date: String,
    val category: String, // "ELECTION", "SECURITY", "REMINDER", "BLOCKCHAIN"
    val isRead: Boolean = false
)

@Entity(tableName = "fraud_alerts")
data class FraudAlertEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val timestamp: String,
    val alertType: String,
    val description: String,
    val severity: String, // "LOW", "MEDIUM", "HIGH", "CRITICAL"
    val status: String = "PREVENTED"
)
