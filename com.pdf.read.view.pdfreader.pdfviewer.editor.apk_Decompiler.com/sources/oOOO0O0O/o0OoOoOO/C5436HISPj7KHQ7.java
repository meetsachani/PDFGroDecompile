package oOOO0O0O.o0OooOoo;

import android.graphics.Color;
import android.widget.RelativeLayout;
import com.google.android.gms.measurement.internal.zzio;
import com.ironsource.ac;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.q9;
import com.ironsource.sdk.utils.Logger;
import com.itextpdf.text.pdf.PdfDictionary;
import com.itextpdf.text.pdf.PdfName;
import com.itextpdf.text.pdf.PdfNumber;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.same.report.l;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.t0;
import com.mbridge.msdk.setting.g;
import com.mbridge.msdk.setting.h;
import com.mbridge.msdk.video.bt.component.a;
import java.util.HashMap;
import java.util.Set;
import kotlinx.serialization.descriptors.SerialDescriptor;
import oOOO0O0O.o0oo0ooo.C6660R7N8DF4OVS;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oo.C8535Wja3o2vx62;
import oOOO0O0O.oO0oooOo.C8812OooO;

/* renamed from: oOOO0O0O.o0OooOoo.HISPj7KHQ7  reason: case insensitive filesystem */
public abstract /* synthetic */ class C5436HISPj7KHQ7 {
    public static String BsUTWEAMAI(int i, int i2, String str, String str2, String str3) {
        return str + i + str2 + i2 + str3;
    }

    public static g DxDJysLV5r(h hVar) {
        return hVar.d(c.m().b());
    }

    public static int HISPj7KHQ7(float f) {
        return t0.a(c.m().d(), f);
    }

    public static void OooO(String str, String str2, String str3) {
        o0.a(str3, str + str2);
    }

    public static StringBuilder OooO00o(Throwable th, a aVar, Object obj, String str) {
        aVar.a(obj, th.getMessage());
        return new StringBuilder(str);
    }

    public static C8812OooO OooO0O0(C8812OooO oooO, String str, C8812OooO oooO2, String str2) {
        new C8812OooO(str, oooO);
        return new C8812OooO(str2, oooO2);
    }

    public static void OooO0OO(char c, HashMap hashMap, String str, char c2, String str2) {
        hashMap.put(str, Character.valueOf(c));
        hashMap.put(str2, Character.valueOf(c2));
    }

    public static void OooO0Oo(int i, int i2, int i3, HashMap hashMap, String str) {
        hashMap.put(str, Integer.valueOf(Color.rgb(i, i2, i3)));
    }

    public static void OooO0o(zzio zzio, String str) {
        zzio.zzaW().zze().zza(str);
    }

    public static void OooO0o0(int i, PdfDictionary pdfDictionary, PdfName pdfName) {
        pdfDictionary.put(pdfName, new PdfNumber(i));
    }

    public static void OooO0oO(ac acVar, Set set) {
        set.add(Integer.valueOf(acVar.b()));
    }

    public static void OooO0oo(String str, int i, RelativeLayout.LayoutParams layoutParams, int i2) {
        layoutParams.addRule(i2, str.substring(i).hashCode());
    }

    public static void OooOO0(String str, String str2, String str3, String str4) {
        Logger.i(str4, str + str2 + str3);
    }

    public static void OooOO0O(String str, String str2, Throwable th) {
        o0.b(str2, str + th);
    }

    public static void OooOO0o(StringBuilder sb, String str, String str2, IronLog ironLog) {
        sb.append(str);
        sb.append(str2);
        ironLog.verbose(sb.toString());
    }

    public static /* synthetic */ void OooOOO(C6660R7N8DF4OVS r7n8df4ovs) {
        throw new ClassCastException();
    }

    public static void OooOOO0(StringBuilder sb, Throwable th, String str) {
        sb.append(th.getMessage());
        o0.a(str, sb.toString());
    }

    public static boolean OooOOOO(C8535Wja3o2vx62 wja3o2vx62, String str, SerialDescriptor serialDescriptor, String str2, SerialDescriptor serialDescriptor2) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, str);
        C8255OooO0o0.OooOOO0(serialDescriptor, str2);
        return wja3o2vx62.OooO0o(serialDescriptor2);
    }

    public static String OooOOOo(StringBuilder sb, String str) {
        sb.append(str.intern());
        return sb.toString();
    }

    public static void OooOOo(String str, String str2, String str3) {
        o0.b(str3, str + str2);
    }

    public static void OooOOo0(zzio zzio, String str) {
        zzio.zzaW().zzk().zza(str);
    }

    public static StringBuilder OyIbF7L6XB(String str, Throwable th) {
        q9.d().a(th);
        return new StringBuilder(str);
    }

    public static String R7N8DF4OVS(StringBuilder sb, String str) {
        return str + sb;
    }

    public static StringBuilder SJowARcXwM(Exception exc, String str) {
        q9.d().a((Throwable) exc);
        return new StringBuilder(str);
    }

    public static int Wja3o2vx62(int i, int i2, int i3, int i4) {
        return ((i + i2) - i3) % i4;
    }

    public static String cWbN6pumKk(StringBuilder sb, String str, String str2) {
        sb.append(str.intern());
        sb.append(str2);
        return sb.toString();
    }

    public static l eyd3OXAZgV(String str) {
        return new l.b(str).a();
    }
}
