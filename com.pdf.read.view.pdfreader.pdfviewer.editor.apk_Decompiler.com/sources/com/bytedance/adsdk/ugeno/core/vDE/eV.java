package com.bytedance.adsdk.ugeno.core.vDE;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import com.bytedance.adsdk.ugeno.bTR.Da;
import com.bytedance.adsdk.ugeno.core.sWS;
import com.bytedance.adsdk.ugeno.core.vZ;
import com.bytedance.adsdk.ugeno.vDE.Eq;

public class eV {
    private boolean Da;
    private vZ EM;
    private int Eq = 0;
    private float Is = Float.MIN_VALUE;
    private boolean VH;
    private Context bTR;
    private vZ eV;
    private Is nO;
    private String rJU;
    private float vDE = Float.MIN_VALUE;

    public eV(Context context, vZ vZVar, boolean z, boolean z2) {
        this.bTR = context;
        this.EM = vZVar;
        this.Da = z;
        this.VH = z2;
        vDE();
    }

    private void vDE() {
        if (this.VH) {
            this.nO = new Is();
        }
        vZ vZVar = this.EM;
        if (vZVar != null) {
            this.Eq = vZVar.Eq().optInt("slideThreshold");
            this.rJU = this.EM.Eq().optString("slideDirection");
        }
    }

    public void Is() {
        this.Is = Float.MIN_VALUE;
        this.vDE = Float.MIN_VALUE;
    }

    public boolean Is(sWS sws, Eq eq, MotionEvent motionEvent, boolean z) {
        Is is = this.nO;
        if (is != null) {
            if (is.Is(motionEvent)) {
                Log.d("GesThrough_UGSREvent", "mockEvent，skip");
                return false;
            }
            this.nO.Is(eq, motionEvent);
        }
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 3) {
                    if (this.Is == Float.MIN_VALUE || this.vDE == Float.MIN_VALUE) {
                        Log.d("GesThrough_UGSREvent", "Sequence CANCEL, don't handle");
                        return false;
                    }
                    Log.d("GesThrough_UGSREvent", "Sequence CANCEL, processed as UP event");
                }
            }
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (this.Da && Math.abs(x - this.Is) <= 10.0f && Math.abs(y - this.vDE) <= 10.0f && sws != null) {
                Is();
                sws.Is(this.eV, (sWS.vDE) eq, (sWS.Is) eq);
                return true;
            } else if (this.Eq != 0 || sws == null) {
                int vDE2 = Da.vDE(this.bTR, x - this.Is);
                int vDE3 = Da.vDE(this.bTR, y - this.vDE);
                if (TextUtils.equals(this.rJU, "up")) {
                    vDE2 = -vDE3;
                } else if (TextUtils.equals(this.rJU, "down")) {
                    vDE2 = vDE3;
                } else if (TextUtils.equals(this.rJU, "left")) {
                    vDE2 = -vDE2;
                } else if (!TextUtils.equals(this.rJU, TtmlNode.RIGHT)) {
                    vDE2 = (int) Math.abs(Math.sqrt(Math.pow((double) vDE3, 2.0d) + Math.pow((double) vDE2, 2.0d)));
                }
                if (vDE2 >= this.Eq) {
                    Log.d("GesThrough_UGSREvent", "Right-slide event, direct handling");
                    if (sws != null) {
                        Is();
                        sws.Is(this.EM, (sWS.vDE) eq, (sWS.Is) eq);
                        return true;
                    }
                    Is();
                } else {
                    Is();
                    if (this.nO != null) {
                        Log.d("GesThrough_UGSREvent", "Non-right-slide event, need gesture through");
                        this.nO.Is(eq);
                    }
                    return false;
                }
            } else {
                Is();
                sws.Is(this.EM, (sWS.vDE) eq, (sWS.Is) eq);
                return true;
            }
        } else {
            this.Is = motionEvent.getX();
            this.vDE = motionEvent.getY();
        }
        return true;
    }

    public eV(Context context, vZ vZVar, vZ vZVar2, boolean z, boolean z2) {
        this.bTR = context;
        this.EM = vZVar;
        this.eV = vZVar2;
        this.Da = z;
        this.VH = z2;
        vDE();
    }
}
