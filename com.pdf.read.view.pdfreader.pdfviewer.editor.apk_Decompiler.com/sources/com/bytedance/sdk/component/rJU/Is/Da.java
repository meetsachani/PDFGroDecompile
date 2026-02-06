package com.bytedance.sdk.component.rJU.Is;

import android.content.Context;
import com.bytedance.sdk.component.rJU.Is.Is.eV;
import com.bytedance.sdk.component.rJU.Is.eV.Is;
import com.bytedance.sdk.component.rJU.Is.eV.vDE;
import com.bytedance.sdk.component.rJU.Is.vDE.EM;
import com.bytedance.sdk.component.rJU.Is.vDE.Eq;
import com.vungle.ads.internal.signals.SignalManager;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

public class Da {
    private static volatile Is nO;
    private static Da vZ;
    private final AtomicBoolean Bm = new AtomicBoolean(false);
    private volatile boolean Da;
    private volatile com.bytedance.sdk.component.rJU.Is.EM.vDE.Is EM;
    private volatile com.bytedance.sdk.component.rJU.Is.EM.vDE.Is Eq;
    private volatile Context Is;
    private volatile Eq PLq;
    private volatile eV VH;
    private volatile eV bTR;
    private volatile Map<Integer, Eq> eAq;
    private volatile com.bytedance.sdk.component.rJU.Is.EM.vDE.Is eV;
    private volatile com.bytedance.sdk.component.rJU.Is.EM.vDE.Is rJU;
    private long sWS;
    private volatile com.bytedance.sdk.component.rJU.Is.EM.vDE.Is vDE;

    private Da() {
    }

    public static synchronized Da bTR() {
        Da da;
        synchronized (Da.class) {
            try {
                if (vZ == null) {
                    vZ = new Da();
                }
                da = vZ;
            } catch (Throwable th) {
                throw th;
            }
        }
        return da;
    }

    public static Is eV() {
        if (nO == null) {
            synchronized (Da.class) {
                try {
                    if (nO == null) {
                        nO = new vDE();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return nO;
    }

    public com.bytedance.sdk.component.rJU.Is.EM.vDE.Is Bm() {
        return this.EM;
    }

    public Eq Da() {
        return this.PLq;
    }

    public eV EM() {
        return this.bTR;
    }

    public Map<Integer, Eq> Eq() {
        return this.eAq;
    }

    public boolean Is() {
        return this.Bm.get();
    }

    public void PLq() {
        EM.Is.Eq();
    }

    public void VH() {
        EM.Is.vDE();
    }

    public eV YWK() {
        return this.VH;
    }

    public com.bytedance.sdk.component.rJU.Is.EM.vDE.Is eAq() {
        return this.vDE;
    }

    public com.bytedance.sdk.component.rJU.Is.EM.vDE.Is nO() {
        return this.rJU;
    }

    public Context rJU() {
        return this.Is;
    }

    public com.bytedance.sdk.component.rJU.Is.EM.vDE.Is sWS() {
        return this.eV;
    }

    public long uQ() {
        return this.sWS * SignalManager.TWENTY_FOUR_HOURS_MILLIS;
    }

    public boolean vDE() {
        return this.Da;
    }

    public com.bytedance.sdk.component.rJU.Is.EM.vDE.Is vZ() {
        return this.Eq;
    }

    public void EM(com.bytedance.sdk.component.rJU.Is.EM.vDE.Is is) {
        this.EM = is;
    }

    public void Eq(com.bytedance.sdk.component.rJU.Is.EM.vDE.Is is) {
        this.Eq = is;
    }

    public void Is(boolean z) {
        this.Bm.set(z);
    }

    public void vDE(boolean z) {
        this.Da = z;
    }

    public void Is(eV eVVar) {
        this.bTR = eVVar;
    }

    public void vDE(com.bytedance.sdk.component.rJU.Is.EM.vDE.Is is) {
        this.vDE = is;
    }

    public void Is(Context context) {
        this.Is = context;
    }

    public void Is(Eq eq) {
        this.PLq = eq;
    }

    public void Is(com.bytedance.sdk.component.rJU.Is.EM.vDE.Is is) {
        this.rJU = is;
    }

    public void Is(com.bytedance.sdk.component.rJU.Is.EM.Is is) {
        if (is != null) {
            is.Is(System.currentTimeMillis());
            EM.Is.Is(is, (int) is.EM());
        }
    }

    public void eV(com.bytedance.sdk.component.rJU.Is.EM.vDE.Is is) {
        this.eV = is;
    }

    public void Is(String str, boolean z) {
        com.bytedance.sdk.component.rJU.Is.rJU.Is.Is().Is(str, z);
    }

    public void Is(String str, List<String> list, boolean z, Map<String, String> map, int i, String str2) {
        com.bytedance.sdk.component.rJU.Is.rJU.Is.Is().Is(str, list, z, map, i, str2);
    }

    public void Is(eV eVVar) {
        this.VH = eVVar;
    }

    public void Is(long j) {
        this.sWS = j;
    }
}
