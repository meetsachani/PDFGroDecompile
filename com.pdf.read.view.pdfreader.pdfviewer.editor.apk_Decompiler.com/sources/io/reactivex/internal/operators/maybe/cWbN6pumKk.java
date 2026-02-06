package io.reactivex.internal.operators.maybe;

import oOOO0O0O.o0ooOO.C3471R7N8DF4OVS;
import oOOO0O0O.oO0OOO0.C7783OooO0O0;
import oOOO0O0O.oO0OOO0.C7784OooO0OO;
import oOOO0O0O.oO0OOO0.C7798OyIbF7L6XB;
import oOOO0O0O.oO0OOo0.C7867SJowARcXwM;
import oOOO0O0O.oO0Oo0O.C7904R7N8DF4OVS;

public final class cWbN6pumKk extends C7798OyIbF7L6XB {
    public final C7867SJowARcXwM o0000OO;
    public final C7784OooO0OO[] o0000OO0;

    public cWbN6pumKk(C7784OooO0OO[] oooO0OOArr, C3471R7N8DF4OVS r7n8df4ovs) {
        this.o0000OO0 = oooO0OOArr;
        this.o0000OO = r7n8df4ovs;
    }

    public final void eyd3OXAZgV(C7783OooO0O0 oooO0O0) {
        C7784OooO0OO[] oooO0OOArr = this.o0000OO0;
        int length = oooO0OOArr.length;
        if (length == 1) {
            ((C7798OyIbF7L6XB) oooO0OOArr[0]).Wja3o2vx62(new C7904R7N8DF4OVS(oooO0O0, new C3471R7N8DF4OVS(this, 12), 1));
            return;
        }
        MaybeZipArray$ZipCoordinator maybeZipArray$ZipCoordinator = new MaybeZipArray$ZipCoordinator(oooO0O0, length, this.o0000OO);
        oooO0O0.onSubscribe(maybeZipArray$ZipCoordinator);
        for (int i = 0; i < length && !maybeZipArray$ZipCoordinator.isDisposed(); i++) {
            C7784OooO0OO oooO0OO = oooO0OOArr[i];
            if (oooO0OO == null) {
                maybeZipArray$ZipCoordinator.innerError(new NullPointerException("One of the sources is null"), i);
                return;
            }
            ((C7798OyIbF7L6XB) oooO0OO).Wja3o2vx62(maybeZipArray$ZipCoordinator.observers[i]);
        }
    }
}
