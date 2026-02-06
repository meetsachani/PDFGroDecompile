package com.bytedance.sdk.component.Da.Is;

import android.os.Handler;
import com.bytedance.sdk.component.utils.Da;
import com.bytedance.sdk.component.utils.zN;

public class Is {
    private final EM<vDE> Is;
    private Handler vDE;

    /* renamed from: com.bytedance.sdk.component.Da.Is.Is$Is  reason: collision with other inner class name */
    public static class C0045Is {
        /* access modifiers changed from: private */
        public static final Is Is = new Is();
    }

    public Handler vDE() {
        if (this.vDE == null) {
            synchronized (Is.class) {
                try {
                    if (this.vDE == null) {
                        this.vDE = Is("csj_io_handler");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.vDE;
    }

    private Is() {
        this.Is = EM.Is(2);
    }

    public static Is Is() {
        return C0045Is.Is;
    }

    /* access modifiers changed from: private */
    public void Is(final Handler handler, final Handler handler2) {
        if (handler.getLooper().getQueue().isIdle()) {
            handler.removeCallbacksAndMessages((Object) null);
            handler.getLooper().quit();
            return;
        }
        handler2.postDelayed(new Runnable() {
            public void run() {
                Is.this.Is(handler, handler2);
            }
        }, 1000);
    }

    private vDE vDE(zN.Is is, String str) {
        return new vDE(Da.Is(str), is);
    }

    public zN Is(zN.Is is, final String str) {
        vDE Is2 = this.Is.Is();
        if (Is2 == null) {
            return vDE(is, str);
        }
        Is2.Is(is);
        Is2.post(new Runnable() {
            public void run() {
                Thread.currentThread().setName(str);
            }
        });
        return Is2;
    }

    public zN Is(String str) {
        return Is((zN.Is) null, str);
    }

    public boolean Is(zN zNVar) {
        if (!(zNVar instanceof vDE)) {
            return false;
        }
        vDE vde = (vDE) zNVar;
        if (this.Is.Is(vde)) {
            return true;
        }
        vde.vDE();
        return true;
    }
}
