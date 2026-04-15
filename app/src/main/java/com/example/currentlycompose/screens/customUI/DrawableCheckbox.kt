package com.example.currentlycompose.screens.customUI

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.currentlycompose.R

@Composable
fun DrawableCheckbox(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Image(
        painter = painterResource(
            if (checked) R.drawable.ic_checked else R.drawable.ic_unchcked
        ),
        contentDescription = null,
        modifier = Modifier
            .size(24.dp)
            .clickable {
                onCheckedChange(!checked)
            }
    )
}