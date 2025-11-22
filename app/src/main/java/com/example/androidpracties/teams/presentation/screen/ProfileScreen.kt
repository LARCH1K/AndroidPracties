package com.example.androidpracties.teams.presentation.screen

import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.PictureAsPdf
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.androidpracties.EditProfile
import com.example.androidpracties.navigation.Route
import com.example.androidpracties.navigation.TopLevelBackStack
import com.example.androidpracties.teams.domain.model.UserProfile
import com.example.androidpracties.teams.presentation.viewModel.UserProfileViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(
    topLevelBackStack: TopLevelBackStack<Route>,
    viewModel: UserProfileViewModel = org.koin.compose.viewmodel.koinViewModel()
) {
    val profile by viewModel.userProfile.collectAsState()
    val context = LocalContext.current
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Профиль") },
                actions = {
                    IconButton(onClick = { topLevelBackStack.add(EditProfile) }) {
                        Icon(Icons.Default.Edit, contentDescription = "Редактировать")
                    }
                }
            )
        }
    ) { padding ->
        ProfileContent(
            userProfile = profile,
            onResumeClick = {
                if (profile.resumeUrl?.isNotBlank() == true) openFile(
                    context,
                    profile.resumeUrl.toString()
                )
            },
            modifier = Modifier.padding(padding)
        )
    }
}

@Composable
private fun ProfileContent(
    userProfile: UserProfile,
    onResumeClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        if (userProfile.avatarUri?.isNotBlank() == true) {
            AsyncImage(
                model = userProfile.avatarUri,
                contentDescription = "Аватар",
                modifier = Modifier
                    .size(100.dp)
                    .background(Color.LightGray, CircleShape),
                contentScale = ContentScale.Crop
            )
        }
        Text(userProfile.fullName.takeIf { it.isNotBlank() } ?: "ФИО не заполнено",
            style = MaterialTheme.typography.titleLarge
        )

        Spacer(Modifier.height(8.dp))
        Text(
            "Время любимой пары: " + (userProfile.favoritePairTime.takeIf {
                it?.isNotBlank() ?: false
            } ?: "не установлено"),
            style = MaterialTheme.typography.bodyMedium
        )

        Text(userProfile.jobTitle.toString(), style = MaterialTheme.typography.bodyLarge)
        Row {
            if (userProfile.resumeUrl?.isNotBlank() == true) {
                Button(onClick = onResumeClick) {
                    Icon(Icons.Filled.PictureAsPdf, contentDescription = "Открыть резюме")
                    Spacer(Modifier.width(8.dp))
                    Text("Резюме")
                }
            }
        }
    }
}

private fun openFile(context: Context, url: String) {
    val intent = Intent(Intent.ACTION_VIEW)
    intent.setDataAndType(Uri.parse(url), "application/pdf")
    intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_GRANT_READ_URI_PERMISSION
    context.startActivity(Intent.createChooser(intent, "Открыть файл"))
}
