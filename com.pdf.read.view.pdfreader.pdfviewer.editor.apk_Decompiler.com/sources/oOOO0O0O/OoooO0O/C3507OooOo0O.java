package oOOO0O0O.oOooo0o;

import android.os.Bundle;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.oOooo0o.OooOo0O  reason: case insensitive filesystem */
public abstract class C3507OooOo0O {
    public static final C3501OooOOOo BsUTWEAMAI = new C3501OooOOOo(false, 3);
    public static final C3500OooOOOO DxDJysLV5r = new C3500OooOOOO(true, 5);
    public static final C3501OooOOOo HISPj7KHQ7 = new C3501OooOOOo(false, 2);
    public static final C3500OooOOOO OooO00o = new C3500OooOOOO(true, 3);
    public static final C3501OooOOOo OooO0O0 = new C3501OooOOOo(false, 0);
    public static final C3500OooOOOO OooO0OO = new C3500OooOOOO(true, 0);
    public static final C3500OooOOOO OooO0Oo = new C3500OooOOOO(true, 1);
    public static final C3500OooOOOO OooO0o = new C3500OooOOOO(true, 8);
    public static final C3501OooOOOo OooO0o0 = new C3501OooOOOo(true, 5);
    public static final C3500OooOOOO OooO0oO = new C3500OooOOOO(true, 9);
    public static final C3500OooOOOO OyIbF7L6XB = new C3500OooOOOO(true, 2);
    public static final C3500OooOOOO R7N8DF4OVS = new C3500OooOOOO(true, 6);
    public static final C3501OooOOOo SJowARcXwM = new C3501OooOOOo(false, 1);
    public static final C3501OooOOOo Wja3o2vx62 = new C3501OooOOOo(false, 4);
    public static final C3500OooOOOO cWbN6pumKk = new C3500OooOOOO(true, 7);
    public static final C3500OooOOOO eyd3OXAZgV = new C3500OooOOOO(true, 4);
    private final boolean isNullableAllowed;
    private final String name = "nav_type";

    public C3507OooOo0O(boolean z) {
        this.isNullableAllowed = z;
    }

    public abstract Object BsUTWEAMAI(String str);

    public Object DxDJysLV5r(Object obj, String str) {
        return BsUTWEAMAI(str);
    }

    public abstract Object HISPj7KHQ7(Bundle bundle, String str);

    public abstract void R7N8DF4OVS(Bundle bundle, String str, Object obj);

    public boolean SJowARcXwM(Object obj, Object obj2) {
        return C8255OooO0o0.OooO0o(obj, obj2);
    }

    public abstract String Wja3o2vx62();

    public String cWbN6pumKk(Object obj) {
        return String.valueOf(obj);
    }

    public final boolean eyd3OXAZgV() {
        return this.isNullableAllowed;
    }

    public final String toString() {
        return Wja3o2vx62();
    }
}
