package oOOO0O0O.oO00Ooo0;

import oOOO0O0O.oOOoOOO0.C9564OooO0o0;
import oOOO0O0O.oOOoOOO0.C9574Wja3o2vx62;
import okhttp3.internal.http2.Settings;

public final class eyd3OXAZgV implements Comparable {
    private static final eyd3OXAZgV NULLENTRY;
    private boolean free = false;
    private C9564OooO0o0 key;
    private C9574Wja3o2vx62 object;
    private long offset;

    static {
        eyd3OXAZgV eyd3oxazgv = new eyd3OXAZgV(0, (C9574Wja3o2vx62) null, new C9564OooO0o0(0, Settings.DEFAULT_INITIAL_WINDOW_SIZE));
        NULLENTRY = eyd3oxazgv;
        eyd3oxazgv.free = true;
    }

    public eyd3OXAZgV(long j, C9574Wja3o2vx62 wja3o2vx62, C9564OooO0o0 oooO0o0) {
        this.offset = j;
        this.object = wja3o2vx62;
        this.key = oooO0o0;
    }

    public static eyd3OXAZgV Wja3o2vx62() {
        return NULLENTRY;
    }

    public final boolean DxDJysLV5r() {
        return this.free;
    }

    public final C9564OooO0o0 HISPj7KHQ7() {
        return this.key;
    }

    public final int compareTo(Object obj) {
        eyd3OXAZgV eyd3oxazgv = (eyd3OXAZgV) obj;
        if (eyd3oxazgv == null || this.key.Wja3o2vx62() < eyd3oxazgv.key.Wja3o2vx62()) {
            return -1;
        }
        return this.key.Wja3o2vx62() > eyd3oxazgv.key.Wja3o2vx62() ? 1 : 0;
    }

    public final long eyd3OXAZgV() {
        return this.offset;
    }
}
