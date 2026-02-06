package oOOO0O0O.o0OO0o00;

import android.graphics.Rect;
import android.net.Uri;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.facebook.gamingservices.internal.TournamentShareDialogURIBuilder;
import com.five_corp.ad.FiveAdFormat;
import com.five_corp.ad.internal.context.g;
import com.ironsource.d9;
import com.ironsource.ne;
import com.mbridge.msdk.foundation.entity.b;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.eyd3OXAZgV;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.Wja3o2vx62;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import oOOO0O0O.o00O00o.C1947OooOO0;
import oOOO0O0O.o00OoOO0.C2483OooOoo0;
import oOOO0O0O.o0O00Oo.C3648OyIbF7L6XB;
import oOOO0O0O.o0OO.BsUTWEAMAI;
import oOOO0O0O.o0OO.OooO0OO;
import oOOO0O0O.o0OO.SJowARcXwM;
import oOOO0O0O.o0OO0Ooo.C3968OooO0oO;
import oOOO0O0O.o0OO0oOo.C3996HISPj7KHQ7;
import oOOO0O0O.o0OOOO0o.HISPj7KHQ7;
import org.json.JSONObject;

public final class OooO0o {
    public final SJowARcXwM BsUTWEAMAI;
    public final C3648OyIbF7L6XB DxDJysLV5r;
    public final C3996HISPj7KHQ7 HISPj7KHQ7;
    public final eyd3OXAZgV R7N8DF4OVS;
    public final Wja3o2vx62 Wja3o2vx62;
    public final oOOO0O0O.o0OO0Ooo.SJowARcXwM eyd3OXAZgV;

    static {
        OooO0o.class.toString();
    }

    public OooO0o(C3996HISPj7KHQ7 hISPj7KHQ7, Wja3o2vx62 wja3o2vx62, oOOO0O0O.o0OO0Ooo.SJowARcXwM sJowARcXwM, C3648OyIbF7L6XB oyIbF7L6XB, SJowARcXwM sJowARcXwM2, eyd3OXAZgV eyd3oxazgv) {
        this.HISPj7KHQ7 = hISPj7KHQ7;
        this.Wja3o2vx62 = wja3o2vx62;
        this.eyd3OXAZgV = sJowARcXwM;
        this.DxDJysLV5r = oyIbF7L6XB;
        this.BsUTWEAMAI = sJowARcXwM2;
        this.R7N8DF4OVS = eyd3oxazgv;
    }

    public static String HISPj7KHQ7(Uri.Builder builder, String str, HashMap hashMap) {
        builder.path(str);
        for (Map.Entry entry : hashMap.entrySet()) {
            builder.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        return builder.toString();
    }

    public final void BsUTWEAMAI(HashMap hashMap, C2483OooOoo0 oooOoo0) {
        hashMap.put(ne.u0, d9.d);
        Wja3o2vx62 wja3o2vx62 = this.Wja3o2vx62;
        hashMap.put("dv", (String) wja3o2vx62.HISPj7KHQ7);
        hashMap.put("sv", String.valueOf(20250718));
        hashMap.put("s", (String) wja3o2vx62.BsUTWEAMAI);
        oOOO0O0O.o0OO0Ooo.SJowARcXwM sJowARcXwM = this.eyd3OXAZgV;
        hashMap.put("i", sJowARcXwM.HISPj7KHQ7);
        hashMap.put("pv", (String) wja3o2vx62.R7N8DF4OVS);
        hashMap.put("sui", this.DxDJysLV5r.Wja3o2vx62);
        String str = oooOoo0.HISPj7KHQ7;
        if (str != null) {
            hashMap.put("ty", str);
        }
        hashMap.put("nt", oooOoo0.Wja3o2vx62 ? "1" : "0");
        if (sJowARcXwM.Wja3o2vx62) {
            hashMap.put("test", "1");
        }
        hashMap.put("ncd", String.valueOf(sJowARcXwM.Wja3o2vx62().value));
        hashMap.put("maar", String.valueOf(sJowARcXwM.HISPj7KHQ7().value));
    }

    public final JSONObject DxDJysLV5r(BsUTWEAMAI bsUTWEAMAI) {
        FiveAdFormat fiveAdFormat;
        boolean HISPj7KHQ72 = ((oOOO0O0O.o0OOOOO0.Wja3o2vx62) this.BsUTWEAMAI.o0000OO).HISPj7KHQ7();
        JSONObject jSONObject = new JSONObject();
        Wja3o2vx62 wja3o2vx62 = this.Wja3o2vx62;
        jSONObject.put("hw", (String) wja3o2vx62.Wja3o2vx62);
        jSONObject.put(ne.t, (String) wja3o2vx62.eyd3OXAZgV);
        jSONObject.put("l", Locale.getDefault().toString());
        oOOO0O0O.o0OO0Ooo.SJowARcXwM sJowARcXwM = this.eyd3OXAZgV;
        jSONObject.put("ncd", sJowARcXwM.Wja3o2vx62().value);
        jSONObject.put("maar", sJowARcXwM.HISPj7KHQ7().value);
        C3648OyIbF7L6XB oyIbF7L6XB = this.DxDJysLV5r;
        Rect HISPj7KHQ73 = oyIbF7L6XB.HISPj7KHQ7();
        jSONObject.put("sw", HISPj7KHQ73.width());
        jSONObject.put(b.JSON_KEY_SH, HISPj7KHQ73.height());
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) oyIbF7L6XB.HISPj7KHQ7.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
        jSONObject.put("dpr", (long) (((double) displayMetrics.density) * 1000000.0d));
        jSONObject.put("cr", (String) wja3o2vx62.DxDJysLV5r);
        jSONObject.put("nexp", HISPj7KHQ72);
        HISPj7KHQ7 hISPj7KHQ7 = (HISPj7KHQ7) bsUTWEAMAI.o0000OOo;
        jSONObject.put("ssa", C3968OooO0oO.HISPj7KHQ7(hISPj7KHQ7.Wja3o2vx62));
        jSONObject.put("ssm", C3968OooO0oO.HISPj7KHQ7(hISPj7KHQ7.DxDJysLV5r.HISPj7KHQ7));
        jSONObject.put("rt", bsUTWEAMAI.o0000OO0);
        g gVar = (g) bsUTWEAMAI.o0000OO;
        int ordinal = gVar.ordinal();
        boolean z = true;
        if (ordinal == 0 || ordinal == 1) {
            fiveAdFormat = FiveAdFormat.CUSTOM_LAYOUT;
        } else if (ordinal == 2 || ordinal == 3) {
            fiveAdFormat = FiveAdFormat.VIDEO_REWARD;
        } else {
            throw new RuntimeException();
        }
        jSONObject.put("af", fiveAdFormat.rawValue);
        jSONObject.put("ld", ((OooO0OO) bsUTWEAMAI.o0000OOO).HISPj7KHQ7.HISPj7KHQ7);
        if (gVar != g.f4089b) {
            z = false;
        }
        jSONObject.put("isnt", z);
        jSONObject.put("sui", oyIbF7L6XB.Wja3o2vx62);
        return jSONObject;
    }

    public final String R7N8DF4OVS(BsUTWEAMAI bsUTWEAMAI) {
        HashMap hashMap = new HashMap();
        Wja3o2vx62 wja3o2vx62 = this.Wja3o2vx62;
        hashMap.put("dv", (String) wja3o2vx62.HISPj7KHQ7);
        hashMap.put("sv", String.valueOf(20250718));
        hashMap.put("pv", (String) wja3o2vx62.R7N8DF4OVS);
        hashMap.put("s", (String) wja3o2vx62.BsUTWEAMAI);
        oOOO0O0O.o0OO0Ooo.SJowARcXwM sJowARcXwM = this.eyd3OXAZgV;
        hashMap.put("i", sJowARcXwM.HISPj7KHQ7);
        OooO0OO oooO0OO = (OooO0OO) bsUTWEAMAI.o0000OOO;
        hashMap.put("sl", oooO0OO.HISPj7KHQ7.Wja3o2vx62);
        hashMap.put(ne.u0, d9.d);
        C2483OooOoo0 oooOoo0 = oooO0OO.DxDJysLV5r;
        hashMap.put("nt", oooOoo0.Wja3o2vx62 ? "1" : "0");
        String str = oooOoo0.HISPj7KHQ7;
        if (str != null) {
            hashMap.put("ty", str);
        }
        if (sJowARcXwM.Wja3o2vx62) {
            hashMap.put("test", "1");
        }
        return HISPj7KHQ7(new Uri.Builder().scheme(TournamentShareDialogURIBuilder.scheme).authority(this.HISPj7KHQ7.HISPj7KHQ7), "/v1/chk", hashMap);
    }

    /* JADX WARNING: Removed duplicated region for block: B:83:0x0235  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String Wja3o2vx62(oOOO0O0O.o0OO0oo0.C3998HISPj7KHQ7 r17) {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            oOOO0O0O.o0OO.eyd3OXAZgV r2 = r1.HISPj7KHQ7
            java.lang.String r3 = r2.Wja3o2vx62
            oOOO0O0O.o0OO0o0O.HISPj7KHQ7 r4 = r1.OooO0O0
            java.util.HashMap r5 = new java.util.HashMap
            r5.<init>()
            oOOO0O0O.o00OoOO0.OooOoo0 r6 = r1.DxDJysLV5r
            r0.BsUTWEAMAI(r5, r6)
            java.lang.String r6 = r2.HISPj7KHQ7
            java.lang.String r7 = "ld"
            r5.put(r7, r6)
            java.lang.String r2 = r2.Wja3o2vx62
            java.lang.String r6 = "sl"
            r5.put(r6, r2)
            com.five_corp.ad.internal.context.g r2 = r1.Wja3o2vx62
            int r6 = r2.ordinal()
            r7 = 3
            r8 = 1
            r9 = 2
            if (r6 == 0) goto L_0x003d
            if (r6 == r8) goto L_0x003d
            if (r6 == r9) goto L_0x003a
            if (r6 != r7) goto L_0x0034
            goto L_0x003a
        L_0x0034:
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            r1.<init>()
            throw r1
        L_0x003a:
            com.five_corp.ad.FiveAdFormat r6 = com.five_corp.ad.FiveAdFormat.VIDEO_REWARD
            goto L_0x003f
        L_0x003d:
            com.five_corp.ad.FiveAdFormat r6 = com.five_corp.ad.FiveAdFormat.CUSTOM_LAYOUT
        L_0x003f:
            int r6 = r6.rawValue
            java.lang.String r6 = java.lang.String.valueOf(r6)
            java.lang.String r10 = "af"
            r5.put(r10, r6)
            com.five_corp.ad.internal.context.g r6 = com.five_corp.ad.internal.context.g.f4089b
            java.lang.String r10 = "1"
            if (r2 != r6) goto L_0x0055
            java.lang.String r2 = "isnt"
            r5.put(r2, r10)
        L_0x0055:
            oOOO0O0O.o0OO0o0.HISPj7KHQ7 r2 = r1.eyd3OXAZgV
            java.lang.String r6 = r2.Wja3o2vx62
            java.lang.String r11 = "t"
            r5.put(r11, r6)
            java.lang.Long r6 = r2.eyd3OXAZgV
            java.lang.String r6 = java.lang.String.valueOf(r6)
            java.lang.String r11 = "at"
            r5.put(r11, r6)
            oOOO0O0O.o0OO0o0.eyd3OXAZgV r6 = r2.DxDJysLV5r
            int r11 = r6.HISPj7KHQ7
            java.lang.String r11 = java.lang.String.valueOf(r11)
            java.lang.String r12 = "a"
            r5.put(r12, r11)
            int r11 = r6.Wja3o2vx62
            java.lang.String r11 = java.lang.String.valueOf(r11)
            java.lang.String r12 = "av"
            r5.put(r12, r11)
            int r6 = r6.eyd3OXAZgV
            java.lang.String r6 = java.lang.String.valueOf(r6)
            java.lang.String r11 = "c"
            r5.put(r11, r6)
            oOOO0O0O.o0OOOO0o.HISPj7KHQ7 r6 = r1.R7N8DF4OVS
            boolean r6 = r6.HISPj7KHQ7()
            if (r6 == 0) goto L_0x0096
            r6 = r10
            goto L_0x0098
        L_0x0096:
            java.lang.String r6 = "0"
        L_0x0098:
            java.lang.String r11 = "ss"
            r5.put(r11, r6)
            long r11 = r1.SJowARcXwM
            java.lang.String r6 = java.lang.String.valueOf(r11)
            java.lang.String r11 = "pt"
            r5.put(r11, r6)
            long r11 = r1.OyIbF7L6XB
            java.lang.String r6 = java.lang.String.valueOf(r11)
            java.lang.String r11 = "it"
            r5.put(r11, r6)
            com.five_corp.ad.CreativeType r6 = r2.HISPj7KHQ7
            int r11 = r6.value
            java.lang.String r11 = java.lang.String.valueOf(r11)
            java.lang.String r12 = "ct"
            r5.put(r12, r11)
            int r11 = r1.BsUTWEAMAI
            int r12 = oOOO0O0O.o0000O0.DxDJysLV5r.Wja3o2vx62(r11)
            java.lang.String r12 = java.lang.String.valueOf(r12)
            java.lang.String r13 = "tp"
            r5.put(r13, r12)
            com.five_corp.ad.internal.beacon.f r12 = r1.cWbN6pumKk
            int r12 = r12.a
            java.lang.String r12 = java.lang.String.valueOf(r12)
            java.lang.String r13 = "spt"
            r5.put(r13, r12)
            oOOO0O0O.o0OO0o.HISPj7KHQ7 r3 = oOOO0O0O.o0OO0o0.C3975HISPj7KHQ7.HISPj7KHQ7(r2, r3)
            if (r3 == 0) goto L_0x00ed
            int r3 = r3.HISPj7KHQ7
            java.lang.String r3 = java.lang.String.valueOf(r3)
            java.lang.String r12 = "sti"
            r5.put(r12, r3)
        L_0x00ed:
            double r12 = r1.OooO00o
            r14 = 0
            int r3 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            java.lang.String r14 = "%.3f"
            if (r3 < 0) goto L_0x010a
            java.util.Locale r3 = java.util.Locale.US
            java.lang.Double r12 = java.lang.Double.valueOf(r12)
            java.lang.Object[] r12 = new java.lang.Object[]{r12}
            java.lang.String r3 = java.lang.String.format(r3, r14, r12)
            java.lang.String r12 = "mvar"
            r5.put(r12, r3)
        L_0x010a:
            java.lang.String r3 = "chk"
            r5.put(r3, r10)
            java.lang.String r3 = r2.OooOOo0
            if (r3 == 0) goto L_0x0118
            java.lang.String r12 = "ext"
            r5.put(r12, r3)
        L_0x0118:
            r3 = 0
            if (r4 == 0) goto L_0x0177
            int r12 = r4.HISPj7KHQ7
            if (r12 == r8) goto L_0x0124
            if (r12 != r9) goto L_0x0123
            r13 = r9
            goto L_0x0125
        L_0x0123:
            throw r3
        L_0x0124:
            r13 = r8
        L_0x0125:
            java.lang.String r13 = java.lang.String.valueOf(r13)
            java.lang.String r15 = "clkt"
            r5.put(r15, r13)
            int r13 = r4.Wja3o2vx62
            if (r13 == r8) goto L_0x013a
            if (r13 == r9) goto L_0x0139
            if (r13 != r7) goto L_0x0138
            r8 = r7
            goto L_0x013a
        L_0x0138:
            throw r3
        L_0x0139:
            r8 = r9
        L_0x013a:
            java.lang.String r8 = java.lang.String.valueOf(r8)
            java.lang.String r13 = "vims"
            r5.put(r13, r8)
            long r7 = r4.eyd3OXAZgV
            java.lang.String r7 = java.lang.String.valueOf(r7)
            java.lang.String r8 = "tms"
            r5.put(r8, r7)
            if (r12 != r9) goto L_0x0177
            oOOO0O0O.o0OO0o0O.BsUTWEAMAI r7 = r4.DxDJysLV5r
            double r8 = r7.eyd3OXAZgV
            java.lang.String r8 = java.lang.String.valueOf(r8)
            java.lang.String r9 = "ar"
            r5.put(r9, r8)
            com.five_corp.ad.internal.ad.beacon.i r8 = r7.Wja3o2vx62
            int r8 = r8.a
            java.lang.String r8 = java.lang.String.valueOf(r8)
            java.lang.String r9 = "vct"
            r5.put(r9, r8)
            com.five_corp.ad.internal.ad.beacon.k r7 = r7.HISPj7KHQ7
            int r7 = r7.a
            java.lang.String r7 = java.lang.String.valueOf(r7)
            java.lang.String r8 = "vty"
            r5.put(r8, r7)
        L_0x0177:
            com.five_corp.ad.CreativeType r7 = com.five_corp.ad.CreativeType.MOVIE
            if (r6 != r7) goto L_0x01ac
            oOOO0O0O.o0OO0o0O.BsUTWEAMAI r6 = r2.OooOOO0
            double r7 = r6.eyd3OXAZgV
            java.util.Locale r9 = java.util.Locale.US
            java.lang.Double r7 = java.lang.Double.valueOf(r7)
            java.lang.Object[] r7 = new java.lang.Object[]{r7}
            java.lang.String r7 = java.lang.String.format(r9, r14, r7)
            java.lang.String r8 = "vsar"
            r5.put(r8, r7)
            com.five_corp.ad.internal.ad.beacon.i r7 = r6.Wja3o2vx62
            int r7 = r7.a
            java.lang.String r7 = java.lang.String.valueOf(r7)
            java.lang.String r8 = "vvct"
            r5.put(r8, r7)
            com.five_corp.ad.internal.ad.beacon.k r6 = r6.HISPj7KHQ7
            int r6 = r6.a
            java.lang.String r6 = java.lang.String.valueOf(r6)
            java.lang.String r7 = "vvty"
            r5.put(r7, r6)
        L_0x01ac:
            java.lang.String r6 = "bc"
            r7 = 3
            if (r11 != r7) goto L_0x01b8
            boolean r7 = r1.OooO0Oo
            if (r7 == 0) goto L_0x01b8
            r5.put(r6, r10)
        L_0x01b8:
            java.util.Map r1 = r1.OooO0OO
            if (r1 == 0) goto L_0x01e0
            java.util.Set r1 = r1.entrySet()
            java.util.Iterator r1 = r1.iterator()
        L_0x01c4:
            boolean r7 = r1.hasNext()
            if (r7 == 0) goto L_0x01e0
            java.lang.Object r7 = r1.next()
            java.util.Map$Entry r7 = (java.util.Map.Entry) r7
            java.lang.Object r8 = r7.getKey()
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r7 = r7.getValue()
            java.lang.String r7 = (java.lang.String) r7
            r5.put(r8, r7)
            goto L_0x01c4
        L_0x01e0:
            int r1 = oOOO0O0O.o0OO0Ooo.C3968OooO0oO.HISPj7KHQ7(r11)
            if (r1 == 0) goto L_0x0230
            r7 = 13
            if (r1 == r7) goto L_0x022b
            java.util.ArrayList r1 = r2.OooOOOo
            if (r4 == 0) goto L_0x0211
            if (r1 != 0) goto L_0x01f1
            goto L_0x020a
        L_0x01f1:
            java.util.Iterator r1 = r1.iterator()
        L_0x01f5:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x020a
            java.lang.Object r2 = r1.next()
            oOOO0O0O.o0OO0o0O.eyd3OXAZgV r2 = (oOOO0O0O.o0OO0o0O.C3988eyd3OXAZgV) r2
            oOOO0O0O.o0OO0o0O.HISPj7KHQ7 r7 = r2.Wja3o2vx62
            boolean r7 = r4.equals(r7)
            if (r7 == 0) goto L_0x01f5
            goto L_0x020b
        L_0x020a:
            r2 = r3
        L_0x020b:
            if (r2 != 0) goto L_0x020e
            goto L_0x0233
        L_0x020e:
            java.util.List r3 = r2.eyd3OXAZgV
            goto L_0x0233
        L_0x0211:
            if (r1 != 0) goto L_0x0214
            goto L_0x0233
        L_0x0214:
            java.util.Iterator r1 = r1.iterator()
        L_0x0218:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x0233
            java.lang.Object r2 = r1.next()
            oOOO0O0O.o0OO0o0O.eyd3OXAZgV r2 = (oOOO0O0O.o0OO0o0O.C3988eyd3OXAZgV) r2
            int r4 = r2.HISPj7KHQ7
            if (r4 != r11) goto L_0x0218
            java.util.List r3 = r2.eyd3OXAZgV
            goto L_0x0233
        L_0x022b:
            oOOO0O0O.o0OO0o0O.eyd3OXAZgV r1 = r2.OooOOOO
        L_0x022d:
            java.util.List r3 = r1.eyd3OXAZgV
            goto L_0x0233
        L_0x0230:
            oOOO0O0O.o0OO0o0O.eyd3OXAZgV r1 = r2.OooOOO
            goto L_0x022d
        L_0x0233:
            if (r3 == 0) goto L_0x024d
            java.util.Iterator r1 = r3.iterator()
        L_0x0239:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x024d
            java.lang.Object r2 = r1.next()
            oOOO0O0O.o0OO0o0O.DxDJysLV5r r2 = (oOOO0O0O.o0OO0o0O.C3985DxDJysLV5r) r2
            java.lang.String r3 = r2.HISPj7KHQ7
            java.lang.String r2 = r2.Wja3o2vx62
            r5.put(r3, r2)
            goto L_0x0239
        L_0x024d:
            android.net.Uri$Builder r1 = new android.net.Uri$Builder
            r1.<init>()
            java.lang.String r2 = "https"
            android.net.Uri$Builder r1 = r1.scheme(r2)
            oOOO0O0O.o0OO0oOo.HISPj7KHQ7 r2 = r0.HISPj7KHQ7
            java.lang.String r2 = r2.Wja3o2vx62
            android.net.Uri$Builder r1 = r1.authority(r2)
            java.lang.String r1 = HISPj7KHQ7(r1, r6, r5)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OO0o00.OooO0o.Wja3o2vx62(oOOO0O0O.o0OO0oo0.HISPj7KHQ7):java.lang.String");
    }

    public final JSONObject eyd3OXAZgV(oOOO0O0O.o0OO.HISPj7KHQ7 hISPj7KHQ7) {
        boolean HISPj7KHQ72 = ((oOOO0O0O.o0OOOOO0.Wja3o2vx62) this.BsUTWEAMAI.o0000OO).HISPj7KHQ7();
        JSONObject jSONObject = new JSONObject();
        Wja3o2vx62 wja3o2vx62 = this.Wja3o2vx62;
        jSONObject.put("hw", (String) wja3o2vx62.Wja3o2vx62);
        jSONObject.put(ne.t, (String) wja3o2vx62.eyd3OXAZgV);
        jSONObject.put("l", Locale.getDefault().toString());
        oOOO0O0O.o0OO0Ooo.SJowARcXwM sJowARcXwM = this.eyd3OXAZgV;
        jSONObject.put("ncd", sJowARcXwM.Wja3o2vx62().value);
        jSONObject.put("maar", sJowARcXwM.HISPj7KHQ7().value);
        C3648OyIbF7L6XB oyIbF7L6XB = this.DxDJysLV5r;
        Rect HISPj7KHQ73 = oyIbF7L6XB.HISPj7KHQ7();
        jSONObject.put("sw", HISPj7KHQ73.width());
        jSONObject.put(b.JSON_KEY_SH, HISPj7KHQ73.height());
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) oyIbF7L6XB.HISPj7KHQ7.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
        jSONObject.put("dpr", (long) (((double) displayMetrics.density) * 1000000.0d));
        jSONObject.put("cr", (String) wja3o2vx62.DxDJysLV5r);
        jSONObject.put("nexp", HISPj7KHQ72);
        jSONObject.put("ssm", C3968OooO0oO.HISPj7KHQ7(((C1947OooOO0) hISPj7KHQ7.eyd3OXAZgV).HISPj7KHQ7));
        jSONObject.put("rt", hISPj7KHQ7.Wja3o2vx62);
        jSONObject.put("sui", oyIbF7L6XB.Wja3o2vx62);
        int i = 1;
        int i2 = hISPj7KHQ7.HISPj7KHQ7;
        if (i2 != 1) {
            if (i2 == 2) {
                i = 4;
            } else if (i2 == 3) {
                i = 5;
            } else if (i2 == 4) {
                i = 6;
            } else if (i2 == 5) {
                i = 7;
            } else {
                throw null;
            }
        }
        jSONObject.put("arrs", i);
        return jSONObject;
    }
}
