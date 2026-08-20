package com.vivek.template

import app.cash.turbine.test
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class ReleaseGateEvaluatorTest {

    private val evaluator = ReleaseGateEvaluator()

    @Test
    fun `evaluate emits PASS only when pinning and signing are both enabled`() = runTest {
        evaluator.evaluate(ReleaseCheck(versionCode = 12, pinningEnabled = true, signedRelease = true)).test {
            assertEquals("PASS", awaitItem())
            awaitComplete()
        }
        evaluator.evaluate(ReleaseCheck(versionCode = 12, pinningEnabled = false, signedRelease = true)).test {
            assertEquals("BLOCKED", awaitItem())
            awaitComplete()
        }
    }

    @Test
    fun `evaluate rejects non-positive versionCode`() {
        assertFailsWith<IllegalArgumentException> {
            evaluator.evaluate(ReleaseCheck(versionCode = 0, pinningEnabled = true, signedRelease = true))
        }
    }
}
