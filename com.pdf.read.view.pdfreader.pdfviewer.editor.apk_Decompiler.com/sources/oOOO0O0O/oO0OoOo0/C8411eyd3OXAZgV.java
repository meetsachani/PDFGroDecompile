package oOOO0O0O.oO0oOoO0;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;
import kotlin.Unit;
import oOOO0O0O.oO0oo00O.C8569OooOOOo;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oOoO0.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C8411eyd3OXAZgV extends C8398Ooooo0o {
    private static final /* synthetic */ AtomicReferenceFieldUpdater _disposer$volatile$FU = AtomicReferenceFieldUpdater.newUpdater(C8411eyd3OXAZgV.class, Object.class, "_disposer$volatile");
    private volatile /* synthetic */ Object _disposer$volatile;
    @NotNull
    private final C8346OooO00o continuation;
    public C8378Oooo000 o0000OO;
    public final /* synthetic */ C8342BsUTWEAMAI o0000OOO;

    public C8411eyd3OXAZgV(C8342BsUTWEAMAI bsUTWEAMAI, C8347OooO0O0 oooO0O0) {
        this.o0000OOO = bsUTWEAMAI;
        this.continuation = oooO0O0;
    }

    public final void OooO0o(C8343DxDJysLV5r dxDJysLV5r) {
        _disposer$volatile$FU.set(this, dxDJysLV5r);
    }

    public final void OooO0o0(Throwable th) {
        if (th != null) {
            C8569OooOOOo OooO0OO = this.continuation.OooO0OO(th);
            if (OooO0OO != null) {
                this.continuation.OooOoo0(OooO0OO);
                C8343DxDJysLV5r dxDJysLV5r = (C8343DxDJysLV5r) _disposer$volatile$FU.get(this);
                if (dxDJysLV5r != null) {
                    dxDJysLV5r.R7N8DF4OVS();
                    return;
                }
                return;
            }
            return;
        }
        AtomicIntegerFieldUpdater Wja3o2vx62 = C8342BsUTWEAMAI.notCompletedCount$volatile$FU;
        C8342BsUTWEAMAI bsUTWEAMAI = this.o0000OOO;
        if (Wja3o2vx62.decrementAndGet(bsUTWEAMAI) == 0) {
            C8346OooO00o oooO00o = this.continuation;
            C8370OooOoO0[] HISPj7KHQ7 = bsUTWEAMAI.deferreds;
            ArrayList arrayList = new ArrayList(HISPj7KHQ7.length);
            for (C8370OooOoO0 OyIbF7L6XB : HISPj7KHQ7) {
                arrayList.add(OyIbF7L6XB.OyIbF7L6XB());
            }
            oooO00o.resumeWith(Result.m4391constructorimpl(arrayList));
        }
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        OooO0o0((Throwable) obj);
        return Unit.INSTANCE;
    }
}
