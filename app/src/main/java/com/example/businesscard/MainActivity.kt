package com.example.businesscard

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.businesscard.ui.theme.BusinessCardTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            BusinessCardTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    BusinessCard()
                }
            }
        }
    }
}

@Composable
fun BusinessCard() {
    val background = Color(0xFF29B6F6)
    val accentCyan = Color(0xFF3DDC84)
    val limeGreen = Color(0xFFC6FF00)    // Xanh lá mạ neon (Làm điểm nhấn)
    val deepSky = Color(0xFF0277BD)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(background)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.Center
        ) {
            Image(
                painter = painterResource(id = R.drawable.my_avatar), // Bỏ đuôi .jpg đi
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(160.dp)
                    .clip(CircleShape)
                    .border(4.dp, limeGreen, CircleShape)
            )
            Text(
                text = "Trương Minh Nhật Khánh",
                fontSize = 32.sp,
                color = Color.White,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Android Developer",
                fontSize = 18.sp,
                color = limeGreen,
                fontWeight = FontWeight.Medium
            )
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 50.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            HorizontalDivider(
                modifier = Modifier.width(150.dp).padding(bottom = 20.dp),
                thickness = 1.dp,
                color = Color.White.copy(alpha = 0.5f)
            )

            ContactRow(iconId = R.drawable.baseline_contact_phone_24, text = "096 451 8794", tint = limeGreen)
            ContactRow(iconId = R.drawable.outline_align_flex_center_24, text = "@social_media_handle", tint = limeGreen)
            ContactRow(iconId = R.drawable.outline_account_circle_24, text = "khanhtmn.24ite@vku.udn.vn", tint = limeGreen)
        }
    }
}

@Composable
fun ContactRow(iconId: Int, text: String, tint: Color) {
    Row(
        modifier = Modifier
            .width(280.dp)
            .padding(10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            painter = painterResource(id = iconId),
            contentDescription = null,
            tint = tint,
            modifier = Modifier.size(24.dp)
        )
        Spacer(modifier = Modifier.width(20.dp)) // Khoảng cách giữa Icon và Text
        Text(
            text = text,
            color = Color.White,
            fontSize = 16.sp
        )
    }
}
