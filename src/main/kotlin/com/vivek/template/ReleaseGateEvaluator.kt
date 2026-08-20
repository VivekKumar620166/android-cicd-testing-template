package com.vivek.template

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

data class ReleaseCheck(
    val versionCode: Int,
    val pinningEnabled: Boolean,
    val signedRelease: Boolean,
)

class ReleaseGateEvaluator {
    fun evaluate(check: ReleaseCheck): Flow<String> {
        require(check.versionCode > 0) { "versionCode must be positive" }
        return flow {
            emit(if (check.pinningEnabled && check.signedRelease) "PASS" else "BLOCKED")
        }
    }
}
