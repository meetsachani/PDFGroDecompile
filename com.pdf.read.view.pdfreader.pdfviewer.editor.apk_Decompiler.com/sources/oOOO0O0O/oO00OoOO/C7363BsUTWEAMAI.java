package oOOO0O0O.oO00OoOo;

import android.util.Log;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO00OoO0.C7345HISPj7KHQ7;
import oOOO0O0O.oOOoOOO0.C9555BsUTWEAMAI;
import oOOO0O0O.oOOoOOO0.C9559OooO00o;
import oOOO0O0O.oOOoOOO0.C9562OooO0Oo;
import oOOO0O0O.oOOoOOO0.C9566OooO0oo;

/* renamed from: oOOO0O0O.oO00OoOo.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C7363BsUTWEAMAI extends C7365HISPj7KHQ7 {
    private final int firstObject;
    private final int numberOfObjects;
    private List<C9562OooO0Oo> streamObjects = null;

    public C7363BsUTWEAMAI(C9566OooO0oo oooO0oo, C9555BsUTWEAMAI bsUTWEAMAI) {
        super(new C7364DxDJysLV5r(oooO0oo.o0000Oo()));
        this.Wja3o2vx62 = bsUTWEAMAI;
        int o0OOO0o = oooO0oo.o0OOO0o(C9559OooO00o.o00oOoo, (C9559OooO00o) null, -1);
        this.numberOfObjects = o0OOO0o;
        if (o0OOO0o == -1) {
            throw new IOException("/N entry missing in object stream");
        } else if (o0OOO0o >= 0) {
            int o0OOO0o2 = oooO0oo.o0OOO0o(C9559OooO00o.o000o00O, (C9559OooO00o) null, -1);
            this.firstObject = o0OOO0o2;
            if (o0OOO0o2 == -1) {
                throw new IOException("/First entry missing in object stream");
            } else if (o0OOO0o2 < 0) {
                throw new IOException(C2371HISPj7KHQ7.cWbN6pumKk(o0OOO0o2, "Illegal /First entry in object stream: "));
            }
        } else {
            throw new IOException(C2371HISPj7KHQ7.cWbN6pumKk(o0OOO0o, "Illegal /N entry in object stream: "));
        }
    }

    public final void OooOOO() {
        C7369OooO0Oo oooO0Oo = this.HISPj7KHQ7;
        try {
            TreeMap treeMap = new TreeMap();
            long position = (oooO0Oo.getPosition() + ((long) this.firstObject)) - 1;
            int i = 0;
            while (true) {
                if (i >= this.numberOfObjects) {
                    break;
                } else if (oooO0Oo.getPosition() >= position) {
                    break;
                } else {
                    treeMap.put(Integer.valueOf((int) OooO0oO()), Long.valueOf(OooO0oo()));
                    i++;
                }
            }
            this.streamObjects = new ArrayList(treeMap.size());
            for (Map.Entry entry : treeMap.entrySet()) {
                int intValue = ((Integer) entry.getKey()).intValue();
                long position2 = oooO0Oo.getPosition();
                int i2 = this.firstObject + intValue;
                if (i2 > 0 && position2 < ((long) i2)) {
                    oooO0Oo.BsUTWEAMAI(i2 - ((int) position2));
                }
                C9562OooO0Oo oooO0Oo2 = new C9562OooO0Oo(OooO0O0());
                oooO0Oo2.OoooO00(0);
                oooO0Oo2.OoooOoO(((Long) entry.getValue()).longValue());
                this.streamObjects.add(oooO0Oo2);
                if (C7345HISPj7KHQ7.HISPj7KHQ7()) {
                    Log.d("PdfBox-Android", "parsed=" + oooO0Oo2);
                }
            }
        } finally {
            oooO0Oo.close();
        }
    }

    public final List OooOOO0() {
        return this.streamObjects;
    }
}
