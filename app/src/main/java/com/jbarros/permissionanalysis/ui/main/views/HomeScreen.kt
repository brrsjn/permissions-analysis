package com.jbarros.permissionanalysis.ui.main.views

import android.graphics.drawable.ColorDrawable
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.jbarros.permissionanalysis.R
import com.jbarros.permissionanalysis.domain.model.Application
import com.jbarros.permissionanalysis.services.SchedulerRiskAnalysisService
import com.jbarros.permissionanalysis.ui.components.ApplicationList
import com.jbarros.permissionanalysis.ui.components.StartAnalysisButton
import com.jbarros.permissionanalysis.ui.main.MainDestinations
import com.jbarros.permissionanalysis.ui.main.interaction.ApplicationEvent
import com.jbarros.permissionanalysis.ui.main.interaction.ApplicationState
import com.jbarros.permissionanalysis.ui.theme.PermissionAnalysisTheme

@Composable
fun HomeScreen(
    onNavigate: (MainDestinations) -> Unit,
    applicationState: ApplicationState,
    onSelectedApp: (Application) -> Unit,
    onSelectNewRiskAnalysisToAllApps: () -> Unit
) {
//    val title
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        backgroundColor = Color(103, 132, 164),
        topBar = {
            TopAppBar(
                backgroundColor = Color(12, 45, 87, 255),
                contentColor = Color.White,
                title = {
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(end = 10.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Aplicaciones detectadas (${applicationState.applications.size})",
                            color = Color.White
                        )
                        Icon(
                            imageVector = Icons.Default.Refresh,
                            contentDescription = "Info Icon",
                            modifier = Modifier.clickable { onSelectNewRiskAnalysisToAllApps() },
                            tint = Color.White
                        )
                    }
                }
            )
        }
    ) {
        SchedulerRiskAnalysisService.scheduleJob(LocalContext.current)

        Column(modifier = Modifier.padding(it)) {
            ApplicationList(
                modifier = Modifier.padding(it),
                apps = applicationState.applications,
                onSelectedApp = onSelectedApp, onNavigate = onNavigate
            )
        }
    }
}

@Composable
fun FakeHomeScreen() {
    val context = LocalContext.current
    val apps = listOf(Application(
        id = 1,
        appIcon = ContextCompat.getDrawable(context, R.drawable.ic_launcher_foreground) ?: ColorDrawable(1),
        appName = "Discord",
    ),Application(
        id = 2,
        appIcon = ContextCompat.getDrawable(context, R.drawable.ic_launcher_foreground) ?: ColorDrawable(1),
        appName = "Asistente",
    ),Application(
        id = 3,
        appIcon = ContextCompat.getDrawable(context, R.drawable.ic_launcher_foreground) ?: ColorDrawable(1),
        appName = "Beat",
    ),Application(
        id = 4,
        appIcon = ContextCompat.getDrawable(context, R.drawable.ic_launcher_foreground) ?: ColorDrawable(1),
        appName = "Brújula",
    ))
    PermissionAnalysisTheme {
        HomeScreen(
            onNavigate = {},
            applicationState = ApplicationState(applications = apps),
            onSelectedApp = {},
            onSelectNewRiskAnalysisToAllApps = {}
        )
    }
}


@Preview
@Composable
fun HomeScreenPreview() {
    FakeHomeScreen()
}