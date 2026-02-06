package com.bytedance.adsdk.ugeno.core.vDE;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.bytedance.adsdk.ugeno.Eq.vDE;
import com.bytedance.adsdk.ugeno.bTR.VH;
import com.bytedance.adsdk.ugeno.core.sWS;
import com.bytedance.adsdk.ugeno.core.vZ;
import com.bytedance.adsdk.ugeno.vDE.Eq;
import org.json.JSONObject;

public class rJU implements VH.Is {
    private Context EM;
    private sWS Eq;
    private boolean Is;
    private Handler bTR = new VH(Looper.getMainLooper(), this);
    private vZ eV;
    private Eq rJU;
    private int vDE;

    public rJU(Context context, vZ vZVar, Eq eq) {
        this.EM = context;
        this.eV = vZVar;
        this.rJU = eq;
    }

    public void Is(sWS sws) {
        this.Eq = sws;
    }

    public void Is() {
        vZ vZVar = this.eV;
        if (vZVar != null) {
            JSONObject Eq2 = vZVar.Eq();
            try {
                this.vDE = Integer.parseInt(vDE.Is(Eq2.optString("interval", "8000"), this.rJU.eAq()));
                this.Is = Eq2.optBoolean("repeat");
                this.bTR.sendEmptyMessageDelayed(1001, (long) this.vDE);
            } catch (NumberFormatException unused) {
            }
        }
    }

    public void Is(Message message) {
        if (message.what == 1001) {
            sWS sws = this.Eq;
            if (sws != null) {
                vZ vZVar = this.eV;
                Eq eq = this.rJU;
                sws.Is(vZVar, (sWS.vDE) eq, (sWS.Is) eq);
            }
            if (this.Is) {
                this.bTR.sendEmptyMessageDelayed(1001, (long) this.vDE);
            } else {
                this.bTR.removeMessages(1001);
            }
        }
    }
}
