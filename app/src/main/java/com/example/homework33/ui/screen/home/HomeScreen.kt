package com.example.homework33.ui.screen.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults.buttonColors
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import com.example.homework33.R
import com.example.homework33.ui.screen.home.model.category.CategoryModel
import com.example.homework33.ui.screen.home.model.product.ProductModel
import com.example.homework33.ui.theme.Background
import com.example.homework33.ui.theme.BoxBackground
import com.example.homework33.ui.theme.DarkGray
import com.example.homework33.ui.theme.DarkGrayText
import com.example.homework33.ui.theme.RobotoFontFamily
import com.example.homework33.ui.theme.White


@Composable
fun HomeScreen(viewModel: HomeViewModel = hiltViewModel()) {
    val uiState by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.onEvent(HomeEvent.FetchProduct("all"))
        viewModel.onEvent(HomeEvent.FetchCategory)
    }

    HomeScreenContent(
        uiState,
        onEvent = viewModel::onEvent
    )
}

@Composable
private fun HomeScreenContent(
    uiState: HomeState,
    onEvent: (HomeEvent) -> Unit
){
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Background)
            .padding(horizontal = 28.dp)
    ) {

        if (uiState.loader){
            Loader()
        }

        Spacer(modifier = Modifier.height(60.dp))

        LazyRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(
                items = uiState.categoryList,
                key = {it.id}
            ){ category ->
                CategoryButtonItem(
                    category = category,
                    onClick = {
                        onEvent(HomeEvent.FetchProduct(category.category))
                        println("adas")
                    }
                )
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            items(
                items = uiState.productList,
                key = { it.id }
            ){ product ->
                ProductItem(product)
            }

        }

        Spacer(modifier = Modifier.height(32.dp))
    }
}

@Composable
private fun CategoryButtonItem(
    category: CategoryModel,
    onClick: () -> Unit
){
    Button(
        onClick = { onClick() },
        shape = RoundedCornerShape(12.dp),
        colors = buttonColors(
            contentColor = DarkGrayText,
            containerColor = DarkGray
        ),
        modifier = Modifier
            .defaultMinSize(52.dp)
            .height(52.dp),

    ) {
        Text(text = category.category)
    }
}

@Composable
private fun ProductItem(
    product: ProductModel
){

    Column(
        modifier = Modifier
            .width(150.dp)
            .wrapContentHeight()
    ) {
        Box(
            modifier = Modifier
                .clip(RoundedCornerShape(25.dp))
                .fillMaxWidth()
                .height(210.dp)
                .background(BoxBackground)
        ){

            AsyncImage(
                model = product.image,
                contentDescription = null,
                modifier = Modifier
                    .padding(top = 10.dp)
                    .fillMaxWidth()
                    .height(300.dp)
                    .align(Alignment.CenterEnd),
                contentScale = ContentScale.Crop,
                alignment = Alignment.TopEnd
            )

            IconButton(
                onClick = {},
                modifier = Modifier
                    .padding(
                        start = 16.dp,
                        bottom = 24.dp
                    )
                    .clip(CircleShape)
                    .size(36.dp)
                    .background(White)
                    .align(Alignment.BottomStart),
            ) {
                Image(
                    painter = painterResource(R.drawable.ic_favorite),
                    contentDescription = null
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            modifier = Modifier
                .fillMaxWidth()
                .wrapContentHeight(),
            text = product.title,
            color = DarkGrayText,
            fontSize = 14.sp,
            fontFamily = RobotoFontFamily,
            fontWeight = FontWeight.Normal
        )

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            modifier = Modifier
                .fillMaxWidth()
                .wrapContentHeight(),
            text = "$${product.price}",
            color = White,
            fontSize = 14.sp,
            fontFamily = RobotoFontFamily,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
private fun Loader(){
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator()
    }
}

@Composable
@Preview(showBackground = true)
fun HomeScreenPreview(){
    HomeScreenContent(
        uiState = HomeState(),
        onEvent = {}
    )
}