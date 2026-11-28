package com.example.ui.screens

import android.widget.Toast
import androidx.compose.animation.AnimatedVisibility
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
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Feedback
import androidx.compose.material.icons.filled.Fingerprint
import androidx.compose.material.icons.filled.Help
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.PlayCircleOutline
import androidx.compose.material.icons.filled.Policy
import androidx.compose.material.icons.filled.ReportProblem
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.data.model.VoteReceiptEntity
import com.example.ui.components.VotingBottomNavigationBar
import com.example.ui.components.VotingTopAppBar
import com.example.ui.navigation.VotingLanguage
import com.example.ui.navigation.VotingScreen
import com.example.ui.theme.BlockchainGold
import com.example.ui.theme.NavyPrimary
import com.example.ui.theme.NodeActiveGreen
import com.example.ui.theme.SaffronAccent
import com.example.ui.theme.TirangaGreen
import com.example.ui.viewmodel.VotingViewModel

/**
 * 15. ELECTION HISTORY SCREEN
 */
@Composable
fun ElectionHistoryScreen(
    viewModel: VotingViewModel,
    onBack: () -> Unit
) {
    val receipts by viewModel.voteReceipts.collectAsState()
    val elections by viewModel.elections.collectAsState()
    val voterProfile by viewModel.voterProfile.collectAsState()

    var selectedReceiptForModal by remember { mutableStateOf<VoteReceiptEntity?>(null) }

    Scaffold(
        bottomBar = {
            VotingBottomNavigationBar(
                currentScreen = VotingScreen.ELECTION_HISTORY,
                onNavigate = { viewModel.navigateTo(it) }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .statusBarsPadding()
                .padding(innerPadding)
                .testTag("election_history_screen")
        ) {
            VotingTopAppBar(
                title = "Election History",
                subtitle = "Cryptographically Verified Voting Records",
                showBackButton = true,
                onBackClick = onBack
            )

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                item {
                    Text(
                        text = "PAST & ACTIVE ELECTIONS",
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 1.sp,
                            color = SaffronAccent
                        )
                    )
                }

                // General Election 2025 item (Current)
                item {
                    ElectionHistoryCard(
                        title = "General Election 2025",
                        date = "25 May 2025",
                        status = if (voterProfile?.hasVotedGeneral2025 == true) "Completed" else "Polls Active",
                        statusColor = if (voterProfile?.hasVotedGeneral2025 == true) NodeActiveGreen else SaffronAccent,
                        isVoted = voterProfile?.hasVotedGeneral2025 == true,
                        onViewReceipt = {
                            val r = receipts.firstOrNull { it.electionId == "ELEC-2025-GEN" }
                            if (r != null) selectedReceiptForModal = r
                        }
                    )
                }

                // State Election 2023 item
                item {
                    ElectionHistoryCard(
                        title = "State Election 2023",
                        date = "Voted on 10 May 2023",
                        status = "Completed",
                        statusColor = NodeActiveGreen,
                        isVoted = true,
                        onViewReceipt = {
                            val r = receipts.firstOrNull { it.electionId == "ELEC-2023-STATE" }
                            if (r != null) selectedReceiptForModal = r
                        }
                    )
                }

                // Local Election 2021 item
                item {
                    ElectionHistoryCard(
                        title = "Local Election 2021",
                        date = "Voted on 12 Dec 2021",
                        status = "Completed",
                        statusColor = NodeActiveGreen,
                        isVoted = true,
                        onViewReceipt = {
                            val r = receipts.firstOrNull { it.electionId == "ELEC-2021-LOCAL" }
                            if (r != null) selectedReceiptForModal = r
                        }
                    )
                }
            }
        }
    }

    // Modal to inspect cryptographic proof
    if (selectedReceiptForModal != null) {
        val r = selectedReceiptForModal!!
        Dialog(onDismissRequest = { selectedReceiptForModal = null }) {
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text(
                        text = "Cryptographic Proof of Ballot",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                        color = NavyPrimary
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text("Election: ${r.electionTitle}", style = MaterialTheme.typography.bodySmall)
                    Text("Receipt ID: ${r.receiptId}", style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold))
                    Text("Block: #${r.blockNumber}", style = MaterialTheme.typography.bodySmall)
                    Text("Tx Hash: ${r.txHash}", fontFamily = FontFamily.Monospace, fontSize = 11.sp)
                    Text("Timestamp: ${r.timestamp}", style = MaterialTheme.typography.bodySmall)
                    Text("Channel: ${r.votingChannel}", style = MaterialTheme.typography.bodySmall)
                    Spacer(modifier = Modifier.height(16.dp))
                    Button(
                        onClick = { selectedReceiptForModal = null },
                        modifier = Modifier.align(Alignment.End),
                        colors = ButtonDefaults.buttonColors(containerColor = NavyPrimary)
                    ) {
                        Text("Close")
                    }
                }
            }
        }
    }
}

@Composable
private fun ElectionHistoryCard(
    title: String,
    date: String,
    status: String,
    statusColor: Color,
    isVoted: Boolean,
    onViewReceipt: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.4f)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = NavyPrimary
                )
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .background(statusColor.copy(alpha = 0.15f))
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = status,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = statusColor
                    )
                }
            }

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = date,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.Security,
                        contentDescription = null,
                        tint = TirangaGreen,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "Immutable Ledger Sealed",
                        fontSize = 12.sp,
                        color = TirangaGreen
                    )
                }

                if (isVoted) {
                    TextButton(onClick = onViewReceipt) {
                        Text(
                            text = "View Proof →",
                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                            color = NavyPrimary
                        )
                    }
                }
            }
        }
    }
}

/**
 * 16. HELP CENTER SCREEN
 */
@Composable
fun HelpCenterScreen(
    viewModel: VotingViewModel,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    var expandedFaq by remember { mutableStateOf<Int?>(null) }
    var showHowToVoteDialog by remember { mutableStateOf(false) }
    var showVideoDialog by remember { mutableStateOf(false) }
    var showProblemDialog by remember { mutableStateOf(false) }
    var showFeedbackDialog by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .statusBarsPadding()
            .navigationBarsPadding()
            .testTag("help_center_screen")
    ) {
        VotingTopAppBar(
            title = "Help Center",
            subtitle = "Guidance, FAQs & Support",
            showBackButton = true,
            onBackClick = onBack
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(20.dp)
        ) {
            // Toll-free Helpline Card
            Card(
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(containerColor = NavyPrimary),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(46.dp)
                            .clip(CircleShape)
                            .background(Color.White.copy(alpha = 0.2f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Default.Call, contentDescription = null, tint = Color.White)
                    }
                    Spacer(modifier = Modifier.width(14.dp))
                    Column {
                        Text(
                            text = "ECI National Voter Helpline: 1950",
                            style = MaterialTheme.typography.titleSmall.copy(
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        )
                        Text(
                            text = "Toll-Free 24x7 support for Indian and NRI voters",
                            style = MaterialTheme.typography.bodySmall.copy(color = Color(0xFFCBD5E1))
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Action Items from Screen 16 in diagram
            HelpActionTile(
                title = "FAQs",
                subtitle = "Common questions on blockchain, privacy, and liveness",
                icon = Icons.Default.Help,
                onClick = { expandedFaq = if (expandedFaq == null) 0 else null }
            )

            AnimatedVisibility(visible = expandedFaq != null) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp)
                ) {
                    FaqItem("Is my vote really anonymous?", "Yes. Zero-Knowledge Proofs (zk-SNARKs) ensure that your identity is validated without decrypting or revealing which candidate you picked.")
                    FaqItem("How is double-voting prevented?", "Each voter generates a unique cryptographic nullifier upon registration. Once a ballot is cast, this nullifier is consumed on the blockchain.")
                    FaqItem("Can NRI citizens vote from outside India?", "Yes! By switching to Overseas NRI mode and providing Indian passport details and face liveness, votes can be cast from anywhere in the world.")
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            HelpActionTile(
                title = "How to Vote",
                subtitle = "Step-by-step visual walkthrough of digital balloting",
                icon = Icons.Default.Security,
                onClick = { showHowToVoteDialog = true }
            )

            Spacer(modifier = Modifier.height(10.dp))

            HelpActionTile(
                title = "Video Tutorials",
                subtitle = "Watch 2-minute guides on 3D face liveness and verification",
                icon = Icons.Default.PlayCircleOutline,
                onClick = { showVideoDialog = true }
            )

            Spacer(modifier = Modifier.height(10.dp))

            HelpActionTile(
                title = "Contact Election Officer",
                subtitle = "Reach your local Bangalore South Returning Officer",
                icon = Icons.Default.Call,
                onClick = {
                    Toast.makeText(context, "Connected to Bangalore South Returning Officer Desk: 080-22221950", Toast.LENGTH_LONG).show()
                }
            )

            Spacer(modifier = Modifier.height(10.dp))

            HelpActionTile(
                title = "Report a Problem",
                subtitle = "Submit issue with biometrics, OTP, or app behavior",
                icon = Icons.Default.ReportProblem,
                onClick = { showProblemDialog = true }
            )

            Spacer(modifier = Modifier.height(10.dp))

            HelpActionTile(
                title = "Feedback",
                subtitle = "Share thoughts on the prototype and research paper",
                icon = Icons.Default.Feedback,
                onClick = { showFeedbackDialog = true }
            )
        }
    }

    if (showHowToVoteDialog) {
        Dialog(onDismissRequest = { showHowToVoteDialog = false }) {
            Card(shape = RoundedCornerShape(16.dp), modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text("How to Vote Online", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold), color = NavyPrimary)
                    Spacer(modifier = Modifier.height(10.dp))
                    Text("1. Complete 3D Face liveness test\n2. Confirm OTP verification\n3. Review ballot & select candidate\n4. Confirm vote submission\n5. Hyperledger Fabric encrypts & writes transaction\n6. Download cryptographic receipt", style = MaterialTheme.typography.bodySmall)
                    Spacer(modifier = Modifier.height(14.dp))
                    Button(onClick = { showHowToVoteDialog = false }, modifier = Modifier.align(Alignment.End), colors = ButtonDefaults.buttonColors(containerColor = NavyPrimary)) {
                        Text("Got it")
                    }
                }
            }
        }
    }

    if (showVideoDialog) {
        Dialog(onDismissRequest = { showVideoDialog = false }) {
            Card(shape = RoundedCornerShape(16.dp), modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text("Interactive Video Demo", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold), color = NavyPrimary)
                    Spacer(modifier = Modifier.height(8.dp))
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(140.dp)
                            .clip(RoundedCornerShape(8.dp))
                            .background(Color(0xFF0F172A)),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Icon(Icons.Default.PlayCircleOutline, contentDescription = null, tint = SaffronAccent, modifier = Modifier.size(48.dp))
                            Text("Simulated Tutorial Player", color = Color.White, fontSize = 12.sp)
                        }
                    }
                    Spacer(modifier = Modifier.height(14.dp))
                    Button(onClick = { showVideoDialog = false }, modifier = Modifier.align(Alignment.End), colors = ButtonDefaults.buttonColors(containerColor = NavyPrimary)) {
                        Text("Close")
                    }
                }
            }
        }
    }

    if (showProblemDialog) {
        var problemText by remember { mutableStateOf("") }
        Dialog(onDismissRequest = { showProblemDialog = false }) {
            Card(shape = RoundedCornerShape(16.dp), modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text("Report a Problem", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold), color = NavyPrimary)
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(
                        value = problemText,
                        onValueChange = { problemText = it },
                        label = { Text("Describe the issue...") },
                        modifier = Modifier.fillMaxWidth(),
                        minLines = 3
                    )
                    Spacer(modifier = Modifier.height(14.dp))
                    Button(
                        onClick = {
                            showProblemDialog = false
                            Toast.makeText(context, "Problem report submitted to technical team with audit logs.", Toast.LENGTH_SHORT).show()
                        },
                        modifier = Modifier.align(Alignment.End),
                        colors = ButtonDefaults.buttonColors(containerColor = NavyPrimary)
                    ) {
                        Text("Submit Ticket")
                    }
                }
            }
        }
    }

    if (showFeedbackDialog) {
        var feedbackText by remember { mutableStateOf("") }
        Dialog(onDismissRequest = { showFeedbackDialog = false }) {
            Card(shape = RoundedCornerShape(16.dp), modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text("Research Prototype Feedback", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold), color = NavyPrimary)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Your thoughts help refine the blockchain & AI voting framework.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(
                        value = feedbackText,
                        onValueChange = { feedbackText = it },
                        label = { Text("Your ideas, feedback, or collaboration proposals") },
                        modifier = Modifier.fillMaxWidth(),
                        minLines = 3
                    )
                    Spacer(modifier = Modifier.height(14.dp))
                    Button(
                        onClick = {
                            showFeedbackDialog = false
                            Toast.makeText(context, "Feedback recorded! Thank you for supporting the research journey.", Toast.LENGTH_SHORT).show()
                        },
                        modifier = Modifier.align(Alignment.End),
                        colors = ButtonDefaults.buttonColors(containerColor = NavyPrimary)
                    ) {
                        Text("Submit")
                    }
                }
            }
        }
    }
}

@Composable
private fun HelpActionTile(
    title: String,
    subtitle: String,
    icon: ImageVector,
    onClick: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.4f)),
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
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
                        .size(36.dp)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.primaryContainer),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(icon, contentDescription = null, tint = NavyPrimary, modifier = Modifier.size(20.dp))
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text(text = title, style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold))
                    Text(text = subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
            Icon(Icons.Default.ChevronRight, contentDescription = null, tint = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
private fun FaqItem(question: String, answer: String) {
    Card(
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)),
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(text = question, style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold), color = NavyPrimary)
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = answer, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

/**
 * 17. SETTINGS SCREEN
 */
@Composable
fun SettingsScreen(
    viewModel: VotingViewModel,
    onBack: () -> Unit
) {
    val language by viewModel.selectedLanguage.collectAsState()
    val isNri by viewModel.isNriMode.collectAsState()
    var notificationsEnabled by remember { mutableStateOf(true) }
    var biometricEnabled by remember { mutableStateOf(true) }

    var showPasswordDialog by remember { mutableStateOf(false) }
    var showPrivacyDialog by remember { mutableStateOf(false) }

    Scaffold(
        bottomBar = {
            VotingBottomNavigationBar(
                currentScreen = VotingScreen.SETTINGS,
                onNavigate = { viewModel.navigateTo(it) }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .statusBarsPadding()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .testTag("settings_screen")
        ) {
            VotingTopAppBar(
                title = "Settings",
                subtitle = "Security & Preferences",
                showBackButton = true,
                onBackClick = onBack
            )

            Column(modifier = Modifier.padding(20.dp)) {
                // Settings List Items from Screen 17 in diagram
                SettingsRowItem(
                    title = "Language",
                    subtitle = language.displayName,
                    icon = Icons.Default.Language,
                    onClick = { viewModel.navigateTo(VotingScreen.LANGUAGE_SELECTION) }
                )

                HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))

                SettingsRowItem(
                    title = "Change Password",
                    subtitle = "Update voter portal security PIN",
                    icon = Icons.Default.Lock,
                    onClick = { showPasswordDialog = true }
                )

                HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Fingerprint, contentDescription = null, tint = NavyPrimary)
                        Spacer(modifier = Modifier.width(14.dp))
                        Column {
                            Text("Biometric Settings", style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold))
                            Text("Fingerprint & 3D Face Unlock", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                    Switch(
                        checked = biometricEnabled,
                        onCheckedChange = { biometricEnabled = it },
                        colors = SwitchDefaults.colors(checkedThumbColor = SaffronAccent)
                    )
                }

                HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Notifications, contentDescription = null, tint = NavyPrimary)
                        Spacer(modifier = Modifier.width(14.dp))
                        Column {
                            Text("Notification Settings", style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold))
                            Text("Election alerts & blockchain confirmations", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                    Switch(
                        checked = notificationsEnabled,
                        onCheckedChange = { notificationsEnabled = it },
                        colors = SwitchDefaults.colors(checkedThumbColor = SaffronAccent)
                    )
                }

                HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))

                SettingsRowItem(
                    title = "Privacy Policy & Cryptography",
                    subtitle = "Zero-Knowledge proofs & ECI compliance",
                    icon = Icons.Default.Policy,
                    onClick = { showPrivacyDialog = true }
                )

                HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))

                SettingsRowItem(
                    title = "Logout",
                    subtitle = "Clear session credentials from local device",
                    icon = Icons.Default.Lock,
                    onClick = { viewModel.navigateTo(VotingScreen.LOGIN) }
                )

                Spacer(modifier = Modifier.height(24.dp))

                // Research Paper Info Footer
                Card(
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Text(
                            text = "Research Paper Implementation",
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold, color = SaffronAccent)
                        )
                        Text(
                            text = "“Online Voting Using Blockchain Technology and Artificial Intelligence”",
                            style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold),
                            color = NavyPrimary
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Prototypes hybrid voting: Mobile app for digital/NRI voters and digitally assisted booths for rural voters.",
                            style = MaterialTheme.typography.bodySmall.copy(fontSize = 11.sp),
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }

    if (showPasswordDialog) {
        var oldPass by remember { mutableStateOf("") }
        var newPass by remember { mutableStateOf("") }
        val context = LocalContext.current
        Dialog(onDismissRequest = { showPasswordDialog = false }) {
            Card(shape = RoundedCornerShape(16.dp), modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text("Change Password / PIN", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold), color = NavyPrimary)
                    Spacer(modifier = Modifier.height(10.dp))
                    OutlinedTextField(value = oldPass, onValueChange = { oldPass = it }, label = { Text("Current PIN") }, modifier = Modifier.fillMaxWidth())
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(value = newPass, onValueChange = { newPass = it }, label = { Text("New 6-Digit PIN") }, modifier = Modifier.fillMaxWidth())
                    Spacer(modifier = Modifier.height(14.dp))
                    Button(
                        onClick = {
                            showPasswordDialog = false
                            Toast.makeText(context, "Password updated successfully!", Toast.LENGTH_SHORT).show()
                        },
                        modifier = Modifier.align(Alignment.End),
                        colors = ButtonDefaults.buttonColors(containerColor = NavyPrimary)
                    ) {
                        Text("Update")
                    }
                }
            }
        }
    }

    if (showPrivacyDialog) {
        Dialog(onDismissRequest = { showPrivacyDialog = false }) {
            Card(shape = RoundedCornerShape(16.dp), modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text("Privacy & Cryptography Policy", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold), color = NavyPrimary)
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        "• Voter Secrecy: Voting data is encrypted on your local device before transmission.\n" +
                                "• Blockchain Immutability: Hyperledger Fabric consensus ensures no single party can alter votes.\n" +
                                "• Auditability: Every citizen can verify their inclusion in the Merkle tree with their unique Receipt ID.\n" +
                                "• Biometric Security: Face vectors are hashed with SHA-256; raw camera video is never transmitted.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Button(onClick = { showPrivacyDialog = false }, modifier = Modifier.align(Alignment.End), colors = ButtonDefaults.buttonColors(containerColor = NavyPrimary)) {
                        Text("Done")
                    }
                }
            }
        }
    }
}

@Composable
private fun SettingsRowItem(
    title: String,
    subtitle: String,
    icon: ImageVector,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(icon, contentDescription = null, tint = NavyPrimary)
            Spacer(modifier = Modifier.width(14.dp))
            Column {
                Text(title, style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold))
                Text(subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
        Icon(Icons.Default.ChevronRight, contentDescription = null, tint = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

/**
 * BLOCKCHAIN EXPLORER SCREEN
 */
@Composable
fun BlockchainExplorerScreen(
    viewModel: VotingViewModel,
    onBack: () -> Unit
) {
    val blocks by viewModel.blockchainBlocks.collectAsState()
    val latestBlock by viewModel.latestBlock.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .statusBarsPadding()
            .navigationBarsPadding()
            .testTag("blockchain_explorer_screen")
    ) {
        VotingTopAppBar(
            title = "Blockchain Ledger Explorer",
            subtitle = "Hyperledger Fabric • ECI Validator Network",
            showBackButton = true,
            onBackClick = onBack
        )

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Card(
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = NavyPrimary),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "CONSENSUS ENGINE: HYPERLEDGER PBFT",
                            fontFamily = FontFamily.Monospace,
                            fontSize = 11.sp,
                            color = BlockchainGold,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Current Block Height: #${latestBlock?.blockNumber ?: 24892}",
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = Color.White)
                        )
                        Text(
                            text = "Zero-Knowledge Verifier: SNARK-Groth16 Active\nTamper-Proof Audit: 0 Fork Events",
                            fontSize = 12.sp,
                            color = Color(0xFFCBD5E1)
                        )
                    }
                }
            }

            item {
                Text(
                    text = "COMMITTED BLOCKS STREAM",
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.sp,
                        color = SaffronAccent
                    )
                )
            }

            items(blocks) { block ->
                Card(
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.35f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Block #${block.blockNumber}",
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = NavyPrimary)
                            )
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(NodeActiveGreen.copy(alpha = 0.15f))
                                    .padding(horizontal = 8.dp, vertical = 4.dp)
                            ) {
                                Text(
                                    text = "${block.txCount} txs • Sealed",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = TirangaGreen
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = "Block Hash:",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            text = block.blockHash,
                            fontFamily = FontFamily.Monospace,
                            fontSize = 11.sp,
                            color = MaterialTheme.colorScheme.onSurface
                        )

                        Spacer(modifier = Modifier.height(4.dp))

                        Text(
                            text = "Merkle Root:",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            text = block.merkleRoot,
                            fontFamily = FontFamily.Monospace,
                            fontSize = 11.sp,
                            color = MaterialTheme.colorScheme.onSurface
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = "Validator: ${block.validatorNode}",
                                fontSize = 11.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Text(
                                text = block.timestamp,
                                fontSize = 11.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        }
    }
}

/**
 * 18. NOTIFICATIONS SCREEN
 */
@Composable
fun NotificationsScreen(
    viewModel: VotingViewModel,
    onBack: () -> Unit
) {
    val notifications by viewModel.notifications.collectAsState()
    var selectedCategory by remember { mutableStateOf("ALL") }

    val filteredList = if (selectedCategory == "ALL") {
        notifications
    } else {
        notifications.filter { it.category == selectedCategory }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .statusBarsPadding()
            .navigationBarsPadding()
            .testTag("notifications_screen")
    ) {
        VotingTopAppBar(
            title = "Notifications",
            subtitle = "Official Election & Blockchain Alerts",
            showBackButton = true,
            onBackClick = onBack
        )

        Column(modifier = Modifier.padding(horizontal = 20.dp, vertical = 12.dp)) {
            // Filter categories
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                listOf("ALL", "ELECTION", "SECURITY", "BLOCKCHAIN").forEach { category ->
                    FilterChip(
                        selected = selectedCategory == category,
                        onClick = { selectedCategory = category },
                        label = { Text(category, fontSize = 11.sp) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = NavyPrimary,
                            selectedLabelColor = Color.White
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(filteredList) { item ->
                    Card(
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = if (item.isRead) MaterialTheme.colorScheme.surface else MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.4f)
                        ),
                        border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.35f)),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { viewModel.markNotificationRead(item.id) }
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Box(
                                        modifier = Modifier
                                            .size(8.dp)
                                            .clip(CircleShape)
                                            .background(if (item.isRead) Color.Transparent else SaffronAccent)
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                        text = item.title,
                                        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                        color = NavyPrimary
                                    )
                                }
                                Text(
                                    text = item.date,
                                    style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = item.message,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            }
        }
    }
}


