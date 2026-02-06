package oOOO0O0O.o00o0Oo0;

import java.util.ArrayList;

/* renamed from: oOOO0O0O.o00o0Oo0.OooO00o  reason: case insensitive filesystem */
public abstract class C2823OooO00o {
    private static final String TAG = C2830OooO0oo.OyIbF7L6XB("InputMerger");

    public static C2823OooO00o HISPj7KHQ7(String str) {
        try {
            return (C2823OooO00o) Class.forName(str).getDeclaredConstructor((Class[]) null).newInstance((Object[]) null);
        } catch (Exception e) {
            C2830OooO0oo BsUTWEAMAI = C2830OooO0oo.BsUTWEAMAI();
            String str2 = TAG;
            BsUTWEAMAI.DxDJysLV5r(str2, "Trouble instantiating + " + str, e);
            return null;
        }
    }

    public abstract C2847cWbN6pumKk Wja3o2vx62(ArrayList arrayList);
}
