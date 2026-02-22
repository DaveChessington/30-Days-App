package com.example.a30daysapp

data class Tip(val nameRes:Int,val descriptionRes:Int,val imageRes:Int)

object TipRepository {

    val tips = listOf(
        Tip(R.string.tip1_title, R.string.tip1_desc, R.drawable.tip1),
        Tip(R.string.tip2_title, R.string.tip2_desc, R.drawable.tip2),
        Tip(R.string.tip3_title, R.string.tip3_desc, R.drawable.tip3),
        Tip(R.string.tip4_title, R.string.tip4_desc, R.drawable.tip4),
        Tip(R.string.tip5_title, R.string.tip5_desc, R.drawable.tip5),
        Tip(R.string.tip6_title, R.string.tip6_desc, R.drawable.tip6),
        Tip(R.string.tip7_title, R.string.tip7_desc, R.drawable.tip7),
        Tip(R.string.tip8_title, R.string.tip8_desc, R.drawable.tip8),
        Tip(R.string.tip9_title, R.string.tip9_desc, R.drawable.tip9),
        Tip(R.string.tip10_title, R.string.tip10_desc, R.drawable.tip10),
        Tip(R.string.tip11_title, R.string.tip11_desc, R.drawable.tip11),
        Tip(R.string.tip12_title, R.string.tip12_desc, R.drawable.tip12),
        Tip(R.string.tip13_title, R.string.tip13_desc, R.drawable.tip13),
        Tip(R.string.tip14_title, R.string.tip14_desc, R.drawable.tip14),
        Tip(R.string.tip15_title, R.string.tip15_desc, R.drawable.tip15),
        Tip(R.string.tip16_title, R.string.tip16_desc, R.drawable.tip16),
        Tip(R.string.tip17_title, R.string.tip17_desc, R.drawable.tip17),
        Tip(R.string.tip18_title, R.string.tip18_desc, R.drawable.tip18),
        Tip(R.string.tip19_title, R.string.tip19_desc, R.drawable.tip19),
        Tip(R.string.tip20_title, R.string.tip20_desc, R.drawable.tip20),
        Tip(R.string.tip21_title, R.string.tip21_desc, R.drawable.tip21),
        Tip(R.string.tip22_title, R.string.tip22_desc, R.drawable.tip22),
        Tip(R.string.tip23_title, R.string.tip23_desc, R.drawable.tip23),
        Tip(R.string.tip24_title, R.string.tip24_desc, R.drawable.tip24),
        Tip(R.string.tip25_title, R.string.tip25_desc, R.drawable.tip25),
        Tip(R.string.tip26_title, R.string.tip26_desc, R.drawable.tip26),
        Tip(R.string.tip27_title, R.string.tip27_desc, R.drawable.tip27),
        Tip(R.string.tip28_title, R.string.tip28_desc, R.drawable.tip28),
        Tip(R.string.tip29_title, R.string.tip29_desc, R.drawable.tip29),
        Tip(R.string.tip30_title, R.string.tip30_desc, R.drawable.tip30)
    )
}