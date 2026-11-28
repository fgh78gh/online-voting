package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ui.navigation.VotingScreen
import com.example.ui.screens.AdminPanelScreen
import com.example.ui.screens.BlockchainExplorerScreen
import com.example.ui.screens.BlockchainSubmissionScreen
import com.example.ui.screens.DashboardScreen
import com.example.ui.screens.ElectionHistoryScreen
import com.example.ui.screens.ElectionInfoScreen
import com.example.ui.screens.FaceRegistrationScreen
import com.example.ui.screens.HelpCenterScreen
import com.example.ui.screens.IdentityVerificationScreen
import com.example.ui.screens.LanguageSelectionScreen
import com.example.ui.screens.LoginScreen
import com.example.ui.screens.NotificationsScreen
import com.example.ui.screens.NriVotingScreen
import com.example.ui.screens.OtpVerificationScreen
import com.example.ui.screens.RegistrationScreen
import com.example.ui.screens.RuralBoothScreen
import com.example.ui.screens.SettingsScreen
import com.example.ui.screens.SplashScreen
import com.example.ui.screens.VoteSuccessScreen
import com.example.ui.screens.VotingScreen
import com.example.ui.screens.WebPortalScreen
import com.example.ui.screens.WelcomeScreen
import com.example.ui.theme.MyApplicationTheme
import com.example.ui.viewmodel.VotingViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                val viewModel: VotingViewModel = viewModel()
                val currentScreen by viewModel.currentScreen.collectAsState()

                // Hardware back button navigation
                BackHandler(enabled = currentScreen != VotingScreen.DASHBOARD && currentScreen != VotingScreen.SPLASH) {
                    if (!viewModel.navigateBack()) {
                        viewModel.navigateTo(VotingScreen.DASHBOARD, addToBackStack = false)
                    }
                }

                Surface(modifier = Modifier.fillMaxSize()) {
                    when (currentScreen) {
                        VotingScreen.SPLASH -> {
                            SplashScreen(
                                onContinue = {
                                    viewModel.navigateTo(VotingScreen.LANGUAGE_SELECTION, addToBackStack = false)
                                }
                            )
                        }

                        VotingScreen.LANGUAGE_SELECTION -> {
                            val selectedLanguage by viewModel.selectedLanguage.collectAsState()
                            LanguageSelectionScreen(
                                currentLanguage = selectedLanguage,
                                onLanguageSelected = { viewModel.selectLanguage(it) },
                                onContinue = {
                                    viewModel.navigateTo(VotingScreen.WELCOME)
                                }
                            )
                        }

                        VotingScreen.WELCOME -> {
                            WelcomeScreen(
                                onRegisterClick = {
                                    viewModel.navigateTo(VotingScreen.REGISTRATION)
                                },
                                onLoginClick = {
                                    viewModel.navigateTo(VotingScreen.LOGIN)
                                }
                            )
                        }

                        VotingScreen.REGISTRATION -> {
                            RegistrationScreen(
                                viewModel = viewModel,
                                onNext = {
                                    viewModel.navigateTo(VotingScreen.FACE_REGISTRATION)
                                },
                                onBack = {
                                    viewModel.navigateBack()
                                }
                            )
                        }

                        VotingScreen.FACE_REGISTRATION -> {
                            FaceRegistrationScreen(
                                viewModel = viewModel,
                                onCaptureComplete = {
                                    viewModel.navigateTo(VotingScreen.OTP_VERIFICATION)
                                },
                                onBack = {
                                    viewModel.navigateBack()
                                }
                            )
                        }

                        VotingScreen.OTP_VERIFICATION -> {
                            OtpVerificationScreen(
                                viewModel = viewModel,
                                onVerified = {
                                    viewModel.navigateTo(VotingScreen.DASHBOARD, addToBackStack = false)
                                },
                                onBack = {
                                    viewModel.navigateBack()
                                }
                            )
                        }

                        VotingScreen.LOGIN -> {
                            LoginScreen(
                                viewModel = viewModel,
                                onLoginSuccess = {
                                    viewModel.navigateTo(VotingScreen.DASHBOARD, addToBackStack = false)
                                },
                                onRegisterClick = {
                                    viewModel.navigateTo(VotingScreen.REGISTRATION)
                                }
                            )
                        }

                        VotingScreen.DASHBOARD -> {
                            DashboardScreen(
                                viewModel = viewModel,
                                onNavigate = { screen ->
                                    viewModel.navigateTo(screen)
                                }
                            )
                        }

                        VotingScreen.ELECTION_INFO -> {
                            ElectionInfoScreen(
                                viewModel = viewModel,
                                onProceed = {
                                    viewModel.navigateTo(VotingScreen.IDENTITY_VERIFICATION)
                                },
                                onBack = {
                                    viewModel.navigateBack()
                                }
                            )
                        }

                        VotingScreen.IDENTITY_VERIFICATION -> {
                            IdentityVerificationScreen(
                                viewModel = viewModel,
                                onVerifiedContinue = {
                                    viewModel.navigateTo(VotingScreen.VOTING_PAGE)
                                },
                                onBack = {
                                    viewModel.navigateBack()
                                }
                            )
                        }

                        VotingScreen.VOTING_PAGE -> {
                            VotingScreen(
                                viewModel = viewModel,
                                onBack = {
                                    viewModel.navigateBack()
                                }
                            )
                        }

                        VotingScreen.BLOCKCHAIN_SUBMISSION -> {
                            BlockchainSubmissionScreen(
                                viewModel = viewModel
                            )
                        }

                        VotingScreen.VOTE_SUCCESS -> {
                            VoteSuccessScreen(
                                viewModel = viewModel,
                                onViewExplorer = {
                                    viewModel.navigateTo(VotingScreen.BLOCKCHAIN_EXPLORER)
                                },
                                onExit = {
                                    viewModel.resetVoteState()
                                    viewModel.navigateTo(VotingScreen.DASHBOARD, addToBackStack = false)
                                }
                            )
                        }

                        VotingScreen.ELECTION_HISTORY -> {
                            ElectionHistoryScreen(
                                viewModel = viewModel,
                                onBack = {
                                    viewModel.navigateBack()
                                }
                            )
                        }

                        VotingScreen.HELP_CENTER -> {
                            HelpCenterScreen(
                                viewModel = viewModel,
                                onBack = {
                                    viewModel.navigateBack()
                                }
                            )
                        }

                        VotingScreen.SETTINGS -> {
                            SettingsScreen(
                                viewModel = viewModel,
                                onBack = {
                                    viewModel.navigateBack()
                                }
                            )
                        }

                        VotingScreen.NOTIFICATIONS -> {
                            NotificationsScreen(
                                viewModel = viewModel,
                                onBack = {
                                    viewModel.navigateBack()
                                }
                            )
                        }

                        VotingScreen.RURAL_BOOTH -> {
                            RuralBoothScreen(
                                viewModel = viewModel,
                                onBack = {
                                    viewModel.navigateBack()
                                }
                            )
                        }

                        VotingScreen.OVERSEAS_NRI -> {
                            NriVotingScreen(
                                viewModel = viewModel,
                                onBack = {
                                    viewModel.navigateBack()
                                }
                            )
                        }

                        VotingScreen.ADMIN_PANEL -> {
                            AdminPanelScreen(
                                viewModel = viewModel,
                                onBack = {
                                    viewModel.navigateBack()
                                }
                            )
                        }

                        VotingScreen.BLOCKCHAIN_EXPLORER -> {
                            BlockchainExplorerScreen(
                                viewModel = viewModel,
                                onBack = {
                                    viewModel.navigateBack()
                                }
                            )
                        }

                        VotingScreen.WEB_PORTAL -> {
                            WebPortalScreen(
                                viewModel = viewModel,
                                onBack = {
                                    viewModel.navigateBack()
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}
