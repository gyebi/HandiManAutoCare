package com.example.handimanautocare

import androidx.compose.runtime.Composable
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.CarRental
import androidx.compose.material.icons.filled.Gavel
import androidx.compose.material.icons.filled.Navigation
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Upload
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil.compose.rememberAsyncImagePainter



@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MemberScreenOld (
                navController: NavController,
                onDocuments: () -> Unit = {},
                onTechHistory: () -> Unit = {},
                onFines: () -> Unit = {},
                onNavigator: () -> Unit = {},
                onAddCar: () -> Unit = {}
            ) {
                val gradient = Brush.verticalGradient(
                    colors = listOf(Color.White, HandimanColors.BondiBlueLight.copy(alpha = 0.22f))
                )

                var imageUris by remember { mutableStateOf<List<Uri>>(emptyList()) }
                val picker = rememberLauncherForActivityResult(
                    contract = ActivityResultContracts.GetMultipleContents()
                ) { uris -> imageUris = uris.take(12) }

                Scaffold(
                    containerColor = Color.Transparent,
                    topBar = {
                        TopAppBar(
                            title = {},
                            navigationIcon = {
                                IconButton(onClick = { /* settings */ }) {
                                    Icon(
                                        Icons.Default.Settings,
                                        contentDescription = "Settings",
                                        tint = HandimanColors.BondiBlueDark
                                    )
                                }
                            },
                            actions = {
                                BadgedBox(badge = {
                                    Badge(containerColor = HandimanColors.TrioSunset) { Text("12") }
                                }) {
                                    IconButton(onClick = { /* notifications */ }) {
                                        Icon(
                                            Icons.Default.Notifications,
                                            contentDescription = "Notifications",
                                            tint = HandimanColors.BondiBlueDark
                                        )
                                    }
                                }
                            }
                        )
                    },
                    bottomBar = {
                        NavigationBar(containerColor = Color.White) {
                            NavigationBarItem(
                                selected = true, onClick = { /* Home */ },
                                icon = { Icon(Icons.Default.CarRental, null) }, label = { Text("Home") }
                            )
                            NavigationBarItem(
                                selected = false, onClick = onDocuments,
                                icon = { Icon(Icons.Default.Upload, null) }, label = { Text("Docs") }
                            )
                            NavigationBarItem(
                                selected = false, onClick = onTechHistory,
                                icon = { Icon(Icons.Default.Build, null) }, label = { Text("Service") }
                            )
                            NavigationBarItem(
                                selected = false, onClick = { /* Account */ },
                                icon = {
                                    Box(
                                        Modifier
                                            .size(24.dp)
                                            .clip(CircleShape)
                                            .background(HandimanColors.BondiBlueDark)
                                    )
                                },
                                label = { Text("Account") }
                            )
                        }
                    }
                ) { padding ->
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(gradient)
                            .padding(padding)
                    ) {
                        Column(
                            Modifier
                                .fillMaxSize()
                                .padding(horizontal = 16.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            // Add Car card
                            Card(
                                colors = CardDefaults.cardColors(containerColor = Color.White),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(top = 8.dp)
                                    .height(140.dp)
                                    .shadow(1.dp, RoundedCornerShape(16.dp)),
                                shape = RoundedCornerShape(16.dp),
                                onClick = onAddCar
                            ) {
                                Box(
                                    Modifier
                                        .fillMaxSize()
                                        .background(
                                            Brush.linearGradient(
                                                listOf(
                                                    HandimanColors.BondiBlueLight.copy(alpha = 0.22f),
                                                    Color.White
                                                )
                                            )
                                        ),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                        Icon(
                                            imageVector = Icons.Default.Add,
                                            contentDescription = "Add Car",
                                            tint = HandimanColors.BondiBlueDark,
                                            modifier = Modifier.size(32.dp)
                                        )
                                        Text(
                                            text = "Add Car",
                                            color = HandimanColors.BondiBlueDark,
                                            fontWeight = FontWeight.SemiBold,
                                            fontSize = 16.sp
                                        )
                                    }
                                }
                            }

                            Spacer(Modifier.height(8.dp))

                            // Page indicator
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Dot(HandimanColors.BondiBlueDark)
                                Dot(HandimanColors.BondiBlueLight)
                            }

                            Spacer(Modifier.height(16.dp))

                            // Quick actions row
                            Row(
                                Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                QuickAction(Icons.Default.CarRental, "Documents", onDocuments)
                                QuickAction(Icons.Default.Build, "Technical History", onTechHistory)
                                QuickAction(Icons.Default.Gavel, "Fines", onFines)
                                QuickAction(Icons.Default.Navigation, "Navigator", onNavigator)
                            }

                            Spacer(Modifier.height(20.dp))

                            // Guest photo upload
                            Text(
                                "Guest: Upload Car Photos",
                                color = HandimanColors.BondiBlueDark,
                                fontWeight = FontWeight.Bold,
                                fontSize = 18.sp,
                                modifier = Modifier.fillMaxWidth()
                            )

                            ElevatedCard(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(top = 8.dp),
                                colors = CardDefaults.elevatedCardColors(containerColor = Color.White)
                            ) {
                                Column(Modifier.padding(12.dp)) {
                                    Text(
                                        "Add a few pictures showing the car and its condition.",
                                        color = HandimanColors.BondiBlueDark.copy(alpha = 0.8f),
                                        fontSize = 14.sp
                                    )
                                    Spacer(Modifier.height(12.dp))
                                    FilledTonalButton(
                                        onClick = { picker.launch("image/*") },
                                        colors = androidx.compose.material3.ButtonDefaults.filledTonalButtonColors(
                                            containerColor = HandimanColors.BondiBlueLight,
                                            contentColor = Color.White
                                        )
                                    ) {
                                        Icon(Icons.Default.Upload, contentDescription = null)
                                        Spacer(Modifier.width(8.dp))
                                        Text("Select photos")
                                    }

                                    if (imageUris.isNotEmpty()) {
                                        Spacer(Modifier.height(12.dp))
                                        PhotoGrid(imageUris)
                                    }
                                }
                            }

                            Spacer(Modifier.height(24.dp))
                        }
                    }
                }
            }

    @Composable
    private fun Dot(color: Color) {
        Box(
            Modifier
                .size(8.dp)
                .clip(CircleShape)
                .background(color)
        )
    }

    @Composable
    private fun QuickAction(
        icon: androidx.compose.ui.graphics.vector.ImageVector,
        label: String,
        onClick: () -> Unit
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color.White)
                    .border(1.dp, HandimanColors.SurfaceLight, RoundedCornerShape(12.dp))
                    .shadow(1.dp, RoundedCornerShape(12.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, null, tint = HandimanColors.BondiBlueLight)
            }
            Spacer(Modifier.height(6.dp))
            Text(
                label,
                color = HandimanColors.BondiBlueDark,
                fontSize = 12.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier.widthIn(max = 88.dp)
            )
        }
    }

    @Composable
    private fun PhotoGrid(uris: List<Uri>) {
        LazyVerticalGrid(
            columns = GridCells.Fixed(3),
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(max = 240.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            userScrollEnabled = true
        ) {
            items(uris) { uri ->
                Image(
                    painter = rememberAsyncImagePainter(model = uri),
                    contentDescription = "Car photo",
                    modifier = Modifier
                        .aspectRatio(1f)
                        .clip(RoundedCornerShape(10.dp))
                        .border(1.dp, HandimanColors.SurfaceLight, RoundedCornerShape(10.dp)),
                    contentScale = ContentScale.Crop
                )
            }
        }
    }

