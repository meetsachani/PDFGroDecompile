package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.os.Build;
import android.os.LocaleList;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.component.Da.Da;
import com.bytedance.sdk.component.utils.Is;
import com.bytedance.sdk.openadsdk.core.VH.Eq;
import com.bytedance.sdk.openadsdk.utils.jT;
import java.util.Locale;
import org.json.JSONObject;

public class eAq {
    private static boolean EM;
    private static String Eq;
    /* access modifiers changed from: private */
    public static String Is;
    private static String vDE;

    private static Context EM(Context context) {
        return context == null ? uQ.Is() : context;
    }

    public static String Is(Context context) {
        if (!TextUtils.isEmpty(Is)) {
            return Is;
        }
        rJU(context);
        return Is;
    }

    private static void eV(Context context) {
        Context EM2;
        if (!EM && (EM2 = EM(context)) != null) {
            vDE = String.valueOf(Build.TIME);
            Eq = Eq.Is(EM2).vDE("uuid", (String) null);
            EM = true;
        }
    }

    private static void rJU(Context context) {
        Context EM2 = EM(context);
        if (EM2 != null) {
            String vDE2 = Eq.Is(EM2).vDE("abcd", (String) null);
            if (!TextUtils.isEmpty(vDE2)) {
                try {
                    JSONObject jSONObject = new JSONObject(vDE2);
                    int optInt = jSONObject.optInt("cypher", -1);
                    String optString = jSONObject.optString("message");
                    if (optInt == 3) {
                        String Eq2 = Is.Eq(optString);
                        if (!TextUtils.isEmpty(Eq2)) {
                            Is = new JSONObject(Eq2).optString("abcd");
                            Is();
                        }
                    }
                } catch (Throwable unused) {
                }
            }
        }
    }

    public static String vDE(Context context) {
        if (vDE == null && !EM) {
            synchronized (eAq.class) {
                try {
                    if (!EM) {
                        eV(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return vDE;
    }

    public static String Eq(Context context) {
        if (TextUtils.isEmpty(Eq) && !EM) {
            synchronized (eAq.class) {
                try {
                    if (!EM) {
                        eV(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return Eq;
    }

    public static void Is(Context context, String str) {
        if (!TextUtils.isEmpty(str)) {
            if (!str.equals(Is)) {
                Is = str;
            }
            Is();
        }
        if (!TextUtils.isEmpty(Is)) {
            Eq.vDE(Is);
            PLq.Is(Is);
        }
    }

    public static String vDE() {
        String str;
        try {
            Locale locale = LocaleList.getDefault().get(0);
            if (locale != null) {
                str = locale.getLanguage();
            } else {
                str = "";
            }
            if (locale == null || !"zh".equals(str)) {
                return str;
            }
            String locale2 = locale.toString();
            if (locale.toString().length() >= 5) {
                locale2 = locale2.substring(0, 5);
            }
            if (Locale.SIMPLIFIED_CHINESE.toString().equals(locale2)) {
                return "zh";
            }
            return "zh-Hant";
        } catch (Throwable unused) {
            return "";
        }
    }

    public static void Is() {
        if (!TextUtils.isEmpty(Is)) {
            jT.vDE((Da) new Da("update_did") {
                public void run() {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("time", SystemClock.elapsedRealtime());
                        jSONObject.put("abcd", eAq.Is);
                        Eq.Is(uQ.Is()).Is("abcd", Is.Is(jSONObject).toString());
                    } catch (Throwable unused) {
                    }
                }
            });
        }
    }
}
