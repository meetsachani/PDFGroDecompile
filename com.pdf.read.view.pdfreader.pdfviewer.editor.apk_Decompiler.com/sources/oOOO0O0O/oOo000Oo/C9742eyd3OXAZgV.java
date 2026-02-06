package oOOO0O0O.oOo000Oo;

import java.io.IOException;
import oOOO0O0O.oO00ooOO.C7545DxDJysLV5r;
import oOOO0O0O.oOOOOo0o.C9290Oooo0oO;

/* renamed from: oOOO0O0O.oOo000Oo.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C9742eyd3OXAZgV implements C9738HISPj7KHQ7 {
    private static final String LOG_TAG = "RetrofitErrorResponse";
    private C9290Oooo0oO mResponse;
    private Throwable mThrowable;

    /* JADX WARNING: type inference failed for: r0v0, types: [java.lang.Object, oOOO0O0O.oOo000Oo.eyd3OXAZgV] */
    public static C9742eyd3OXAZgV Wja3o2vx62(C9290Oooo0oO oooo0oO) {
        ? obj = new Object();
        obj.mResponse = oooo0oO;
        return obj;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [java.lang.Object, oOOO0O0O.oOo000Oo.eyd3OXAZgV] */
    public static C9742eyd3OXAZgV eyd3OXAZgV(Throwable th) {
        ? obj = new Object();
        obj.mThrowable = th;
        return obj;
    }

    public final boolean HISPj7KHQ7() {
        Throwable th = this.mThrowable;
        return th != null && (th instanceof IOException);
    }

    public final String getReason() {
        Throwable th = this.mThrowable;
        if (th != null) {
            return th.getMessage();
        }
        StringBuilder sb = new StringBuilder();
        C9290Oooo0oO oooo0oO = this.mResponse;
        if (oooo0oO != null) {
            if (C7545DxDJysLV5r.HISPj7KHQ7(oooo0oO.DxDJysLV5r())) {
                sb.append(this.mResponse.DxDJysLV5r());
            } else {
                sb.append(this.mResponse.Wja3o2vx62());
            }
        }
        return sb.toString();
    }

    public final int getStatus() {
        C9290Oooo0oO oooo0oO = this.mResponse;
        if (oooo0oO != null) {
            return oooo0oO.Wja3o2vx62();
        }
        return -1;
    }
}
