package oOOO0O0O.o00O00o;

import android.media.metrics.LogSessionId;
import java.util.Objects;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

/* renamed from: oOOO0O0O.o00O00o.OooOOOo  reason: case insensitive filesystem */
public final class C1953OooOOOo {
    public final String HISPj7KHQ7;
    private final Object equalityToken;
    private final C1952OooOOOO logSessionIdApi31;

    static {
        if (C1919OooOo0o.HISPj7KHQ7 < 31) {
            new C1953OooOOOo("");
        } else {
            new C1953OooOOOo(C1952OooOOOO.Wja3o2vx62, "");
        }
    }

    public C1953OooOOOo(String str) {
        C8253OooO0Oo.OooOOO0(C1919OooOo0o.HISPj7KHQ7 < 31);
        this.HISPj7KHQ7 = str;
        this.logSessionIdApi31 = null;
        this.equalityToken = new Object();
    }

    public final LogSessionId HISPj7KHQ7() {
        C1952OooOOOO oooOOOO = this.logSessionIdApi31;
        oooOOOO.getClass();
        return oooOOOO.HISPj7KHQ7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1953OooOOOo)) {
            return false;
        }
        C1953OooOOOo oooOOOo = (C1953OooOOOo) obj;
        return Objects.equals(this.HISPj7KHQ7, oooOOOo.HISPj7KHQ7) && Objects.equals(this.logSessionIdApi31, oooOOOo.logSessionIdApi31) && Objects.equals(this.equalityToken, oooOOOo.equalityToken);
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{this.HISPj7KHQ7, this.logSessionIdApi31, this.equalityToken});
    }

    public C1953OooOOOo(LogSessionId logSessionId, String str) {
        this(new C1952OooOOOO(logSessionId), str);
    }

    public C1953OooOOOo(C1952OooOOOO oooOOOO, String str) {
        this.logSessionIdApi31 = oooOOOO;
        this.HISPj7KHQ7 = str;
        this.equalityToken = new Object();
    }
}
