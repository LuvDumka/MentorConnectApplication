package com.mentorconnect.navigation

/**
 * Sealed class defining all navigation routes in the app.
 */
sealed class Screen(val route: String) {
    data object Splash : Screen("splash")
    data object Login : Screen("login")
    data object SignUp : Screen("signup")
    data object RoleSelection : Screen("role_selection")
    data object MentorProfileSetup : Screen("mentor_profile_setup")
    data object MenteeProfileSetup : Screen("mentee_profile_setup")

    // Mentee screens
    data object MenteeHome : Screen("mentee_home")
    data object Search : Screen("search")
    data object MentorDetail : Screen("mentor_detail/{mentorId}") {
        fun createRoute(mentorId: String) = "mentor_detail/$mentorId"
    }
    data object Booking : Screen("booking/{mentorId}") {
        fun createRoute(mentorId: String) = "booking/$mentorId"
    }
    data object MyBookings : Screen("my_bookings")

    // Mentor screens
    data object MentorHome : Screen("mentor_home")
    data object SetAvailability : Screen("set_availability")
    data object MentorSessions : Screen("mentor_sessions")

    // Shared screens
    data object Chat : Screen("chat/{bookingId}") {
        fun createRoute(bookingId: String) = "chat/$bookingId"
    }
    data object VideoCall : Screen("video_call/{bookingId}/{roomId}") {
        fun createRoute(bookingId: String, roomId: String) = "video_call/$bookingId/$roomId"
    }
    data object Profile : Screen("profile")
    data object EditProfile : Screen("edit_profile")
}
