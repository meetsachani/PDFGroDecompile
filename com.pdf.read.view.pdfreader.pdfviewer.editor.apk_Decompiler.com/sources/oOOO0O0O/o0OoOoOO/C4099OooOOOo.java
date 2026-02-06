package oOOO0O0O.o0OOOoOo;

import android.util.Base64;
import com.google.android.datatransport.Priority;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0OOOoOo.OooOOOo  reason: case insensitive filesystem */
public abstract class C4099OooOOOo {
    /* JADX WARNING: type inference failed for: r0v0, types: [java.lang.Object, oOOO0O0O.o0OOOoOo.OooO0Oo] */
    public static C4094OooO0Oo HISPj7KHQ7() {
        ? obj = new Object();
        obj.DxDJysLV5r(Priority.DEFAULT);
        return obj;
    }

    public final C4095OooO0o0 BsUTWEAMAI(Priority priority) {
        C4094OooO0Oo HISPj7KHQ7 = HISPj7KHQ7();
        HISPj7KHQ7.Wja3o2vx62(Wja3o2vx62());
        HISPj7KHQ7.DxDJysLV5r(priority);
        HISPj7KHQ7.eyd3OXAZgV(eyd3OXAZgV());
        return HISPj7KHQ7.HISPj7KHQ7();
    }

    public abstract Priority DxDJysLV5r();

    public abstract String Wja3o2vx62();

    public abstract byte[] eyd3OXAZgV();

    public final String toString() {
        String Wja3o2vx62 = Wja3o2vx62();
        Priority DxDJysLV5r = DxDJysLV5r();
        String encodeToString = eyd3OXAZgV() == null ? "" : Base64.encodeToString(eyd3OXAZgV(), 2);
        StringBuilder sb = new StringBuilder("TransportContext(");
        sb.append(Wja3o2vx62);
        sb.append(", ");
        sb.append(DxDJysLV5r);
        sb.append(", ");
        return C2371HISPj7KHQ7.OooO0oO(sb, encodeToString, ")");
    }
}
