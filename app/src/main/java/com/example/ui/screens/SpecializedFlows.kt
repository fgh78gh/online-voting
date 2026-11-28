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
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.AdminPanelSettings
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Face
import androidx.compose.material.icons.filled.Flight
import androidx.compose.material.icons.filled.HowToVote
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Print
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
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
import com.example.ui.theme.AlertRed
import com.example.ui.theme.BlockchainGold
import com.example.ui.theme.NavyPrimary
import com.example.ui.theme.NodeActiveGreen
import com.example.ui.theme.SaffronAccent
import com.example.ui.theme.TirangaGreen
import com.example.ui.viewmodel.VotingViewModel

/**
 * RURAL VOTING BOOTH FLOW (Assisted Booth Mode)
 * As detailed in diagram: Citizen visits Digital Voting Booth -> Officer verifies Identity -> Face Recognition & Verification -> Vote Casting with Assistance -> Vote Recorded on Blockchain -> Receipt Generated
 */
@Composable
fun RuralBoothScreen(
    viewModel: VotingViewModel,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    val candidates by viewModel.candidates.collectAsState()
    var boothStep by remember { mutableStateOf(1) } // 1: Officer Verification, 2: Face & Biometric Scan, 3: Assisted Ballot, 4: Blockchain Recorded & Receipt
    var selectedCandidate by remember { mutableStateOf<CandidateEntity?>(null) }
    var isAudioPlaying by remember { mutableStateOf(false) }
    var isHighContrast by remember { mutableStateOf(false) }

    val bgColor = if (isHighContrast) Color(0xFF000000) else MaterialTheme.colorScheme.background
    val cardColor = if (isHighContrast) Color(0xFF1E293B) else MaterialTheme.colorScheme.surface
    val textColor = if (isHighContrast) Color(0xFFFFFF00) else NavyPrimary

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(bgColor)
            .statusBarsPadding()
            .navigationBarsPadding()
            .testTag("rural_booth_screen")
    ) {
        VotingTopAppBar(
            title = "Digital Voting Booth (Rural)",
            subtitle = "Presiding Officer Assisted Terminal #42",
            showBackButton = true,
            onBackClick = onBack,
            actions = {
                // High Contrast / Accessibility Toggle
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(end = 8.dp)
                ) {
                    Text("A+", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                }
            }
        )

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(20.dp)
        ) {
            // Booth Status Banner
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(8.dp))
                    .background(SaffronAccent.copy(alpha = 0.15f))
                    .padding(horizontal = 12.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "Booth #42 • Mandya Rural (AC-188)",
                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                    color = SaffronAccent
                )
                Text(
                    text = "Step $boothStep of 4",
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                    color = NavyPrimary
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            when (boothStep) {
                1 -> {
                    // Step 1: Officer Verifies Identity
                    Text(
                        text = "Step 1: Officer Verification",
                        style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold, color = textColor)
                    )
                    Text(
                        text = "The designated Polling Officer verifies citizen documents and initiates digital assisted session.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Card(shape = RoundedCornerShape(12.dp), colors = CardDefaults.cardColors(containerColor = cardColor), modifier = Modifier.fillMaxWidth()) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text("Citizen: Ramesh Gowda (Age: 68)", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold))
                            Text("Aadhaar: XXXX-XXXX-4102", style = MaterialTheme.typography.bodySmall)
                            Text("EPIC: KRN5829102", style = MaterialTheme.typography.bodySmall)
                            Text("Assistance Request: Low Digital Literacy / Vision", style = MaterialTheme.typography.bodySmall, color = SaffronAccent)
                            Spacer(modifier = Modifier.height(10.dp))
                            Text("Presiding Officer: PO-BLR-4209 (Signed in)", style = MaterialTheme.typography.labelSmall.copy(color = TirangaGreen, fontWeight = FontWeight.Bold))
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // Accessibility Controls
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(10.dp))
                            .background(cardColor)
                            .padding(12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("High Contrast Mode (Senior Friendly)", style = MaterialTheme.typography.bodyMedium)
                        Switch(
                            checked = isHighContrast,
                            onCheckedChange = { isHighContrast = it }
                        )
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    Button(
                        onClick = { boothStep = 2 },
                        modifier = Modifier.fillMaxWidth().height(50.dp).testTag("booth_step1_next"),
                        colors = ButtonDefaults.buttonColors(containerColor = NavyPrimary)
                    ) {
                        Text("Authenticate Biometrics →")
                    }
                }

                2 -> {
                    // Step 2: Face Recognition & Verification
                    Text(
                        text = "Step 2: Assisted Face Biometrics",
                        style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold, color = textColor)
                    )
                    Text(
                        text = "Citizen looks into the digital booth lens with assistance.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    Box(
                        modifier = Modifier
                            .size(180.dp)
                            .clip(CircleShape)
                            .background(Color(0xFF0F172A))
                            .border(3.dp, NodeActiveGreen, CircleShape)
                            .align(Alignment.CenterHorizontally),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("👴", fontSize = 54.sp)
                            Text("Matched 99.4%", color = NodeActiveGreen, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                        }
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    Card(colors = CardDefaults.cardColors(containerColor = NodeActiveGreen.copy(alpha = 0.15f)), modifier = Modifier.fillMaxWidth()) {
                        Row(modifier = Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.CheckCircle, contentDescription = null, tint = NodeActiveGreen)
                            Spacer(modifier = Modifier.width(10.dp))
                            Text("Identity Confirmed: Ramesh Gowda (Mandya Ward 3)", style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold, color = TirangaGreen))
                        }
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    Button(
                        onClick = { boothStep = 3 },
                        modifier = Modifier.fillMaxWidth().height(50.dp).testTag("booth_step2_next"),
                        colors = ButtonDefaults.buttonColors(containerColor = NavyPrimary)
                    ) {
                        Text("Open Assisted Ballot →")
                    }
                }

                3 -> {
                    // Step 3: Vote Casting with Assistance & Audio Prompts
                    Text(
                        text = "Step 3: Large Print Ballot",
                        style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold, color = textColor)
                    )
                    Text(
                        text = "Large high-contrast touch targets with audio readout assistance.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    // Audio Assist Button
                    Button(
                        onClick = {
                            isAudioPlaying = !isAudioPlaying
                            Toast.makeText(context, if (isAudioPlaying) "Playing audio ballot instructions in Kannada..." else "Audio stopped", Toast.LENGTH_SHORT).show()
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = SaffronAccent),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Icon(Icons.Default.VolumeUp, contentDescription = null, tint = Color.White)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(if (isAudioPlaying) "Playing Audio Prompts 🔊" else "Listen to Candidates in Kannada (ಧ್ವನಿ ಮಾರ್ಗದರ್ಶಿ)")
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    candidates.forEach { candidate ->
                        val isSelected = selectedCandidate?.id == candidate.id
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp)
                                .clickable { selectedCandidate = candidate },
                            colors = CardDefaults.cardColors(
                                containerColor = if (isSelected) MaterialTheme.colorScheme.primaryContainer else cardColor
                            ),
                            border = androidx.compose.foundation.BorderStroke(2.dp, if (isSelected) NavyPrimary else Color.Gray.copy(alpha = 0.3f))
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text(text = candidate.symbolEmoji, fontSize = 32.sp)
                                    Spacer(modifier = Modifier.width(16.dp))
                                    Column {
                                        Text(text = candidate.name, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                                        Text(text = candidate.party, fontSize = 13.sp)
                                    }
                                }
                                RadioButton(
                                    selected = isSelected,
                                    onClick = { selectedCandidate = candidate },
                                    colors = RadioButtonDefaults.colors(selectedColor = NavyPrimary)
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    Button(
                        onClick = {
                            viewModel.submitVote(votingChannel = "RURAL_BOOTH")
                            boothStep = 4
                        },
                        enabled = selectedCandidate != null,
                        modifier = Modifier.fillMaxWidth().height(52.dp).testTag("booth_cast_vote_button"),
                        colors = ButtonDefaults.buttonColors(containerColor = TirangaGreen)
                    ) {
                        Text("Record Ballot on Blockchain", fontWeight = FontWeight.Bold)
                    }
                }

                4 -> {
                    // Step 4: Vote Recorded on Blockchain & VVPAT Printed Slip
                    Box(
                        modifier = Modifier.size(70.dp).clip(CircleShape).background(NodeActiveGreen).align(Alignment.CenterHorizontally),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Default.Check, contentDescription = null, tint = Color.White, modifier = Modifier.size(40.dp))
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    Text(
                        text = "Assisted Vote Recorded!",
                        style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold, color = TirangaGreen),
                        textAlign = TextAlign.Center,
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Card(
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(containerColor = cardColor),
                        border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                Text("VVPAT AUDIT SLIP (DIGITAL)", fontWeight = FontWeight.Bold, color = SaffronAccent, fontSize = 11.sp)
                                Icon(Icons.Default.Print, contentDescription = null, tint = NavyPrimary)
                            }
                            Spacer(modifier = Modifier.height(8.dp))
                            Text("Booth: Terminal #42 (Mandya)", style = MaterialTheme.typography.bodySmall)
                            Text("Citizen: Ramesh Gowda", style = MaterialTheme.typography.bodySmall)
                            Text("Candidate: ${selectedCandidate?.name ?: "Candidate A"}", style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold))
                            Text("Party: ${selectedCandidate?.party ?: "NDA"}", style = MaterialTheme.typography.bodySmall)
                            Text("Block #: 24893 (Hyperledger Fabric)", style = MaterialTheme.typography.bodySmall)
                            Text("Tx Hash: 0x9b4f...a82c", fontFamily = FontFamily.Monospace, fontSize = 11.sp)
                        }
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    Button(
                        onClick = {
                            Toast.makeText(context, "Thermal VVPAT slip printed for voter audit drop-box.", Toast.LENGTH_SHORT).show()
                        },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(containerColor = NavyPrimary)
                    ) {
                        Icon(Icons.Default.Print, contentDescription = null, tint = Color.White)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Print Thermal VVPAT Slip")
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    OutlinedButton(
                        onClick = onBack,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Return to Dashboard")
                    }
                }
            }
        }
    }
}

/**
 * OVERSEAS VOTING FLOW (NRI)
 * Login -> Passport Verification -> Face Recognition -> OTP Verification -> Cast Vote -> Vote Recorded on Blockchain -> Receipt Generated
 */
@Composable
fun NriVotingScreen(
    viewModel: VotingViewModel,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    var nriStep by remember { mutableStateOf(1) } // 1: Passport & Consulate, 2: Face Liveness, 3: International OTP, 4: Overseas Ballot, 5: Blockchain Receipt
    var passportNumber by remember { mutableStateOf("Z8941029") }
    var selectedConsulate by remember { mutableStateOf("Consulate General of India, San Francisco") }
    var selectedCandidate by remember { mutableStateOf<CandidateEntity?>(null) }
    val candidates by viewModel.candidates.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .statusBarsPadding()
            .navigationBarsPadding()
            .testTag("nri_voting_screen")
    ) {
        VotingTopAppBar(
            title = "Overseas Citizen Voting (NRI)",
            subtitle = "Remote Blockchain Ballot System",
            showBackButton = true,
            onBackClick = onBack
        )

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(20.dp)
        ) {
            // Overseas Header Card
            Card(
                shape = RoundedCornerShape(12.dp),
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
                        Icon(Icons.Default.Flight, contentDescription = null, tint = Color.White)
                    }
                    Spacer(modifier = Modifier.width(14.dp))
                    Column {
                        Text(
                            text = "NRI Remote Voting Gateway",
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = Color.White)
                        )
                        Text(
                            text = "Vote from overseas without traveling to India",
                            style = MaterialTheme.typography.bodySmall.copy(color = Color(0xFFCBD5E1))
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            when (nriStep) {
                1 -> {
                    Text(
                        text = "1. Passport & Embassy Verification",
                        style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold, color = NavyPrimary)
                    )
                    Text(
                        text = "Authenticate your valid Indian passport and geo-fence against your nearest Indian Consulate/Embassy.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    OutlinedTextField(
                        value = passportNumber,
                        onValueChange = { passportNumber = it },
                        label = { Text("Indian Passport Number") },
                        leadingIcon = { Icon(Icons.Default.Flight, contentDescription = null) },
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    OutlinedTextField(
                        value = selectedConsulate,
                        onValueChange = { selectedConsulate = it },
                        label = { Text("Registered Indian Mission / Consulate") },
                        leadingIcon = { Icon(Icons.Default.Public, contentDescription = null) },
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Card(
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Text("Consulate Geo-Fence Token", fontWeight = FontWeight.Bold, fontSize = 12.sp)
                            Text("GPS Validation: 37.7749° N, 122.4194° W (San Francisco, USA)", fontSize = 11.sp, fontFamily = FontFamily.Monospace)
                            Text("Consular Node Gateway: ECI-SanFrancisco-Gateway-04 [ONLINE]", fontSize = 11.sp, color = NodeActiveGreen)
                        }
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    Button(
                        onClick = { nriStep = 2 },
                        modifier = Modifier.fillMaxWidth().height(50.dp).testTag("nri_step1_next"),
                        colors = ButtonDefaults.buttonColors(containerColor = NavyPrimary)
                    ) {
                        Text("Next: Remote Face Liveness →")
                    }
                }

                2 -> {
                    Text(
                        text = "2. 3D Face Recognition & Anti-Spoof",
                        style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold, color = NavyPrimary)
                    )
                    Text(
                        text = "Verifying voter passport photo against real-time 3D facial vectors.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    Box(
                        modifier = Modifier
                            .size(180.dp)
                            .clip(CircleShape)
                            .background(Color(0xFF0F172A))
                            .border(3.dp, NodeActiveGreen, CircleShape)
                            .align(Alignment.CenterHorizontally),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("👤", fontSize = 54.sp)
                            Text("Passport Photo Matched", color = NodeActiveGreen, fontWeight = FontWeight.Bold, fontSize = 11.sp)
                        }
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    Card(colors = CardDefaults.cardColors(containerColor = NodeActiveGreen.copy(alpha = 0.15f)), modifier = Modifier.fillMaxWidth()) {
                        Row(modifier = Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.CheckCircle, contentDescription = null, tint = NodeActiveGreen)
                            Spacer(modifier = Modifier.width(10.dp))
                            Text("Biometric Integrity Validated: Liveness 99.9%", color = TirangaGreen, fontWeight = FontWeight.Bold)
                        }
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    Button(
                        onClick = { nriStep = 3 },
                        modifier = Modifier.fillMaxWidth().height(50.dp).testTag("nri_step2_next"),
                        colors = ButtonDefaults.buttonColors(containerColor = NavyPrimary)
                    ) {
                        Text("Next: International SMS OTP →")
                    }
                }

                3 -> {
                    Text(
                        text = "3. International OTP Verification",
                        style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold, color = NavyPrimary)
                    )
                    Text(
                        text = "One-Time Password sent to +1 (415) 555-0199 and registered consular email.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    // 6 digits
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        listOf("8", "3", "1", "9", "4", "2").forEach { digit ->
                            Box(
                                modifier = Modifier
                                    .size(44.dp)
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(MaterialTheme.colorScheme.surface)
                                    .border(1.5.dp, NavyPrimary, RoundedCornerShape(8.dp)),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(digit, fontWeight = FontWeight.Bold, fontSize = 18.sp, color = NavyPrimary)
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    Button(
                        onClick = { nriStep = 4 },
                        modifier = Modifier.fillMaxWidth().height(50.dp).testTag("nri_step3_next"),
                        colors = ButtonDefaults.buttonColors(containerColor = NavyPrimary)
                    ) {
                        Text("Verify & Open Overseas Ballot →")
                    }
                }

                4 -> {
                    Text(
                        text = "4. Cast Overseas Ballot",
                        style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold, color = NavyPrimary)
                    )
                    Text(
                        text = "Home Parliamentary Constituency: Bangalore South (AC-170)",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    candidates.forEach { candidate ->
                        val isSelected = selectedCandidate?.id == candidate.id
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp)
                                .clickable { selectedCandidate = candidate },
                            colors = CardDefaults.cardColors(
                                containerColor = if (isSelected) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surface
                            ),
                            border = androidx.compose.foundation.BorderStroke(1.5.dp, if (isSelected) NavyPrimary else Color.LightGray)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth().padding(14.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text(candidate.symbolEmoji, fontSize = 28.sp)
                                    Spacer(modifier = Modifier.width(12.dp))
                                    Column {
                                        Text(candidate.name, fontWeight = FontWeight.Bold)
                                        Text(candidate.party, fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    }
                                }
                                RadioButton(selected = isSelected, onClick = { selectedCandidate = candidate })
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    Button(
                        onClick = {
                            viewModel.submitVote(votingChannel = "OVERSEAS_NRI")
                            nriStep = 5
                        },
                        enabled = selectedCandidate != null,
                        modifier = Modifier.fillMaxWidth().height(52.dp).testTag("nri_cast_vote_button"),
                        colors = ButtonDefaults.buttonColors(containerColor = SaffronAccent)
                    ) {
                        Text("Commit Remote Ballot to Blockchain", fontWeight = FontWeight.Bold)
                    }
                }

                5 -> {
                    // Success Receipt
                    Box(
                        modifier = Modifier.size(70.dp).clip(CircleShape).background(NodeActiveGreen).align(Alignment.CenterHorizontally),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Default.Check, contentDescription = null, tint = Color.White, modifier = Modifier.size(40.dp))
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    Text(
                        text = "NRI Vote Successfully Recorded!",
                        style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold, color = TirangaGreen),
                        textAlign = TextAlign.Center,
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Card(modifier = Modifier.fillMaxWidth()) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text("OVERSEAS CRYPTOGRAPHIC RECEIPT", fontWeight = FontWeight.Bold, color = SaffronAccent, fontSize = 11.sp)
                            Spacer(modifier = Modifier.height(8.dp))
                            Text("Voter: Girish K (NRI - San Francisco)", style = MaterialTheme.typography.bodySmall)
                            Text("Passport: $passportNumber", style = MaterialTheme.typography.bodySmall)
                            Text("Mission: Consulate General of India, SF", style = MaterialTheme.typography.bodySmall)
                            Text("Block #: 24893 (Fabric Global Peer)", style = MaterialTheme.typography.bodySmall)
                            Text("Zero-Knowledge Nullifier: Consumed & Verified", style = MaterialTheme.typography.bodySmall, color = NodeActiveGreen)
                        }
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    Button(
                        onClick = onBack,
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(containerColor = NavyPrimary)
                    ) {
                        Text("Return to Dashboard")
                    }
                }
            }
        }
    }
}

/**
 * ADMIN PANEL (ELECTION COMMISSION)
 * As shown in diagram:
 * - Election Management, Candidate Management, Booth Management, User Management
 * - Live Voting Monitor, AI Fraud Detection, Audit Logs, Result Declaration
 */
@Composable
fun AdminPanelScreen(
    viewModel: VotingViewModel,
    onBack: () -> Unit
) {
    val candidates by viewModel.candidates.collectAsState()
    val blocks by viewModel.blockchainBlocks.collectAsState()
    val fraudAlerts by viewModel.fraudAlerts.collectAsState()

    var selectedAdminTab by remember { mutableStateOf(0) }
    val tabTitles = listOf("Live Monitor", "AI Fraud", "Audit Logs", "Results")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .statusBarsPadding()
            .navigationBarsPadding()
            .testTag("admin_panel_screen")
    ) {
        VotingTopAppBar(
            title = "ECI Admin & Research Dashboard",
            subtitle = "Consensus & System Monitoring Hub",
            showBackButton = true,
            onBackClick = onBack
        )

        TabRow(
            selectedTabIndex = selectedAdminTab,
            containerColor = NavyPrimary,
            contentColor = Color.White
        ) {
            tabTitles.forEachIndexed { index, title ->
                Tab(
                    selected = selectedAdminTab == index,
                    onClick = { selectedAdminTab = index },
                    text = { Text(title, fontSize = 12.sp, fontWeight = FontWeight.Bold) }
                )
            }
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            when (selectedAdminTab) {
                0 -> {
                    // LIVE VOTING MONITOR
                    Text("LIVE VOTER TURNOUT & PEER STATS", style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold, color = SaffronAccent))
                    Spacer(modifier = Modifier.height(10.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        AdminStatCard(modifier = Modifier.weight(1f), title = "Turnout", value = "68.4%", subtitle = "+4.2% vs 2019", color = NodeActiveGreen)
                        AdminStatCard(modifier = Modifier.weight(1f), title = "Total Ballots", value = "10,634", subtitle = "Encrypted in Ledger", color = NavyPrimary)
                        AdminStatCard(modifier = Modifier.weight(1f), title = "NRI Ballots", value = "892", subtitle = "24 Countries", color = BlockchainGold)
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    Card(modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text("Consensus Health (Hyperledger PBFT)", fontWeight = FontWeight.Bold, color = NavyPrimary)
                            Spacer(modifier = Modifier.height(8.dp))
                            Text("• Active Validator Peers: 12 / 12 (100% Online)\n• Block Latency: 420ms average\n• Sybil Anomaly Ratio: 0.002% (Auto-quarantined)\n• Zero-Knowledge Proof Verification: 100% verified", fontSize = 12.sp)
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    Text("Active Digital Booths: 48 online across rural sectors", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }

                1 -> {
                    // AI FRAUD DETECTION
                    Text("AI ANTI-SPOOF & ANOMALY ENGINE", style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold, color = SaffronAccent))
                    Spacer(modifier = Modifier.height(8.dp))

                    LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        items(fraudAlerts) { alert ->
                            Card(
                                shape = RoundedCornerShape(10.dp),
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                                border = androidx.compose.foundation.BorderStroke(1.dp, AlertRed.copy(alpha = 0.5f))
                            ) {
                                Column(modifier = Modifier.padding(14.dp)) {
                                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                        Text(alert.alertType, fontWeight = FontWeight.Bold, color = AlertRed)
                                        Text(alert.status, fontWeight = FontWeight.Bold, fontSize = 11.sp, color = NodeActiveGreen)
                                    }
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(alert.description, fontSize = 12.sp)
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text("${alert.timestamp} • Severity: ${alert.severity}", fontSize = 10.sp, color = Color.Gray)
                                }
                            }
                        }
                    }
                }

                2 -> {
                    // AUDIT LOGS & BLOCK EXPLORER
                    Text("IMMUTABLE BLOCK EXPLORER (FABRIC)", style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold, color = SaffronAccent))
                    Spacer(modifier = Modifier.height(8.dp))

                    LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        items(blocks) { block ->
                            Card(shape = RoundedCornerShape(10.dp), modifier = Modifier.fillMaxWidth()) {
                                Column(modifier = Modifier.padding(14.dp)) {
                                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                        Text("Block #${block.blockNumber}", fontWeight = FontWeight.Bold, color = NavyPrimary)
                                        Text("${block.txCount} txs", fontSize = 12.sp, color = BlockchainGold, fontWeight = FontWeight.Bold)
                                    }
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text("Hash: ${block.blockHash}", fontFamily = FontFamily.Monospace, fontSize = 10.sp)
                                    Text("Merkle Root: ${block.merkleRoot}", fontFamily = FontFamily.Monospace, fontSize = 10.sp)
                                    Text("Validator: ${block.validatorNode} • ${block.timestamp}", fontSize = 10.sp, color = Color.Gray)
                                }
                            }
                        }
                    }
                }

                3 -> {
                    // RESULT DECLARATION (HOMOMORPHIC TALLYING)
                    Text("HOMOMORPHIC RESULT TALLYING", style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold, color = SaffronAccent))
                    Text("Votes are aggregated homomorphically without revealing any individual ballot.", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)

                    Spacer(modifier = Modifier.height(14.dp))

                    val totalVotes = candidates.sumOf { it.voteCount }
                    LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        items(candidates) { candidate ->
                            val pct = if (totalVotes > 0) (candidate.voteCount.toFloat() / totalVotes * 100) else 0f
                            Card(modifier = Modifier.fillMaxWidth()) {
                                Column(modifier = Modifier.padding(14.dp)) {
                                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                        Text("${candidate.symbolEmoji} ${candidate.name}", fontWeight = FontWeight.Bold)
                                        Text("${candidate.voteCount} votes (%.1f%%)".format(pct), fontWeight = FontWeight.Bold, color = NavyPrimary)
                                    }
                                    Spacer(modifier = Modifier.height(6.dp))
                                    androidx.compose.material3.LinearProgressIndicator(
                                        progress = { pct / 100f },
                                        modifier = Modifier.fillMaxWidth().height(8.dp).clip(RoundedCornerShape(4.dp)),
                                        color = if (candidate.id == "CAND-01") SaffronAccent else NavyPrimary
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun AdminStatCard(
    modifier: Modifier = Modifier,
    title: String,
    value: String,
    subtitle: String,
    color: Color
) {
    Card(modifier = modifier, shape = RoundedCornerShape(10.dp)) {
        Column(modifier = Modifier.padding(10.dp)) {
            Text(title, style = MaterialTheme.typography.labelSmall, color = Color.Gray)
            Spacer(modifier = Modifier.height(4.dp))
            Text(value, fontWeight = FontWeight.Bold, fontSize = 18.sp, color = color)
            Spacer(modifier = Modifier.height(2.dp))
            Text(subtitle, fontSize = 9.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}
