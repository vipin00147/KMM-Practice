package com.example.currentlycompose.screens.customUI

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.TextUnitType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.currentlycompose.UsernameColor
import com.example.currentlycompose.color2F2F2F
import com.example.currentlycompose.color414045
import com.example.currentlycompose.colorBAF6F8
import com.example.currentlycompose.colorffffff
import com.example.currentlycompose.utils.AppFonts

@Preview
@Composable
private fun preview() {
    MobileNumberInputView(isEditable = false, showChangeView = true, phoneNumber = "9671753743", onMobileNumberChanged = {}, changeMobileNumber = {})
}
@Composable
fun MobileNumberInputView(onMobileNumberChanged : (String) -> Unit, isEditable : Boolean, showChangeView : Boolean = false, phoneNumber : String, changeMobileNumber : () -> Unit) {

    var phoneNumber by remember { mutableStateOf(phoneNumber) }

    Box(
        Modifier
            .fillMaxWidth()
            .padding(horizontal = 15.dp, vertical = 10.dp)
            .height(48.dp)
            .background(color = color2F2F2F, shape = RoundedCornerShape(10.dp))
            .border(
                width = 1.dp,
                color = color414045,
                shape = RoundedCornerShape(10.dp)
            )
    )
    {

        Row(
            Modifier.fillMaxSize(),
            horizontalArrangement = Arrangement.Start,
            verticalAlignment = Alignment.CenterVertically
        ) {

            Text(
                modifier = Modifier.padding(start = 10.dp, end = 10.dp, bottom = 3.dp),
                text = "IN +91",
                fontSize = 20.sp,
                color = colorBAF6F8,
                fontFamily = AppFonts.SATOSHI_MEDIUM.fontFamily
            )

            VerticalDivider(thickness = 1.dp, color = color414045)

            TextField(
                enabled = isEditable,
                value = phoneNumber,
                onValueChange = {
                    val filtered = it.filter { char -> char.isDigit() }
                    phoneNumber = filtered.take(10)
                    onMobileNumberChanged.invoke(phoneNumber)
                },
                placeholder = {
                    Text(
                        text = "Phone Number",
                        fontSize = 15.sp,
                        fontFamily = AppFonts.SATOSHI_BOLD.fontFamily,
                        color = UsernameColor,
                        lineHeight = 18.sp
                    )
                },
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Number
                ),
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(end = 5.dp)
                    .weight(1f),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color.Transparent,
                    unfocusedContainerColor = Color.Transparent,
                    disabledContainerColor = Color.Transparent,
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent
                ),
                textStyle = TextStyle(
                    fontSize = 15.sp,
                    fontFamily = AppFonts.SATOSHI_BOLD.fontFamily,
                    color = colorffffff,
                    lineHeight = 18.sp,

                    )
            )

            if(showChangeView) {
                Text(
                    modifier = Modifier.padding(end = 10.dp).clickable {
                        changeMobileNumber.invoke()
                    },
                    text = "Change",
                    fontSize = 16.sp,
                    color = colorBAF6F8,
                    fontFamily = AppFonts.SF_PRO_MEDIUM.fontFamily
                )
            }
        }
    }

}