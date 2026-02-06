package androidx.compose.ui.text.platform.extensions;

import android.text.Spannable;
import android.text.SpannableString;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.MetricAffectingSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.ScaleXSpan;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.jvm.functions.Function4;
import oOOO0O0O.o00000Oo.C1114Oooo0o0;
import oOOO0O0O.o00000Oo.OooOO0O;
import oOOO0O0O.o0000o0O.BsUTWEAMAI;
import oOOO0O0O.o0000o0O.C1302OooO0oo;
import oOOO0O0O.o0000o0O.OooOOO;
import oOOO0O0O.o0000o0O.eyd3OXAZgV;
import oOOO0O0O.o0000oO0.C1321DxDJysLV5r;
import oOOO0O0O.o0000oO0.C1322HISPj7KHQ7;
import oOOO0O0O.o0000oO0.C1323OooO00o;
import oOOO0O0O.o0000oO0.C1325OyIbF7L6XB;
import oOOO0O0O.o0000oO0.C1327SJowARcXwM;
import oOOO0O0O.o0000oO0.C1328Wja3o2vx62;
import oOOO0O0O.o0000oO0.C1330eyd3OXAZgV;
import oOOO0O0O.o0000ooO.C1399eyd3OXAZgV;
import oOOO0O0O.o000O0o.OooO0O0;
import oOOO0O0O.o000O0o.SJowARcXwM;
import oOOO0O0O.o000O0o.Wja3o2vx62;
import oOOO0O0O.o000Ooo.C1484OooO00o;
import oOOO0O0O.o000Ooo.C1486OooO0OO;
import oOOO0O0O.o000Ooo.C1491Wja3o2vx62;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0oO0.C8179OooO0oO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;

public abstract class HISPj7KHQ7 {
    public static final void BsUTWEAMAI(SpannableString spannableString, OooOOO oooOOO, ArrayList arrayList, C1491Wja3o2vx62 wja3o2vx62, Function4 function4) {
        ArrayList arrayList2;
        SpannableString spannableString2 = spannableString;
        ArrayList arrayList3 = arrayList;
        C1491Wja3o2vx62 wja3o2vx622 = wja3o2vx62;
        C8255OooO0o0.OooOOO0(oooOOO, "contextTextStyle");
        C8255OooO0o0.OooOOO0(wja3o2vx622, "density");
        ArrayList arrayList4 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = arrayList3.get(i2);
            eyd3OXAZgV eyd3oxazgv = (eyd3OXAZgV) obj;
            if (C3607eyd3OXAZgV.OooOoO0((C1302OooO0oo) eyd3oxazgv.BsUTWEAMAI()) || ((C1302OooO0oo) eyd3oxazgv.BsUTWEAMAI()).OooO00o() != null) {
                arrayList4.add(obj);
            }
        }
        C1302OooO0oo oooO0oo = (C3607eyd3OXAZgV.OooOoO0(oooOOO.OooOOOO()) || oooOOO.cWbN6pumKk() != null) ? new C1302OooO0oo(0, 0, oooOOO.SJowARcXwM(), oooOOO.R7N8DF4OVS(), oooOOO.cWbN6pumKk(), oooOOO.BsUTWEAMAI(), (String) null, 0, (Wja3o2vx62) null, (OooO0O0) null, (C1399eyd3OXAZgV) null, 0, (SJowARcXwM) null, (C1114Oooo0o0) null, 16323) : null;
        SpannableExtensions_androidKt$setFontAttributes$1 spannableExtensions_androidKt$setFontAttributes$1 = new SpannableExtensions_androidKt$setFontAttributes$1(spannableString2, function4);
        if (arrayList4.size() > 1) {
            int size2 = arrayList4.size();
            int i3 = size2 * 2;
            Integer[] numArr = new Integer[i3];
            for (int i4 = 0; i4 < i3; i4++) {
                numArr[i4] = 0;
            }
            int size3 = arrayList4.size();
            for (int i5 = 0; i5 < size3; i5++) {
                eyd3OXAZgV eyd3oxazgv2 = (eyd3OXAZgV) arrayList4.get(i5);
                numArr[i5] = Integer.valueOf(eyd3oxazgv2.R7N8DF4OVS());
                numArr[i5 + size2] = Integer.valueOf(eyd3oxazgv2.DxDJysLV5r());
            }
            Comparable[] comparableArr = (Comparable[]) numArr;
            if (comparableArr.length > 1) {
                Arrays.sort(comparableArr);
            }
            int intValue = ((Number) C8179OooO0oO.oo000o(numArr)).intValue();
            int i6 = 0;
            while (i6 < i3) {
                Integer num = numArr[i6];
                int intValue2 = num.intValue();
                if (intValue2 == intValue) {
                    arrayList2 = arrayList4;
                } else {
                    int size4 = arrayList4.size();
                    int i7 = i;
                    C1302OooO0oo oooO0oo2 = oooO0oo;
                    while (i7 < size4) {
                        eyd3OXAZgV eyd3oxazgv3 = (eyd3OXAZgV) arrayList4.get(i7);
                        ArrayList arrayList5 = arrayList4;
                        if (eyd3oxazgv3.R7N8DF4OVS() != eyd3oxazgv3.DxDJysLV5r() && BsUTWEAMAI.eyd3OXAZgV(intValue, intValue2, eyd3oxazgv3.R7N8DF4OVS(), eyd3oxazgv3.DxDJysLV5r())) {
                            C1302OooO0oo oooO0oo3 = (C1302OooO0oo) eyd3oxazgv3.BsUTWEAMAI();
                            if (oooO0oo2 != null) {
                                oooO0oo3 = oooO0oo2.OooOO0O(oooO0oo3);
                            }
                            oooO0oo2 = oooO0oo3;
                        }
                        i7++;
                        arrayList4 = arrayList5;
                    }
                    arrayList2 = arrayList4;
                    if (oooO0oo2 != null) {
                        spannableExtensions_androidKt$setFontAttributes$1.invoke(oooO0oo2, Integer.valueOf(intValue), num);
                    }
                    intValue = intValue2;
                }
                i6++;
                arrayList4 = arrayList2;
                i = 0;
            }
        } else if (!arrayList4.isEmpty()) {
            C1302OooO0oo oooO0oo4 = (C1302OooO0oo) ((eyd3OXAZgV) arrayList4.get(0)).BsUTWEAMAI();
            if (oooO0oo != null) {
                oooO0oo4 = oooO0oo.OooOO0O(oooO0oo4);
            }
            spannableExtensions_androidKt$setFontAttributes$1.invoke(oooO0oo4, Integer.valueOf(((eyd3OXAZgV) arrayList4.get(0)).R7N8DF4OVS()), Integer.valueOf(((eyd3OXAZgV) arrayList4.get(0)).DxDJysLV5r()));
        }
        ArrayList arrayList6 = new ArrayList();
        int size5 = arrayList.size();
        for (int i8 = 0; i8 < size5; i8++) {
            eyd3OXAZgV eyd3oxazgv4 = (eyd3OXAZgV) arrayList3.get(i8);
            int R7N8DF4OVS = eyd3oxazgv4.R7N8DF4OVS();
            int DxDJysLV5r = eyd3oxazgv4.DxDJysLV5r();
            if (R7N8DF4OVS >= 0 && R7N8DF4OVS < spannableString.length() && DxDJysLV5r > R7N8DF4OVS && DxDJysLV5r <= spannableString.length()) {
                int R7N8DF4OVS2 = eyd3oxazgv4.R7N8DF4OVS();
                int DxDJysLV5r2 = eyd3oxazgv4.DxDJysLV5r();
                C1302OooO0oo oooO0oo5 = (C1302OooO0oo) eyd3oxazgv4.BsUTWEAMAI();
                Wja3o2vx62 eyd3OXAZgV = oooO0oo5.eyd3OXAZgV();
                if (eyd3OXAZgV != null) {
                    DxDJysLV5r(spannableString2, new C1322HISPj7KHQ7(eyd3OXAZgV.Wja3o2vx62()), R7N8DF4OVS2, DxDJysLV5r2);
                }
                Wja3o2vx62(spannableString2, oooO0oo5.BsUTWEAMAI(), R7N8DF4OVS2, DxDJysLV5r2);
                oooO0oo5.DxDJysLV5r();
                SJowARcXwM OooO0oO = oooO0oo5.OooO0oO();
                if (OooO0oO != null) {
                    DxDJysLV5r(spannableString2, new C1323OooO00o(OooO0oO.DxDJysLV5r(SJowARcXwM.Underline), OooO0oO.DxDJysLV5r(SJowARcXwM.LineThrough)), R7N8DF4OVS2, DxDJysLV5r2);
                }
                eyd3OXAZgV(spannableString, oooO0oo5.SJowARcXwM(), wja3o2vx62, R7N8DF4OVS2, DxDJysLV5r2);
                String cWbN6pumKk = oooO0oo5.cWbN6pumKk();
                if (cWbN6pumKk != null) {
                    DxDJysLV5r(spannableString2, new C1328Wja3o2vx62(cWbN6pumKk), R7N8DF4OVS2, DxDJysLV5r2);
                }
                OooO0O0 OooO = oooO0oo5.OooO();
                if (OooO != null) {
                    DxDJysLV5r(spannableString2, new ScaleXSpan(OooO.Wja3o2vx62()), R7N8DF4OVS2, DxDJysLV5r2);
                    DxDJysLV5r(spannableString2, new C1325OyIbF7L6XB(OooO.eyd3OXAZgV()), R7N8DF4OVS2, DxDJysLV5r2);
                }
                C1399eyd3OXAZgV OooO0Oo = oooO0oo5.OooO0Oo();
                if (OooO0Oo != null) {
                    DxDJysLV5r(spannableString2, oOOO0O0O.o000O000.HISPj7KHQ7.HISPj7KHQ7.HISPj7KHQ7(OooO0Oo), R7N8DF4OVS2, DxDJysLV5r2);
                }
                long Wja3o2vx62 = oooO0oo5.Wja3o2vx62();
                if (Wja3o2vx62 != OooOO0O.Unspecified) {
                    DxDJysLV5r(spannableString2, new BackgroundColorSpan(C6676OooO0o.o0000O00(Wja3o2vx62)), R7N8DF4OVS2, DxDJysLV5r2);
                }
                C1114Oooo0o0 OooO0o = oooO0oo5.OooO0o();
                if (OooO0o != null) {
                    DxDJysLV5r(spannableString2, new C1327SJowARcXwM(C6676OooO0o.o0000O00(OooO0o.eyd3OXAZgV()), oOOO0O0O.o00000OO.eyd3OXAZgV.R7N8DF4OVS(OooO0o.DxDJysLV5r()), oOOO0O0O.o00000OO.eyd3OXAZgV.cWbN6pumKk(OooO0o.DxDJysLV5r()), OooO0o.Wja3o2vx62()), R7N8DF4OVS2, DxDJysLV5r2);
                }
                long OooO0OO = oooO0oo5.OooO0OO();
                long eyd3OXAZgV2 = C1484OooO00o.eyd3OXAZgV(OooO0OO);
                MetricAffectingSpan dxDJysLV5r = C1486OooO0OO.DxDJysLV5r(eyd3OXAZgV2, C1486OooO0OO.Sp) ? new C1321DxDJysLV5r(wja3o2vx622.OooOoO0(OooO0OO)) : C1486OooO0OO.DxDJysLV5r(eyd3OXAZgV2, C1486OooO0OO.Em) ? new C1330eyd3OXAZgV(C1484OooO00o.DxDJysLV5r(OooO0OO)) : null;
                if (dxDJysLV5r != null) {
                    arrayList6.add(new oOOO0O0O.o000O000.Wja3o2vx62(dxDJysLV5r, R7N8DF4OVS2, DxDJysLV5r2));
                }
            }
        }
        int size6 = arrayList6.size();
        for (int i9 = 0; i9 < size6; i9++) {
            oOOO0O0O.o000O000.Wja3o2vx62 wja3o2vx623 = (oOOO0O0O.o000O000.Wja3o2vx62) arrayList6.get(i9);
            DxDJysLV5r(spannableString2, wja3o2vx623.HISPj7KHQ7(), wja3o2vx623.Wja3o2vx62(), wja3o2vx623.eyd3OXAZgV());
        }
    }

    public static final void DxDJysLV5r(Spannable spannable, Object obj, int i, int i2) {
        C8255OooO0o0.OooOOO0(spannable, "<this>");
        C8255OooO0o0.OooOOO0(obj, TtmlNode.TAG_SPAN);
        spannable.setSpan(obj, i, i2, 33);
    }

    public static final float HISPj7KHQ7(long j, float f, C1491Wja3o2vx62 wja3o2vx62) {
        long eyd3OXAZgV = C1484OooO00o.eyd3OXAZgV(j);
        if (C1486OooO0OO.DxDJysLV5r(eyd3OXAZgV, C1486OooO0OO.Sp)) {
            return wja3o2vx62.OooOoO0(j);
        }
        if (C1486OooO0OO.DxDJysLV5r(eyd3OXAZgV, C1486OooO0OO.Em)) {
            return C1484OooO00o.DxDJysLV5r(j) * f;
        }
        return Float.NaN;
    }

    public static final void Wja3o2vx62(SpannableString spannableString, long j, int i, int i2) {
        if (j != OooOO0O.Unspecified) {
            DxDJysLV5r(spannableString, new ForegroundColorSpan(C6676OooO0o.o0000O00(j)), i, i2);
        }
    }

    public static final void eyd3OXAZgV(SpannableString spannableString, long j, C1491Wja3o2vx62 wja3o2vx62, int i, int i2) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "density");
        long eyd3OXAZgV = C1484OooO00o.eyd3OXAZgV(j);
        if (C1486OooO0OO.DxDJysLV5r(eyd3OXAZgV, C1486OooO0OO.Sp)) {
            DxDJysLV5r(spannableString, new AbsoluteSizeSpan(C8275HISPj7KHQ7.OoooOO0(wja3o2vx62.OooOoO0(j)), false), i, i2);
        } else if (C1486OooO0OO.DxDJysLV5r(eyd3OXAZgV, C1486OooO0OO.Em)) {
            DxDJysLV5r(spannableString, new RelativeSizeSpan(C1484OooO00o.DxDJysLV5r(j)), i, i2);
        }
    }
}
