package oOOO0O0O.oO00OoOO;

import android.util.Log;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Collections;
import oOOO0O0O.oOOoOOO0.C9556DxDJysLV5r;
import oOOO0O0O.oOOoOOO0.C9557HISPj7KHQ7;
import oOOO0O0O.oOOoOOO0.C9559OooO00o;
import oOOO0O0O.oOOoOOO0.C9566OooO0oo;
import oOOO0O0O.oOOoOOO0.C9570OooOOO0;
import oOOO0O0O.oOOoOOO0.C9574Wja3o2vx62;

/* renamed from: oOOO0O0O.oO00OoOO.OooO0Oo  reason: case insensitive filesystem */
public abstract class C7352OooO0Oo {
    public static C9556DxDJysLV5r BsUTWEAMAI(C9566OooO0oo oooO0oo, int i) {
        C9574Wja3o2vx62 OoooOoO = oooO0oo.OoooOoO(C9559OooO00o.o000o000, C9559OooO00o.o000o00);
        C9574Wja3o2vx62 OoooOoO2 = oooO0oo.OoooOoO(C9559OooO00o.o000Oo, C9559OooO00o.o000OO0o);
        if ((OoooOoO instanceof C9559OooO00o) && (OoooOoO2 instanceof C9556DxDJysLV5r)) {
            return (C9556DxDJysLV5r) OoooOoO2;
        }
        boolean z = OoooOoO instanceof C9557HISPj7KHQ7;
        if (z && (OoooOoO2 instanceof C9557HISPj7KHQ7)) {
            C9557HISPj7KHQ7 hISPj7KHQ7 = (C9557HISPj7KHQ7) OoooOoO2;
            if (i < hISPj7KHQ7.size()) {
                C9574Wja3o2vx62 OoooOoO3 = hISPj7KHQ7.OoooOoO(i);
                if (OoooOoO3 instanceof C9556DxDJysLV5r) {
                    return (C9556DxDJysLV5r) OoooOoO3;
                }
            }
        } else if (OoooOoO2 != null && !z && !(OoooOoO2 instanceof C9557HISPj7KHQ7)) {
            Log.e("PdfBox-Android", "Expected DecodeParams to be an Array or Dictionary but found ".concat(OoooOoO2.getClass().getName()));
        }
        return new C9556DxDJysLV5r();
    }

    public abstract void DxDJysLV5r(InputStream inputStream, OutputStream outputStream, C9570OooOOO0 oooOOO0);

    public abstract C7351OooO0OO HISPj7KHQ7(InputStream inputStream, OutputStream outputStream, C9566OooO0oo oooO0oo, int i);

    public C7351OooO0OO Wja3o2vx62(InputStream inputStream, OutputStream outputStream, C9566OooO0oo oooO0oo, int i, C7349OooO00o oooO00o) {
        return HISPj7KHQ7(inputStream, outputStream, oooO0oo, i);
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.oOOoOOO0.OooOOO0, oOOO0O0O.oOOoOOO0.DxDJysLV5r] */
    public final void eyd3OXAZgV(InputStream inputStream, OutputStream outputStream, C9556DxDJysLV5r dxDJysLV5r) {
        dxDJysLV5r.getClass();
        ? dxDJysLV5r2 = new C9556DxDJysLV5r();
        dxDJysLV5r2.o0000OO0 = Collections.unmodifiableMap(dxDJysLV5r.o0000OO0);
        DxDJysLV5r(inputStream, outputStream, dxDJysLV5r2);
    }
}
