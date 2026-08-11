package com.calmsprout.app.ui.screens.dashboard

import com.calmsprout.app.R

data class ChildProfile(
    val name: String,
    val age: Int,
    val avatarRes: Int,
    val isActive: Boolean = false
)

val sampleChildren = listOf(
    ChildProfile(name = "Vedha", age = 4, avatarRes = R.drawable.avatar_girl, isActive = true),
    ChildProfile(name = "Gourav", age = 4, avatarRes = R.drawable.avatar_boy),
    ChildProfile(name = "Mohan", age = 6, avatarRes = R.drawable.avatar_bear_brown),
    ChildProfile(name = "Sagar", age = 9, avatarRes = R.drawable.avatar_tiger)
)
