package com.bytedance.sdk.openadsdk.Xfp.vDE;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.bytedance.sdk.component.utils.Da;
import com.bytedance.sdk.component.utils.ySz;

public class bTR {
    private static Is Is;
    private static HandlerThread vDE;

    public static class Is extends Handler {
        public Is(Looper looper) {
            super(looper);
        }

        public void Is(vDE vde) {
            if (vde != null) {
                int intValue = vde.PLq().intValue();
                if (!hasMessages(intValue)) {
                    Message obtain = Message.obtain();
                    obtain.what = intValue;
                    obtain.obj = vde;
                    sendMessageDelayed(obtain, (long) vde.rJU());
                }
            }
        }

        public void handleMessage(Message message) {
            vDE vde = (vDE) message.obj;
            if (vde != null) {
                int vDE = vde.vDE();
                if (vDE == 1) {
                    vde.bTR();
                } else if (vDE == 2) {
                    vde.Da();
                } else {
                    eV.vDE(vde.PLq());
                    return;
                }
                if (vde.VH()) {
                    eV.vDE(vde.PLq());
                } else if (vde.eAq()) {
                    Is(vde);
                }
            }
        }
    }

    public static void Is() {
    }

    public static void vDE(vDE vde) {
        if (vde != null && Is != null) {
            try {
                int intValue = vde.PLq().intValue();
                if (Is.hasMessages(intValue)) {
                    Is.removeMessages(intValue);
                }
            } catch (Exception unused) {
            }
        }
    }

    public static void Is(vDE vde) {
        if (vde != null) {
            vDE();
            Is is = Is;
            if (is != null) {
                is.Is(vde);
            }
        }
    }

    public static void vDE() {
        if (Is == null) {
            try {
                HandlerThread handlerThread = vDE;
                if (handlerThread != null) {
                    if (handlerThread.isAlive()) {
                        return;
                    }
                }
                synchronized (bTR.class) {
                    HandlerThread handlerThread2 = vDE;
                    if (handlerThread2 != null) {
                        if (!handlerThread2.isAlive()) {
                        }
                    }
                    vDE = Da.Is("csj_MRC");
                    Is = new Is(vDE.getLooper());
                }
            } catch (Throwable th) {
                ySz.Eq("MRC", th.getMessage());
            }
        }
    }
}
