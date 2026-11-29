package com.verlyn.audio.bluetooth

import org.junit.Assert.assertArrayEquals
import org.junit.Test

class AirohaRaceProtocolTest {
    @Test fun ancFrameIsExact() = assertArrayEquals(
        byteArrayOf(0x05, 0x5A, 0x05, 0x00, 0x06, 0x0E, 0x00, 0x0A, 0x01),
        AirohaRaceProtocol.noiseFrame("ANC")
    )

    @Test fun ambientAwareFrameIsExact() = assertArrayEquals(
        byteArrayOf(0x05, 0x5A, 0x05, 0x00, 0x06, 0x0E, 0x00, 0x0A, 0x0A),
        AirohaRaceProtocol.noiseFrame("Ambient Aware")
    )

    @Test fun talkThruFrameIsExact() = assertArrayEquals(
        byteArrayOf(0x05, 0x5A, 0x05, 0x00, 0x06, 0x0E, 0x00, 0x0A, 0x09),
        AirohaRaceProtocol.noiseFrame("TalkThru")
    )

    @Test fun offFrameIsExact() = assertArrayEquals(
        byteArrayOf(0x05, 0x5A, 0x04, 0x00, 0x06, 0x0E, 0x00, 0x0B),
        AirohaRaceProtocol.noiseFrame("Off")
    )

    @Test fun powerOffFrameIsExact() = assertArrayEquals(
        byteArrayOf(0x05, 0x5A, 0x04, 0x00, 0x01, 0x11, 0x18, 0x00),
        AirohaRaceProtocol.powerOffFrame()
    )
}
