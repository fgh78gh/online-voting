package com.example.ui.screens

import android.widget.Toast
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.ExitToApp
import androidx.compose.material.icons.filled.HowToVote
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.RadioButtonChecked
import androidx.compose.material.icons.filled.RadioButtonUnchecked
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.CandidateEntity
import com.example.ui.components.VotingTopAppBar
import com.example.ui.navigation.VotingScreen
import com.example.ui.theme.BlockchainGold
import com.example.ui.theme.NavyPrimary
import com.example.ui.theme.NodeActiveGreen
import com.example.ui.theme.SaffronAccent
import com.example.ui.theme.TirangaGreen
import com.example.ui.viewmodel.VotingViewModel

/**
 * 9. ELECTION INFORMATION SCREEN
 */
@Composable
fun ElectionInfoScreen(
    viewModel: VotingViewModel,
    onProceed: () -> Unit,
    onBack: () -> Unit
) {
    val voterProfile by viewModel.voterProfile.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .statusBarsPadding()
            .navigationBarsPadding()
            .testTag("election_info_screen")
    ) {
        VotingTopAppBar(
            title = "Election Information",
            subtitle = "General Election 2025",
            showBackButton = true,
            onBackClick = onBack
        )

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(20.dp)
        ) {
            // General Election 2025 Card
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Text(
                        text = "General Election 2025",
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontWeight = FontWeight.Bold,
                            color = NavyPrimary
                        )
                    )
                    Text(
                        text = "18th Lok Sabha Parliamentary Elections",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    InfoRowItem(label = "Election Date", value = "25 May 2025")
                    InfoRowItem(label = "Voting Time", value = "7:00 AM – 6:00 PM IST")
                    InfoRowItem(label = "Your Constituency", value = voterProfile?.constituency ?: "Bangalore South")
                    InfoRowItem(label = "Total Candidates", value = "5 (4 Parties + NOTA)")
                    InfoRowItem(label = "Voting Method", value = "Secure Blockchain (zk-SNARK)")
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Security & Voter Privacy Guarantee
            Text(
                text = "VOTER PRIVACY & SECURITY PROTOCOL",
                style = MaterialTheme.typography.labelSmall.copy(
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.sp,
                    color = SaffronAccent
                )
            )

            Spacer(modifier = Modifier.height(10.dp))

            SecurityBulletCard(
                title = "Zero-Knowledge Ballot Privacy",
                description = "Neither the government, election officers, nor validator nodes can link your identity to your chosen candidate."
            )
            Spacer(modifier = Modifier.height(8.dp))
            SecurityBulletCard(
                title = "Double-Voting Prevention",
                description = "Cryptographic nullifiers in the smart contract ensure each Aadhaar / EPIC voter can submit exactly one ballot."
            )
            Spacer(modifier = Modifier.height(8.dp))
            SecurityBulletCard(
                title = "End-to-End Verifiability (E2E-V)",
                description = "You receive an immutable cryptographic receipt and transaction hash to verify your vote was counted correctly."
            )

            if (voterProfile?.hasVotedGeneral2025 == true) {
                Spacer(modifier = Modifier.height(16.dp))
                Card(
                    colors = CardDefaults.cardColors(containerColor = NodeActiveGreen.copy(alpha = 0.15f)),
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Default.CheckCircle, contentDescription = null, tint = NodeActiveGreen)
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(
                            text = "You have already cast your vote for this election. You can still test the demo flow or view past receipts.",
                            style = MaterialTheme.typography.bodySmall,
                            color = TirangaGreen
                        )
                    }
                }
            }
        }

        // Proceed Button
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp)
        ) {
            Button(
                onClick = onProceed,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
                    .testTag("election_info_proceed_button"),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = NavyPrimary)
            ) {
                Text(
                    text = "Proceed to Vote →",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = Color.White
                )
            }
        }
    }
}

/**
 * 10. IDENTITY VERIFICATION SCREEN (AI Liveness & Fraud Check)
 */
@Composable
fun IdentityVerificationScreen(
    viewModel: VotingViewModel,
    onVerifiedContinue: () -> Unit,
    onBack: () -> Unit
) {
    val faceOk by viewModel.idvFaceRecognition.collectAsState()
    val livenessOk by viewModel.idvLivenessDetection.collectAsState()
    val otpOk by viewModel.idvOtpVerification.collectAsState()
    val deviceOk by viewModel.idvDeviceVerification.collectAsState()
    val fraudCheckOk by viewModel.idvAiFraudCheck.collectAsState()

    val allDone = faceOk && livenessOk && otpOk && deviceOk && fraudCheckOk

    LaunchedEffect(Unit) {
        viewModel.performIdentityVerificationSteps {}
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .statusBarsPadding()
            .navigationBarsPadding()
            .testTag("identity_verification_screen")
    ) {
        VotingTopAppBar(
            title = "Identity Verification",
            subtitle = "Step 10: Multi-Factor AI & Security Check",
            showBackButton = true,
            onBackClick = onBack
        )

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Verifying Digital Identity",
                style = MaterialTheme.typography.titleLarge.copy(
                    fontWeight = FontWeight.Bold,
                    color = NavyPrimary
                )
            )
            Text(
                text = "Running pre-ballot biometric, cryptographic, and device authenticity checks",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(24.dp))

            // 5 verification steps as in screenshot
            VerificationChecklistCard(
                title = "Face Recognition",
                subtitle = "Biometric vector matched with Aadhaar/EPIC master record",
                isCompleted = faceOk,
                testTag = "idv_step_face"
            )

            Spacer(modifier = Modifier.height(10.dp))

            VerificationChecklistCard(
                title = "Liveness Detection",
                subtitle = "Passive 3D depth and blink test passed (99.8%)",
                isCompleted = livenessOk,
                testTag = "idv_step_liveness"
            )

            Spacer(modifier = Modifier.height(10.dp))

            VerificationChecklistCard(
                title = "OTP Verification",
                subtitle = "Authorized registered mobile session token validated",
                isCompleted = otpOk,
                testTag = "idv_step_otp"
            )

            Spacer(modifier = Modifier.height(10.dp))

            VerificationChecklistCard(
                title = "Device Verification",
                subtitle = "Hardware Keystore & Geo-Fencing (Bangalore AC-170)",
                isCompleted = deviceOk,
                testTag = "idv_step_device"
            )

            Spacer(modifier = Modifier.height(10.dp))

            VerificationChecklistCard(
                title = "AI Fraud Check",
                subtitle = "Sybil resistance, deepfake filter, and anti-proxy check cleared",
                isCompleted = fraudCheckOk,
                testTag = "idv_step_ai_fraud"
            )

            Spacer(modifier = Modifier.height(20.dp))

            AnimatedVisibility(visible = allDone) {
                Card(
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = NodeActiveGreen.copy(alpha = 0.15f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.CheckCircle,
                            contentDescription = null,
                            tint = NodeActiveGreen,
                            modifier = Modifier.size(24.dp)
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(
                            text = "You are verified successfully",
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = TirangaGreen
                            )
                        )
                    }
                }
            }
        }

        Box(modifier = Modifier.padding(20.dp)) {
            Button(
                onClick = onVerifiedContinue,
                enabled = allDone,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
                    .testTag("idv_continue_button"),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = NavyPrimary)
            ) {
                Text(
                    text = "Continue to Ballot",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = Color.White
                )
            }
        }
    }
}

/**
 * 11 & 12. VOTING PAGE & CONFIRMATION
 */
@Composable
fun VotingScreen(
    viewModel: VotingViewModel,
    onBack: () -> Unit
) {
    val candidates by viewModel.candidates.collectAsState()
    val selectedCandidate by viewModel.selectedCandidate.collectAsState()
    val showConfirmDialog by viewModel.showConfirmationDialog.collectAsState()
    val isNri by viewModel.isNriMode.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .statusBarsPadding()
            .navigationBarsPadding()
            .testTag("voting_screen")
    ) {
        VotingTopAppBar(
            title = "Digital Ballot Paper",
            subtitle = "Select Your Candidate",
            showBackButton = true,
            onBackClick = onBack
        )

        Column(
            modifier = Modifier
                .weight(1f)
                .padding(horizontal = 20.dp)
        ) {
            Spacer(modifier = Modifier.height(12.dp))

            // Ballot Header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(8.dp))
                    .background(NavyPrimary.copy(alpha = 0.08f))
                    .padding(horizontal = 12.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Bangalore South (AC-170)",
                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                    color = NavyPrimary
                )
                Text(
                    text = "Lok Sabha 2025",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Spacer(modifier = Modifier.height(14.dp))

            Text(
                text = "Select Your Candidate",
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.onBackground
            )
            Text(
                text = "Choose one option below. Your vote will be cryptographically sealed.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(14.dp))

            LazyColumn(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(candidates) { candidate ->
                    val isSelected = selectedCandidate?.id == candidate.id
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .clickable {
                                viewModel.selectedCandidate.value = candidate
                            }
                            .testTag("candidate_card_${candidate.id}"),
                        colors = CardDefaults.cardColors(
                            containerColor = if (isSelected) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surface
                        ),
                        border = if (isSelected) {
                            androidx.compose.foundation.BorderStroke(2.dp, NavyPrimary)
                        } else {
                            androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.4f))
                        },
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.weight(1f)
                            ) {
                                // Candidate / Party Symbol Box
                                Box(
                                    modifier = Modifier
                                        .size(48.dp)
                                        .clip(RoundedCornerShape(8.dp))
                                        .background(MaterialTheme.colorScheme.surfaceVariant),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(text = candidate.symbolEmoji, fontSize = 26.sp)
                                }

                                Spacer(modifier = Modifier.width(14.dp))

                                Column {
                                    Text(
                                        text = candidate.name,
                                        style = MaterialTheme.typography.titleMedium.copy(
                                            fontWeight = FontWeight.Bold
                                        ),
                                        color = if (isSelected) NavyPrimary else MaterialTheme.colorScheme.onSurface
                                    )
                                    Text(
                                        text = candidate.party,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                    Text(
                                        text = "Symbol: ${candidate.symbolDescription}",
                                        style = MaterialTheme.typography.labelSmall.copy(fontSize = 11.sp),
                                        color = if (isSelected) NavyPrimary else SaffronAccent
                                    )
                                }
                            }

                            RadioButton(
                                selected = isSelected,
                                onClick = { viewModel.selectedCandidate.value = candidate },
                                colors = RadioButtonDefaults.colors(selectedColor = NavyPrimary),
                                modifier = Modifier.testTag("candidate_radio_${candidate.id}")
                            )
                        }
                    }
                }
            }
        }

        // Bottom Vote Action Button
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp)
        ) {
            Button(
                onClick = { viewModel.showConfirmationDialog.value = true },
                enabled = selectedCandidate != null,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
                    .testTag("cast_vote_button"),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = SaffronAccent)
            ) {
                Icon(Icons.Default.HowToVote, contentDescription = null, tint = Color.White)
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Cast My Vote",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = Color.White
                )
            }
        }
    }

    // 12. VOTE CONFIRMATION DIALOG (as in diagram)
    if (showConfirmDialog && selectedCandidate != null) {
        val candidate = selectedCandidate!!
        AlertDialog(
            onDismissRequest = { viewModel.showConfirmationDialog.value = false },
            icon = {
                Box(
                    modifier = Modifier
                        .size(60.dp)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.primaryContainer),
                    contentAlignment = Alignment.Center
                ) {
                    Text(text = "🗳️", fontSize = 28.sp)
                }
            },
            title = {
                Text(
                    text = "Vote Confirmation",
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                    color = NavyPrimary,
                    textAlign = TextAlign.Center
                )
            },
            text = {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "You have selected:",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "${candidate.name}\n${candidate.party}",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                        textAlign = TextAlign.Center,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "Are you sure you want to vote? This action is irrevocable and will be committed to the decentralized blockchain ledger.",
                        style = MaterialTheme.typography.bodySmall,
                        textAlign = TextAlign.Center,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        viewModel.showConfirmationDialog.value = false
                        viewModel.submitVote(if (isNri) "OVERSEAS_NRI" else "MOBILE_APP")
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = TirangaGreen),
                    modifier = Modifier.testTag("confirm_vote_yes_button")
                ) {
                    Text("Yes, Confirm", fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                OutlinedButton(
                    onClick = { viewModel.showConfirmationDialog.value = false },
                    modifier = Modifier.testTag("confirm_vote_cancel_button")
                ) {
                    Text("Cancel")
                }
            }
        )
    }
}

/**
 * 13. BLOCKCHAIN SUBMISSION SCREEN (Animated Cryptographic Pipeline)
 */
@Composable
fun BlockchainSubmissionScreen(
    viewModel: VotingViewModel
) {
    val stepIndex by viewModel.blockchainStepIndex.collectAsState()
    val isSubmitted by viewModel.isBlockchainSubmitted.collectAsState()

    val infiniteTransition = rememberInfiniteTransition(label = "pulse_blockchain")
    val rotation by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(2000, easing = LinearEasing)
        ),
        label = "rotation"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF071E3D))
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(24.dp)
            .testTag("blockchain_submission_screen"),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Spacer(modifier = Modifier.height(20.dp))

            // Animated Blockchain Cube
            Box(
                modifier = Modifier
                    .size(90.dp)
                    .clip(CircleShape)
                    .background(Color(0xFF0F3057)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "⛓️",
                    fontSize = 42.sp,
                    modifier = Modifier.rotate(if (isSubmitted) 0f else rotation)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Processing Your Vote",
                style = MaterialTheme.typography.headlineSmall.copy(
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            )

            Text(
                text = "Executing decentralized consensus and cryptographic zero-knowledge proof",
                style = MaterialTheme.typography.bodySmall.copy(
                    color = Color(0xFFCBD5E1)
                ),
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(30.dp))

            // Pipeline Steps as shown in diagram (13. BLOCKCHAIN SUBMISSION)
            BlockchainPipelineStep(
                number = "1",
                title = "Encrypting Vote",
                subtitle = "Paillier Homomorphic & AES-256-GCM cipher",
                isDone = stepIndex >= 1,
                isActive = stepIndex == 0
            )

            BlockchainStepArrow()

            BlockchainPipelineStep(
                number = "2",
                title = "Creating Digital Signature",
                subtitle = "Ed25519 voter signature with hardware enclave",
                isDone = stepIndex >= 2,
                isActive = stepIndex == 1
            )

            BlockchainStepArrow()

            BlockchainPipelineStep(
                number = "3",
                title = "Submitting to Blockchain",
                subtitle = "Broadcasting tx to Hyperledger Fabric peers",
                isDone = stepIndex >= 3,
                isActive = stepIndex == 2
            )

            BlockchainStepArrow()

            BlockchainPipelineStep(
                number = "4",
                title = "Verification & Consensus",
                subtitle = "PBFT consensus verified across 12 validator nodes",
                isDone = stepIndex >= 4,
                isActive = stepIndex == 3
            )

            BlockchainStepArrow()

            BlockchainPipelineStep(
                number = "5",
                title = "Completed",
                subtitle = "Block sealed with Merkle Root hash",
                isDone = isSubmitted,
                isActive = stepIndex == 4 && !isSubmitted
            )
        }

        // Live Cryptographic Hash Log
        Card(
            shape = RoundedCornerShape(10.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFF0B192C)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(12.dp)) {
                Text(
                    text = "HYPERLEDGER PROTOCOL LOGS",
                    fontFamily = FontFamily.Monospace,
                    fontSize = 10.sp,
                    color = BlockchainGold,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "TX_PROP: 0x8f2a...c391 [OK]\nZK_PROOF: valid_snark_proof [PASS]\nNODE_CONSENSUS: 12/12 approvals [COMMITTED]",
                    fontFamily = FontFamily.Monospace,
                    fontSize = 11.sp,
                    color = NodeActiveGreen
                )
            }
        }
    }
}

/**
 * 14. VOTE SUCCESS SCREEN
 */
@Composable
fun VoteSuccessScreen(
    viewModel: VotingViewModel,
    onViewExplorer: () -> Unit,
    onExit: () -> Unit
) {
    val context = LocalContext.current
    val receipt by viewModel.latestReceipt.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .statusBarsPadding()
            .navigationBarsPadding()
            .verticalScroll(rememberScrollState())
            .padding(24.dp)
            .testTag("vote_success_screen"),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxWidth()
        ) {
            Spacer(modifier = Modifier.height(16.dp))

            // Big Green Checkmark (as in diagram item 14)
            Box(
                modifier = Modifier
                    .size(80.dp)
                    .clip(CircleShape)
                    .background(NodeActiveGreen),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Check,
                    contentDescription = "Success",
                    tint = Color.White,
                    modifier = Modifier.size(46.dp)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Your vote has been\nsuccessfully recorded!",
                style = MaterialTheme.typography.headlineSmall.copy(
                    fontWeight = FontWeight.ExtraBold,
                    color = TirangaGreen,
                    lineHeight = 30.sp
                ),
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(20.dp))

            // Vote Receipt Card (as in diagram: Vote ID, Time, Election)
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)),
                elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "CRYPTOGRAPHIC RECEIPT",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 1.sp,
                                color = SaffronAccent
                            )
                        )
                        Icon(Icons.Default.Verified, contentDescription = null, tint = NodeActiveGreen)
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    ReceiptRow("Vote ID", receipt?.receiptId ?: "VOTE7F3A9K2L", isBold = true)
                    ReceiptRow("Time", receipt?.timestamp ?: "25 May 2025, 10:30 AM")
                    ReceiptRow("Election", receipt?.electionTitle ?: "General Election 2025")
                    ReceiptRow("Constituency", receipt?.constituency ?: "Bangalore South")
                    ReceiptRow("Block Number", "#${receipt?.blockNumber ?: 24893}")
                    ReceiptRow("Transaction Hash", receipt?.txHash?.take(20) + "...", isMonospace = true)
                    ReceiptRow("Merkle Root", receipt?.merkleRoot?.take(20) + "...", isMonospace = true)
                    ReceiptRow("Zero-Knowledge Proof", "zk-SNARK Validated ✅")

                    Spacer(modifier = Modifier.height(14.dp))

                    // QR Code visual block
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(60.dp)
                            .clip(RoundedCornerShape(8.dp))
                            .background(Color(0xFF0F172A)),
                        contentAlignment = Alignment.Center
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(text = "🏁 ▦ ▧ ▥ ▦ ▧ ▥ ▦ 🏁", fontSize = 16.sp, color = BlockchainGold)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "VERIFIABLE ON ECI AUDIT CHAIN",
                                fontFamily = FontFamily.Monospace,
                                fontSize = 10.sp,
                                color = Color.White
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Thank you for voting.",
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = NavyPrimary
                )
            )
        }

        // Action Buttons: Download Receipt & Exit
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Button(
                onClick = {
                    Toast.makeText(context, "Cryptographic receipt saved to device storage!", Toast.LENGTH_SHORT).show()
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
                    .testTag("download_receipt_button"),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = NavyPrimary)
            ) {
                Icon(Icons.Default.Download, contentDescription = null, tint = Color.White)
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Download Receipt",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = Color.White
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            OutlinedButton(
                onClick = onViewExplorer,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
                    .testTag("verify_explorer_button"),
                shape = RoundedCornerShape(12.dp),
                border = androidx.compose.foundation.BorderStroke(1.5.dp, NavyPrimary)
            ) {
                Text(
                    text = "Verify on Blockchain Explorer",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = NavyPrimary
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            TextButton(
                onClick = onExit,
                modifier = Modifier.testTag("vote_success_exit_button")
            ) {
                Text(
                    text = "Exit to Dashboard",
                    style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

// Helper composables
@Composable
private fun InfoRowItem(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 5.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold),
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}

@Composable
private fun SecurityBulletCard(title: String, description: String) {
    Card(
        shape = RoundedCornerShape(10.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.35f)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.Top
        ) {
            Icon(
                imageVector = Icons.Default.Security,
                contentDescription = null,
                tint = NavyPrimary,
                modifier = Modifier.size(18.dp)
            )
            Spacer(modifier = Modifier.width(10.dp))
            Column {
                Text(
                    text = title,
                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold)
                )
                Text(
                    text = description,
                    style = MaterialTheme.typography.bodySmall.copy(fontSize = 12.sp),
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
private fun VerificationChecklistCard(
    title: String,
    subtitle: String,
    isCompleted: Boolean,
    testTag: String
) {
    Card(
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isCompleted) MaterialTheme.colorScheme.surface else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f)
        ),
        border = androidx.compose.foundation.BorderStroke(
            1.dp,
            if (isCompleted) NodeActiveGreen else MaterialTheme.colorScheme.outline.copy(alpha = 0.3f)
        ),
        modifier = Modifier
            .fillMaxWidth()
            .testTag(testTag)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.weight(1f)
            ) {
                Box(
                    modifier = Modifier
                        .size(28.dp)
                        .clip(CircleShape)
                        .background(if (isCompleted) NodeActiveGreen else MaterialTheme.colorScheme.surfaceVariant),
                    contentAlignment = Alignment.Center
                ) {
                    if (isCompleted) {
                        Icon(
                            imageVector = Icons.Default.Check,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(16.dp)
                        )
                    } else {
                        CircularProgressIndicator(
                            modifier = Modifier.size(14.dp),
                            strokeWidth = 2.dp,
                            color = SaffronAccent
                        )
                    }
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = subtitle,
                        style = MaterialTheme.typography.bodySmall.copy(fontSize = 11.sp),
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            if (isCompleted) {
                Text(
                    text = "Completed",
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontWeight = FontWeight.Bold,
                        color = NodeActiveGreen
                    )
                )
            }
        }
    }
}

@Composable
private fun BlockchainPipelineStep(
    number: String,
    title: String,
    subtitle: String,
    isDone: Boolean,
    isActive: Boolean
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(10.dp))
            .background(
                if (isActive) Color(0xFF0F3057) else Color(0xFF0B192C)
            )
            .padding(10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(28.dp)
                .clip(CircleShape)
                .background(
                    if (isDone) NodeActiveGreen else if (isActive) BlockchainGold else Color.Gray.copy(alpha = 0.4f)
                ),
            contentAlignment = Alignment.Center
        ) {
            if (isDone) {
                Icon(Icons.Default.Check, contentDescription = null, tint = Color.White, modifier = Modifier.size(16.dp))
            } else {
                Text(text = number, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 12.sp)
            }
        }
        Spacer(modifier = Modifier.width(12.dp))
        Column {
            Text(
                text = title,
                style = MaterialTheme.typography.titleSmall.copy(
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall.copy(fontSize = 11.sp),
                color = Color(0xFFCBD5E1)
            )
        }
    }
}

@Composable
private fun BlockchainStepArrow() {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "↓", color = BlockchainGold, fontSize = 16.sp, fontWeight = FontWeight.Bold)
    }
}

@Composable
private fun ReceiptRow(label: String, value: String, isBold: Boolean = false, isMonospace: Boolean = false) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodySmall.copy(
                fontWeight = if (isBold) FontWeight.Bold else FontWeight.Normal,
                fontFamily = if (isMonospace) FontFamily.Monospace else FontFamily.Default
            ),
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}
