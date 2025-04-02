package com.jbarros.permissionanalysis.ui.main.views

import android.Manifest.permission.READ_EXTERNAL_STORAGE
import android.app.Activity
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.content.Intent
import android.graphics.drawable.ColorDrawable
import android.net.Uri
import android.os.Build
import android.os.Environment
import android.provider.Settings
import android.widget.Toast
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.material.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.substring
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.app.ActivityCompat
import androidx.core.app.NotificationCompat
import androidx.core.content.ContextCompat
import androidx.core.content.FileProvider
import androidx.core.graphics.drawable.toBitmap
import com.jbarros.permissionanalysis.R
import com.jbarros.permissionanalysis.domain.model.*
import com.jbarros.permissionanalysis.ui.components.ApplicationDetailComponent

import com.jbarros.permissionanalysis.ui.main.LoadingScreen
import com.jbarros.permissionanalysis.ui.main.MainDestinations
import com.jbarros.permissionanalysis.ui.main.interaction.ApplicationState
import com.jbarros.permissionanalysis.ui.theme.PermissionAnalysisTheme
import org.intellij.lang.annotations.JdkConstants.HorizontalAlignment
import java.io.File
import java.io.FileInputStream
import java.io.FileOutputStream
import java.io.IOException
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import androidx.compose.runtime.LaunchedEffect
import com.jbarros.permissionanalysis.ui.main.interaction.ApplicationEvent

@Composable
fun ApplicationDetailScreen(
    onNavigate: (MainDestinations) -> Unit,
    applicationState: ApplicationState,
    onSelectNewRiskAnalysis: () -> Unit,
    onSelectPermissionChange: () -> Unit,
    onSelectPermissionView: () -> Unit,
    onSelectDownloadReport: () -> Unit,
    onRiskAnalysisSelect: () -> Unit,
    onDescriptionsSelect: () -> Unit,
) {
    val context = LocalContext.current
    LaunchedEffect(Unit) {
        onRiskAnalysisSelect()
        onSelectPermissionChange()
        onDescriptionsSelect()
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        backgroundColor = Color(103, 132, 164),
        contentColor = Color.White,
        bottomBar = {
            BottomAppBar(
                backgroundColor = Color(103, 132, 164),
                content = {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(6.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Column(
                            modifier = Modifier
                                .weight(0.5f)
                                .padding(6.dp),
                            horizontalAlignment = Alignment.Start
                        ) {
                            val buttonHeight = 40.dp
                            Row(
                                modifier = Modifier
                                    .weight(1f)
                                    .clickable { onNavigate(MainDestinations.HomeScreen) },
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .height(buttonHeight)
                                        .clip(
                                            RoundedCornerShape(
                                                topStart = 8.dp,
                                                bottomStart = 8.dp
                                            )
                                        )
                                        .background(Color(71, 85, 114))
                                        .padding(horizontal = 8.dp),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.ArrowBack,
                                        contentDescription = "Flecha hacia la izquierda",
                                        tint = Color.White
                                    )
                                }
                                Box(
                                    modifier = Modifier
                                        .height(buttonHeight)
                                        .clip(RoundedCornerShape(topEnd = 8.dp, bottomEnd = 8.dp))
                                        .background(Color(74, 114, 157))
                                        .weight(0.7f),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text("Volver")
                                }
                            }
//                            IconButton(onClick = { onNavigate(MainDestinations.HomeScreen) }) {
//                                Row {
//                                    Icon(Icons.Default.ArrowBack, contentDescription = "Volver")
//                                    Spacer(modifier = Modifier.width(4.dp))
//                                    Text("Volver")
//                                }
//                            }
                        }
                        Column(
                            modifier = Modifier
                                .weight(0.5f)
                                .padding(6.dp),
                            horizontalAlignment = Alignment.End
                        ) {
                            CustomAlertDialogUpdatePermission(context = context, packageName = applicationState.selectedApplication.packageName)
                        }
                    }
                }
            )
        }
    ) {
        if (!applicationState.loadingApplicationDetailScreen) {
            LoadingScreen()
        } else {
            var circleColor = Color(255,0,0)
            var severityText = "Peligro"

            if (applicationState.selectedPermissionAnalysis.riskScoreRequested == 0) {
                circleColor = Color(0, 255, 0)
                severityText = "Sin riesgo"
            }
            else if (applicationState.selectedPermissionAnalysis.riskScoreRequested == 1) {
                circleColor = Color(0, 255, 0)
                severityText = "Muy bajo"
            }
            else if (applicationState.selectedPermissionAnalysis.riskScoreRequested == 2) {
                circleColor = Color.Cyan
                severityText = "Bajo"
            }
            else if (applicationState.selectedPermissionAnalysis.riskScoreRequested == 3) {
                circleColor = Color.Yellow
                severityText = "Medio"
            }
            else if (applicationState.selectedPermissionAnalysis.riskScoreRequested == 4) {
                circleColor = Color.Magenta
                severityText = "Alto"
            }
            else if (applicationState.selectedPermissionAnalysis.riskScoreRequested >= 5) {
                circleColor = Color.Red
                severityText = "Muy alto"
            }

            Column(
                modifier = Modifier
                    .padding(16.dp)
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState()), // Añadir el desplazamiento vertical
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    modifier = Modifier.padding(10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Image(
                        bitmap = applicationState.selectedApplication.appIcon.toBitmap()
                            .asImageBitmap(),
                        contentDescription = null,
                        modifier = Modifier
                            .size(70.dp)
                            .padding(end = 10.dp)
                    )
                    Column(
                        modifier = Modifier.weight(1f) // Esto permite que el texto ocupe todo el espacio disponible
                    ) {
                        Row(
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = "ID: ${applicationState.selectedApplication.id}",
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            CustomAlertDialogGoToAppStore(applicationState.selectedApplication.packageName)
                        }
                        Text(
                            text = applicationState.selectedApplication.appName,
                            fontWeight = FontWeight.Bold,
                            fontSize = 24.sp,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Row(

                        ) {
                            Column(
                                Modifier.weight(0.5f)
                            ) {
                                Row(
                                    horizontalArrangement = Arrangement.spacedBy(5.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column(
                                        verticalArrangement = Arrangement.Center
                                    ) {
                                        Box(
                                            modifier = Modifier
                                                .size(15.dp)
                                                .background(circleColor, CircleShape)
                                        )
                                    }
                                    Column(
                                        verticalArrangement = Arrangement.Center
                                    ) {
                                        Text(text = severityText)
                                    }
                                }

                            }
                            Column(
                                Modifier.weight(0.5f),
                                horizontalAlignment = Alignment.End
                            ) {
                                Text(text = formatDate(applicationState.selectedApplication.createdAt))
                            }
                        }
//                        Text(
//                            text = applicationState.selectedApplication.packageName,
//                            maxLines = 3,
//                            overflow = TextOverflow.Ellipsis
//                        )
                    }
                }
                Text(
                    text = "Paquete: ${applicationState.selectedApplication.packageName}",
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = "Último análisis: ${formatDate(applicationState.selectedPermissionAnalysis.createdAt)}",
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(8.dp))
                ) {
                    Row(
                        modifier = Modifier
                            .background(Color(74, 114, 157))
                            .fillMaxWidth()
                            .padding(vertical = 4.dp, horizontal = 12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(text = "Análisis", fontSize = 28.sp, modifier = Modifier.padding(end = 4.dp))
                            Text(
                                text = if (applicationState.selectedSensitiveDataCategoryAndPermission.size == 1) {
                                    "(${applicationState.selectedSensitiveDataCategoryAndPermission.size} permiso)"
                                } else {
                                    "(${applicationState.selectedSensitiveDataCategoryAndPermission.size} permisos)"
                                },
                                fontSize = 18.sp
                            )
                        }
                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Default.Refresh,
                                contentDescription = "Refrescar",
                                tint = Color.White,
                                modifier = Modifier
                                    .size(28.dp)
                                    .clickable { onSelectNewRiskAnalysis() },
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Icon(
                                imageVector = Icons.Default.Share,
                                contentDescription = "Compartir",
                                tint = Color.White,
                                modifier = Modifier
                                    .size(28.dp)
                                    .clickable { onSelectDownloadReport() },
                            )
                        }
                    }
                    Row(
                        modifier = Modifier
                            .background(Color(48, 62, 77))
                            .fillMaxWidth()
                            .height(500.dp)
                            .verticalScroll(rememberScrollState())
                            .padding(vertical = 4.dp, horizontal = 12.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(8.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                ) {
                                    val countNonNoCategory = applicationState.selectedSensitiveDataCategoryAndPermission
                                        .filter { it.sensitiveDataCategoryName != "no-category" }
                                        .size
                                    Text(
                                        text = "De riesgo",
                                        fontSize = 24.sp,
                                        color = Color.White,
                                        textDecoration = TextDecoration.Underline,
                                        modifier = Modifier.padding(end = 2.dp)
                                    )
                                    Text(
                                        text = if (countNonNoCategory == 1) {
                                            "($countNonNoCategory sensible)"
                                        } else {
                                            "($countNonNoCategory sensibles)"
                                        },
                                        fontSize = 16.sp,
                                        color = Color.White,
                                        modifier = Modifier.padding(end = 4.dp)
                                    )
                                }
                                CustomAlertDialogRiskInfo()
                            }
                            Column(
                                modifier = Modifier.padding(8.dp)
                            ) {
                                val sortedList = applicationState.selectedSensitiveDataCategoryAndPermission
                                    .sortedWith(compareByDescending { it.sensitiveDataCategoryName != "no-category" })
                                if (sortedList.isEmpty()) {
                                    Text(text = "No se han brindado permisos a la aplicación, ${applicationState.selectedSensitiveDataCategoryAndPermission.size}")
                                } else {
                                    for ((index, i) in sortedList.withIndex()) {
                                        Row(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .background(if (index % 2 == 0) Color(50, 73, 97) else Color(60, 91, 125))
                                                .padding(all = 4.dp),
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.SpaceBetween,
                                        ) {
                                            val permissionName = i.permissionName
                                            val formattedPermissionName = if (permissionName.startsWith("android.permission.")) {
                                                permissionName.replaceFirst("android.permission.", "a.p. - ")
                                            } else {
                                                permissionName
                                            }
                                            val textWidth = if (i.sensitiveDataCategoryName != "no-category") {
                                                0.88f
                                            } else {
                                                1f
                                            }
                                            Text(
                                                text = formattedPermissionName,
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis,
                                                style = TextStyle(color = Color.White),
                                                modifier = Modifier.fillMaxWidth(textWidth)
                                            )
                                            if (i.sensitiveDataCategoryName != "no-category") {
                                                Icon(
                                                    imageVector = Icons.Default.Warning,
                                                    contentDescription = "Warning icon",
                                                    tint = Color.Yellow,
                                                    modifier = Modifier.padding(start = 8.dp)
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                            Text(
                                text = "Por descripción",
                                fontSize = 24.sp,
                                color = Color.White,
                                textDecoration = TextDecoration.Underline
                            )
                            Column(
                                modifier = Modifier.padding(8.dp)
                            ) {

                                val descriptions = applicationState.applicationDescriptions
                                DescriptionsRow("Almacenamiento", descriptions.STORAGE, Color(60, 91, 125))
                                DescriptionsRow("Contactos", descriptions.CONTACTS, Color(50, 73, 97))
                                DescriptionsRow("Ubicación", descriptions.LOCATION, Color(60, 91, 125))
                                DescriptionsRow("Cámara", descriptions.CAMERA, Color(50, 73, 97))
                                DescriptionsRow("Micrófono", descriptions.MICROPHONE, Color(60, 91, 125))
                                DescriptionsRow("SMS", descriptions.SMS, Color(50, 73, 97))
                                DescriptionsRow("Registro de llamadas", descriptions.CALL_LOG, Color(60, 91, 125))
                                DescriptionsRow("Teléfono", descriptions.PHONE, Color(50, 73, 97))
                                DescriptionsRow("Calendario", descriptions.CALENDAR, Color(60, 91, 125))
                                DescriptionsRow("Configuraciones", descriptions.SETTINGS, Color(50, 73, 97))
                                DescriptionsRow("Tareas", descriptions.TASKS, Color(60, 91, 125))
                            }
                            Text(
                                text = "Historial de cambios",
                                fontSize = 24.sp,
                                color = Color.White,
                                textDecoration = TextDecoration.Underline
                            )
                            Column(
                                modifier = Modifier.padding(8.dp)
                            ) {
                                if (applicationState.permissionChanges.isEmpty()) {
                                    Text(text = "No hay cambios en los permisos desde que la aplicación fue instalada")
                                } else {
                                    Column{
                                        for ((index, i) in applicationState.permissionChanges.withIndex()) {
                                            val permissionName = i.name
                                            val formattedPermissionName = if (permissionName.startsWith("android.permission.")) {
                                                permissionName.replaceFirst("android.permission.", "a.p. - ")
                                            } else {
                                                permissionName
                                            }
                                            Row(
                                                modifier = Modifier
                                                    .fillMaxWidth()
                                                    .background(if (index % 2 == 0) Color(50, 73, 97) else Color(60, 91, 125))
                                                    .padding(all = 4.dp),
                                                verticalAlignment = Alignment.CenterVertically,
                                                horizontalArrangement = Arrangement.SpaceBetween
                                            ) {
                                                var iconTint  = Color.Red
                                                var iconVector = Icons.Default.Close
                                                if (i.newState) {
                                                    iconTint  = Color.Green
                                                    iconVector = Icons.Default.Check
                                                }
                                                Text(text = formattedPermissionName, modifier = Modifier.fillMaxWidth(0.6f))
                                                Icon(
                                                    imageVector = iconVector,
                                                    contentDescription = "stateIcon",
                                                    tint = iconTint,
                                                )
                                                Text(text = formatDate(i.createdAt, true), maxLines = 1)
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                
//                Button(
//                    onClick = { onNavigate(MainDestinations.AppliedTechnique) },
//                    modifier = Modifier
//                        .padding(top = 8.dp, bottom = 2.dp)
//                        .fillMaxWidth()
//                ) {
//                    Text("Ver técnicas aplicadas")
//                }

                // Botón básico
//                Button(
//                    onClick = { onNavigate(MainDestinations.PermissionsChange);onSelectPermissionChange() },
//                    modifier = Modifier
//                        .padding(2.dp)
//                        .fillMaxWidth()
//                ) {
//                    Text("Historial de cambio de permisos")
//                }
                // Botón básico
//                Button(
//                    onClick = { onNavigate(MainDestinations.PermissionDetail);onSelectPermissionView() },
//                    modifier = Modifier
//                        .padding(2.dp)
//                        .fillMaxWidth()
//                ) {
//                    Text("En teoría ahora están todos y marcados con el primero del boton de mas arriba")
//                }

                // Botón básico
//                Button(
//                    onClick = { onSelectDownloadReport() },
//                    modifier = Modifier
//                        .padding(2.dp)
//                        .fillMaxWidth()
//                ) {
//                    Text("Cambiar a Descargar Informe en JSON")
//                }
                // Botón básico
//                Button(
//                    onClick = { onSelectNewRiskAnalysis() },
//                    modifier = Modifier
//                        .padding(2.dp)
//                        .fillMaxWidth()
//                ) {
//                    Text("Realizar nuevo análisis")
//                }
            }
        }

    }

}

@Composable
fun CustomAlertDialogRiskInfo() {
    var showDialog by remember { mutableStateOf(false) }

    if (showDialog) {
        AlertDialog(
            onDismissRequest = {
                showDialog = false
            },
            title = {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Info,
                        contentDescription = null,
                        tint = Color.White
                    )
                    Text(text = "Permisos de riesgo")
                }
            },
            text = {
                Text(text = "Los permisos marcados con una advertencia se consideran permisos sensibles, mientras que a.p. es android.permission")
            },
            confirmButton = {
                Button(
                    onClick = {
                        showDialog = false
                    }
                ) {
                    Text("Entendido", color = Color.White)
                }
            },
            modifier = Modifier.padding(16.dp)
        )
    }

    Icon(
        imageVector = Icons.Default.Info,
        contentDescription = null,
        tint = Color.White,
        modifier = Modifier.clickable { showDialog = true }
    )
}


@Composable
fun CustomAlertDialogUpdatePermission(
    context: Context,
    packageName: String
) {
    var showDialog by remember { mutableStateOf(false) }

    if (showDialog) {
        AlertDialog(
            onDismissRequest = {
                showDialog = false
            },
            title = {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Warning,
                        contentDescription = null,
                        tint = Color.Red
                    )
                    Text(text = "Saldrás de la aplicación")
                }
            },
            text = {
                Text(text = "Saldrás de la aplicación e irás a configuración a actualizar los permisos")
            },
            confirmButton = {
                Button(
                    onClick = {
                        // Handle confirm action
                        showDialog = false; openAppSettings(
                        packageName,
                        context
                    )
                    }
                ) {
                    Text("Ir", color = Color.White)
                }
            },
            dismissButton = {
                Button(
                    onClick = {
                        // Handle dismiss action
                        showDialog = false
                    }
                ) {
                    Text("Quedarme", color = Color.White)
                }
            },
            modifier = Modifier.padding(16.dp)
        )
    }

    // The button to trigger the dialog
    val buttonHeight = 40.dp
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.clickable { showDialog = true }
    ) {
        Box(
            modifier = Modifier
                .height(buttonHeight)
                .clip(RoundedCornerShape(topStart = 8.dp, bottomStart = 8.dp))
                .background(Color(74, 114, 157))
                .weight(0.7f),
            contentAlignment = Alignment.Center
        ) {
            Text("Permisos")
        }
        Box(
            modifier = Modifier
                .height(buttonHeight)
                .clip(RoundedCornerShape(topEnd = 8.dp, bottomEnd = 8.dp))
                .background(Color(71, 85, 114))
                .padding(horizontal = 8.dp),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Default.Edit,
                contentDescription = "Flecha hacia la derecha",
                tint = Color.White
            )
        }
    }
}


private fun openAppSettings(packageName: String, context: Context) {

    val intent = Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS)
    intent.data =
        Uri.parse("package:" + packageName) // Reemplaza "BuildConfig.APPLICATION_ID" con el ID de tu aplicación
    intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK
    intent.flags = Intent.FLAG_ACTIVITY_NO_HISTORY
    intent.flags = Intent.FLAG_ACTIVITY_EXCLUDE_FROM_RECENTS
    context.startActivity(intent)
}

fun formatDate(dateString: String, full: Boolean = false): String {
    if (dateString.length == 19 &&
        dateString[4] == '-' &&
        dateString[7] == '-' &&
        dateString[10] == ' ' &&
        dateString[13] == ':' &&
        dateString[16] == ':') {
        val year = dateString.substring(0, 4)
        val month = dateString.substring(5, 7)
        val day = dateString.substring(8, 10)
        val hour = dateString.substring(11, 13)
        val min = dateString.substring(14, 16)
        if (full) { return "$day/$month/$year $hour:$min" }
        return "$day/$month/$year"
    }
    return dateString
}


@Composable
fun FakeApplicationDetailScreen() {
    val context = LocalContext.current
    val selectedApp = Application(
        appIcon = ContextCompat.getDrawable(context, R.drawable.ic_launcher_foreground) ?: ColorDrawable(1),
        packageName = "com.sony.songpal.mdr",
        appName = "Headphones",
        createdAt = "2024-03-18 18:44:16",
        id = 2
    )
    val permissions = PermissionAnalysis(
        riskScore = 5,
        riskScoreRequested = 5,
        createdAt = "2024-06-25 03:05:34"
    )
    val permissionsName = listOf<PermissionsName>(
        PermissionsName(
            name = "ACCESS_NETWORK_STATE"
        ),
        PermissionsName(
            name = "BLUETOOTH"
        )
    )
    val permissionInfos = listOf<PermissionInfo>(
        PermissionInfo(
            sensitiveDataCategoryName = "no-category",
            permissionName = "BLUETOOTH"
        ),
        PermissionInfo(
            sensitiveDataCategoryName = "NETWORK_INFORMATION",
            permissionName = "android.permission.access..woowACCESS_NETWORK_STATE"
        ),
        PermissionInfo(
            sensitiveDataCategoryName = "android.permission.CAMERA",
            permissionName = "MEDIA"
        )
    )
    val changesInfo = listOf<PermissionChangeStrings>(
        PermissionChangeStrings(
            name = "CAMERA",
            newState = false,
            createdAt = "2024-03-18 18:44:17"
        ),
        PermissionChangeStrings(
            name = "android.permission.CAMERA",
            newState = true,
            createdAt = "2024-03-18 18:49:17"
        ),
        PermissionChangeStrings(
            name = "CAMERA",
            newState = false,
            createdAt = "2024-03-18 18:58:17"
        ),
    )
    val descriptions = Descriptions(
        STORAGE = true,
        MICROPHONE = true
    )
    val app = ApplicationState(
        loadingApplicationDetailScreen = true,
        selectedApplication = selectedApp,
        permissionsNameByApp = permissionsName,
        selectedPermissionAnalysis = permissions,
        selectedSensitiveDataCategoryAndPermission = permissionInfos,
        permissionChanges = changesInfo,
        applicationDescriptions = descriptions
    )
    PermissionAnalysisTheme() {
        ApplicationDetailScreen(
            onNavigate = {},
            applicationState = app,
            onSelectNewRiskAnalysis = {},
            onSelectPermissionChange = {},
            onSelectPermissionView = {},
            onSelectDownloadReport = {},
            onRiskAnalysisSelect = {},
            onDescriptionsSelect = {},
        )
    }

}


@Preview
@Composable
fun ApplicationDetailScreenPreview() {
    FakeApplicationDetailScreen()
}