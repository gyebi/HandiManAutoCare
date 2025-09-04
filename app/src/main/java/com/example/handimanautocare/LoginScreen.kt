package com.example.handimanautocare

import LoginState
import LoginViewModel
import android.R.attr.onClick
import android.provider.CalendarContract.Colors
import android.text.Layout
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.snapping.SnapPosition
import androidx.compose.foundation.gestures.snapping.SnapPosition.Center
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material.icons.rounded.Email
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Color.Companion.LightGray
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import com.example.handimanautocare.HandimanColors.BondiBlueDark
import com.google.firebase.auth.auth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.auth.ktx.auth
import com.google.firebase.ktx.Firebase

@Composable
fun LoginScreen(navController: NavHostController,
                viewModel: LoginViewModel = viewModel(),
                onLoginSuccess: () -> Unit = {}
){

    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    var showPassword by remember { mutableStateOf(false) }

    var forgotPasswordDialogBox by remember { mutableStateOf(false) }
    var resetEmail by remember { mutableStateOf("") }

    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()
    val loginState by viewModel.loginState.collectAsState()

    // Used for adding a Google account when there’s no stored credential
    val addAccountLauncher =
        rememberLauncherForActivityResult(ActivityResultContracts.StartActivityForResult()) { /* No-op */ }

    // Handle navigation after successful login
    LaunchedEffect(loginState) {
        if (loginState is LoginState.Success) {
            navController.navigate("member_screen") {
                popUpTo("login") { inclusive = true }
            }
        }
    }


    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 48.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    )
    {
        Spacer(modifier = Modifier.height(100.dp))

        // Logo placeholder
        Box(
            modifier = Modifier
                .size(60.dp)

        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Login ",
            style = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.ExtraBold,
            fontSize = 30.sp

        )

        Spacer(modifier = Modifier.height(16.dp))

        // Show login status
        when (loginState) {
            is LoginState.Loading -> CircularProgressIndicator(modifier = Modifier.padding(vertical = 16.dp))
            is LoginState.Error -> Text(
                text = (loginState as LoginState.Error).message,
                color = Color.Red,
                fontSize = 16.sp,
                modifier = Modifier.padding(vertical = 8.dp)
            )

            /*is LoginState.OfflineSuccess -> Text(
                text = "Logged in (offline mode)",
                color = Color(0xFF388E3C),
                fontSize = 16.sp,
                modifier = Modifier.padding(vertical = 8.dp)
                )

                 */
            else -> {}
        }


        // Email TextField
        OutlinedTextField(
            value = email,
            onValueChange = { email = it },

            placeholder = { Text("Email") },
            leadingIcon = {
                Icon(Icons.Rounded.Email, contentDescription = null)
            },
            singleLine = true,
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)

        )

        Spacer(modifier = Modifier.height(16.dp))


        // Password TextField
        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            placeholder = { Text("Password") },
            leadingIcon = {
                Icon(Icons.Rounded.Lock, contentDescription = null)
            },
            trailingIcon = {
                val icon = if (showPassword) Icons.Filled.VisibilityOff else Icons.Filled.Visibility
                val desc = if (showPassword) "Hide password" else "Show password"
                IconButton(onClick = { showPassword = !showPassword }) {
                    Icon(imageVector = icon, contentDescription = desc)
                }
            },
            visualTransformation = if (showPassword) VisualTransformation.None else PasswordVisualTransformation(),
            singleLine = true,
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Continue Button
        OutlinedButton(
            onClick =  {
                if (email.isBlank() || password.isBlank()) {
                    Toast.makeText(context, "Please enter email and password", Toast.LENGTH_SHORT).show()
                } else {
                    viewModel.login(email, password)
                }
            },
        enabled = loginState !is LoginState.Loading,
        colors = ButtonDefaults.buttonColors(containerColor = HandimanColors.BondiBlueDark),
        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(2.dp, LightGray)

        )

        {
            Text(text = "Continue",
                color = HandimanColors.SurfaceLight,
                fontSize = 16.sp,
                textAlign = TextAlign.Center
            )
        }


        if(forgotPasswordDialogBox) {

            AlertDialog(
                title = { Text("Reset Password") },
                text = {
                    OutlinedTextField(
                        value = resetEmail,
                        onValueChange = { resetEmail = it },
                        label = { Text("Enter your email") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                }, confirmButton = {
                    TextButton(onClick = {
                        if (resetEmail.isNotBlank()) {
                            Firebase.auth.sendPasswordResetEmail(resetEmail)
                                .addOnCompleteListener { task ->
                                    if (task.isSuccessful) {
                                        Toast.makeText(
                                            context, "Check your email to reset password",
                                            Toast.LENGTH_SHORT
                                        ).show()
                                        forgotPasswordDialogBox = false
                                    } else {
                                        Toast.makeText(
                                            context, "Registered email not found",
                                            Toast.LENGTH_LONG
                                        ).show()
                                    }
                                }
                        }
                    })
                    { Text("Reset") }
                }, dismissButton = {
                    TextButton(onClick = { forgotPasswordDialogBox = false }) {
                        Text(text = "Cancel")
                    }
                }, onDismissRequest = { forgotPasswordDialogBox = false }
            )
        }

        TextButton(onClick = { forgotPasswordDialogBox = true }) {
            Text(text = "Forgot Password?",
                color = Color.Black,
                fontSize = 15.sp,
                textAlign = TextAlign.End
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedButton(
            onClick = {
                      GoogleSignInUtils.signInWithGoogle(
                          context = context,
                          scope = coroutineScope,
                          launcher = addAccountLauncher, // used only when NoCredentialException
                          onLoginSuccess  = { user ->
                              // persist session if you want (DataStore/SharedPref). Firebase already keeps session.
                              Toast.makeText(context, "Welcome ${user.displayName ?: ""}", Toast.LENGTH_SHORT).show()
                              navController.navigate("member_screen") {
                                  popUpTo("login") { inclusive = true }
                              }
                          },
                          onError = { t ->
                              Toast.makeText(context, t.message ?: "Google sign-in failed", Toast.LENGTH_LONG).show()
                          }
                      )
                  },

            colors = ButtonDefaults.buttonColors(containerColor = Color.White),
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp),
            shape = RoundedCornerShape(16.dp),
            border = BorderStroke(2.dp, LightGray)
        )
        {
            Image(
                painter = painterResource(id = R.drawable.google_icon),
                contentDescription = null,
                modifier = Modifier
                    .size(32.dp)
                    .align(Alignment.CenterVertically)

            )
            Text(
                text = "Google",
                color = Color.Black,
                fontSize = 16.sp,
                textAlign = TextAlign.Left
            )

        }



        Spacer(modifier = Modifier.height(32.dp))

        Text( text = "New to the service",
            fontSize = 15.sp,
            textAlign = TextAlign.Left)

// Guest Button
                OutlinedButton(
                     onClick = { navController.navigate("guest_screen") {
                                          popUpTo("login") { inclusive = true }
                                      }
                                  },
                    colors = ButtonDefaults.buttonColors(containerColor = Color.White),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp),
                    shape = RoundedCornerShape(16.dp),
                    border = BorderStroke(2.dp, LightGray)
                )
                {
                    Text(
                        text = "Guest",
                        color = Color.Black,
                        fontSize = 16.sp,
                        textAlign = TextAlign.Justify
                    )
                }
            }
        }







