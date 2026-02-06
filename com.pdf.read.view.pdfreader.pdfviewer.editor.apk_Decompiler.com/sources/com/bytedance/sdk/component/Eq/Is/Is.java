package com.bytedance.sdk.component.Eq.Is;

import android.os.SystemClock;
import oOOO0O0O.OoooOoo.C0810OooO0o;

public class Is {
    long Da;
    long EM;
    long Eq;
    long Is = SystemClock.elapsedRealtime();
    long bTR;
    long eV;
    long rJU;
    long vDE;

    public long Bm() {
        return this.vDE;
    }

    public long Da() {
        return this.EM;
    }

    public long EM() {
        return this.Is;
    }

    public void Eq() {
        this.eV = SystemClock.elapsedRealtime();
    }

    public void Is() {
        this.Eq = SystemClock.elapsedRealtime();
    }

    public void PLq() {
        this.bTR = SystemClock.elapsedRealtime();
    }

    public long VH() {
        return this.eV;
    }

    public long bTR() {
        return this.Eq;
    }

    public long eAq() {
        return this.Da;
    }

    public void eV() {
        this.rJU = SystemClock.elapsedRealtime();
    }

    public long nO() {
        return this.bTR;
    }

    public long rJU() {
        return this.rJU;
    }

    public void sWS() {
        this.vDE = SystemClock.elapsedRealtime();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("RequestHttpTime{requestBuildTs=");
        sb.append(this.Is);
        sb.append(", asyncCallExecTs=");
        sb.append(this.vDE);
        sb.append(", requestStartExecTs=");
        sb.append(this.Eq);
        sb.append(", requestConnectStartTs=");
        sb.append(this.EM);
        sb.append(", requestConnectFinishTs=");
        sb.append(this.eV);
        sb.append(", reqCallServerStartTs=");
        sb.append(this.bTR);
        sb.append(", reqCallServerFinishTs=");
        return C0810OooO0o.OooO(sb, this.Da, '}');
    }

    public void vDE() {
        this.EM = SystemClock.elapsedRealtime();
    }

    public void vZ() {
        this.Da = SystemClock.elapsedRealtime();
    }
}
