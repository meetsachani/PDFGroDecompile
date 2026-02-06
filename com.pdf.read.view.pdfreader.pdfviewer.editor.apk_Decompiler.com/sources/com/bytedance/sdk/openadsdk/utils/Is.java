package com.bytedance.sdk.openadsdk.utils;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.View;
import android.view.Window;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.Da.Da;
import com.bytedance.sdk.component.utils.ID;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.EM.Is.Bm;
import com.bytedance.sdk.openadsdk.core.eAq;
import com.bytedance.sdk.openadsdk.core.settings.vZ;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.inmobi.commons.core.configs.CrashConfig;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

public class Is implements Application.ActivityLifecycleCallbacks {
    public static long Eq = 0;
    public static boolean Is = false;
    public static long vDE;
    private volatile WeakReference<Activity> Bm;
    private final EM Da = new vDE();
    private final AtomicBoolean EM = new AtomicBoolean(false);
    private volatile CopyOnWriteArrayList<WeakReference<com.bytedance.sdk.component.adexpress.Is>> PLq = new CopyOnWriteArrayList<>();
    private final EM VH = new Eq();
    private final eV bTR = new eV();
    private HandlerThread eAq = null;
    /* access modifiers changed from: private */
    public final C0091Is eV = new C0091Is();
    private int nO = 0;
    private final rJU rJU = new rJU();
    private final LinkedList<Activity> sWS = new LinkedList<>();
    private Handler vZ = null;

    public static class EM implements Runnable {
        private EM() {
        }

        public void run() {
            Bm sY = vZ.eC().sY();
            if (sY != null && !sY.Is() && ID.Da(uQ.Is())) {
                com.bytedance.sdk.openadsdk.EM.Is.EM.Is(eAq.Is(uQ.Is()));
            }
        }
    }

    public static class Eq extends EM {
        private Eq() {
            super();
        }

        public void run() {
            super.run();
            eV.Is();
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.utils.Is$Is  reason: collision with other inner class name */
    public static class C0091Is implements Runnable {
        public void run() {
            jT.Eq(new Da("reportPvFromBackGround") {
                public void run() {
                    ApmHelper.reportPvFromBackGround();
                }
            });
        }
    }

    public class bTR implements Runnable {
        private boolean EM;
        private long Eq;
        private long vDE;

        public bTR(long j, long j2, boolean z) {
            this.vDE = j;
            this.Eq = j2;
            this.EM = z;
        }

        public void run() {
            if (this.EM) {
                com.bytedance.sdk.openadsdk.sWS.Eq.Is().Is(this.vDE / 1000, this.Eq / 1000);
            }
            Is.this.EM();
        }
    }

    public class eV implements Runnable {
        public eV() {
        }

        public void run() {
            if (ApmHelper.isIsInit()) {
                Handler vDE = com.bytedance.sdk.openadsdk.core.Bm.vDE();
                Message obtain = Message.obtain(vDE, Is.this.eV);
                obtain.what = 1001;
                vDE.sendMessageDelayed(obtain, CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL);
            }
        }
    }

    public class rJU implements Runnable {
        public rJU() {
        }

        public void run() {
            com.bytedance.sdk.openadsdk.core.Bm.vDE().removeMessages(1001);
            uQ.Is();
        }
    }

    public static class vDE extends EM {
        private vDE() {
            super();
        }

        public void run() {
            super.run();
            com.bytedance.sdk.openadsdk.rJU.vDE.Is().vDE();
            eV.vDE();
        }
    }

    public Is() {
        Eq();
    }

    /* access modifiers changed from: private */
    public void EM() {
        com.bytedance.sdk.openadsdk.EM.Is.Is.Is();
    }

    private void Eq() {
        this.eAq = com.bytedance.sdk.component.utils.Da.Is("lifecycle", 10);
        this.vZ = new Handler(this.eAq.getLooper());
    }

    public void onActivityCreated(Activity activity, Bundle bundle) {
        this.sWS.addFirst(activity);
    }

    public void onActivityDestroyed(Activity activity) {
        if (this.PLq != null && this.PLq.size() > 0) {
            Iterator<WeakReference<com.bytedance.sdk.component.adexpress.Is>> it2 = this.PLq.iterator();
            while (it2.hasNext()) {
                WeakReference next = it2.next();
                if (!(next == null || next.get() == null)) {
                    try {
                        ((com.bytedance.sdk.component.adexpress.Is) next.get()).Is(activity);
                    } catch (Throwable unused) {
                    }
                }
            }
        }
        if (this.Bm != null && this.Bm.get() == activity) {
            this.Bm = null;
        }
        this.sWS.remove(activity);
    }

    public void onActivityPaused(Activity activity) {
        int i = this.nO - 1;
        this.nO = i;
        if (i < 0) {
            this.nO = 0;
        }
        if (ApmHelper.isIsInit()) {
            Is((Runnable) this.bTR);
        }
    }

    public void onActivityResumed(Activity activity) {
        Is((Runnable) this.rJU);
        if (!Is) {
            vDE = System.currentTimeMillis();
            Is = true;
        }
        this.Bm = new WeakReference<>(activity);
    }

    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    public void onActivityStarted(final Activity activity) {
        Window window;
        try {
            if (Ayh.vDE() && (window = activity.getWindow()) != null) {
                final View decorView = window.getDecorView();
                decorView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() {
                    public void onViewAttachedToWindow(@NonNull View view) {
                        decorView.removeOnAttachStateChangeListener(this);
                        if (Ayh.EM(activity)) {
                            Ayh.Is(true);
                        }
                    }

                    public void onViewDetachedFromWindow(@NonNull View view) {
                        decorView.removeOnAttachStateChangeListener(this);
                    }
                });
            }
        } catch (Throwable th) {
            ySz.Is("TTAD.ActivityLifecycle", th);
        }
        this.nO++;
        if (this.EM.get()) {
            this.vZ.removeCallbacks(this.VH);
            this.vZ.removeCallbacks(this.Da);
            Is((Runnable) this.VH);
        }
        this.EM.set(false);
    }

    public void onActivityStopped(Activity activity) {
        if (this.nO <= 0) {
            this.EM.set(true);
        }
        if (Is()) {
            Is = false;
            com.bytedance.sdk.openadsdk.core.Bm.vDE.set(false);
            Eq = System.currentTimeMillis();
            this.vZ.removeCallbacks(this.VH);
            this.vZ.removeCallbacks(this.Da);
            Is((Runnable) this.Da);
        }
        Is((Runnable) new bTR(vDE, Eq, Is()));
    }

    private void Is(Runnable runnable) {
        if (!this.eAq.isAlive()) {
            Eq();
        }
        this.vZ.postDelayed(runnable, 1000);
    }

    public boolean vDE(com.bytedance.sdk.component.adexpress.Is is) {
        return this.PLq.remove(new WeakReference(is));
    }

    public Activity vDE() {
        if (!this.sWS.isEmpty()) {
            return this.sWS.getFirst();
        }
        return null;
    }

    public void Is(com.bytedance.sdk.component.adexpress.Is is) {
        this.PLq.add(new WeakReference(is));
    }

    public boolean Is() {
        return this.EM.get();
    }

    public boolean Is(boolean z) {
        Activity activity;
        Window window;
        if (this.Bm == null || (activity = this.Bm.get()) == null || (window = activity.getWindow()) == null) {
            return z;
        }
        return window.getDecorView().hasWindowFocus();
    }
}
