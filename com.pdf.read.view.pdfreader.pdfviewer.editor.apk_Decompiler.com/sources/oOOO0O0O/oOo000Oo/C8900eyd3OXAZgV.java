package oOOO0O0O.oOO000oo;

import android.os.Bundle;
import java.util.HashMap;
import oOOO0O0O.o00O00O.OooO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oooOo.C8812OooO;
import oOOO0O0O.oO0oooOo.C8827OooOOOo;
import oOOO0O0O.oOO0OOo.C8982OooO0Oo;
import oOOO0O0O.oOO0oo00.C9156HISPj7KHQ7;
import oOOO0O0O.oOO0oo00.C9166OooOO0;
import oOOO0O0O.oOOOO0Oo.C9245HISPj7KHQ7;
import oOOO0O0O.oOOoOOO0.C9559OooO00o;
import oOOO0O0O.ooooOoOo.C10068R7N8DF4OVS;
import org.koin.core.scope.HISPj7KHQ7;

/* renamed from: oOOO0O0O.oOO000oo.eyd3OXAZgV  reason: case insensitive filesystem */
public abstract /* synthetic */ class C8900eyd3OXAZgV {
    public static StringBuilder BsUTWEAMAI(int i, int i2, String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i);
        sb.append(str2);
        sb.append(i2);
        sb.append(str3);
        return sb;
    }

    public static String DxDJysLV5r(C8827OooOOOo oooOOOo, StringBuilder sb) {
        sb.append(oooOOOo.size());
        return sb.toString();
    }

    public static int HISPj7KHQ7(int i, int i2, int i3, int i4, int i5) {
        int i6 = i + i2 + i3;
        return ((i6 >>> (32 - i4)) | (i6 << i4)) + i5;
    }

    public static void OooO00o(int i, String str, String str2) {
        OooO.R7N8DF4OVS(str2, str + i);
    }

    public static /* synthetic */ void OooO0O0(Object obj) {
        throw new ClassCastException();
    }

    public static void OooO0OO(String str, int i, String str2, HashMap hashMap) {
        hashMap.put(str2, new C9156HISPj7KHQ7(i, str));
    }

    public static /* synthetic */ void OooO0Oo(C10068R7N8DF4OVS r7n8df4ovs) {
        throw new ClassCastException();
    }

    public static void OooO0o0(HISPj7KHQ7 hISPj7KHQ7, String str, C9245HISPj7KHQ7 hISPj7KHQ72, String str2) {
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, str);
        C8255OooO0o0.OooOOO0(hISPj7KHQ72, str2);
        C8255OooO0o0.OoooOoo();
        throw null;
    }

    public static void OyIbF7L6XB(int i, int i2, C8812OooO oooO, HashMap hashMap, Integer num) {
        hashMap.put(num, new C9166OooOO0(i, i2, oooO));
    }

    public static C8812OooO R7N8DF4OVS(String str) {
        return new C8812OooO(str).OooOOOo();
    }

    public static C9559OooO00o SJowARcXwM(String str, String str2) {
        new C9559OooO00o(str);
        return new C9559OooO00o(str2);
    }

    public static Object Wja3o2vx62(Bundle bundle, String str, String str2, String str3, String str4) {
        C8255OooO0o0.OooOOO0(bundle, str);
        C8255OooO0o0.OooOOO0(str2, str3);
        return bundle.get(str4);
    }

    public static C8982OooO0Oo cWbN6pumKk(C8982OooO0Oo oooO0Oo, C8982OooO0Oo oooO0Oo2, C8982OooO0Oo oooO0Oo3) {
        return oooO0Oo.OooO0o().HISPj7KHQ7(oooO0Oo2).HISPj7KHQ7(oooO0Oo3);
    }

    public static String eyd3OXAZgV(int i, int i2, String str, String str2) {
        return str + i + str2 + i2;
    }
}
