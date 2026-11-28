package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.AdminPanelSettings
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Flight
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.HowToVote
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Storefront
import androidx.compose.material.icons.outlined.CheckCircleOutline
import androidx.compose.material.icons.outlined.History
import androidx.compose.material.icons.outlined.HowToVote
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.ui.components.BlockchainStatusTicker
import com.example.ui.components.VotingBottomNavigationBar
import com.example.ui.navigation.VotingScreen
import com.example.ui.theme.BlockchainGold
import com.example.ui.theme.NavyPrimary
import com.example.ui.theme.NodeActiveGreen
import com.example.ui.theme.SaffronAccent
import com.example.ui.theme.TirangaGreen
import com.example.ui.viewmodel.VotingViewModel

/**
 * 8. DASHBOARD SCREEN
 */
@Composable
fun DashboardScreen(
    viewModel: VotingViewModel,
    onNavigate: (VotingScreen) -> Unit
) {
    val voterProfile by viewModel.voterProfile.collectAsState()
    val notifications by viewModel.notifications.collectAsState()
    val latestBlock by viewModel.latestBlock.collectAsState()
    val unreadCount = notifications.count { !it.isRead }

    var showProfileDialog by remember { mutableStateOf(false) }

    Scaffold(
        bottomBar = {
            VotingBottomNavigationBar(
                currentScreen = VotingScreen.DASHBOARD,
                onNavigate = onNavigate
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
                .padding(horizontal = 20.dp, vertical = 12.dp)
                .testTag("dashboard_screen")
        ) {
            // Header Row: "Hello, Girish 👋"
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.clickable { showProfileDialog = true }
                ) {
                    Box(
                        modifier = Modifier
                            .size(46.dp)
                            .clip(CircleShape)
                            .background(MaterialTheme.colorScheme.primaryContainer),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(text = "👨‍💼", fontSize = 24.sp)
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(
                            text = "Hello, ${voterProfile?.name ?: "Girish"} 👋",
                            style = MaterialTheme.typography.titleLarge.copy(
                                fontWeight = FontWeight.Bold,
                                color = NavyPrimary
                            )
                        )
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(7.dp)
                                    .clip(CircleShape)
                                    .background(NodeActiveGreen)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = "EPIC: ${voterProfile?.epicNumber ?: "BLR7894210"} • Verified",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }

                IconButton(
                    onClick = { onNavigate(VotingScreen.NOTIFICATIONS) },
                    modifier = Modifier.testTag("dashboard_notification_button")
                ) {
                    BadgedBox(
                        badge = {
                            if (unreadCount > 0) {
                                Badge(
                                    containerColor = SaffronAccent,
                                    contentColor = Color.White
                                ) {
                                    Text("$unreadCount")
                                }
                            }
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Default.Notifications,
                            contentDescription = "Notifications",
                            tint = NavyPrimary
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Research Platform Flow Switcher Banner (Interactive Prototype Switcher)
            Text(
                text = "HYBRID VOTING SYSTEM MODES",
                style = MaterialTheme.typography.labelSmall.copy(
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.sp,
                    color = SaffronAccent
                )
            )
            Spacer(modifier = Modifier.height(6.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // Active Citizen Mode
                ModeChip(
                    title = "Citizen Flow",
                    icon = "📱",
                    isSelected = true,
                    onClick = {}
                )
                // Overseas NRI Mode
                ModeChip(
                    title = "Overseas NRI",
                    icon = "✈️",
                    isSelected = false,
                    onClick = { onNavigate(VotingScreen.OVERSEAS_NRI) }
                )
                // Rural Voting Booth Mode
                ModeChip(
                    title = "Rural Booth (Assisted)",
                    icon = "🏛️",
                    isSelected = false,
                    onClick = { onNavigate(VotingScreen.RURAL_BOOTH) }
                )
                // ECI Admin Panel
                ModeChip(
                    title = "Admin Panel (ECI)",
                    icon = "📊",
                    isSelected = false,
                    onClick = { onNavigate(VotingScreen.ADMIN_PANEL) }
                )
                // Web Portal (Browser Version)
                ModeChip(
                    title = "Web Portal",
                    icon = "🌐",
                    isSelected = false,
                    onClick = { onNavigate(VotingScreen.WEB_PORTAL) }
                )
            }

            Spacer(modifier = Modifier.height(18.dp))

            // Upcoming Election Card (Item 8 in diagram)
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = NavyPrimary
                ),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("upcoming_election_hero_card")
            ) {
                Column(
                    modifier = Modifier.padding(20.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "UPCOMING ELECTION",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 1.5.sp,
                                color = SaffronAccent
                            )
                        )
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(12.dp))
                                .background(Color.White.copy(alpha = 0.15f))
                                .padding(horizontal = 8.dp, vertical = 4.dp)
                        ) {
                            Text(
                                text = if (voterProfile?.hasVotedGeneral2025 == true) "VOTED" else "POLLS OPEN",
                                color = if (voterProfile?.hasVotedGeneral2025 == true) BlockchainGold else NodeActiveGreen,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "General Election 2025",
                        style = MaterialTheme.typography.headlineSmall.copy(
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = "Date: 25 May 2025 • 7:00 AM – 6:00 PM IST",
                        style = MaterialTheme.typography.bodySmall.copy(color = Color(0xFFCBD5E1))
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(8.dp))
                            .background(Color.White.copy(alpha = 0.1f))
                            .padding(horizontal = 12.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column {
                            Text(
                                text = "Your Constituency",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontSize = 10.sp,
                                    color = Color(0xFF94A3B8)
                                )
                            )
                            Text(
                                text = voterProfile?.constituency ?: "Bangalore South",
                                style = MaterialTheme.typography.titleSmall.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White
                                )
                            )
                        }
                        Button(
                            onClick = { onNavigate(VotingScreen.ELECTION_INFO) },
                            colors = ButtonDefaults.buttonColors(containerColor = SaffronAccent),
                            shape = RoundedCornerShape(8.dp),
                            modifier = Modifier.testTag("dashboard_vote_now_button")
                        ) {
                            Text(
                                text = if (voterProfile?.hasVotedGeneral2025 == true) "View Ballot" else "Proceed to Vote",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Quick Action Grid (Vote, My Profile, History, Notifications) as shown in diagram
            Text(
                text = "QUICK ACTIONS",
                style = MaterialTheme.typography.labelSmall.copy(
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            )

            Spacer(modifier = Modifier.height(10.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Vote
                DashboardActionCard(
                    modifier = Modifier.weight(1f),
                    title = "Vote",
                    icon = Icons.Outlined.HowToVote,
                    badgeText = "Active",
                    badgeColor = NodeActiveGreen,
                    testTag = "dashboard_action_vote",
                    onClick = { onNavigate(VotingScreen.ELECTION_INFO) }
                )

                // My Profile
                DashboardActionCard(
                    modifier = Modifier.weight(1f),
                    title = "My Profile",
                    icon = Icons.Outlined.Person,
                    badgeText = "Verified",
                    badgeColor = NavyPrimary,
                    testTag = "dashboard_action_profile",
                    onClick = { showProfileDialog = true }
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // History
                DashboardActionCard(
                    modifier = Modifier.weight(1f),
                    title = "History",
                    icon = Icons.Outlined.History,
                    badgeText = "3 Records",
                    badgeColor = BlockchainGold,
                    testTag = "dashboard_action_history",
                    onClick = { onNavigate(VotingScreen.ELECTION_HISTORY) }
                )

                // Notifications
                DashboardActionCard(
                    modifier = Modifier.weight(1f),
                    title = "Notifications",
                    icon = Icons.Outlined.Notifications,
                    badgeText = "$unreadCount New",
                    badgeColor = SaffronAccent,
                    testTag = "dashboard_action_notifications",
                    onClick = { onNavigate(VotingScreen.NOTIFICATIONS) }
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Blockchain Status Ticker
            BlockchainStatusTicker(
                latestBlockNumber = latestBlock?.blockNumber ?: 24892,
                validatorNode = latestBlock?.validatorNode ?: "ECI-Node-Delhi-01",
                onExplorerClick = { onNavigate(VotingScreen.BLOCKCHAIN_EXPLORER) }
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Help & Research Banner
            Card(
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onNavigate(VotingScreen.HELP_CENTER) }
                    .testTag("dashboard_help_center_card")
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(text = "❓", fontSize = 20.sp)
                        Spacer(modifier = Modifier.width(10.dp))
                        Column {
                            Text(
                                text = "Need Help or Have Questions?",
                                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold)
                            )
                            Text(
                                text = "FAQs, Video Tutorials, and Helpline 1950",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                    Icon(Icons.Default.ArrowForward, contentDescription = null, tint = NavyPrimary)
                }
            }
        }
    }

    if (showProfileDialog) {
        Dialog(onDismissRequest = { showProfileDialog = false }) {
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Digital Voter Identity (EPIC)",
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                            color = NavyPrimary
                        )
                        Text(text = "🇮🇳", fontSize = 20.sp)
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    ProfileItemRow("Voter Name", voterProfile?.name ?: "Girish K")
                    ProfileItemRow("Voter ID (EPIC)", voterProfile?.epicNumber ?: "BLR7894210")
                    ProfileItemRow("Aadhaar", voterProfile?.aadhaarMasked ?: "XXXX-XXXX-8921")
                    ProfileItemRow("Constituency", voterProfile?.constituency ?: "Bangalore South (AC-170)")
                    ProfileItemRow("State", voterProfile?.state ?: "Karnataka")
                    ProfileItemRow("Voter Category", if (voterProfile?.isNri == true) "Overseas Citizen (NRI)" else "Resident Indian Citizen")
                    ProfileItemRow("Biometric Status", "3D Face Liveness Active ✅")
                    ProfileItemRow("Cryptographic Key", "Ed25519 (Stored in Device TEE)")

                    Spacer(modifier = Modifier.height(16.dp))

                    Button(
                        onClick = { showProfileDialog = false },
                        modifier = Modifier.fillMaxWidth(),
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
private fun ModeChip(
    title: String,
    icon: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(20.dp),
        color = if (isSelected) NavyPrimary else MaterialTheme.colorScheme.surface,
        border = androidx.compose.foundation.BorderStroke(
            1.dp,
            if (isSelected) NavyPrimary else MaterialTheme.colorScheme.outline.copy(alpha = 0.6f)
        ),
        modifier = Modifier
            .clickable { onClick() }
            .testTag("mode_chip_$title")
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = icon, fontSize = 14.sp)
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.labelMedium.copy(
                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                    color = if (isSelected) Color.White else MaterialTheme.colorScheme.onSurface
                )
            )
        }
    }
}

@Composable
private fun DashboardActionCard(
    modifier: Modifier = Modifier,
    title: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    badgeText: String,
    badgeColor: Color,
    testTag: String,
    onClick: () -> Unit
) {
    Card(
        modifier = modifier
            .clickable { onClick() }
            .testTag(testTag),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.35f)),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(14.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(38.dp)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.primaryContainer),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = title,
                        tint = NavyPrimary,
                        modifier = Modifier.size(20.dp)
                    )
                }

                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(10.dp))
                        .background(badgeColor.copy(alpha = 0.15f))
                        .padding(horizontal = 6.dp, vertical = 2.dp)
                ) {
                    Text(
                        text = badgeText,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = badgeColor
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

@Composable
private fun ProfileItemRow(label: String, value: String) {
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
            style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold),
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}
