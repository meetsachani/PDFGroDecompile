package oOOO0O0O.o0OO0Ooo;

import android.graphics.Rect;
import android.os.Handler;
import android.util.Base64;
import com.five_corp.ad.AdLoader$CollectSignalCallback;
import com.five_corp.ad.internal.context.q;
import com.five_corp.ad.internal.context.r;
import com.five_corp.ad.internal.n;
import com.google.ads.mediation.line.LineMediationAdapter$collectSignals$1;
import com.ironsource.d9;
import com.ironsource.ne;
import com.mbridge.msdk.foundation.entity.b;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.Wja3o2vx62;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import oOOO0O0O.o00O00o.C1947OooOO0;
import oOOO0O0O.o00OoOO0.C2483OooOoo0;
import oOOO0O0O.o00ooOoO.C3419BsUTWEAMAI;
import oOOO0O0O.o0O00Oo.C3648OyIbF7L6XB;
import oOOO0O0O.o0OO.OooO0OO;
import oOOO0O0O.o0OO.eyd3OXAZgV;
import oOOO0O0O.o0OO0o00.OooO0o;
import oOOO0O0O.o0OO0o00.cWbN6pumKk;
import oOOO0O0O.o0OOOOOo.C4023Wja3o2vx62;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: oOOO0O0O.o0OO0Ooo.DxDJysLV5r  reason: case insensitive filesystem */
public final /* synthetic */ class C3964DxDJysLV5r implements q, r {
    public final /* synthetic */ AdLoader$CollectSignalCallback o0000OO;
    public final /* synthetic */ BsUTWEAMAI o0000OO0;

    public /* synthetic */ C3964DxDJysLV5r(BsUTWEAMAI bsUTWEAMAI, LineMediationAdapter$collectSignals$1 lineMediationAdapter$collectSignals$1) {
        this.o0000OO0 = bsUTWEAMAI;
        this.o0000OO = lineMediationAdapter$collectSignals$1;
    }

    public void a(OooO0OO oooO0OO) {
        C4023Wja3o2vx62 wja3o2vx62;
        BsUTWEAMAI bsUTWEAMAI = this.o0000OO0;
        C1947OooOO0 HISPj7KHQ7 = bsUTWEAMAI.DxDJysLV5r.HISPj7KHQ7();
        eyd3OXAZgV eyd3oxazgv = oooO0OO.HISPj7KHQ7;
        C2483OooOoo0 oooOoo0 = oooO0OO.DxDJysLV5r;
        OooO0o oooO0o = bsUTWEAMAI.R7N8DF4OVS;
        C3648OyIbF7L6XB oyIbF7L6XB = oooO0o.DxDJysLV5r;
        SJowARcXwM sJowARcXwM = oooO0o.eyd3OXAZgV;
        Wja3o2vx62 wja3o2vx622 = oooO0o.Wja3o2vx62;
        boolean HISPj7KHQ72 = ((oOOO0O0O.o0OOOOO0.Wja3o2vx62) oooO0o.BsUTWEAMAI.o0000OO).HISPj7KHQ7();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(ne.u0, d9.d);
            jSONObject.put("sv", String.valueOf(20250718));
            jSONObject.put("dv", (String) wja3o2vx622.HISPj7KHQ7);
            jSONObject.put("pv", (String) wja3o2vx622.R7N8DF4OVS);
            jSONObject.put("s", (String) wja3o2vx622.BsUTWEAMAI);
            jSONObject.put("i", sJowARcXwM.HISPj7KHQ7);
            jSONObject.put("hw", (String) wja3o2vx622.Wja3o2vx62);
            jSONObject.put("cr", (String) wja3o2vx622.DxDJysLV5r);
            jSONObject.put("l", Locale.getDefault().toString());
            Rect HISPj7KHQ73 = oyIbF7L6XB.HISPj7KHQ7();
            jSONObject.put("sw", HISPj7KHQ73.width());
            jSONObject.put(b.JSON_KEY_SH, HISPj7KHQ73.height());
            jSONObject.put("sui", oyIbF7L6XB.Wja3o2vx62);
            String str = "1";
            if (sJowARcXwM.Wja3o2vx62) {
                jSONObject.put("test", str);
            }
            String str2 = oooOoo0.HISPj7KHQ7;
            if (str2 != null) {
                jSONObject.put("ty", str2);
            }
            if (!oooOoo0.Wja3o2vx62) {
                str = "0";
            }
            jSONObject.put("nt", str);
            jSONObject.put("ncd", sJowARcXwM.Wja3o2vx62().value);
            jSONObject.put("maar", sJowARcXwM.HISPj7KHQ7().value);
            jSONObject.put("sl", eyd3oxazgv.Wja3o2vx62);
            jSONObject.put("ld", eyd3oxazgv.HISPj7KHQ7);
            jSONObject.put("ssm", C3968OooO0oO.HISPj7KHQ7(HISPj7KHQ7.HISPj7KHQ7));
            jSONObject.put("nexp", HISPj7KHQ72);
            wja3o2vx62 = new C4023Wja3o2vx62(true, (cWbN6pumKk) null, "v1:".concat(new String(Base64.encode(jSONObject.toString().getBytes(StandardCharsets.UTF_8), 2))));
        } catch (JSONException e) {
            wja3o2vx62 = new C4023Wja3o2vx62(false, new cWbN6pumKk(n.LOAD_AD_ERROR_SIGNAL_STRING_JSON_ERROR, (String) null, e), (Object) null);
        }
        Handler handler = bsUTWEAMAI.SJowARcXwM;
        boolean z = wja3o2vx62.o0000OO0;
        AdLoader$CollectSignalCallback adLoader$CollectSignalCallback = this.o0000OO;
        handler.post(!z ? new C3965HISPj7KHQ7((LineMediationAdapter$collectSignals$1) adLoader$CollectSignalCallback, wja3o2vx62, 0) : new C3965HISPj7KHQ7((LineMediationAdapter$collectSignals$1) adLoader$CollectSignalCallback, wja3o2vx62, 1));
    }

    public void a(cWbN6pumKk cwbn6pumkk) {
        this.o0000OO0.SJowARcXwM.post(new C3419BsUTWEAMAI(20, (LineMediationAdapter$collectSignals$1) this.o0000OO, cwbn6pumkk));
    }
}
