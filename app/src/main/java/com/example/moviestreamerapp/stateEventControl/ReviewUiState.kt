package com.example.moviestreamerapp.stateEventControl

import com.example.moviestreamerapp.model.modelOfMD.ReviewResults

data class ReviewUiState(
    val reviews:List<ReviewResults?>? =emptyList(),
    val totalReviews:Int?=0,
    val loading: Boolean=false,
    val error: Boolean=false,
)
