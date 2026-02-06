package oOOO0O0O.o000ooo0;

import android.text.SpannableStringBuilder;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import android.util.Pair;
import androidx.compose.runtime.BsUTWEAMAI;
import androidx.compose.runtime.DxDJysLV5r;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.UUID;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o00000Oo.OooOO0O;
import oOOO0O0O.o00O00O.OooO;
import oOOO0O0O.o00O0O.SJowARcXwM;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public abstract /* synthetic */ class OooOOO0 {
    public static String BsUTWEAMAI(long j, String str) {
        return str + j;
    }

    public static String DxDJysLV5r(int i, String str) {
        return i + str;
    }

    public static int HISPj7KHQ7(int i, int i2, String str) {
        return (str.hashCode() + i) * i2;
    }

    public static C3036Oooo0oO OooO(long j, DxDJysLV5r dxDJysLV5r, boolean z) {
        C3036Oooo0oO OyIbF7L6XB = BsUTWEAMAI.OyIbF7L6XB(new OooOO0O(j), dxDJysLV5r);
        dxDJysLV5r.OooOo(z);
        return OyIbF7L6XB;
    }

    public static String OooO00o(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static String OooO0O0(String str, String str2, String str3, String str4) {
        return str + str2 + str3 + str4;
    }

    public static String OooO0OO(StringBuilder sb, String str, char c) {
        sb.append(str);
        sb.append(c);
        return sb.toString();
    }

    public static String OooO0Oo(StringBuilder sb, String str, String str2, String str3, String str4) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
        return sb.toString();
    }

    public static String OooO0o(Locale locale, String str, String str2, Locale locale2, String str3) {
        C8255OooO0o0.OooOO0o(locale, str);
        String lowerCase = str2.toLowerCase(locale2);
        C8255OooO0o0.OooOO0o(lowerCase, str3);
        return lowerCase;
    }

    public static String OooO0o0(Throwable th, StringBuilder sb) {
        sb.append(th.getMessage());
        return sb.toString();
    }

    public static StringBuilder OooO0oO(String str, String str2) {
        C8255OooO0o0.OooOO0o(str, str2);
        return new StringBuilder();
    }

    public static StringBuilder OooO0oo(String str, String str2, String str3, String str4, String str5) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
        sb.append(str5);
        return sb;
    }

    public static void OooOO0(int i, SpannableStringBuilder spannableStringBuilder, int i2, int i3, int i4) {
        spannableStringBuilder.setSpan(new StyleSpan(i), i2, i3, i4);
    }

    public static void OooOO0O(int i, HashMap hashMap, String str, int i2, String str2) {
        hashMap.put(str, Integer.valueOf(i));
        hashMap.put(str2, Integer.valueOf(i2));
    }

    public static void OooOO0o(int i, Function2 function2, DxDJysLV5r dxDJysLV5r, boolean z, boolean z2) {
        function2.invoke(dxDJysLV5r, Integer.valueOf(i));
        dxDJysLV5r.OooOo(z);
        dxDJysLV5r.OooOo(z2);
    }

    public static void OooOOO(String str, String str2, String str3) {
        OooO.R7N8DF4OVS(str3, str + str2);
    }

    public static void OooOOO0(SpannableStringBuilder spannableStringBuilder, int i, int i2, int i3) {
        spannableStringBuilder.setSpan(new UnderlineSpan(), i, i2, i3);
    }

    public static void OooOOOO(String str, String str2, ArrayList arrayList) {
        arrayList.add(new Pair(str, str2));
    }

    public static void OooOOOo(StringBuilder sb, int i, String str, int i2, String str2) {
        sb.append(i);
        sb.append(str);
        sb.append(i2);
        sb.append(str2);
    }

    public static void OooOOo(StringBuilder sb, String str, long j, String str2) {
        sb.append(str);
        sb.append(j);
        sb.append(str2);
    }

    public static void OooOOo0(StringBuilder sb, int i, String str, String str2, String str3) {
        sb.append(i);
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
    }

    public static void OooOOoo(HashMap hashMap, String str, Integer num, int i, String str2) {
        hashMap.put(str, num);
        hashMap.put(str2, Integer.valueOf(i));
    }

    public static void OooOo0(StringBuilder sb, int i, String str, String str2, String str3) {
        sb.append(i);
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        SJowARcXwM.Oooo00o(sb.toString());
        throw null;
    }

    public static void OooOo00(int i, HashMap hashMap, String str, int i2, String str2) {
        hashMap.put(str, Integer.valueOf(i));
        hashMap.put(str2, Integer.valueOf(i2));
    }

    public static String OyIbF7L6XB(String str, String str2, int i) {
        return str + str2 + i;
    }

    public static String R7N8DF4OVS(RecyclerView recyclerView, StringBuilder sb) {
        sb.append(recyclerView.exceptionLabel());
        return sb.toString();
    }

    public static String SJowARcXwM(String str, int i, String str2) {
        return str + i + str2;
    }

    public static long Wja3o2vx62() {
        return new Date().getTime();
    }

    public static String cWbN6pumKk(String str) {
        String uuid = UUID.randomUUID().toString();
        C8255OooO0o0.OooOO0o(uuid, str);
        return uuid;
    }

    public static String eyd3OXAZgV(char c, String str, String str2) {
        return str + str2 + c;
    }
}
