package com.bytedance.sdk.openadsdk.EM;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.Da;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.sWS;
import com.google.logging.type.LogSeverity;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

public class eAq {
    private static volatile eAq Is;
    private final Executor EM = Executors.newCachedThreadPool();
    private final Handler Eq;
    private vDE eV = vDE.Is();
    private Map<String, Object> rJU;
    private HandlerThread vDE;

    public static class Is implements Serializable, Runnable {
        public String EM;
        public feP Eq;
        public final AtomicInteger Is = new AtomicInteger(0);
        public Map<String, Object> eV;
        private final long rJU = SystemClock.elapsedRealtime();
        public final AtomicBoolean vDE = new AtomicBoolean(false);

        public Is(feP fep, String str, Map<String, Object> map) {
            this.Eq = fep;
            this.EM = str;
            this.eV = map;
        }

        public static Is Is(feP fep, String str, Map<String, Object> map) {
            return new Is(fep, str, map);
        }

        public void run() {
            if (this.Eq != null && !TextUtils.isEmpty(this.EM)) {
                String str = this.vDE.get() ? "dpl_success" : "dpl_failed";
                if (this.eV == null) {
                    this.eV = new HashMap();
                }
                feP fep = this.Eq;
                if (fep != null && fep.lv() == 0) {
                    Map<String, Object> map = this.eV;
                    feP fep2 = this.Eq;
                    map.put("auto_click", Boolean.valueOf(fep2 != null && !fep2.vZ()));
                }
                this.eV.put("lifeCycleInit", Boolean.valueOf(sWS.Is().Eq()));
                this.eV.put(IronSourceConstants.EVENTS_DURATION, Long.valueOf(SystemClock.elapsedRealtime() - this.rJU));
                Eq.Is(this.Eq, this.EM, str, this.eV);
            }
        }

        public void vDE() {
            this.Is.incrementAndGet();
        }

        public Is Is(boolean z) {
            this.vDE.set(z);
            return this;
        }

        public int Is() {
            return this.Is.get();
        }
    }

    public static class vDE {
        public int Is = LogSeverity.NOTICE_VALUE;
        public int vDE = 6000;

        private vDE() {
        }

        public static vDE Is() {
            return new vDE();
        }
    }

    private eAq() {
        if (this.vDE == null) {
            this.vDE = Da.Is("OpenAppSuccEvent_HandlerThread", 10);
        }
        this.Eq = new Handler(this.vDE.getLooper(), new Handler.Callback() {
            public boolean handleMessage(Message message) {
                if (message.what != 100) {
                    return true;
                }
                Object obj = message.obj;
                Is is = (obj == null || !(obj instanceof Is)) ? null : (Is) obj;
                if (is == null) {
                    return true;
                }
                eAq.this.vDE(is);
                return true;
            }
        });
    }

    private void Eq(Is is) {
        if (is != null) {
            this.EM.execute(is);
        }
    }

    /* access modifiers changed from: private */
    public void vDE(Is is) {
        if (is != null) {
            boolean EM2 = sWS.Is().EM();
            boolean Is2 = sWS.Is().Is(true);
            if (EM2 || !Is2) {
                if (is.eV == null) {
                    is.eV = new HashMap();
                }
                is.eV.put("is_background", Boolean.valueOf(EM2));
                is.eV.put("has_focus", Boolean.valueOf(Is2));
                Eq(is.Is(true));
                return;
            }
            Is(is);
        }
    }

    public static eAq Is() {
        if (Is == null) {
            synchronized (eAq.class) {
                try {
                    if (Is == null) {
                        Is = new eAq();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return Is;
    }

    public eAq Is(Map<String, Object> map) {
        this.rJU = map;
        return Is();
    }

    public void Is(feP fep, String str) {
        Message obtainMessage = this.Eq.obtainMessage();
        obtainMessage.what = 100;
        obtainMessage.obj = Is.Is(fep, str, this.rJU);
        obtainMessage.sendToTarget();
    }

    private void Is(Is is) {
        if (is != null) {
            is.vDE();
            int Is2 = is.Is();
            vDE vde = this.eV;
            if (Is2 * vde.Is > vde.vDE) {
                Eq(is.Is(false));
                return;
            }
            Message obtainMessage = this.Eq.obtainMessage();
            obtainMessage.what = 100;
            obtainMessage.obj = is;
            this.Eq.sendMessageDelayed(obtainMessage, (long) this.eV.Is);
        }
    }
}
