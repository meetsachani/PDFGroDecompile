package oOOO0O0O.oO0O00o0;

import oOOO0O0O.oO0O0o0O.C7721HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO0O00o0.OooOo0O  reason: case insensitive filesystem */
public final class C7689OooOo0O {
    @NotNull
    private static final C7721HISPj7KHQ7 key = new C7721HISPj7KHQ7("TimeoutConfiguration");
    @Nullable
    private Long _connectTimeoutMillis = 0L;
    @Nullable
    private Long _requestTimeoutMillis = 0L;
    @Nullable
    private Long _socketTimeoutMillis = 0L;

    public C7689OooOo0O() {
        cWbN6pumKk((Long) null);
        R7N8DF4OVS((Long) null);
        SJowARcXwM((Long) null);
    }

    public static void Wja3o2vx62(Long l) {
        if (l != null && l.longValue() <= 0) {
            throw new IllegalArgumentException("Only positive timeout values are allowed, for infinite timeout use HttpTimeout.INFINITE_TIMEOUT_MS".toString());
        }
    }

    public final Long BsUTWEAMAI() {
        return this._socketTimeoutMillis;
    }

    public final Long DxDJysLV5r() {
        return this._requestTimeoutMillis;
    }

    public final C7690OooOo0o HISPj7KHQ7() {
        return new C7690OooOo0o(this._requestTimeoutMillis, this._connectTimeoutMillis, this._socketTimeoutMillis);
    }

    public final void R7N8DF4OVS(Long l) {
        Wja3o2vx62(l);
        this._connectTimeoutMillis = l;
    }

    public final void SJowARcXwM(Long l) {
        Wja3o2vx62(l);
        this._socketTimeoutMillis = l;
    }

    public final void cWbN6pumKk(Long l) {
        Wja3o2vx62(l);
        this._requestTimeoutMillis = l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C7689OooOo0O.class != obj.getClass()) {
            return false;
        }
        C7689OooOo0O oooOo0O = (C7689OooOo0O) obj;
        return C8255OooO0o0.OooO0o(this._requestTimeoutMillis, oooOo0O._requestTimeoutMillis) && C8255OooO0o0.OooO0o(this._connectTimeoutMillis, oooOo0O._connectTimeoutMillis) && C8255OooO0o0.OooO0o(this._socketTimeoutMillis, oooOo0O._socketTimeoutMillis);
    }

    public final Long eyd3OXAZgV() {
        return this._connectTimeoutMillis;
    }

    public final int hashCode() {
        Long l = this._requestTimeoutMillis;
        int i = 0;
        int hashCode = (l != null ? l.hashCode() : 0) * 31;
        Long l2 = this._connectTimeoutMillis;
        int hashCode2 = (hashCode + (l2 != null ? l2.hashCode() : 0)) * 31;
        Long l3 = this._socketTimeoutMillis;
        if (l3 != null) {
            i = l3.hashCode();
        }
        return hashCode2 + i;
    }
}
