package com.since.nav_3.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import androidx.savedstate.serialization.SavedStateConfiguration
import com.since.nav_3.demo.model.DetailsViewModel
import com.since.nav_3.demo.model.Notes
import com.since.nav_3.demo.model.notesList
import com.since.nav_3.nav.root.DetailRoot
import com.since.nav_3.nav.root.HomeRoot
import kotlinx.serialization.modules.SerializersModule
import kotlinx.serialization.modules.polymorphic
import kotlinx.serialization.modules.subclass

@Composable
fun HomeScreenRoot() {

    val backStack = rememberNavBackStack(
        configuration = SavedStateConfiguration {
            serializersModule= SerializersModule {
                polymorphic(NavKey::class){
                    subclass(HomeRoot::class, HomeRoot.serializer())
                    subclass(DetailRoot::class, DetailRoot.serializer())
                }
            }
        },
        HomeRoot
    )


    NavDisplay(
        modifier=Modifier
            .fillMaxSize(),
        backStack = backStack,
        entryDecorators = listOf(
            rememberSaveableStateHolderNavEntryDecorator(),
            rememberViewModelStoreNavEntryDecorator()
        ),
        entryProvider = entryProvider {
            entry<HomeRoot> {
                HomeScreen {
                    backStack.add(DetailRoot(it))
                }
            }

            entry<DetailRoot> {
                val viewmodel = viewModel<DetailsViewModel>(
                    factory = object : ViewModelProvider.Factory {
                        override fun <T : ViewModel> create(modelClass: Class<T>): T {
                            return DetailsViewModel(it.id) as T
                        }
                    }
                )

                DetailsScreen(viewmodel)


            }

        }
    )


}




@Composable
fun HomeScreen(
    onClick: (Int) -> Unit
) {

    LazyColumn(
        modifier = Modifier
            .fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {

        items(notesList){note->
            NoteCard(
                notes = note
            ) {
                onClick(it)
            }
        }

    }


}

@Composable
fun NoteCard(
    notes: Notes,
    onClick:(Int) -> Unit
) {

    Card(
        onClick = {
            onClick(notes.id)
        },
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = notes.color
        ),
        modifier = Modifier
            .padding(4.dp)
    ) {
        Column(
            modifier = Modifier
                .padding(6.dp)
                .fillMaxWidth()
        ) {
            Text(text = notes.id.toString(),
                style = TextStyle(
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 18.sp
                ))


            Text(
                text = notes.title,
                style = TextStyle(
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 12.sp
                )
            )


            Text(
                text = notes.content,
                style = TextStyle(
                    fontSize = 12.sp
                )
            )




        }

    }

}
