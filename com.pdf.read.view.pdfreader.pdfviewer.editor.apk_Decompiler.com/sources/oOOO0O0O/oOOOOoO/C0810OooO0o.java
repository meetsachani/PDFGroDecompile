package oOOO0O0O.OoooOoo;

import android.util.Log;
import androidx.compose.runtime.DxDJysLV5r;
import androidx.fragment.app.Fragment;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Wja3o2vx62;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Ref$ObjectRef;
import oOOO0O0O.OooooOO.C0934OooO0Oo;
import oOOO0O0O.oO0oOO0O.C8256OooO0oO;
import oOOO0O0O.oOo00OoO.C9868R7N8DF4OVS;

/* renamed from: oOOO0O0O.OoooOoo.OooO0o  reason: case insensitive filesystem */
public abstract /* synthetic */ class C0810OooO0o {
    public static int BsUTWEAMAI(int i, int i2, List list) {
        return (list.hashCode() + i) * i2;
    }

    public static int DxDJysLV5r(int i, int i2, long j) {
        return (Long.hashCode(j) + i) * i2;
    }

    public static int HISPj7KHQ7(float f, int i, int i2) {
        return (Float.hashCode(f) + i) * i2;
    }

    public static String OooO(StringBuilder sb, long j, char c) {
        sb.append(j);
        sb.append(c);
        return sb.toString();
    }

    public static String OooO00o(Class cls, String str, String str2) {
        return str + cls + str2;
    }

    public static String OooO0O0(Object obj, String str) {
        return str + obj;
    }

    public static String OooO0OO(String str, char c) {
        return str + c;
    }

    public static String OooO0Oo(String str, int i, char c) {
        return str + i + c;
    }

    public static String OooO0o(String str, String str2) {
        return str + str2;
    }

    public static String OooO0o0(String str, Fragment fragment, String str2) {
        return str + fragment + str2;
    }

    public static String OooO0oO(String str, String str2, long j) {
        return str + j + str2;
    }

    public static String OooO0oo(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static String OooOO0(StringBuilder sb, Object obj, String str) {
        sb.append(obj);
        sb.append(str);
        return sb.toString();
    }

    public static String OooOO0O(StringBuilder sb, String str, String str2, String str3) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        return sb.toString();
    }

    public static StringBuilder OooOO0o(String str, String str2, long j) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(j);
        sb.append(str2);
        return sb;
    }

    public static MutablePropertyReference1Impl OooOOO(Class cls, String str, String str2, int i) {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(cls, str, str2, i);
        C8256OooO0oO.R7N8DF4OVS(mutablePropertyReference1Impl);
        return mutablePropertyReference1Impl;
    }

    public static Map OooOOO0() {
        return Collections.synchronizedMap(new HashMap());
    }

    public static Ref$ObjectRef OooOOOO(Object obj) {
        Wja3o2vx62.Wja3o2vx62(obj);
        return new Ref$ObjectRef();
    }

    public static C0934OooO0Oo OooOOOo(DxDJysLV5r dxDJysLV5r) {
        C0934OooO0Oo oooO0Oo = new C0934OooO0Oo();
        dxDJysLV5r.o000000(oooO0Oo);
        return oooO0Oo;
    }

    public static void OooOOo(String str, StringBuilder sb, boolean z) {
        sb.append(String.valueOf(z));
        Log.i(str, sb.toString());
    }

    public static void OooOOo0(Class cls, StringBuilder sb, String str) {
        sb.append(cls.getName());
        sb.append(str);
    }

    public static void OooOOoo(StringBuilder sb, String str, String str2, String str3) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
    }

    public static /* synthetic */ void OooOo0(C9868R7N8DF4OVS r7n8df4ovs) {
        if (r7n8df4ovs != null) {
            throw new ClassCastException();
        }
    }

    public static void OooOo00(StringBuilder sb, String str, String str2, String str3, String str4) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
    }

    public static String OyIbF7L6XB(int i, StringBuilder sb) {
        sb.append(Integer.toHexString(i));
        return sb.toString();
    }

    public static int R7N8DF4OVS(int i, int i2, boolean z) {
        return (Boolean.hashCode(z) + i) * i2;
    }

    public static String SJowARcXwM(int i, int i2, String str) {
        return str.substring(i2, str.length() - i);
    }

    public static int Wja3o2vx62(int i, int i2, int i3) {
        return (Integer.hashCode(i) + i2) * i3;
    }

    public static Object cWbN6pumKk(DxDJysLV5r dxDJysLV5r, int i, int i2) {
        dxDJysLV5r.o0ooOO0(i);
        dxDJysLV5r.o0ooOO0(i2);
        return dxDJysLV5r.OooooOo();
    }

    public static int eyd3OXAZgV(int i, int i2, int i3, int i4) {
        return ((i * i2) / i3) + i4;
    }
}
