package oOOO0O0O.o00o0Oo;

import androidx.lifecycle.MutableLiveData;
import androidx.work.impl.utils.futures.Wja3o2vx62;
import oOOO0O0O.o00o0Oo0.C2832OooOO0O;
import oOOO0O0O.o00o0Oo0.C2834OooOOO;
import oOOO0O0O.o00o0Oo0.C2835OooOOO0;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;

/* renamed from: oOOO0O0O.o00o0Oo.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C2814R7N8DF4OVS implements C2834OooOOO {
    private final Wja3o2vx62 mOperationFuture = new Object();
    private final MutableLiveData<C8252OooO0OO> mOperationState = new MutableLiveData<>();

    /* JADX WARNING: type inference failed for: r0v1, types: [androidx.work.impl.utils.futures.Wja3o2vx62, java.lang.Object] */
    public C2814R7N8DF4OVS() {
        HISPj7KHQ7(C2834OooOOO.Wja3o2vx62);
    }

    public final void HISPj7KHQ7(C8252OooO0OO oooO0OO) {
        this.mOperationState.postValue(oooO0OO);
        if (oooO0OO instanceof C2835OooOOO0) {
            this.mOperationFuture.OooO00o((C2835OooOOO0) oooO0OO);
        } else if (oooO0OO instanceof C2832OooOO0O) {
            this.mOperationFuture.OooO0O0(((C2832OooOO0O) oooO0OO).OooOoo0());
        }
    }
}
