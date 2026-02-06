package com.bytedance.sdk.openadsdk.core;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.google.firebase.sessions.settings.RemoteSettings;
import java.util.concurrent.ConcurrentHashMap;

public class Xfp {
    public static ConcurrentHashMap<Integer, Xfp> Is = new ConcurrentHashMap<>();
    private int EM;
    private String Eq = "";
    private int eV;
    private String rJU;
    private String vDE = "";

    private void rJU() {
        this.vDE = "";
        this.Eq = "";
        this.EM = 0;
        this.eV = 0;
    }

    public int EM() {
        return this.EM;
    }

    public String Eq() {
        return this.Eq;
    }

    public String Is() {
        return this.rJU;
    }

    public int eV() {
        return this.eV;
    }

    public String vDE() {
        return this.vDE;
    }

    public static void Eq(int i) {
        Xfp xfp;
        if (i != 0) {
            if (Is == null) {
                Is = new ConcurrentHashMap<>();
            }
            if (Is.containsKey(Integer.valueOf(i)) && (xfp = Is.get(Integer.valueOf(i))) != null) {
                xfp.vDE(1);
            }
        }
    }

    public void Is(int i) {
        this.EM = i;
    }

    public void vDE(int i) {
        this.eV = i;
    }

    public static void vDE(feP fep) {
        if (fep != null && !TextUtils.isEmpty(fep.TO())) {
            int aqf = fep.aqf();
            Integer valueOf = Integer.valueOf(aqf);
            if (aqf != 0) {
                if (Is == null) {
                    Is = new ConcurrentHashMap<>();
                }
                Xfp xfp = Is.containsKey(valueOf) ? Is.get(valueOf) : null;
                if (xfp == null) {
                    xfp = new Xfp();
                }
                String EX = fep.EX();
                if (TextUtils.isEmpty(EX) || !EX.equals(xfp.Is())) {
                    xfp.rJU();
                    xfp.Is(fep);
                    Is.put(valueOf, xfp);
                }
            }
        }
    }

    public void Is(feP fep) {
        if (fep != null) {
            String EX = fep.EX();
            if (!TextUtils.isEmpty(EX)) {
                this.rJU = EX;
            }
            String iM = fep.iM();
            if (TextUtils.isEmpty(iM) && fep.sZy()) {
                iM = fep.LCB().VH();
            }
            if (!TextUtils.isEmpty(iM)) {
                String[] split = iM.split(RemoteSettings.FORWARD_SLASH_STRING);
                if (split.length >= 3) {
                    this.vDE = split[2];
                }
            }
            if (fep.Ucx() != null && !TextUtils.isEmpty(fep.Ucx().Eq())) {
                this.Eq = fep.Ucx().Eq();
            }
        }
    }

    public static void Eq(feP fep) {
        Xfp xfp;
        if (fep != null) {
            int aqf = fep.aqf();
            Integer valueOf = Integer.valueOf(aqf);
            if (aqf != 0) {
                if (Is == null) {
                    Is = new ConcurrentHashMap<>();
                }
                if (Is.containsKey(valueOf) && (xfp = Is.get(valueOf)) != null) {
                    xfp.Is(1);
                }
            }
        }
    }
}
