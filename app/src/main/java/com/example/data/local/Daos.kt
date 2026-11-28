package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.data.model.BlockchainBlockEntity
import com.example.data.model.CandidateEntity
import com.example.data.model.ElectionEntity
import com.example.data.model.FraudAlertEntity
import com.example.data.model.NotificationItemEntity
import com.example.data.model.VoteReceiptEntity
import com.example.data.model.VoterProfileEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface VoterDao {
    @Query("SELECT * FROM voter_profile WHERE id = :id LIMIT 1")
    fun getVoterProfile(id: String = "voter_default"): Flow<VoterProfileEntity?>

    @Query("SELECT * FROM voter_profile WHERE id = :id LIMIT 1")
    suspend fun getVoterProfileOnce(id: String = "voter_default"): VoterProfileEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertOrUpdateProfile(profile: VoterProfileEntity)

    @Query("UPDATE voter_profile SET hasVotedGeneral2025 = 1 WHERE id = :id")
    suspend fun markHasVoted(id: String = "voter_default")
}

@Dao
interface ElectionDao {
    @Query("SELECT * FROM elections ORDER BY id ASC")
    fun getAllElections(): Flow<List<ElectionEntity>>

    @Query("SELECT * FROM candidates WHERE electionId = :electionId")
    fun getCandidatesForElection(electionId: String): Flow<List<CandidateEntity>>

    @Query("SELECT * FROM candidates WHERE id = :candidateId LIMIT 1")
    suspend fun getCandidateById(candidateId: String): CandidateEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertElections(elections: List<ElectionEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCandidates(candidates: List<CandidateEntity>)

    @Query("UPDATE candidates SET voteCount = voteCount + 1 WHERE id = :candidateId")
    suspend fun incrementVoteCount(candidateId: String)

    @Query("SELECT * FROM vote_receipts ORDER BY timestamp DESC")
    fun getAllVoteReceipts(): Flow<List<VoteReceiptEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertReceipt(receipt: VoteReceiptEntity)
}

@Dao
interface BlockchainDao {
    @Query("SELECT * FROM blockchain_blocks ORDER BY blockNumber DESC")
    fun getAllBlocks(): Flow<List<BlockchainBlockEntity>>

    @Query("SELECT * FROM blockchain_blocks ORDER BY blockNumber DESC LIMIT 1")
    fun getLatestBlock(): Flow<BlockchainBlockEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBlock(block: BlockchainBlockEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBlocks(blocks: List<BlockchainBlockEntity>)

    @Query("SELECT * FROM fraud_alerts ORDER BY id DESC")
    fun getAllFraudAlerts(): Flow<List<FraudAlertEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFraudAlert(alert: FraudAlertEntity)
}

@Dao
interface NotificationDao {
    @Query("SELECT * FROM notifications ORDER BY id DESC")
    fun getAllNotifications(): Flow<List<NotificationItemEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertNotifications(items: List<NotificationItemEntity>)

    @Query("UPDATE notifications SET isRead = 1 WHERE id = :id")
    suspend fun markAsRead(id: Int)
}
