package com.mbridge.msdk.tracker.network;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.same.d;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import java.util.HashMap;
import java.util.Map;

public abstract class h<T> extends t<T> {
    protected static final String B = "h";
    private boolean A = false;
    private final long w;
    private Map<String, String> x;
    private Map<String, String> y;
    private x z;

    public h(int i, String str, int i2, String str2, long j) {
        super(i, str, i2, str2);
        if (j > 0) {
            this.w = j;
        } else {
            this.w = ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS;
        }
    }

    public void a(Map<String, String> map) {
        if (map != null && !map.isEmpty()) {
            if (this.x == null) {
                this.x = new HashMap();
            }
            try {
                this.x.putAll(map);
            } catch (Exception e) {
                String str = B;
                o0.b(str, "addParams error: " + e.getMessage());
            }
        }
    }

    public void b(String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            if (this.y == null) {
                this.y = new HashMap();
            }
            try {
                this.y.put(str, str2);
            } catch (Exception e) {
                String str3 = B;
                o0.b(str3, "addHeader error: " + e.getMessage());
            }
        }
    }

    public void d(boolean z2) {
        this.A = z2;
    }

    public Map<String, String> f() {
        if (this.y == null) {
            this.y = new HashMap();
        }
        this.y.put("Charset", C.UTF8_NAME);
        return this.y;
    }

    public Map<String, String> i() {
        if (this.x == null) {
            this.x = new HashMap();
        }
        return this.x;
    }

    public x o() {
        if (this.z == null) {
            this.z = new e(30000, this.w, 3);
        }
        return this.z;
    }

    public boolean a() {
        return this.A && d.a(p(), t());
    }
}
