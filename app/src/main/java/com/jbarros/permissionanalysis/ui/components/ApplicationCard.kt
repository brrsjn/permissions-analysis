package com.jbarros.permissionanalysis.ui.components

import android.graphics.drawable.ColorDrawable
import android.graphics.drawable.ShapeDrawable
import android.graphics.drawable.shapes.RectShape
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Card
import androidx.compose.material.Icon
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Search
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.core.graphics.drawable.toBitmap
import com.jbarros.permissionanalysis.R
import com.jbarros.permissionanalysis.domain.model.Application
import com.jbarros.permissionanalysis.ui.main.MainDestinations
import com.jbarros.permissionanalysis.ui.theme.PermissionAnalysisTheme

@Composable
fun ApplicationCard(
    modifier: Modifier = Modifier,
    app: Application,
    onSelectedApp: (app: Application) -> Unit,
    onNavigate: (MainDestinations) -> Unit
) {
    MainDestinations.ApplicationDetail.route = "applicationDetail/" + app.id
    var circleColor = Color.Green
//    if (applicationState.selectedPermissionAnalysis.riskScoreRequested == 0) {
//        circleColor = Color(0, 255, 0)
//    }
//    else if (applicationState.selectedPermissionAnalysis.riskScoreRequested == 1) {
//        circleColor = Color(0, 255, 0)
//    }
//    else if (applicationState.selectedPermissionAnalysis.riskScoreRequested == 2) {
//        circleColor = Color.Cyan
//    }
//    else if (applicationState.selectedPermissionAnalysis.riskScoreRequested == 3) {
//        circleColor = Color.Yellow
//    }
//    else if (applicationState.selectedPermissionAnalysis.riskScoreRequested == 4) {
//        circleColor = Color.Magenta
//    }
//    else if (applicationState.selectedPermissionAnalysis.riskScoreRequested >= 5) {
//        circleColor = Color.Red
//    }
    Card(
        modifier = modifier.clickable { onSelectedApp(app); onNavigate(MainDestinations.ApplicationDetail) },
        backgroundColor = Color(71,85,114),
        contentColor = Color(255,255,255)
    ) {
        Row(
            modifier = Modifier.padding(10.dp, 3.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
//            Row(
//                modifier = Modifier.padding(10.dp),
//                verticalAlignment = Alignment.CenterVertically
//            ) {
//                Image(
//                    bitmap = app.appIcon.toBitmap().asImageBitmap(),
//                    contentDescription = null,
//                    modifier = Modifier
//                        .size(70.dp)
//                        .padding(end = 10.dp)
//                )
//                Text(text = "Hola")
//            }

                Column(
                    Modifier.weight(0.6f)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Image(
                            bitmap = app.appIcon.toBitmap().asImageBitmap(),
                            contentDescription = null,
                            modifier = Modifier
                                .size(50.dp)
                                .padding(end = 10.dp)
                        )
                        Text(
                            text = app.appName,
                            fontWeight = FontWeight.Bold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column() {
                        Box(
                            modifier = Modifier
                                .padding(1.dp)
                                .background(Color(74, 114, 157), shape = RoundedCornerShape(8.dp))
                                .padding(8.dp, 5.dp)
                        ) {
                            Row(
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Search, // Cambia esto por el icono que prefieras
                                    contentDescription = "Info Icon",
                                    tint = Color.White
                                )
                                Text(text = "Ver más", color = Color.White)
                            }

                        }
                    }
                }

        }

    }
}


@Composable
fun FakeApplicationCard() {
    val context = LocalContext.current
    PermissionAnalysisTheme() {
        ApplicationCard(
            app = Application(
                id = 1,
                appIcon = ContextCompat.getDrawable(context, R.drawable.ic_launcher_foreground) ?: ColorDrawable(1),
                appName = "Facebook",
                packageName = "facebook.org",
            ), onSelectedApp = {}, onNavigate = {}
        )
    }
}

@Composable
@Preview
fun ApplicationCardPreview() {
    FakeApplicationCard()
}