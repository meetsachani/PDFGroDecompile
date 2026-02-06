package oOOO0O0O.o0O0o;

import android.graphics.PointF;
import com.airbnb.lottie.parser.moshi.HISPj7KHQ7;
import com.airbnb.lottie.parser.moshi.JsonReader$Token;
import com.mbridge.msdk.foundation.controller.a;
import java.util.ArrayList;
import java.util.Collections;
import oOOO0O0O.o00oo.C3214HISPj7KHQ7;
import oOOO0O0O.o00oo0O.C3256HISPj7KHQ7;
import oOOO0O0O.o00oo0o0.C3296OooO0Oo;
import oOOO0O0O.o00ooO00.C3321OyIbF7L6XB;

/* renamed from: oOOO0O0O.o0O0o.OooOOoo  reason: case insensitive filesystem */
public final class C3449OooOOoo implements C3453OooOoO0 {
    public static final C3449OooOOoo HISPj7KHQ7 = new Object();
    private static final C3214HISPj7KHQ7 NAMES = C3214HISPj7KHQ7.HISPj7KHQ7(a.q, "v", "i", "o");

    public final Object HISPj7KHQ7(HISPj7KHQ7 hISPj7KHQ7, float f) {
        if (hISPj7KHQ7.OooOoOO() == JsonReader$Token.BEGIN_ARRAY) {
            hISPj7KHQ7.eyd3OXAZgV();
        }
        hISPj7KHQ7.DxDJysLV5r();
        ArrayList arrayList = null;
        ArrayList arrayList2 = null;
        ArrayList arrayList3 = null;
        boolean z = false;
        while (hISPj7KHQ7.OooO0oo()) {
            int Oooo00O = hISPj7KHQ7.Oooo00O(NAMES);
            if (Oooo00O == 0) {
                z = hISPj7KHQ7.OooOOO();
            } else if (Oooo00O == 1) {
                arrayList = C3444OooO0oo.eyd3OXAZgV(hISPj7KHQ7, f);
            } else if (Oooo00O == 2) {
                arrayList2 = C3444OooO0oo.eyd3OXAZgV(hISPj7KHQ7, f);
            } else if (Oooo00O != 3) {
                hISPj7KHQ7.Oooo0o0();
                hISPj7KHQ7.Oooo0o();
            } else {
                arrayList3 = C3444OooO0oo.eyd3OXAZgV(hISPj7KHQ7, f);
            }
        }
        hISPj7KHQ7.OooO0O0();
        if (hISPj7KHQ7.OooOoOO() == JsonReader$Token.END_ARRAY) {
            hISPj7KHQ7.OyIbF7L6XB();
        }
        if (arrayList == null || arrayList2 == null || arrayList3 == null) {
            throw new IllegalArgumentException("Shape data was missing information.");
        } else if (arrayList.isEmpty()) {
            return new C3296OooO0Oo(new PointF(), false, Collections.emptyList());
        } else {
            int size = arrayList.size();
            PointF pointF = (PointF) arrayList.get(0);
            ArrayList arrayList4 = new ArrayList(size);
            for (int i = 1; i < size; i++) {
                PointF pointF2 = (PointF) arrayList.get(i);
                int i2 = i - 1;
                arrayList4.add(new C3256HISPj7KHQ7(C3321OyIbF7L6XB.HISPj7KHQ7((PointF) arrayList.get(i2), (PointF) arrayList3.get(i2)), C3321OyIbF7L6XB.HISPj7KHQ7(pointF2, (PointF) arrayList2.get(i)), pointF2));
            }
            if (z) {
                PointF pointF3 = (PointF) arrayList.get(0);
                int i3 = size - 1;
                arrayList4.add(new C3256HISPj7KHQ7(C3321OyIbF7L6XB.HISPj7KHQ7((PointF) arrayList.get(i3), (PointF) arrayList3.get(i3)), C3321OyIbF7L6XB.HISPj7KHQ7(pointF3, (PointF) arrayList2.get(0)), pointF3));
            }
            return new C3296OooO0Oo(pointF, z, arrayList4);
        }
    }
}
