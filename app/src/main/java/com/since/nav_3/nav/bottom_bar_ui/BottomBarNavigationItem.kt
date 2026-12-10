package com.since.nav_3.nav.bottom_bar_ui

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.navigation3.runtime.NavKey
import com.since.nav_3.nav.root.BottomGraph

data class BottomBarNavigationItem(
    val selectedIcon: ImageVector,
    val unSelectedIcon: ImageVector,
    val label: String
)

val TOP_LEVEL_ROUTE = mapOf(

    BottomGraph.HomeTab to BottomBarNavigationItem(
        selectedIcon = Icons.Filled.Home,
        unSelectedIcon = Icons.Outlined.Home,
        label = "Home"
    ),
    BottomGraph.SearchTab to BottomBarNavigationItem(
        selectedIcon = Icons.Filled.Search,
        unSelectedIcon = Icons.Outlined.Search,
        label = "Search"
    ),
    BottomGraph.SettingTab to BottomBarNavigationItem(
        selectedIcon = Icons.Filled.Settings,
        unSelectedIcon = Icons.Outlined.Settings,
        label = "Setting"
    )

)


@Composable
fun BottomNavigationUi(
    selectedTab: NavKey,
    onClick : (NavKey) -> Unit
) {


    BottomAppBar {
        TOP_LEVEL_ROUTE.forEach { (root, item) ->
            NavigationBarItem(
                selected = selectedTab==root,
                icon = {
                    Icon(
                        imageVector = if(root==selectedTab) item.selectedIcon else item.unSelectedIcon,
                        contentDescription = null
                    )
                },
                label = {
                    Text(
                        text = item.label,
                        style= TextStyle(
                            fontWeight = FontWeight.SemiBold
                        )
                    )
                },
                onClick = {
                    onClick(root)
                }
            )

        }
    }

}