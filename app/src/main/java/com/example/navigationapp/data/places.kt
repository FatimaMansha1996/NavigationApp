package com.example.navigationapp.data

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class places(
    @StringRes val stringResourceId: Int,
    @DrawableRes val imageResourceId: Int
)
