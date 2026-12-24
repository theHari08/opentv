/*
 * This file is part of OpenTV.
 * Copyright (C) 2026 The OpenTV Contributors
 * Licensed under the GNU General Public License v3.0 or later.
 */
package app.opentv.recording

import app.opentv.data.model.SourceKind
import com.google.common.truth.Truth.assertThat
import org.junit.Test

class RecordUrlTest {

    private fun fromPlaylist(url: String) = RecordingEngine.recordUrlFor(url, SourceKind.M3U)

    @Test
    fun `an Xtream address is recorded as one continuous stream`() {
        assertThat(fromPlaylist("http://h:8080/user/pass/12.m3u8")).isEqualTo("http://h:8080/user/pass/12.ts")
        assertThat(fromPlaylist("http://h:8080/live/user/pass/12.m3u8")).isEqualTo("http://h:8080/live/user/pass/12.ts")
        assertThat(RecordingEngine.recordUrlFor("http://h/iptv/live/user/pass/12.m3u8", SourceKind.XTREAM))
            .isEqualTo("http://h/iptv/live/user/pass/12.ts")
    }

    @Test
    fun `a JioTV Go address is recorded as the HLS it is, at any quality`() {
        for (path in listOf("live/182", "live/low/182", "live/medium/182", "live/high/182", "live/h/182")) {
            assertThat(fromPlaylist("https://tv.example.com/$path.m3u8")).isEqualTo("https://tv.example.com/$path.m3u8")
        }
    }

    @Test
    fun `anything that isn't HLS is left alone`() {
        assertThat(fromPlaylist("http://h/user/pass/12.ts")).isEqualTo("http://h/user/pass/12.ts")
        assertThat(fromPlaylist("http://h/live/mpd/143?q=high")).isEqualTo("http://h/live/mpd/143?q=high")
    }
}
