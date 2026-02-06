package com.bytedance.sdk.component.bTR.vDE;

import android.text.TextUtils;
import com.bytedance.sdk.component.vDE.Is.EM;
import com.bytedance.sdk.component.vDE.Is.PLq;
import com.bytedance.sdk.component.vDE.Is.eAq;
import com.bytedance.sdk.component.vDE.Is.vDE;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public abstract class Eq {
    protected String Da = null;
    protected String EM = null;
    protected PLq Eq;
    protected boolean VH = false;
    protected final Map<String, String> bTR = new HashMap();
    String eV;
    int rJU;

    public Eq(PLq pLq) {
        this.Eq = pLq;
        try {
            Eq(UUID.randomUUID().toString());
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public void EM(Map<String, String> map) {
        if (map != null) {
            for (Map.Entry next : map.entrySet()) {
                this.bTR.put(next.getKey(), next.getValue());
            }
        }
    }

    public void Eq(String str) {
        this.EM = str;
    }

    public void Is(String str) {
        this.eV = str;
    }

    public void vDE(String str) {
        this.Da = str;
    }

    public String Eq() {
        return this.EM;
    }

    public void Is(int i) {
        this.rJU = i;
    }

    public void vDE(String str, String str2) {
        this.bTR.put(str, str2);
    }

    public String EM() {
        return this.Da;
    }

    public void Is(eAq.Is is) {
        if (is != null && this.bTR.size() > 0) {
            for (Map.Entry next : this.bTR.entrySet()) {
                String str = (String) next.getKey();
                if (!TextUtils.isEmpty(str)) {
                    String str2 = (String) next.getValue();
                    if (str2 == null) {
                        str2 = "";
                    }
                    is.vDE(str, str2);
                }
            }
        }
    }

    public void vDE() {
        PLq pLq;
        if (this.EM != null && (pLq = this.Eq) != null) {
            EM Is = pLq.Is();
            synchronized (Is) {
                try {
                    for (vDE next : Is.Eq()) {
                        if (this.EM.equals(next.Is().Is())) {
                            next.Eq();
                        }
                    }
                    for (vDE next2 : Is.EM()) {
                        if (this.EM.equals(next2.Is().Is())) {
                            next2.Eq();
                        }
                    }
                } finally {
                }
            }
        }
    }
}
