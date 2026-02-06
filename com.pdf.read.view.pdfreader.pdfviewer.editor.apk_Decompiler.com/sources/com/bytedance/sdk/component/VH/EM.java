package com.bytedance.sdk.component.VH;

import android.content.Context;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.sdk.component.VH.Is.Is;
import com.bytedance.sdk.component.VH.Is.vDE;
import com.bytedance.sdk.component.utils.ySz;
import org.json.JSONObject;

public class EM extends Eq {
    private float Da;
    private final Context EM;
    private final long Eq;
    private final View.OnTouchListener Is;
    private float VH;
    private long bTR = -1;
    private final rJU eV;
    private String nO;
    private View.OnTouchListener rJU;
    private final int vDE;

    public EM(Context context, View.OnTouchListener onTouchListener, int i, long j, rJU rju) {
        this.EM = context;
        this.Is = onTouchListener;
        this.vDE = i;
        this.Eq = j;
        this.eV = rju;
    }

    private boolean Is(long j) {
        long j2 = this.bTR;
        if (j2 == -1) {
            this.bTR = j;
            return false;
        }
        int i = this.vDE;
        if (i != 1) {
            if (i == 2) {
                if (j - j2 <= this.Eq) {
                    this.bTR = j;
                    return true;
                }
                this.bTR = j;
            }
            return false;
        } else if (j - j2 <= this.Eq) {
            return true;
        } else {
            this.bTR = j;
            return false;
        }
    }

    public boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        motionEvent.getX();
        motionEvent.getY();
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (action == 0) {
            this.Da = x;
            this.VH = y;
        } else if (action == 1) {
            if (Is(x, y, this.Da, this.VH, this.EM)) {
                if (Is(SystemClock.elapsedRealtime())) {
                    motionEvent.setAction(3);
                    Is(1, x, y);
                } else {
                    Is(0, x, y);
                }
            }
        }
        View.OnTouchListener onTouchListener = this.Is;
        if (onTouchListener != null) {
            onTouchListener.onTouch(view, motionEvent);
        }
        View.OnTouchListener onTouchListener2 = this.rJU;
        if (onTouchListener2 != null) {
            onTouchListener2.onTouch(view, motionEvent);
        }
        return false;
    }

    private void Is(int i, float f, float f2) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("is_interceptor", i);
            jSONObject2.put("click_x", (double) f);
            jSONObject2.put("click_y", (double) f2);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("lp_click_type", this.vDE);
            jSONObject3.put("lp_click_interval", this.Eq);
            jSONObject2.put("pag_json_data", jSONObject3.toString());
            jSONObject.put("ad_extra_data", jSONObject2.toString());
        } catch (Throwable th) {
            ySz.Is("LpClickIntervalTouchListener", "sendLpClickInterceptEvent", th);
        }
        if (Is.Is().vDE() != null) {
            vDE vDE2 = Is.Is().vDE();
            rJU rju = this.eV;
            vDE2.Is(rju != null ? rju.getMaterialMeta() : null, this.nO, "click_interval_intercept", jSONObject);
        }
    }

    public void Is(String str) {
        this.nO = str;
    }

    public void Is(View.OnTouchListener onTouchListener) {
        this.rJU = onTouchListener;
    }
}
