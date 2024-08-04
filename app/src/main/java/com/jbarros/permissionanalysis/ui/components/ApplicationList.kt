package com.jbarros.permissionanalysis.ui.components

import android.graphics.drawable.ColorDrawable
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.jbarros.permissionanalysis.R
import com.jbarros.permissionanalysis.domain.model.Application
import com.jbarros.permissionanalysis.ui.main.MainDestinations
import com.jbarros.permissionanalysis.ui.theme.PermissionAnalysisTheme

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun ApplicationList(
    modifier: Modifier = Modifier,
    apps: List<Application>,
    onSelectedApp: (app: Application) -> Unit,
    onNavigate: (MainDestinations) -> Unit
) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(1), modifier = modifier.fillMaxSize()
    ) {
        val sortedApps = apps.sortedBy { it.appName }
        items(items = sortedApps) { app ->
                ApplicationCard(
                modifier = Modifier.padding(10.dp), app = app, onSelectedApp = onSelectedApp, onNavigate = onNavigate
            )
        }


    }
}

@Composable
fun FakeApplicationList() {
    val context = LocalContext.current
    PermissionAnalysisTheme() {
        val apps = listOf(Application(
            id = 1,
            appIcon = ContextCompat.getDrawable(context, R.drawable.ic_launcher_foreground) ?: ColorDrawable(1),
            appName = "Facebook",
            packageName = "facebook.org",
        ),Application(
            id = 2,
            appIcon = ContextCompat.getDrawable(context, R.drawable.ic_launcher_foreground) ?: ColorDrawable(1),
            appName = "Facebook",
            packageName = "facebook.org",
        ),Application(
            id = 3,
            appIcon = ContextCompat.getDrawable(context, R.drawable.ic_launcher_foreground) ?: ColorDrawable(1),
            appName = "Facebook",
            packageName = "facebook.org",
        ),Application(
            id = 4,
            appIcon = ContextCompat.getDrawable(context, R.drawable.ic_launcher_foreground) ?: ColorDrawable(1),
            appName = "Facebook",
            packageName = "facebook.org",
        ))
        ApplicationList(apps = apps, onSelectedApp = {}, onNavigate = {})
    }
}
@Composable
@Preview
fun ApplicationListPreview() {
    FakeApplicationList()
}