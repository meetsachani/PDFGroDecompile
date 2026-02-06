package oOOO0O0O.oOOO0OO;

import android.view.accessibility.AccessibilityNodeInfo;
import oOOO0O0O.oO0OOo0.C7865OyIbF7L6XB;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;

/* renamed from: oOOO0O0O.oOOO0OO.OooO00o  reason: case insensitive filesystem */
public final class C9206OooO00o implements C7865OyIbF7L6XB {
    public final Object o0000OO0;

    public /* synthetic */ C9206OooO00o(Object obj) {
        this.o0000OO0 = obj;
    }

    public static C9206OooO00o HISPj7KHQ7(int i, int i2, int i3, int i4, boolean z, boolean z2) {
        return new C9206OooO00o(AccessibilityNodeInfo.CollectionItemInfo.obtain(i, i2, i3, i4, z, z2));
    }

    public static C9206OooO00o Wja3o2vx62(int i, int i2, int i3, boolean z) {
        return new C9206OooO00o(AccessibilityNodeInfo.CollectionInfo.obtain(i, i2, z, i3));
    }

    public boolean test(Object obj) {
        return C7880Wja3o2vx62.HISPj7KHQ7(obj, this.o0000OO0);
    }
}
