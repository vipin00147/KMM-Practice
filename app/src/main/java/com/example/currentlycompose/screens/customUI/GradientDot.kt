package com.example.currentlycompose.screens.customUI

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.SolidColor


@Composable
fun GradientDot(totalDots: Int, selectedIndex: Int) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 10.dp),
        horizontalArrangement = Arrangement.Center
    ) {
        repeat(totalDots) { index ->

            val isSelected = index == selectedIndex

            Box(
                modifier = Modifier
                    .padding(4.dp)
                    .size(8.dp) // optional size change
                    .clip(CircleShape)
                    .background(
                        if (isSelected) {
                            Brush.horizontalGradient(
                                colors = listOf(
                                    Color(0xFFB85C4D),
                                    Color(0xFFB12A5B)
                                )
                            )
                        } else {
                            SolidColor(Color.Gray)
                        }
                    )
            )
        }
    }
}