package com.example.hallisante.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ExitToApp
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.hallisante.R

@Composable
fun ProfileScreen(

    onMyListingsClick: () -> Unit,

    onLogoutClick: () -> Unit
) {

    var isEditing by remember {
        mutableStateOf(false)
    }

    var userName by remember {
        mutableStateOf("Channabasava")
    }

    var location by remember {
        mutableStateOf("Karnataka, India")
    }

    Column(

        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F1EA))
            .padding(20.dp),

        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Spacer(modifier = Modifier.height(20.dp))

        Card(

            shape = CircleShape,

            elevation = CardDefaults.cardElevation(
                defaultElevation = 8.dp
            )
        ) {

            Box(

                modifier = Modifier
                    .size(120.dp)
                    .background(
                        brush = Brush.linearGradient(
                            colors = listOf(
                                Color(0xFFFFB74D),
                                Color(0xFFFF9800)
                            )
                        )
                    ),

                contentAlignment = Alignment.Center
            ) {

                Icon(

                    Icons.Default.Person,

                    contentDescription = null,

                    tint = Color.White,

                    modifier = Modifier.size(70.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        if (isEditing) {

            OutlinedTextField(

                value = userName,

                onValueChange = {
                    userName = it
                },

                label = {
                    Text("User Name")
                },

                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(

                value = location,

                onValueChange = {
                    location = it
                },

                label = {
                    Text("Location")
                },

                modifier = Modifier.fillMaxWidth()
            )

        } else {

            Text(

                text = userName,

                fontSize = 28.sp,

                fontWeight = FontWeight.Bold,

                color = Color(0xFF1A1A1A)
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(

                text = location,

                fontSize = 17.sp,

                color = Color.Gray
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        Button(

            onClick = {

                isEditing = !isEditing
            },

            shape = RoundedCornerShape(16.dp),

            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF7E57C2)
            ),

            modifier = Modifier
                .fillMaxWidth(0.6f)
                .height(52.dp)
        ) {

            Text(

                if (isEditing)
                    "Save Profile"
                else
                    "Edit Profile",

                color = Color.White,

                fontSize = 16.sp
            )
        }

        Spacer(modifier = Modifier.height(32.dp))

        Card(

            modifier = Modifier.fillMaxWidth(),

            shape = RoundedCornerShape(24.dp),

            colors = CardDefaults.cardColors(
                containerColor = Color(0xFF1F2937)
            ),

            elevation = CardDefaults.cardElevation(
                defaultElevation = 10.dp
            )
        ) {

            Column(
                modifier = Modifier.padding(18.dp)
            ) {

                Row(

                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            onMyListingsClick()
                        }
                        .padding(14.dp),

                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Icon(

                        Icons.Default.List,

                        contentDescription = null,

                        tint = Color.White
                    )

                    Spacer(modifier = Modifier.width(14.dp))

                    Text(

                        text = "My Listings",

                        fontSize = 19.sp,

                        color = Color.White
                    )
                }

                HorizontalDivider(
                    color = Color.Gray.copy(alpha = 0.4f)
                )

                Row(

                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            onLogoutClick()
                        }
                        .padding(14.dp),

                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Icon(

                        Icons.Default.ExitToApp,

                        contentDescription = null,

                        tint = Color.Red
                    )

                    Spacer(modifier = Modifier.width(14.dp))

                    Text(

                        text = "Logout",

                        fontSize = 19.sp,

                        color = Color.Red
                    )
                }
            }
        }
    }
}