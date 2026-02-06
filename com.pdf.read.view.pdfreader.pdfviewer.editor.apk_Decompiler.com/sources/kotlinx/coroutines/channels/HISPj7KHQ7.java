package kotlinx.coroutines.channels;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.internal.UndeliveredElementException;
import kotlinx.coroutines.internal.Wja3o2vx62;
import kotlinx.coroutines.selects.TrySelectDetailedResult;
import kotlinx.coroutines.selects.eyd3OXAZgV;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import oOOO0O0O.oO0oOoO0.C8346OooO00o;
import oOOO0O0O.oO0oOoO0.C8347OooO0O0;
import oOOO0O0O.oO0oOoO0.o000000;
import oOOO0O0O.oO0oOooo.C8515BsUTWEAMAI;
import oOOO0O0O.oO0oOooo.C8519OooO00o;
import oOOO0O0O.oO0oOooo.C8523OooO0o;
import oOOO0O0O.oO0oOooo.C8527OooOO0;
import oOOO0O0O.oO0oOooo.C8528OyIbF7L6XB;
import oOOO0O0O.oO0oOooo.C8531Wja3o2vx62;
import oOOO0O0O.oO0oOooo.C8532cWbN6pumKk;
import oOOO0O0O.oO0oOooo.C8533eyd3OXAZgV;
import oOOO0O0O.oO0oo00O.C8552DxDJysLV5r;
import oOOO0O0O.oO0oo00O.C8553HISPj7KHQ7;
import oOOO0O0O.oO0oo00O.C8566OooOOO;
import oOOO0O0O.oO0oo00O.C8568OooOOOO;
import oOOO0O0O.oO0oo00O.C8569OooOOOo;
import oOOO0O0O.oO0oo0O0.C8584DxDJysLV5r;
import oOOO0O0O.oO0oo0O0.C8586R7N8DF4OVS;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.Nullable;

public class HISPj7KHQ7 implements C8515BsUTWEAMAI {
    private static final /* synthetic */ AtomicReferenceFieldUpdater _closeCause$volatile$FU;
    private static final /* synthetic */ AtomicLongFieldUpdater bufferEnd$volatile$FU;
    private static final /* synthetic */ AtomicReferenceFieldUpdater bufferEndSegment$volatile$FU;
    private static final /* synthetic */ AtomicReferenceFieldUpdater closeHandler$volatile$FU;
    private static final /* synthetic */ AtomicLongFieldUpdater completedExpandBuffersAndPauseFlag$volatile$FU;
    public static final /* synthetic */ int o0000OO = 0;
    /* access modifiers changed from: private */
    public static final /* synthetic */ AtomicReferenceFieldUpdater receiveSegment$volatile$FU;
    /* access modifiers changed from: private */
    public static final /* synthetic */ AtomicLongFieldUpdater receivers$volatile$FU;
    /* access modifiers changed from: private */
    public static final /* synthetic */ AtomicReferenceFieldUpdater sendSegment$volatile$FU;
    /* access modifiers changed from: private */
    public static final /* synthetic */ AtomicLongFieldUpdater sendersAndCloseStatus$volatile$FU;
    private volatile /* synthetic */ Object _closeCause$volatile;
    private volatile /* synthetic */ long bufferEnd$volatile;
    private volatile /* synthetic */ Object bufferEndSegment$volatile;
    private final int capacity;
    private volatile /* synthetic */ Object closeHandler$volatile;
    private volatile /* synthetic */ long completedExpandBuffersAndPauseFlag$volatile;
    public final Function1 o0000OO0;
    @Nullable
    private final Function3<C8586R7N8DF4OVS, Object, Object, Function1<Throwable, Unit>> onUndeliveredElementReceiveCancellationConstructor;
    private volatile /* synthetic */ Object receiveSegment$volatile;
    private volatile /* synthetic */ long receivers$volatile;
    private volatile /* synthetic */ Object sendSegment$volatile;
    private volatile /* synthetic */ long sendersAndCloseStatus$volatile;

    static {
        Class<HISPj7KHQ7> cls = HISPj7KHQ7.class;
        sendersAndCloseStatus$volatile$FU = AtomicLongFieldUpdater.newUpdater(cls, "sendersAndCloseStatus$volatile");
        receivers$volatile$FU = AtomicLongFieldUpdater.newUpdater(cls, "receivers$volatile");
        bufferEnd$volatile$FU = AtomicLongFieldUpdater.newUpdater(cls, "bufferEnd$volatile");
        completedExpandBuffersAndPauseFlag$volatile$FU = AtomicLongFieldUpdater.newUpdater(cls, "completedExpandBuffersAndPauseFlag$volatile");
        Class<Object> cls2 = Object.class;
        sendSegment$volatile$FU = AtomicReferenceFieldUpdater.newUpdater(cls, cls2, "sendSegment$volatile");
        receiveSegment$volatile$FU = AtomicReferenceFieldUpdater.newUpdater(cls, cls2, "receiveSegment$volatile");
        bufferEndSegment$volatile$FU = AtomicReferenceFieldUpdater.newUpdater(cls, cls2, "bufferEndSegment$volatile");
        _closeCause$volatile$FU = AtomicReferenceFieldUpdater.newUpdater(cls, cls2, "_closeCause$volatile");
        closeHandler$volatile$FU = AtomicReferenceFieldUpdater.newUpdater(cls, cls2, "closeHandler$volatile");
    }

    public HISPj7KHQ7(Function1 function1, int i) {
        this.capacity = i;
        this.o0000OO0 = function1;
        if (i >= 0) {
            int i2 = C8533eyd3OXAZgV.HISPj7KHQ7;
            this.bufferEnd$volatile = i != 0 ? i != Integer.MAX_VALUE ? (long) i : Long.MAX_VALUE : 0;
            this.completedExpandBuffersAndPauseFlag$volatile = bufferEnd$volatile$FU.get(this);
            C8519OooO00o oooO00o = new C8519OooO00o(0, (C8519OooO00o) null, this, 3);
            this.sendSegment$volatile = oooO00o;
            this.receiveSegment$volatile = oooO00o;
            if (OooOoOO()) {
                oooO00o = C8533eyd3OXAZgV.NULL_SEGMENT;
                C8255OooO0o0.OooOO0O(oooO00o, "null cannot be cast to non-null type kotlinx.coroutines.channels.ChannelSegment<E of kotlinx.coroutines.channels.BufferedChannel>");
            }
            this.bufferEndSegment$volatile = oooO00o;
            this.onUndeliveredElementReceiveCancellationConstructor = function1 != null ? new BufferedChannel$onUndeliveredElementReceiveCancellationConstructor$1$1(this) : null;
            this._closeCause$volatile = C8533eyd3OXAZgV.NO_CLOSE_CAUSE;
            return;
        }
        throw new IllegalArgumentException(OooOOO0.SJowARcXwM("Invalid channel capacity: ", i, ", should be >=0").toString());
    }

    public static final void OooO0O0(HISPj7KHQ7 hISPj7KHQ7, Object obj, C8347OooO0O0 oooO0O0) {
        Function1 function1 = hISPj7KHQ7.o0000OO0;
        if (function1 != null) {
            Wja3o2vx62.Wja3o2vx62(function1, obj, oooO0O0.getContext());
        }
        oooO0O0.resumeWith(Result.m4391constructorimpl(kotlin.Wja3o2vx62.HISPj7KHQ7(hISPj7KHQ7.OooOo0())));
    }

    public static final void OooO0OO(HISPj7KHQ7 hISPj7KHQ7, o000000 o000000, C8519OooO00o oooO00o, int i) {
        hISPj7KHQ7.getClass();
        o000000.HISPj7KHQ7(oooO00o, i + C8533eyd3OXAZgV.HISPj7KHQ7);
    }

    public static final void OooO0oo(HISPj7KHQ7 hISPj7KHQ7, C8586R7N8DF4OVS r7n8df4ovs) {
        hISPj7KHQ7.getClass();
        C8519OooO00o oooO00o = (C8519OooO00o) receiveSegment$volatile$FU.get(hISPj7KHQ7);
        while (!hISPj7KHQ7.OooOoO0()) {
            long andIncrement = receivers$volatile$FU.getAndIncrement(hISPj7KHQ7);
            long j = (long) C8533eyd3OXAZgV.HISPj7KHQ7;
            long j2 = andIncrement / j;
            int i = (int) (andIncrement % j);
            if (oooO00o.o0000OO0 != j2) {
                C8519OooO00o OooOOo0 = hISPj7KHQ7.OooOOo0(j2, oooO00o);
                if (OooOOo0 == null) {
                    continue;
                } else {
                    oooO00o = OooOOo0;
                }
            }
            Object Oooo0OO = hISPj7KHQ7.Oooo0OO(oooO00o, i, r7n8df4ovs, andIncrement);
            if (Oooo0OO == C8533eyd3OXAZgV.SUSPEND) {
                o000000 o000000 = r7n8df4ovs instanceof o000000 ? (o000000) r7n8df4ovs : null;
                if (o000000 != null) {
                    o000000.HISPj7KHQ7(oooO00o, i);
                    return;
                }
                return;
            } else if (Oooo0OO == C8533eyd3OXAZgV.FAILED) {
                if (andIncrement < hISPj7KHQ7.OooOo0O()) {
                    oooO00o.Wja3o2vx62();
                }
            } else if (Oooo0OO != C8533eyd3OXAZgV.SUSPEND_NO_WAITER) {
                oooO00o.Wja3o2vx62();
                r7n8df4ovs.eyd3OXAZgV(Oooo0OO);
                return;
            } else {
                throw new IllegalStateException("unexpected".toString());
            }
        }
        r7n8df4ovs.eyd3OXAZgV(C8533eyd3OXAZgV.OooO0oo());
    }

    public static final int OooOO0O(HISPj7KHQ7 hISPj7KHQ7, C8519OooO00o oooO00o, int i, Object obj, long j, Object obj2, boolean z) {
        hISPj7KHQ7.getClass();
        oooO00o.OooOO0O(i, obj);
        if (z) {
            return hISPj7KHQ7.Oooo0o0(oooO00o, i, obj, j, obj2, z);
        }
        Object OooO = oooO00o.OooO(i);
        if (OooO == null) {
            if (hISPj7KHQ7.OooOO0o(j)) {
                if (oooO00o.OooO0o0(i, (Object) null, C8533eyd3OXAZgV.Wja3o2vx62)) {
                    return 1;
                }
            } else if (obj2 == null) {
                return 3;
            } else {
                if (oooO00o.OooO0o0(i, (Object) null, obj2)) {
                    return 2;
                }
            }
        } else if (OooO instanceof o000000) {
            oooO00o.OooOO0O(i, (Object) null);
            if (hISPj7KHQ7.Oooo0(OooO, obj)) {
                oooO00o.OooOO0o(i, C8533eyd3OXAZgV.DONE_RCV);
                return 0;
            }
            if (oooO00o.OooO0o(i, C8533eyd3OXAZgV.INTERRUPTED_RCV) != C8533eyd3OXAZgV.INTERRUPTED_RCV) {
                oooO00o.OooOO0(i, true);
            }
            return 5;
        }
        return hISPj7KHQ7.Oooo0o0(oooO00o, i, obj, j, obj2, z);
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x0038  */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.Object OooOooo(kotlinx.coroutines.channels.HISPj7KHQ7 r13, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r14) {
        /*
            boolean r0 = r14 instanceof kotlinx.coroutines.channels.BufferedChannel$receiveCatching$1
            if (r0 == 0) goto L_0x0014
            r0 = r14
            kotlinx.coroutines.channels.BufferedChannel$receiveCatching$1 r0 = (kotlinx.coroutines.channels.BufferedChannel$receiveCatching$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0014
            int r1 = r1 - r2
            r0.label = r1
        L_0x0012:
            r6 = r0
            goto L_0x001a
        L_0x0014:
            kotlinx.coroutines.channels.BufferedChannel$receiveCatching$1 r0 = new kotlinx.coroutines.channels.BufferedChannel$receiveCatching$1
            r0.<init>(r13, r14)
            goto L_0x0012
        L_0x001a:
            java.lang.Object r14 = r6.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r6.label
            r2 = 1
            if (r1 == 0) goto L_0x0038
            if (r1 != r2) goto L_0x0030
            kotlin.Wja3o2vx62.Wja3o2vx62(r14)
            oOOO0O0O.oO0oOooo.OyIbF7L6XB r14 = (oOOO0O0O.oO0oOooo.C8528OyIbF7L6XB) r14
            java.lang.Object r13 = r14.DxDJysLV5r()
            goto L_0x00a2
        L_0x0030:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L_0x0038:
            kotlin.Wja3o2vx62.Wja3o2vx62(r14)
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r14 = receiveSegment$volatile$FU
            java.lang.Object r14 = r14.get(r13)
            oOOO0O0O.oO0oOooo.OooO00o r14 = (oOOO0O0O.oO0oOooo.C8519OooO00o) r14
        L_0x0043:
            boolean r1 = r13.OooOoO0()
            if (r1 == 0) goto L_0x0053
            java.lang.Throwable r13 = r13.OooOOo()
            oOOO0O0O.oO0oOooo.cWbN6pumKk r14 = new oOOO0O0O.oO0oOooo.cWbN6pumKk
            r14.<init>(r13)
            goto L_0x00a8
        L_0x0053:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r1 = receivers$volatile$FU
            long r4 = r1.getAndIncrement(r13)
            int r1 = oOOO0O0O.oO0oOooo.C8533eyd3OXAZgV.HISPj7KHQ7
            long r7 = (long) r1
            long r7 = r4 / r7
            long r9 = (long) r1
            long r9 = r4 % r9
            int r3 = (int) r9
            long r9 = r14.o0000OO0
            int r1 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r1 == 0) goto L_0x0070
            oOOO0O0O.oO0oOooo.OooO00o r1 = r13.OooOOo0(r7, r14)
            if (r1 != 0) goto L_0x006f
            goto L_0x0043
        L_0x006f:
            r14 = r1
        L_0x0070:
            r10 = 0
            r7 = r13
            r8 = r14
            r9 = r3
            r11 = r4
            java.lang.Object r1 = r7.Oooo0OO(r8, r9, r10, r11)
            oOOO0O0O.oO0oo00O.OooOOOo r7 = oOOO0O0O.oO0oOooo.C8533eyd3OXAZgV.SUSPEND
            if (r1 == r7) goto L_0x00a9
            oOOO0O0O.oO0oo00O.OooOOOo r7 = oOOO0O0O.oO0oOooo.C8533eyd3OXAZgV.FAILED
            if (r1 != r7) goto L_0x0091
            long r7 = r13.OooOo0O()
            int r1 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r1 >= 0) goto L_0x0043
            r14.Wja3o2vx62()
            goto L_0x0043
        L_0x0091:
            oOOO0O0O.oO0oo00O.OooOOOo r7 = oOOO0O0O.oO0oOooo.C8533eyd3OXAZgV.SUSPEND_NO_WAITER
            if (r1 != r7) goto L_0x00a4
            r6.label = r2
            r1 = r13
            r2 = r14
            java.lang.Object r13 = r1.Oooo000(r2, r3, r4, r6)
            if (r13 != r0) goto L_0x00a2
            return r0
        L_0x00a2:
            r14 = r13
            goto L_0x00a8
        L_0x00a4:
            r14.Wja3o2vx62()
            r14 = r1
        L_0x00a8:
            return r14
        L_0x00a9:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "unexpected"
            java.lang.String r14 = r14.toString()
            r13.<init>(r14)
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.HISPj7KHQ7.OooOooo(kotlinx.coroutines.channels.HISPj7KHQ7, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public static final C8519OooO00o eyd3OXAZgV(HISPj7KHQ7 hISPj7KHQ7, long j, C8519OooO00o oooO00o) {
        Object eyd3OXAZgV;
        long j2;
        long j3;
        hISPj7KHQ7.getClass();
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = sendSegment$volatile$FU;
        int i = C8533eyd3OXAZgV.HISPj7KHQ7;
        BufferedChannelKt$createSegmentFunction$1 bufferedChannelKt$createSegmentFunction$1 = BufferedChannelKt$createSegmentFunction$1.INSTANCE;
        loop0:
        while (true) {
            eyd3OXAZgV = C8552DxDJysLV5r.eyd3OXAZgV(oooO00o, j, bufferedChannelKt$createSegmentFunction$1);
            if (C8553HISPj7KHQ7.DxDJysLV5r(eyd3OXAZgV)) {
                break;
            }
            C8566OooOOO Wja3o2vx62 = C8553HISPj7KHQ7.Wja3o2vx62(eyd3OXAZgV);
            while (true) {
                C8566OooOOO oooOOO = (C8566OooOOO) atomicReferenceFieldUpdater.get(hISPj7KHQ7);
                if (oooOOO.o0000OO0 >= Wja3o2vx62.o0000OO0) {
                    break loop0;
                } else if (Wja3o2vx62.OooO0Oo()) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(hISPj7KHQ7, oooOOO, Wja3o2vx62)) {
                        if (atomicReferenceFieldUpdater.get(hISPj7KHQ7) != oooOOO) {
                            if (Wja3o2vx62.OyIbF7L6XB()) {
                                Wja3o2vx62.cWbN6pumKk();
                            }
                        }
                    }
                    if (oooOOO.OyIbF7L6XB()) {
                        oooOOO.cWbN6pumKk();
                    }
                }
            }
        }
        if (C8553HISPj7KHQ7.DxDJysLV5r(eyd3OXAZgV)) {
            hISPj7KHQ7.OooOO0();
            if (oooO00o.o0000OO0 * ((long) C8533eyd3OXAZgV.HISPj7KHQ7) >= receivers$volatile$FU.get(hISPj7KHQ7)) {
                return null;
            }
            oooO00o.Wja3o2vx62();
            return null;
        }
        C8519OooO00o oooO00o2 = (C8519OooO00o) C8553HISPj7KHQ7.Wja3o2vx62(eyd3OXAZgV);
        long j4 = oooO00o2.o0000OO0;
        if (j4 <= j) {
            return oooO00o2;
        }
        long j5 = ((long) C8533eyd3OXAZgV.HISPj7KHQ7) * j4;
        AtomicLongFieldUpdater atomicLongFieldUpdater = sendersAndCloseStatus$volatile$FU;
        do {
            j2 = atomicLongFieldUpdater.get(hISPj7KHQ7);
            j3 = 1152921504606846975L & j2;
            if (j3 >= j5) {
                break;
            }
        } while (!sendersAndCloseStatus$volatile$FU.compareAndSet(hISPj7KHQ7, j2, (((long) ((int) (j2 >> 60))) << 60) + j3));
        if (j4 * ((long) C8533eyd3OXAZgV.HISPj7KHQ7) >= receivers$volatile$FU.get(hISPj7KHQ7)) {
            return null;
        }
        oooO00o2.Wja3o2vx62();
        return null;
    }

    public final boolean BsUTWEAMAI(Throwable th) {
        return OooOOO0(false, th);
    }

    public final void HISPj7KHQ7(Function1 function1) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = closeHandler$volatile$FU;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, (Object) null, function1)) {
            if (atomicReferenceFieldUpdater.get(this) != null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = closeHandler$volatile$FU;
                while (true) {
                    Object obj = atomicReferenceFieldUpdater2.get(this);
                    if (obj == C8533eyd3OXAZgV.CLOSE_HANDLER_CLOSED) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3 = closeHandler$volatile$FU;
                        C8569OooOOOo HISPj7KHQ7 = C8533eyd3OXAZgV.CLOSE_HANDLER_CLOSED;
                        C8569OooOOOo Wja3o2vx62 = C8533eyd3OXAZgV.CLOSE_HANDLER_INVOKED;
                        while (true) {
                            if (atomicReferenceFieldUpdater3.compareAndSet(this, HISPj7KHQ7, Wja3o2vx62)) {
                                function1.invoke(OooOOo());
                                return;
                            } else if (atomicReferenceFieldUpdater3.get(this) != HISPj7KHQ7) {
                            }
                        }
                    } else if (obj == C8533eyd3OXAZgV.CLOSE_HANDLER_INVOKED) {
                        throw new IllegalStateException("Another handler was already registered and successfully invoked".toString());
                    } else {
                        throw new IllegalStateException(("Another handler is already registered: " + obj).toString());
                    }
                }
            }
        }
    }

    public final Object OooO() {
        C8519OooO00o oooO00o;
        long j = receivers$volatile$FU.get(this);
        long j2 = sendersAndCloseStatus$volatile$FU.get(this);
        if (OooOo(j2, true)) {
            return new C8532cWbN6pumKk(OooOOo());
        }
        if (j >= (j2 & 1152921504606846975L)) {
            return C8528OyIbF7L6XB.failed;
        }
        C8569OooOOOo R7N8DF4OVS = C8533eyd3OXAZgV.INTERRUPTED_RCV;
        C8519OooO00o oooO00o2 = (C8519OooO00o) receiveSegment$volatile$FU.get(this);
        while (!OooOoO0()) {
            long andIncrement = receivers$volatile$FU.getAndIncrement(this);
            long j3 = (long) C8533eyd3OXAZgV.HISPj7KHQ7;
            long j4 = andIncrement / j3;
            int i = (int) (andIncrement % j3);
            if (oooO00o2.o0000OO0 != j4) {
                C8519OooO00o OooOOo0 = OooOOo0(j4, oooO00o2);
                if (OooOOo0 == null) {
                    continue;
                } else {
                    oooO00o = OooOOo0;
                }
            } else {
                oooO00o = oooO00o2;
            }
            Object Oooo0OO = Oooo0OO(oooO00o, i, R7N8DF4OVS, andIncrement);
            if (Oooo0OO == C8533eyd3OXAZgV.SUSPEND) {
                o000000 o000000 = R7N8DF4OVS instanceof o000000 ? (o000000) R7N8DF4OVS : null;
                if (o000000 != null) {
                    o000000.HISPj7KHQ7(oooO00o, i);
                }
                Oooo0o(andIncrement);
                oooO00o.OooO0OO();
                return C8528OyIbF7L6XB.failed;
            } else if (Oooo0OO == C8533eyd3OXAZgV.FAILED) {
                if (andIncrement < OooOo0O()) {
                    oooO00o.Wja3o2vx62();
                }
                oooO00o2 = oooO00o;
            } else if (Oooo0OO != C8533eyd3OXAZgV.SUSPEND_NO_WAITER) {
                oooO00o.Wja3o2vx62();
                return Oooo0OO;
            } else {
                throw new IllegalStateException("unexpected".toString());
            }
        }
        return new C8532cWbN6pumKk(OooOOo());
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v10, resolved type: oOOO0O0O.oO0oOoO0.OooO0O0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v11, resolved type: oOOO0O0O.oO0oOoO0.OooO0O0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v12, resolved type: kotlinx.coroutines.channels.HISPj7KHQ7} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v29, resolved type: oOOO0O0O.oO0oOoO0.OooO0O0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v40, resolved type: oOOO0O0O.oO0oOoO0.OooO0O0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v48, resolved type: kotlinx.coroutines.channels.HISPj7KHQ7} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v50, resolved type: oOOO0O0O.oO0oOoO0.OooO0O0} */
    /* JADX WARNING: type inference failed for: r1v49 */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x00e3, code lost:
        r7 = r24;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:?, code lost:
        OooO0O0(r9, r0, r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x00e8, code lost:
        r1 = r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x00eb, code lost:
        r0 = th;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:130:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:99:0x01bd  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object OooO0Oo(java.lang.Object r23, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r24) {
        /*
            r22 = this;
            r9 = r22
            r0 = r23
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = sendSegment$volatile$FU
            java.lang.Object r1 = r1.get(r9)
            oOOO0O0O.oO0oOooo.OooO00o r1 = (oOOO0O0O.oO0oOooo.C8519OooO00o) r1
        L_0x000c:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r2 = sendersAndCloseStatus$volatile$FU
            long r2 = r2.getAndIncrement(r9)
            r10 = 1152921504606846975(0xfffffffffffffff, double:1.2882297539194265E-231)
            long r12 = r2 & r10
            r14 = 0
            boolean r15 = r9.OooOo(r2, r14)
            int r2 = oOOO0O0O.oO0oOooo.C8533eyd3OXAZgV.HISPj7KHQ7
            long r2 = (long) r2
            long r4 = r12 / r2
            long r2 = r12 % r2
            int r8 = (int) r2
            long r2 = r1.o0000OO0
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto L_0x0040
            oOOO0O0O.oO0oOooo.OooO00o r2 = eyd3OXAZgV(r9, r4, r1)
            if (r2 != 0) goto L_0x003e
            if (r15 == 0) goto L_0x000c
            java.lang.Object r0 = r22.OooOooO(r23, r24)
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            if (r0 != r1) goto L_0x01db
            goto L_0x01dd
        L_0x003e:
            r7 = r2
            goto L_0x0041
        L_0x0040:
            r7 = r1
        L_0x0041:
            r16 = 0
            r1 = r22
            r2 = r7
            r3 = r8
            r4 = r23
            r5 = r12
            r17 = r7
            r7 = r16
            r16 = r8
            r8 = r15
            int r1 = OooOO0O(r1, r2, r3, r4, r5, r7, r8)
            if (r1 == 0) goto L_0x01d6
            r8 = 1
            if (r1 == r8) goto L_0x01db
            r7 = 2
            if (r1 == r7) goto L_0x01c6
            r15 = 5
            r5 = 4
            r6 = 3
            if (r1 == r6) goto L_0x0084
            if (r1 == r5) goto L_0x006d
            if (r1 == r15) goto L_0x0067
            goto L_0x006a
        L_0x0067:
            r17.Wja3o2vx62()
        L_0x006a:
            r1 = r17
            goto L_0x000c
        L_0x006d:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r1 = receivers$volatile$FU
            long r1 = r1.get(r9)
            int r1 = (r12 > r1 ? 1 : (r12 == r1 ? 0 : -1))
            if (r1 >= 0) goto L_0x007a
            r17.Wja3o2vx62()
        L_0x007a:
            java.lang.Object r0 = r22.OooOooO(r23, r24)
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            if (r0 != r1) goto L_0x01db
            goto L_0x01dd
        L_0x0084:
            oOOO0O0O.oOo00OoO.eyd3OXAZgV r1 = oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7.Oooo0o0(r24)
            oOOO0O0O.oO0oOoO0.OooO0O0 r4 = oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7.Oooo000(r1)
            r18 = 0
            r1 = r22
            r2 = r17
            r3 = r16
            r24 = r4
            r4 = r23
            r14 = r5
            r5 = r12
            r10 = r7
            r7 = r24
            r11 = r8
            r8 = r18
            int r1 = OooOO0O(r1, r2, r3, r4, r5, r7, r8)     // Catch:{ all -> 0x0173 }
            if (r1 == 0) goto L_0x01a6
            if (r1 == r11) goto L_0x019d
            if (r1 == r10) goto L_0x0193
            if (r1 == r14) goto L_0x0183
            java.lang.String r12 = "unexpected"
            if (r1 != r15) goto L_0x0177
            r17.Wja3o2vx62()     // Catch:{ all -> 0x0173 }
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = sendSegment$volatile$FU     // Catch:{ all -> 0x0173 }
            java.lang.Object r1 = r1.get(r9)     // Catch:{ all -> 0x0173 }
            oOOO0O0O.oO0oOooo.OooO00o r1 = (oOOO0O0O.oO0oOooo.C8519OooO00o) r1     // Catch:{ all -> 0x0173 }
        L_0x00bb:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r2 = sendersAndCloseStatus$volatile$FU     // Catch:{ all -> 0x0173 }
            long r2 = r2.getAndIncrement(r9)     // Catch:{ all -> 0x0173 }
            r16 = 1152921504606846975(0xfffffffffffffff, double:1.2882297539194265E-231)
            long r20 = r2 & r16
            r13 = 0
            boolean r18 = r9.OooOo(r2, r13)     // Catch:{ all -> 0x0173 }
            int r2 = oOOO0O0O.oO0oOooo.C8533eyd3OXAZgV.HISPj7KHQ7     // Catch:{ all -> 0x0173 }
            long r2 = (long) r2     // Catch:{ all -> 0x0173 }
            long r4 = r20 / r2
            long r2 = r20 % r2
            int r8 = (int) r2     // Catch:{ all -> 0x0173 }
            long r2 = r1.o0000OO0     // Catch:{ all -> 0x0173 }
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto L_0x00f7
            oOOO0O0O.oO0oOooo.OooO00o r2 = eyd3OXAZgV(r9, r4, r1)     // Catch:{ all -> 0x00f3 }
            if (r2 != 0) goto L_0x00ef
            if (r18 == 0) goto L_0x00bb
            r7 = r24
            OooO0O0(r9, r0, r7)     // Catch:{ all -> 0x00eb }
            r1 = r7
            goto L_0x01b4
        L_0x00eb:
            r0 = move-exception
        L_0x00ec:
            r1 = r7
            goto L_0x01c2
        L_0x00ef:
            r7 = r24
            r5 = r2
            goto L_0x00fa
        L_0x00f3:
            r0 = move-exception
            r7 = r24
            goto L_0x00ec
        L_0x00f7:
            r7 = r24
            r5 = r1
        L_0x00fa:
            r1 = r22
            r2 = r5
            r3 = r8
            r4 = r23
            r24 = r5
            r5 = r20
            r19 = r7
            r13 = r8
            r8 = r18
            int r1 = OooOO0O(r1, r2, r3, r4, r5, r7, r8)     // Catch:{ all -> 0x0123 }
            if (r1 == 0) goto L_0x0165
            if (r1 == r11) goto L_0x0159
            if (r1 == r10) goto L_0x014b
            r2 = 3
            if (r1 == r2) goto L_0x013c
            if (r1 == r14) goto L_0x0128
            if (r1 == r15) goto L_0x011b
            goto L_0x011e
        L_0x011b:
            r24.Wja3o2vx62()     // Catch:{ all -> 0x0123 }
        L_0x011e:
            r1 = r24
            r24 = r19
            goto L_0x00bb
        L_0x0123:
            r0 = move-exception
            r1 = r19
            goto L_0x01c2
        L_0x0128:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r1 = receivers$volatile$FU     // Catch:{ all -> 0x0123 }
            long r1 = r1.get(r9)     // Catch:{ all -> 0x0123 }
            int r1 = (r20 > r1 ? 1 : (r20 == r1 ? 0 : -1))
            if (r1 >= 0) goto L_0x0135
            r24.Wja3o2vx62()     // Catch:{ all -> 0x0123 }
        L_0x0135:
            r1 = r19
        L_0x0137:
            OooO0O0(r9, r0, r1)     // Catch:{ all -> 0x0148 }
            goto L_0x01b4
        L_0x013c:
            r1 = r19
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch:{ all -> 0x0148 }
            java.lang.String r2 = r12.toString()     // Catch:{ all -> 0x0148 }
            r0.<init>(r2)     // Catch:{ all -> 0x0148 }
            throw r0     // Catch:{ all -> 0x0148 }
        L_0x0148:
            r0 = move-exception
            goto L_0x01c2
        L_0x014b:
            r1 = r19
            if (r18 == 0) goto L_0x0153
            r24.OooO0OO()     // Catch:{ all -> 0x0148 }
            goto L_0x0137
        L_0x0153:
            r2 = r24
            OooO0OO(r9, r1, r2, r13)     // Catch:{ all -> 0x0148 }
            goto L_0x01b4
        L_0x0159:
            r1 = r19
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x0148 }
            java.lang.Object r0 = kotlin.Result.m4391constructorimpl(r0)     // Catch:{ all -> 0x0148 }
        L_0x0161:
            r1.resumeWith(r0)     // Catch:{ all -> 0x0148 }
            goto L_0x01b4
        L_0x0165:
            r2 = r24
            r1 = r19
            r2.Wja3o2vx62()     // Catch:{ all -> 0x0148 }
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x0148 }
            java.lang.Object r0 = kotlin.Result.m4391constructorimpl(r0)     // Catch:{ all -> 0x0148 }
            goto L_0x0161
        L_0x0173:
            r0 = move-exception
            r1 = r24
            goto L_0x01c2
        L_0x0177:
            r1 = r24
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch:{ all -> 0x0148 }
            java.lang.String r2 = r12.toString()     // Catch:{ all -> 0x0148 }
            r0.<init>(r2)     // Catch:{ all -> 0x0148 }
            throw r0     // Catch:{ all -> 0x0148 }
        L_0x0183:
            r1 = r24
            java.util.concurrent.atomic.AtomicLongFieldUpdater r2 = receivers$volatile$FU     // Catch:{ all -> 0x0148 }
            long r2 = r2.get(r9)     // Catch:{ all -> 0x0148 }
            int r2 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r2 >= 0) goto L_0x0137
            r17.Wja3o2vx62()     // Catch:{ all -> 0x0148 }
            goto L_0x0137
        L_0x0193:
            r1 = r24
            r0 = r16
            r2 = r17
            OooO0OO(r9, r1, r2, r0)     // Catch:{ all -> 0x0148 }
            goto L_0x01b4
        L_0x019d:
            r1 = r24
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x0148 }
            java.lang.Object r0 = kotlin.Result.m4391constructorimpl(r0)     // Catch:{ all -> 0x0148 }
            goto L_0x0161
        L_0x01a6:
            r1 = r24
            r2 = r17
            r2.Wja3o2vx62()     // Catch:{ all -> 0x0148 }
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x0148 }
            java.lang.Object r0 = kotlin.Result.m4391constructorimpl(r0)     // Catch:{ all -> 0x0148 }
            goto L_0x0161
        L_0x01b4:
            java.lang.Object r0 = r1.OooO()
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            if (r0 != r1) goto L_0x01bd
            goto L_0x01bf
        L_0x01bd:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
        L_0x01bf:
            if (r0 != r1) goto L_0x01db
            goto L_0x01dd
        L_0x01c2:
            r1.OooOo00()
            throw r0
        L_0x01c6:
            r2 = r17
            if (r15 == 0) goto L_0x01db
            r2.OooO0OO()
            java.lang.Object r0 = r22.OooOooO(r23, r24)
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            if (r0 != r1) goto L_0x01db
            goto L_0x01dd
        L_0x01d6:
            r2 = r17
            r2.Wja3o2vx62()
        L_0x01db:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
        L_0x01dd:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.HISPj7KHQ7.OooO0Oo(java.lang.Object, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public final C8584DxDJysLV5r OooO0o() {
        BufferedChannel$onReceiveCatching$1 bufferedChannel$onReceiveCatching$1 = BufferedChannel$onReceiveCatching$1.INSTANCE;
        C8255OooO0o0.OooOO0O(bufferedChannel$onReceiveCatching$1, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = 'clauseObject')] kotlin.Any, @[ParameterName(name = 'select')] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = 'param')] kotlin.Any?, kotlin.Unit>{ kotlinx.coroutines.selects.SelectKt.RegistrationFunction }");
        C8259OooOO0O.OooO0OO(3, bufferedChannel$onReceiveCatching$1);
        BufferedChannel$onReceiveCatching$2 bufferedChannel$onReceiveCatching$2 = BufferedChannel$onReceiveCatching$2.INSTANCE;
        C8255OooO0o0.OooOO0O(bufferedChannel$onReceiveCatching$2, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = 'clauseObject')] kotlin.Any, @[ParameterName(name = 'param')] kotlin.Any?, @[ParameterName(name = 'clauseResult')] kotlin.Any?, kotlin.Any?>{ kotlinx.coroutines.selects.SelectKt.ProcessResultFunction }");
        C8259OooOO0O.OooO0OO(3, bufferedChannel$onReceiveCatching$2);
        return new C8584DxDJysLV5r(this, bufferedChannel$onReceiveCatching$1, bufferedChannel$onReceiveCatching$2, this.onUndeliveredElementReceiveCancellationConstructor);
    }

    public final C8584DxDJysLV5r OooO0o0() {
        BufferedChannel$onReceive$1 bufferedChannel$onReceive$1 = BufferedChannel$onReceive$1.INSTANCE;
        C8255OooO0o0.OooOO0O(bufferedChannel$onReceive$1, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = 'clauseObject')] kotlin.Any, @[ParameterName(name = 'select')] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = 'param')] kotlin.Any?, kotlin.Unit>{ kotlinx.coroutines.selects.SelectKt.RegistrationFunction }");
        C8259OooOO0O.OooO0OO(3, bufferedChannel$onReceive$1);
        BufferedChannel$onReceive$2 bufferedChannel$onReceive$2 = BufferedChannel$onReceive$2.INSTANCE;
        C8255OooO0o0.OooOO0O(bufferedChannel$onReceive$2, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = 'clauseObject')] kotlin.Any, @[ParameterName(name = 'param')] kotlin.Any?, @[ParameterName(name = 'clauseResult')] kotlin.Any?, kotlin.Any?>{ kotlinx.coroutines.selects.SelectKt.ProcessResultFunction }");
        C8259OooOO0O.OooO0OO(3, bufferedChannel$onReceive$2);
        return new C8584DxDJysLV5r(this, bufferedChannel$onReceive$1, bufferedChannel$onReceive$2, this.onUndeliveredElementReceiveCancellationConstructor);
    }

    public final Object OooO0oO(C9872eyd3OXAZgV eyd3oxazgv) {
        return OooOooo(this, eyd3oxazgv);
    }

    public boolean OooOO0() {
        return OooOo(sendersAndCloseStatus$volatile$FU.get(this), false);
    }

    public final boolean OooOO0o(long j) {
        return j < bufferEnd$volatile$FU.get(this) || j < receivers$volatile$FU.get(this) + ((long) this.capacity);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:25:0x007c, code lost:
        r1 = (oOOO0O0O.oO0oOooo.C8519OooO00o) r1.DxDJysLV5r();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.oO0oOooo.C8519OooO00o OooOOO(long r12) {
        /*
            r11 = this;
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = bufferEndSegment$volatile$FU
            java.lang.Object r0 = r0.get(r11)
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = sendSegment$volatile$FU
            java.lang.Object r1 = r1.get(r11)
            oOOO0O0O.oO0oOooo.OooO00o r1 = (oOOO0O0O.oO0oOooo.C8519OooO00o) r1
            long r2 = r1.o0000OO0
            r4 = r0
            oOOO0O0O.oO0oOooo.OooO00o r4 = (oOOO0O0O.oO0oOooo.C8519OooO00o) r4
            long r4 = r4.o0000OO0
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 <= 0) goto L_0x001a
            r0 = r1
        L_0x001a:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = receiveSegment$volatile$FU
            java.lang.Object r1 = r1.get(r11)
            oOOO0O0O.oO0oOooo.OooO00o r1 = (oOOO0O0O.oO0oOooo.C8519OooO00o) r1
            long r2 = r1.o0000OO0
            r4 = r0
            oOOO0O0O.oO0oOooo.OooO00o r4 = (oOOO0O0O.oO0oOooo.C8519OooO00o) r4
            long r4 = r4.o0000OO0
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 <= 0) goto L_0x002e
            r0 = r1
        L_0x002e:
            oOOO0O0O.oO0oo00O.BsUTWEAMAI r0 = (oOOO0O0O.oO0oo00O.C8551BsUTWEAMAI) r0
            oOOO0O0O.oO0oo00O.BsUTWEAMAI r0 = oOOO0O0O.oO0oo00O.C8552DxDJysLV5r.Wja3o2vx62(r0)
            oOOO0O0O.oO0oOooo.OooO00o r0 = (oOOO0O0O.oO0oOooo.C8519OooO00o) r0
            boolean r1 = r11.OooOoO()
            r2 = -1
            r3 = 1
            if (r1 == 0) goto L_0x008c
            r1 = r0
        L_0x003f:
            int r4 = oOOO0O0O.oO0oOooo.C8533eyd3OXAZgV.HISPj7KHQ7
            int r4 = r4 - r3
        L_0x0042:
            r5 = -1
            if (r2 >= r4) goto L_0x007c
            int r7 = oOOO0O0O.oO0oOooo.C8533eyd3OXAZgV.HISPj7KHQ7
            long r7 = (long) r7
            long r9 = r1.o0000OO0
            long r9 = r9 * r7
            long r7 = (long) r4
            long r9 = r9 + r7
            java.util.concurrent.atomic.AtomicLongFieldUpdater r7 = receivers$volatile$FU
            long r7 = r7.get(r11)
            int r7 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r7 >= 0) goto L_0x005a
        L_0x0058:
            r9 = r5
            goto L_0x0085
        L_0x005a:
            java.lang.Object r7 = r1.OooO(r4)
            if (r7 == 0) goto L_0x006c
            oOOO0O0O.oO0oo00O.OooOOOo r8 = oOOO0O0O.oO0oOooo.C8533eyd3OXAZgV.IN_BUFFER
            if (r7 != r8) goto L_0x0067
            goto L_0x006c
        L_0x0067:
            oOOO0O0O.oO0oo00O.OooOOOo r8 = oOOO0O0O.oO0oOooo.C8533eyd3OXAZgV.Wja3o2vx62
            if (r7 != r8) goto L_0x0079
            goto L_0x0085
        L_0x006c:
            oOOO0O0O.oO0oo00O.OooOOOo r8 = oOOO0O0O.oO0oOooo.C8533eyd3OXAZgV.OooO0oo()
            boolean r7 = r1.OooO0o0(r4, r7, r8)
            if (r7 == 0) goto L_0x005a
            r1.OooO0OO()
        L_0x0079:
            int r4 = r4 + -1
            goto L_0x0042
        L_0x007c:
            oOOO0O0O.oO0oo00O.BsUTWEAMAI r1 = r1.DxDJysLV5r()
            oOOO0O0O.oO0oOooo.OooO00o r1 = (oOOO0O0O.oO0oOooo.C8519OooO00o) r1
            if (r1 != 0) goto L_0x003f
            goto L_0x0058
        L_0x0085:
            int r1 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            if (r1 == 0) goto L_0x008c
            r11.OooOOOO(r9)
        L_0x008c:
            r1 = 0
            r4 = r0
        L_0x008e:
            if (r4 == 0) goto L_0x00f5
            int r5 = oOOO0O0O.oO0oOooo.C8533eyd3OXAZgV.HISPj7KHQ7
            int r5 = r5 - r3
        L_0x0093:
            if (r2 >= r5) goto L_0x00ee
            int r6 = oOOO0O0O.oO0oOooo.C8533eyd3OXAZgV.HISPj7KHQ7
            long r6 = (long) r6
            long r8 = r4.o0000OO0
            long r8 = r8 * r6
            long r6 = (long) r5
            long r8 = r8 + r6
            int r6 = (r8 > r12 ? 1 : (r8 == r12 ? 0 : -1))
            if (r6 < 0) goto L_0x00f5
        L_0x00a1:
            java.lang.Object r6 = r4.OooO(r5)
            if (r6 == 0) goto L_0x00de
            oOOO0O0O.oO0oo00O.OooOOOo r7 = oOOO0O0O.oO0oOooo.C8533eyd3OXAZgV.IN_BUFFER
            if (r6 != r7) goto L_0x00ae
            goto L_0x00de
        L_0x00ae:
            boolean r7 = r6 instanceof oOOO0O0O.oO0oOooo.C8527OooOO0
            if (r7 == 0) goto L_0x00c8
            oOOO0O0O.oO0oo00O.OooOOOo r7 = oOOO0O0O.oO0oOooo.C8533eyd3OXAZgV.OooO0oo()
            boolean r7 = r4.OooO0o0(r5, r6, r7)
            if (r7 == 0) goto L_0x00a1
            oOOO0O0O.oO0oOooo.OooOO0 r6 = (oOOO0O0O.oO0oOooo.C8527OooOO0) r6
            oOOO0O0O.oO0oOoO0.o000000 r6 = r6.HISPj7KHQ7
            java.lang.Object r1 = oOOO0O0O.oO0oo00O.C8553HISPj7KHQ7.BsUTWEAMAI(r1, r6)
            r4.OooOO0(r5, r3)
            goto L_0x00eb
        L_0x00c8:
            boolean r7 = r6 instanceof oOOO0O0O.oO0oOoO0.o000000
            if (r7 == 0) goto L_0x00eb
            oOOO0O0O.oO0oo00O.OooOOOo r7 = oOOO0O0O.oO0oOooo.C8533eyd3OXAZgV.OooO0oo()
            boolean r7 = r4.OooO0o0(r5, r6, r7)
            if (r7 == 0) goto L_0x00a1
            java.lang.Object r1 = oOOO0O0O.oO0oo00O.C8553HISPj7KHQ7.BsUTWEAMAI(r1, r6)
            r4.OooOO0(r5, r3)
            goto L_0x00eb
        L_0x00de:
            oOOO0O0O.oO0oo00O.OooOOOo r7 = oOOO0O0O.oO0oOooo.C8533eyd3OXAZgV.OooO0oo()
            boolean r6 = r4.OooO0o0(r5, r6, r7)
            if (r6 == 0) goto L_0x00a1
            r4.OooO0OO()
        L_0x00eb:
            int r5 = r5 + -1
            goto L_0x0093
        L_0x00ee:
            oOOO0O0O.oO0oo00O.BsUTWEAMAI r4 = r4.DxDJysLV5r()
            oOOO0O0O.oO0oOooo.OooO00o r4 = (oOOO0O0O.oO0oOooo.C8519OooO00o) r4
            goto L_0x008e
        L_0x00f5:
            if (r1 == 0) goto L_0x0116
            boolean r12 = r1 instanceof java.util.ArrayList
            if (r12 != 0) goto L_0x0101
            oOOO0O0O.oO0oOoO0.o000000 r1 = (oOOO0O0O.oO0oOoO0.o000000) r1
            r11.Oooo00o(r1, r3)
            goto L_0x0116
        L_0x0101:
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            int r12 = r1.size()
            int r12 = r12 - r3
        L_0x0108:
            if (r2 >= r12) goto L_0x0116
            java.lang.Object r13 = r1.get(r12)
            oOOO0O0O.oO0oOoO0.o000000 r13 = (oOOO0O0O.oO0oOoO0.o000000) r13
            r11.Oooo00o(r13, r3)
            int r12 = r12 + -1
            goto L_0x0108
        L_0x0116:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.HISPj7KHQ7.OooOOO(long):oOOO0O0O.oO0oOooo.OooO00o");
    }

    public final boolean OooOOO0(boolean z, Throwable th) {
        boolean z2;
        Object obj;
        long j;
        long j2;
        long j3;
        long j4;
        long j5;
        if (z) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = sendersAndCloseStatus$volatile$FU;
            do {
                j5 = atomicLongFieldUpdater.get(this);
                if (((int) (j5 >> 60)) != 0) {
                    break;
                }
                int i = C8533eyd3OXAZgV.HISPj7KHQ7;
            } while (!atomicLongFieldUpdater.compareAndSet(this, j5, (((long) 1) << 60) + (j5 & 1152921504606846975L)));
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = _closeCause$volatile$FU;
        C8569OooOOOo OyIbF7L6XB = C8533eyd3OXAZgV.NO_CLOSE_CAUSE;
        Throwable th2 = th;
        while (true) {
            if (!atomicReferenceFieldUpdater.compareAndSet(this, OyIbF7L6XB, th2)) {
                if (atomicReferenceFieldUpdater.get(this) != OyIbF7L6XB) {
                    z2 = false;
                    break;
                }
            } else {
                z2 = true;
                break;
            }
        }
        if (z) {
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = sendersAndCloseStatus$volatile$FU;
            do {
                j4 = atomicLongFieldUpdater2.get(this);
            } while (!atomicLongFieldUpdater2.compareAndSet(this, j4, (((long) 3) << 60) + (j4 & 1152921504606846975L)));
        } else {
            AtomicLongFieldUpdater atomicLongFieldUpdater3 = sendersAndCloseStatus$volatile$FU;
            do {
                j = atomicLongFieldUpdater3.get(this);
                int i2 = (int) (j >> 60);
                if (i2 == 0) {
                    j2 = j & 1152921504606846975L;
                    j3 = (long) 2;
                } else if (i2 != 1) {
                    break;
                } else {
                    j2 = j & 1152921504606846975L;
                    j3 = (long) 3;
                }
            } while (!atomicLongFieldUpdater3.compareAndSet(this, j, (j3 << 60) + j2));
        }
        OooOO0();
        if (z2) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = closeHandler$volatile$FU;
            loop4:
            while (true) {
                obj = atomicReferenceFieldUpdater2.get(this);
                C8569OooOOOo HISPj7KHQ7 = obj == null ? C8533eyd3OXAZgV.CLOSE_HANDLER_CLOSED : C8533eyd3OXAZgV.CLOSE_HANDLER_INVOKED;
                while (true) {
                    if (atomicReferenceFieldUpdater2.compareAndSet(this, obj, HISPj7KHQ7)) {
                        break loop4;
                    } else if (atomicReferenceFieldUpdater2.get(this) != obj) {
                    }
                }
            }
            if (obj != null) {
                C8259OooOO0O.OooO0OO(1, obj);
                ((Function1) obj).invoke(OooOOo());
            }
        }
        return z2;
    }

    public final void OooOOOO(long j) {
        UndeliveredElementException eyd3OXAZgV;
        C8519OooO00o oooO00o = (C8519OooO00o) receiveSegment$volatile$FU.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = receivers$volatile$FU;
            long j2 = atomicLongFieldUpdater.get(this);
            if (j >= Math.max(((long) this.capacity) + j2, bufferEnd$volatile$FU.get(this))) {
                if (atomicLongFieldUpdater.compareAndSet(this, j2, j2 + 1)) {
                    long j3 = (long) C8533eyd3OXAZgV.HISPj7KHQ7;
                    long j4 = j2 / j3;
                    int i = (int) (j2 % j3);
                    if (oooO00o.o0000OO0 != j4) {
                        C8519OooO00o OooOOo0 = OooOOo0(j4, oooO00o);
                        if (OooOOo0 == null) {
                            continue;
                        } else {
                            oooO00o = OooOOo0;
                        }
                    }
                    Object Oooo0OO = Oooo0OO(oooO00o, i, (Object) null, j2);
                    if (Oooo0OO != C8533eyd3OXAZgV.FAILED) {
                        oooO00o.Wja3o2vx62();
                        Function1 function1 = this.o0000OO0;
                        if (!(function1 == null || (eyd3OXAZgV = Wja3o2vx62.eyd3OXAZgV(function1, Oooo0OO, (UndeliveredElementException) null)) == null)) {
                            throw eyd3OXAZgV;
                        }
                    } else if (j2 < OooOo0O()) {
                        oooO00o.Wja3o2vx62();
                    }
                }
            } else {
                return;
            }
        }
    }

    public final void OooOOOo() {
        Object eyd3OXAZgV;
        if (!OooOoOO()) {
            C8519OooO00o oooO00o = (C8519OooO00o) bufferEndSegment$volatile$FU.get(this);
            loop0:
            while (true) {
                long andIncrement = bufferEnd$volatile$FU.getAndIncrement(this);
                long j = andIncrement / ((long) C8533eyd3OXAZgV.HISPj7KHQ7);
                if (OooOo0O() <= andIncrement) {
                    if (oooO00o.o0000OO0 < j && oooO00o.eyd3OXAZgV() != null) {
                        OooOoo0(j, oooO00o);
                    }
                    OooOo0o(1);
                    return;
                }
                if (oooO00o.o0000OO0 != j) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = bufferEndSegment$volatile$FU;
                    BufferedChannelKt$createSegmentFunction$1 bufferedChannelKt$createSegmentFunction$1 = BufferedChannelKt$createSegmentFunction$1.INSTANCE;
                    while (true) {
                        eyd3OXAZgV = C8552DxDJysLV5r.eyd3OXAZgV(oooO00o, j, bufferedChannelKt$createSegmentFunction$1);
                        if (C8553HISPj7KHQ7.DxDJysLV5r(eyd3OXAZgV)) {
                            break;
                        }
                        C8566OooOOO Wja3o2vx62 = C8553HISPj7KHQ7.Wja3o2vx62(eyd3OXAZgV);
                        while (true) {
                            C8566OooOOO oooOOO = (C8566OooOOO) atomicReferenceFieldUpdater.get(this);
                            if (oooOOO.o0000OO0 >= Wja3o2vx62.o0000OO0) {
                                break;
                            } else if (!Wja3o2vx62.OooO0Oo()) {
                                break;
                            } else {
                                while (!atomicReferenceFieldUpdater.compareAndSet(this, oooOOO, Wja3o2vx62)) {
                                    if (atomicReferenceFieldUpdater.get(this) != oooOOO) {
                                        if (Wja3o2vx62.OyIbF7L6XB()) {
                                            Wja3o2vx62.cWbN6pumKk();
                                        }
                                    }
                                }
                                if (oooOOO.OyIbF7L6XB()) {
                                    oooOOO.cWbN6pumKk();
                                }
                            }
                        }
                    }
                    C8519OooO00o oooO00o2 = null;
                    if (C8553HISPj7KHQ7.DxDJysLV5r(eyd3OXAZgV)) {
                        OooOO0();
                        OooOoo0(j, oooO00o);
                        OooOo0o(1);
                    } else {
                        C8519OooO00o oooO00o3 = (C8519OooO00o) C8553HISPj7KHQ7.Wja3o2vx62(eyd3OXAZgV);
                        long j2 = oooO00o3.o0000OO0;
                        if (j2 > j) {
                            AtomicLongFieldUpdater atomicLongFieldUpdater = bufferEnd$volatile$FU;
                            long j3 = j2 * ((long) C8533eyd3OXAZgV.HISPj7KHQ7);
                            if (atomicLongFieldUpdater.compareAndSet(this, andIncrement + 1, j3)) {
                                OooOo0o(j3 - andIncrement);
                            } else {
                                OooOo0o(1);
                            }
                        } else {
                            oooO00o2 = oooO00o3;
                        }
                    }
                    if (oooO00o2 == null) {
                        continue;
                    } else {
                        oooO00o = oooO00o2;
                    }
                }
                int i = (int) (andIncrement % ((long) C8533eyd3OXAZgV.HISPj7KHQ7));
                Object OooO = oooO00o.OooO(i);
                if (!(OooO instanceof o000000) || andIncrement < receivers$volatile$FU.get(this) || !oooO00o.OooO0o0(i, OooO, C8533eyd3OXAZgV.RESUMING_BY_EB)) {
                    while (true) {
                        Object OooO2 = oooO00o.OooO(i);
                        if (!(OooO2 instanceof o000000)) {
                            if (OooO2 != C8533eyd3OXAZgV.INTERRUPTED_SEND) {
                                if (OooO2 != null) {
                                    if (OooO2 == C8533eyd3OXAZgV.Wja3o2vx62 || OooO2 == C8533eyd3OXAZgV.POISONED || OooO2 == C8533eyd3OXAZgV.DONE_RCV || OooO2 == C8533eyd3OXAZgV.INTERRUPTED_RCV || OooO2 == C8533eyd3OXAZgV.OooO0oo()) {
                                        break loop0;
                                    } else if (OooO2 != C8533eyd3OXAZgV.RESUMING_BY_RCV) {
                                        throw new IllegalStateException(("Unexpected cell state: " + OooO2).toString());
                                    }
                                } else if (oooO00o.OooO0o0(i, OooO2, C8533eyd3OXAZgV.IN_BUFFER)) {
                                    break loop0;
                                }
                            } else {
                                break;
                            }
                        } else if (andIncrement < receivers$volatile$FU.get(this)) {
                            if (oooO00o.OooO0o0(i, OooO2, new C8527OooOO0((o000000) OooO2))) {
                                break loop0;
                            }
                        } else if (oooO00o.OooO0o0(i, OooO2, C8533eyd3OXAZgV.RESUMING_BY_EB)) {
                            if (Oooo0O0(OooO2, oooO00o, i)) {
                                oooO00o.OooOO0o(i, C8533eyd3OXAZgV.Wja3o2vx62);
                                break;
                            } else {
                                oooO00o.OooOO0o(i, C8533eyd3OXAZgV.INTERRUPTED_SEND);
                                oooO00o.OooOO0(i, false);
                            }
                        }
                    }
                } else if (Oooo0O0(OooO, oooO00o, i)) {
                    oooO00o.OooOO0o(i, C8533eyd3OXAZgV.Wja3o2vx62);
                    break;
                } else {
                    oooO00o.OooOO0o(i, C8533eyd3OXAZgV.INTERRUPTED_SEND);
                    oooO00o.OooOO0(i, false);
                    OooOo0o(1);
                }
            }
            OooOo0o(1);
        }
    }

    public final Throwable OooOOo() {
        return (Throwable) _closeCause$volatile$FU.get(this);
    }

    public final C8519OooO00o OooOOo0(long j, C8519OooO00o oooO00o) {
        Object eyd3OXAZgV;
        long j2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = receiveSegment$volatile$FU;
        int i = C8533eyd3OXAZgV.HISPj7KHQ7;
        BufferedChannelKt$createSegmentFunction$1 bufferedChannelKt$createSegmentFunction$1 = BufferedChannelKt$createSegmentFunction$1.INSTANCE;
        loop0:
        while (true) {
            eyd3OXAZgV = C8552DxDJysLV5r.eyd3OXAZgV(oooO00o, j, bufferedChannelKt$createSegmentFunction$1);
            if (C8553HISPj7KHQ7.DxDJysLV5r(eyd3OXAZgV)) {
                break;
            }
            C8566OooOOO Wja3o2vx62 = C8553HISPj7KHQ7.Wja3o2vx62(eyd3OXAZgV);
            while (true) {
                C8566OooOOO oooOOO = (C8566OooOOO) atomicReferenceFieldUpdater.get(this);
                if (oooOOO.o0000OO0 >= Wja3o2vx62.o0000OO0) {
                    break loop0;
                } else if (Wja3o2vx62.OooO0Oo()) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, oooOOO, Wja3o2vx62)) {
                        if (atomicReferenceFieldUpdater.get(this) != oooOOO) {
                            if (Wja3o2vx62.OyIbF7L6XB()) {
                                Wja3o2vx62.cWbN6pumKk();
                            }
                        }
                    }
                    if (oooOOO.OyIbF7L6XB()) {
                        oooOOO.cWbN6pumKk();
                    }
                }
            }
        }
        if (C8553HISPj7KHQ7.DxDJysLV5r(eyd3OXAZgV)) {
            OooOO0();
            if (oooO00o.o0000OO0 * ((long) C8533eyd3OXAZgV.HISPj7KHQ7) >= OooOo0O()) {
                return null;
            }
            oooO00o.Wja3o2vx62();
            return null;
        }
        C8519OooO00o oooO00o2 = (C8519OooO00o) C8553HISPj7KHQ7.Wja3o2vx62(eyd3OXAZgV);
        boolean OooOoOO = OooOoOO();
        long j3 = oooO00o2.o0000OO0;
        if (!OooOoOO && j <= bufferEnd$volatile$FU.get(this) / ((long) C8533eyd3OXAZgV.HISPj7KHQ7)) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = bufferEndSegment$volatile$FU;
            while (true) {
                C8566OooOOO oooOOO2 = (C8566OooOOO) atomicReferenceFieldUpdater2.get(this);
                if (oooOOO2.o0000OO0 >= j3 || !oooO00o2.OooO0Oo()) {
                    break;
                }
                while (!atomicReferenceFieldUpdater2.compareAndSet(this, oooOOO2, oooO00o2)) {
                    if (atomicReferenceFieldUpdater2.get(this) != oooOOO2) {
                        if (oooO00o2.OyIbF7L6XB()) {
                            oooO00o2.cWbN6pumKk();
                        }
                    }
                }
                if (oooOOO2.OyIbF7L6XB()) {
                    oooOOO2.cWbN6pumKk();
                }
            }
        }
        if (j3 <= j) {
            return oooO00o2;
        }
        long j4 = ((long) C8533eyd3OXAZgV.HISPj7KHQ7) * j3;
        AtomicLongFieldUpdater atomicLongFieldUpdater = receivers$volatile$FU;
        do {
            j2 = atomicLongFieldUpdater.get(this);
            if (j2 >= j4 || receivers$volatile$FU.compareAndSet(this, j2, j4)) {
            }
            j2 = atomicLongFieldUpdater.get(this);
            break;
        } while (receivers$volatile$FU.compareAndSet(this, j2, j4));
        if (j3 * ((long) C8533eyd3OXAZgV.HISPj7KHQ7) >= OooOo0O()) {
            return null;
        }
        oooO00o2.Wja3o2vx62();
        return null;
    }

    public final Throwable OooOOoo() {
        Throwable OooOOo = OooOOo();
        return OooOOo == null ? new ClosedReceiveChannelException("Channel was closed") : OooOOo;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:52:0x00cf, code lost:
        r13 = (oOOO0O0O.oO0oOooo.C8519OooO00o) r13.DxDJysLV5r();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean OooOo(long r13, boolean r15) {
        /*
            r12 = this;
            r0 = 60
            long r0 = r13 >> r0
            int r0 = (int) r0
            r1 = 0
            if (r0 == 0) goto L_0x01af
            r2 = 1
            if (r0 == r2) goto L_0x01af
            r3 = 2
            r4 = 1152921504606846975(0xfffffffffffffff, double:1.2882297539194265E-231)
            if (r0 == r3) goto L_0x010e
            r15 = 3
            if (r0 != r15) goto L_0x00fe
            long r13 = r13 & r4
            oOOO0O0O.oO0oOooo.OooO00o r13 = r12.OooOOO(r13)
            r14 = 0
            r15 = r14
            r0 = r15
        L_0x001e:
            int r3 = oOOO0O0O.oO0oOooo.C8533eyd3OXAZgV.HISPj7KHQ7
            int r3 = r3 - r2
        L_0x0021:
            r4 = -1
            if (r4 >= r3) goto L_0x00cf
            int r5 = oOOO0O0O.oO0oOooo.C8533eyd3OXAZgV.HISPj7KHQ7
            long r5 = (long) r5
            long r7 = r13.o0000OO0
            long r7 = r7 * r5
            long r5 = (long) r3
            long r7 = r7 + r5
        L_0x002c:
            java.lang.Object r5 = r13.OooO(r3)
            oOOO0O0O.oO0oo00O.OooOOOo r6 = oOOO0O0O.oO0oOooo.C8533eyd3OXAZgV.DONE_RCV
            if (r5 == r6) goto L_0x00d7
            oOOO0O0O.oO0oo00O.OooOOOo r6 = oOOO0O0O.oO0oOooo.C8533eyd3OXAZgV.Wja3o2vx62
            kotlin.jvm.functions.Function1 r9 = r12.o0000OO0
            if (r5 != r6) goto L_0x0062
            java.util.concurrent.atomic.AtomicLongFieldUpdater r6 = receivers$volatile$FU
            long r10 = r6.get(r12)
            int r6 = (r7 > r10 ? 1 : (r7 == r10 ? 0 : -1))
            if (r6 < 0) goto L_0x00d7
            oOOO0O0O.oO0oo00O.OooOOOo r6 = oOOO0O0O.oO0oOooo.C8533eyd3OXAZgV.OooO0oo()
            boolean r5 = r13.OooO0o0(r3, r5, r6)
            if (r5 == 0) goto L_0x002c
            if (r9 == 0) goto L_0x005a
            java.lang.Object r4 = r13.OooO0oo(r3)
            kotlinx.coroutines.internal.UndeliveredElementException r15 = kotlinx.coroutines.internal.Wja3o2vx62.eyd3OXAZgV(r9, r4, r15)
        L_0x005a:
            r13.OooOO0O(r3, r14)
            r13.OooO0OO()
            goto L_0x00cb
        L_0x0062:
            oOOO0O0O.oO0oo00O.OooOOOo r6 = oOOO0O0O.oO0oOooo.C8533eyd3OXAZgV.IN_BUFFER
            if (r5 == r6) goto L_0x00be
            if (r5 != 0) goto L_0x006b
            goto L_0x00be
        L_0x006b:
            boolean r6 = r5 instanceof oOOO0O0O.oO0oOoO0.o000000
            if (r6 != 0) goto L_0x0088
            boolean r6 = r5 instanceof oOOO0O0O.oO0oOooo.C8527OooOO0
            if (r6 == 0) goto L_0x0074
            goto L_0x0088
        L_0x0074:
            oOOO0O0O.oO0oo00O.OooOOOo r6 = oOOO0O0O.oO0oOooo.C8533eyd3OXAZgV.RESUMING_BY_EB
            if (r5 == r6) goto L_0x00d7
            oOOO0O0O.oO0oo00O.OooOOOo r6 = oOOO0O0O.oO0oOooo.C8533eyd3OXAZgV.RESUMING_BY_RCV
            if (r5 != r6) goto L_0x0081
            goto L_0x00d7
        L_0x0081:
            oOOO0O0O.oO0oo00O.OooOOOo r6 = oOOO0O0O.oO0oOooo.C8533eyd3OXAZgV.RESUMING_BY_EB
            if (r5 == r6) goto L_0x002c
            goto L_0x00cb
        L_0x0088:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r6 = receivers$volatile$FU
            long r10 = r6.get(r12)
            int r6 = (r7 > r10 ? 1 : (r7 == r10 ? 0 : -1))
            if (r6 < 0) goto L_0x00d7
            boolean r6 = r5 instanceof oOOO0O0O.oO0oOooo.C8527OooOO0
            if (r6 == 0) goto L_0x009c
            r6 = r5
            oOOO0O0O.oO0oOooo.OooOO0 r6 = (oOOO0O0O.oO0oOooo.C8527OooOO0) r6
            oOOO0O0O.oO0oOoO0.o000000 r6 = r6.HISPj7KHQ7
            goto L_0x009f
        L_0x009c:
            r6 = r5
            oOOO0O0O.oO0oOoO0.o000000 r6 = (oOOO0O0O.oO0oOoO0.o000000) r6
        L_0x009f:
            oOOO0O0O.oO0oo00O.OooOOOo r10 = oOOO0O0O.oO0oOooo.C8533eyd3OXAZgV.OooO0oo()
            boolean r5 = r13.OooO0o0(r3, r5, r10)
            if (r5 == 0) goto L_0x002c
            if (r9 == 0) goto L_0x00b3
            java.lang.Object r4 = r13.OooO0oo(r3)
            kotlinx.coroutines.internal.UndeliveredElementException r15 = kotlinx.coroutines.internal.Wja3o2vx62.eyd3OXAZgV(r9, r4, r15)
        L_0x00b3:
            java.lang.Object r0 = oOOO0O0O.oO0oo00O.C8553HISPj7KHQ7.BsUTWEAMAI(r0, r6)
            r13.OooOO0O(r3, r14)
            r13.OooO0OO()
            goto L_0x00cb
        L_0x00be:
            oOOO0O0O.oO0oo00O.OooOOOo r6 = oOOO0O0O.oO0oOooo.C8533eyd3OXAZgV.OooO0oo()
            boolean r5 = r13.OooO0o0(r3, r5, r6)
            if (r5 == 0) goto L_0x002c
            r13.OooO0OO()
        L_0x00cb:
            int r3 = r3 + -1
            goto L_0x0021
        L_0x00cf:
            oOOO0O0O.oO0oo00O.BsUTWEAMAI r13 = r13.DxDJysLV5r()
            oOOO0O0O.oO0oOooo.OooO00o r13 = (oOOO0O0O.oO0oOooo.C8519OooO00o) r13
            if (r13 != 0) goto L_0x001e
        L_0x00d7:
            if (r0 == 0) goto L_0x00f8
            boolean r13 = r0 instanceof java.util.ArrayList
            if (r13 != 0) goto L_0x00e3
            oOOO0O0O.oO0oOoO0.o000000 r0 = (oOOO0O0O.oO0oOoO0.o000000) r0
            r12.Oooo00o(r0, r1)
            goto L_0x00f8
        L_0x00e3:
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r13 = r0.size()
            int r13 = r13 - r2
        L_0x00ea:
            if (r4 >= r13) goto L_0x00f8
            java.lang.Object r14 = r0.get(r13)
            oOOO0O0O.oO0oOoO0.o000000 r14 = (oOOO0O0O.oO0oOoO0.o000000) r14
            r12.Oooo00o(r14, r1)
            int r13 = r13 + -1
            goto L_0x00ea
        L_0x00f8:
            if (r15 != 0) goto L_0x00fd
        L_0x00fa:
            r1 = r2
            goto L_0x01af
        L_0x00fd:
            throw r15
        L_0x00fe:
            java.lang.String r13 = "unexpected close status: "
            java.lang.String r13 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.cWbN6pumKk(r0, r13)
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r13 = r13.toString()
            r14.<init>(r13)
            throw r14
        L_0x010e:
            long r13 = r13 & r4
            r12.OooOOO(r13)
            if (r15 == 0) goto L_0x00fa
        L_0x0114:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r13 = receiveSegment$volatile$FU
            java.lang.Object r14 = r13.get(r12)
            oOOO0O0O.oO0oOooo.OooO00o r14 = (oOOO0O0O.oO0oOooo.C8519OooO00o) r14
            java.util.concurrent.atomic.AtomicLongFieldUpdater r15 = receivers$volatile$FU
            long r5 = r15.get(r12)
            long r3 = r12.OooOo0O()
            int r15 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r15 > 0) goto L_0x012b
            goto L_0x0148
        L_0x012b:
            int r15 = oOOO0O0O.oO0oOooo.C8533eyd3OXAZgV.HISPj7KHQ7
            long r3 = (long) r15
            long r7 = r5 / r3
            long r9 = r14.o0000OO0
            int r15 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r15 == 0) goto L_0x0149
            oOOO0O0O.oO0oOooo.OooO00o r14 = r12.OooOOo0(r7, r14)
            if (r14 != 0) goto L_0x0149
            java.lang.Object r13 = r13.get(r12)
            oOOO0O0O.oO0oOooo.OooO00o r13 = (oOOO0O0O.oO0oOooo.C8519OooO00o) r13
            long r13 = r13.o0000OO0
            int r13 = (r13 > r7 ? 1 : (r13 == r7 ? 0 : -1))
            if (r13 >= 0) goto L_0x0114
        L_0x0148:
            goto L_0x00fa
        L_0x0149:
            r14.Wja3o2vx62()
            long r3 = r5 % r3
            int r13 = (int) r3
        L_0x014f:
            java.lang.Object r15 = r14.OooO(r13)
            if (r15 == 0) goto L_0x0196
            oOOO0O0O.oO0oo00O.OooOOOo r0 = oOOO0O0O.oO0oOooo.C8533eyd3OXAZgV.IN_BUFFER
            if (r15 != r0) goto L_0x015c
            goto L_0x0196
        L_0x015c:
            oOOO0O0O.oO0oo00O.OooOOOo r13 = oOOO0O0O.oO0oOooo.C8533eyd3OXAZgV.Wja3o2vx62
            if (r15 != r13) goto L_0x0161
            goto L_0x01af
        L_0x0161:
            oOOO0O0O.oO0oo00O.OooOOOo r13 = oOOO0O0O.oO0oOooo.C8533eyd3OXAZgV.INTERRUPTED_SEND
            if (r15 != r13) goto L_0x0168
            goto L_0x01a3
        L_0x0168:
            oOOO0O0O.oO0oo00O.OooOOOo r13 = oOOO0O0O.oO0oOooo.C8533eyd3OXAZgV.OooO0oo()
            if (r15 != r13) goto L_0x016f
            goto L_0x01a3
        L_0x016f:
            oOOO0O0O.oO0oo00O.OooOOOo r13 = oOOO0O0O.oO0oOooo.C8533eyd3OXAZgV.DONE_RCV
            if (r15 != r13) goto L_0x0176
            goto L_0x01a3
        L_0x0176:
            oOOO0O0O.oO0oo00O.OooOOOo r13 = oOOO0O0O.oO0oOooo.C8533eyd3OXAZgV.POISONED
            if (r15 != r13) goto L_0x017d
            goto L_0x01a3
        L_0x017d:
            oOOO0O0O.oO0oo00O.OooOOOo r13 = oOOO0O0O.oO0oOooo.C8533eyd3OXAZgV.RESUMING_BY_EB
            if (r15 != r13) goto L_0x0184
            goto L_0x01af
        L_0x0184:
            oOOO0O0O.oO0oo00O.OooOOOo r13 = oOOO0O0O.oO0oOooo.C8533eyd3OXAZgV.RESUMING_BY_RCV
            if (r15 != r13) goto L_0x018b
            goto L_0x01a3
        L_0x018b:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r13 = receivers$volatile$FU
            long r13 = r13.get(r12)
            int r13 = (r5 > r13 ? 1 : (r5 == r13 ? 0 : -1))
            if (r13 != 0) goto L_0x01a3
            goto L_0x01af
        L_0x0196:
            oOOO0O0O.oO0oo00O.OooOOOo r0 = oOOO0O0O.oO0oOooo.C8533eyd3OXAZgV.POISONED
            boolean r15 = r14.OooO0o0(r13, r15, r0)
            if (r15 == 0) goto L_0x014f
            r12.OooOOOo()
        L_0x01a3:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r3 = receivers$volatile$FU
            r13 = 1
            long r7 = r5 + r13
            r4 = r12
            r3.compareAndSet(r4, r5, r7)
            goto L_0x0114
        L_0x01af:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.HISPj7KHQ7.OooOo(long, boolean):boolean");
    }

    public final Throwable OooOo0() {
        Throwable OooOOo = OooOOo();
        return OooOOo == null ? new ClosedSendChannelException("Channel was closed") : OooOOo;
    }

    public final long OooOo00() {
        return receivers$volatile$FU.get(this);
    }

    public final long OooOo0O() {
        return sendersAndCloseStatus$volatile$FU.get(this) & 1152921504606846975L;
    }

    public final void OooOo0o(long j) {
        if ((completedExpandBuffersAndPauseFlag$volatile$FU.addAndGet(this, j) & 4611686018427387904L) != 0) {
            do {
            } while ((completedExpandBuffersAndPauseFlag$volatile$FU.get(this) & 4611686018427387904L) != 0);
        }
    }

    public boolean OooOoO() {
        return false;
    }

    public final boolean OooOoO0() {
        return OooOo(sendersAndCloseStatus$volatile$FU.get(this), true);
    }

    public final boolean OooOoOO() {
        long j = bufferEnd$volatile$FU.get(this);
        return j == 0 || j == Long.MAX_VALUE;
    }

    public final void OooOoo(Object obj, C8586R7N8DF4OVS r7n8df4ovs) {
        Function1 function1 = this.o0000OO0;
        if (function1 != null) {
            Wja3o2vx62.Wja3o2vx62(function1, obj, r7n8df4ovs.getContext());
        }
        r7n8df4ovs.eyd3OXAZgV(C8533eyd3OXAZgV.OooO0oo());
    }

    public final void OooOoo0(long j, C8519OooO00o oooO00o) {
        C8519OooO00o oooO00o2;
        C8519OooO00o oooO00o3;
        while (oooO00o.o0000OO0 < j && (oooO00o3 = (C8519OooO00o) oooO00o.eyd3OXAZgV()) != null) {
            oooO00o = oooO00o3;
        }
        while (true) {
            if (!oooO00o.BsUTWEAMAI() || (oooO00o2 = (C8519OooO00o) oooO00o.eyd3OXAZgV()) == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = bufferEndSegment$volatile$FU;
                while (true) {
                    C8566OooOOO oooOOO = (C8566OooOOO) atomicReferenceFieldUpdater.get(this);
                    if (oooOOO.o0000OO0 < oooO00o.o0000OO0) {
                        if (!oooO00o.OooO0Oo()) {
                            continue;
                            break;
                        }
                        while (!atomicReferenceFieldUpdater.compareAndSet(this, oooOOO, oooO00o)) {
                            if (atomicReferenceFieldUpdater.get(this) != oooOOO) {
                                if (oooO00o.OyIbF7L6XB()) {
                                    oooO00o.cWbN6pumKk();
                                }
                            }
                        }
                        if (oooOOO.OyIbF7L6XB()) {
                            oooOOO.cWbN6pumKk();
                            return;
                        }
                        return;
                    }
                    return;
                }
            }
            oooO00o = oooO00o2;
        }
    }

    public final Object OooOooO(Object obj, C9872eyd3OXAZgV eyd3oxazgv) {
        UndeliveredElementException eyd3OXAZgV;
        C8347OooO0O0 oooO0O0 = new C8347OooO0O0(1, C8275HISPj7KHQ7.Oooo0o0(eyd3oxazgv));
        oooO0O0.OooOO0();
        Function1 function1 = this.o0000OO0;
        if (function1 == null || (eyd3OXAZgV = Wja3o2vx62.eyd3OXAZgV(function1, obj, (UndeliveredElementException) null)) == null) {
            oooO0O0.resumeWith(Result.m4391constructorimpl(kotlin.Wja3o2vx62.HISPj7KHQ7(OooOo0())));
        } else {
            C6887OooO0oo.OooO0O0(eyd3OXAZgV, OooOo0());
            oooO0O0.resumeWith(Result.m4391constructorimpl(kotlin.Wja3o2vx62.HISPj7KHQ7(eyd3OXAZgV)));
        }
        Object OooO = oooO0O0.OooO();
        return OooO == CoroutineSingletons.COROUTINE_SUSPENDED ? OooO : Unit.INSTANCE;
    }

    public final boolean Oooo0(Object obj, Object obj2) {
        if (obj instanceof C8586R7N8DF4OVS) {
            return ((C8586R7N8DF4OVS) obj).DxDJysLV5r(this, obj2);
        }
        boolean z = obj instanceof C8523OooO0o;
        Function1 function1 = null;
        Function1 function12 = this.o0000OO0;
        if (z) {
            C8255OooO0o0.OooOO0O(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.ReceiveCatching<E of kotlinx.coroutines.channels.BufferedChannel>");
            C8347OooO0O0 oooO0O0 = ((C8523OooO0o) obj).o0000OO0;
            C8528OyIbF7L6XB oyIbF7L6XB = new C8528OyIbF7L6XB(obj2);
            if (function12 != null) {
                function1 = Wja3o2vx62.HISPj7KHQ7(function12, obj2, oooO0O0.getContext());
            }
            return C8533eyd3OXAZgV.OooO(oooO0O0, oyIbF7L6XB, function1);
        } else if (obj instanceof C8531Wja3o2vx62) {
            C8255OooO0o0.OooOO0O(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator<E of kotlinx.coroutines.channels.BufferedChannel>");
            return ((C8531Wja3o2vx62) obj).DxDJysLV5r(obj2);
        } else if (obj instanceof C8346OooO00o) {
            C8255OooO0o0.OooOO0O(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<E of kotlinx.coroutines.channels.BufferedChannel>");
            C8346OooO00o oooO00o = (C8346OooO00o) obj;
            if (function12 != null) {
                function1 = Wja3o2vx62.HISPj7KHQ7(function12, obj2, oooO00o.getContext());
            }
            return C8533eyd3OXAZgV.OooO(oooO00o, obj2, function1);
        } else {
            throw new IllegalStateException(("Unexpected receiver type: " + obj).toString());
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0038  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object Oooo000(oOOO0O0O.oO0oOooo.C8519OooO00o r11, int r12, long r13, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r15) {
        /*
            r10 = this;
            boolean r0 = r15 instanceof kotlinx.coroutines.channels.BufferedChannel$receiveCatchingOnNoWaiterSuspend$1
            if (r0 == 0) goto L_0x0013
            r0 = r15
            kotlinx.coroutines.channels.BufferedChannel$receiveCatchingOnNoWaiterSuspend$1 r0 = (kotlinx.coroutines.channels.BufferedChannel$receiveCatchingOnNoWaiterSuspend$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            kotlinx.coroutines.channels.BufferedChannel$receiveCatchingOnNoWaiterSuspend$1 r0 = new kotlinx.coroutines.channels.BufferedChannel$receiveCatchingOnNoWaiterSuspend$1
            r0.<init>(r10, r15)
        L_0x0018:
            java.lang.Object r15 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0038
            if (r2 != r3) goto L_0x0030
            java.lang.Object r11 = r0.L$1
            oOOO0O0O.oO0oOooo.OooO00o r11 = (oOOO0O0O.oO0oOooo.C8519OooO00o) r11
            java.lang.Object r11 = r0.L$0
            kotlinx.coroutines.channels.HISPj7KHQ7 r11 = (kotlinx.coroutines.channels.HISPj7KHQ7) r11
            kotlin.Wja3o2vx62.Wja3o2vx62(r15)
            goto L_0x0129
        L_0x0030:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L_0x0038:
            kotlin.Wja3o2vx62.Wja3o2vx62(r15)
            r0.L$0 = r10
            r0.L$1 = r11
            r0.I$0 = r12
            r0.J$0 = r13
            r0.label = r3
            oOOO0O0O.oOo00OoO.eyd3OXAZgV r15 = oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7.Oooo0o0(r0)
            oOOO0O0O.oO0oOoO0.OooO0O0 r15 = oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7.Oooo000(r15)
            oOOO0O0O.oO0oOooo.OooO0o r0 = new oOOO0O0O.oO0oOooo.OooO0o     // Catch:{ all -> 0x007b }
            r0.<init>(r15)     // Catch:{ all -> 0x007b }
            r2 = r10
            r3 = r11
            r4 = r12
            r5 = r0
            r6 = r13
            java.lang.Object r2 = r2.Oooo0OO(r3, r4, r5, r6)     // Catch:{ all -> 0x007b }
            oOOO0O0O.oO0oo00O.OooOOOo r3 = oOOO0O0O.oO0oOooo.C8533eyd3OXAZgV.SUSPEND     // Catch:{ all -> 0x007b }
            if (r2 != r3) goto L_0x0066
            r0.HISPj7KHQ7(r11, r12)     // Catch:{ all -> 0x007b }
            goto L_0x0120
        L_0x0066:
            oOOO0O0O.oO0oo00O.OooOOOo r12 = oOOO0O0O.oO0oOooo.C8533eyd3OXAZgV.FAILED     // Catch:{ all -> 0x007b }
            r8 = 0
            kotlin.jvm.functions.Function1 r9 = r10.o0000OO0
            if (r2 != r12) goto L_0x010d
            long r2 = r10.OooOo0O()     // Catch:{ all -> 0x007b }
            int r12 = (r13 > r2 ? 1 : (r13 == r2 ? 0 : -1))
            if (r12 >= 0) goto L_0x007e
            r11.Wja3o2vx62()     // Catch:{ all -> 0x007b }
            goto L_0x007e
        L_0x007b:
            r11 = move-exception
            goto L_0x0130
        L_0x007e:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r11 = receiveSegment$volatile$FU     // Catch:{ all -> 0x007b }
            java.lang.Object r11 = r11.get(r10)     // Catch:{ all -> 0x007b }
            oOOO0O0O.oO0oOooo.OooO00o r11 = (oOOO0O0O.oO0oOooo.C8519OooO00o) r11     // Catch:{ all -> 0x007b }
        L_0x0086:
            boolean r12 = r10.OooOoO0()     // Catch:{ all -> 0x007b }
            if (r12 == 0) goto L_0x00a3
            java.lang.Throwable r11 = r10.OooOOo()     // Catch:{ all -> 0x007b }
            oOOO0O0O.oO0oOooo.cWbN6pumKk r12 = new oOOO0O0O.oO0oOooo.cWbN6pumKk     // Catch:{ all -> 0x007b }
            r12.<init>(r11)     // Catch:{ all -> 0x007b }
            oOOO0O0O.oO0oOooo.OyIbF7L6XB r11 = new oOOO0O0O.oO0oOooo.OyIbF7L6XB     // Catch:{ all -> 0x007b }
            r11.<init>(r12)     // Catch:{ all -> 0x007b }
            java.lang.Object r11 = kotlin.Result.m4391constructorimpl(r11)     // Catch:{ all -> 0x007b }
            r15.resumeWith(r11)     // Catch:{ all -> 0x007b }
            goto L_0x0120
        L_0x00a3:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r12 = receivers$volatile$FU     // Catch:{ all -> 0x007b }
            long r12 = r12.getAndIncrement(r10)     // Catch:{ all -> 0x007b }
            int r14 = oOOO0O0O.oO0oOooo.C8533eyd3OXAZgV.HISPj7KHQ7     // Catch:{ all -> 0x007b }
            long r2 = (long) r14     // Catch:{ all -> 0x007b }
            long r2 = r12 / r2
            long r4 = (long) r14     // Catch:{ all -> 0x007b }
            long r4 = r12 % r4
            int r14 = (int) r4     // Catch:{ all -> 0x007b }
            long r4 = r11.o0000OO0     // Catch:{ all -> 0x007b }
            int r4 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r4 == 0) goto L_0x00c0
            oOOO0O0O.oO0oOooo.OooO00o r2 = r10.OooOOo0(r2, r11)     // Catch:{ all -> 0x007b }
            if (r2 != 0) goto L_0x00bf
            goto L_0x0086
        L_0x00bf:
            r11 = r2
        L_0x00c0:
            r2 = r10
            r3 = r11
            r4 = r14
            r5 = r0
            r6 = r12
            java.lang.Object r2 = r2.Oooo0OO(r3, r4, r5, r6)     // Catch:{ all -> 0x007b }
            oOOO0O0O.oO0oo00O.OooOOOo r3 = oOOO0O0O.oO0oOooo.C8533eyd3OXAZgV.SUSPEND     // Catch:{ all -> 0x007b }
            if (r2 != r3) goto L_0x00d3
            r0.HISPj7KHQ7(r11, r14)     // Catch:{ all -> 0x007b }
            goto L_0x0120
        L_0x00d3:
            oOOO0O0O.oO0oo00O.OooOOOo r14 = oOOO0O0O.oO0oOooo.C8533eyd3OXAZgV.FAILED     // Catch:{ all -> 0x007b }
            if (r2 != r14) goto L_0x00e5
            long r2 = r10.OooOo0O()     // Catch:{ all -> 0x007b }
            int r12 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r12 >= 0) goto L_0x0086
            r11.Wja3o2vx62()     // Catch:{ all -> 0x007b }
            goto L_0x0086
        L_0x00e5:
            oOOO0O0O.oO0oo00O.OooOOOo r12 = oOOO0O0O.oO0oOooo.C8533eyd3OXAZgV.SUSPEND_NO_WAITER     // Catch:{ all -> 0x007b }
            if (r2 == r12) goto L_0x0101
            r11.Wja3o2vx62()     // Catch:{ all -> 0x007b }
            oOOO0O0O.oO0oOooo.OyIbF7L6XB r11 = new oOOO0O0O.oO0oOooo.OyIbF7L6XB     // Catch:{ all -> 0x007b }
            r11.<init>(r2)     // Catch:{ all -> 0x007b }
            if (r9 == 0) goto L_0x00fd
            oOOO0O0O.oOo00OoO.SJowARcXwM r12 = r15.getContext()     // Catch:{ all -> 0x007b }
            kotlin.jvm.functions.Function1 r8 = kotlinx.coroutines.internal.Wja3o2vx62.HISPj7KHQ7(r9, r2, r12)     // Catch:{ all -> 0x007b }
        L_0x00fd:
            r15.OooOO0O(r8, r11)     // Catch:{ all -> 0x007b }
            goto L_0x0120
        L_0x0101:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException     // Catch:{ all -> 0x007b }
            java.lang.String r12 = "unexpected"
            java.lang.String r12 = r12.toString()     // Catch:{ all -> 0x007b }
            r11.<init>(r12)     // Catch:{ all -> 0x007b }
            throw r11     // Catch:{ all -> 0x007b }
        L_0x010d:
            r11.Wja3o2vx62()     // Catch:{ all -> 0x007b }
            oOOO0O0O.oO0oOooo.OyIbF7L6XB r11 = new oOOO0O0O.oO0oOooo.OyIbF7L6XB     // Catch:{ all -> 0x007b }
            r11.<init>(r2)     // Catch:{ all -> 0x007b }
            if (r9 == 0) goto L_0x00fd
            oOOO0O0O.oOo00OoO.SJowARcXwM r12 = r15.getContext()     // Catch:{ all -> 0x007b }
            kotlin.jvm.functions.Function1 r8 = kotlinx.coroutines.internal.Wja3o2vx62.HISPj7KHQ7(r9, r2, r12)     // Catch:{ all -> 0x007b }
            goto L_0x00fd
        L_0x0120:
            java.lang.Object r15 = r15.OooO()
            kotlin.coroutines.intrinsics.CoroutineSingletons r11 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            if (r15 != r1) goto L_0x0129
            return r1
        L_0x0129:
            oOOO0O0O.oO0oOooo.OyIbF7L6XB r15 = (oOOO0O0O.oO0oOooo.C8528OyIbF7L6XB) r15
            java.lang.Object r11 = r15.DxDJysLV5r()
            return r11
        L_0x0130:
            r15.OooOo00()
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.HISPj7KHQ7.Oooo000(oOOO0O0O.oO0oOooo.OooO00o, int, long, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:34:0x0084, code lost:
        r15.eyd3OXAZgV(kotlin.Unit.INSTANCE);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void Oooo00O(java.lang.Object r14, oOOO0O0O.oO0oo0O0.C8586R7N8DF4OVS r15) {
        /*
            r13 = this;
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = sendSegment$volatile$FU
            java.lang.Object r0 = r0.get(r13)
            oOOO0O0O.oO0oOooo.OooO00o r0 = (oOOO0O0O.oO0oOooo.C8519OooO00o) r0
        L_0x0008:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r1 = sendersAndCloseStatus$volatile$FU
            long r1 = r1.getAndIncrement(r13)
            r3 = 1152921504606846975(0xfffffffffffffff, double:1.2882297539194265E-231)
            long r3 = r3 & r1
            r5 = 0
            boolean r1 = r13.OooOo(r1, r5)
            int r2 = oOOO0O0O.oO0oOooo.C8533eyd3OXAZgV.HISPj7KHQ7
            long r5 = (long) r2
            long r7 = r3 / r5
            long r5 = r3 % r5
            int r2 = (int) r5
            long r5 = r0.o0000OO0
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r5 == 0) goto L_0x0035
            oOOO0O0O.oO0oOooo.OooO00o r5 = eyd3OXAZgV(r13, r7, r0)
            if (r5 != 0) goto L_0x0034
            if (r1 == 0) goto L_0x0008
        L_0x002f:
            r13.OooOoo(r14, r15)
            goto L_0x008e
        L_0x0034:
            r0 = r5
        L_0x0035:
            r5 = r13
            r6 = r0
            r7 = r2
            r8 = r14
            r9 = r3
            r11 = r15
            r12 = r1
            int r5 = OooOO0O(r5, r6, r7, r8, r9, r11, r12)
            if (r5 == 0) goto L_0x008a
            r6 = 1
            if (r5 == r6) goto L_0x0084
            r6 = 2
            if (r5 == r6) goto L_0x0070
            r1 = 3
            if (r5 == r1) goto L_0x0064
            r1 = 4
            if (r5 == r1) goto L_0x0056
            r1 = 5
            if (r5 == r1) goto L_0x0052
            goto L_0x0008
        L_0x0052:
            r0.Wja3o2vx62()
            goto L_0x0008
        L_0x0056:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r1 = receivers$volatile$FU
            long r1 = r1.get(r13)
            int r1 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r1 >= 0) goto L_0x002f
            r0.Wja3o2vx62()
            goto L_0x002f
        L_0x0064:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r15 = "unexpected"
            java.lang.String r15 = r15.toString()
            r14.<init>(r15)
            throw r14
        L_0x0070:
            if (r1 == 0) goto L_0x0076
            r0.OooO0OO()
            goto L_0x002f
        L_0x0076:
            boolean r14 = r15 instanceof oOOO0O0O.oO0oOoO0.o000000
            if (r14 == 0) goto L_0x007d
            oOOO0O0O.oO0oOoO0.o000000 r15 = (oOOO0O0O.oO0oOoO0.o000000) r15
            goto L_0x007e
        L_0x007d:
            r15 = 0
        L_0x007e:
            if (r15 == 0) goto L_0x008e
            OooO0OO(r13, r15, r0, r2)
            goto L_0x008e
        L_0x0084:
            kotlin.Unit r14 = kotlin.Unit.INSTANCE
            r15.eyd3OXAZgV(r14)
            goto L_0x008e
        L_0x008a:
            r0.Wja3o2vx62()
            goto L_0x0084
        L_0x008e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.HISPj7KHQ7.Oooo00O(java.lang.Object, oOOO0O0O.oO0oo0O0.R7N8DF4OVS):void");
    }

    public final void Oooo00o(o000000 o000000, boolean z) {
        if (o000000 instanceof C8346OooO00o) {
            ((C9872eyd3OXAZgV) o000000).resumeWith(Result.m4391constructorimpl(kotlin.Wja3o2vx62.HISPj7KHQ7(z ? OooOOoo() : OooOo0())));
        } else if (o000000 instanceof C8523OooO0o) {
            ((C8523OooO0o) o000000).o0000OO0.resumeWith(Result.m4391constructorimpl(new C8528OyIbF7L6XB(new C8532cWbN6pumKk(OooOOo()))));
        } else if (o000000 instanceof C8531Wja3o2vx62) {
            ((C8531Wja3o2vx62) o000000).BsUTWEAMAI();
        } else if (o000000 instanceof C8586R7N8DF4OVS) {
            ((C8586R7N8DF4OVS) o000000).DxDJysLV5r(this, C8533eyd3OXAZgV.OooO0oo());
        } else {
            throw new IllegalStateException(("Unexpected waiter: " + o000000).toString());
        }
    }

    public final boolean Oooo0O0(Object obj, C8519OooO00o oooO00o, int i) {
        TrySelectDetailedResult trySelectDetailedResult;
        if (obj instanceof C8346OooO00o) {
            C8255OooO0o0.OooOO0O(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
            return C8533eyd3OXAZgV.OooO((C8346OooO00o) obj, Unit.INSTANCE, (Function1) null);
        } else if (obj instanceof C8586R7N8DF4OVS) {
            C8255OooO0o0.OooOO0O(obj, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation<*>");
            int OooO0Oo = ((kotlinx.coroutines.selects.Wja3o2vx62) obj).OooO0Oo(this, Unit.INSTANCE);
            int i2 = eyd3OXAZgV.HISPj7KHQ7;
            if (OooO0Oo == 0) {
                trySelectDetailedResult = TrySelectDetailedResult.SUCCESSFUL;
            } else if (OooO0Oo == 1) {
                trySelectDetailedResult = TrySelectDetailedResult.REREGISTER;
            } else if (OooO0Oo == 2) {
                trySelectDetailedResult = TrySelectDetailedResult.CANCELLED;
            } else if (OooO0Oo == 3) {
                trySelectDetailedResult = TrySelectDetailedResult.ALREADY_SELECTED;
            } else {
                throw new IllegalStateException(("Unexpected internal result: " + OooO0Oo).toString());
            }
            if (trySelectDetailedResult == TrySelectDetailedResult.REREGISTER) {
                oooO00o.OooOO0O(i, (Object) null);
            }
            return trySelectDetailedResult == TrySelectDetailedResult.SUCCESSFUL;
        } else {
            throw new IllegalStateException(("Unexpected waiter: " + obj).toString());
        }
    }

    public final Object Oooo0OO(C8519OooO00o oooO00o, int i, Object obj, long j) {
        Object OooO = oooO00o.OooO(i);
        if (OooO == null) {
            if (j >= (sendersAndCloseStatus$volatile$FU.get(this) & 1152921504606846975L)) {
                if (obj == null) {
                    return C8533eyd3OXAZgV.SUSPEND_NO_WAITER;
                }
                if (oooO00o.OooO0o0(i, OooO, obj)) {
                    OooOOOo();
                    return C8533eyd3OXAZgV.SUSPEND;
                }
            }
        } else if (OooO == C8533eyd3OXAZgV.Wja3o2vx62 && oooO00o.OooO0o0(i, OooO, C8533eyd3OXAZgV.DONE_RCV)) {
            OooOOOo();
            Object OooO0oo = oooO00o.OooO0oo(i);
            oooO00o.OooOO0O(i, (Object) null);
            return OooO0oo;
        }
        while (true) {
            Object OooO2 = oooO00o.OooO(i);
            if (OooO2 == null || OooO2 == C8533eyd3OXAZgV.IN_BUFFER) {
                if (j < (sendersAndCloseStatus$volatile$FU.get(this) & 1152921504606846975L)) {
                    if (oooO00o.OooO0o0(i, OooO2, C8533eyd3OXAZgV.POISONED)) {
                        OooOOOo();
                        return C8533eyd3OXAZgV.FAILED;
                    }
                } else if (obj == null) {
                    return C8533eyd3OXAZgV.SUSPEND_NO_WAITER;
                } else {
                    if (oooO00o.OooO0o0(i, OooO2, obj)) {
                        OooOOOo();
                        return C8533eyd3OXAZgV.SUSPEND;
                    }
                }
            } else if (OooO2 == C8533eyd3OXAZgV.Wja3o2vx62) {
                if (oooO00o.OooO0o0(i, OooO2, C8533eyd3OXAZgV.DONE_RCV)) {
                    OooOOOo();
                    Object OooO0oo2 = oooO00o.OooO0oo(i);
                    oooO00o.OooOO0O(i, (Object) null);
                    return OooO0oo2;
                }
            } else if (OooO2 == C8533eyd3OXAZgV.INTERRUPTED_SEND) {
                return C8533eyd3OXAZgV.FAILED;
            } else {
                if (OooO2 == C8533eyd3OXAZgV.POISONED) {
                    return C8533eyd3OXAZgV.FAILED;
                }
                if (OooO2 == C8533eyd3OXAZgV.OooO0oo()) {
                    OooOOOo();
                    return C8533eyd3OXAZgV.FAILED;
                } else if (OooO2 != C8533eyd3OXAZgV.RESUMING_BY_EB && oooO00o.OooO0o0(i, OooO2, C8533eyd3OXAZgV.RESUMING_BY_RCV)) {
                    boolean z = OooO2 instanceof C8527OooOO0;
                    if (z) {
                        OooO2 = ((C8527OooOO0) OooO2).HISPj7KHQ7;
                    }
                    if (Oooo0O0(OooO2, oooO00o, i)) {
                        oooO00o.OooOO0o(i, C8533eyd3OXAZgV.DONE_RCV);
                        OooOOOo();
                        Object OooO0oo3 = oooO00o.OooO0oo(i);
                        oooO00o.OooOO0O(i, (Object) null);
                        return OooO0oo3;
                    }
                    oooO00o.OooOO0o(i, C8533eyd3OXAZgV.INTERRUPTED_SEND);
                    oooO00o.OooOO0(i, false);
                    if (z) {
                        OooOOOo();
                    }
                    return C8533eyd3OXAZgV.FAILED;
                }
            }
        }
    }

    public final void Oooo0o(long j) {
        long j2;
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j3;
        if (!OooOoOO()) {
            do {
            } while (bufferEnd$volatile$FU.get(this) <= j);
            int DxDJysLV5r = C8533eyd3OXAZgV.EXPAND_BUFFER_COMPLETION_WAIT_ITERATIONS;
            int i = 0;
            while (i < DxDJysLV5r) {
                AtomicLongFieldUpdater atomicLongFieldUpdater2 = bufferEnd$volatile$FU;
                long j4 = atomicLongFieldUpdater2.get(this);
                if (j4 != (4611686018427387903L & completedExpandBuffersAndPauseFlag$volatile$FU.get(this)) || j4 != atomicLongFieldUpdater2.get(this)) {
                    i++;
                } else {
                    return;
                }
            }
            AtomicLongFieldUpdater atomicLongFieldUpdater3 = completedExpandBuffersAndPauseFlag$volatile$FU;
            do {
                j2 = atomicLongFieldUpdater3.get(this);
            } while (!atomicLongFieldUpdater3.compareAndSet(this, j2, 4611686018427387904L + (j2 & 4611686018427387903L)));
            while (true) {
                AtomicLongFieldUpdater atomicLongFieldUpdater4 = bufferEnd$volatile$FU;
                long j5 = atomicLongFieldUpdater4.get(this);
                atomicLongFieldUpdater = completedExpandBuffersAndPauseFlag$volatile$FU;
                long j6 = atomicLongFieldUpdater.get(this);
                long j7 = j6 & 4611686018427387903L;
                boolean z = (j6 & 4611686018427387904L) != 0;
                if (j5 == j7 && j5 == atomicLongFieldUpdater4.get(this)) {
                    break;
                } else if (!z) {
                    atomicLongFieldUpdater.compareAndSet(this, j6, j7 + 4611686018427387904L);
                }
            }
            do {
                j3 = atomicLongFieldUpdater.get(this);
            } while (!atomicLongFieldUpdater.compareAndSet(this, j3, j3 & 4611686018427387903L));
        }
    }

    public final int Oooo0o0(C8519OooO00o oooO00o, int i, Object obj, long j, Object obj2, boolean z) {
        while (true) {
            Object OooO = oooO00o.OooO(i);
            if (OooO == null) {
                if (!OooOO0o(j) || z) {
                    if (z) {
                        if (oooO00o.OooO0o0(i, (Object) null, C8533eyd3OXAZgV.INTERRUPTED_SEND)) {
                            oooO00o.OooOO0(i, false);
                            return 4;
                        }
                    } else if (obj2 == null) {
                        return 3;
                    } else {
                        if (oooO00o.OooO0o0(i, (Object) null, obj2)) {
                            return 2;
                        }
                    }
                } else if (oooO00o.OooO0o0(i, (Object) null, C8533eyd3OXAZgV.Wja3o2vx62)) {
                    return 1;
                }
            } else if (OooO == C8533eyd3OXAZgV.IN_BUFFER) {
                if (oooO00o.OooO0o0(i, OooO, C8533eyd3OXAZgV.Wja3o2vx62)) {
                    return 1;
                }
            } else if (OooO == C8533eyd3OXAZgV.INTERRUPTED_RCV) {
                oooO00o.OooOO0O(i, (Object) null);
                return 5;
            } else if (OooO == C8533eyd3OXAZgV.POISONED) {
                oooO00o.OooOO0O(i, (Object) null);
                return 5;
            } else if (OooO == C8533eyd3OXAZgV.OooO0oo()) {
                oooO00o.OooOO0O(i, (Object) null);
                OooOO0();
                return 4;
            } else {
                oooO00o.OooOO0O(i, (Object) null);
                if (OooO instanceof C8527OooOO0) {
                    OooO = ((C8527OooOO0) OooO).HISPj7KHQ7;
                }
                if (Oooo0(OooO, obj)) {
                    oooO00o.OooOO0o(i, C8533eyd3OXAZgV.DONE_RCV);
                    return 0;
                }
                if (oooO00o.OooO0o(i, C8533eyd3OXAZgV.INTERRUPTED_RCV) != C8533eyd3OXAZgV.INTERRUPTED_RCV) {
                    oooO00o.OooOO0(i, true);
                }
                return 5;
            }
        }
    }

    public final Object R7N8DF4OVS(C9872eyd3OXAZgV eyd3oxazgv) {
        C8519OooO00o oooO00o = (C8519OooO00o) receiveSegment$volatile$FU.get(this);
        while (!OooOoO0()) {
            long andIncrement = receivers$volatile$FU.getAndIncrement(this);
            long j = (long) C8533eyd3OXAZgV.HISPj7KHQ7;
            long j2 = andIncrement / j;
            int i = (int) (andIncrement % j);
            if (oooO00o.o0000OO0 != j2) {
                C8519OooO00o OooOOo0 = OooOOo0(j2, oooO00o);
                if (OooOOo0 == null) {
                    continue;
                } else {
                    oooO00o = OooOOo0;
                }
            }
            Object Oooo0OO = Oooo0OO(oooO00o, i, (Object) null, andIncrement);
            if (Oooo0OO == C8533eyd3OXAZgV.SUSPEND) {
                throw new IllegalStateException("unexpected".toString());
            } else if (Oooo0OO == C8533eyd3OXAZgV.FAILED) {
                if (andIncrement < OooOo0O()) {
                    oooO00o.Wja3o2vx62();
                }
            } else if (Oooo0OO == C8533eyd3OXAZgV.SUSPEND_NO_WAITER) {
                C8347OooO0O0 Oooo000 = C8275HISPj7KHQ7.Oooo000(C8275HISPj7KHQ7.Oooo0o0(eyd3oxazgv));
                try {
                    Object Oooo0OO2 = Oooo0OO(oooO00o, i, Oooo000, andIncrement);
                    if (Oooo0OO2 == C8533eyd3OXAZgV.SUSPEND) {
                        Oooo000.HISPj7KHQ7(oooO00o, i);
                    } else {
                        C8569OooOOOo BsUTWEAMAI = C8533eyd3OXAZgV.FAILED;
                        Function1 function1 = null;
                        Function1 function12 = this.o0000OO0;
                        if (Oooo0OO2 == BsUTWEAMAI) {
                            if (andIncrement < OooOo0O()) {
                                oooO00o.Wja3o2vx62();
                            }
                            C8519OooO00o oooO00o2 = (C8519OooO00o) receiveSegment$volatile$FU.get(this);
                            while (true) {
                                if (OooOoO0()) {
                                    Oooo000.resumeWith(Result.m4391constructorimpl(kotlin.Wja3o2vx62.HISPj7KHQ7(OooOOoo())));
                                    break;
                                }
                                long andIncrement2 = receivers$volatile$FU.getAndIncrement(this);
                                long j3 = (long) C8533eyd3OXAZgV.HISPj7KHQ7;
                                long j4 = andIncrement2 / j3;
                                int i2 = (int) (andIncrement2 % j3);
                                if (oooO00o2.o0000OO0 != j4) {
                                    C8519OooO00o OooOOo02 = OooOOo0(j4, oooO00o2);
                                    if (OooOOo02 != null) {
                                        oooO00o2 = OooOOo02;
                                    }
                                }
                                Oooo0OO2 = Oooo0OO(oooO00o2, i2, Oooo000, andIncrement2);
                                if (Oooo0OO2 == C8533eyd3OXAZgV.SUSPEND) {
                                    Oooo000.HISPj7KHQ7(oooO00o2, i2);
                                    break;
                                } else if (Oooo0OO2 == C8533eyd3OXAZgV.FAILED) {
                                    if (andIncrement2 < OooOo0O()) {
                                        oooO00o2.Wja3o2vx62();
                                    }
                                } else if (Oooo0OO2 != C8533eyd3OXAZgV.SUSPEND_NO_WAITER) {
                                    oooO00o2.Wja3o2vx62();
                                    if (function12 != null) {
                                        function1 = Wja3o2vx62.HISPj7KHQ7(function12, Oooo0OO2, Oooo000.getContext());
                                    }
                                } else {
                                    throw new IllegalStateException("unexpected".toString());
                                }
                            }
                        } else {
                            oooO00o.Wja3o2vx62();
                            if (function12 != null) {
                                function1 = Wja3o2vx62.HISPj7KHQ7(function12, Oooo0OO2, Oooo000.getContext());
                            }
                        }
                        Oooo000.OooOO0O(function1, Oooo0OO2);
                    }
                    Object OooO = Oooo000.OooO();
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    return OooO;
                } catch (Throwable th) {
                    Oooo000.OooOo00();
                    throw th;
                }
            } else {
                oooO00o.Wja3o2vx62();
                return Oooo0OO;
            }
        }
        Throwable OooOOoo = OooOOoo();
        int i3 = C8568OooOOOO.HISPj7KHQ7;
        throw OooOOoo;
    }

    public Object SJowARcXwM(Object obj) {
        C8519OooO00o oooO00o;
        long j = sendersAndCloseStatus$volatile$FU.get(this);
        boolean z = false;
        if (OooOo(j, false) ? false : !OooOO0o(j & 1152921504606846975L)) {
            return C8528OyIbF7L6XB.failed;
        }
        C8569OooOOOo cWbN6pumKk = C8533eyd3OXAZgV.INTERRUPTED_SEND;
        C8519OooO00o oooO00o2 = (C8519OooO00o) sendSegment$volatile$FU.get(this);
        while (true) {
            long andIncrement = sendersAndCloseStatus$volatile$FU.getAndIncrement(this);
            long j2 = andIncrement & 1152921504606846975L;
            boolean OooOo = OooOo(andIncrement, z);
            int i = C8533eyd3OXAZgV.HISPj7KHQ7;
            long j3 = j2 / ((long) i);
            int i2 = (int) (j2 % ((long) i));
            if (oooO00o2.o0000OO0 != j3) {
                C8519OooO00o eyd3OXAZgV = eyd3OXAZgV(this, j3, oooO00o2);
                if (eyd3OXAZgV != null) {
                    oooO00o = eyd3OXAZgV;
                } else if (OooOo) {
                    return new C8532cWbN6pumKk(OooOo0());
                }
            } else {
                oooO00o = oooO00o2;
            }
            C8519OooO00o oooO00o3 = oooO00o;
            int i3 = i2;
            int OooOO0O = OooOO0O(this, oooO00o, i2, obj, j2, cWbN6pumKk, OooOo);
            if (OooOO0O != 0) {
                if (OooOO0O == 1) {
                    break;
                } else if (OooOO0O != 2) {
                    if (OooOO0O == 3) {
                        throw new IllegalStateException("unexpected".toString());
                    } else if (OooOO0O != 4) {
                        if (OooOO0O == 5) {
                            oooO00o3.Wja3o2vx62();
                        }
                        oooO00o2 = oooO00o3;
                        z = false;
                    } else {
                        if (j2 < receivers$volatile$FU.get(this)) {
                            oooO00o3.Wja3o2vx62();
                        }
                        return new C8532cWbN6pumKk(OooOo0());
                    }
                } else if (OooOo) {
                    oooO00o3.OooO0OO();
                    return new C8532cWbN6pumKk(OooOo0());
                } else {
                    o000000 o000000 = cWbN6pumKk instanceof o000000 ? (o000000) cWbN6pumKk : null;
                    C8519OooO00o oooO00o4 = oooO00o3;
                    if (o000000 != null) {
                        OooO0OO(this, o000000, oooO00o4, i3);
                    }
                    oooO00o4.OooO0OO();
                    return C8528OyIbF7L6XB.failed;
                }
            } else {
                oooO00o3.Wja3o2vx62();
                break;
            }
        }
        return Unit.INSTANCE;
    }

    public final void Wja3o2vx62(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new CancellationException("Channel was cancelled");
        }
        OooOOO0(true, cancellationException);
    }

    public final C8531Wja3o2vx62 iterator() {
        return new C8531Wja3o2vx62(this);
    }

    /* JADX WARNING: type inference failed for: r2v14, types: [oOOO0O0O.oO0oo00O.BsUTWEAMAI] */
    /* JADX WARNING: Code restructure failed: missing block: B:84:0x01cd, code lost:
        r3 = r3.eyd3OXAZgV();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:85:0x01d4, code lost:
        if (r3 != null) goto L_0x01f5;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String toString() {
        /*
            r16 = this;
            r0 = r16
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.util.concurrent.atomic.AtomicLongFieldUpdater r2 = sendersAndCloseStatus$volatile$FU
            long r2 = r2.get(r0)
            r4 = 60
            long r2 = r2 >> r4
            int r2 = (int) r2
            r3 = 3
            r4 = 2
            if (r2 == r4) goto L_0x001e
            if (r2 == r3) goto L_0x0018
            goto L_0x0023
        L_0x0018:
            java.lang.String r2 = "cancelled,"
            r1.append(r2)
            goto L_0x0023
        L_0x001e:
            java.lang.String r2 = "closed,"
            r1.append(r2)
        L_0x0023:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r5 = "capacity="
            r2.<init>(r5)
            int r5 = r0.capacity
            r2.append(r5)
            r5 = 44
            r2.append(r5)
            java.lang.String r2 = r2.toString()
            r1.append(r2)
            java.lang.String r2 = "data=["
            r1.append(r2)
            oOOO0O0O.oO0oOooo.OooO00o[] r2 = new oOOO0O0O.oO0oOooo.C8519OooO00o[r3]
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r3 = receiveSegment$volatile$FU
            java.lang.Object r3 = r3.get(r0)
            r6 = 0
            r2[r6] = r3
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r3 = sendSegment$volatile$FU
            java.lang.Object r3 = r3.get(r0)
            r7 = 1
            r2[r7] = r3
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r3 = bufferEndSegment$volatile$FU
            java.lang.Object r3 = r3.get(r0)
            r2[r4] = r3
            java.util.List r2 = oOOO0O0O.oO0oO0.OooOO0O.o00Ooo(r2)
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r2 = r2.iterator()
        L_0x006b:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L_0x0082
            java.lang.Object r4 = r2.next()
            r8 = r4
            oOOO0O0O.oO0oOooo.OooO00o r8 = (oOOO0O0O.oO0oOooo.C8519OooO00o) r8
            oOOO0O0O.oO0oOooo.OooO00o r9 = oOOO0O0O.oO0oOooo.C8533eyd3OXAZgV.NULL_SEGMENT
            if (r8 == r9) goto L_0x006b
            r3.add(r4)
            goto L_0x006b
        L_0x0082:
            java.util.Iterator r2 = r3.iterator()
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x01f9
            java.lang.Object r3 = r2.next()
            boolean r4 = r2.hasNext()
            if (r4 != 0) goto L_0x0097
            goto L_0x00b1
        L_0x0097:
            r4 = r3
            oOOO0O0O.oO0oOooo.OooO00o r4 = (oOOO0O0O.oO0oOooo.C8519OooO00o) r4
            long r8 = r4.o0000OO0
        L_0x009c:
            java.lang.Object r4 = r2.next()
            r10 = r4
            oOOO0O0O.oO0oOooo.OooO00o r10 = (oOOO0O0O.oO0oOooo.C8519OooO00o) r10
            long r10 = r10.o0000OO0
            int r12 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r12 <= 0) goto L_0x00ab
            r3 = r4
            r8 = r10
        L_0x00ab:
            boolean r4 = r2.hasNext()
            if (r4 != 0) goto L_0x009c
        L_0x00b1:
            oOOO0O0O.oO0oOooo.OooO00o r3 = (oOOO0O0O.oO0oOooo.C8519OooO00o) r3
            java.util.concurrent.atomic.AtomicLongFieldUpdater r2 = receivers$volatile$FU
            long r10 = r2.get(r0)
            long r12 = r16.OooOo0O()
        L_0x00bd:
            int r2 = oOOO0O0O.oO0oOooo.C8533eyd3OXAZgV.HISPj7KHQ7
            r4 = r6
        L_0x00c0:
            if (r4 >= r2) goto L_0x01cd
            long r8 = r3.o0000OO0
            int r14 = oOOO0O0O.oO0oOooo.C8533eyd3OXAZgV.HISPj7KHQ7
            long r14 = (long) r14
            long r8 = r8 * r14
            long r14 = (long) r4
            long r8 = r8 + r14
            int r14 = (r8 > r12 ? 1 : (r8 == r12 ? 0 : -1))
            if (r14 < 0) goto L_0x00d2
            int r15 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r15 >= 0) goto L_0x01d6
        L_0x00d2:
            java.lang.Object r15 = r3.OooO(r4)
            java.lang.Object r6 = r3.OooO0oo(r4)
            boolean r7 = r15 instanceof oOOO0O0O.oO0oOoO0.C8346OooO00o
            if (r7 == 0) goto L_0x00f4
            int r7 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r7 >= 0) goto L_0x00e8
            if (r14 < 0) goto L_0x00e8
            java.lang.String r7 = "receive"
            goto L_0x0196
        L_0x00e8:
            if (r14 >= 0) goto L_0x00f0
            if (r7 < 0) goto L_0x00f0
            java.lang.String r7 = "send"
            goto L_0x0196
        L_0x00f0:
            java.lang.String r7 = "cont"
            goto L_0x0196
        L_0x00f4:
            boolean r7 = r15 instanceof oOOO0O0O.oO0oo0O0.C8586R7N8DF4OVS
            if (r7 == 0) goto L_0x010e
            int r7 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r7 >= 0) goto L_0x0102
            if (r14 < 0) goto L_0x0102
            java.lang.String r7 = "onReceive"
            goto L_0x0196
        L_0x0102:
            if (r14 >= 0) goto L_0x010a
            if (r7 < 0) goto L_0x010a
            java.lang.String r7 = "onSend"
            goto L_0x0196
        L_0x010a:
            java.lang.String r7 = "select"
            goto L_0x0196
        L_0x010e:
            boolean r7 = r15 instanceof oOOO0O0O.oO0oOooo.C8523OooO0o
            if (r7 == 0) goto L_0x0116
            java.lang.String r7 = "receiveCatching"
            goto L_0x0196
        L_0x0116:
            boolean r7 = r15 instanceof oOOO0O0O.oO0oOooo.C8527OooOO0
            if (r7 == 0) goto L_0x012f
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "EB("
            r7.<init>(r8)
            r7.append(r15)
            r8 = 41
            r7.append(r8)
            java.lang.String r7 = r7.toString()
            goto L_0x0196
        L_0x012f:
            oOOO0O0O.oO0oo00O.OooOOOo r7 = oOOO0O0O.oO0oOooo.C8533eyd3OXAZgV.RESUMING_BY_RCV
            boolean r7 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r15, r7)
            if (r7 == 0) goto L_0x013b
            r7 = 1
            goto L_0x0143
        L_0x013b:
            oOOO0O0O.oO0oo00O.OooOOOo r7 = oOOO0O0O.oO0oOooo.C8533eyd3OXAZgV.RESUMING_BY_EB
            boolean r7 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r15, r7)
        L_0x0143:
            if (r7 == 0) goto L_0x0148
            java.lang.String r7 = "resuming_sender"
            goto L_0x0196
        L_0x0148:
            if (r15 != 0) goto L_0x014c
            r7 = 1
            goto L_0x0154
        L_0x014c:
            oOOO0O0O.oO0oo00O.OooOOOo r7 = oOOO0O0O.oO0oOooo.C8533eyd3OXAZgV.IN_BUFFER
            boolean r7 = r15.equals(r7)
        L_0x0154:
            if (r7 == 0) goto L_0x0158
            r7 = 1
            goto L_0x0160
        L_0x0158:
            oOOO0O0O.oO0oo00O.OooOOOo r7 = oOOO0O0O.oO0oOooo.C8533eyd3OXAZgV.DONE_RCV
            boolean r7 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r15, r7)
        L_0x0160:
            if (r7 == 0) goto L_0x0164
            r7 = 1
            goto L_0x016c
        L_0x0164:
            oOOO0O0O.oO0oo00O.OooOOOo r7 = oOOO0O0O.oO0oOooo.C8533eyd3OXAZgV.POISONED
            boolean r7 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r15, r7)
        L_0x016c:
            if (r7 == 0) goto L_0x0170
            r7 = 1
            goto L_0x0178
        L_0x0170:
            oOOO0O0O.oO0oo00O.OooOOOo r7 = oOOO0O0O.oO0oOooo.C8533eyd3OXAZgV.INTERRUPTED_RCV
            boolean r7 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r15, r7)
        L_0x0178:
            if (r7 == 0) goto L_0x017c
            r7 = 1
            goto L_0x0184
        L_0x017c:
            oOOO0O0O.oO0oo00O.OooOOOo r7 = oOOO0O0O.oO0oOooo.C8533eyd3OXAZgV.INTERRUPTED_SEND
            boolean r7 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r15, r7)
        L_0x0184:
            if (r7 == 0) goto L_0x0188
            r7 = 1
            goto L_0x0190
        L_0x0188:
            oOOO0O0O.oO0oo00O.OooOOOo r7 = oOOO0O0O.oO0oOooo.C8533eyd3OXAZgV.OooO0oo()
            boolean r7 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r15, r7)
        L_0x0190:
            if (r7 != 0) goto L_0x01c7
            java.lang.String r7 = r15.toString()
        L_0x0196:
            if (r6 == 0) goto L_0x01b5
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "("
            r8.<init>(r9)
            r8.append(r7)
            r8.append(r5)
            r8.append(r6)
            java.lang.String r6 = "),"
            r8.append(r6)
            java.lang.String r6 = r8.toString()
            r1.append(r6)
            goto L_0x01c7
        L_0x01b5:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r6.append(r7)
            r6.append(r5)
            java.lang.String r6 = r6.toString()
            r1.append(r6)
        L_0x01c7:
            int r4 = r4 + 1
            r6 = 0
            r7 = 1
            goto L_0x00c0
        L_0x01cd:
            oOOO0O0O.oO0oo00O.BsUTWEAMAI r2 = r3.eyd3OXAZgV()
            r3 = r2
            oOOO0O0O.oO0oOooo.OooO00o r3 = (oOOO0O0O.oO0oOooo.C8519OooO00o) r3
            if (r3 != 0) goto L_0x01f5
        L_0x01d6:
            char r2 = oOOO0O0O.oO0oOo00.OooOO0.o00000oO(r1)
            if (r2 != r5) goto L_0x01eb
            int r2 = r1.length()
            r4 = 1
            int r2 = r2 - r4
            java.lang.StringBuilder r2 = r1.deleteCharAt(r2)
            java.lang.String r3 = "deleteCharAt(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r2, r3)
        L_0x01eb:
            java.lang.String r2 = "]"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            return r1
        L_0x01f5:
            r6 = 0
            r7 = 1
            goto L_0x00bd
        L_0x01f9:
            java.util.NoSuchElementException r1 = new java.util.NoSuchElementException
            r1.<init>()
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.HISPj7KHQ7.toString():java.lang.String");
    }
}
