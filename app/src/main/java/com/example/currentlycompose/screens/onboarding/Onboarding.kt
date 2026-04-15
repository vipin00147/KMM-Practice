package com.example.currentlycompose.onboarding

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.currentlycompose.R
import com.example.currentlycompose.UsernameColor
import com.example.currentlycompose.color808080
import com.example.currentlycompose.screens.theme.WhiteColor
import com.example.currentlycompose.utils.AppFonts
import com.example.currentlycompose.utils.AppRoutes
import com.example.currentlycompose.screens.customUI.GradientButton
import com.example.currentlycompose.screens.customUI.GradientDot
import com.example.currentlycompose.theme.CurrentlyComposeTheme

@Composable
fun OnboardingStep(navController: NavHostController) {


    val list = remember {
        mutableStateListOf(
            OnboardingSliderModel(
                "Real Moments",
                "Capture & Share everyday moments of your life with people you care.",
                R.drawable.image_onboarding_1
            ),
            OnboardingSliderModel(
                "Nearby Friends",
                "Discover who’s nearby &\nWhat they are doing right now?",
                R.drawable.image_onboarding_2
            ),
            OnboardingSliderModel(
                "Full Privacy",
                "Control who can see your profile, bio, links,\nmoment, location, chat everything!",
                R.drawable.image_onboarding_3
            ),
            OnboardingSliderModel(
                "Reward",
                "Withdraw Cash, Redeem Vouchers and\nShop exciting Gadgets using coins easily!",
                R.drawable.image_onboarding_4
            )
        )
    }

    val pagerState = rememberPagerState(pageCount = { list.size })

    Box(modifier = Modifier.fillMaxSize()) {

        Column(modifier = Modifier.fillMaxSize()) {

            // 🔥 Pager takes available space only (no overlap now)
            HorizontalPager(
                state = pagerState,
                modifier = Modifier.weight(1f)
            ) { page ->
                OnboardingSliderItem(sliderItem = list[page])
            }

            Box(modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding(),) {
                // 🔝 Top Gradient
                Image(
                    painter = painterResource(id = R.drawable.bottom_gradient),
                    contentDescription = null,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(167.dp)
                        .align(Alignment.BottomCenter),
                    contentScale = ContentScale.Crop
                )

                // 🔽 Bottom Content
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .navigationBarsPadding(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {


                    GradientDot(
                        totalDots = list.size,
                        selectedIndex = pagerState.currentPage
                    )

                    GradientButton(text = "Login / Sign up", onClick = {
                        navController.navigate(AppRoutes.ROUTE_AUTH_MOBILE_INPUT.route)
                    })


                    Text(
                        modifier = Modifier
                            .padding(horizontal = 15.dp, vertical = 5.dp),
                        text = "By continuing, I agree with the",
                        fontSize = 13.sp,
                        color = color808080,
                        fontFamily = AppFonts.MULI_REGULAR.fontFamily
                    )

                    Text(
                        modifier = Modifier.padding(horizontal = 15.dp),
                        text = "Currently Terms & Condition, Privacy Policy",
                        fontSize = 13.sp,
                        color = WhiteColor,
                        fontFamily = AppFonts.MULI_BOLD.fontFamily,
                        textDecoration = TextDecoration.Underline

                    )

                }
            }

        }

        // 🔝 Top Gradient
        Image(
            painter = painterResource(id = R.drawable.top_gradient),
            contentDescription = null,
            modifier = Modifier
                .fillMaxWidth()
                .height(167.dp)
                .align(Alignment.TopCenter),
            contentScale = ContentScale.Crop
        )

        // 🔝 Banner with spacing from top
        Image(
            painter = painterResource(id = R.drawable.currently_banner),
            contentDescription = null,
            modifier = Modifier
                .align(Alignment.TopCenter)
                .statusBarsPadding()
                .padding(top = 20.dp)
        )
    }

}

@Composable
fun OnboardingSliderItem(sliderItem: OnboardingSliderModel) {

    Box(modifier = Modifier.fillMaxSize()) {

        // Background Image
        Image(
            painter = painterResource(id = sliderItem.drawable),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )


        Box(modifier = Modifier.fillMaxWidth().align(Alignment.BottomCenter)) {

            // bottom Gradient
            Image(
                painter = painterResource(id = R.drawable.bottom_gradient),
                contentDescription = null,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(270.dp)
                    .align(Alignment.BottomCenter),
                contentScale = ContentScale.Crop
            )


            // Bottom-left text
            Column(Modifier.padding(16.dp).align(Alignment.BottomStart)) {
                Text(
                    text = sliderItem.title,
                    fontSize = 40.sp,
                    color = Color.White,
                    fontFamily = AppFonts.SATOSHI_BOLD.fontFamily
                )
                Text(
                    text = sliderItem.description,
                    fontSize = 15.sp,
                    color = UsernameColor,
                    fontFamily = AppFonts.MULI_REGULAR.fontFamily
                )
            }

        }


    }
}

data class OnboardingSliderModel(
    val title: String,
    val description: String,
    val drawable: Int
)