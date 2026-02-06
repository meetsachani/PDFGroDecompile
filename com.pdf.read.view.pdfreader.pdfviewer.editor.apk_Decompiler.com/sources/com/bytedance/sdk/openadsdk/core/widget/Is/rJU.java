package com.bytedance.sdk.openadsdk.core.widget.Is;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewTreeObserver;
import android.webkit.WebBackForwardList;
import android.webkit.WebView;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.component.utils.zN;
import com.bytedance.sdk.openadsdk.EM.Eq;
import com.bytedance.sdk.openadsdk.core.Bm;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.sWS.Is.Is;
import com.bytedance.sdk.openadsdk.utils.Ayh;
import com.ironsource.d9;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

public class rJU implements zN.Is {
    float Bm;
    boolean Da;
    GestureDetector DaZ = new GestureDetector(uQ.Is(), new GestureDetector.SimpleOnGestureListener() {
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            rJU.this.uQ = true;
            return false;
        }
    });
    long Dv;
    WebView EM;
    String Eq = "landingpage";
    Map<Integer, Long> HO;
    boolean ID;
    Context Is;
    float PLq;
    private final Handler SSI = new zN(Bm.vDE().getLooper(), this);
    String VH;
    Is Xfp = new Is() {
        public void Is() {
            rJU rju = rJU.this;
            rju.Da = true;
            rju.rJU();
            rJU rju2 = rJU.this;
            rju2.Is(2, rju2.VH, rju2.nO);
        }
    };
    long YWK;
    private final String aW = ".*\\/\\?caf_results=.*&clkt=\\d+$";
    boolean bTR;
    private boolean by;
    float eAq;
    int eV;
    Map<Integer, Float> feP;
    private final boolean hi;
    List<Integer> iEF;
    int nO;
    int rJU = 0;
    float sWS;
    boolean uQ;
    feP vDE;
    /* access modifiers changed from: private */
    public long vW;
    float vZ;
    Map<Integer, Long> ySz;
    private final String zN = ".*\\/serp\\?sc=.*&clkt=\\d+$";

    public interface Is {
        void Is();
    }

    public rJU(WebView webView, feP fep, Context context, boolean z) {
        this.vDE = fep;
        this.EM = webView;
        this.Is = context;
        this.eV = uQ.EM().LD();
        this.ySz = new HashMap();
        this.feP = new HashMap();
        this.HO = new HashMap();
        this.iEF = new ArrayList();
        this.hi = z;
    }

    /* access modifiers changed from: private */
    public void Da() {
        WebBackForwardList copyBackForwardList = this.EM.copyBackForwardList();
        if (copyBackForwardList != null) {
            int currentIndex = copyBackForwardList.getCurrentIndex();
            this.nO = currentIndex + 1;
            if (this.hi) {
                this.nO = currentIndex + 2;
            }
        }
    }

    private void EM(String str) {
        if (!bTR()) {
            Eq.Is(this.vDE, new Is.C0090Is().Is(this.VH).vDE(Uri.decode(str)).Is(), this.Eq);
        }
    }

    private boolean bTR() {
        int i = this.rJU + 1;
        this.rJU = i;
        if (i > this.eV) {
            return true;
        }
        return !"landingpage".equals(this.Eq) && !"landingpage_endcard".equals(this.Eq) && !"landingpage_split_screen".equals(this.Eq) && !"landingpage_direct".equals(this.Eq) && !"landingpage_split_ceiling".equals(this.Eq);
    }

    private boolean eV() {
        try {
            int i = this.nO;
            if (i == 2 || i == 3) {
                return Pattern.matches(".*\\/serp\\?sc=.*&clkt=\\d+$", this.VH) || Pattern.matches(".*\\/\\?caf_results=.*&clkt=\\d+$", this.VH);
            }
            return false;
        } catch (Throwable th) {
            ySz.Eq("WebArbitrageBehavior", th.toString());
            return false;
        }
    }

    /* access modifiers changed from: private */
    public void rJU() {
        if (this.feP.get(Integer.valueOf(this.nO)) == null) {
            float height = ((float) this.EM.getHeight()) / ((float) Ayh.vDE(this.Is, (float) this.EM.getContentHeight()));
            if (height < 0.0f || height > 1.0f) {
                height = 0.0f;
            }
            this.feP.put(Integer.valueOf(this.nO), Float.valueOf(height));
        }
    }

    public void Eq(String str) {
        if (this.bTR) {
            this.ID = true;
        }
        if (this.nO == 1 && !TextUtils.isEmpty(str) && str.contains("query=")) {
            int indexOf = str.indexOf("query=") + 6;
            int indexOf2 = str.indexOf(d9.i.c, indexOf);
            if (indexOf >= 0 && indexOf2 < str.length() && indexOf2 > indexOf) {
                EM(str.substring(indexOf, indexOf2));
            }
        }
    }

    public void vDE(String str) {
        this.VH = str;
        Da();
        this.ySz.put(Integer.valueOf(this.nO), Long.valueOf(SystemClock.elapsedRealtime()));
        this.HO.put(Integer.valueOf(this.nO), Long.valueOf(SystemClock.elapsedRealtime()));
        this.by = eV();
    }

    public void Is(String str) {
        this.Eq = str;
    }

    public void Is() {
        vDE(this.nO);
    }

    public void Is(int i) {
        float f;
        float height = ((float) (this.EM.getHeight() + i)) / ((float) Ayh.vDE(this.Is, (float) this.EM.getContentHeight()));
        Float f2 = this.feP.get(Integer.valueOf(this.nO));
        if (f2 == null) {
            f = 0.0f;
        } else {
            f = f2.floatValue();
        }
        if (height > f) {
            this.feP.put(Integer.valueOf(this.nO), Float.valueOf(height));
        }
    }

    public void vDE() {
        this.EM.getViewTreeObserver().addOnWindowFocusChangeListener(new ViewTreeObserver.OnWindowFocusChangeListener() {
            public void onWindowFocusChanged(boolean z) {
                if (!z) {
                    rJU rju = rJU.this;
                    if (!rju.Da) {
                        rju.rJU();
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        if (elapsedRealtime - rJU.this.vW >= 50) {
                            rJU rju2 = rJU.this;
                            rju2.Is(3, rju2.VH, rju2.nO);
                            long unused = rJU.this.vW = elapsedRealtime;
                            return;
                        }
                        return;
                    }
                    rju.Da = false;
                }
                if (z) {
                    rJU.this.Da();
                    rJU rju3 = rJU.this;
                    rju3.ySz.put(Integer.valueOf(rju3.nO), Long.valueOf(SystemClock.elapsedRealtime()));
                }
            }
        });
    }

    private void EM() {
        if (!bTR()) {
            com.bytedance.sdk.openadsdk.sWS.Is.Is Is2 = new Is.C0090Is().Is(this.VH).Is(this.nO).EM(this.PLq).eV(this.eAq).rJU(this.sWS).bTR((float) this.Dv).Is();
            Message obtain = Message.obtain();
            obtain.what = 100;
            obtain.obj = Is2;
            this.SSI.sendMessageDelayed(obtain, 20);
        }
    }

    private void vDE(int i) {
        if (!bTR() && !this.iEF.contains(Integer.valueOf(i))) {
            this.iEF.add(Integer.valueOf(i));
            long elapsedRealtime = SystemClock.elapsedRealtime();
            Long l = this.HO.get(Integer.valueOf(i));
            Eq.vDE(this.vDE, new Is.C0090Is().Is(this.VH).Is(this.nO).nO((float) (elapsedRealtime - (l != null ? l.longValue() : elapsedRealtime))).Is(), this.Eq);
        }
    }

    public Is Eq() {
        return this.Xfp;
    }

    private void Eq(int i) {
        if (!bTR()) {
            rJU();
            this.bTR = true;
            com.bytedance.sdk.openadsdk.sWS.Is.Is Is2 = new Is.C0090Is().Is(this.VH).Is(this.nO).Is(this.PLq).vDE(this.eAq).Eq((float) this.Dv).Eq(i).Is();
            try {
                if (this.by) {
                    WebView.HitTestResult hitTestResult = this.EM.getHitTestResult();
                    Is2.Is(hitTestResult.getExtra());
                    Is2.Is(hitTestResult.getType());
                }
            } catch (Throwable unused) {
            }
            Message obtain = Message.obtain();
            obtain.what = 200;
            obtain.obj = Is2;
            this.SSI.sendMessageDelayed(obtain, 100);
        }
    }

    public void Is(MotionEvent motionEvent) {
        this.DaZ.onTouchEvent(motionEvent);
        int action = motionEvent.getAction();
        if (action == 0) {
            this.PLq = motionEvent.getX();
            this.eAq = motionEvent.getY();
            this.YWK = SystemClock.elapsedRealtime();
        } else if (action == 1) {
            this.Dv = SystemClock.elapsedRealtime() - this.YWK;
            if (vDE(motionEvent)) {
                EM();
            } else {
                Eq(1);
            }
        } else if (action == 3) {
            Eq(2);
        }
    }

    private boolean vDE(MotionEvent motionEvent) {
        this.vZ = motionEvent.getX();
        float y = motionEvent.getY();
        this.Bm = y;
        float f = this.eAq;
        if (y - f == 0.0f) {
            return false;
        }
        this.sWS = y - f;
        return true;
    }

    /* access modifiers changed from: private */
    public void Is(int i, String str, int i2) {
        float f;
        if (!bTR()) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            Long l = this.ySz.get(Integer.valueOf(i2));
            long longValue = l != null ? l.longValue() : elapsedRealtime;
            Float f2 = this.feP.get(Integer.valueOf(i2));
            if (f2 == null) {
                f = 0.0f;
            } else {
                f = f2.floatValue();
            }
            Eq.Eq(this.vDE, new Is.C0090Is().Is(str).Is(i2).Da((float) (elapsedRealtime - longValue)).VH(f).vDE(i).Is(), this.Eq);
        }
    }

    public void Is(Message message) {
        int i = message.what;
        com.bytedance.sdk.openadsdk.sWS.Is.Is is = (com.bytedance.sdk.openadsdk.sWS.Is.Is) message.obj;
        int i2 = 1;
        if (i == 100) {
            if (this.uQ) {
                i2 = 2;
            }
            is.EM(i2);
            Eq.EM(this.vDE, is, this.Eq);
            this.uQ = false;
        } else if (i == 200) {
            if (this.ID) {
                Is(1, is.Eq(), is.EM());
            }
            is.Eq(this.ID ? 1 : 0);
            Eq.eV(this.vDE, is, this.Eq);
            this.bTR = false;
            this.ID = false;
        }
    }
}
