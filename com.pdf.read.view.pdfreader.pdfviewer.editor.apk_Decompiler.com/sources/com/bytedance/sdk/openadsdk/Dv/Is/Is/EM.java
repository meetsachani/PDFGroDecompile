package com.bytedance.sdk.openadsdk.Dv.Is.Is;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.component.Da.Da;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.EM.Eq;
import com.bytedance.sdk.openadsdk.EM.eAq;
import com.bytedance.sdk.openadsdk.core.Tf;
import com.bytedance.sdk.openadsdk.core.VH;
import com.bytedance.sdk.openadsdk.core.model.DaZ;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver;
import com.bytedance.sdk.openadsdk.utils.eV;
import com.bytedance.sdk.openadsdk.utils.jT;
import com.bytedance.sdk.openadsdk.utils.sp;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

public class EM implements rJU {
    protected int EM;
    protected final AtomicBoolean Eq = new AtomicBoolean(false);
    protected String Is;
    private final WeakReference<Context> eV;
    private boolean rJU = false;
    protected boolean vDE = false;

    public EM(Context context, String str) {
        this.eV = new WeakReference<>(context);
        this.Is = str;
        "====tag===".concat(String.valueOf(str));
        if (uQ.Is() == null) {
            uQ.vDE(context);
        }
    }

    public boolean EM(feP fep) {
        if (fep == null) {
            return false;
        }
        com.bytedance.sdk.openadsdk.core.model.EM Ucx = fep.Ucx();
        this.Eq.set(true);
        return Ucx != null && Is(Is(), fep, Ucx.Is(), Ucx.Eq());
    }

    public void Eq(feP fep) {
        if (Is() != null) {
            if (vDE(fep)) {
                this.Eq.set(true);
                fep.eV(true);
            } else if (Is(fep)) {
                fep.eV(true);
            } else if (!Is(fep, false)) {
                if (EM(fep)) {
                    fep.eV(true);
                } else if (fep.Ucx() == null && fep.iM() != null) {
                    Tf.Is(Is(), fep.iM(), fep, sp.Is(this.Is), this.Is, true);
                    fep.eV(true);
                }
            }
        }
    }

    public boolean Is(feP fep) {
        return false;
    }

    public boolean vDE(feP fep) {
        com.bytedance.sdk.openadsdk.core.EM.Is(fep, this.Is, 1, (JSONObject) null);
        if (fep.iek() != null) {
            String Is2 = fep.iek().Is();
            if (!TextUtils.isEmpty(Is2)) {
                Uri parse = Uri.parse(Is2);
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setData(parse);
                sp.vDE Is3 = sp.Is(Is(), intent);
                if (Is3.vDE > 0) {
                    if (!(Is() instanceof Activity)) {
                        intent.addFlags(268435456);
                    }
                    try {
                        HashMap hashMap = new HashMap();
                        Is(fep, (Map<String, Object>) hashMap);
                        hashMap.put("matched_count", Integer.valueOf(Is3.vDE));
                        hashMap.put("url", Is2);
                        ComponentName componentName = Is3.Is;
                        if (componentName != null) {
                            intent.setComponent(componentName);
                        }
                        Eq.Is(fep, this.Is, "open_url_app", (Map<String, Object>) hashMap);
                        Is().startActivity(intent);
                        eAq.Is().Is((Map<String, Object>) hashMap).Is(fep, this.Is);
                        Eq.Is("dp_start_act_success", fep, this.Is, (Map<String, Object>) hashMap);
                        return true;
                    } catch (Throwable th) {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("exception", th.getMessage());
                            jSONObject.put(SDKConstants.PARAM_INTENT, intent.toString());
                            jSONObject.put("can_query_install", 1);
                        } catch (Exception unused) {
                        }
                        com.bytedance.sdk.openadsdk.core.EM.Is(fep, this.Is, -4, jSONObject);
                    }
                } else {
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject2.put(SDKConstants.PARAM_INTENT, intent.toString());
                        jSONObject2.put("can_query_install", 1);
                    } catch (Exception unused2) {
                    }
                    com.bytedance.sdk.openadsdk.core.EM.Is(fep, this.Is, -3, jSONObject2);
                }
            } else {
                com.bytedance.sdk.openadsdk.core.EM.Is(fep, this.Is, -2, fep.iek().EM());
            }
            if (this.vDE && !this.Eq.get()) {
                return false;
            }
            this.vDE = true;
            HashMap hashMap2 = new HashMap();
            Is(fep, (Map<String, Object>) hashMap2);
            Eq.Is(fep, this.Is, "open_fallback_url", (Map<String, Object>) hashMap2);
            return false;
        }
        com.bytedance.sdk.openadsdk.core.EM.Is(fep, this.Is, -1, (JSONObject) null);
        return false;
    }

    public void Is(boolean z) {
        this.rJU = z;
    }

    public void Is(int i) {
        this.EM = i;
    }

    public boolean Is(Context context, feP fep, String str, String str2) {
        return Is(context, str, str2, this.Is, fep);
    }

    public static boolean Is(Context context, String str, String str2, String str3, feP fep) {
        if (Eq.Is()) {
            return eV.Is(context, str, str2, str3, fep);
        }
        if (!TextUtils.isEmpty(str3) && str3.contains("_landingpage")) {
            str3 = str3.replace("_landingpage", "");
        }
        if (!TextUtils.isEmpty(str)) {
            try {
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
                intent.setFlags(268435456);
                context.startActivity(intent);
                Eq.vDE(fep, str3, "store_open", (JSONObject) null);
                eV.Is(fep);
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
                        eV.Is(fep);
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

    public Context Is() {
        WeakReference<Context> weakReference = this.eV;
        return (weakReference == null || weakReference.get() == null) ? uQ.Is() : this.eV.get();
    }

    private void Is(feP fep, Map<String, Object> map) {
        if (fep != null && fep.lv() == 0) {
            map.put("auto_click", Boolean.valueOf(!fep.vZ()));
        }
        if (fep != null && fep.lv() == 0) {
            map.put("dpl_probability_jump", Boolean.valueOf(this.EM >= 11));
        }
        map.put("can_query_install", 1);
    }

    public boolean Is(feP fep, boolean z) {
        IPMiBroadcastReceiver Is2;
        if (fep != null) {
            try {
                DaZ nuj = fep.nuj();
                if (nuj != null && !TextUtils.isEmpty(nuj.VH())) {
                    if (nuj.bTR() && fep.Ucx() != null && !TextUtils.isEmpty(fep.Ucx().Eq()) && (Is2 = IPMiBroadcastReceiver.Is(Is())) != null) {
                        Is2.Is(fep.Ucx().Eq(), fep);
                    }
                    final boolean Is3 = vDE.Is(Is(), nuj.VH(), fep);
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
}
