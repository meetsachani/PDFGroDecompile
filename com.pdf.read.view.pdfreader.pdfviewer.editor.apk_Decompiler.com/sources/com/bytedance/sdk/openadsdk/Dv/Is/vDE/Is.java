package com.bytedance.sdk.openadsdk.Dv.Is.vDE;

import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.component.Da.Da;
import com.bytedance.sdk.openadsdk.core.settings.vZ;
import com.bytedance.sdk.openadsdk.multipro.EM.EM;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.jT;
import com.ironsource.ne;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class Is {
    private static volatile Is eV;
    private String EM = "";
    private int Eq = 0;
    private Boolean Is = null;
    private AtomicLong vDE = new AtomicLong(0);

    private Is() {
    }

    public static Is Is() {
        if (eV == null) {
            synchronized (Is.class) {
                try {
                    if (eV == null) {
                        Is is = new Is();
                        eV = is;
                        is.Eq();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return eV;
    }

    public boolean Eq() {
        Boolean bool = this.Is;
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean z = false;
        int Is2 = EM.Is("pag_allow", ne.T0, 0);
        if (Is2 == 0) {
            z = vZ.eC().hi(ne.T0);
        } else if (Is2 == 2) {
            z = true;
        }
        Boolean valueOf = Boolean.valueOf(z);
        this.Is = valueOf;
        return valueOf.booleanValue();
    }

    public String vDE() {
        if (Eq()) {
            return this.EM;
        }
        return "";
    }

    public void vDE(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                this.Is = null;
                EM.Is("pag_allows", ne.T0, (Integer) 0);
                return;
            }
            JSONArray jSONArray = new JSONArray(str);
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                if (jSONArray.getString(i).equals(ne.T0)) {
                    EM.Is("pag_allows", ne.T0, (Integer) 2);
                    this.Is = Boolean.TRUE;
                    return;
                }
            }
            this.Is = Boolean.FALSE;
            EM.Is("pag_allows", ne.T0, (Integer) 1);
        } catch (Throwable unused) {
        }
    }

    public void Is(String str) {
        this.EM = str;
    }

    public void Is(boolean z) {
        if (this.Eq != 1 && TextUtils.isEmpty(vDE())) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (z || this.vDE.get() <= elapsedRealtime) {
                this.vDE.set(elapsedRealtime + 300000);
                jT.Is((Da) new DeviceUtils.Eq());
            }
        }
    }

    public void Is(int i) {
        this.Eq = i;
    }

    public void Is(JSONObject jSONObject) {
        if (Eq() && jSONObject != null) {
            try {
                jSONObject.put(ne.T0, this.EM);
            } catch (JSONException unused) {
            }
        }
    }
}
