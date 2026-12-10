package com.example.moviestreamerapp.stateEventControl

import com.example.moviestreamerapp.model.AdvancedMD
import com.example.moviestreamerapp.model.MovieDetails
import com.example.moviestreamerapp.model.modelOfMD.CastDetails
import com.example.moviestreamerapp.model.modelOfMD.ReviewResults


data class SingleMovieUiState(
    val movie: AdvancedMD?=null,
    val loading: Boolean=false,
    val error: Boolean=false,
    val cast:List<CastDetails> =emptyList(),
    val movieFeatures:List<String> =listOf("Trailers","More Like This","Comments")
)
