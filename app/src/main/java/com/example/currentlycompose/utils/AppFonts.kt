package com.example.currentlycompose.utils

import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import com.example.currentlycompose.R

enum class AppFonts(val fontFamily: FontFamily) {
    SATOSHI_BOLD(FontFamily(Font(R.font.satoshi_bold))),
    SATOSHI_MEDIUM(FontFamily(Font(R.font.satoshi_medium))),
    MULI_REGULAR(FontFamily(Font(R.font.muli))),
    MULI_BOLD(FontFamily(Font(R.font.muli_bold))),
    SF_PRO_BOLD(FontFamily(Font(R.font.sf_pro_bold))),
    SF_PRO_MEDIUM(FontFamily(Font(R.font.sf_pro_medium))),
    SF_PRO_REGULAR(FontFamily(Font(R.font.sf_pro_regular))),
    BAYON_REGULAR(FontFamily(Font(R.font.bayon)))
}