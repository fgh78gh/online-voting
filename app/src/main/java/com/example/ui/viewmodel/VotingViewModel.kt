package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.local.AppDatabase
import com.example.data.model.BlockchainBlockEntity
import com.example.data.model.CandidateEntity
import com.example.data.model.ElectionEntity
import com.example.data.model.FraudAlertEntity
import com.example.data.model.NotificationItemEntity
import com.example.data.model.VoteReceiptEntity
import com.example.data.model.VoterProfileEntity
import com.example.data.repository.VotingRepository
import com.example.ui.navigation.VotingLanguage
import com.example.ui.navigation.VotingScreen
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class VotingViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: VotingRepository

    init {
        val database = AppDatabase.getDatabase(application, viewModelScope)
        repository = VotingRepository(
            voterDao = database.voterDao(),
            electionDao = database.electionDao(),
            blockchainDao = database.blockchainDao(),
            notificationDao = database.notificationDao()
        )
        // Ensure default initial data populated
        viewModelScope.launch {
            AppDatabase.populateInitialData(database)
        }
    }

    // Navigation Stack
    private val _currentScreen = MutableStateFlow(VotingScreen.SPLASH)
    val currentScreen: StateFlow<VotingScreen> = _currentScreen.asStateFlow()

    private val navigationBackStack = mutableListOf<VotingScreen>()

    // Selected Language
    private val _selectedLanguage = MutableStateFlow(VotingLanguage.ENGLISH)
    val selectedLanguage: StateFlow<VotingLanguage> = _selectedLanguage.asStateFlow()

    // Registration Form Inputs
    val regName = MutableStateFlow("Girish K")
    val regMobile = MutableStateFlow("+91 9876543210")
    val regEmail = MutableStateFlow("girish.k@eci.gov.in")
    val regAadhaar = MutableStateFlow("5482 1928 8921")
    val regEpic = MutableStateFlow("BLR7894210")
    val regDob = MutableStateFlow("15/08/1998")
    val isNriMode = MutableStateFlow(false)
    val regPassport = MutableStateFlow("Z8941029")
    val regCountry = MutableStateFlow("United States")

    // Login Form Inputs
    val loginIdentifier = MutableStateFlow("BLR7894210")
    val loginPassword = MutableStateFlow("••••••••")

    // OTP State
    val otpValues = MutableStateFlow(listOf("4", "7", "9", "2", "1", "5"))
    val otpCountdown = MutableStateFlow(30)
    private var otpTimerJob: Job? = null

    // Biometric & Liveness State
    val isFaceCaptured = MutableStateFlow(false)
    val faceScanProgress = MutableStateFlow(0f)
    val livenessStatusText = MutableStateFlow("Scanning facial features...")
    val isLivenessPassed = MutableStateFlow(false)

    // Identity Verification (5 Checklist Items in Screen 10)
    val idvFaceRecognition = MutableStateFlow(false)
    val idvLivenessDetection = MutableStateFlow(false)
    val idvOtpVerification = MutableStateFlow(false)
    val idvDeviceVerification = MutableStateFlow(false)
    val idvAiFraudCheck = MutableStateFlow(false)

    // Ballot & Candidate Selection
    val selectedCandidate = MutableStateFlow<CandidateEntity?>(null)
    val showConfirmationDialog = MutableStateFlow(false)

    // Blockchain Submission Progress (Screen 13)
    val blockchainStepIndex = MutableStateFlow(0) // 0 to 4
    val isBlockchainSubmitted = MutableStateFlow(false)
    val submissionTxHash = MutableStateFlow("")

    // Success & Receipt
    val latestReceipt = MutableStateFlow<VoteReceiptEntity?>(null)

    // Rural Booth Flow State
    val boothOfficerId = MutableStateFlow("PO-BLR-4209")
    val boothCitizenName = MutableStateFlow("Ramesh Gowda (Age 68)")
    val boothVoterAadhaar = MutableStateFlow("XXXX-XXXX-4102")
    val boothIsAudioAssisted = MutableStateFlow(false)
    val boothHighContrast = MutableStateFlow(false)

    // NRI Flow State
    val nriPassportVerified = MutableStateFlow(false)
    val nriConsulateLocation = MutableStateFlow("Consulate General of India, San Francisco")

    // Data Flows from Repository
    val voterProfile: StateFlow<VoterProfileEntity?> = repository.voterProfile
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    val elections: StateFlow<List<ElectionEntity>> = repository.elections
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val candidates: StateFlow<List<CandidateEntity>> = repository.candidates
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val voteReceipts: StateFlow<List<VoteReceiptEntity>> = repository.voteReceipts
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val blockchainBlocks: StateFlow<List<BlockchainBlockEntity>> = repository.blocks
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val latestBlock: StateFlow<BlockchainBlockEntity?> = repository.latestBlock
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    val notifications: StateFlow<List<NotificationItemEntity>> = repository.notifications
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val fraudAlerts: StateFlow<List<FraudAlertEntity>> = repository.fraudAlerts
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun navigateTo(screen: VotingScreen, addToBackStack: Boolean = true) {
        if (addToBackStack) {
            navigationBackStack.add(_currentScreen.value)
        }
        _currentScreen.value = screen
    }

    fun navigateBack(): Boolean {
        if (navigationBackStack.isNotEmpty()) {
            val previous = navigationBackStack.removeAt(navigationBackStack.size - 1)
            _currentScreen.value = previous
            return true
        }
        return false
    }

    fun selectLanguage(language: VotingLanguage) {
        _selectedLanguage.value = language
    }

    fun startOtpTimer() {
        otpTimerJob?.cancel()
        otpCountdown.value = 30
        otpTimerJob = viewModelScope.launch {
            while (otpCountdown.value > 0) {
                delay(1000)
                otpCountdown.value -= 1
            }
        }
    }

    fun simulateFaceCapture(onComplete: () -> Unit) {
        viewModelScope.launch {
            faceScanProgress.value = 0.2f
            livenessStatusText.value = "Align face in frame..."
            delay(500)
            faceScanProgress.value = 0.5f
            livenessStatusText.value = "Liveness check: Please blink..."
            delay(600)
            faceScanProgress.value = 0.85f
            livenessStatusText.value = "3D depth map & Anti-spoof check passed..."
            delay(500)
            faceScanProgress.value = 1.0f
            livenessStatusText.value = "Face biometric verified!"
            isFaceCaptured.value = true
            isLivenessPassed.value = true
            delay(300)
            onComplete()
        }
    }

    fun performIdentityVerificationSteps(onComplete: () -> Unit) {
        viewModelScope.launch {
            idvFaceRecognition.value = false
            idvLivenessDetection.value = false
            idvOtpVerification.value = false
            idvDeviceVerification.value = false
            idvAiFraudCheck.value = false

            delay(400)
            idvFaceRecognition.value = true
            delay(400)
            idvLivenessDetection.value = true
            delay(400)
            idvOtpVerification.value = true
            delay(400)
            idvDeviceVerification.value = true
            delay(400)
            idvAiFraudCheck.value = true
            delay(300)
            onComplete()
        }
    }

    fun registerAccount() {
        viewModelScope.launch {
            repository.registerVoter(
                name = regName.value,
                phone = regMobile.value,
                email = regEmail.value,
                aadhaar = regAadhaar.value,
                epic = regEpic.value,
                dob = regDob.value,
                isNri = isNriMode.value,
                passport = regPassport.value,
                country = regCountry.value
            )
            navigateTo(VotingScreen.DASHBOARD)
        }
    }

    fun submitVote(votingChannel: String = "MOBILE_APP") {
        val candidate = selectedCandidate.value ?: return
        viewModelScope.launch {
            navigateTo(VotingScreen.BLOCKCHAIN_SUBMISSION, addToBackStack = false)
            blockchainStepIndex.value = 0

            // 1. Encrypting Vote
            delay(700)
            blockchainStepIndex.value = 1

            // 2. Creating Digital Signature
            delay(700)
            blockchainStepIndex.value = 2

            // 3. Submitting to Blockchain
            delay(800)
            blockchainStepIndex.value = 3

            // 4. Verification & Consensus
            delay(800)
            blockchainStepIndex.value = 4

            // 5. Completed
            val voter = voterProfile.value?.name ?: "Girish K"
            val receipt = repository.submitVoteToBlockchain(
                candidateId = candidate.id,
                candidateName = candidate.name,
                partyName = candidate.party,
                voterName = voter,
                votingChannel = votingChannel
            )
            latestReceipt.value = receipt
            submissionTxHash.value = receipt.txHash
            isBlockchainSubmitted.value = true
            delay(500)
            navigateTo(VotingScreen.VOTE_SUCCESS, addToBackStack = false)
        }
    }

    fun resetVoteState() {
        selectedCandidate.value = null
        showConfirmationDialog.value = false
        blockchainStepIndex.value = 0
        isBlockchainSubmitted.value = false
    }

    fun markNotificationRead(id: Int) {
        viewModelScope.launch {
            repository.markNotificationAsRead(id)
        }
    }
}
