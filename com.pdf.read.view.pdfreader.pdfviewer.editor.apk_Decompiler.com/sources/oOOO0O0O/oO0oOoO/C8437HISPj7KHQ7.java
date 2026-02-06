package oOOO0O0O.oO0oOoo;

import java.util.Arrays;
import kotlin.Result;
import kotlin.Unit;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.C7028OooOOoo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO0oOoo.HISPj7KHQ7  reason: case insensitive filesystem */
public abstract class C8437HISPj7KHQ7 {
    @Nullable
    private C8439OooO0o0 _subscriptionCount;
    /* access modifiers changed from: private */
    public int nCollectors;
    private int nextIndex;
    /* access modifiers changed from: private */
    @Nullable
    public C8441eyd3OXAZgV[] slots;

    public final int OooO00o() {
        return this.nCollectors;
    }

    public final C8441eyd3OXAZgV[] OooO0O0() {
        return this.slots;
    }

    /* JADX WARNING: type inference failed for: r0v3, types: [kotlinx.coroutines.flow.OooOOoo, oOOO0O0O.oO0oOoo.OooO0o0] */
    public final C8439OooO0o0 OooO0OO() {
        C8439OooO0o0 oooO0o0;
        synchronized (this) {
            C8439OooO0o0 oooO0o02 = this._subscriptionCount;
            oooO0o0 = oooO0o02;
            if (oooO0o02 == null) {
                int i = this.nCollectors;
                ? oooOOoo = new C7028OooOOoo(1, Integer.MAX_VALUE, BufferOverflow.DROP_OLDEST);
                oooOOoo.HISPj7KHQ7(Integer.valueOf(i));
                this._subscriptionCount = oooOOoo;
                oooO0o0 = oooOOoo;
            }
        }
        return oooO0o0;
    }

    public final void OyIbF7L6XB(C8441eyd3OXAZgV eyd3oxazgv) {
        C8439OooO0o0 oooO0o0;
        int i;
        C9872eyd3OXAZgV[] Wja3o2vx62;
        synchronized (this) {
            try {
                int i2 = this.nCollectors - 1;
                this.nCollectors = i2;
                oooO0o0 = this._subscriptionCount;
                if (i2 == 0) {
                    this.nextIndex = 0;
                }
                C8255OooO0o0.OooOO0O(eyd3oxazgv, "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>");
                Wja3o2vx62 = eyd3oxazgv.Wja3o2vx62(this);
            } catch (Throwable th) {
                throw th;
            }
        }
        for (C9872eyd3OXAZgV eyd3oxazgv2 : Wja3o2vx62) {
            if (eyd3oxazgv2 != null) {
                eyd3oxazgv2.resumeWith(Result.m4391constructorimpl(Unit.INSTANCE));
            }
        }
        if (oooO0o0 != null) {
            oooO0o0.OooOo00(-1);
        }
    }

    public final C8441eyd3OXAZgV R7N8DF4OVS() {
        C8441eyd3OXAZgV eyd3oxazgv;
        C8439OooO0o0 oooO0o0;
        synchronized (this) {
            try {
                C8441eyd3OXAZgV[] eyd3oxazgvArr = this.slots;
                if (eyd3oxazgvArr == null) {
                    eyd3oxazgvArr = SJowARcXwM();
                    this.slots = eyd3oxazgvArr;
                } else if (this.nCollectors >= eyd3oxazgvArr.length) {
                    Object[] copyOf = Arrays.copyOf(eyd3oxazgvArr, eyd3oxazgvArr.length * 2);
                    C8255OooO0o0.OooOO0o(copyOf, "copyOf(...)");
                    this.slots = (C8441eyd3OXAZgV[]) copyOf;
                    eyd3oxazgvArr = (C8441eyd3OXAZgV[]) copyOf;
                }
                int i = this.nextIndex;
                do {
                    eyd3oxazgv = eyd3oxazgvArr[i];
                    if (eyd3oxazgv == null) {
                        eyd3oxazgv = cWbN6pumKk();
                        eyd3oxazgvArr[i] = eyd3oxazgv;
                    }
                    i++;
                    if (i >= eyd3oxazgvArr.length) {
                        i = 0;
                    }
                } while (!eyd3oxazgv.HISPj7KHQ7(this));
                this.nextIndex = i;
                this.nCollectors++;
                oooO0o0 = this._subscriptionCount;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (oooO0o0 != null) {
            oooO0o0.OooOo00(1);
        }
        return eyd3oxazgv;
    }

    public abstract C8441eyd3OXAZgV[] SJowARcXwM();

    public abstract C8441eyd3OXAZgV cWbN6pumKk();
}
