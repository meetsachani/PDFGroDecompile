package androidx.compose.runtime;

import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import oOOO0O0O.oO0oOoO0.C8347OooO0O0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class OyIbF7L6XB {
    private boolean _isOpen = true;
    /* access modifiers changed from: private */
    public List<C9872eyd3OXAZgV<Unit>> awaiters = new ArrayList();
    /* access modifiers changed from: private */
    public final Object lock = new Object();
    private List<C9872eyd3OXAZgV<Unit>> spareList = new ArrayList();

    public final void BsUTWEAMAI() {
        boolean z;
        synchronized (this.lock) {
            try {
                synchronized (this.lock) {
                    z = this._isOpen;
                }
                if (!z) {
                    List<C9872eyd3OXAZgV<Unit>> list = this.awaiters;
                    this.awaiters = this.spareList;
                    this.spareList = list;
                    this._isOpen = true;
                    int size = list.size();
                    for (int i = 0; i < size; i++) {
                        list.get(i).resumeWith(Result.m4391constructorimpl(Unit.INSTANCE));
                    }
                    list.clear();
                    Unit unit = Unit.INSTANCE;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void DxDJysLV5r() {
        synchronized (this.lock) {
            this._isOpen = false;
            Unit unit = Unit.INSTANCE;
        }
    }

    public final Object eyd3OXAZgV(C9872eyd3OXAZgV eyd3oxazgv) {
        boolean z;
        synchronized (this.lock) {
            z = this._isOpen;
        }
        if (z) {
            return Unit.INSTANCE;
        }
        C8347OooO0O0 oooO0O0 = new C8347OooO0O0(1, C8275HISPj7KHQ7.Oooo0o0(eyd3oxazgv));
        oooO0O0.OooOO0();
        synchronized (this.lock) {
            this.awaiters.add(oooO0O0);
        }
        oooO0O0.cWbN6pumKk(new Latch$await$2$2(this, oooO0O0));
        Object OooO = oooO0O0.OooO();
        return OooO == CoroutineSingletons.COROUTINE_SUSPENDED ? OooO : Unit.INSTANCE;
    }
}
