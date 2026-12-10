package com.since.nav_3.nav.bottom_bar_ui

import androidx.navigation3.runtime.NavKey

class Navigation(
    private val backNavigationStack: NavigationStack
) {


    fun navigate(route: NavKey){
        if (route in backNavigationStack.tabBackStack.keys){
            backNavigationStack.topLevel = route
        }else{
            backNavigationStack.tabBackStack[backNavigationStack.topLevel]?.add(route)
        }
    }


    fun onBack(){

        val getBackStack = backNavigationStack.tabBackStack[backNavigationStack.topLevel]
            ?: error("Invalid navKey")


        val currentScreen = getBackStack.last()

        if(currentScreen==backNavigationStack.topLevel){
            backNavigationStack.topLevel=backNavigationStack.startRoute
        }else{
            getBackStack.removeLastOrNull()
        }

    }


}