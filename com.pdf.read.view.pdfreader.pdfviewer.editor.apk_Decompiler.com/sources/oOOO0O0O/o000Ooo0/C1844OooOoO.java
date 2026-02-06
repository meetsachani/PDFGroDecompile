package oOOO0O0O.o000ooo0;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import oOOO0O0O.o00o0000.C2667OooO0o0;

/* renamed from: oOOO0O0O.o000ooo0.OooOoO  reason: case insensitive filesystem */
public abstract class C1844OooOoO {
    public static final C1848OooOoo0 HISPj7KHQ7 = new Object();
    public static final C1847OooOoo Wja3o2vx62;

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.o000ooo0.OooOoo0, java.lang.Object] */
    static {
        C1847OooOoo oooOoo = null;
        try {
            oooOoo = C2667OooO0o0.class.getDeclaredConstructor((Class[]) null).newInstance((Object[]) null);
        } catch (Exception unused) {
        }
        Wja3o2vx62 = oooOoo;
    }

    public static final void HISPj7KHQ7(int i, ArrayList arrayList) {
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((View) it2.next()).setVisibility(i);
        }
    }
}
