package com.since.nav_3.nav.bottom_bar_ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSerializable
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.runtime.toMutableStateList
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.rememberDecoratedNavEntries
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.savedstate.compose.serialization.serializers.MutableStateSerializer
import androidx.savedstate.serialization.SavedStateConfiguration
import com.since.nav_3.nav.root.BottomGraph
import kotlinx.serialization.PolymorphicSerializer
import kotlinx.serialization.modules.SerializersModule
import kotlinx.serialization.modules.polymorphic

class NavigationStack(
    val startRoute: NavKey,
    val topLevelTabRoute: MutableState<NavKey>,
    val tabBackStack: Map<NavKey, NavBackStack<NavKey>>
) {
    var topLevel by topLevelTabRoute

    val getTabStack: List<NavKey>
        get() = if(startRoute==topLevel){
            listOf(startRoute)
        }else{
            listOf(startRoute,topLevel)
        }
}


val savedStateConfiguration = SavedStateConfiguration{
    serializersModule = SerializersModule {
        polymorphic(NavKey::class){
            subclass(BottomGraph.HomeTab::class, BottomGraph.HomeTab.serializer())
            subclass(BottomGraph.SearchTab::class, BottomGraph.SearchTab.serializer())
            subclass(BottomGraph.SettingTab::class, BottomGraph.SettingTab.serializer())
        }
    }
}

@Composable
fun rememberTabSerializable(
    startRoute: NavKey,
    tabRoute: Set<NavKey>
) : NavigationStack{


    val tabRouteSerializer = rememberSerializable(
        startRoute,
        tabRoute,
        serializer = MutableStateSerializer(PolymorphicSerializer(NavKey::class)),
        configuration = savedStateConfiguration
    ) {
        mutableStateOf(startRoute)
    }


    val tabBackStack = tabRoute.associateWith{
        rememberNavBackStack(
            configuration = savedStateConfiguration,
            it
        )
    }

    return remember(startRoute,tabRoute) {
        NavigationStack(
            startRoute = startRoute,
            topLevelTabRoute = tabRouteSerializer,
            tabBackStack = tabBackStack
        )
    }

}

@Composable
fun NavigationStack.toEntry(
    entry : (NavKey) -> NavEntry<NavKey>
): SnapshotStateList<NavEntry<NavKey>>{


    val decorator = tabBackStack.mapValues {navKey->

        val decorated = listOf(
            rememberSaveableStateHolderNavEntryDecorator(),
            rememberViewModelStoreNavEntryDecorator<NavKey>()
        )
        rememberDecoratedNavEntries(
            backStack = navKey.value,
            entryDecorators = decorated,
            entryProvider = {key->
                entry(key)
            }
        )

    }

    return getTabStack.flatMap { decorator[it] ?: emptyList() }
        .toMutableStateList()

}



