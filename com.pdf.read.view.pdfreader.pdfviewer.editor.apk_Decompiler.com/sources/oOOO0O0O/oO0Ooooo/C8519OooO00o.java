package oOOO0O0O.oO0oOooo;

import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.channels.HISPj7KHQ7;
import kotlinx.coroutines.internal.Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.o000000;
import oOOO0O0O.oO0oo00O.C8566OooOOO;
import oOOO0O0O.oO0oo00O.C8569OooOOOo;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO0oOooo.OooO00o  reason: case insensitive filesystem */
public final class C8519OooO00o extends C8566OooOOO {
    @Nullable
    private final HISPj7KHQ7 _channel;
    private final /* synthetic */ AtomicReferenceArray data = new AtomicReferenceArray(C8533eyd3OXAZgV.HISPj7KHQ7 * 2);

    public C8519OooO00o(long j, C8519OooO00o oooO00o, HISPj7KHQ7 hISPj7KHQ7, int i) {
        super(j, oooO00o, i);
        this._channel = hISPj7KHQ7;
    }

    public final Object OooO(int i) {
        return this.data.get((i * 2) + 1);
    }

    public final int OooO00o() {
        return C8533eyd3OXAZgV.HISPj7KHQ7;
    }

    public final void OooO0O0(int i, C9869SJowARcXwM sJowARcXwM) {
        int i2 = C8533eyd3OXAZgV.HISPj7KHQ7;
        boolean z = i >= i2;
        if (z) {
            i -= i2;
        }
        Object OooO0oo = OooO0oo(i);
        while (true) {
            Object OooO = OooO(i);
            if ((OooO instanceof o000000) || (OooO instanceof C8527OooOO0)) {
                if (OooO0o0(i, OooO, z ? C8533eyd3OXAZgV.INTERRUPTED_SEND : C8533eyd3OXAZgV.INTERRUPTED_RCV)) {
                    OooOO0O(i, (Object) null);
                    OooOO0(i, !z);
                    if (z) {
                        HISPj7KHQ7 hISPj7KHQ7 = this._channel;
                        C8255OooO0o0.OooOO0(hISPj7KHQ7);
                        Function1 function1 = hISPj7KHQ7.o0000OO0;
                        if (function1 != null) {
                            Wja3o2vx62.Wja3o2vx62(function1, OooO0oo, sJowARcXwM);
                            return;
                        }
                        return;
                    }
                    return;
                }
            } else if (OooO == C8533eyd3OXAZgV.INTERRUPTED_SEND || OooO == C8533eyd3OXAZgV.INTERRUPTED_RCV) {
                OooOO0O(i, (Object) null);
            } else if (!(OooO == C8533eyd3OXAZgV.RESUMING_BY_EB || OooO == C8533eyd3OXAZgV.RESUMING_BY_RCV)) {
                if (OooO != C8533eyd3OXAZgV.DONE_RCV && OooO != C8533eyd3OXAZgV.Wja3o2vx62 && OooO != C8533eyd3OXAZgV.OooO0oo()) {
                    throw new IllegalStateException(("unexpected state: " + OooO).toString());
                }
                return;
            }
        }
        OooOO0O(i, (Object) null);
        if (z) {
            HISPj7KHQ7 hISPj7KHQ72 = this._channel;
            C8255OooO0o0.OooOO0(hISPj7KHQ72);
            Function1 function12 = hISPj7KHQ72.o0000OO0;
            if (function12 != null) {
                Wja3o2vx62.Wja3o2vx62(function12, OooO0oo, sJowARcXwM);
            }
        }
    }

    public final Object OooO0o(int i, C8569OooOOOo oooOOOo) {
        return this.data.getAndSet((i * 2) + 1, oooOOOo);
    }

    public final boolean OooO0o0(int i, Object obj, Object obj2) {
        AtomicReferenceArray atomicReferenceArray = this.data;
        int i2 = (i * 2) + 1;
        while (!atomicReferenceArray.compareAndSet(i2, obj, obj2)) {
            if (atomicReferenceArray.get(i2) != obj) {
                return false;
            }
        }
        return true;
    }

    public final HISPj7KHQ7 OooO0oO() {
        HISPj7KHQ7 hISPj7KHQ7 = this._channel;
        C8255OooO0o0.OooOO0(hISPj7KHQ7);
        return hISPj7KHQ7;
    }

    public final Object OooO0oo(int i) {
        return this.data.get(i * 2);
    }

    public final void OooOO0(int i, boolean z) {
        if (z) {
            HISPj7KHQ7 hISPj7KHQ7 = this._channel;
            C8255OooO0o0.OooOO0(hISPj7KHQ7);
            hISPj7KHQ7.Oooo0o((this.o0000OO0 * ((long) C8533eyd3OXAZgV.HISPj7KHQ7)) + ((long) i));
        }
        OooO0OO();
    }

    public final void OooOO0O(int i, Object obj) {
        this.data.set(i * 2, obj);
    }

    public final void OooOO0o(int i, Object obj) {
        this.data.set((i * 2) + 1, obj);
    }
}
