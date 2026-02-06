package kotlinx.coroutines.sync;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import oOOO0O0O.oO0oOoO0.C8347OooO0O0;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;
import oOOO0O0O.oO0oo00O.C8569OooOOOo;
import oOOO0O0O.oO0oo0O0.C8586R7N8DF4OVS;
import oOOO0O0O.oO0oo0OO.C8593HISPj7KHQ7;
import oOOO0O0O.oO0oo0OO.C8596eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;

public final class Wja3o2vx62 extends eyd3OXAZgV implements C8593HISPj7KHQ7 {
    /* access modifiers changed from: private */
    public static final /* synthetic */ AtomicReferenceFieldUpdater owner$volatile$FU = AtomicReferenceFieldUpdater.newUpdater(Wja3o2vx62.class, Object.class, "owner$volatile");
    @NotNull
    private final Function3<C8586R7N8DF4OVS, Object, Object, Function1<Throwable, Unit>> onSelectCancellationUnlockConstructor;
    private volatile /* synthetic */ Object owner$volatile;

    public Wja3o2vx62(boolean z) {
        super(1, z ? 1 : 0);
        this.owner$volatile = z ? null : C8596eyd3OXAZgV.NO_OWNER;
        this.onSelectCancellationUnlockConstructor = new MutexImpl$onSelectCancellationUnlockConstructor$1(this);
    }

    public final boolean DxDJysLV5r() {
        return SJowARcXwM() == 0;
    }

    public final int OooO0Oo(Object obj) {
        while (DxDJysLV5r()) {
            Object obj2 = owner$volatile$FU.get(this);
            if (obj2 != C8596eyd3OXAZgV.NO_OWNER) {
                return obj2 == obj ? 1 : 2;
            }
        }
        return 0;
    }

    public final void OyIbF7L6XB(Object obj) {
        while (DxDJysLV5r()) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = owner$volatile$FU;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 != C8596eyd3OXAZgV.NO_OWNER) {
                if (obj2 == obj || obj == null) {
                    C8569OooOOOo Wja3o2vx62 = C8596eyd3OXAZgV.NO_OWNER;
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, Wja3o2vx62)) {
                        if (atomicReferenceFieldUpdater.get(this) != obj2) {
                        }
                    }
                    OooO00o();
                    return;
                }
                throw new IllegalStateException(("This mutex is locked by " + obj2 + ", but " + obj + " is expected").toString());
            }
        }
        throw new IllegalStateException("This mutex is not locked".toString());
    }

    public final Object Wja3o2vx62(Object obj, C9872eyd3OXAZgV eyd3oxazgv) {
        if (eyd3OXAZgV(obj)) {
            return Unit.INSTANCE;
        }
        C8347OooO0O0 Oooo000 = C8275HISPj7KHQ7.Oooo000(C8275HISPj7KHQ7.Oooo0o0(eyd3oxazgv));
        try {
            BsUTWEAMAI(new HISPj7KHQ7(this, Oooo000, obj));
            Object OooO = Oooo000.OooO();
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (OooO != coroutineSingletons) {
                OooO = Unit.INSTANCE;
            }
            return OooO == coroutineSingletons ? OooO : Unit.INSTANCE;
        } catch (Throwable th) {
            Oooo000.OooOo00();
            throw th;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:0:0x0000 A[LOOP_START, MTH_ENTER_BLOCK] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean eyd3OXAZgV(java.lang.Object r5) {
        /*
            r4 = this;
        L_0x0000:
            boolean r0 = r4.OooO0O0()
            r1 = 2
            r2 = 0
            r3 = 1
            if (r0 == 0) goto L_0x0010
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = owner$volatile$FU
            r0.set(r4, r5)
            r0 = r2
            goto L_0x001e
        L_0x0010:
            if (r5 != 0) goto L_0x0014
        L_0x0012:
            r0 = r3
            goto L_0x001e
        L_0x0014:
            int r0 = r4.OooO0Oo(r5)
            if (r0 == r3) goto L_0x001d
            if (r0 == r1) goto L_0x0012
            goto L_0x0000
        L_0x001d:
            r0 = r1
        L_0x001e:
            if (r0 == 0) goto L_0x0048
            if (r0 == r3) goto L_0x0049
            if (r0 == r1) goto L_0x0030
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "unexpected"
            java.lang.String r0 = r0.toString()
            r5.<init>(r0)
            throw r5
        L_0x0030:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "This mutex is already locked by the specified owner: "
            r1.<init>(r2)
            r1.append(r5)
            java.lang.String r5 = r1.toString()
            java.lang.String r5 = r5.toString()
            r0.<init>(r5)
            throw r0
        L_0x0048:
            r2 = r3
        L_0x0049:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.sync.Wja3o2vx62.eyd3OXAZgV(java.lang.Object):boolean");
    }

    public final String toString() {
        return "Mutex@" + C8368OooOo0o.OooOooo(this) + "[isLocked=" + DxDJysLV5r() + ",owner=" + owner$volatile$FU.get(this) + ']';
    }
}
