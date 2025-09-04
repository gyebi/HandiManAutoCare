package com.example.handimanautocare

import android.Manifest
import android.annotation.SuppressLint
import android.location.Location
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddAPhoto
import androidx.compose.material.icons.filled.MyLocation
import androidx.compose.material.icons.filled.Place
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import com.google.maps.android.compose.Marker
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.CameraPositionState
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.MarkerState
import com.google.maps.android.compose.rememberCameraPositionState
//import com.google.type.LatLng
import kotlinx.coroutines.launch


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GuestServiceScreen(
    navController: NavHostController,
    onConfirm: (ServiceCategory, String, List<Uri>, LatLng, Int) -> Unit = { _, _, _, _, _ -> },
    onBack: () -> Unit = {},
) {
    val context = LocalContext.current
    val fused by remember {
        mutableStateOf<FusedLocationProviderClient>(
            LocationServices.getFusedLocationProviderClient(context)
        )
    }
    val scope = rememberCoroutineScope()

    var selectedCategory by remember { mutableStateOf(ServiceCategory.TOWING) }
    var notes by remember { mutableStateOf("") }
    var imageUris by remember { mutableStateOf<List<Uri>>(emptyList()) }

    // Location state (start centered on NYC as placeholder)
    var c_pin by remember { mutableStateOf(LatLng(40.7128, -74.0060)) }
    val cameraState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(c_pin, 13f)
    }

    // Permissions launcher
    val locationPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestMultiplePermissions()
    ) { granted ->
        val fine = granted[Manifest.permission.ACCESS_FINE_LOCATION] ?: false
        val coarse = granted[Manifest.permission.ACCESS_COARSE_LOCATION] ?: false
        if (fine || coarse) {
            fetchCurrentLocation(fused) { loc ->
                loc?.let {
                    c_pin = LatLng(it.latitude, it.longitude)
                    scope.launch {
                        cameraState.animate(
                            update = CameraUpdateFactory.newLatLngZoom(c_pin, 15f),
                            durationMs = 1000
                        )
                    }
                }
            }
        }
    }

    // Image picker
    val imagePicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetMultipleContents()
    ) { uris ->
        imageUris = (imageUris + uris).distinct().take(12)
    }

    // Price estimate
    val estimate by remember(selectedCategory) {
        derivedStateOf { selectedCategory.basePrice }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Request Service", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.Place, contentDescription = "Back", tint = HandimanColors.BondiBlueDark)
                    }
                }
            )
        },
        bottomBar = {
            Surface(shadowElevation = 12.dp) {
                Row(
                    Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(Modifier.weight(1f)) {
                        Text("Estimated Price", fontSize = 12.sp, color = Color.Gray)
                        Text(
                            text = "$$estimate",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = HandimanColors.BondiBlueDark
                        )
                    }
                    Button(
                        onClick = { onConfirm(selectedCategory, notes, imageUris, c_pin, estimate) },
                        colors = ButtonDefaults.buttonColors(containerColor = HandimanColors.TrioSunset)
                    ) {
                        Text("Confirm", color = Color.White, fontWeight = FontWeight.SemiBold)
                    }
                }
            }
        }
    ) { padding ->
        Column(
            Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 16.dp)
        ) {
            // Categories
            Text("Choose a service", fontWeight = FontWeight.Bold, color = HandimanColors.BondiBlueDark)
            Spacer(Modifier.height(8.dp))
            FlowRowMainAxisWrap {
                ServiceCategory.values().forEach { cat ->
                    FilterChip(
                        selected = selectedCategory == cat,
                        onClick = { selectedCategory = cat },
                        label = { Text(cat.label, maxLines = 1, overflow = TextOverflow.Ellipsis) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = HandimanColors.BondiBlueLight.copy(alpha = 0.15f),
                            selectedLabelColor = HandimanColors.BondiBlueDark
                        ),
                        border = FilterChipDefaults.filterChipBorder(
                            enabled = true,
                            selected = selectedCategory == cat,
                            borderColor = HandimanColors.BondiBlueLight
                        ),
                        modifier = Modifier.padding(end = 8.dp, bottom = 8.dp)
                    )
                }
            }

            Spacer(Modifier.height(8.dp))

            // Notes
            OutlinedTextField(
                value = notes,
                onValueChange = { notes = it },
                label = { Text("Extra details (optional)") },
                placeholder = { Text("Describe the issue, vehicle info, etc.") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp)
            )

            Spacer(Modifier.height(12.dp))

            // Photos
            Text("Photos (optional)", fontWeight = FontWeight.Bold, color = HandimanColors.BondiBlueDark)
            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(top = 6.dp)) {
                AssistChip(
                    onClick = { imagePicker.launch("image/*") },
                    label = { Text("Add photos") },
                    leadingIcon = { Icon(Icons.Default.AddAPhoto, contentDescription = null) }
                )
                Spacer(Modifier.width(8.dp))
                AssistChip(onClick = { imageUris = emptyList() }, label = { Text("Clear") })
            }
            if (imageUris.isNotEmpty()) {
                Spacer(Modifier.height(8.dp))
                LazyVerticalGrid(
                    columns = GridCells.Fixed(3),
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(max = 220.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(imageUris) { uri ->
                        AsyncImage(
                            model = uri,
                            contentDescription = "Car photo",
                            modifier = Modifier
                                .aspectRatio(1f)
                                .clip(RoundedCornerShape(10.dp))
                                .border(1.dp, HandimanColors.SurfaceLight, RoundedCornerShape(10.dp))
                        )
                    }
                }
            }

            Spacer(Modifier.height(16.dp))

            // Location
            Text("Location", fontWeight = FontWeight.Bold, color = HandimanColors.BondiBlueDark)
            Spacer(Modifier.height(8.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                FilledTonalButton(
                    onClick = {
                        locationPermissionLauncher.launch(
                            arrayOf(
                                Manifest.permission.ACCESS_FINE_LOCATION,
                                Manifest.permission.ACCESS_COARSE_LOCATION
                            )
                        )
                    },
                    colors = ButtonDefaults.filledTonalButtonColors(containerColor = HandimanColors.BondiBlueLight)
                ) {
                    Icon(Icons.Default.MyLocation, contentDescription = null)
                    Spacer(Modifier.width(8.dp))
                    Text("Use my location", color = Color.White)
                }
                Spacer(Modifier.width(12.dp))
                Text("Drag pin to adjust", color = HandimanColors.BondiBlueDark, modifier = Modifier.weight(1f))
            }

            Spacer(Modifier.height(8.dp))

            // Map card with draggable marker
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(220.dp)
                    .shadow(1.dp, RoundedCornerShape(16.dp))
                    .clip(RoundedCornerShape(16.dp)),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                MapWithDraggablePin(
                    c_pin = c_pin,
                    onPinMoved = { newPos -> c_pin = newPos },
                    cameraPositionStateHolder = cameraState
                )
            }

            Spacer(Modifier.height(16.dp))
        }
    }
}

// --- Map ---

@Composable
private fun MapWithDraggablePin(
    c_pin: LatLng,
    onPinMoved: (LatLng) -> Unit,
    cameraPositionStateHolder: CameraPositionState,
) {
    val markerState = remember { MarkerState(c_pin) }

    GoogleMap(
        modifier = Modifier.fillMaxSize(),
        cameraPositionState = cameraPositionStateHolder
    ) {
        Marker(
            state = markerState,
            draggable = false,
            //onDragEnd =
                //{onPinMoved (markerState.position)}

        )

    }
}

// --- Helpers ---

@SuppressLint("MissingPermission")
private fun fetchCurrentLocation(
    fused: FusedLocationProviderClient,
    onResult: (Location?) -> Unit,
) {
    fused.lastLocation
        .addOnSuccessListener { onResult(it) }
        .addOnFailureListener { onResult(null) }
}

/** Simple FlowRow substitute */
@Composable
private fun FlowRowMainAxisWrap(content: @Composable () -> Unit) {
    Column {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Start) { content() }
    }
}
