package com.rocha.gustavo.sort.model

import android.graphics.RectF

data class SortItem(
    var value: Int,
    var type: SortItemType = SortItemType.UNSORTED,
    var coordinates: RectF = RectF(0f, 0f, 0f, 0f),
    var isPivot: Boolean = false
)

enum class SortItemType {
    UNSORTED,
    SORTED,
    CURRENT
}