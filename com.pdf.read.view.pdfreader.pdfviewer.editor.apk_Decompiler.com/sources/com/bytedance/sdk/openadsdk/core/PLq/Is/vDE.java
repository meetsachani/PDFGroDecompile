package com.bytedance.sdk.openadsdk.core.PLq.Is;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.core.PLq.vDE.Eq;
import com.bytedance.sdk.openadsdk.utils.Ayh;
import java.util.List;
import org.json.JSONObject;

public abstract class vDE {
    protected double EM = 0.0d;
    protected int Eq = 0;
    public int Is;
    public int eV;
    public Is rJU;
    protected final Context vDE;

    public static class Is {
        public boolean Eq;
        public int Is;
        public int vDE;
    }

    public vDE(Context context, int i, int i2) {
        if (i2 > 0 && i > 0) {
            this.EM = ((double) i) / ((double) i2);
        }
        float bTR = Ayh.bTR(context);
        if (bTR != 0.0f && i > 0) {
            this.Eq = (int) (((float) i) / bTR);
        }
        this.vDE = context.getApplicationContext();
    }

    public abstract com.bytedance.sdk.openadsdk.core.PLq.Is Is(String str, List<Eq> list);

    public void Is(Exception exc, int i) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("exception", exc.getMessage());
            jSONObject.put("error_code", i);
            com.bytedance.sdk.openadsdk.sWS.Eq.Is().Is("load_vast", jSONObject);
        } catch (Exception unused) {
        }
    }

    public String vDE(String str, List<Eq> list) {
        String str2;
        int i = this.Is;
        if (i >= 5) {
            return null;
        }
        this.Is = i + 1;
        if (str == null) {
            return null;
        }
        try {
            com.bytedance.sdk.component.bTR.vDE.vDE Eq2 = com.bytedance.sdk.openadsdk.ID.vDE.Is().vDE().Eq();
            Eq2.vDE(str);
            com.bytedance.sdk.component.bTR.vDE Is2 = Eq2.Is();
            str2 = Is2.EM();
            try {
                Is2.Is();
            } catch (Exception e) {
                e = e;
            }
        } catch (Exception e2) {
            e = e2;
            str2 = null;
            Is(e, 0);
            if (!list.isEmpty()) {
                Eq.vDE(list, Is.WRAPPER_TIMEOUT, -1, (String) null);
            }
            return str2;
        }
        return str2;
    }

    public boolean Is(@Nullable String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        try {
            if (Integer.parseInt(str) < 2) {
                return true;
            }
            return false;
        } catch (NumberFormatException unused) {
            return true;
        }
    }
}
