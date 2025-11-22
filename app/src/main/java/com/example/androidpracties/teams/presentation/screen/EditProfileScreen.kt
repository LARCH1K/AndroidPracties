package com.example.androidpracties.teams.presentation.screen

import android.app.AlarmManager
import android.app.PendingIntent
import android.app.TimePickerDialog
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.provider.Settings
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.net.toUri
import coil.compose.AsyncImage
import com.example.androidpracties.core.FileUtils
import com.example.androidpracties.core.isValidTime
import com.example.androidpracties.core.scheduleNotification
import com.example.androidpracties.navigation.TopLevelBackStack
import com.example.androidpracties.teams.presentation.receiver.PairNotificationReceiver
import com.example.androidpracties.teams.presentation.viewModel.UserProfileViewModel
import org.koin.androidx.compose.koinViewModel
import java.util.Calendar

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditProfileScreen(
    topLevelBackStack: TopLevelBackStack<*>,
    viewModel: UserProfileViewModel = koinViewModel(),
    onDone: () -> Unit
) {
    val context = LocalContext.current
    val profile by viewModel.userProfile.collectAsState()
    val initKey = profile
    var fullName by remember(initKey) { mutableStateOf(profile.fullName) }
    var jobTitle by remember(initKey) { mutableStateOf(profile.jobTitle ?: "") }
    var resumeUrl by remember(initKey) { mutableStateOf(profile.resumeUrl ?: "") }
    var avatarUri by remember(initKey) { mutableStateOf(profile.avatarUri?.toUri()) }
    var tempCameraUri by remember { mutableStateOf<Uri?>(null) }
    var showChooser by remember { mutableStateOf(false) }
    var pendingAction by remember { mutableStateOf<(() -> Unit)?>(null) }
    var favoritePairTime by rememberSaveable { mutableStateOf(profile.favoritePairTime ?: "") }
    var timeError by remember { mutableStateOf(false) }

    val pickGalleryLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.GetContent()
    ) { uri ->
        uri?.let { avatarUri = it }
    }

    val takePhotoLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.TakePicture()
    ) { success ->
        if (success) avatarUri = tempCameraUri
        tempCameraUri = null
    }

    val requestPermissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            pendingAction?.invoke()
        }
        pendingAction = null
    }

    val calendar = Calendar.getInstance()
    val timePickerDialog = TimePickerDialog(
        context,
        { _, hour, minute ->
            favoritePairTime = String.format("%02d:%02d", hour, minute)
            timeError = false
        },
        calendar.get(Calendar.HOUR_OF_DAY),
        calendar.get(Calendar.MINUTE),
        true
    )

    fun onGalleryClick() {
        pendingAction = { pickGalleryLauncher.launch("image/*") }
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.TIRAMISU) {
            requestPermissionLauncher.launch(android.Manifest.permission.READ_MEDIA_IMAGES)
        } else {
            requestPermissionLauncher.launch(android.Manifest.permission.READ_EXTERNAL_STORAGE)
        }
    }

    fun onCameraClick() {
        pendingAction = {
            val uri = FileUtils.createTempImageUri(context)
            tempCameraUri = uri
            takePhotoLauncher.launch(uri)
        }
        requestPermissionLauncher.launch(android.Manifest.permission.CAMERA)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Редактировать профиль") },
                navigationIcon = {
                    IconButton(onClick = onDone) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Назад")
                    }
                },
                actions = {
                    TextButton(onClick = {
                        val finalProfile = profile.copy(
                            fullName = fullName,
                            jobTitle = jobTitle.ifBlank { null },
                            resumeUrl = resumeUrl.ifBlank { null },
                            avatarUri = avatarUri?.toString(),
                            favoritePairTime = favoritePairTime
                        )
                        viewModel.saveProfile(finalProfile)
                        if (isValidTime(favoritePairTime)) {
                            scheduleNotification(context, fullName, favoritePairTime)
                        }
                        onDone()
                    },
                        enabled = fullName.isNotBlank() && !timeError && isValidTime(
                            favoritePairTime
                        )
                    ) { Text("Готово") }
                }
            )
        }
    ) { padding ->
        Column(
            Modifier
                .padding(padding)
                .padding(16.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(120.dp)
                    .align(Alignment.CenterHorizontally)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.surfaceVariant)
                    .clickable { showChooser = true },
                contentAlignment = Alignment.Center
            ) {
                if (avatarUri != null) AsyncImage(model = avatarUri, contentDescription = "Avatar")
                else Text("A", style = MaterialTheme.typography.titleLarge)
            }

            Spacer(Modifier.height(16.dp))

            OutlinedTextField(
                value = fullName,
                onValueChange = { fullName = it },
                label = { Text("ФИО") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(8.dp))
            OutlinedTextField(
                value = jobTitle,
                onValueChange = { jobTitle = it },
                label = { Text("Должность") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(8.dp))
            OutlinedTextField(
                value = resumeUrl,
                onValueChange = { resumeUrl = it },
                label = { Text("Ссылка на резюме") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(8.dp))
            OutlinedTextField(
                value = favoritePairTime,
                onValueChange = {
                    favoritePairTime = it
                    timeError = !isValidTime(it)
                },
                isError = timeError,
                label = { Text("Время любимой пары (HH:mm)") },
                modifier = Modifier.fillMaxWidth(),
                trailingIcon = {
                    IconButton(onClick = { timePickerDialog.show() }) {
                        Icon(Icons.Default.AccessTime, contentDescription = "Выбрать время")
                    }
                },
                supportingText = {
                    if (timeError) Text("Введите время в формате HH:mm", color = MaterialTheme.colorScheme.error)
                }
            )
        }

        if (showChooser) {
            AlertDialog(
                onDismissRequest = { showChooser = false },
                title = { Text("Выберите аватар") },
                text = {
                    Column {
                        Text(
                            "Галерея",
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    showChooser = false
                                    onGalleryClick()
                                }
                                .padding(16.dp)
                        )
                        Text(
                            "Камера",
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    showChooser = false
                                    onCameraClick()
                                }
                                .padding(16.dp)
                        )
                    }
                },
                confirmButton = {},
                dismissButton = {}
            )
        }
    }
}
