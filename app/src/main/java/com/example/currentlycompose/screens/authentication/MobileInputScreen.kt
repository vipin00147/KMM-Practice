package com.example.currentlycompose.screens.authentication

import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.OnBackPressedCallback
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.ime
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.ModalBottomSheetProperties
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.navigation.NavHostController
import com.example.currentlycompose.R
import com.example.currentlycompose.colorB5B5B5
import com.example.currentlycompose.colorffffff
import com.example.currentlycompose.screens.bottomSheets.OtpInputScreen
import com.example.currentlycompose.utils.AppFonts
import com.example.currentlycompose.screens.customUI.DrawableCheckbox
import com.example.currentlycompose.screens.customUI.GradientButton
import com.example.currentlycompose.screens.customUI.MobileNumberInputView
import com.example.currentlycompose.theme.CurrentlyComposeTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MobileInputScreen(navController: NavHostController) {

    var phoneNumber by remember { mutableStateOf("") }
    var isPolicyAccepted by remember { mutableStateOf(true) }

    var showOtpBottomSheet by remember { mutableStateOf(false) }
    val otpBottomSheetState = rememberModalBottomSheetState(skipPartiallyExpanded = false)


    val focusManager = LocalFocusManager.current
    val keyboardController = LocalSoftwareKeyboardController.current
    val imeInsets = WindowInsets.ime
    val density = LocalDensity.current
    val context = LocalContext.current
    val activity = context as? ComponentActivity

    DisposableEffect(Unit) {
        val callback = object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                if (!showOtpBottomSheet) {
                    isEnabled = false
                    activity?.onBackPressedDispatcher?.onBackPressed()
                    return
                }

                val isKeyboardOpen = imeInsets.getBottom(density) > 0
                if (isKeyboardOpen) {
                    keyboardController?.hide()
                    focusManager.clearFocus()
                } else {
                    showOtpBottomSheet = false
                }
            }
        }
        activity?.onBackPressedDispatcher?.addCallback(callback)
        onDispose {
            callback.remove()
        }
    }

    Box(Modifier.fillMaxSize()) {

        Image(
            painter = painterResource(id = R.drawable.bg_auth_screen),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .imePadding()
                .navigationBarsPadding()
                .padding(bottom = 15.dp)
        ) {

            // 🔽 Bottom Content
            Column(
                modifier = Modifier.fillMaxSize().weight(1f)
            )
            {

                Text(
                    modifier = Modifier.padding(start = 15.dp, end = 15.dp, top = 94.dp),
                    text = "Welcome to Currently",
                    fontSize = 15.sp,
                    lineHeight = 30.sp,
                    color = colorB5B5B5,
                    fontFamily = AppFonts.SF_PRO_REGULAR.fontFamily
                )

                Text(
                    modifier = Modifier.padding(start = 15.dp, end = 15.dp),
                    text = "what’s your phone\nnumber?",
                    fontSize = 35.sp,
                    lineHeight = 35.sp,
                    color = colorffffff,
                    fontFamily = AppFonts.BAYON_REGULAR.fontFamily
                )

                MobileNumberInputView(onMobileNumberChanged = {
                    phoneNumber = it
                }, isEditable = true,
                    showChangeView = false,
                    phoneNumber = phoneNumber,
                    changeMobileNumber = {})

                Row(
                    Modifier.fillMaxWidth().padding(horizontal = 15.dp, vertical = 10.dp).clickable(
                    onClick = {
                        isPolicyAccepted = !isPolicyAccepted
                    }
                )) {

                    DrawableCheckbox(
                        checked = isPolicyAccepted,
                        onCheckedChange = {
                            isPolicyAccepted = it
                        }
                    )

                    Text(
                        modifier = Modifier.padding(start = 10.dp),
                        text = "By continuing, I accept Terms of Use & Privacy Policy",
                        fontSize = 15.sp,
                        color = colorB5B5B5,
                        fontFamily = AppFonts.SF_PRO_REGULAR.fontFamily
                    )
                }
            }

            GradientButton(text = "Get OTP", onClick = {
                showOtpBottomSheet = true
            })
        }


        if (showOtpBottomSheet) {
            ModalBottomSheet(
                onDismissRequest = { showOtpBottomSheet = false },
                sheetState = otpBottomSheetState,
                dragHandle = null,
                modifier = Modifier.statusBarsPadding().navigationBarsPadding(),
                properties = ModalBottomSheetProperties(
                    shouldDismissOnBackPress = false
                )
            ) {
                OtpInputScreen(
                    phoneNumber = phoneNumber,
                    changeMobileNumber = {
                        showOtpBottomSheet = false
                    }
                )
            }
        }
    }
}