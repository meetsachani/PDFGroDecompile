package oOOO0O0O.o000o0O0;

import android.graphics.Rect;
import java.util.Comparator;
import oOOO0O0O.o0000o0O.C1303OooOO0o;
import oOOO0O0O.o000o000.R7N8DF4OVS;

/* renamed from: oOOO0O0O.o000o0O0.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C1598BsUTWEAMAI implements Comparator {
    private final C1605eyd3OXAZgV mAdapter;
    private final boolean mIsLayoutRtl;
    private final Rect mTemp1 = new Rect();
    private final Rect mTemp2 = new Rect();

    public C1598BsUTWEAMAI(boolean z, C1605eyd3OXAZgV eyd3oxazgv) {
        this.mIsLayoutRtl = z;
        this.mAdapter = eyd3oxazgv;
    }

    public final int compare(Object obj, Object obj2) {
        Rect rect = this.mTemp1;
        Rect rect2 = this.mTemp2;
        ((C1303OooOO0o) this.mAdapter).getClass();
        ((R7N8DF4OVS) obj).OyIbF7L6XB(rect);
        ((C1303OooOO0o) this.mAdapter).getClass();
        ((R7N8DF4OVS) obj2).OyIbF7L6XB(rect2);
        int i = rect.top;
        int i2 = rect2.top;
        if (i < i2) {
            return -1;
        }
        if (i > i2) {
            return 1;
        }
        int i3 = rect.left;
        int i4 = rect2.left;
        if (i3 < i4) {
            return this.mIsLayoutRtl ? 1 : -1;
        }
        if (i3 > i4) {
            return this.mIsLayoutRtl ? -1 : 1;
        }
        int i5 = rect.bottom;
        int i6 = rect2.bottom;
        if (i5 < i6) {
            return -1;
        }
        if (i5 > i6) {
            return 1;
        }
        int i7 = rect.right;
        int i8 = rect2.right;
        if (i7 < i8) {
            return this.mIsLayoutRtl ? 1 : -1;
        }
        if (i7 > i8) {
            return this.mIsLayoutRtl ? -1 : 1;
        }
        return 0;
    }
}
