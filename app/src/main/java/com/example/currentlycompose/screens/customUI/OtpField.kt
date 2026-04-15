package com.example.currentlycompose.screens.customUI

import android.annotation.SuppressLint
import android.widget.Space
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Alignment.Companion
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.currentlycompose.color4D4D4D
import com.example.currentlycompose.colorBCFFC3
import com.example.currentlycompose.colorFF516E
import com.example.currentlycompose.utils.AppFonts
import com.example.currentlycompose.utils.bottomStroke
import kotlinx.coroutines.launch

// Zero-width space used as sentinel so "empty" boxes still have content
// and backspace always triggers onValueChange on soft keyboards.
private const val EMPTY_SENTINEL = "\u200B"

private fun String.isOtpEmpty() = this.isEmpty() || this == EMPTY_SENTINEL
private fun String.otpDisplay() = this.replace(EMPTY_SENTINEL, "")

private data class OtpField(
    val text: String,
    val index: Int,
    val focusRequester: FocusRequester? = null
)

@Composable
fun OtpInputField(
    otp: MutableState<String>, // The current OTP value.
    count: Int = 5, // Number of OTP boxes.
    otpTextType: KeyboardType = KeyboardType.Number,
    isError : Boolean,
) {

    val scope = rememberCoroutineScope()

    // Initialize state for each OTP box with its character and optional focus requester.
    val otpFieldsValues = remember {
        (0 until count).mapIndexed { index, i ->
            mutableStateOf(
                OtpField(
                    text = otp.value.getOrNull(i)?.toString() ?: EMPTY_SENTINEL,
                    index = index,
                    focusRequester = FocusRequester()
                )
            )
        }
    }

    // Update each OTP box's value when the overall OTP value changes, and manage focus.
    LaunchedEffect(key1 = otp.value) {
        for (i in otpFieldsValues.indices) {
            otpFieldsValues[i].value =
                otpFieldsValues[i].value.copy(otp.value.getOrNull(i)?.toString() ?: EMPTY_SENTINEL)
        }
        // Request focus on the first box if the OTP is blank (e.g., reset).
        if (otp.value.isBlank()) {
            try {
                otpFieldsValues[0].value.focusRequester?.requestFocus()
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    // Create a row of OTP boxes.
    Row (horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.padding(horizontal = 15.dp)){
        repeat(count) { index ->
            // For each OTP box, manage its value, focus, and what happens on value change.
            OtpBox(
                modifier = Modifier.bottomStroke(isError = isError, isDefaultView = if(index <= otp.value.length - 1) false else true, strokeWidth = 6.pxToDp())
                    .weight(1f),
                otpValue = otpFieldsValues[index].value,
                textType = otpTextType,
                textColor = if(isError) colorFF516E else colorBCFFC3,
                isLastItem = index == count - 1, // Check if this box is the last in the sequence.
                totalBoxCount = count,
                onValueChange = { newValue ->
                    // Handling logic for input changes, including moving focus and updating OTP state.
                    scope.launch {
                        handleOtpInputChange(index, count, newValue, otpFieldsValues, otp)
                    }
                },
                onFocusSet = { focusRequester ->
                    // Save the focus requester for each box to manage focus programmatically.
                    otpFieldsValues[index].value = otpFieldsValues[index].value.copy(focusRequester = focusRequester)
                },
                onNext = {
                    // Attempt to move focus to the next box when the "next" action is triggered.
                    focusNextBox(index, count, otpFieldsValues)
                },
            )
        }
    }
}


private fun handleOtpInputChange(
    index: Int,
    count: Int,
    newValue: String,
    otpFieldsValues: List<MutableState<OtpField>>,
    otp: MutableState<String>
) {
    // Strip any sentinel characters from the incoming value.
    val cleaned = newValue.replace(EMPTY_SENTINEL, "")

    // Backspace on an already-empty box: move focus to previous box and clear it.
    if (cleaned.isEmpty() && otpFieldsValues[index].value.text.isOtpEmpty()) {
        otpFieldsValues[index].value = otpFieldsValues[index].value.copy(text = EMPTY_SENTINEL)
        if (index > 0) {
            otpFieldsValues[index - 1].value = otpFieldsValues[index - 1].value.copy(text = EMPTY_SENTINEL)
            try {
                otpFieldsValues[index - 1].value.focusRequester?.requestFocus()
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    } else if (cleaned.isEmpty()) {
        // Normal delete: clear current box.
        otpFieldsValues[index].value = otpFieldsValues[index].value.copy(text = EMPTY_SENTINEL)
    } else if (cleaned.length == 1) {
        // Single character typed.
        otpFieldsValues[index].value = otpFieldsValues[index].value.copy(text = cleaned)
    } else if (cleaned.length == 2) {
        // Typing while box already has a char — take the new one.
        otpFieldsValues[index].value =
            otpFieldsValues[index].value.copy(text = cleaned.last().toString())
    } else {
        // Pasting multiple characters.
        cleaned.forEachIndexed { i, char ->
            if (index + i < count) {
                otpFieldsValues[index + i].value =
                    otpFieldsValues[index + i].value.copy(text = char.toString())
            }
        }
    }

    // Update the overall OTP state (exclude sentinels).
    otp.value = otpFieldsValues.joinToString("") { it.value.text.otpDisplay() }

    // Track whether this was a backspace-on-empty (focus already moved above).
    val wasBackspaceOnEmpty = cleaned.isEmpty() && otpFieldsValues[index].value.text == EMPTY_SENTINEL && index > 0

    try {
        // Manage focus after input.
        if (wasBackspaceOnEmpty) {
            // Focus already moved in the backspace-on-empty block above; nothing to do.
        } else if (cleaned.isNotEmpty() && index < count - 1) {
            otpFieldsValues.getOrNull(index + 1)?.value?.focusRequester?.requestFocus()
        }
    } catch (e: Exception) {
        e.printStackTrace()
    }
}

private fun focusNextBox(
    index: Int,
    count: Int,
    otpFieldsValues: List<MutableState<OtpField>>
) {
    if (index + 1 < count) {
        // Move focus to the next box if the current one is filled and it's not the last box.
        try {
            otpFieldsValues[index + 1].value.focusRequester?.requestFocus()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}


@SuppressLint("RememberInComposition")
@Composable
private fun OtpBox(
    modifier: Modifier,
    otpValue: OtpField, // Current value of this OTP box.
    textType: KeyboardType = KeyboardType.Number,
    textColor: Color = colorBCFFC3,
    isLastItem: Boolean, // Whether this box is the last in the sequence.
    totalBoxCount: Int, // Total number of OTP boxes for layout calculations.
    onValueChange: (String) -> Unit, // Callback for when the value changes.
    onFocusSet: (FocusRequester) -> Unit, // Callback to set focus requester.
    onNext: () -> Unit, // Callback for handling "next" action, typically moving focus forward.
) {
    val focusManager = LocalFocusManager.current
    val focusRequest = otpValue.focusRequester ?: FocusRequester()
    val keyboardController = LocalSoftwareKeyboardController.current

    // Calculate the size of the box based on screen width and total count.
    // If you're using this in Kotlin multiplatform mobile
    // val screenWidth = LocalWindowInfo.current.containerSize.width
    // If you're using this in Android
    val screenWidth = LocalConfiguration.current.screenWidthDp.dp.dpToPx().toInt()
    val paddingValue = 5
    val totalBoxSize = (screenWidth / totalBoxCount) - paddingValue * totalBoxCount

    Box(
        modifier = modifier
            .width(totalBoxSize.pxToDp())
            .padding(bottom = 10.dp)
            .height((totalBoxSize / 2).pxToDp()),
        contentAlignment =Alignment.BottomCenter
    ) {
        BasicTextField(
            value = TextFieldValue(otpValue.text, TextRange(maxOf(0, otpValue.text.length))),
            onValueChange = {
                // Logic to prevent re-triggering onValueChange when focusing.
                if (!it.text.equals(otpValue)) {
                    onValueChange(it.text)
                }
            },
            // Setup for focus and keyboard behavior.
            modifier = Modifier
                .testTag("otpBox${otpValue.index}")
                .focusRequester(focusRequest)
                .onGloballyPositioned {
                    onFocusSet(focusRequest)
                },
            textStyle = MaterialTheme.typography.titleLarge.copy(
                textAlign = TextAlign.Center,
                color = textColor,
                fontFamily = AppFonts.SF_PRO_REGULAR.fontFamily,
                fontSize = 25.sp
            ),
            keyboardOptions = KeyboardOptions(
                keyboardType = textType,
                imeAction = if (isLastItem) ImeAction.Done else ImeAction.Next
            ),
            keyboardActions = KeyboardActions(
                onNext = {
                   // onNext()
                },
                onDone = {
                    // Hide keyboard and clear focus when done.
                    keyboardController?.hide()
                    focusManager.clearFocus()
                }
            ),
            singleLine = true,
            visualTransformation = getVisualTransformation(textType),
        )
    }
}

@Composable
private fun getVisualTransformation(textType: KeyboardType) =
    if (textType == KeyboardType.NumberPassword || textType == KeyboardType.Password) PasswordVisualTransformation() else VisualTransformation.None

@Composable
fun Dp.dpToPx() = with(LocalDensity.current) { this@dpToPx.toPx() }


@Composable
fun Int.pxToDp() = with(LocalDensity.current) { this@pxToDp.toDp() }

@Preview
@Composable
fun OtpView_Preivew() {
    MaterialTheme {
        val isError by remember { mutableStateOf(false) }
        val otpValue = remember {
            mutableStateOf("124")
        }
        Column {
         /*   OtpInputField(
                otp = otpValue,
                count = 4,
                otpBoxModifier = Modifier
                    .border(1.pxToDp(), Color.Black)
                    .background(Color.White),
                otpTextType = KeyboardType.Number,
                isError = false
            )*/

            /*OtpInputField(
                otp = otpValue,
                count = 4,
                otpTextType = KeyboardType.NumberPassword,
                otpBoxModifier = Modifier
                    .border(3.pxToDp(), Color.Gray)
                    .background(Color.White),
                isError = false
            )*/

            /*OtpInputField(
                otp = otpValue,
                count = 5,
                otpBoxModifier = Modifier
                    .border(7.pxToDp(), Color(0xFF277F51), shape = RoundedCornerShape(12.pxToDp())),
                isError = false
            )*/

            OtpInputField(
                otp = otpValue,
                count = 4,
                isError = isError,
            )
        }
    }
}