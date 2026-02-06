package com.bytedance.adsdk.ugeno.EM.EM;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.EM.PLq;
import com.bytedance.adsdk.ugeno.EM.bTR;
import com.bytedance.adsdk.ugeno.EM.nO;
import com.bytedance.adsdk.ugeno.EM.rJU;
import java.util.Map;
import org.json.JSONObject;

public abstract class Eq {
    protected String Da;
    protected rJU.Is EM;
    protected rJU Eq;
    protected PLq Is;
    protected String VH;
    protected String bTR;
    protected Map<String, String> eV;
    protected Context nO;
    protected String rJU;
    protected com.bytedance.adsdk.ugeno.vDE.Eq vDE;

    public static class Is {
        public static Eq Is(Context context, com.bytedance.adsdk.ugeno.vDE.Eq eq, JSONObject jSONObject, JSONObject jSONObject2) {
            rJU Is;
            rJU.Is Is2;
            if (eq == null || jSONObject == null || (Is = rJU.Is(jSONObject, jSONObject2)) == null || (Is2 = Is.Is()) == null) {
                return null;
            }
            String Is3 = Is2.Is();
            if (TextUtils.equals(Is3, "custom")) {
                EM em = new EM(context);
                em.Is(eq);
                em.Is(Is);
                em.Eq();
                return em;
            }
            bTR Is4 = (TextUtils.isEmpty(Is3) || TextUtils.equals(Is3, "global")) ? nO.Is(Is2.vDE()) : nO.Is(Is2.eV());
            if (Is4 == null) {
                return null;
            }
            Eq Is5 = Is4.Is(context);
            Is5.Is(eq);
            Is5.Is(Is);
            Is5.Eq();
            return Is5;
        }
    }

    public Eq(Context context) {
        this.nO = context;
    }

    public String EM() {
        return this.rJU;
    }

    public void Eq() {
        this.EM = this.Eq.Is();
        rJU rju = this.Eq;
        if (rju != null) {
            rJU.Is Is2 = rju.Is();
            this.EM = Is2;
            if (Is2 != null) {
                this.eV = Is2.Eq();
                this.rJU = this.EM.vDE();
                this.bTR = this.EM.Is();
                this.Da = this.EM.EM();
                this.VH = this.EM.eV();
            }
        }
    }

    public void Is(com.bytedance.adsdk.ugeno.vDE.Eq eq) {
        this.vDE = eq;
    }

    public abstract boolean Is(Object... objArr);

    public String eV() {
        return this.Da;
    }

    public void Is(rJU rju) {
        this.Eq = rju;
    }

    public void Is(PLq pLq) {
        this.Is = pLq;
    }
}
