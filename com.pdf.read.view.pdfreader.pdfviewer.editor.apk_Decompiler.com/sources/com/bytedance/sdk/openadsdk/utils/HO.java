package com.bytedance.sdk.openadsdk.utils;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.ID;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.EM.Eq;
import com.bytedance.sdk.openadsdk.EM.eAq;
import com.bytedance.sdk.openadsdk.activity.TTBaseActivity;
import com.bytedance.sdk.openadsdk.core.act.AdActAction;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.sWS;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.sWS.Is.vDE;
import java.util.HashMap;
import java.util.Map;
import oOOO0O0O.o000oOoO.C1656OooO0o;
import oOOO0O0O.o000oOoO.C1658OooO0oO;
import oOOO0O0O.o000oOoO.C1662OooOO0o;
import oOOO0O0O.o00oO0o.C3038OoooO;

public class HO {
    /* access modifiers changed from: private */
    public static vDE vDE(String str, int i, feP fep) {
        vDE vde = new vDE();
        vde.Is(str);
        vde.Is(fep);
        vde.vDE(sp.Is(fep));
        vde.Is(i);
        vde.Is(false);
        vde.vDE(fep.tm());
        return vde;
    }

    public static boolean Is(Context context, String str, feP fep, String str2) {
        if (!(context instanceof Activity)) {
            Activity vDE = sWS.Is().eV().vDE();
            if (vDE != null && Is(vDE)) {
                context = vDE;
            }
        } else if (!Is((Activity) context)) {
            context = null;
        }
        if (context == null) {
            context = uQ.Is();
        }
        if (context == null) {
            return false;
        }
        String Is = sp.Is(fep);
        if (!ID.Is(str)) {
            Eq.Is(vDE(str2, 5, fep));
            return false;
        }
        final String vDE2 = feP.vDE(context, fep);
        if (TextUtils.isEmpty(vDE2)) {
            return vDE(context, str, fep, str2, Is);
        }
        try {
            final C1656OooO0o oooO0o = new C1656OooO0o();
            oooO0o.OooO(false);
            oooO0o.OooO0o(2);
            final Context context2 = context;
            final String str3 = str;
            final String str4 = str2;
            final feP fep2 = fep;
            final String str5 = Is;
            new AdActAction(context, fep, str2, str).Is((AdActAction.BindCustomTabsServiceCallback) new AdActAction.BindCustomTabsServiceCallback() {
                public void onBindFail(int i, String str) {
                    vDE Is2 = HO.vDE(str4, i, fep2);
                    Is2.Eq(str);
                    Eq.Is(Is2);
                    boolean unused = HO.vDE(context2, str3, fep2, str4, str5);
                }

                public void onBindSuccess(C1662OooOO0o oooOO0o) {
                    if (oooOO0o != null) {
                        try {
                            oooO0o.OooO0o0(oooOO0o);
                        } catch (Throwable th) {
                            String message = th.getMessage();
                            ySz.Eq("OpenUtils", message);
                            vDE Is2 = HO.vDE(str4, 13, fep2);
                            Is2.Eq(message);
                            Eq.Is(Is2);
                            boolean unused = HO.vDE(context2, str3, fep2, str4, str5);
                            return;
                        }
                    }
                    C1658OooO0oO HISPj7KHQ7 = oooO0o.HISPj7KHQ7();
                    if (!(context2 instanceof Activity)) {
                        HISPj7KHQ7.HISPj7KHQ7.addFlags(268435456);
                    }
                    com.bytedance.sdk.openadsdk.core.act.Eq.Is(context2, vDE2, HISPj7KHQ7, Uri.parse(str3));
                    Context context = context2;
                    if (context instanceof TTBaseActivity) {
                        ((TTBaseActivity) context).Eq(true);
                    }
                    vDE Is3 = HO.vDE(str4, 100, fep2);
                    Is3.Is(true);
                    Is3.vDE(8);
                    Eq.Is(Is3);
                }
            });
            return true;
        } catch (Throwable th) {
            String message = th.getMessage();
            ySz.Eq("OpenUtils", message);
            vDE vDE3 = vDE(str2, 12, fep);
            vDE3.Eq(message);
            Eq.Is(vDE3);
            return vDE(context, str, fep, str2, Is);
        }
    }

    /* access modifiers changed from: private */
    public static boolean vDE(Context context, String str, feP fep, String str2, String str3) {
        Intent intent = new Intent("android.intent.action.VIEW");
        try {
            intent.setData(Uri.parse(str));
            if (!(context instanceof Activity)) {
                intent.addFlags(268435456);
            }
            try {
                context.startActivity(intent);
                vDE vDE = vDE(str2, 100, fep);
                vDE.Is(true);
                vDE.vDE(2);
                Eq.Is(vDE);
                return true;
            } catch (Throwable th) {
                String message = th.getMessage();
                vDE vDE2 = vDE(str2, 7, fep);
                vDE2.Eq(message);
                vDE2.vDE(2);
                Eq.Is(vDE2);
                return false;
            }
        } catch (Throwable th2) {
            String message2 = th2.getMessage();
            vDE vDE3 = vDE(str2, 6, fep);
            vDE3.Eq(message2);
            vDE3.vDE(2);
            Eq.Is(vDE3);
            return false;
        }
    }

    public static boolean Is(String str) {
        return !TextUtils.isEmpty(str);
    }

    public static boolean Is(Activity activity) {
        if (activity != null && !activity.isDestroyed() && !activity.isFinishing()) {
            return true;
        }
        return false;
    }

    public static boolean vDE(Context context, String str, feP fep, String str2) {
        if (!(context instanceof Activity)) {
            Activity vDE = sWS.Is().eV().vDE();
            if (vDE != null && Is(vDE)) {
                context = vDE;
            }
        } else if (!Is((Activity) context)) {
            context = null;
        }
        if (context == null) {
            context = uQ.Is();
        }
        Context context2 = context;
        if (context2 == null || !Is(str)) {
            return false;
        }
        Uri parse = Uri.parse(str);
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(parse);
        HashMap OooO0oo = C3038OoooO.OooO0oo("deeplink_url", str);
        OooO0oo.put("jsb_deeplink", 1);
        if (com.bytedance.sdk.openadsdk.Dv.Is.Is.Eq.Is()) {
            return com.bytedance.sdk.openadsdk.Dv.Is.Is.Eq.Is(context2, str, fep, sp.vDE(fep), OooO0oo, true);
        }
        try {
            if (!(context2 instanceof Activity)) {
                intent.addFlags(268435456);
            }
            Eq.Is(fep, str2, "open_url_app", (Map<String, Object>) OooO0oo);
            context2.startActivity(intent);
            eAq.Is().Is((Map<String, Object>) OooO0oo).Is(fep, str2);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }
}
