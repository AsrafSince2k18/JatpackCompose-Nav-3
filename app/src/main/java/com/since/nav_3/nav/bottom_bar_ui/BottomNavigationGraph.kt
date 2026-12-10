package com.since.nav_3.nav.bottom_bar_ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.ui.NavDisplay
import com.since.nav_3.nav.root.BottomGraph
import com.since.nav_3.screen.HomeScreenRoot

@Composable
fun BottomNavigationGraph() {


    val navigationStack = rememberTabSerializable(
        startRoute = BottomGraph.HomeTab,
        tabRoute = TOP_LEVEL_ROUTE.keys
    )


    val navigate = remember {
        Navigation(navigationStack)
    }

    Scaffold(
        modifier = Modifier
            .fillMaxSize(),
        bottomBar = {
            BottomNavigationUi(
                selectedTab = navigationStack.topLevel,
                onClick={
                    navigate.navigate(it)
                }
            )
        }
    ) { paddingValues ->

       NavDisplay(
           modifier=Modifier
               .fillMaxSize()
               .padding(paddingValues),
           onBack = {
               navigate.onBack()
           },
           entries = navigationStack.toEntry(
               entry = entryProvider {
                   entry<BottomGraph.HomeTab> {
                       HomeScreenRoot()
                   }

                   entry <BottomGraph.SearchTab>{
                       HomeScreenRoot()
                   }

                   entry<BottomGraph.SettingTab> {
                       Box(
                           modifier=Modifier
                               .fillMaxSize(),
                           contentAlignment = Alignment.Center
                       ){
                           Text(
                               text = "Setting"
                           )
                       }
                   }
               }
           )
       )
    }
}