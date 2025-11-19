package com.example.navigationapp.data

import com.example.navigationapp.R

class datasource {
    fun loadPlaces(): List<places> {
        return listOf<places>(
            places(R.string.Bridge, R.drawable.brooklyn),
            places(R.string.park, R.drawable.central_park),
            places(R.string.hudson, R.drawable.hudson_yards),
            places(R.string.central, R.drawable.grand_central),
            places(R.string.library, R.drawable.new_york_public_library),
            places(R.string.statue, R.drawable.statue_of_liberty),
            places(R.string.trade, R.drawable.world_trade_center),
            places(R.string.island, R.drawable.little_island),
            places(R.string.memorial, R.drawable.memorial),
            places(R.string.midtown, R.drawable.midtown)
        )
    }

    companion object
}