package com.verlyn.audio.smart

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class CommandModeStateMachineTest {
    @Test fun commandWindowToEqScrollAndBackToIdle() {
        var state = CommandModeController.State.IDLE
        assertFalse(CommandModeController.isVolumeLocked(state))

        state = CommandModeController.enterCommandWindow(state)
        assertEquals(CommandModeController.State.COMMAND_WINDOW, state)
        assertTrue(CommandModeController.isVolumeLocked(state))

        state = CommandModeController.enterEqScrollMode(state)
        assertEquals(CommandModeController.State.EQ_SCROLL_MODE, state)
        assertTrue(CommandModeController.isVolumeLocked(state))

        state = CommandModeController.exit(state)
        assertEquals(CommandModeController.State.IDLE, state)
        assertFalse(CommandModeController.isVolumeLocked(state))
    }

    @Test fun cannotEnterEqScrollWithoutCommandWindow() {
        assertEquals(
            CommandModeController.State.IDLE,
            CommandModeController.enterEqScrollMode(CommandModeController.State.IDLE)
        )
    }

    @Test fun volumeRestorationIsGuardedAndClamped() {
        assertEquals(15, CommandModeController.restoreVolume(25, 15))
        assertEquals(8, CommandModeController.restoreVolume(8, 15))
        assertEquals(0, CommandModeController.restoreVolume(0, 15))
        assertNull(CommandModeController.restoreVolume(-1, 15))
        assertNull(CommandModeController.restoreVolume(7, -1))
    }
}
