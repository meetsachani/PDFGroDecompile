package oOOO0O0O.o0O0Oo;

import com.bytedance.sdk.component.Da.Is.Is;
import com.bytedance.sdk.component.utils.zN;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.lang.ref.WeakReference;
import oOOO0O0O.o0O0OOO0.Wja3o2vx62;

/* renamed from: oOOO0O0O.o0O0Oo.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C3803HISPj7KHQ7 implements Runnable {
    public final /* synthetic */ C3801BsUTWEAMAI o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C3803HISPj7KHQ7(C3801BsUTWEAMAI bsUTWEAMAI, int i) {
        this.o0000OO0 = i;
        this.o0000OO = bsUTWEAMAI;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                C3801BsUTWEAMAI bsUTWEAMAI = this.o0000OO;
                if (bsUTWEAMAI.nO == null) {
                    try {
                        C3807OooO0Oo unused = bsUTWEAMAI.nO = new C3809OooO0oO();
                    } catch (Throwable th) {
                        th.getMessage();
                    }
                    if (bsUTWEAMAI.nO != null) {
                        C3807OooO0Oo unused2 = bsUTWEAMAI.nO;
                        String unused3 = bsUTWEAMAI.SSI = "0";
                        ((C3808OooO0o0) bsUTWEAMAI.nO).OyIbF7L6XB(bsUTWEAMAI);
                        ((C3808OooO0o0) bsUTWEAMAI.nO).OooO0O0(bsUTWEAMAI);
                        ((C3808OooO0o0) bsUTWEAMAI.nO).R7N8DF4OVS(bsUTWEAMAI);
                        ((C3808OooO0o0) bsUTWEAMAI.nO).cWbN6pumKk(bsUTWEAMAI);
                        ((C3808OooO0o0) bsUTWEAMAI.nO).OooO00o(bsUTWEAMAI);
                        ((C3808OooO0o0) bsUTWEAMAI.nO).BsUTWEAMAI(bsUTWEAMAI);
                        ((C3808OooO0o0) bsUTWEAMAI.nO).SJowARcXwM(bsUTWEAMAI);
                        try {
                            ((C3809OooO0oO) bsUTWEAMAI.nO).OooOO0();
                        } catch (Throwable unused4) {
                        }
                        boolean unused5 = bsUTWEAMAI.PLq = false;
                        return;
                    }
                    return;
                }
                return;
            case 1:
                C3801BsUTWEAMAI bsUTWEAMAI2 = this.o0000OO;
                if (bsUTWEAMAI2.bTR() && bsUTWEAMAI2.nO != null) {
                    try {
                        ((C3809OooO0oO) bsUTWEAMAI2.nO).OooOoO0();
                        for (WeakReference weakReference : bsUTWEAMAI2.Eq) {
                            if (!(weakReference == null || weakReference.get() == null)) {
                                ((Wja3o2vx62) weakReference.get()).eV(bsUTWEAMAI2);
                            }
                        }
                        int unused6 = bsUTWEAMAI2.Bm = 206;
                        return;
                    } catch (Throwable th2) {
                        th2.getMessage();
                        return;
                    }
                } else {
                    return;
                }
            case 2:
                C3801BsUTWEAMAI bsUTWEAMAI3 = this.o0000OO;
                if (bsUTWEAMAI3.YWK != null) {
                    bsUTWEAMAI3.YWK.sendEmptyMessage(101);
                    return;
                }
                return;
            case 3:
                C3801BsUTWEAMAI bsUTWEAMAI4 = this.o0000OO;
                if (bsUTWEAMAI4.YWK != null) {
                    bsUTWEAMAI4.YWK.sendEmptyMessage(101);
                    return;
                }
                return;
            case 4:
                C3801BsUTWEAMAI bsUTWEAMAI5 = this.o0000OO;
                if (bsUTWEAMAI5.YWK != null) {
                    bsUTWEAMAI5.YWK.sendEmptyMessage(104);
                    return;
                }
                return;
            case 5:
                C3801BsUTWEAMAI bsUTWEAMAI6 = this.o0000OO;
                if (bsUTWEAMAI6.nO != null) {
                    long uQ = bsUTWEAMAI6.uQ();
                    if (uQ > 0 && bsUTWEAMAI6.rJU() && bsUTWEAMAI6.Dv != Long.MIN_VALUE) {
                        try {
                            if (bsUTWEAMAI6.Dv == uQ) {
                                if (!bsUTWEAMAI6.uQ && bsUTWEAMAI6.ySz >= 400) {
                                    bsUTWEAMAI6.SJowARcXwM(IronSourceError.ERROR_NT_LOAD_AFTER_LONG_INITIATION);
                                    boolean unused7 = bsUTWEAMAI6.uQ = true;
                                }
                                long unused8 = bsUTWEAMAI6.ySz = bsUTWEAMAI6.ySz + ((long) bsUTWEAMAI6.by);
                            } else {
                                if (bsUTWEAMAI6.uQ) {
                                    long unused9 = bsUTWEAMAI6.ID = bsUTWEAMAI6.ID + bsUTWEAMAI6.ySz;
                                    bsUTWEAMAI6.SJowARcXwM(IronSourceError.ERROR_NT_INIT_FAILED_AFTER_LOAD);
                                    long unused10 = bsUTWEAMAI6.ID;
                                    int unused11 = bsUTWEAMAI6.bTR;
                                }
                                long unused12 = bsUTWEAMAI6.ySz = 0;
                                boolean unused13 = bsUTWEAMAI6.uQ = false;
                            }
                        } catch (Throwable th3) {
                            th3.getMessage();
                        }
                    }
                    if (bsUTWEAMAI6.YWK() > 0) {
                        if (bsUTWEAMAI6.Dv != uQ) {
                            C3801BsUTWEAMAI.Is(bsUTWEAMAI6, uQ, bsUTWEAMAI6.YWK());
                        }
                        long unused14 = bsUTWEAMAI6.Dv = uQ;
                    }
                    if (bsUTWEAMAI6.vDE()) {
                        C3801BsUTWEAMAI.Is(bsUTWEAMAI6, bsUTWEAMAI6.YWK(), bsUTWEAMAI6.YWK());
                        return;
                    } else if (bsUTWEAMAI6.YWK != null) {
                        bsUTWEAMAI6.YWK.postDelayed(this, (long) bsUTWEAMAI6.by);
                        return;
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            case 6:
                C3801BsUTWEAMAI bsUTWEAMAI7 = this.o0000OO;
                if (bsUTWEAMAI7.YWK != null && bsUTWEAMAI7.YWK.getLooper() != null) {
                    try {
                        Is.Is().Is(bsUTWEAMAI7.YWK);
                        zN unused15 = bsUTWEAMAI7.YWK = null;
                        return;
                    } catch (Throwable unused16) {
                        return;
                    }
                } else {
                    return;
                }
            default:
                C3801BsUTWEAMAI bsUTWEAMAI8 = this.o0000OO;
                try {
                    ((C3809OooO0oO) bsUTWEAMAI8.nO).OooO0oo();
                    int unused17 = bsUTWEAMAI8.Bm = 207;
                    boolean unused18 = bsUTWEAMAI8.jT = false;
                    return;
                } catch (Throwable unused19) {
                    return;
                }
        }
    }
}
