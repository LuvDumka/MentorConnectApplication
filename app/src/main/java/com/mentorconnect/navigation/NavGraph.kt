package com.mentorconnect.navigation

import android.content.Intent
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.mentorconnect.presentation.components.*
import com.mentorconnect.presentation.screens.auth.*
import com.mentorconnect.presentation.screens.availability.*
import com.mentorconnect.presentation.screens.booking.*
import com.mentorconnect.presentation.screens.chat.*
import com.mentorconnect.presentation.screens.home.*
import com.mentorconnect.presentation.screens.mentordetail.*
import com.mentorconnect.presentation.screens.onboarding.*
import com.mentorconnect.presentation.screens.profile.*
import com.mentorconnect.presentation.screens.search.*
import com.mentorconnect.presentation.screens.splash.SplashScreen
import com.mentorconnect.presentation.screens.videocall.VideoCallActivity
import com.mentorconnect.presentation.theme.BackgroundDark

@Composable
fun MentorConnectNavHost() {
    val navController = rememberNavController()
    val authViewModel: AuthViewModel = hiltViewModel()
    val authState by authViewModel.uiState.collectAsStateWithLifecycle()

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    // Determine if bottom nav should be shown
    val showBottomNav = currentRoute in listOf(
        Screen.MenteeHome.route, Screen.Search.route,
        Screen.MyBookings.route, Screen.Profile.route,
        Screen.MentorHome.route, Screen.SetAvailability.route,
        Screen.MentorSessions.route
    )

    val isMentor = authState.currentUser?.isMentor == true

    Scaffold(
        containerColor = BackgroundDark,
        bottomBar = {
            if (showBottomNav) {
                BottomNavBar(
                    items = if (isMentor) mentorNavItems else menteeNavItems,
                    currentRoute = currentRoute,
                    onItemClick = { route ->
                        navController.navigate(route) {
                            popUpTo(if (isMentor) Screen.MentorHome.route else Screen.MenteeHome.route) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                )
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Splash.route,
            modifier = Modifier.padding(
                bottom = if (showBottomNav) innerPadding.calculateBottomPadding()
                         else 0.dp
            )
        ) {
            // Splash
            composable(Screen.Splash.route) {
                SplashScreen(
                    onSplashFinished = {
                        val destination = when {
                            authState.isLoggedIn && !authState.needsOnboarding && authState.currentUser?.isMentor == true ->
                                Screen.MentorHome.route
                            authState.isLoggedIn && !authState.needsOnboarding ->
                                Screen.MenteeHome.route
                            authState.isLoggedIn && authState.needsOnboarding ->
                                Screen.RoleSelection.route
                            else -> Screen.Login.route
                        }
                        navController.navigate(destination) {
                            popUpTo(Screen.Splash.route) { inclusive = true }
                        }
                    }
                )
            }

            // Auth
            composable(Screen.Login.route) {
                LoginScreen(
                    uiState = authState,
                    onSignIn = authViewModel::signIn,
                    onNavigateToSignUp = {
                        navController.navigate(Screen.SignUp.route)
                    },
                    onClearError = authViewModel::clearError
                )

                // Navigate on successful login
                LaunchedEffect(authState.isLoggedIn, authState.needsOnboarding) {
                    if (authState.isLoggedIn && !authState.needsOnboarding) {
                        val dest = if (authState.currentUser?.isMentor == true)
                            Screen.MentorHome.route else Screen.MenteeHome.route
                        navController.navigate(dest) {
                            popUpTo(Screen.Login.route) { inclusive = true }
                        }
                    } else if (authState.isLoggedIn && authState.needsOnboarding) {
                        navController.navigate(Screen.RoleSelection.route) {
                            popUpTo(Screen.Login.route) { inclusive = true }
                        }
                    }
                }
            }

            composable(Screen.SignUp.route) {
                SignUpScreen(
                    uiState = authState,
                    onSignUp = authViewModel::signUp,
                    onNavigateToLogin = { navController.popBackStack() },
                    onClearError = authViewModel::clearError
                )

                LaunchedEffect(authState.isLoggedIn) {
                    if (authState.isLoggedIn && authState.needsOnboarding) {
                        navController.navigate(Screen.RoleSelection.route) {
                            popUpTo(Screen.SignUp.route) { inclusive = true }
                        }
                    }
                }
            }

            // Onboarding
            composable(Screen.RoleSelection.route) {
                RoleSelectionScreen(
                    onRoleSelected = { role ->
                        val dest = if (role == "mentor")
                            Screen.MentorProfileSetup.route
                        else Screen.MenteeProfileSetup.route
                        navController.navigate(dest)
                    }
                )
            }

            composable(Screen.MentorProfileSetup.route) {
                val onboardingVm: OnboardingViewModel = hiltViewModel()
                val onboardingState by onboardingVm.uiState.collectAsStateWithLifecycle()

                MentorProfileSetupScreen(
                    uiState = onboardingState,
                    initialName = authState.currentUser?.displayName ?: "",
                    onSave = onboardingVm::saveMentorProfile
                )

                LaunchedEffect(onboardingState.isComplete) {
                    if (onboardingState.isComplete) {
                        authViewModel.refreshUser()
                        navController.navigate(Screen.MentorHome.route) {
                            popUpTo(Screen.RoleSelection.route) { inclusive = true }
                        }
                    }
                }
            }

            composable(Screen.MenteeProfileSetup.route) {
                val onboardingVm: OnboardingViewModel = hiltViewModel()
                val onboardingState by onboardingVm.uiState.collectAsStateWithLifecycle()

                MenteeProfileSetupScreen(
                    uiState = onboardingState,
                    initialName = authState.currentUser?.displayName ?: "",
                    onSave = onboardingVm::saveMenteeProfile
                )

                LaunchedEffect(onboardingState.isComplete) {
                    if (onboardingState.isComplete) {
                        authViewModel.refreshUser()
                        navController.navigate(Screen.MenteeHome.route) {
                            popUpTo(Screen.RoleSelection.route) { inclusive = true }
                        }
                    }
                }
            }

            // ── Mentee Screens ─────────────────────────

            composable(Screen.MenteeHome.route) {
                val homeVm: HomeViewModel = hiltViewModel()
                val homeState by homeVm.uiState.collectAsStateWithLifecycle()
                val context = LocalContext.current

                HomeScreen(
                    uiState = homeState,
                    onMentorClick = { mentorId ->
                        navController.navigate(Screen.MentorDetail.createRoute(mentorId))
                    },
                    onSearchClick = { navController.navigate(Screen.Search.route) },
                    onBookingJoinCall = { booking ->
                        val intent = Intent(context, VideoCallActivity::class.java).apply {
                            putExtra(VideoCallActivity.EXTRA_ROOM_ID, booking.jitsiRoomId)
                            putExtra(VideoCallActivity.EXTRA_DISPLAY_NAME, homeState.currentUser?.displayName ?: "")
                        }
                        context.startActivity(intent)
                    },
                    onBookingChat = { booking ->
                        navController.navigate(Screen.Chat.createRoute(booking.id))
                    }
                )
            }

            composable(Screen.Search.route) {
                val searchVm: SearchViewModel = hiltViewModel()
                val searchState by searchVm.uiState.collectAsStateWithLifecycle()

                SearchScreen(
                    uiState = searchState,
                    onQueryChanged = searchVm::onQueryChanged,
                    onFilterExpertise = searchVm::filterByExpertise,
                    onMentorClick = { mentorId ->
                        navController.navigate(Screen.MentorDetail.createRoute(mentorId))
                    }
                )
            }

            composable(
                Screen.MentorDetail.route,
                arguments = listOf(navArgument("mentorId") { type = NavType.StringType })
            ) {
                val detailVm: MentorDetailViewModel = hiltViewModel()
                val detailState by detailVm.uiState.collectAsStateWithLifecycle()

                MentorDetailScreen(
                    uiState = detailState,
                    onBack = { navController.popBackStack() },
                    onBookSession = { mentorId ->
                        navController.navigate(Screen.Booking.createRoute(mentorId))
                    }
                )
            }

            composable(
                Screen.Booking.route,
                arguments = listOf(navArgument("mentorId") { type = NavType.StringType })
            ) {
                val bookingVm: BookingViewModel = hiltViewModel()
                val bookingState by bookingVm.bookingState.collectAsStateWithLifecycle()

                BookingScreen(
                    uiState = bookingState,
                    onBack = { navController.popBackStack() },
                    onDateSelected = bookingVm::selectDate,
                    onSlotSelected = bookingVm::selectSlot,
                    onNotesChanged = bookingVm::updateNotes,
                    onBook = bookingVm::bookSelectedSlot,
                    onBookingComplete = {
                        navController.navigate(Screen.MyBookings.route) {
                            popUpTo(Screen.MenteeHome.route)
                        }
                    }
                )
            }

            composable(Screen.MyBookings.route) {
                val bookingVm: BookingViewModel = hiltViewModel()
                val myBookingsState by bookingVm.myBookingsState.collectAsStateWithLifecycle()
                val context = LocalContext.current

                LaunchedEffect(Unit) { bookingVm.loadMyBookings() }

                MyBookingsScreen(
                    uiState = myBookingsState,
                    onJoinCall = { booking ->
                        val intent = Intent(context, VideoCallActivity::class.java).apply {
                            putExtra(VideoCallActivity.EXTRA_ROOM_ID, booking.jitsiRoomId)
                            putExtra(VideoCallActivity.EXTRA_DISPLAY_NAME, "User")
                        }
                        context.startActivity(intent)
                    },
                    onChat = { booking ->
                        navController.navigate(Screen.Chat.createRoute(booking.id))
                    },
                    onCancel = bookingVm::cancelBooking,
                    onComplete = bookingVm::completeBooking,
                    onReview = { /* TODO: Review dialog */ }
                )
            }

            // ── Mentor Screens ─────────────────────────

            composable(Screen.MentorHome.route) {
                val homeVm: HomeViewModel = hiltViewModel()
                val homeState by homeVm.uiState.collectAsStateWithLifecycle()
                val context = LocalContext.current

                MentorHomeScreen(
                    uiState = homeState,
                    onBookingJoinCall = { booking ->
                        val intent = Intent(context, VideoCallActivity::class.java).apply {
                            putExtra(VideoCallActivity.EXTRA_ROOM_ID, booking.jitsiRoomId)
                            putExtra(VideoCallActivity.EXTRA_DISPLAY_NAME, homeState.currentUser?.displayName ?: "")
                        }
                        context.startActivity(intent)
                    },
                    onBookingChat = { booking ->
                        navController.navigate(Screen.Chat.createRoute(booking.id))
                    },
                    onCompleteBooking = { booking ->
                        // Complete booking in ViewModel
                    }
                )
            }

            composable(Screen.SetAvailability.route) {
                val availVm: AvailabilityViewModel = hiltViewModel()
                val availState by availVm.uiState.collectAsStateWithLifecycle()

                SetAvailabilityScreen(
                    uiState = availState,
                    onDateSelected = availVm::selectDate,
                    onAddSlot = availVm::addSlot,
                    onRemoveSlot = availVm::removeSlot
                )
            }

            composable(Screen.MentorSessions.route) {
                val bookingVm: BookingViewModel = hiltViewModel()
                val myBookingsState by bookingVm.myBookingsState.collectAsStateWithLifecycle()
                val context = LocalContext.current

                LaunchedEffect(Unit) { bookingVm.loadMyBookings() }

                MyBookingsScreen(
                    uiState = myBookingsState,
                    onJoinCall = { booking ->
                        val intent = Intent(context, VideoCallActivity::class.java).apply {
                            putExtra(VideoCallActivity.EXTRA_ROOM_ID, booking.jitsiRoomId)
                            putExtra(VideoCallActivity.EXTRA_DISPLAY_NAME, "Mentor")
                        }
                        context.startActivity(intent)
                    },
                    onChat = { booking ->
                        navController.navigate(Screen.Chat.createRoute(booking.id))
                    },
                    onCancel = bookingVm::cancelBooking,
                    onComplete = bookingVm::completeBooking,
                    onReview = {}
                )
            }

            // ── Shared Screens ─────────────────────────

            composable(
                Screen.Chat.route,
                arguments = listOf(navArgument("bookingId") { type = NavType.StringType })
            ) {
                val chatVm: ChatViewModel = hiltViewModel()
                val chatState by chatVm.uiState.collectAsStateWithLifecycle()

                ChatScreen(
                    uiState = chatState,
                    onBack = { navController.popBackStack() },
                    onSendMessage = chatVm::sendMessage
                )
            }

            composable(Screen.Profile.route) {
                val profileVm: ProfileViewModel = hiltViewModel()
                val profileState by profileVm.uiState.collectAsStateWithLifecycle()

                ProfileScreen(
                    uiState = profileState,
                    onSignOut = {
                        profileVm.signOut {
                            navController.navigate(Screen.Login.route) {
                                popUpTo(0) { inclusive = true }
                            }
                        }
                    },
                    onEditProfile = {
                        // TODO: Navigate to edit profile screen
                    }
                )
            }
        }
    }
}
