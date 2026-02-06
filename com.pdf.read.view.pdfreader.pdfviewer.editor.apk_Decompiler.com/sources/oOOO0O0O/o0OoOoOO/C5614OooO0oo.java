package oOOO0O0O.o0oOOOoo;

import oOOO0O0O.o00OoOO0.OooO;

/* renamed from: oOOO0O0O.o0oOOOoo.OooO0oo  reason: case insensitive filesystem */
public final class C5614OooO0oo extends C5611OooO0o {
    public final /* synthetic */ Object o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C5614OooO0oo(Object obj, int i) {
        this.o0000OO0 = i;
        this.o0000OO = obj;
    }

    public final void HISPj7KHQ7() {
        switch (this.o0000OO0) {
            case 0:
                synchronized (((C5615OooOO0) this.o0000OO).zzg) {
                    try {
                        if (((C5615OooOO0) this.o0000OO).zzl.get() > 0) {
                            if (((C5615OooOO0) this.o0000OO).zzl.decrementAndGet() > 0) {
                                ((C5615OooOO0) this.o0000OO).zzc.DxDJysLV5r("Leaving the connection open for other ongoing calls.", new Object[0]);
                                return;
                            }
                        }
                        C5615OooOO0 oooOO0 = (C5615OooOO0) this.o0000OO;
                        if (oooOO0.zzn != null) {
                            oooOO0.zzc.DxDJysLV5r("Unbind from service.", new Object[0]);
                            C5615OooOO0 oooOO02 = (C5615OooOO0) this.o0000OO;
                            oooOO02.zzb.unbindService(oooOO02.zzm);
                            ((C5615OooOO0) this.o0000OO).zzh = false;
                            ((C5615OooOO0) this.o0000OO).zzn = null;
                            ((C5615OooOO0) this.o0000OO).zzm = null;
                        }
                        ((C5615OooOO0) this.o0000OO).OooOO0O();
                        return;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            default:
                OooO oooO = (OooO) this.o0000OO;
                C5615OooOO0.OooO0oo((C5615OooOO0) oooO.o0000OO);
                C5615OooOO0 oooOO03 = (C5615OooOO0) oooO.o0000OO;
                oooOO03.zzn = null;
                oooOO03.zzh = false;
                return;
        }
    }
}
