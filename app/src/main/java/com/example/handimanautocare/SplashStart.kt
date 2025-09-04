
package com.example.handimanautocare

import android.R.attr.text
import android.R.id.bold
import android.provider.CalendarContract.Colors
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.snapping.SnapPosition
import androidx.compose.foundation.gestures.snapping.SnapPosition.Center
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import kotlinx.coroutines.delay
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.handimanautocare.R

@Composable
fun SplashStart (navController: NavController) {
    LaunchedEffect(Unit) {
        delay(1200)             // show splash briefly
        navController.navigate("login") {
            popUpTo("splash") { inclusive = true } // remove splash from back stack
        }
    }


    Box(Modifier
        .fillMaxSize()
        .background(colorResource(id = R.color.bondi_blue_dark)),
        contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Image(
                painter = painterResource(id = R.drawable.handiman_logo_enlarged_3x), // or R.drawable.ic_handiman_logo
                contentDescription = "HandiMan Logo",
                modifier = Modifier.size(120.dp)
            )

            Spacer(Modifier.height(12.dp))

            // Marketing text
            Text(
                text = "Diagnose or Repair! Save Money ",
                color = Color.White,
                fontWeight = FontWeight.ExtraBold,
                fontSize = 18.sp,

            )

        }
    }
}
