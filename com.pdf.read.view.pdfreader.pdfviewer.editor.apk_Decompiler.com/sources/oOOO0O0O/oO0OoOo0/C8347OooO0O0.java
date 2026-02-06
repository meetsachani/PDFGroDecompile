package oOOO0O0O.oO0oOoO0;

import com.facebook.internal.AnalyticsEvents;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CompletionHandlerException;
import kotlinx.coroutines.OyIbF7L6XB;
import kotlinx.coroutines.eyd3OXAZgV;
import oOOO0O0O.HISPj7KHQ7.Wja3o2vx62;
import oOOO0O0O.oO0oO0Oo.C8240Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oo00O.C8566OooOOO;
import oOOO0O0O.oO0oo00O.C8569OooOOOo;
import oOOO0O0O.oO0oo00O.C8578SJowARcXwM;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oOoO0.OooO0O0  reason: case insensitive filesystem */
public class C8347OooO0O0 extends C8373OooOoo0 implements C8346OooO00o, C8240Wja3o2vx62, o000000 {
    private static final /* synthetic */ AtomicIntegerFieldUpdater _decisionAndIndex$volatile$FU;
    private static final /* synthetic */ AtomicReferenceFieldUpdater _parentHandle$volatile$FU;
    private static final /* synthetic */ AtomicReferenceFieldUpdater _state$volatile$FU;
    private volatile /* synthetic */ int _decisionAndIndex$volatile = 536870911;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile = C8409Wja3o2vx62.o0000OO0;
    @NotNull
    private final C9869SJowARcXwM context;
    @NotNull
    private final C9872eyd3OXAZgV<Object> delegate;

    static {
        Class<C8347OooO0O0> cls = C8347OooO0O0.class;
        _decisionAndIndex$volatile$FU = AtomicIntegerFieldUpdater.newUpdater(cls, "_decisionAndIndex$volatile");
        Class<Object> cls2 = Object.class;
        _state$volatile$FU = AtomicReferenceFieldUpdater.newUpdater(cls, cls2, "_state$volatile");
        _parentHandle$volatile$FU = AtomicReferenceFieldUpdater.newUpdater(cls, cls2, "_parentHandle$volatile");
    }

    public C8347OooO0O0(int i, C9872eyd3OXAZgV eyd3oxazgv) {
        super(i);
        this.delegate = eyd3oxazgv;
        this.context = eyd3oxazgv.getContext();
    }

    public static void OooOOo0(Object obj, Object obj2) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + obj + ", already has " + obj2).toString());
    }

    public static Object OooOo0o(C8415o00ooo o00ooo, Object obj, int i, Function1 function1) {
        if ((obj instanceof C8358OooOOO0) || !Wja3o2vx62.Oooo0O0(i)) {
            return obj;
        }
        if (function1 == null && !(o00ooo instanceof C8406OyIbF7L6XB)) {
            return obj;
        }
        return new C8356OooOO0o(obj, o00ooo instanceof C8406OyIbF7L6XB ? (C8406OyIbF7L6XB) o00ooo : null, function1, (CancellationException) null, 16);
    }

    public final Throwable BsUTWEAMAI(Object obj) {
        Throwable BsUTWEAMAI = super.BsUTWEAMAI(obj);
        if (BsUTWEAMAI != null) {
            return BsUTWEAMAI;
        }
        return null;
    }

    public final boolean DxDJysLV5r(Throwable th) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = _state$volatile$FU;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            boolean z = false;
            if (!(obj instanceof C8415o00ooo)) {
                return false;
            }
            if ((obj instanceof C8406OyIbF7L6XB) || (obj instanceof C8566OooOOO)) {
                z = true;
            }
            C8349OooO0Oo oooO0Oo = new C8349OooO0Oo(this, th, z);
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = _state$volatile$FU;
            while (true) {
                if (atomicReferenceFieldUpdater2.compareAndSet(this, obj, oooO0Oo)) {
                    C8415o00ooo o00ooo = (C8415o00ooo) obj;
                    if (o00ooo instanceof C8406OyIbF7L6XB) {
                        OooO0O0((C8406OyIbF7L6XB) obj, th);
                    } else if (o00ooo instanceof C8566OooOOO) {
                        OooO0o0((C8566OooOOO) obj, th);
                    }
                    if (!OooOOOo()) {
                        OooO0o();
                    }
                    OooO0oO(this.o0000OOO);
                    return true;
                } else if (atomicReferenceFieldUpdater2.get(this) != obj) {
                }
            }
        }
    }

    public final void HISPj7KHQ7(C8566OooOOO oooOOO, int i) {
        int i2;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = _decisionAndIndex$volatile$FU;
        do {
            i2 = atomicIntegerFieldUpdater.get(this);
            if ((i2 & 536870911) != 536870911) {
                throw new IllegalStateException("invokeOnCancellation should be called at most once".toString());
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i2, ((i2 >> 29) << 29) + i));
        OooOOO(oooOOO);
    }

    public final Object OooO() {
        int i;
        C8395OoooOoO ooooOoO;
        boolean OooOOOo = OooOOOo();
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = _decisionAndIndex$volatile$FU;
        do {
            i = atomicIntegerFieldUpdater.get(this);
            int i2 = i >> 29;
            if (i2 != 0) {
                if (i2 == 2) {
                    if (OooOOOo) {
                        OooOo00();
                    }
                    Object obj = _state$volatile$FU.get(this);
                    if (obj instanceof C8358OooOOO0) {
                        throw ((C8358OooOOO0) obj).HISPj7KHQ7;
                    } else if (!Wja3o2vx62.Oooo0O0(this.o0000OOO) || (ooooOoO = (C8395OoooOoO) this.context.get(C8362OooOOo0.o0000OO)) == null || ooooOoO.isActive()) {
                        return R7N8DF4OVS(obj);
                    } else {
                        CancellationException OooOOoo = ooooOoO.OooOOoo();
                        Wja3o2vx62(obj, OooOOoo);
                        throw OooOOoo;
                    }
                } else {
                    throw new IllegalStateException("Already suspended".toString());
                }
            }
        } while (!_decisionAndIndex$volatile$FU.compareAndSet(this, i, 536870912 + (536870911 & i)));
        if (((C8378Oooo000) _parentHandle$volatile$FU.get(this)) == null) {
            OooOOO0();
        }
        if (OooOOOo) {
            OooOo00();
        }
        return CoroutineSingletons.COROUTINE_SUSPENDED;
    }

    public final C8569OooOOOo OooO00o(Function1 function1, Object obj) {
        return OooOo(function1, obj);
    }

    public final void OooO0O0(C8406OyIbF7L6XB oyIbF7L6XB, Throwable th) {
        try {
            oyIbF7L6XB.BsUTWEAMAI(th);
        } catch (Throwable th2) {
            C9869SJowARcXwM sJowARcXwM = this.context;
            C9591OooOO0o.OooOo0o(sJowARcXwM, new CompletionHandlerException("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final C8569OooOOOo OooO0OO(Throwable th) {
        return OooOo((Function1) null, new C8358OooOOO0(false, th));
    }

    public final void OooO0Oo(Function1 function1, Throwable th) {
        try {
            function1.invoke(th);
        } catch (Throwable th2) {
            C9869SJowARcXwM sJowARcXwM = this.context;
            C9591OooOO0o.OooOo0o(sJowARcXwM, new CompletionHandlerException("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    public final void OooO0o() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = _parentHandle$volatile$FU;
        C8378Oooo000 oooo000 = (C8378Oooo000) atomicReferenceFieldUpdater.get(this);
        if (oooo000 != null) {
            oooo000.dispose();
            atomicReferenceFieldUpdater.set(this, C8413o00o0O.o0000OO0);
        }
    }

    public final void OooO0o0(C8566OooOOO oooOOO, Throwable th) {
        int i = _decisionAndIndex$volatile$FU.get(this) & 536870911;
        if (i != 536870911) {
            try {
                oooOOO.OooO0O0(i, this.context);
            } catch (Throwable th2) {
                C9869SJowARcXwM sJowARcXwM = this.context;
                C9591OooOO0o.OooOo0o(sJowARcXwM, new CompletionHandlerException("Exception in invokeOnCancellation handler for " + this, th2));
            }
        } else {
            throw new IllegalStateException("The index for Segment.onCancellation(..) is broken".toString());
        }
    }

    public final void OooO0oO(int i) {
        int i2;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = _decisionAndIndex$volatile$FU;
        do {
            i2 = atomicIntegerFieldUpdater.get(this);
            int i3 = i2 >> 29;
            if (i3 != 0) {
                if (i3 == 1) {
                    C9872eyd3OXAZgV<Object> eyd3oxazgv = this.delegate;
                    boolean z = i == 4;
                    if (z || !(eyd3oxazgv instanceof C8578SJowARcXwM) || Wja3o2vx62.Oooo0O0(i) != Wja3o2vx62.Oooo0O0(this.o0000OOO)) {
                        Wja3o2vx62.OoooOO0(this, eyd3oxazgv, z);
                        return;
                    }
                    eyd3OXAZgV eyd3oxazgv2 = ((C8578SJowARcXwM) eyd3oxazgv).o0000OOo;
                    C9869SJowARcXwM context2 = ((C8578SJowARcXwM) eyd3oxazgv).o0000Oo0.getContext();
                    if (eyd3oxazgv2.isDispatchNeeded(context2)) {
                        eyd3oxazgv2.dispatch(context2, this);
                        return;
                    }
                    C8381Oooo0O0 Wja3o2vx62 = o0Oo0oo.Wja3o2vx62();
                    if (Wja3o2vx62.o000oOoO()) {
                        Wja3o2vx62.OooOoOO(this);
                        return;
                    }
                    Wja3o2vx62.OoooO00(true);
                    try {
                        Wja3o2vx62.OoooOO0(this, this.delegate, true);
                        do {
                        } while (Wja3o2vx62.o0O0O00());
                    } catch (Throwable th) {
                        Wja3o2vx62.OooO0O0(true);
                        throw th;
                    }
                    Wja3o2vx62.OooO0O0(true);
                    return;
                }
                throw new IllegalStateException("Already resumed".toString());
            }
        } while (!_decisionAndIndex$volatile$FU.compareAndSet(this, i2, 1073741824 + (536870911 & i2)));
    }

    public Throwable OooO0oo(OyIbF7L6XB oyIbF7L6XB) {
        return oyIbF7L6XB.OooOOoo();
    }

    public final void OooOO0() {
        C8378Oooo000 OooOOO0 = OooOOO0();
        if (OooOOO0 != null && OooOOOO()) {
            OooOOO0.dispose();
            _parentHandle$volatile$FU.set(this, C8413o00o0O.o0000OO0);
        }
    }

    public final void OooOO0O(Function1 function1, Object obj) {
        OooOo0O(obj, this.o0000OOO, function1);
    }

    public final void OooOO0o(eyd3OXAZgV eyd3oxazgv, Object obj) {
        C9872eyd3OXAZgV<Object> eyd3oxazgv2 = this.delegate;
        C8578SJowARcXwM sJowARcXwM = eyd3oxazgv2 instanceof C8578SJowARcXwM ? (C8578SJowARcXwM) eyd3oxazgv2 : null;
        OooOo0O(obj, (sJowARcXwM != null ? sJowARcXwM.o0000OOo : null) == eyd3oxazgv ? 4 : this.o0000OOO, (Function1) null);
    }

    public final void OooOOO(Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = _state$volatile$FU;
        while (true) {
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof C8409Wja3o2vx62) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = _state$volatile$FU;
                while (!atomicReferenceFieldUpdater2.compareAndSet(this, obj2, obj)) {
                    if (atomicReferenceFieldUpdater2.get(this) != obj2) {
                    }
                }
                return;
            }
            Throwable th = null;
            if (obj2 instanceof C8406OyIbF7L6XB ? true : obj2 instanceof C8566OooOOO) {
                OooOOo0(obj, obj2);
                throw null;
            } else if (obj2 instanceof C8358OooOOO0) {
                C8358OooOOO0 oooOOO0 = (C8358OooOOO0) obj2;
                if (!oooOOO0.Wja3o2vx62()) {
                    OooOOo0(obj, obj2);
                    throw null;
                } else if (obj2 instanceof C8349OooO0Oo) {
                    if (!(obj2 instanceof C8358OooOOO0)) {
                        oooOOO0 = null;
                    }
                    if (oooOOO0 != null) {
                        th = oooOOO0.HISPj7KHQ7;
                    }
                    if (obj instanceof C8406OyIbF7L6XB) {
                        OooO0O0((C8406OyIbF7L6XB) obj, th);
                        return;
                    }
                    C8255OooO0o0.OooOO0O(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.Segment<*>");
                    OooO0o0((C8566OooOOO) obj, th);
                    return;
                } else {
                    return;
                }
            } else if (obj2 instanceof C8356OooOO0o) {
                C8356OooOO0o oooOO0o = (C8356OooOO0o) obj2;
                if (oooOO0o.Wja3o2vx62 != null) {
                    OooOOo0(obj, obj2);
                    throw null;
                } else if (!(obj instanceof C8566OooOOO)) {
                    C8255OooO0o0.OooOO0O(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                    C8406OyIbF7L6XB oyIbF7L6XB = (C8406OyIbF7L6XB) obj;
                    Throwable th2 = oooOO0o.BsUTWEAMAI;
                    if (th2 != null) {
                        OooO0O0(oyIbF7L6XB, th2);
                        return;
                    }
                    C8356OooOO0o HISPj7KHQ7 = C8356OooOO0o.HISPj7KHQ7(oooOO0o, oyIbF7L6XB, (CancellationException) null, 29);
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3 = _state$volatile$FU;
                    while (!atomicReferenceFieldUpdater3.compareAndSet(this, obj2, HISPj7KHQ7)) {
                        if (atomicReferenceFieldUpdater3.get(this) != obj2) {
                        }
                    }
                    return;
                } else {
                    return;
                }
            } else if (!(obj instanceof C8566OooOOO)) {
                C8255OooO0o0.OooOO0O(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                C8356OooOO0o oooOO0o2 = new C8356OooOO0o(obj2, (C8406OyIbF7L6XB) obj, (Function1) null, (CancellationException) null, 28);
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4 = _state$volatile$FU;
                while (!atomicReferenceFieldUpdater4.compareAndSet(this, obj2, oooOO0o2)) {
                    if (atomicReferenceFieldUpdater4.get(this) != obj2) {
                    }
                }
                return;
            } else {
                return;
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:4:0x001b A[LOOP:0: B:4:0x001b->B:7:0x0026, LOOP_START] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.oO0oOoO0.C8378Oooo000 OooOOO0() {
        /*
            r5 = this;
            oOOO0O0O.oOo00OoO.SJowARcXwM r0 = r5.context
            oOOO0O0O.oO0oOoO0.OooOOo0 r1 = oOOO0O0O.oO0oOoO0.C8362OooOOo0.o0000OO
            oOOO0O0O.oOo00OoO.R7N8DF4OVS r0 = r0.get(r1)
            oOOO0O0O.oO0oOoO0.OoooOoO r0 = (oOOO0O0O.oO0oOoO0.C8395OoooOoO) r0
            r1 = 0
            if (r0 != 0) goto L_0x000e
            return r1
        L_0x000e:
            oOOO0O0O.oO0oOoO0.OooO0o0 r2 = new oOOO0O0O.oO0oOoO0.OooO0o0
            r2.<init>(r5)
            r3 = 2
            r4 = 1
            oOOO0O0O.oO0oOoO0.Oooo000 r0 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOo00(r0, r4, r2, r3)
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r2 = _parentHandle$volatile$FU
        L_0x001b:
            boolean r3 = r2.compareAndSet(r5, r1, r0)
            if (r3 == 0) goto L_0x0022
            goto L_0x0028
        L_0x0022:
            java.lang.Object r3 = r2.get(r5)
            if (r3 == 0) goto L_0x001b
        L_0x0028:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO0oOoO0.C8347OooO0O0.OooOOO0():oOOO0O0O.oO0oOoO0.Oooo000");
    }

    public final boolean OooOOOO() {
        return !(_state$volatile$FU.get(this) instanceof C8415o00ooo);
    }

    public final boolean OooOOOo() {
        if (this.o0000OOO == 2) {
            C9872eyd3OXAZgV<Object> eyd3oxazgv = this.delegate;
            C8255OooO0o0.OooOO0O(eyd3oxazgv, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
            if (((C8578SJowARcXwM) eyd3oxazgv).OooO0Oo()) {
                return true;
            }
        }
        return false;
    }

    public String OooOOo() {
        return "CancellableContinuation";
    }

    public final void OooOOoo(Throwable th) {
        boolean z;
        if (!OooOOOo()) {
            z = false;
        } else {
            C9872eyd3OXAZgV<Object> eyd3oxazgv = this.delegate;
            C8255OooO0o0.OooOO0O(eyd3oxazgv, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
            z = ((C8578SJowARcXwM) eyd3oxazgv).OooO0o0(th);
        }
        if (!z) {
            DxDJysLV5r(th);
            if (!OooOOOo()) {
                OooO0o();
            }
        }
    }

    public final C8569OooOOOo OooOo(Function1 function1, Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = _state$volatile$FU;
        while (true) {
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            boolean z = obj2 instanceof C8415o00ooo;
            C8569OooOOOo oooOOOo = C8348OooO0OO.HISPj7KHQ7;
            if (z) {
                Object OooOo0o = OooOo0o((C8415o00ooo) obj2, obj, this.o0000OOO, function1);
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = _state$volatile$FU;
                while (true) {
                    if (atomicReferenceFieldUpdater2.compareAndSet(this, obj2, OooOo0o)) {
                        if (!OooOOOo()) {
                            OooO0o();
                        }
                        return oooOOOo;
                    } else if (atomicReferenceFieldUpdater2.get(this) != obj2) {
                    }
                }
            } else {
                boolean z2 = obj2 instanceof C8356OooOO0o;
                return null;
            }
        }
    }

    public final boolean OooOo0() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = _state$volatile$FU;
        Object obj = atomicReferenceFieldUpdater.get(this);
        if (!(obj instanceof C8356OooOO0o) || ((C8356OooOO0o) obj).DxDJysLV5r == null) {
            _decisionAndIndex$volatile$FU.set(this, 536870911);
            atomicReferenceFieldUpdater.set(this, C8409Wja3o2vx62.o0000OO0);
            return true;
        }
        OooO0o();
        return false;
    }

    public final void OooOo00() {
        Throwable OooO0oO;
        C9872eyd3OXAZgV<Object> eyd3oxazgv = this.delegate;
        C8578SJowARcXwM sJowARcXwM = eyd3oxazgv instanceof C8578SJowARcXwM ? (C8578SJowARcXwM) eyd3oxazgv : null;
        if (sJowARcXwM != null && (OooO0oO = sJowARcXwM.OooO0oO(this)) != null) {
            OooO0o();
            DxDJysLV5r(OooO0oO);
        }
    }

    public final void OooOo0O(Object obj, int i, Function1 function1) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = _state$volatile$FU;
        while (true) {
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof C8415o00ooo) {
                Object OooOo0o = OooOo0o((C8415o00ooo) obj2, obj, i, function1);
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = _state$volatile$FU;
                while (true) {
                    if (atomicReferenceFieldUpdater2.compareAndSet(this, obj2, OooOo0o)) {
                        if (!OooOOOo()) {
                            OooO0o();
                        }
                        OooO0oO(i);
                        return;
                    } else if (atomicReferenceFieldUpdater2.get(this) != obj2) {
                    }
                }
            } else {
                if (obj2 instanceof C8349OooO0Oo) {
                    C8349OooO0Oo oooO0Oo = (C8349OooO0Oo) obj2;
                    if (oooO0Oo.eyd3OXAZgV()) {
                        if (function1 != null) {
                            OooO0Oo(function1, oooO0Oo.HISPj7KHQ7);
                            return;
                        }
                        return;
                    }
                }
                throw new IllegalStateException(("Already resumed, but proposed with update " + obj).toString());
            }
        }
    }

    public final void OooOoo0(Object obj) {
        OooO0oO(this.o0000OOO);
    }

    public final Object OyIbF7L6XB() {
        return _state$volatile$FU.get(this);
    }

    public final Object R7N8DF4OVS(Object obj) {
        return obj instanceof C8356OooOO0o ? ((C8356OooOO0o) obj).HISPj7KHQ7 : obj;
    }

    public final void Wja3o2vx62(Object obj, CancellationException cancellationException) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = _state$volatile$FU;
        while (true) {
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof C8415o00ooo) {
                throw new IllegalStateException("Not completed".toString());
            } else if (!(obj2 instanceof C8358OooOOO0)) {
                if (obj2 instanceof C8356OooOO0o) {
                    C8356OooOO0o oooOO0o = (C8356OooOO0o) obj2;
                    if (!(oooOO0o.BsUTWEAMAI != null)) {
                        C8356OooOO0o HISPj7KHQ7 = C8356OooOO0o.HISPj7KHQ7(oooOO0o, (C8406OyIbF7L6XB) null, cancellationException, 15);
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = _state$volatile$FU;
                        while (!atomicReferenceFieldUpdater2.compareAndSet(this, obj2, HISPj7KHQ7)) {
                            if (atomicReferenceFieldUpdater2.get(this) != obj2) {
                            }
                        }
                        C8406OyIbF7L6XB oyIbF7L6XB = oooOO0o.Wja3o2vx62;
                        if (oyIbF7L6XB != null) {
                            OooO0O0(oyIbF7L6XB, cancellationException);
                        }
                        Function1 function1 = oooOO0o.eyd3OXAZgV;
                        if (function1 != null) {
                            OooO0Oo(function1, cancellationException);
                            return;
                        }
                        return;
                    }
                    throw new IllegalStateException("Must be called at most once".toString());
                }
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3 = _state$volatile$FU;
                C8356OooOO0o oooOO0o2 = new C8356OooOO0o(obj2, (C8406OyIbF7L6XB) null, (Function1) null, cancellationException, 14);
                while (!atomicReferenceFieldUpdater3.compareAndSet(this, obj2, oooOO0o2)) {
                    if (atomicReferenceFieldUpdater3.get(this) != obj2) {
                    }
                }
                return;
            } else {
                return;
            }
        }
    }

    public final void cWbN6pumKk(Function1 function1) {
        OooOOO(function1 instanceof C8406OyIbF7L6XB ? (C8406OyIbF7L6XB) function1 : new C8392OoooOOO(function1));
    }

    public final C9872eyd3OXAZgV eyd3OXAZgV() {
        return this.delegate;
    }

    public final C8240Wja3o2vx62 getCallerFrame() {
        C9872eyd3OXAZgV<Object> eyd3oxazgv = this.delegate;
        if (eyd3oxazgv instanceof C8240Wja3o2vx62) {
            return (C8240Wja3o2vx62) eyd3oxazgv;
        }
        return null;
    }

    public final C9869SJowARcXwM getContext() {
        return this.context;
    }

    public final boolean isActive() {
        return _state$volatile$FU.get(this) instanceof C8415o00ooo;
    }

    public final void resumeWith(Object obj) {
        Throwable r0 = Result.m4394exceptionOrNullimpl(obj);
        if (r0 != null) {
            obj = new C8358OooOOO0(false, r0);
        }
        OooOo0O(obj, this.o0000OOO, (Function1) null);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(OooOOo());
        sb.append('(');
        sb.append(C8368OooOo0o.OooooOo(this.delegate));
        sb.append("){");
        Object obj = _state$volatile$FU.get(this);
        sb.append(obj instanceof C8415o00ooo ? "Active" : obj instanceof C8349OooO0Oo ? AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_CANCELLED : AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_COMPLETED);
        sb.append("}@");
        sb.append(C8368OooOo0o.OooOooo(this));
        return sb.toString();
    }
}
