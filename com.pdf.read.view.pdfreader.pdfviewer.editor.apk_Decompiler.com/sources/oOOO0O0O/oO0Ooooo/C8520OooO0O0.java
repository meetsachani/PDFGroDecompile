package oOOO0O0O.oO0oOooo;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.HISPj7KHQ7;
import kotlinx.coroutines.internal.UndeliveredElementException;
import kotlinx.coroutines.internal.Wja3o2vx62;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8256OooO0oO;
import oOOO0O0O.oO0oo0O0.C8586R7N8DF4OVS;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oOooo.OooO0O0  reason: case insensitive filesystem */
public final class C8520OooO0O0 extends HISPj7KHQ7 {
    private final int capacity;
    @NotNull
    private final BufferOverflow onBufferOverflow;

    public C8520OooO0O0(int i, BufferOverflow bufferOverflow, Function1 function1) {
        super(function1, i);
        this.capacity = i;
        this.onBufferOverflow = bufferOverflow;
        if (bufferOverflow == BufferOverflow.SUSPEND) {
            throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + C8256OooO0oO.Wja3o2vx62(HISPj7KHQ7.class).getSimpleName() + " instead").toString());
        } else if (i < 1) {
            throw new IllegalArgumentException(OooOOO0.SJowARcXwM("Buffered channel capacity must be at least 1, but ", i, " was specified").toString());
        }
    }

    public final Object OooO0Oo(Object obj, C9872eyd3OXAZgV eyd3oxazgv) {
        UndeliveredElementException eyd3OXAZgV;
        Object Oooo0oO = Oooo0oO(obj, true);
        if (!(Oooo0oO instanceof C8532cWbN6pumKk)) {
            return Unit.INSTANCE;
        }
        C8528OyIbF7L6XB.Wja3o2vx62((C8530SJowARcXwM) Oooo0oO);
        Function1 function1 = this.o0000OO0;
        if (function1 == null || (eyd3OXAZgV = Wja3o2vx62.eyd3OXAZgV(function1, obj, (UndeliveredElementException) null)) == null) {
            throw OooOo0();
        }
        C6887OooO0oo.OooO0O0(eyd3OXAZgV, OooOo0());
        throw eyd3OXAZgV;
    }

    public final boolean OooOoO() {
        return this.onBufferOverflow == BufferOverflow.DROP_OLDEST;
    }

    public final void Oooo00O(Object obj, C8586R7N8DF4OVS r7n8df4ovs) {
        Object Oooo0oO = Oooo0oO(obj, false);
        if (!(Oooo0oO instanceof C8530SJowARcXwM)) {
            Unit unit = (Unit) Oooo0oO;
            r7n8df4ovs.eyd3OXAZgV(Unit.INSTANCE);
        } else if (Oooo0oO instanceof C8532cWbN6pumKk) {
            C8528OyIbF7L6XB.Wja3o2vx62((C8530SJowARcXwM) Oooo0oO);
            r7n8df4ovs.eyd3OXAZgV(C8533eyd3OXAZgV.OooO0oo());
        } else {
            throw new IllegalStateException("unreachable".toString());
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:68:?, code lost:
        return kotlin.Unit.INSTANCE;
     */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0089  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x00ed A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object Oooo0oO(java.lang.Object r19, boolean r20) {
        /*
            r18 = this;
            r8 = r18
            kotlinx.coroutines.channels.BufferOverflow r0 = r8.onBufferOverflow
            kotlinx.coroutines.channels.BufferOverflow r1 = kotlinx.coroutines.channels.BufferOverflow.DROP_LATEST
            r9 = 0
            r10 = 1
            if (r0 != r1) goto L_0x002d
            java.lang.Object r0 = super.SJowARcXwM(r19)
            boolean r1 = r0 instanceof oOOO0O0O.oO0oOooo.C8530SJowARcXwM
            r1 = r1 ^ r10
            if (r1 != 0) goto L_0x00f1
            boolean r1 = r0 instanceof oOOO0O0O.oO0oOooo.C8532cWbN6pumKk
            if (r1 == 0) goto L_0x0019
            goto L_0x00f1
        L_0x0019:
            if (r20 == 0) goto L_0x0029
            kotlin.jvm.functions.Function1 r0 = r8.o0000OO0
            if (r0 == 0) goto L_0x0029
            r11 = r19
            kotlinx.coroutines.internal.UndeliveredElementException r0 = kotlinx.coroutines.internal.Wja3o2vx62.eyd3OXAZgV(r0, r11, r9)
            if (r0 != 0) goto L_0x0028
            goto L_0x0029
        L_0x0028:
            throw r0
        L_0x0029:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            goto L_0x00f1
        L_0x002d:
            r11 = r19
            oOOO0O0O.oO0oo00O.OooOOOo r12 = oOOO0O0O.oO0oOooo.C8533eyd3OXAZgV.Wja3o2vx62
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = kotlinx.coroutines.channels.HISPj7KHQ7.sendSegment$volatile$FU
            java.lang.Object r0 = r0.get(r8)
            oOOO0O0O.oO0oOooo.OooO00o r0 = (oOOO0O0O.oO0oOooo.C8519OooO00o) r0
        L_0x003b:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r1 = kotlinx.coroutines.channels.HISPj7KHQ7.sendersAndCloseStatus$volatile$FU
            long r1 = r1.getAndIncrement(r8)
            r3 = 1152921504606846975(0xfffffffffffffff, double:1.2882297539194265E-231)
            long r13 = r1 & r3
            r3 = 0
            boolean r15 = r8.OooOo(r1, r3)
            int r1 = oOOO0O0O.oO0oOooo.C8533eyd3OXAZgV.HISPj7KHQ7
            long r6 = (long) r1
            long r1 = r13 / r6
            long r3 = r13 % r6
            int r4 = (int) r3
            long r9 = r0.o0000OO0
            int r3 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
            if (r3 == 0) goto L_0x0076
            oOOO0O0O.oO0oOooo.OooO00o r1 = kotlinx.coroutines.channels.HISPj7KHQ7.eyd3OXAZgV(r8, r1, r0)
            if (r1 != 0) goto L_0x0074
            if (r15 == 0) goto L_0x0071
            java.lang.Throwable r0 = r18.OooOo0()
            oOOO0O0O.oO0oOooo.cWbN6pumKk r1 = new oOOO0O0O.oO0oOooo.cWbN6pumKk
            r1.<init>(r0)
        L_0x006e:
            r0 = r1
            goto L_0x00f1
        L_0x0071:
            r9 = 0
            r10 = 1
            goto L_0x003b
        L_0x0074:
            r9 = r1
            goto L_0x0077
        L_0x0076:
            r9 = r0
        L_0x0077:
            r0 = r18
            r1 = r9
            r2 = r4
            r3 = r19
            r10 = r4
            r4 = r13
            r16 = r6
            r6 = r12
            r7 = r15
            int r0 = kotlinx.coroutines.channels.HISPj7KHQ7.OooOO0O(r0, r1, r2, r3, r4, r6, r7)
            if (r0 == 0) goto L_0x00ed
            r1 = 1
            if (r0 == r1) goto L_0x00ea
            r2 = 2
            if (r0 == r2) goto L_0x00c1
            r2 = 3
            if (r0 == r2) goto L_0x00b5
            r2 = 4
            if (r0 == r2) goto L_0x00a0
            r2 = 5
            if (r0 == r2) goto L_0x0099
            goto L_0x009c
        L_0x0099:
            r9.Wja3o2vx62()
        L_0x009c:
            r10 = r1
            r0 = r9
            r9 = 0
            goto L_0x003b
        L_0x00a0:
            long r0 = r18.OooOo00()
            int r0 = (r13 > r0 ? 1 : (r13 == r0 ? 0 : -1))
            if (r0 >= 0) goto L_0x00ab
            r9.Wja3o2vx62()
        L_0x00ab:
            java.lang.Throwable r0 = r18.OooOo0()
            oOOO0O0O.oO0oOooo.cWbN6pumKk r1 = new oOOO0O0O.oO0oOooo.cWbN6pumKk
            r1.<init>(r0)
            goto L_0x006e
        L_0x00b5:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "unexpected"
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x00c1:
            if (r15 == 0) goto L_0x00d0
            r9.OooO0OO()
            java.lang.Throwable r0 = r18.OooOo0()
            oOOO0O0O.oO0oOooo.cWbN6pumKk r1 = new oOOO0O0O.oO0oOooo.cWbN6pumKk
            r1.<init>(r0)
            goto L_0x006e
        L_0x00d0:
            boolean r0 = r12 instanceof oOOO0O0O.oO0oOoO0.o000000
            if (r0 == 0) goto L_0x00d8
            r0 = r12
            oOOO0O0O.oO0oOoO0.o000000 r0 = (oOOO0O0O.oO0oOoO0.o000000) r0
            goto L_0x00d9
        L_0x00d8:
            r0 = 0
        L_0x00d9:
            if (r0 == 0) goto L_0x00de
            kotlinx.coroutines.channels.HISPj7KHQ7.OooO0OO(r8, r0, r9, r10)
        L_0x00de:
            long r0 = r9.o0000OO0
            long r0 = r0 * r16
            long r2 = (long) r10
            long r0 = r0 + r2
            r8.OooOOOO(r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            goto L_0x00f1
        L_0x00ea:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            goto L_0x00f1
        L_0x00ed:
            r9.Wja3o2vx62()
            goto L_0x00ea
        L_0x00f1:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO0oOooo.C8520OooO0O0.Oooo0oO(java.lang.Object, boolean):java.lang.Object");
    }

    public final Object SJowARcXwM(Object obj) {
        return Oooo0oO(obj, false);
    }
}
