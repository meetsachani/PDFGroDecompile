package com.bytedance.sdk.openadsdk.component.rJU;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.component.Da.Is;

public class vDE implements Handler.Callback {
    private final int Da = 1000;
    private int EM = 0;
    private Is Eq;
    private Handler Is = new Handler(Looper.myLooper(), this);
    private long PLq;
    private int VH = 1000;
    private boolean bTR;
    private boolean eAq;
    private int eV = 5;
    private long nO;
    private int rJU = 0;
    private final Is vDE;

    public vDE(Is is) {
        this.vDE = is;
    }

    public void EM() {
        Handler handler = this.Is;
        if (handler != null) {
            handler.removeMessages(100);
        }
    }

    public void Eq() {
        if (this.Is != null) {
            Message obtain = Message.obtain();
            obtain.what = 100;
            obtain.arg1 = this.EM;
            this.Is.sendMessage(obtain);
        }
    }

    public void Is(int i) {
        this.EM = i;
        int i2 = this.eV - i;
        this.vDE.vDE((long) i2);
        boolean z = true;
        if (i <= 0) {
            Is is = this.Eq;
            if (is != null && !this.bTR) {
                is.vDE();
                this.bTR = true;
            }
            i = 0;
        }
        Is is2 = this.Eq;
        if (is2 != null) {
            int i3 = this.rJU;
            int i4 = i3 - i2;
            if (i != 0 && i2 < i3) {
                z = false;
            }
            is2.Is(i4, z);
        }
    }

    public void eV() {
        this.Is.removeCallbacksAndMessages((Object) null);
        this.Is = null;
    }

    public boolean handleMessage(@NonNull Message message) {
        if (message.what == 100 && this.Is != null) {
            int i = message.arg1;
            Is(i);
            if (i > 0) {
                Message obtain = Message.obtain();
                obtain.what = 100;
                obtain.arg1 = i - 1;
                this.Is.sendMessageDelayed(obtain, (long) this.VH);
            }
        }
        return true;
    }

    public void vDE(int i) {
        this.rJU = Math.min(i, this.eV);
    }

    public void vDE() {
        Handler handler = this.Is;
        if (handler != null) {
            handler.sendMessage(handler.obtainMessage(100, this.eV, 0));
        }
    }

    public void Is(float f) {
        int i = (int) f;
        this.eV = i;
        if (i <= 0) {
            this.eV = 5;
        }
    }

    public void Is(Is is) {
        this.Eq = is;
    }

    public int Is() {
        return this.rJU;
    }

    public void Is(int i, float f, boolean z) {
        Is is;
        if ((i == 1 || i == 2) && this.eAq != z) {
            this.eAq = z;
            if (i == 1 && (is = this.vDE) != null) {
                is.Is(z);
            }
            if (z) {
                try {
                    this.VH = (int) (1000.0f / f);
                    this.PLq = System.currentTimeMillis();
                } catch (Throwable unused) {
                }
            } else {
                long currentTimeMillis = (System.currentTimeMillis() - this.PLq) + this.nO;
                this.nO = currentTimeMillis;
                Is is2 = this.vDE;
                if (is2 != null) {
                    is2.Is(currentTimeMillis);
                }
                this.VH = 1000;
            }
        }
    }
}
