package com.bytedance.sdk.openadsdk.EM.Is;

import android.content.Context;
import android.os.HandlerThread;
import com.bytedance.sdk.component.rJU.Is.bTR;
import com.bytedance.sdk.component.rJU.Is.eV;
import com.bytedance.sdk.component.rJU.Is.eV.Eq;
import com.bytedance.sdk.component.rJU.Is.rJU;
import com.bytedance.sdk.component.rJU.Is.rJU.EM;
import com.bytedance.sdk.component.utils.Da;
import com.bytedance.sdk.component.utils.ID;
import com.bytedance.sdk.openadsdk.core.eAq;
import com.bytedance.sdk.openadsdk.core.settings.vZ;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.feP.Is;
import com.bytedance.sdk.openadsdk.multipro.aidl.BinderPoolService;
import com.bytedance.sdk.openadsdk.sWS.vDE;
import com.bytedance.sdk.openadsdk.utils.jT;
import com.bytedance.sdk.openadsdk.utils.sp;
import com.inmobi.commons.core.configs.CrashConfig;
import com.ironsource.mediationsdk.metadata.a;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

public class PLq implements eV {
    private final String Is = "[7304]";

    public boolean Bm() {
        return BinderPoolService.Is;
    }

    public boolean Da() {
        return true;
    }

    public Executor EM() {
        return jT.EM();
    }

    public boolean Eq() {
        return true;
    }

    public int ID() {
        return Is.Is("batch_log_config", "once_max", 10);
    }

    public com.bytedance.sdk.component.rJU.Is.EM.Is Is(JSONObject jSONObject) {
        return null;
    }

    public rJU PLq() {
        rJU Is2;
        synchronized (this) {
            Is2 = com.bytedance.sdk.openadsdk.multipro.Is.Is.Is(uQ.Is());
        }
        return Is2;
    }

    public String VH() {
        return sp.EM();
    }

    public boolean YWK() {
        return Is.Is("batch_log_config", a.j, 0) == 1;
    }

    public boolean bTR() {
        return false;
    }

    public bTR eAq() {
        return null;
    }

    public Executor eV() {
        return jT.Da();
    }

    public Eq nO() {
        return new bTR();
    }

    public int rJU() {
        return 1;
    }

    public long sWS() {
        long Is2 = (long) Is.Is("log_queue_timeout", 40000);
        if (Is2 < CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL || Is2 > 120000) {
            return 40000;
        }
        return Is2;
    }

    public boolean uQ() {
        return Is.Is("batch_log_config", "log_list_reuse", 0) == 1;
    }

    public boolean vDE() {
        return false;
    }

    public void vZ() {
        Is.Is(Is.rJU);
    }

    public int Eq(String str) {
        Bm sY = vZ.eC().sY();
        if (sY == null) {
            return 3;
        }
        return sY.Is(str);
    }

    public boolean Is() {
        return false;
    }

    public String vDE(String str) {
        return com.bytedance.sdk.component.EM.Is.Is(str, com.bytedance.sdk.openadsdk.core.Is.Is());
    }

    public boolean Is(Context context) {
        return ID.Is(context);
    }

    public String Is(String str) {
        return com.bytedance.sdk.component.EM.Is.vDE(str, com.bytedance.sdk.openadsdk.core.Is.Is());
    }

    public void Is(boolean z, int i, long j, EM em) {
        Runnable Is2;
        if (em != null) {
            Is.Is(Is.Eq, z, i, j);
            if (z) {
                com.bytedance.sdk.openadsdk.sWS.Eq.Is("track_link_result", false, (vDE) new vZ(true, em));
                return;
            }
            Bm sY = vZ.eC().sY();
            if (sY == null || em.EM() >= sY.Is(em.rJU())) {
                com.bytedance.sdk.openadsdk.sWS.Eq.Is("track_link_result", false, (vDE) new vZ(false, em));
            } else if (sY.Is() && (Is2 = em.Is(eAq.Is(uQ.Is()), (Map<String, String>) null)) != null) {
                jT.Is().schedule(Is2, (long) sY.vDE(em.rJU()), TimeUnit.SECONDS);
            }
        }
    }

    public void Is(boolean z) {
        Is.Is(Is.rJU, z);
    }

    public HandlerThread Is(String str, int i) {
        return Da.Is(str, i);
    }
}
