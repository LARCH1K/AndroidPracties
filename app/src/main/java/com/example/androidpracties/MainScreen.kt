package com.example.androidpracties

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Face
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.DialogProperties
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberSavedStateNavEntryDecorator
import androidx.navigation3.scene.DialogSceneStrategy
import androidx.navigation3.ui.NavDisplay
import com.example.androidpracties.navigation.Route
import com.example.androidpracties.navigation.TopLevelBackStack
import com.example.androidpracties.teams.presentation.model.TeamUiModel
import com.example.androidpracties.teams.presentation.screen.EditProfileScreen
import com.example.androidpracties.teams.presentation.screen.FavoriteTeamsScreen
import com.example.androidpracties.teams.presentation.screen.ProfileScreen
import com.example.androidpracties.teams.presentation.screen.TeamDetailsScreen
import com.example.androidpracties.teams.presentation.screen.TeamListScreen
import org.koin.java.KoinJavaComponent.inject

interface TopLevelRoute : Route {
    val icon: ImageVector
}

data object Teams : TopLevelRoute {
    override val icon = Icons.Default.Face
}

data object Favorites : TopLevelRoute {
    override val icon = Icons.AutoMirrored.Filled.List
}

data object Profile : TopLevelRoute {
    override val icon = Icons.Default.Person
}

data object EditProfile : TopLevelRoute {
    override val icon = Icons.Default.Edit
}

data class TeamDetails(val teamId: String, val team: TeamUiModel? = null) : Route

@Composable
fun MainScreen() {
    val topLevelBackStack by inject<TopLevelBackStack<Route>>(clazz = TopLevelBackStack::class.java)
    val dialogStrategy = remember { DialogSceneStrategy<Route>() }

    Scaffold(
        bottomBar = {
            NavigationBar(
                modifier = Modifier.height(100.dp),
                containerColor = Color.White
            ) {
                listOf(Teams, Favorites, Profile).forEach { route ->
                    NavigationBarItem(
                        icon = { Icon(route.icon, null) },
                        label = { Text(route::class.simpleName ?: "") },
                        selected = topLevelBackStack.topLevelKey == route,
                        onClick = { topLevelBackStack.addTopLevel(route) }
                    )
                }
            }
        }
    ) { padding ->
        NavDisplay(
            backStack = topLevelBackStack.backStack,
            onBack = { topLevelBackStack.removeLast() },
            modifier = Modifier.padding(padding),
            sceneStrategy = dialogStrategy,
            entryDecorators = listOf(
                rememberSavedStateNavEntryDecorator(),
                rememberViewModelStoreNavEntryDecorator()
            ),
            entryProvider = entryProvider {
                entry<Teams> {
                    TeamListScreen(topLevelBackStack)
                }

                entry<TeamDetails>(
                    metadata = DialogSceneStrategy.dialog(DialogProperties())
                ) {
                    TeamDetailsScreen(it.teamId, it.team)
                }

                entry<Favorites> {
                    FavoriteTeamsScreen(topLevelBackStack)
                }

                entry<EditProfile> {
                    EditProfileScreen(
                        topLevelBackStack = topLevelBackStack,
                        onDone = { topLevelBackStack.removeLast() }
                    )
                }

                entry<Profile> {
                    ProfileScreen(topLevelBackStack = topLevelBackStack)
                }
            }
        )
    }
}

@Composable
fun PlaceholderScreen(text: String) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White),
        contentAlignment = Alignment.Center
    ) {
        Text(text = text, color = Color.Black)
    }
}
