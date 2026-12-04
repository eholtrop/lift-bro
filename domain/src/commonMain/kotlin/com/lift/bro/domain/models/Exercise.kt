package com.lift.bro.domain.models

import com.benasher44.uuid.uuid4
import kotlinx.serialization.Serializable

typealias ExerciseId = String

@Serializable
data class Exercise(
    val id: ExerciseId = uuid4().toString(),
    val workoutId: String,
    val sections: List<Section> = emptyList(),
) {
    val totalWeightMoved: Double = sections.sumOf { it.sets.sumOf { it.totalWeightMoved } }
}
