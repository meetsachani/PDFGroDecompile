package oOOO0O0O.o00OOO;

import com.applovin.impl.h3;
import com.applovin.impl.j3;
import com.applovin.impl.sdk.ad.b;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.v4;
import com.facebook.appevents.codeless.CodelessManager;
import com.facebook.appevents.internal.ActivityLifecycleTracker;
import com.facebook.internal.FeatureManager;
import com.facebook.internal.instrument.ExceptionAnalyzer;
import com.facebook.internal.instrument.anrreport.ANRHandler;
import com.facebook.internal.instrument.crashreport.CrashHandler;
import com.facebook.internal.instrument.crashshield.CrashShieldHandler;
import com.facebook.internal.instrument.errorreport.ErrorReportHandler;
import com.facebook.internal.instrument.threadcheck.ThreadCheckHandler;
import com.google.common.collect.ImmutableList;
import com.google.firebase.sessions.settings.RemoteSettings;
import oOOO0O0O.OoooOO0.C0761HISPj7KHQ7;
import oOOO0O0O.o00O00O.C1918OooOo0O;
import oOOO0O0O.o00O0OoO.C2185OooOOOo;
import oOOO0O0O.o00O0OoO.C2188OooOOoo;
import oOOO0O0O.o00OO0o.C2263OooO0o;
import oOOO0O0O.o00OOOO0.DxDJysLV5r;
import oOOO0O0O.o00OoOo.C2517HISPj7KHQ7;
import oOOO0O0O.o00o0000.C2670OooOO0o;
import oOOO0O0O.o00o0000.OooOOO;
import oOOO0O0O.o00o0000.OooOOO0;
import org.json.JSONObject;

public final /* synthetic */ class eyd3OXAZgV implements C2188OooOOoo, C2517HISPj7KHQ7, OooOOO0, C0761HISPj7KHQ7, h3.a, FeatureManager.Callback {
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ eyd3OXAZgV(int i) {
        this.o0000OO0 = i;
    }

    public void HISPj7KHQ7(C2670OooOO0o oooOO0o, OooOOO oooOOO) {
        switch (this.o0000OO0) {
            case 6:
                oooOO0o.BsUTWEAMAI(oooOOO);
                return;
            case 7:
                oooOO0o.R7N8DF4OVS(oooOOO);
                return;
            case 8:
                oooOO0o.DxDJysLV5r(oooOOO);
                return;
            case 9:
                oooOO0o.HISPj7KHQ7();
                return;
            default:
                oooOO0o.eyd3OXAZgV();
                return;
        }
    }

    public Object a(Object obj) {
        return j3.a((Long) obj);
    }

    public Object apply(Object obj) {
        v4 v4Var = (v4) obj;
        switch (this.o0000OO0) {
            case 11:
                return JsonUtils.toBundle(v4Var.a("server_parameters", (JSONObject) null));
            case 13:
                return JsonUtils.deepCopy(v4Var.a("revenue_parameters", new JSONObject()));
            case 14:
                return JsonUtils.deepCopy(v4Var.a("ad_values", new JSONObject()));
            case 15:
                return JsonUtils.getString(v4Var.a("revenue_parameters", (JSONObject) null), "precision", "");
            case 16:
                return JsonUtils.deepCopy(v4Var.a("publisher_extra_info", new JSONObject()));
            case 17:
                return Double.valueOf(JsonUtils.getDouble(v4Var.a("revenue_parameters", (JSONObject) null), "revenue", -1.0d));
            case 18:
                return JsonUtils.getBoolean(v4Var.a("video_button_properties", (JSONObject) null), "should_cache_video_button_html_assets", Boolean.FALSE);
            case 19:
                return b.r(v4Var);
            case 20:
                return JsonUtils.getString(v4Var.a("video_button_properties", (JSONObject) null), "video_button_html", "");
            case 21:
                return b.m(v4Var);
            case 22:
                return b.h(v4Var);
            case 23:
                return JsonUtils.toBundle(v4Var.a("ah_parameters", (JSONObject) null));
            case 24:
                return JsonUtils.getString(v4Var.a("video_button_properties", (JSONObject) null), "video_button_base_url", RemoteSettings.FORWARD_SLASH_STRING);
            default:
                return JsonUtils.toBundle(v4Var.a("ah_parameters", (JSONObject) null));
        }
    }

    public C2185OooOOOo[] createExtractors() {
        switch (this.o0000OO0) {
            case 0:
                return new C2185OooOOOo[]{new DxDJysLV5r()};
            case 1:
                return new C2185OooOOOo[]{new R7N8DF4OVS(0)};
            case 2:
                return new C2185OooOOOo[]{new C2308OooOoO()};
            case 3:
                return new C2185OooOOOo[]{new Oooo0(1, 1, C2263OooO0o.OooO0Oo, new C1918OooOo0O(0), new SJowARcXwM(0, ImmutableList.of()), 112800)};
            default:
                return new C2185OooOOOo[]{new DxDJysLV5r()};
        }
    }

    public void onCompleted(boolean z) {
        switch (this.o0000OO0) {
            case 26:
                ActivityLifecycleTracker activityLifecycleTracker = ActivityLifecycleTracker.INSTANCE;
                if (z) {
                    CodelessManager.enable();
                    return;
                } else {
                    CodelessManager.disable();
                    return;
                }
            case 27:
                if (z) {
                    CrashHandler.Companion.enable();
                    if (FeatureManager.isEnabled(FeatureManager.Feature.CrashShield)) {
                        ExceptionAnalyzer.enable();
                        CrashShieldHandler.enable();
                    }
                    if (FeatureManager.isEnabled(FeatureManager.Feature.ThreadCheck)) {
                        ThreadCheckHandler.enable();
                        return;
                    }
                    return;
                }
                return;
            case 28:
                if (z) {
                    ErrorReportHandler.enable();
                    return;
                }
                return;
            default:
                if (z) {
                    ANRHandler.enable();
                    return;
                }
                return;
        }
    }
}
