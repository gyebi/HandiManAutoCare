package com.example.handimanautocare.ui.users


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.DirectionsCar
import androidx.compose.material.icons.filled.DocumentScanner
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.ListAlt
import androidx.compose.material.icons.filled.Navigation
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.Star
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.handimanautocare.HandimanColors.TrioSunrise
import com.example.handimanautocare.HandimanColors.TrioSunset
import com.example.handimanautocare.TopBar
import com.example.handimanautocare.WelcomeHeader


/* =========================
   DATA
   ========================= */
data class Pro(
    val name: String,
    val rating: Int, // 0..5
    val avatar: Painter? = null
)

/* =========================
   ROOT SCREEN
   ========================= */
@Composable
fun MemberScreen(
    navController: NavController,
    onToggleTheme: () -> Unit,
    isDarkTheme: Boolean
) {
        Scaffold(

            topBar = {TopBar(isDarkTheme , onToggleTheme )},
            containerColor = MaterialTheme.colorScheme.background,

            bottomBar = { BottomNavBar() }
         ){ inner ->
            Column(
                modifier = Modifier
                    .padding(inner)
                    .fillMaxSize()
                    .padding(horizontal = 16.dp)
                    .background(MaterialTheme.colorScheme.background)
            ) {

                WelcomeHeader() // or WelcomeHeader("Winfred") if you prefer explicit

                Spacer(Modifier.height(12.dp))


                VehicleCard(
                    title = "Chevrolet Gentra",
                    plateLeft = "01",
                    plateRight = "A 111 AA"
                )
                Spacer(Modifier.height(16.dp))
                QuickActionsRow(
                    actions = listOf(
                        QuickAction("Servicing", Icons.Filled.DirectionsCar),
                        QuickAction("Bill Pay", Icons.Filled.ReceiptLong),
                        QuickAction("Charges", Icons.Filled.ListAlt),
                        QuickAction("Navigation", Icons.Filled.Navigation),
                    )
                )
                Spacer(Modifier.height(20.dp))
                Text(
                    "Recommended Mechanics ",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Spacer(Modifier.height(12.dp))
                ProsRow(
                    pros = listOf(
                        Pro("Kwame S.", 4),
                        Pro("Ato", 5),
                        Pro("Kwasi", 4)
                    )
                )
                Spacer(Modifier.height(24.dp))
            }
        }
    }


@Composable
fun NotificationBell(count: Int) {
    Box(contentAlignment = Alignment.TopEnd) {
        Icon(
            imageVector = Icons.Filled.Notifications,
            contentDescription = "Notifications",
            tint = MaterialTheme.colorScheme.onBackground
        )
        if (count > 0) {
            Box(
                modifier = Modifier
                    .offset(x = 8.dp, y = (-6).dp)
                    .size(18.dp)
                    .clip(CircleShape)
                    .background(TrioSunset),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = count.coerceAtMost(99).toString(),
                    color = Color.White,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

/* =========================
   VEHICLE CARD
   ========================= */
@Composable
private fun VehicleCard(
    title: String,
    plateLeft: String,
    plateRight: String
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(4.dp, RoundedCornerShape(20.dp))
            .clip(RoundedCornerShape(20.dp))
            .background(MaterialTheme.colorScheme.surface)
            .padding(16.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium.copy(fontSize = 18.sp),
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(Modifier.weight(1f))
            // Edit icon placeholder
            Box(
                modifier = Modifier
                    .size(26.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(MaterialTheme.colorScheme.secondary.copy(alpha = 0.2f))
            )
        }

        Spacer(Modifier.height(12.dp))

        // License plate
        Row(
            modifier = Modifier
                .clip(RoundedCornerShape(12.dp))
                .background(MaterialTheme.colorScheme.background.copy(alpha = 0.6f))
                .padding(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            PlateCell(text = plateLeft)
            Spacer(Modifier.width(8.dp))
            PlateCell(text = plateRight, minWidth = 110.dp)
            Spacer(Modifier.width(8.dp))
            Box(
                modifier = Modifier
                    .height(24.dp)
                    .width(34.dp)
                    .clip(RoundedCornerShape(6.dp))
                    .background(MaterialTheme.colorScheme.secondary.copy(alpha = 0.3f)),
                contentAlignment = Alignment.Center
            ) {
                Text("UZ", color = MaterialTheme.colorScheme.onSecondary, fontSize = 11.sp)
            }
        }

        Spacer(Modifier.height(12.dp))

        // Car image placeholder box
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(120.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(MaterialTheme.colorScheme.background.copy(alpha = 0.45f)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Filled.DirectionsCar,
                contentDescription = "Car",
                tint = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f),
                modifier = Modifier.size(48.dp)
            )
        }

        Spacer(Modifier.height(8.dp))

        // Pager dots (static)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {
            PagerDot(active = true)
            Spacer(Modifier.width(8.dp))
            PagerDot(active = false)
        }
    }
}

@Composable
private fun PlateCell(text: String, minWidth: Dp = 48.dp) {
    Box(
        modifier = Modifier
            .height(28.dp)
            .widthIn(min = minWidth)
            .clip(RoundedCornerShape(6.dp))
            .background(Color.White),
        contentAlignment = Alignment.Center
    ) {
        Text(text, color = Color.Black, fontWeight = FontWeight.Medium, fontSize = 14.sp)
    }
}

@Composable
private fun PagerDot(active: Boolean) {
    Box(
        modifier = Modifier
            .size(if (active) 10.dp else 8.dp)
            .clip(CircleShape)
            .background(
                if (active) MaterialTheme.colorScheme.secondary
                else MaterialTheme.colorScheme.secondary.copy(alpha = 0.3f)
            )
    )
}

/* =========================
   QUICK ACTIONS
   ========================= */
data class QuickAction(val label: String, val icon: androidx.compose.ui.graphics.vector.ImageVector)

@Composable
private fun QuickActionsRow(actions: List<QuickAction>) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        actions.forEach { action ->
            ActionCard(label = action.label, icon = action.icon, modifier = Modifier.weight(1f))
            Spacer(Modifier.width(10.dp))
        }
    }
}

@Composable
private fun ActionCard(
    label: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(16.dp))
            .background(MaterialTheme.colorScheme.surface)
            .padding(vertical = 16.dp)
            .heightIn(min = 92.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(MaterialTheme.colorScheme.background.copy(alpha = 0.5f)),
            contentAlignment = Alignment.Center
        ) {
            Icon(icon, contentDescription = label, tint = MaterialTheme.colorScheme.onSurface)
        }
        Spacer(Modifier.height(8.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}

/* =========================
   PROS LIST
   ========================= */
@Composable
private fun ProsRow(pros: List<Pro>) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        pros.forEach { ProCard(it) }
    }
}

@Composable
private fun ProCard(pro: Pro) {
    Column(
        modifier = Modifier
            //.weight(1f)
            .clip(RoundedCornerShape(16.dp))
            .background(MaterialTheme.colorScheme.surface)
            .padding(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Avatar placeholder
        Box(
            modifier = Modifier
                .size(56.dp)
                .clip(CircleShape)
                .background(MaterialTheme.colorScheme.background.copy(alpha = 0.55f)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Filled.AccountCircle,
                contentDescription = pro.name,
                tint = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.size(48.dp)
            )
        }
        Spacer(Modifier.height(8.dp))
        Text(
            pro.name,
            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            color = MaterialTheme.colorScheme.onSurface
        )
        Spacer(Modifier.height(6.dp))
        RatingStars(rating = pro.rating)
    }
}

@Composable
private fun RatingStars(rating: Int) {
    Row(horizontalArrangement = Arrangement.spacedBy(2.dp)) {
        repeat(5) { index ->
            val filled = index < rating
            Icon(
                imageVector = if (filled) Icons.Filled.Star else Icons.Outlined.Star,
                contentDescription = null,
                tint = if (filled) TrioSunrise else MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f),
                modifier = Modifier.size(16.dp)
            )
        }
    }
}

/* =========================
   BOTTOM NAV
   ========================= */
@Composable
private fun BottomNavBar() {
    NavigationBar(
        containerColor = MaterialTheme.colorScheme.surface
    ) {
        NavItem(selected = true, icon = Icons.Filled.Home, label = "Home")
        NavItem(selected = false, icon = Icons.Filled.ReceiptLong, label = "Bills")
        NavItem(selected = false, icon = Icons.Filled.DocumentScanner, label = "$")
        NavItem(selected = false, icon = Icons.Filled.AccountCircle, label = "Account")
    }
}

@Composable
private fun RowScope.NavItem(
    selected: Boolean,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String
) {
    NavigationBarItem(
        selected = selected,
        onClick = { /* TODO: hook up navigation */ },
        icon = { Icon(icon, contentDescription = label) },
        label = { Text(label) },
        colors = NavigationBarItemDefaults.colors(
            selectedIconColor = MaterialTheme.colorScheme.primary,
            selectedTextColor = MaterialTheme.colorScheme.primary,
            indicatorColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.0f)
        )
    )
}

/* =========================
   PREVIEW
   ========================= */
@Preview(showBackground = true, backgroundColor = 0xFF0E2135)
@Composable
private fun HomePreview() {
    //MemberScreen()
}
