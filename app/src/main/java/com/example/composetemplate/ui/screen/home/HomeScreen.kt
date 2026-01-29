package com.example.composetemplate.ui.screen.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.composetemplate.R
import com.example.composetemplate.ui.common.LocalSnackbarHostState
import com.example.composetemplate.ui.component.AppAsyncImage
import com.example.composetemplate.ui.component.CommentTextField
import com.example.composetemplate.ui.component.HorizontalLine
import com.example.composetemplate.ui.screen.home.model.post.PostModel
import com.example.composetemplate.ui.screen.home.model.story.StoryModel
import com.example.composetemplate.ui.theme.AppFixedColors
import com.example.composetemplate.ui.theme.AppRadius
import com.example.composetemplate.ui.theme.AppSpacer
import com.example.composetemplate.ui.theme.CustomTheme
import com.example.composetemplate.ui.util.collectWithLifecycle

@Composable
fun HomeScreen(viewModel: HomeViewModel = hiltViewModel()) {
    val uiState by viewModel.state.collectAsStateWithLifecycle()
    val snackBarHostState = LocalSnackbarHostState.current

    viewModel.sideEffect.collectWithLifecycle { sideEffect ->
        when(sideEffect){
            is HomeSideEffect.ShowSnackBar -> {
                snackBarHostState.showSnackbar(sideEffect.message)
            }
        }
    }

    HomeScreenContent(
        uiState = uiState
    )
}

@Composable
private fun HomeScreenContent(
    uiState: HomeState,
){
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(CustomTheme.colors.background)
            .padding(horizontal = AppSpacer.spacer28),
        verticalArrangement = Arrangement.spacedBy(AppSpacer.spacer24)
    ) {

        item{
            Spacer(Modifier.height(AppSpacer.spacer48))
        }

        item {
            LazyRow (
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(AppSpacer.spacer19)
            ){
                items(
                    items = uiState.storyList
                ){ story ->
                    StoryItem(story)
                }
            }
        }

        items(
            items = uiState.postList
        ){ post ->
            PostItem(post)
        }


        if (uiState.isLoading){
            item {
                Loader()
            }
        }
    }
}

@Composable
private fun StoryItem(
    story: StoryModel
) = with(story){
    Box(
        modifier = Modifier
            .width(143.dp)
            .height(200.dp)
    ) {
        cover?.let {
            AppAsyncImage(
                imgUrl = cover,
                modifier = Modifier
                    .clip(AppRadius.radius25)
                    .fillMaxSize()
            )
        }

        Text(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(
                    horizontal = AppSpacer.spacer20,
                    vertical = AppSpacer.spacer26
                ),
            text = title,
            style = CustomTheme.typography.labelNormal,
            color = AppFixedColors.White
        )
    }
}

@Composable
private fun PostItem(
    post: PostModel
) = with(post){
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(AppRadius.radius25)
            .background(CustomTheme.colors.surface)
            .padding(
                horizontal = AppSpacer.spacer19,
                vertical = AppSpacer.spacer24
            )
    ){
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            avatar?.let {
                AppAsyncImage(
                    imgUrl = avatar,
                    modifier = Modifier
                        .clip(AppRadius.radius50)
                        .size(48.dp)
                )
            }

            Spacer(Modifier.width(AppSpacer.spacer15))

            Column {
                Text(
                    text = fullName,
                    style = CustomTheme.typography.labelNormal,
                    color = CustomTheme.colors.onSurface
                )

                Spacer(Modifier.height(AppSpacer.spacer5))

                Text(
                    text = postDate,
                    style = CustomTheme.typography.labelSmall,
                    color = CustomTheme.colors.onSurfaceSecondary
                )
            }
        }

        Spacer(Modifier.height(AppSpacer.spacer10))

        postDesc?.let {
            Text(
                text = postDesc,
                style = CustomTheme.typography.labelSmall,
                color = CustomTheme.colors.onSurface
            )
        }

        Spacer(Modifier.height(AppSpacer.spacer10))

        when(images.size){
            1 -> SingleImg(images)
            2 -> DoubleImg(images)
            3 -> TripleImg(images)
        }

        Spacer(Modifier.height(AppSpacer.spacer15))

        HorizontalLine(
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(AppSpacer.spacer19))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    painter = painterResource(R.drawable.ic_comment),
                    contentDescription = null,
                    tint = CustomTheme.colors.onSurfaceSecondary
                )

                Spacer(Modifier.width(AppSpacer.spacer10))

                Text(
                    text = commentsCount,
                    style = CustomTheme.typography.labelSmall,
                    color = CustomTheme.colors.onSurfaceSecondary
                )
            }

            Row(
                verticalAlignment = Alignment.CenterVertically

            ) {
                Icon(
                    painter = painterResource(R.drawable.ic_like),
                    contentDescription = null,
                    tint = CustomTheme.colors.onSurfaceSecondary
                )

                Spacer(Modifier.width(AppSpacer.spacer10))

                Text(
                    text = likesCount,
                    style = CustomTheme.typography.labelSmall,
                    color = CustomTheme.colors.onSurfaceSecondary
                )
            }

            Row(
                verticalAlignment = Alignment.CenterVertically

            ) {
                Icon(
                    painter = painterResource(R.drawable.ic_share),
                    contentDescription = null,
                    tint = CustomTheme.colors.onSurfaceSecondary
                )

                Spacer(Modifier.width(AppSpacer.spacer10))

                Text(
                    text = stringResource(R.string.share),
                    style = CustomTheme.typography.labelSmall,
                    color = CustomTheme.colors.onSurfaceSecondary
                )
            }
        }

        Spacer(Modifier.height(AppSpacer.spacer19))

        HorizontalLine(
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(AppSpacer.spacer15))

        Row(
            modifier = Modifier.fillMaxWidth(),
        ) {
            AppAsyncImage(
                imgUrl = "",
                modifier = Modifier
                    .size(48.dp)
                    .clip(AppRadius.radius50)
            )

            Spacer(Modifier.width(AppSpacer.spacer10))

            CommentTextField(
                value = "",
                onValueChange = { }
            )
        }
    }
}

@Composable
private fun SingleImg(
    imgUrl: List<String>
){
    AppAsyncImage(
        imgUrl = imgUrl[0],
        modifier = Modifier
            .padding(
                horizontal = AppSpacer.spacer35,
                vertical = AppSpacer.spacer10
            )
            .fillMaxWidth()
            .height(400.dp)
            .clip(AppRadius.radius25)
    )
}

@Composable
private fun DoubleImg(
    imgUrl: List<String>
){
    Row {
        AppAsyncImage(
            imgUrl = imgUrl[0],
            modifier = Modifier
                .weight(1f)
                .height(250.dp)
                .clip(AppRadius.radius25)
        )

        Spacer(Modifier.width(AppSpacer.spacer10))

        AppAsyncImage(
            imgUrl = imgUrl[1],
            modifier = Modifier
                .weight(1f)
                .height(250.dp)
                .clip(AppRadius.radius25)
        )
    }
}

@Composable
private fun TripleImg(
    imgUrl: List<String>
){
    Row(
        modifier = Modifier.height(250.dp)
    ){
        AppAsyncImage(
            imgUrl = imgUrl[0],
            modifier = Modifier
                .weight(1f)
                .fillMaxHeight()
                .clip(AppRadius.radius25)
        )

        Spacer(Modifier.width(AppSpacer.spacer10))

        Column (
            modifier = Modifier
                .weight(1f)
                .fillMaxHeight()
        ) {
            AppAsyncImage(
                imgUrl = imgUrl[1],
                modifier = Modifier
                    .weight(1f)
                    .clip(AppRadius.radius25)
            )

            Spacer(Modifier.height(AppSpacer.spacer10))

            AppAsyncImage(
                imgUrl = imgUrl[2],
                modifier = Modifier
                    .weight(1f)
                    .clip(AppRadius.radius25)
            )
        }
    }
}

@Composable
private fun Loader(){
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(CustomTheme.colors.background),
        contentAlignment = Alignment.Center
    ){
        CircularProgressIndicator()
    }
}

@Preview(showBackground = true)
@Composable
fun HomeScreenPreviewDark() {
    HomeScreenContent(
        uiState = HomeState(),
    )
}