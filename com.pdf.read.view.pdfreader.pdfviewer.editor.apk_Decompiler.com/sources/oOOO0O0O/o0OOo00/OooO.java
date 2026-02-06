package oOOO0O0O.o0Ooo00;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import oOOO0O0O.OooO0oo.OyIbF7L6XB;

public final class OooO {
    private static final int LONG_DURATION_MS = 2750;
    private static final int SHORT_DURATION_MS = 1500;
    private static OooO snackbarManager;
    @Nullable
    private C5312OooO0oo currentSnackbar;
    @NonNull
    private final Handler handler = new Handler(Looper.getMainLooper(), new OyIbF7L6XB(this, 1));
    @NonNull
    private final Object lock = new Object();
    @Nullable
    private C5312OooO0oo nextSnackbar;

    public static OooO eyd3OXAZgV() {
        if (snackbarManager == null) {
            snackbarManager = new OooO();
        }
        return snackbarManager;
    }

    public final boolean BsUTWEAMAI(C5311OooO0oO oooO0oO) {
        boolean z;
        synchronized (this.lock) {
            if (!R7N8DF4OVS(oooO0oO)) {
                C5312OooO0oo oooO0oo = this.nextSnackbar;
                if (oooO0oo == null || oooO0oO == null || oooO0oo.HISPj7KHQ7.get() != oooO0oO) {
                    z = false;
                }
            }
            z = true;
        }
        return z;
    }

    public final void DxDJysLV5r(C5312OooO0oo oooO0oo) {
        synchronized (this.lock) {
            try {
                if (this.currentSnackbar != oooO0oo) {
                    if (this.nextSnackbar == oooO0oo) {
                    }
                }
                HISPj7KHQ7(oooO0oo, 2);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean HISPj7KHQ7(C5312OooO0oo oooO0oo, int i) {
        C5311OooO0oO oooO0oO = (C5311OooO0oO) oooO0oo.HISPj7KHQ7.get();
        if (oooO0oO == null) {
            return false;
        }
        this.handler.removeCallbacksAndMessages(oooO0oo);
        Handler handler2 = C5308OooO0OO.eyd3OXAZgV;
        handler2.sendMessage(handler2.obtainMessage(1, i, 0, ((C5317cWbN6pumKk) oooO0oO).HISPj7KHQ7));
        return true;
    }

    public final void OooO00o(C5311OooO0oO oooO0oO) {
        synchronized (this.lock) {
            try {
                if (R7N8DF4OVS(oooO0oO)) {
                    C5312OooO0oo oooO0oo = this.currentSnackbar;
                    if (oooO0oo.eyd3OXAZgV) {
                        oooO0oo.eyd3OXAZgV = false;
                        OooO0O0(oooO0oo);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void OooO0O0(C5312OooO0oo oooO0oo) {
        int i = oooO0oo.Wja3o2vx62;
        if (i != -2) {
            if (i <= 0) {
                i = i == -1 ? 1500 : LONG_DURATION_MS;
            }
            this.handler.removeCallbacksAndMessages(oooO0oo);
            Handler handler2 = this.handler;
            handler2.sendMessageDelayed(Message.obtain(handler2, 0, oooO0oo), (long) i);
        }
    }

    public final void OooO0OO(int i, C5311OooO0oO oooO0oO) {
        synchronized (this.lock) {
            try {
                if (R7N8DF4OVS(oooO0oO)) {
                    C5312OooO0oo oooO0oo = this.currentSnackbar;
                    oooO0oo.Wja3o2vx62 = i;
                    this.handler.removeCallbacksAndMessages(oooO0oo);
                    OooO0O0(this.currentSnackbar);
                    return;
                }
                C5312OooO0oo oooO0oo2 = this.nextSnackbar;
                if (oooO0oo2 == null || oooO0oO == null || oooO0oo2.HISPj7KHQ7.get() != oooO0oO) {
                    this.nextSnackbar = new C5312OooO0oo(i, oooO0oO);
                } else {
                    this.nextSnackbar.Wja3o2vx62 = i;
                }
                C5312OooO0oo oooO0oo3 = this.currentSnackbar;
                if (oooO0oo3 == null || !HISPj7KHQ7(oooO0oo3, 4)) {
                    this.currentSnackbar = null;
                    OooO0Oo();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void OooO0Oo() {
        C5312OooO0oo oooO0oo = this.nextSnackbar;
        if (oooO0oo != null) {
            this.currentSnackbar = oooO0oo;
            this.nextSnackbar = null;
            C5311OooO0oO oooO0oO = (C5311OooO0oO) oooO0oo.HISPj7KHQ7.get();
            if (oooO0oO != null) {
                Handler handler2 = C5308OooO0OO.eyd3OXAZgV;
                handler2.sendMessage(handler2.obtainMessage(0, ((C5317cWbN6pumKk) oooO0oO).HISPj7KHQ7));
                return;
            }
            this.currentSnackbar = null;
        }
    }

    public final void OyIbF7L6XB(C5311OooO0oO oooO0oO) {
        synchronized (this.lock) {
            try {
                if (R7N8DF4OVS(oooO0oO)) {
                    C5312OooO0oo oooO0oo = this.currentSnackbar;
                    if (!oooO0oo.eyd3OXAZgV) {
                        oooO0oo.eyd3OXAZgV = true;
                        this.handler.removeCallbacksAndMessages(oooO0oo);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean R7N8DF4OVS(C5311OooO0oO oooO0oO) {
        C5312OooO0oo oooO0oo = this.currentSnackbar;
        return (oooO0oo == null || oooO0oO == null || oooO0oo.HISPj7KHQ7.get() != oooO0oO) ? false : true;
    }

    public final void SJowARcXwM(C5311OooO0oO oooO0oO) {
        synchronized (this.lock) {
            try {
                if (R7N8DF4OVS(oooO0oO)) {
                    OooO0O0(this.currentSnackbar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void Wja3o2vx62(int i, C5311OooO0oO oooO0oO) {
        synchronized (this.lock) {
            try {
                if (R7N8DF4OVS(oooO0oO)) {
                    HISPj7KHQ7(this.currentSnackbar, i);
                } else {
                    C5312OooO0oo oooO0oo = this.nextSnackbar;
                    if (!(oooO0oo == null || oooO0oO == null || oooO0oo.HISPj7KHQ7.get() != oooO0oO)) {
                        HISPj7KHQ7(this.nextSnackbar, i);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void cWbN6pumKk(C5311OooO0oO oooO0oO) {
        synchronized (this.lock) {
            try {
                if (R7N8DF4OVS(oooO0oO)) {
                    this.currentSnackbar = null;
                    if (this.nextSnackbar != null) {
                        OooO0Oo();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
