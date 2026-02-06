package com.bytedance.sdk.openadsdk.Dv.Is.Is;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.Da.Da;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.EM.Eq;
import com.bytedance.sdk.openadsdk.core.Tf;
import com.bytedance.sdk.openadsdk.core.VH;
import com.bytedance.sdk.openadsdk.core.model.DaZ;
import com.bytedance.sdk.openadsdk.core.model.EM;
import com.bytedance.sdk.openadsdk.core.model.PLq;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.sWS;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver;
import com.bytedance.sdk.openadsdk.utils.HO;
import com.bytedance.sdk.openadsdk.utils.jT;
import com.bytedance.sdk.openadsdk.utils.sp;
import com.facebook.gamingservices.internal.TournamentShareDialogURIBuilder;
import com.facebook.share.internal.ShareConstants;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;
import org.json.JSONObject;

public class eV implements rJU {
    public static Boolean Is;
    private final WeakReference<Context> EM;
    protected int Eq;
    protected String vDE;

    public eV(Context context, String str) {
        this.EM = new WeakReference<>(context);
        this.vDE = str;
        "====tag===".concat(String.valueOf(str));
        if (uQ.Is() == null) {
            uQ.vDE(context);
        }
    }

    private static boolean vDE() {
        return false;
    }

    public boolean EM(feP fep) {
        EM Ucx;
        if (fep == null || (Ucx = fep.Ucx()) == null) {
            return false;
        }
        return Is(Is(), fep, Ucx.Is(), Ucx.Eq());
    }

    public void Eq(feP fep) {
        if (Is() != null && fep != null) {
            if (vDE(fep)) {
                fep.eV(true);
                com.bytedance.sdk.openadsdk.utils.eV.Is(fep);
            } else if (Is(fep)) {
                fep.eV(true);
                com.bytedance.sdk.openadsdk.utils.eV.Is(fep);
            } else if (Is(fep, false)) {
                com.bytedance.sdk.openadsdk.utils.eV.Is(fep);
            } else if (EM(fep)) {
                fep.eV(true);
                com.bytedance.sdk.openadsdk.utils.eV.Is(fep);
            } else if (fep.Ucx() == null && fep.iM() != null) {
                Tf.Is(Is(), fep.iM(), fep, sp.Is(this.vDE), this.vDE, true);
                fep.eV(true);
                com.bytedance.sdk.openadsdk.utils.eV.Is(fep);
            }
        }
    }

    public void Is(boolean z) {
    }

    public static boolean Is(Context context, String str, String str2, String str3, feP fep) {
        if (!TextUtils.isEmpty(str3) && str3.contains("_landingpage")) {
            str3 = str3.replace("_landingpage", "");
        }
        if (!TextUtils.isEmpty(str)) {
            try {
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
                intent.setFlags(268435456);
                context.startActivity(intent);
                Eq.vDE(fep, str3, "store_open", (JSONObject) null);
                com.bytedance.sdk.openadsdk.utils.eV.Is(fep);
                return true;
            } catch (Throwable unused) {
            }
        }
        if (!(context == null || str2 == null || TextUtils.isEmpty(str2))) {
            try {
                Intent intent2 = new Intent("android.intent.action.VIEW");
                Uri parse = Uri.parse("market://details?id=".concat(str2));
                intent2.setData(parse);
                for (ResolveInfo resolveInfo : context.getPackageManager().queryIntentActivities(intent2, 65536)) {
                    if (resolveInfo.activityInfo.packageName.equals("com.android.vending") && context.getPackageManager().getLaunchIntentForPackage("com.android.vending") != null) {
                        Intent intent3 = new Intent("android.intent.action.VIEW");
                        intent3.setData(parse);
                        intent3.setPackage("com.android.vending");
                        if (!(context instanceof Activity)) {
                            intent3.setFlags(268435456);
                        }
                        context.startActivity(intent3);
                        Eq.vDE(fep, str3, "store_open", (JSONObject) null);
                        com.bytedance.sdk.openadsdk.utils.eV.Is(fep);
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                ApmHelper.reportCustomError("gotoGooglePlayByPackageNameAndUrl error", "gotoGooglePlay", th);
            }
        }
        return false;
    }

    public boolean vDE(feP fep) {
        com.bytedance.sdk.openadsdk.core.EM.Is(fep, this.vDE, 1, (JSONObject) null);
        PLq iek = fep.iek();
        if (iek == null) {
            com.bytedance.sdk.openadsdk.core.EM.Is(fep, this.vDE, -1, (JSONObject) null);
            return false;
        }
        HashMap hashMap = new HashMap();
        Is(fep, (Map<String, Object>) hashMap);
        if (Eq.Is(Is(), iek.Is(), fep, sp.vDE(fep), hashMap, true)) {
            return true;
        }
        Eq.Is(fep, this.vDE, "open_fallback_url", (Map<String, Object>) hashMap);
        return false;
    }

    public static boolean vDE(feP fep, Context context, boolean z) {
        String str;
        IPMiBroadcastReceiver Is2;
        if (!(fep == null || context == null)) {
            try {
                DaZ nuj = fep.nuj();
                if (nuj != null && !TextUtils.isEmpty(nuj.VH())) {
                    if (nuj.Da() && Is(fep, context, z)) {
                        return true;
                    }
                    if (nuj.bTR()) {
                        if (fep.eAq() == 1) {
                            str = nuj.Is();
                        } else {
                            str = (fep.Ucx() == null || TextUtils.isEmpty(fep.Ucx().Eq())) ? null : fep.Ucx().Eq();
                        }
                        if (!TextUtils.isEmpty(str) && (Is2 = IPMiBroadcastReceiver.Is(context)) != null) {
                            Is2.Is(str, fep);
                        }
                    }
                    final boolean Is3 = Eq.Is(context, nuj.VH(), fep, sp.vDE(fep), Is(fep, z, nuj), true);
                    jT.vDE((Da) new Da("task_oem_store") {
                        public void run() {
                            if (Is3) {
                                VH.Is("oem_store", "1");
                            } else {
                                VH.Is("oem_store", "-2");
                            }
                        }
                    });
                    return Is3;
                }
            } catch (Throwable th) {
                ySz.Eq("GPDownLoader", th.getMessage());
            }
        }
        return false;
    }

    public static boolean Is(feP fep, String str, Context context, String str2, Map<String, Object> map) {
        Intent Is2;
        if (fep != null && fep.pVA() == 0) {
            return false;
        }
        try {
            if (TextUtils.isEmpty(str) || (Is2 = sp.Is(context, str)) == null) {
                return false;
            }
            Is2.putExtra("START_ONLY_FOR_ANDROID", true);
            if (!(context instanceof Activity)) {
                Is2.addFlags(268435456);
            }
            context.startActivity(Is2);
            if (map == null) {
                map = new HashMap<>();
            }
            if (fep != null && fep.lv() == 0) {
                map.put("auto_click", Boolean.valueOf(!fep.vZ()));
            }
            map.put("can_query_install", Integer.valueOf(vDE() ? 1 : 0));
            Eq.Is(fep, str2, "click_open", map);
            return true;
        } catch (Throwable unused) {
        }
        return false;
    }

    public void Is(int i) {
        this.Eq = i;
    }

    public boolean Is(Context context, feP fep, String str, String str2) {
        return Is(context, str, str2, this.vDE, fep);
    }

    public Context Is() {
        WeakReference<Context> weakReference = this.EM;
        return (weakReference == null || weakReference.get() == null) ? uQ.Is() : this.EM.get();
    }

    private void Is(feP fep, Map<String, Object> map) {
        boolean z = true;
        if (fep != null && fep.lv() == 0) {
            map.put("auto_click", Boolean.valueOf(!fep.vZ()));
        }
        if (fep != null && fep.lv() == 0) {
            if (this.Eq < 11) {
                z = false;
            }
            map.put("dpl_probability_jump", Boolean.valueOf(z));
        }
        map.put("can_query_install", Integer.valueOf(vDE() ? 1 : 0));
    }

    public boolean Is(feP fep) {
        EM Ucx;
        if (fep == null || (Ucx = fep.Ucx()) == null || fep.pVA() == 0) {
            return false;
        }
        String Eq2 = Ucx.Eq();
        if (TextUtils.isEmpty(Eq2)) {
            return false;
        }
        return Is(fep, Eq2, Is(), this.vDE, (Map<String, Object>) new HashMap());
    }

    public boolean Is(feP fep, boolean z) {
        return vDE(fep, Is(), z);
    }

    private static void Is(JSONObject jSONObject, JSONObject jSONObject2, feP fep, String str, int i) {
        try {
            jSONObject.put("status", i);
            jSONObject2.put("pag_json_data", jSONObject.toString());
            Eq.vDE(fep, str, "gp_mini_card_status", jSONObject2);
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public static boolean Is(feP fep, Context context, boolean z) {
        String Is2;
        JSONObject jSONObject;
        JSONObject nO;
        if (!(fep == null || fep.nuj() == null || !fep.nuj().Da() || TextUtils.isEmpty(fep.nuj().VH()) || context == null)) {
            try {
                DaZ nuj = fep.nuj();
                Is2 = sp.Is(fep);
                jSONObject = new JSONObject();
                nO = nuj.nO();
                nO.put("from_web", z ? 1 : 0);
                nO.put("is_w2a", fep.eAq());
                nO.put("status", 0);
                jSONObject.put("pag_json_data", nO.toString());
                Eq.vDE(fep, Is2, "gp_mini_card_status", jSONObject);
                Intent Is3 = Is(context, nuj);
                if (Is3 == null) {
                    Is(nO, jSONObject, fep, Is2, -2);
                    return false;
                }
                if (!(context instanceof Activity)) {
                    Activity vDE2 = sWS.Is().eV().vDE();
                    if (vDE2 != null && HO.Is(vDE2)) {
                        context = vDE2;
                    }
                } else if (!HO.Is((Activity) context)) {
                    context = null;
                }
                if (!(context instanceof Activity)) {
                    Is(nO, jSONObject, fep, Is2, -5);
                    return false;
                }
                PackageManager packageManager = context.getPackageManager();
                if (packageManager == null || Is3.resolveActivity(packageManager) == null) {
                    Is(nO, jSONObject, fep, Is2, -4);
                    return false;
                }
                ((Activity) context).startActivityForResult(Is3, 0);
                Is(nO, jSONObject, fep, Is2, 1);
                return true;
            } catch (Throwable th) {
                th.getMessage();
            }
        }
        return false;
    }

    private static Intent Is(Context context, DaZ daZ) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW");
            String EM2 = daZ.EM();
            if (!TextUtils.isEmpty(EM2)) {
                intent.setPackage(EM2);
            } else {
                intent.setPackage("com.android.vending");
            }
            intent.setData(Uri.parse(daZ.VH()));
            boolean z = true;
            if (daZ.vDE() != 1) {
                z = false;
            }
            intent.putExtra("overlay", z);
            if (TextUtils.isEmpty(daZ.Eq())) {
                intent.putExtra("callerId", context.getPackageName());
            } else {
                intent.putExtra("callerId", daZ.Eq());
            }
            daZ.Is(intent);
            return intent;
        } catch (Throwable th) {
            th.getMessage();
            return null;
        }
    }

    @NonNull
    private static Map<String, Object> Is(feP fep, boolean z, DaZ daZ) {
        HashMap hashMap = new HashMap();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("oem_vendor_type", daZ.rJU());
            jSONObject.put("from_web", z ? 1 : 0);
            jSONObject.put("is_w2a", fep.eAq());
            hashMap.put("pag_json_data", jSONObject.toString());
        } catch (Throwable unused) {
        }
        return hashMap;
    }

    public static boolean Is(String str, feP fep) {
        String queryParameter;
        if (str != null && !str.isEmpty()) {
            try {
                Uri parse = Uri.parse(str);
                String scheme = parse.getScheme();
                String host = parse.getHost();
                if ("market".equals(scheme) && "details".equals(host)) {
                    return true;
                }
                if ("http".equals(scheme) || TournamentShareDialogURIBuilder.scheme.equals(scheme)) {
                    if (!"play.google.com".equals(host)) {
                        if ("market.android.com".equals(host)) {
                        }
                    }
                    return true;
                }
                if ("market".equals(scheme) && "webstoreredirect".equals(host) && (queryParameter = parse.getQueryParameter(ShareConstants.MEDIA_URI)) != null) {
                    return Is(queryParameter, fep);
                }
            } catch (Throwable th) {
                th.getMessage();
            }
        }
        return false;
    }

    public static boolean Is(feP fep, String str) {
        if (fep == null || fep.nuj() == null) {
            return false;
        }
        String eV = fep.nuj().eV();
        if (!TextUtils.isEmpty(eV)) {
            return Pattern.compile(eV).matcher(str).matches();
        }
        return false;
    }
}
