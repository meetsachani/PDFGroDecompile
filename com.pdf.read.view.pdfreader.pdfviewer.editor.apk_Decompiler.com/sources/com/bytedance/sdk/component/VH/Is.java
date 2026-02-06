package com.bytedance.sdk.component.VH;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebView;
import com.bytedance.sdk.component.utils.VH;
import com.bytedance.sdk.component.utils.aW;
import com.bytedance.sdk.component.utils.zN;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

public class Is extends Eq implements zN.Is {
    private final List<Integer> Bm;
    /* access modifiers changed from: private */
    public volatile float Da;
    private String Dv;
    private final List<Integer> EM;
    private final int Eq;
    private float ID;
    C0047Is Is = new C0047Is() {
        public void Is() {
            if (Is.this.VH == -1.0f && Is.this.nO == -1.0f && Is.this.eAq == -1) {
                float unused = Is.this.VH;
                float unused2 = Is.this.nO;
                Is is = Is.this;
                float unused3 = is.VH = is.bTR;
                Is is2 = Is.this;
                float unused4 = is2.nO = is2.Da;
                Is is3 = Is.this;
                long unused5 = is3.eAq = is3.PLq;
                boolean unused6 = Is.this.YWK = true;
            }
            float unused7 = Is.this.VH;
            float unused8 = Is.this.nO;
        }

        public void Is(int i) {
            int unused = Is.this.vZ = i;
            Is.this.vDE();
        }
    };
    /* access modifiers changed from: private */
    public long PLq;
    /* access modifiers changed from: private */
    public float VH = -1.0f;
    /* access modifiers changed from: private */
    public boolean YWK;
    /* access modifiers changed from: private */
    public volatile float bTR;
    /* access modifiers changed from: private */
    public long eAq;
    private final int eV;
    private int feP = -1;
    /* access modifiers changed from: private */
    public float nO = -1.0f;
    private final Context rJU;
    private final Handler sWS = new zN(VH.Is().getLooper(), this);
    private float uQ;
    private final int vDE;
    /* access modifiers changed from: private */
    public int vZ;
    private View.OnTouchListener ySz;

    /* renamed from: com.bytedance.sdk.component.VH.Is$Is  reason: collision with other inner class name */
    public interface C0047Is {
        void Is();

        void Is(int i);
    }

    public Is(Context context, int i, int i2, List<Integer> list, int i3) {
        this.rJU = context;
        this.Bm = new ArrayList();
        if (i == -1) {
            this.vDE = aW.Is(context);
        } else {
            this.vDE = aW.Is(context, (float) i);
        }
        this.Eq = aW.Is(context, (float) i2);
        this.EM = list;
        this.eV = i3;
    }

    public boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        motionEvent.getX();
        motionEvent.getY();
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        this.PLq = SystemClock.elapsedRealtime();
        this.bTR = x;
        this.Da = y;
        if (action == 0) {
            this.uQ = x;
            this.ID = y;
        } else if (action == 1) {
            if (Is(x, y, this.uQ, this.ID, this.rJU)) {
                int Is2 = Is(this.bTR, this.Da, this.PLq);
                boolean z = !this.Bm.contains(Integer.valueOf(this.vZ));
                Is(view, motionEvent, Is2, z);
                if (z) {
                    this.Bm.add(Integer.valueOf(this.vZ));
                }
                if (Is2 == 0) {
                    motionEvent.setAction(3);
                }
            }
        }
        View.OnTouchListener onTouchListener = this.ySz;
        if (onTouchListener != null) {
            return onTouchListener.onTouch(view, motionEvent);
        }
        return false;
    }

    /* access modifiers changed from: private */
    public void vDE() {
        this.VH = -1.0f;
        this.nO = -1.0f;
        this.eAq = -1;
    }

    public void Is(View.OnTouchListener onTouchListener) {
        this.ySz = onTouchListener;
    }

    public C0047Is Is() {
        return this.Is;
    }

    private void Is(View view, MotionEvent motionEvent, int i, boolean z) {
        String str;
        JSONObject jSONObject = new JSONObject();
        WebView webView = view instanceof WebView ? (WebView) view : null;
        if (webView != null) {
            try {
                str = webView.getUrl();
            } catch (Throwable unused) {
            }
        } else {
            str = "";
        }
        jSONObject.put("arbi_current_url", str);
        jSONObject.put("click_x", (double) motionEvent.getX());
        jSONObject.put("click_y", (double) motionEvent.getY());
        int i2 = 0;
        if (i == 0) {
            i2 = 1;
        }
        jSONObject.put("is_interceptor", i2);
        jSONObject.put("is_first_click", z ? 1 : 0);
        jSONObject.put("click_timestamp", System.currentTimeMillis());
        jSONObject.put("arbi_interceptor_type", i);
        jSONObject.put("current_url_index", this.vZ);
        Message obtain = Message.obtain();
        obtain.what = 100;
        obtain.obj = jSONObject;
        this.sWS.sendMessageDelayed(obtain, 200);
    }

    public void Is(String str) {
        this.Dv = str;
    }

    private int Is(float f, float f2, long j) {
        if (this.VH == -1.0f && this.nO == -1.0f && this.eAq == -1) {
            return 1;
        }
        if (!this.EM.contains(Integer.valueOf(this.vZ))) {
            return 2;
        }
        if (j - this.eAq > ((long) this.eV)) {
            vDE();
            return 3;
        }
        float abs = Math.abs(f - this.VH);
        float abs2 = Math.abs(f2 - this.nO);
        if (abs <= ((float) this.vDE) / 2.0f && abs2 <= ((float) this.Eq) / 2.0f) {
            return 0;
        }
        vDE();
        return 4;
    }

    public void Is(Message message) {
        int i = message.what;
        Object obj = message.obj;
        JSONObject jSONObject = new JSONObject();
        if (i == 100) {
            if (obj instanceof JSONObject) {
                jSONObject = (JSONObject) obj;
                try {
                    jSONObject.put("is_trigger_jump", this.YWK ? 1 : 0);
                    this.YWK = false;
                } catch (Throwable unused) {
                }
            }
            if (com.bytedance.sdk.component.VH.Is.Is.Is().vDE() != null) {
                com.bytedance.sdk.component.VH.Is.Is.Is().vDE().Is(this.Dv, "arbitrage_click_event", jSONObject);
            }
        }
    }
}
