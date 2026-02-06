package oOOO0O0O.oO0oO0;

import java.util.Iterator;
import kotlinx.serialization.descriptors.SerialDescriptor;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.oO0oOO0O.C8246BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8248HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8266Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8268eyd3OXAZgV;
import oOOO0O0O.oO0oOO0o.C8271HISPj7KHQ7;
import oOOO0O0O.oO0oOOoo.C8310OooO00o;
import oOOO0O0O.oO0oo0oo.C8611SJowARcXwM;

/* renamed from: oOOO0O0O.oO0oO0.OooO0oo  reason: case insensitive filesystem */
public final class C8180OooO0oo implements Iterable, C8271HISPj7KHQ7 {
    public final /* synthetic */ Object o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C8180OooO0oo(Object obj, int i) {
        this.o0000OO0 = i;
        this.o0000OO = obj;
    }

    public final Iterator iterator() {
        switch (this.o0000OO0) {
            case 0:
                return C3595DxDJysLV5r.Oooo00o((Object[]) this.o0000OO);
            case 1:
                int[] iArr = (int[]) this.o0000OO;
                C8255OooO0o0.OooOOO0(iArr, "array");
                return new C8268eyd3OXAZgV(iArr);
            case 2:
                long[] jArr = (long[]) this.o0000OO;
                C8255OooO0o0.OooOOO0(jArr, "array");
                return new C8246BsUTWEAMAI(jArr);
            case 3:
                float[] fArr = (float[]) this.o0000OO;
                C8255OooO0o0.OooOOO0(fArr, "array");
                return new C8266Wja3o2vx62(fArr);
            case 4:
                double[] dArr = (double[]) this.o0000OO;
                C8255OooO0o0.OooOOO0(dArr, "array");
                return new C8248HISPj7KHQ7(dArr);
            case 5:
                return ((C8310OooO00o) this.o0000OO).iterator();
            default:
                return new C8611SJowARcXwM((SerialDescriptor) this.o0000OO);
        }
    }
}
