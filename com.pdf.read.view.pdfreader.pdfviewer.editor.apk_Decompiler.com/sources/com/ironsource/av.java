package com.ironsource;

import android.text.TextUtils;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.IronSourceSegment;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterSettingsInterface;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.p;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.ironsource.u7;
import com.unity3d.mediation.LevelPlay;
import java.util.HashMap;
import java.util.Map;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import org.json.JSONException;
import org.json.JSONObject;

public class av {
    private static final Map<IronSource.AD_UNIT, o1> a = new HashMap();

    public static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        /* renamed from: b  reason: collision with root package name */
        static final /* synthetic */ int[] f4640b;

        /* JADX WARNING: Can't wrap try/catch for region: R(17:0|(2:1|2)|3|(2:5|6)|7|9|10|11|(2:13|14)|15|17|18|19|20|21|22|(3:23|24|26)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(21:0|1|2|3|(2:5|6)|7|9|10|11|13|14|15|17|18|19|20|21|22|23|24|26) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x0044 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:21:0x004e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x0058 */
        static {
            /*
                com.unity3d.mediation.LevelPlay$AdFormat[] r0 = com.unity3d.mediation.LevelPlay.AdFormat.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f4640b = r0
                r1 = 1
                com.unity3d.mediation.LevelPlay$AdFormat r2 = com.unity3d.mediation.LevelPlay.AdFormat.REWARDED     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                r0 = 2
                int[] r2 = f4640b     // Catch:{ NoSuchFieldError -> 0x001d }
                com.unity3d.mediation.LevelPlay$AdFormat r3 = com.unity3d.mediation.LevelPlay.AdFormat.INTERSTITIAL     // Catch:{ NoSuchFieldError -> 0x001d }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2[r3] = r0     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                r2 = 3
                int[] r3 = f4640b     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.unity3d.mediation.LevelPlay$AdFormat r4 = com.unity3d.mediation.LevelPlay.AdFormat.BANNER     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r3[r4] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                r3 = 4
                int[] r4 = f4640b     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.unity3d.mediation.LevelPlay$AdFormat r5 = com.unity3d.mediation.LevelPlay.AdFormat.NATIVE_AD     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r4[r5] = r3     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                com.ironsource.mediationsdk.IronSource$AD_UNIT[] r4 = com.ironsource.mediationsdk.IronSource.AD_UNIT.values()
                int r4 = r4.length
                int[] r4 = new int[r4]
                a = r4
                com.ironsource.mediationsdk.IronSource$AD_UNIT r5 = com.ironsource.mediationsdk.IronSource.AD_UNIT.REWARDED_VIDEO     // Catch:{ NoSuchFieldError -> 0x0044 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x0044 }
                r4[r5] = r1     // Catch:{ NoSuchFieldError -> 0x0044 }
            L_0x0044:
                int[] r1 = a     // Catch:{ NoSuchFieldError -> 0x004e }
                com.ironsource.mediationsdk.IronSource$AD_UNIT r4 = com.ironsource.mediationsdk.IronSource.AD_UNIT.INTERSTITIAL     // Catch:{ NoSuchFieldError -> 0x004e }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x004e }
                r1[r4] = r0     // Catch:{ NoSuchFieldError -> 0x004e }
            L_0x004e:
                int[] r0 = a     // Catch:{ NoSuchFieldError -> 0x0058 }
                com.ironsource.mediationsdk.IronSource$AD_UNIT r1 = com.ironsource.mediationsdk.IronSource.AD_UNIT.NATIVE_AD     // Catch:{ NoSuchFieldError -> 0x0058 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0058 }
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0058 }
            L_0x0058:
                int[] r0 = a     // Catch:{ NoSuchFieldError -> 0x0062 }
                com.ironsource.mediationsdk.IronSource$AD_UNIT r1 = com.ironsource.mediationsdk.IronSource.AD_UNIT.BANNER     // Catch:{ NoSuchFieldError -> 0x0062 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0062 }
                r0[r1] = r3     // Catch:{ NoSuchFieldError -> 0x0062 }
            L_0x0062:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.av.a.<clinit>():void");
        }
    }

    public static class b {
        private final IronSource.AD_UNIT a;

        public b(IronSource.AD_UNIT ad_unit) {
            this.a = ad_unit;
        }

        private String b() {
            IronSource.AD_UNIT ad_unit = this.a;
            return ad_unit != null ? ad_unit.name() : "";
        }

        public String a() {
            return a((String) null);
        }

        public String a(String str) {
            return a(str, (String) null);
        }

        public String a(String str, String str2) {
            StringBuilder sb = new StringBuilder();
            sb.append(b());
            sb.append(TextUtils.isEmpty(str2) ? "" : C0810OooO0o.OooO0o(" - ", str2));
            String sb2 = sb.toString();
            if (TextUtils.isEmpty(str)) {
                return sb2;
            }
            return C0810OooO0o.OooO0oo(sb2, " - ", str);
        }
    }

    public static b a(IronSource.AD_UNIT ad_unit) {
        return new b(ad_unit);
    }

    public static int b(IronSource.AD_UNIT ad_unit) {
        int i = a.a[ad_unit.ordinal()];
        return (i != 1 ? i != 2 ? i != 3 ? i != 4 ? u7.e.NOT_SUPPORTED : u7.e.BANNER : u7.e.NATIVE_AD : u7.e.INTERSTITIAL : u7.e.REWARDED_VIDEO).a();
    }

    public static IronSourceSegment a() {
        return p.j().q();
    }

    private static o1 a(u1 u1Var) {
        Map<IronSource.AD_UNIT, o1> map = a;
        if (map.containsKey(u1Var.b().a())) {
            return map.get(u1Var.b().a());
        }
        o1 o1Var = new o1();
        map.put(u1Var.b().a(), o1Var);
        return o1Var;
    }

    public static q2 a(u1 u1Var, int i) {
        return a(u1Var).a(u1Var.b().c(), u1Var.m(), i);
    }

    public static String a(LevelPlay.AdFormat adFormat) {
        int i = a.f4640b[adFormat.ordinal()];
        if (i == 1) {
            return "rewarded";
        }
        if (i == 2) {
            return "interstitial";
        }
        if (i != 3) {
            return i != 4 ? "" : "nativeAd";
        }
        return "banner";
    }

    public static void a(ac acVar, JSONObject jSONObject) {
        on.U().z().a(new zb(acVar, tk.a(IronSourceUtils.getMediationAdditionalData(false), jSONObject)));
    }

    public static void a(Exception exc) {
        IronSourceLoggerManager.getLogger().logException(IronSourceLogger.IronSourceTag.INTERNAL, "Exception", exc);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("reason", exc.getMessage());
        } catch (JSONException e) {
            q9.d().a((Throwable) e);
            IronLog.INTERNAL.error(e.toString());
        }
        a(ac.TROUBLESHOOTING_LOAD_ARM_DATA_PARSE_ERROR, jSONObject);
    }

    public static void a(Throwable th) {
        IronSourceLoggerManager.getLogger().logException(IronSourceLogger.IronSourceTag.INTERNAL, "SafeRunnable", th);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("reason", th.getMessage());
        } catch (JSONException e) {
            q9.d().a((Throwable) e);
            IronLog.INTERNAL.error(e.toString());
        }
        a(ac.TROUBLESHOOTING_SDK_INTERNAL_ERROR, jSONObject);
    }

    public static boolean a(AdapterBaseInterface adapterBaseInterface, IronSource.AD_UNIT ad_unit, String str) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose();
        if (ContextProvider.getInstance().getCurrentActiveActivity() != null || !(adapterBaseInterface instanceof AdapterSettingsInterface) || !((AdapterSettingsInterface) adapterBaseInterface).isUsingActivityBeforeImpression(ad_unit)) {
            return false;
        }
        ironLog.verbose(str + " - is using activity before impression and activity is null");
        return true;
    }
}
