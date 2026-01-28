package com.example.composetemplate.ui.screen.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.util.lerp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.composetemplate.R
import com.example.composetemplate.ui.compoent.AppAsyncImage
import com.example.composetemplate.ui.compoent.AppIconImage
import com.example.composetemplate.ui.compoent.AppRatingBar
import com.example.composetemplate.ui.compoent.AppWhiteText
import com.example.composetemplate.ui.compoent.SwitchButton
import com.example.composetemplate.ui.screen.home.model.HomeEvent
import com.example.composetemplate.ui.screen.home.model.LocationModel
import com.example.composetemplate.ui.theme.AppSpacer
import com.example.composetemplate.ui.theme.AppTheme
import com.example.composetemplate.ui.theme.CustomTheme
import kotlin.math.absoluteValue


@Composable
fun HomeScreen(
    viewModel: HomeViewModel = hiltViewModel(),
){
    val uiState by viewModel.state.collectAsStateWithLifecycle()

    AppTheme(darkTheme = uiState.isDark) {
        HomeScreenContent(uiState, viewModel::onEvent)
    }
}

@Composable
private fun HomeScreenContent(
    uiState: HomeState,
    onEvent: (HomeEvent) -> Unit
){
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CustomTheme.colors.background)
    ) {

        if (uiState.isLoading){
            Loader()
        }

        Spacer(Modifier.height(AppSpacer.spacer50))

        Row (
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = AppSpacer.spacer44),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = stringResource(R.string.statistics),
                style = CustomTheme.typography.titleLarge,
                color = CustomTheme.colors.onBackground,
            )

            SwitchButton(
                isDark = uiState.isDark,
                onToggle = { onEvent(HomeEvent.ChangeTheme(it)) }
            )
        }

        Spacer(Modifier.height(AppSpacer.spacer18))

        val pagerState = rememberPagerState(
            pageCount = { uiState.locationList.size }
        )

        HorizontalPager(
            state = pagerState,
            modifier = Modifier
                .fillMaxWidth()
                .height(570.dp),
            contentPadding = PaddingValues(horizontal = AppSpacer.spacer33),
            pageSpacing = AppSpacer.spacer18
        ) { page ->

            val pageOffset = (
                    (pagerState.currentPage - page) + pagerState.currentPageOffsetFraction
                    ).absoluteValue

            LocationItem(
                locationItem = uiState.locationList[page],
                modifier = Modifier.graphicsLayer {
                    val scale = lerp(
                        start = 0.85f,
                        stop = 1f,
                        fraction = 1f - pageOffset.coerceIn(0f, 1f)
                    )
                    scaleX = 1f
                    scaleY = scale
                }
            )
        }
    }
}

@Composable
private fun LocationItem(
    locationItem: LocationModel,
    modifier : Modifier
) = with(locationItem){
    Box(
        modifier = modifier.fillMaxWidth()
    ) {
        image?.let {
            AppAsyncImage(image)

        }
        Spacer(Modifier.height(AppSpacer.spacer40))

        Row (
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.TopStart)
                .padding(
                    start = AppSpacer.spacer33,
                    end = AppSpacer.spacer33,
                    top = AppSpacer.spacer40
                ),
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {

            Row (
                verticalAlignment = Alignment.CenterVertically
            ) {
                AppIconImage(R.drawable.ic_pin)

                AppWhiteText(location)
            }

            Row (
                verticalAlignment = Alignment.CenterVertically
            ) {
                AppIconImage(R.drawable.ic_flame)

                AppWhiteText(altitudeM)
            }
        }

        Text(
            text = title,
            style = CustomTheme.typography.bodyLarge,
            color = CustomTheme.colors.white,
            lineHeight = 40.sp,
            modifier = Modifier
                .width(250.dp)
                .padding(
                    horizontal = 30.dp,
                    vertical = 97.dp
                )
                .align(Alignment.BottomStart),
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.BottomStart)
                .padding(
                    horizontal = AppSpacer.spacer30,
                    vertical = AppSpacer.spacer44
                ),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            AppWhiteText(price)

            AppRatingBar(stars)
        }
    }
}

@Composable
private fun Loader() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator()
    }
}

//@Preview(showBackground = true)
//@Composable
//fun HomeScreenPreviewLight() {
//    AppTheme(darkTheme = false) {
//        HomeScreenContent()
//    }
//}

@Preview(showBackground = true)
@Composable
fun HomeScreenPreviewDark() {
    AppTheme(darkTheme = true) {
        HomeScreenContent(
            uiState = HomeState(),
            onEvent = { }
        )
    }
}