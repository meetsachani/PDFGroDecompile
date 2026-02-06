package com.mbridge.msdk.tracker.network;

import com.mbridge.msdk.playercommon.exoplayer2.DefaultLoadControl;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;

public class e implements x {
    private int a;

    /* renamed from: b  reason: collision with root package name */
    private long f6014b;
    private int c;
    private final int d;

    public e() {
        this(DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_MS, 1);
    }

    public long a() {
        return this.f6014b;
    }

    public int b() {
        return this.a;
    }

    public int c() {
        return this.c;
    }

    public e(int i, int i2) {
        this(i, ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS, i2);
    }

    public boolean a(b0 b0Var) {
        int i = this.c + 1;
        this.c = i;
        if (i <= this.d) {
            return true;
        }
        return false;
    }

    public e(int i, long j, int i2) {
        this.f6014b = j;
        this.a = i;
        this.d = i2;
    }
}
