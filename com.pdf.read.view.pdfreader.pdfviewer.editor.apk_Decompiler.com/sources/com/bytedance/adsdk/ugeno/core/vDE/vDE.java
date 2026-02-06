package com.bytedance.adsdk.ugeno.core.vDE;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.bTR.VH;
import com.bytedance.adsdk.ugeno.core.Is;
import com.bytedance.adsdk.ugeno.core.nO;
import com.bytedance.adsdk.ugeno.core.sWS;
import com.bytedance.adsdk.ugeno.core.vZ;
import com.bytedance.adsdk.ugeno.vDE.Eq;
import org.json.JSONObject;

public class vDE implements VH.Is {
    private vZ EM;
    private Context Eq;
    private int Is;
    private Eq eV;
    private Handler rJU = new VH(Looper.getMainLooper(), this);
    private sWS vDE;

    public vDE(Context context, vZ vZVar, Eq eq) {
        this.Eq = context;
        this.EM = vZVar;
        this.eV = eq;
    }

    public void Is(sWS sws) {
        this.vDE = sws;
    }

    public void Is() {
        vZ vZVar = this.EM;
        if (vZVar != null) {
            try {
                int parseInt = Integer.parseInt(com.bytedance.adsdk.ugeno.Eq.vDE.Is(vZVar.Eq().optString("delay"), this.eV.eAq()));
                this.Is = parseInt;
                this.rJU.sendEmptyMessageDelayed(1001, (long) parseInt);
            } catch (NumberFormatException unused) {
            }
        }
    }

    public void Is(Message message) {
        if (message.what == 1001) {
            JSONObject Eq2 = this.EM.Eq();
            if (TextUtils.equals(Eq2.optString("type"), "onAnimation")) {
                String optString = Eq2.optString("nodeId");
                Eq eq = this.eV;
                Eq EM2 = eq.vDE(eq).EM(optString);
                new nO(EM2.PLq(), Is.Is(Eq2.optJSONObject("animatorSet"), EM2)).Is();
            } else {
                sWS sws = this.vDE;
                if (sws != null) {
                    vZ vZVar = this.EM;
                    Eq eq2 = this.eV;
                    sws.Is(vZVar, (sWS.vDE) eq2, (sWS.Is) eq2);
                }
            }
            this.rJU.removeMessages(1001);
        }
    }
}
