package com.bytedance.sdk.component.adexpress.Is.vDE;

import android.text.TextUtils;
import android.util.Pair;
import android.webkit.WebResourceResponse;
import com.bytedance.sdk.component.Da.Da;
import com.bytedance.sdk.component.adexpress.EM.VH;
import com.bytedance.sdk.component.adexpress.Is.Eq.EM;
import com.bytedance.sdk.component.adexpress.Is.Eq.Is;
import com.bytedance.sdk.component.utils.bTR;
import com.bytedance.sdk.component.utils.eV;
import com.ironsource.dc;
import java.io.File;
import java.io.FileInputStream;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

public class vDE {
    static Object Is = new Object();

    public static Is EM() {
        return eV.vDE().rJU();
    }

    public static String Eq() {
        return rJU.Eq();
    }

    public static void Is() {
        eV.vDE();
    }

    private static File bTR(String str) {
        List<Pair<String, String>> vDE;
        Is.vDE eV = EM().eV();
        if (eV == null || (vDE = eV.vDE()) == null || vDE.size() <= 0) {
            return null;
        }
        for (Pair next : vDE) {
            Object obj = next.second;
            if (obj != null && ((String) obj).equals(str)) {
                return new File(eV.Da(), (String) next.first);
            }
        }
        return null;
    }

    public static boolean eV() {
        return eV.vDE().eV();
    }

    @Deprecated
    private static String rJU() {
        Is EM = EM();
        if (EM == null) {
            return null;
        }
        return EM.EM();
    }

    public static void vDE() {
        try {
            Da.EM();
            File Da = eV.Da();
            if (Da != null && Da.exists()) {
                if (Da.getParentFile() != null) {
                    bTR.Eq(Da.getParentFile());
                } else {
                    bTR.Eq(Da);
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static String EM(String str) {
        Is is;
        Is EM = EM();
        if (EM == null) {
            return null;
        }
        if (TextUtils.isEmpty(str)) {
            return rJU();
        }
        Map<String, Is> Is2 = EM.Is();
        if (Is2 == null || Is2.size() <= 0 || (is = Is2.get(str)) == null) {
            return null;
        }
        return is.EM();
    }

    public static com.bytedance.sdk.component.adexpress.Is.Eq.vDE Eq(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        com.bytedance.sdk.component.adexpress.Is.Eq.vDE Is2 = bTR.Is().Is(str);
        if (Is2 != null) {
            Is2.Is(Long.valueOf(System.currentTimeMillis()));
            Is(Is2);
        }
        return Is2;
    }

    public static com.bytedance.sdk.component.adexpress.Is.Eq.vDE Is(String str) {
        return bTR.Is().Is(str);
    }

    private static boolean eV(String str) {
        Is EM;
        List<Is.C0048Is> rJU;
        if (!eV() || (EM = EM()) == null || (rJU = EM.rJU()) == null) {
            return false;
        }
        for (Is.C0048Is next : rJU) {
            if (next != null && TextUtils.equals(str, next.Is())) {
                return true;
            }
        }
        return false;
    }

    public static void Is(EM em) {
        bTR.Is().Is(em, em.rJU);
    }

    private static File rJU(String str) {
        if (!eV()) {
            return null;
        }
        for (Is.C0048Is next : EM().rJU()) {
            if (next.Is() != null && next.Is().equals(str)) {
                File file = new File(eV.Da(), eV.Is(next.Is()));
                String Is2 = eV.Is(file);
                if (next.vDE() == null || !next.vDE().equals(Is2)) {
                    return null;
                }
                return file;
            }
        }
        return null;
    }

    private static void Is(final com.bytedance.sdk.component.adexpress.Is.Eq.vDE vde) {
        com.bytedance.sdk.component.adexpress.EM.EM.Is(new Da("updateTmplTime") {
            public void run() {
                synchronized (vDE.Is) {
                    rJU.Is().Is(vde, true);
                }
            }
        }, 10);
    }

    public static Is Is(String str, VH.Is is, String str2, String str3) {
        File file;
        Is is2 = new Is();
        if (!TextUtils.isEmpty(str3)) {
            file = vDE(str3, str);
            if (file != null) {
                is2.Is(1);
            }
        } else {
            file = null;
        }
        if (file == null && (file = bTR(str)) != null) {
            is2.Is(3);
        }
        if (file == null && (file = rJU(str)) != null) {
            is2.Is(2);
        }
        if (!TextUtils.isEmpty(str3)) {
            if (!Is(str, str3)) {
                is2.Is(4);
            }
        } else if (!eV(str)) {
            is2.Is(6);
        }
        is2.vDE();
        if (file != null) {
            try {
                is2.Is(new WebResourceResponse(is.Is(), dc.N, new FileInputStream(file)));
            } catch (Throwable unused) {
            }
        }
        return is2;
    }

    public static boolean Eq(JSONObject jSONObject) {
        Object opt;
        if (jSONObject == null) {
            return false;
        }
        try {
            JSONArray optJSONArray = jSONObject.optJSONArray("creatives");
            if (optJSONArray != null) {
                if (optJSONArray.length() > 0) {
                    for (int i = 0; i < optJSONArray.length(); i++) {
                        JSONObject optJSONObject = optJSONArray.optJSONObject(i);
                        if (optJSONObject == null || (opt = optJSONObject.opt("template_Plugin")) == null || TextUtils.isEmpty(opt.toString())) {
                            return false;
                        }
                    }
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public static Set<String> vDE(String str) {
        return bTR.Is().vDE(str);
    }

    private static File vDE(String str, String str2) {
        Is is;
        Is EM = EM();
        if (EM == null || !eV()) {
            return null;
        }
        Map<String, Is> Is2 = EM.Is();
        if (Is2.size() == 0 || (is = Is2.get(str)) == null) {
            return null;
        }
        for (Is.C0048Is next : is.rJU()) {
            if (next.Is() != null && next.Is().equals(str2)) {
                File file = new File(eV.Da(), eV.Is(next.Is()));
                String Is3 = eV.Is(file);
                if (next.vDE() == null || !next.vDE().equals(Is3)) {
                    return null;
                }
                return file;
            }
        }
        return null;
    }

    public static boolean vDE(JSONObject jSONObject) {
        Object opt;
        if (jSONObject == null || (opt = jSONObject.opt("xTemplate")) == null || TextUtils.isEmpty(opt.toString())) {
            return false;
        }
        return true;
    }

    private static boolean Is(String str, String str2) {
        Is EM;
        Is is;
        if (!eV() || (EM = EM()) == null) {
            return false;
        }
        Map<String, Is> Is2 = EM.Is();
        if (Is2.size() == 0 || (is = Is2.get(str2)) == null) {
            return false;
        }
        for (Is.C0048Is next : is.rJU()) {
            if (next != null && TextUtils.equals(str, next.Is())) {
                return true;
            }
        }
        return false;
    }

    public static boolean Is(JSONObject jSONObject) {
        Object opt;
        if (jSONObject == null || (opt = jSONObject.opt("template_Plugin")) == null || TextUtils.isEmpty(opt.toString())) {
            return false;
        }
        return true;
    }
}
