package com.example.memento.presentation.navigation

import androidx.annotation.DrawableRes

data class BottomNavigationItem(
            val route:String,
            val label:String,
            @DrawableRes val iconId:Int,
            val description:String,
            )


