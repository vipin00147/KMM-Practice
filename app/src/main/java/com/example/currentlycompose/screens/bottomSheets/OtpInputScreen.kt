package com.example.currentlycompose.screens.bottomSheets

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.ClickableText
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.currentlycompose.R
import com.example.currentlycompose.color323232
import com.example.currentlycompose.color414045
import com.example.currentlycompose.color4D4D4D
import com.example.currentlycompose.color848484
import com.example.currentlycompose.colorB5B5B5
import com.example.currentlycompose.colorB9B9B9
import com.example.currentlycompose.colorBCFFC3
import com.example.currentlycompose.colorFF3420
import com.example.currentlycompose.colorffffff
import com.example.currentlycompose.screens.customUI.MobileNumberInputView
import com.example.currentlycompose.screens.customUI.OtpInputField
import com.example.currentlycompose.screens.customUI.pxToDp
import com.example.currentlycompose.screens.theme.DarkBlack
import com.example.currentlycompose.utils.AppFonts
import com.example.currentlycompose.utils.bottomStroke

@Preview
@Composable
private fun Preview() {
    OtpInputScreen(phoneNumber  ="", changeMobileNumber = {})
}

@Composable
fun OtpInputScreen(phoneNumber : String, changeMobileNumber : () -> Unit) {

    val otpValue = remember { mutableStateOf("") }
    var isError by remember { mutableStateOf(false) }
    val context = LocalContext.current

    Column(modifier = Modifier
        .fillMaxWidth()
        .imePadding()
        .background(
            brush = Brush.verticalGradient(
                colors = listOf(
                    Color(0xFF181818),
                    Color(0xFF000000)
                ),
            )
        )
        .padding(bottom = 15.dp)
    ) {

        Spacer(Modifier.height(10.dp))

        HorizontalDivider(Modifier
            .width(40.dp)
            .height(4.dp)
            .align(Alignment.CenterHorizontally)
            .background(color = colorB9B9B9, shape = RoundedCornerShape(10.dp)))

        Spacer(Modifier.height(10.dp))

        // 🔽 Bottom Content
        Column {

            Text(
                modifier = Modifier.padding(start = 15.dp, end = 15.dp, top = 10.dp),
                text = "OTP sent",
                fontSize = 15.sp,
                lineHeight = 30.sp,
                color = colorB5B5B5,
                fontFamily = AppFonts.SF_PRO_REGULAR.fontFamily
            )

            Text(
                modifier = Modifier.padding(start = 15.dp, end = 15.dp),
                text = "enter otp",
                fontSize = 35.sp,
                lineHeight = 35.sp,
                color = colorffffff,
                fontFamily = AppFonts.BAYON_REGULAR.fontFamily
            )

            MobileNumberInputView(onMobileNumberChanged = {}, isEditable = false,
                showChangeView = true,
                phoneNumber = phoneNumber,
                changeMobileNumber = {
                    changeMobileNumber.invoke()
                })


            OtpInputField(
                otp = otpValue,
                count = 4,
                isError = isError,
            )

            Spacer(Modifier.height(30.dp))

            val annotatedText = buildAnnotatedString {
                append("If you don't receive the code in 60 seconds\nClick here to ")

                pushStringAnnotation(tag = "RESEND", annotation = "resend")
                withStyle(
                    style = SpanStyle(
                        fontWeight = FontWeight.Bold,
                        textDecoration = TextDecoration.Underline,
                        color = colorffffff,
                        fontFamily = AppFonts.SF_PRO_REGULAR.fontFamily, fontSize = 15.sp
                    )
                ) {
                    append("Resend")
                }
                pop()
            }

            ClickableText(
                modifier = Modifier.padding(horizontal = 15.dp),
                text = annotatedText,
                onClick = { offset ->
                    annotatedText.getStringAnnotations(tag = "RESEND", start = offset, end = offset)
                        .firstOrNull()?.let {
                            // Handle resend click
                        }
                }, style = TextStyle(fontSize = 15.sp, color = color848484, fontFamily = AppFonts.SF_PRO_REGULAR.fontFamily, lineHeight = 18.sp)
            )

            Spacer(Modifier.height(30.dp))


            Button(
                onClick = {

                    if(checkOtp(otpValue = otpValue.value)) {
                        isError = false
                        Toast.makeText(context, "Good", Toast.LENGTH_SHORT).show()
                    } else {
                        Toast.makeText(context, "Invalid Otp", Toast.LENGTH_SHORT).show()
                        isError = true
                    }

                },
                modifier = Modifier              // 👈 use it here
                    .fillMaxWidth()
                    .padding(horizontal = 15.dp)
                    .height(48.dp),
                shape = RoundedCornerShape(25.dp),
                contentPadding = PaddingValues(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Transparent
                )
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            brush = if (otpValue.value.length != 4) {
                                Brush.horizontalGradient(
                                    colors = listOf(Color(0xFF323232), Color(0xFF323232))
                                )
                            } else {
                                Brush.horizontalGradient(
                                    colors = listOf(
                                        Color(0xFFFF3420),
                                        Color(0xFFF95949)
                                    )
                                )
                            },
                            shape = RoundedCornerShape(25.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = "Get OTP",
                            color = if(otpValue.value.length != 4) color848484 else colorffffff,
                            fontSize = 20.sp,
                            fontFamily = AppFonts.SF_PRO_BOLD.fontFamily
                        )

                        Spacer(Modifier.width(5.dp))

                        Image(
                            painter = painterResource(id = R.drawable.ic_arrow_right),
                            contentDescription = null,
                            modifier = Modifier
                                .width(16.dp)
                                .height(14.dp),
                            contentScale = ContentScale.Crop,
                            colorFilter = if(otpValue.value.length != 4) ColorFilter.tint(color848484) else ColorFilter.tint(colorffffff)
                        )

                    }

                }
            }
        }
    }
}

fun checkOtp(otpValue : String): Boolean {
    val originalOtp = "0412"
    return otpValue == originalOtp
}