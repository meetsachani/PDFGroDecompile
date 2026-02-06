package oOOO0O0O.o0OO0ooO;

import android.net.Uri;
import androidx.core.app.NotificationCompat;
import com.facebook.gamingservices.internal.TournamentShareDialogURIBuilder;
import com.five_corp.ad.FiveAdFormat;
import com.five_corp.ad.internal.beacon.f;
import com.five_corp.ad.internal.context.g;
import com.five_corp.ad.internal.n;
import com.ironsource.d9;
import com.ironsource.ko;
import com.ironsource.ne;
import com.itextpdf.text.xml.xmp.DublinCoreSchema;
import com.mbridge.msdk.foundation.controller.a;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.OyIbF7L6XB;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.Wja3o2vx62;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import oOOO0O0O.o00OoOO0.C2483OooOoo0;
import oOOO0O0O.o0OO.SJowARcXwM;
import oOOO0O0O.o0OO.eyd3OXAZgV;
import oOOO0O0O.o0OO0Ooo.C3968OooO0oO;
import oOOO0O0O.o0OO0o0.C3975HISPj7KHQ7;
import oOOO0O0O.o0OO0o0.C3980eyd3OXAZgV;
import oOOO0O0O.o0OO0o00.OooO0o;
import oOOO0O0O.o0OO0o00.cWbN6pumKk;
import oOOO0O0O.o0OO0oo0.C3998HISPj7KHQ7;
import oOOO0O0O.o0OO0oo0.C3999Wja3o2vx62;
import oOOO0O0O.o0OO0oo0.C4000eyd3OXAZgV;
import oOOO0O0O.o0OOO0.HISPj7KHQ7;
import oOOO0O0O.o0OOOOOo.C4023Wja3o2vx62;
import org.json.JSONObject;

/* renamed from: oOOO0O0O.o0OO0ooO.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C4006eyd3OXAZgV extends C4004R7N8DF4OVS {
    public final SJowARcXwM BsUTWEAMAI;
    public final OooO0o DxDJysLV5r;
    public final Object R7N8DF4OVS;
    public final /* synthetic */ int eyd3OXAZgV = 2;

    public C4006eyd3OXAZgV(OyIbF7L6XB oyIbF7L6XB, OooO0o oooO0o, SJowARcXwM sJowARcXwM) {
        super(5);
        this.R7N8DF4OVS = oyIbF7L6XB;
        this.DxDJysLV5r = oooO0o;
        this.BsUTWEAMAI = sJowARcXwM;
    }

    public final boolean HISPj7KHQ7() {
        FiveAdFormat fiveAdFormat;
        switch (this.eyd3OXAZgV) {
            case 0:
                C4000eyd3OXAZgV eyd3oxazgv = (C4000eyd3OXAZgV) this.R7N8DF4OVS;
                C3975HISPj7KHQ7 hISPj7KHQ7 = eyd3oxazgv.HISPj7KHQ7;
                HashMap hashMap = new HashMap();
                OooO0o oooO0o = this.DxDJysLV5r;
                oooO0o.BsUTWEAMAI(hashMap, oooO0o.R7N8DF4OVS.eyd3OXAZgV());
                eyd3OXAZgV eyd3oxazgv2 = eyd3oxazgv.Wja3o2vx62;
                if (eyd3oxazgv2 != null) {
                    hashMap.put("ld", eyd3oxazgv2.HISPj7KHQ7);
                    hashMap.put("sl", eyd3oxazgv2.Wja3o2vx62);
                }
                g gVar = eyd3oxazgv.eyd3OXAZgV;
                int ordinal = gVar.ordinal();
                boolean z = true;
                if (ordinal == 0 || ordinal == 1) {
                    fiveAdFormat = FiveAdFormat.CUSTOM_LAYOUT;
                } else if (ordinal == 2 || ordinal == 3) {
                    fiveAdFormat = FiveAdFormat.VIDEO_REWARD;
                } else {
                    throw new RuntimeException();
                }
                hashMap.put("af", String.valueOf(fiveAdFormat.rawValue));
                if (gVar == g.f4089b) {
                    hashMap.put("isnt", "1");
                }
                hashMap.put("ss", eyd3oxazgv.BsUTWEAMAI.HISPj7KHQ7() ? "1" : "0");
                cWbN6pumKk cwbn6pumkk = eyd3oxazgv.DxDJysLV5r;
                n nVar = cwbn6pumkk.HISPj7KHQ7;
                hashMap.put(a.q, String.valueOf(nVar.f4090b.value));
                hashMap.put(DublinCoreSchema.DEFAULT_XPATH_ID, String.valueOf(nVar.a));
                cwbn6pumkk.getClass();
                ArrayList arrayList = new ArrayList();
                if (!arrayList.isEmpty()) {
                    StringBuffer stringBuffer = new StringBuffer();
                    stringBuffer.append(arrayList.get(0));
                    for (int i = 1; i < arrayList.size(); i++) {
                        stringBuffer.append(",");
                        stringBuffer.append(arrayList.get(i));
                    }
                    hashMap.put("cause", stringBuffer.toString());
                }
                if (hISPj7KHQ7 != null) {
                    hashMap.put("t", hISPj7KHQ7.Wja3o2vx62);
                    hashMap.put("at", String.valueOf(hISPj7KHQ7.eyd3OXAZgV));
                    C3980eyd3OXAZgV eyd3oxazgv3 = hISPj7KHQ7.DxDJysLV5r;
                    hashMap.put("a", String.valueOf(eyd3oxazgv3.HISPj7KHQ7));
                    hashMap.put("av", String.valueOf(eyd3oxazgv3.Wja3o2vx62));
                    hashMap.put("cr", String.valueOf(eyd3oxazgv3.eyd3OXAZgV));
                }
                hashMap.put("pt", String.valueOf(eyd3oxazgv.R7N8DF4OVS));
                Long l = eyd3oxazgv.cWbN6pumKk;
                if (l != null) {
                    hashMap.put("it", String.valueOf(l));
                }
                hashMap.put("chk", "1");
                f fVar = eyd3oxazgv.SJowARcXwM;
                if (fVar != null) {
                    hashMap.put("spt", String.valueOf(fVar.a));
                }
                C4023Wja3o2vx62 Wja3o2vx62 = this.BsUTWEAMAI.Wja3o2vx62(OooO0o.HISPj7KHQ7(new Uri.Builder().scheme(TournamentShareDialogURIBuilder.scheme).authority(oooO0o.HISPj7KHQ7.eyd3OXAZgV), NotificationCompat.CATEGORY_ERROR, hashMap), ko.f4878b, eyd3oxazgv.DxDJysLV5r.HISPj7KHQ7(), (String) null);
                if (!Wja3o2vx62.o0000OO0) {
                    return false;
                }
                if (((HISPj7KHQ7) Wja3o2vx62.o0000OOO).HISPj7KHQ7 != 200) {
                    z = false;
                }
                return z;
            case 1:
                C4023Wja3o2vx62 Wja3o2vx622 = this.BsUTWEAMAI.Wja3o2vx62(this.DxDJysLV5r.Wja3o2vx62((C3998HISPj7KHQ7) this.R7N8DF4OVS), ko.a, (String) null, (String) null);
                return Wja3o2vx622.o0000OO0 && ((HISPj7KHQ7) Wja3o2vx622.o0000OOO).HISPj7KHQ7 == 200;
            default:
                Uri.Builder authority = new Uri.Builder().scheme(TournamentShareDialogURIBuilder.scheme).authority("log.fivecdm.com");
                authority.path("rlog");
                String builder = authority.toString();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("sv", 20250718);
                OooO0o oooO0o2 = this.DxDJysLV5r;
                jSONObject.put("pv", (String) oooO0o2.Wja3o2vx62.R7N8DF4OVS);
                jSONObject.put(ne.u0, d9.d);
                Wja3o2vx62 wja3o2vx62 = oooO0o2.Wja3o2vx62;
                jSONObject.put("s", (String) wja3o2vx62.BsUTWEAMAI);
                jSONObject.put("dv", (String) wja3o2vx62.HISPj7KHQ7);
                jSONObject.put("hw", (String) wja3o2vx62.Wja3o2vx62);
                jSONObject.put("rt", System.currentTimeMillis());
                jSONObject.put("cr", (String) wja3o2vx62.DxDJysLV5r);
                jSONObject.put("l", Locale.getDefault().toString());
                oOOO0O0O.o0OO0Ooo.SJowARcXwM sJowARcXwM = oooO0o2.eyd3OXAZgV;
                jSONObject.put("i", sJowARcXwM.HISPj7KHQ7);
                jSONObject.put("ncd", sJowARcXwM.Wja3o2vx62().value);
                jSONObject.put("maar", sJowARcXwM.HISPj7KHQ7().value);
                jSONObject.put("sui", oooO0o2.DxDJysLV5r.Wja3o2vx62);
                C2483OooOoo0 eyd3OXAZgV2 = oooO0o2.R7N8DF4OVS.eyd3OXAZgV();
                String str = eyd3OXAZgV2.HISPj7KHQ7;
                if (str != null) {
                    jSONObject.put("ty", str);
                }
                jSONObject.put("nt", eyd3OXAZgV2.Wja3o2vx62 ? "1" : "0");
                OyIbF7L6XB oyIbF7L6XB = (OyIbF7L6XB) this.R7N8DF4OVS;
                C3999Wja3o2vx62 wja3o2vx622 = (C3999Wja3o2vx62) oyIbF7L6XB.o0000OOO;
                if (wja3o2vx622 != null) {
                    jSONObject.put("sl", wja3o2vx622.Wja3o2vx62);
                    jSONObject.put("ld", wja3o2vx622.eyd3OXAZgV);
                    jSONObject.put("t", wja3o2vx622.HISPj7KHQ7);
                    jSONObject.put("sti", wja3o2vx622.BsUTWEAMAI);
                    jSONObject.put("spt", wja3o2vx622.DxDJysLV5r.a);
                }
                jSONObject.put("ll", C3968OooO0oO.HISPj7KHQ7(oyIbF7L6XB.o0000OO));
                jSONObject.put("lm", (String) oyIbF7L6XB.o0000OOo);
                C4023Wja3o2vx62 Wja3o2vx623 = this.BsUTWEAMAI.Wja3o2vx62(builder, ko.f4878b, jSONObject.toString(), "application/json;charset=utf-8");
                return Wja3o2vx623.o0000OO0 && ((HISPj7KHQ7) Wja3o2vx623.o0000OOO).HISPj7KHQ7 == 200;
        }
    }

    public C4006eyd3OXAZgV(C3998HISPj7KHQ7 hISPj7KHQ7, OooO0o oooO0o, SJowARcXwM sJowARcXwM) {
        super(1);
        this.R7N8DF4OVS = hISPj7KHQ7;
        this.DxDJysLV5r = oooO0o;
        this.BsUTWEAMAI = sJowARcXwM;
    }

    public C4006eyd3OXAZgV(C4000eyd3OXAZgV eyd3oxazgv, OooO0o oooO0o, SJowARcXwM sJowARcXwM) {
        super(4);
        this.R7N8DF4OVS = eyd3oxazgv;
        this.DxDJysLV5r = oooO0o;
        this.BsUTWEAMAI = sJowARcXwM;
    }
}
