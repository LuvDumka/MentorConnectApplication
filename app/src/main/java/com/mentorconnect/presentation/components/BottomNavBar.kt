package com.mentorconnect.presentation.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.mentorconnect.presentation.theme.*

data class BottomNavItem(
    val route: String,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
)

val menteeNavItems = listOf(
    BottomNavItem("mentee_home", "Home", Icons.Filled.Home, Icons.Outlined.Home),
    BottomNavItem("search", "Search", Icons.Filled.Search, Icons.Outlined.Search),
    BottomNavItem("my_bookings", "Bookings", Icons.Filled.CalendarMonth, Icons.Outlined.CalendarMonth),
    BottomNavItem("profile", "Profile", Icons.Filled.Person, Icons.Outlined.Person),
)

val mentorNavItems = listOf(
    BottomNavItem("mentor_home", "Dashboard", Icons.Filled.Dashboard, Icons.Outlined.Dashboard),
    BottomNavItem("set_availability", "Availability", Icons.Filled.EditCalendar, Icons.Outlined.EditCalendar),
    BottomNavItem("mentor_sessions", "Sessions", Icons.Filled.Groups, Icons.Outlined.Groups),
    BottomNavItem("profile", "Profile", Icons.Filled.Person, Icons.Outlined.Person),
)

@Composable
fun BottomNavBar(
    items: List<BottomNavItem>,
    currentRoute: String?,
    onItemClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    NavigationBar(
        modifier = modifier,
        containerColor = SurfaceContainerDark,
        contentColor = OnSurfaceDark,
        tonalElevation = 0.dp
    ) {
        items.forEach { item ->
            val selected = currentRoute == item.route
            val iconTint by animateColorAsState(
                targetValue = if (selected) PrimaryDark else OnSurfaceVariantDark,
                label = "navIconColor"
            )

            NavigationBarItem(
                selected = selected,
                onClick = { onItemClick(item.route) },
                icon = {
                    Icon(
                        imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                        contentDescription = item.label,
                        tint = iconTint
                    )
                },
                label = {
                    Text(
                        text = item.label,
                        style = MaterialTheme.typography.labelSmall,
                        color = iconTint
                    )
                },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = PrimaryDark,
                    selectedTextColor = PrimaryDark,
                    unselectedIconColor = OnSurfaceVariantDark,
                    unselectedTextColor = OnSurfaceVariantDark,
                    indicatorColor = PrimaryContainer
                )
            )
        }
    }
}
