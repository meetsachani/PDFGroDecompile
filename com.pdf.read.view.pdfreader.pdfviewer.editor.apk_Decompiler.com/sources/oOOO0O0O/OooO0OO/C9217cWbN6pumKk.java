package oOOO0O0O.oOOO0OO;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import org.greenrobot.eventbus.EventBusException;

/* renamed from: oOOO0O0O.oOOO0OO.cWbN6pumKk  reason: case insensitive filesystem */
public final class C9217cWbN6pumKk extends Handler implements C9209OooO0Oo {
    private final C9203BsUTWEAMAI eventBus;
    private boolean handlerActive;
    private final int maxMillisInsideHandleMessage = 10;
    private final C9208OooO0OO queue = new Object();

    /* JADX WARNING: type inference failed for: r1v2, types: [oOOO0O0O.oOOO0OO.OooO0OO, java.lang.Object] */
    public C9217cWbN6pumKk(C9203BsUTWEAMAI bsUTWEAMAI, Looper looper) {
        super(looper);
        this.eventBus = bsUTWEAMAI;
    }

    public final void HISPj7KHQ7(OooOO0 oooOO0, Object obj) {
        C9207OooO0O0 HISPj7KHQ7 = C9207OooO0O0.HISPj7KHQ7(oooOO0, obj);
        synchronized (this) {
            try {
                this.queue.HISPj7KHQ7(HISPj7KHQ7);
                if (!this.handlerActive) {
                    this.handlerActive = true;
                    if (!sendMessage(obtainMessage())) {
                        throw new EventBusException("Could not send handler message");
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void handleMessage(Message message) {
        try {
            long uptimeMillis = SystemClock.uptimeMillis();
            do {
                C9207OooO0O0 Wja3o2vx62 = this.queue.Wja3o2vx62();
                if (Wja3o2vx62 == null) {
                    synchronized (this) {
                        Wja3o2vx62 = this.queue.Wja3o2vx62();
                        if (Wja3o2vx62 == null) {
                            this.handlerActive = false;
                            return;
                        }
                    }
                }
                C9203BsUTWEAMAI bsUTWEAMAI = this.eventBus;
                bsUTWEAMAI.getClass();
                Object obj = Wja3o2vx62.HISPj7KHQ7;
                OooOO0 oooOO0 = Wja3o2vx62.Wja3o2vx62;
                C9207OooO0O0.Wja3o2vx62(Wja3o2vx62);
                if (oooOO0.eyd3OXAZgV) {
                    bsUTWEAMAI.BsUTWEAMAI(oooOO0, obj);
                }
            } while (SystemClock.uptimeMillis() - uptimeMillis < ((long) this.maxMillisInsideHandleMessage));
            if (sendMessage(obtainMessage())) {
                this.handlerActive = true;
                return;
            }
            throw new EventBusException("Could not send handler message");
        } catch (Throwable th) {
            this.handlerActive = false;
            throw th;
        }
    }
}
