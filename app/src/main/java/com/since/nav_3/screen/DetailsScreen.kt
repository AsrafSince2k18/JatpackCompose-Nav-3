package com.since.nav_3.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.since.nav_3.demo.model.DetailsViewModel


@Composable
fun DetailsScreen(
    viewModel: DetailsViewModel
) {

    val note by viewModel.note.collectAsStateWithLifecycle()


        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(note?.color ?: Color.Red),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                text = note!!.id.toString(),
                style = TextStyle(
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 22.sp
                )
            )


            Text(
                text = note?.title ?: "Null",
                style = TextStyle(
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 22.sp
                )
            )


            Text(
                text = note?.content ?: "Null",
                style = TextStyle(
                    fontSize = 12.sp
                )
            )

        }


}