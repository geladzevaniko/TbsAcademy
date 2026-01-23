package com.example.composetemplate.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import com.example.composetemplate.R
import com.example.composetemplate.ui.screen.model.ChatModel
import com.example.composetemplate.ui.theme.Background
import com.example.composetemplate.ui.theme.ChatAppRad
import com.example.composetemplate.ui.theme.ChatAppSpacer
import com.example.composetemplate.ui.theme.Green
import com.example.composetemplate.ui.theme.White

@Composable
fun HomeScreen(viewModel: HomeViewModel = hiltViewModel()) {

    val uiState by viewModel.state.collectAsStateWithLifecycle()

    HomeScreenContent(uiState)
}

@Composable
private fun HomeScreenContent(
    uiState: HomeState
){
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Background)
            .padding(
                horizontal = ChatAppSpacer.spacer28,
                vertical = ChatAppSpacer.spacer28
            )
    ) {
        Search()
        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            items(
                items = uiState.chatList,
                key = {it.id}
            ){ chat ->
                ChatItem(chat = chat)
            }
        }
    }

}

@Composable
private fun Search(){
    var text by remember { mutableStateOf("") }

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        OutlinedTextField(
            value = text,
            modifier = Modifier.width(236.dp),
            onValueChange = { newText ->
                text = newText
            },

        )

        IconButton(
            onClick = {},
            modifier = Modifier
                .clip(ChatAppRad.radius12)
                .size(60.dp)
                .background(Green),
        ) {
            Icon(
                painter = painterResource(R.drawable.ic_filter),
                contentDescription = null
            )
        }
    }
}

@Composable
private fun ChatItem(
    chat: ChatModel
) = with(chat) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(ChatAppSpacer.spacer12),
        verticalAlignment = Alignment.CenterVertically
    ) {
        AsyncImage(
            model = image,
            contentDescription = null,
            modifier = Modifier
                .size(60.dp)
                .clip(CircleShape),
            placeholder = painterResource(R.drawable.ic_launcher_background),
            error = painterResource(R.drawable.ic_launcher_background)
        )

        Spacer(modifier = Modifier.width(12.dp))

        Column(
            modifier = Modifier.weight(1f)
        ) {
            Text(
                text = owner,
                color = Color.White,
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp
            )

            Spacer(modifier = Modifier.height(ChatAppSpacer.spacer5))

            Text(
                text = lastMessage,
                color = Color.Gray,
                fontSize = 14.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }

        Column(
            horizontalAlignment = Alignment.End
        ) {
            Text(
                text = lastActive,
                color = Color.Gray,
                fontSize = 12.sp
            )

            Spacer(modifier = Modifier.height(ChatAppSpacer.spacer5))

            if (unreadMessages > 0) {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .size(20.dp)
                        .background(Green, CircleShape)
                ) {
                    Text(
                        text = unreadMessages.toString(),
                        color = Color.White,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@Composable
@Preview(showBackground = true)
private fun HomeScreenPreview(){
    HomeScreenContent(uiState = HomeState())
}