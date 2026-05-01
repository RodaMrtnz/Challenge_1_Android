package com.example.testapp.pages

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.testapp.R
import com.example.testapp.ui.theme.GrayText
import com.example.testapp.ui.theme.Primary
import com.example.testapp.ui.theme.Secondary

@Composable
fun CustomTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    isPassword: Boolean = false
) {
    TextField(
        value = value,
        onValueChange = onValueChange,
        placeholder = { Text(label, color = GrayText) },
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(10.dp),
        colors = TextFieldDefaults.colors(
            focusedContainerColor = Secondary,
            unfocusedContainerColor = Secondary,
            disabledContainerColor = Secondary,
            focusedIndicatorColor = Primary,
            unfocusedIndicatorColor = Color.Transparent,
            cursorColor = Primary
        ),
        visualTransformation = if (isPassword) {
            PasswordVisualTransformation()
        } else {
            VisualTransformation.None
        },
        singleLine = true
    )
}

@Composable
fun SocialLoginSection() {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.padding(bottom = 40.dp)
    ) {
        Text(
            text = "Or continue with",
            color = Primary,
            fontWeight = FontWeight.SemiBold,
            fontSize = 14.sp
        )
        Spacer(modifier = Modifier.height(25.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(20.dp)) {
            SocialIconButton(
                iconRes = R.drawable.google_logo,
                contentDescription = "Continue with Google"
            )
            SocialIconButton(
                iconRes = R.drawable.facebook_logo,
                contentDescription = "Continue with Facebook"
            )
            SocialIconButton(
                iconRes = R.drawable.apple_logo,
                contentDescription = "Continue with Apple"
            )
        }
    }
}

@Composable
private fun SocialIconButton(
    iconRes: Int,
    contentDescription: String
) {
    Box(
        modifier = Modifier
            .size(52.dp, 44.dp)
            .background(Color(0xFFECECEC), RoundedCornerShape(10.dp))
            .clickable { },
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(id = iconRes),
            contentDescription = contentDescription,
            modifier = Modifier.size(24.dp)
        )
    }
}
