package oOOO0O0O.o0Oo0Oo0;

import android.net.Uri;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.ironsource.d9;
import com.ironsource.ko;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0OOo0O.C4165OooOooO;

/* renamed from: oOOO0O0O.o0Oo0Oo0.OooO0oO  reason: case insensitive filesystem */
public final class C4658OooO0oO {
    public static final /* synthetic */ int OooO0O0 = 0;
    public final Map BsUTWEAMAI;
    public final byte[] DxDJysLV5r;
    public final Uri HISPj7KHQ7;
    public final Object OooO00o;
    public final int OyIbF7L6XB;
    public final long R7N8DF4OVS;
    public final String SJowARcXwM;
    public final long Wja3o2vx62;
    public final long cWbN6pumKk;
    public final int eyd3OXAZgV;

    static {
        C4165OooOooO.HISPj7KHQ7("goog.exo.datasource");
    }

    public C4658OooO0oO(Uri uri, long j, int i, byte[] bArr, Map map, long j2, long j3, String str, int i2, Object obj) {
        long j4 = j;
        byte[] bArr2 = bArr;
        long j5 = j2;
        long j6 = j3;
        boolean z = false;
        C3607eyd3OXAZgV.OooO00o(j4 + j5 >= 0);
        C3607eyd3OXAZgV.OooO00o(j5 >= 0);
        C3607eyd3OXAZgV.OooO00o((j6 > 0 || j6 == -1) ? true : z);
        this.HISPj7KHQ7 = uri;
        this.Wja3o2vx62 = j4;
        this.eyd3OXAZgV = i;
        this.DxDJysLV5r = (bArr2 == null || bArr2.length == 0) ? null : bArr2;
        this.BsUTWEAMAI = Collections.unmodifiableMap(new HashMap(map));
        this.R7N8DF4OVS = j5;
        this.cWbN6pumKk = j6;
        this.SJowARcXwM = str;
        this.OyIbF7L6XB = i2;
        this.OooO00o = obj;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("DataSpec[");
        int i = this.eyd3OXAZgV;
        if (i == 1) {
            str = ko.a;
        } else if (i == 2) {
            str = ko.f4878b;
        } else if (i == 3) {
            str = "HEAD";
        } else {
            throw new IllegalStateException();
        }
        sb.append(str);
        sb.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        sb.append(this.HISPj7KHQ7);
        sb.append(", ");
        sb.append(this.R7N8DF4OVS);
        sb.append(", ");
        sb.append(this.cWbN6pumKk);
        sb.append(", ");
        sb.append(this.SJowARcXwM);
        sb.append(", ");
        return C2371HISPj7KHQ7.OooO0o0(sb, this.OyIbF7L6XB, d9.i.e);
    }
}
