package com.bytedance.sdk.openadsdk.core;

import android.content.Intent;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.Is.Eq.vDE;
import com.bytedance.sdk.openadsdk.core.model.feP;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class DaZ {
    private static DaZ Is;
    private com.bytedance.sdk.openadsdk.Is.eV.Is EM;
    private Map<Integer, com.bytedance.sdk.openadsdk.core.model.Is> Eq = new ConcurrentHashMap();
    private final Map<String, Is> bTR = new HashMap();
    private vDE eV;
    private com.bytedance.sdk.openadsdk.Is.EM.vDE rJU;
    private int vDE = 0;

    public interface Is {
        void Is();
    }

    private DaZ() {
    }

    public static DaZ Is() {
        if (Is == null) {
            Is = new DaZ();
        }
        return Is;
    }

    public com.bytedance.sdk.openadsdk.Is.EM.vDE EM() {
        return this.rJU;
    }

    public vDE Eq() {
        return this.eV;
    }

    public void eV() {
        this.EM = null;
        this.eV = null;
        this.rJU = null;
    }

    public com.bytedance.sdk.openadsdk.Is.eV.Is vDE() {
        return this.EM;
    }

    private static String EM(feP fep) {
        if (fep == null) {
            return null;
        }
        String EX = fep.EX();
        return TextUtils.isEmpty(EX) ? String.valueOf(fep.hashCode()) : EX;
    }

    public void Eq(int i) {
        this.Eq.remove(Integer.valueOf(i));
    }

    public com.bytedance.sdk.openadsdk.core.model.Is vDE(int i) {
        return this.Eq.remove(Integer.valueOf(i));
    }

    public void Eq(feP fep) {
        String EM2 = EM(fep);
        if (!TextUtils.isEmpty(EM2)) {
            this.bTR.remove(EM2);
        }
    }

    public void vDE(feP fep) {
        Is is;
        if (fep != null) {
            String EM2 = EM(fep);
            if (!TextUtils.isEmpty(EM2) && (is = this.bTR.get(EM2)) != null) {
                is.Is();
            }
        }
    }

    public feP Is(int i) {
        com.bytedance.sdk.openadsdk.core.model.Is remove = this.Eq.remove(Integer.valueOf(i));
        if (remove != null) {
            return remove.Dv();
        }
        return null;
    }

    public int Is(feP fep) {
        com.bytedance.sdk.openadsdk.core.model.Is is = new com.bytedance.sdk.openadsdk.core.model.Is();
        is.vDE(fep);
        return Is(is);
    }

    public void Is(vDE vde) {
        this.eV = vde;
    }

    public void Is(com.bytedance.sdk.openadsdk.Is.eV.Is is) {
        this.EM = is;
    }

    public void Is(com.bytedance.sdk.openadsdk.Is.EM.vDE vde) {
        this.rJU = vde;
    }

    public int Is(com.bytedance.sdk.openadsdk.core.model.Is is) {
        int i = this.vDE + 1;
        this.vDE = i;
        this.Eq.put(Integer.valueOf(i), is);
        return this.vDE;
    }

    public static int Is(Intent intent) {
        if (intent != null) {
            return intent.getIntExtra("meta_index", -1);
        }
        return -1;
    }

    public void Is(feP fep, Is is) {
        if (fep != null && is != null) {
            String EM2 = EM(fep);
            if (!TextUtils.isEmpty(EM2)) {
                this.bTR.put(EM2, is);
            }
        }
    }
}
