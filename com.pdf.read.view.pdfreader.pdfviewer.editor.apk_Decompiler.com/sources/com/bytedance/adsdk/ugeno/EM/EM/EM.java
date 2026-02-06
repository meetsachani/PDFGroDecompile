package com.bytedance.adsdk.ugeno.EM.EM;

import android.content.Context;
import android.util.Log;
import com.bytedance.adsdk.ugeno.EM.Is.Eq;
import com.bytedance.adsdk.ugeno.EM.Is.Is;
import com.bytedance.adsdk.ugeno.EM.Is.vDE;

public class EM extends Eq implements com.bytedance.adsdk.ugeno.EM.Is.EM {
    private Eq PLq;

    public EM(Context context) {
        super(context);
    }

    public boolean Is(Object... objArr) {
        Is Vf = this.vDE.Vf();
        if (Vf == null) {
            return false;
        }
        Eq Is = Vf.Is(this.rJU);
        this.PLq = Is;
        if (Is != null) {
            Is.Is((com.bytedance.adsdk.ugeno.EM.Is.EM) this);
            return false;
        }
        Vf.Is(this.rJU, new vDE());
        return false;
    }

    public void Is(String str) {
        Log.d("UGBaseEventMonitor", "receive: ");
        this.Is.Is(this.vDE, this.rJU, this.Eq.vDE());
    }
}
