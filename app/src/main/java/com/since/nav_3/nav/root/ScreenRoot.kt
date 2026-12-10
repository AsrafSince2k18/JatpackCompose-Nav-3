package com.since.nav_3.nav.root

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

interface ScreenRoot : NavKey

@Serializable
data object BottomGraph{

    @Serializable
    data object HomeTab: ScreenRoot


    @Serializable
    data object SearchTab: ScreenRoot

    @Serializable
    data object SettingTab: ScreenRoot
}





@Serializable
data object HomeRoot: ScreenRoot
@Serializable
data class DetailRoot(val id:Int): ScreenRoot
