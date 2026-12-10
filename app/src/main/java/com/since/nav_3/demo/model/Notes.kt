package com.since.nav_3.demo.model

import androidx.compose.ui.graphics.Color
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlin.random.Random

data class Notes(

    val id:Int,
    val title: String,
    val content: String,
    val color: Color

)


val notesList = List(100){
    Notes(
        id=it,
        title = "Creates a new read-only",
        content = "sequentially starting from the first",
        color = Color(Random.nextLong(0XFFFFFFFF)).copy(0.5f)
    )
}


class DetailsViewModel(
    private val id:Int
): ViewModel(){

    private val _note = MutableStateFlow<Notes?>(
        notesList.firstOrNull { it.id==id }
    )

    val note = _note.asStateFlow()




}
