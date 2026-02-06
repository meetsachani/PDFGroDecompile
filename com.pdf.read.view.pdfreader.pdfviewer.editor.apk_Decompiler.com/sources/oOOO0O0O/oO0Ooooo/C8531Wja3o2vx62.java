package oOOO0O0O.oO0oOooo;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.channels.HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import oOOO0O0O.oO0oOoO0.C8347OooO0O0;
import oOOO0O0O.oO0oOoO0.o000000;
import oOOO0O0O.oO0oo00O.C8566OooOOO;
import oOOO0O0O.oO0oo00O.C8568OooOOOO;
import oOOO0O0O.oO0oo00O.C8569OooOOOo;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO0oOooo.Wja3o2vx62  reason: case insensitive filesystem */
public final class C8531Wja3o2vx62 implements o000000 {
    @Nullable
    private C8347OooO0O0 continuation;
    public final /* synthetic */ HISPj7KHQ7 o0000OO0;
    @Nullable
    private Object receiveResult = C8533eyd3OXAZgV.NO_RECEIVE_RESULT;

    public C8531Wja3o2vx62(HISPj7KHQ7 hISPj7KHQ7) {
        this.o0000OO0 = hISPj7KHQ7;
    }

    public final void BsUTWEAMAI() {
        C8347OooO0O0 oooO0O0 = this.continuation;
        C8255OooO0o0.OooOO0(oooO0O0);
        this.continuation = null;
        this.receiveResult = C8533eyd3OXAZgV.OooO0oo();
        Throwable OooOOo = this.o0000OO0.OooOOo();
        if (OooOOo == null) {
            oooO0O0.resumeWith(Result.m4391constructorimpl(Boolean.FALSE));
        } else {
            oooO0O0.resumeWith(Result.m4391constructorimpl(Wja3o2vx62.HISPj7KHQ7(OooOOo)));
        }
    }

    public final boolean DxDJysLV5r(Object obj) {
        C8347OooO0O0 oooO0O0 = this.continuation;
        C8255OooO0o0.OooOO0(oooO0O0);
        Function1 function1 = null;
        this.continuation = null;
        this.receiveResult = obj;
        Boolean bool = Boolean.TRUE;
        Function1 function12 = this.o0000OO0.o0000OO0;
        if (function12 != null) {
            function1 = kotlinx.coroutines.internal.Wja3o2vx62.HISPj7KHQ7(function12, obj, oooO0O0.getContext());
        }
        return C8533eyd3OXAZgV.OooO(oooO0O0, bool, function1);
    }

    public final void HISPj7KHQ7(C8566OooOOO oooOOO, int i) {
        C8347OooO0O0 oooO0O0 = this.continuation;
        if (oooO0O0 != null) {
            oooO0O0.HISPj7KHQ7(oooOOO, i);
        }
    }

    public final Object Wja3o2vx62(C9872eyd3OXAZgV eyd3oxazgv) {
        Boolean bool;
        AtomicReferenceFieldUpdater DxDJysLV5r = HISPj7KHQ7.receiveSegment$volatile$FU;
        HISPj7KHQ7 hISPj7KHQ7 = this.o0000OO0;
        C8519OooO00o oooO00o = (C8519OooO00o) DxDJysLV5r.get(hISPj7KHQ7);
        while (!hISPj7KHQ7.OooOoO0()) {
            long andIncrement = HISPj7KHQ7.receivers$volatile$FU.getAndIncrement(hISPj7KHQ7);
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
            Object Oooo0OO = hISPj7KHQ7.Oooo0OO(oooO00o, i, (Object) null, andIncrement);
            if (Oooo0OO == C8533eyd3OXAZgV.SUSPEND) {
                throw new IllegalStateException("unreachable".toString());
            } else if (Oooo0OO == C8533eyd3OXAZgV.FAILED) {
                if (andIncrement < hISPj7KHQ7.OooOo0O()) {
                    oooO00o.Wja3o2vx62();
                }
            } else if (Oooo0OO == C8533eyd3OXAZgV.SUSPEND_NO_WAITER) {
                HISPj7KHQ7 hISPj7KHQ72 = this.o0000OO0;
                C8347OooO0O0 Oooo000 = C8275HISPj7KHQ7.Oooo000(C8275HISPj7KHQ7.Oooo0o0(eyd3oxazgv));
                try {
                    this.continuation = Oooo000;
                    Object Oooo0OO2 = hISPj7KHQ72.Oooo0OO(oooO00o, i, this, andIncrement);
                    if (Oooo0OO2 == C8533eyd3OXAZgV.SUSPEND) {
                        HISPj7KHQ7(oooO00o, i);
                    } else {
                        C8569OooOOOo BsUTWEAMAI = C8533eyd3OXAZgV.FAILED;
                        Function1 function1 = null;
                        Function1 function12 = hISPj7KHQ72.o0000OO0;
                        if (Oooo0OO2 == BsUTWEAMAI) {
                            if (andIncrement < hISPj7KHQ72.OooOo0O()) {
                                oooO00o.Wja3o2vx62();
                            }
                            C8519OooO00o oooO00o2 = (C8519OooO00o) HISPj7KHQ7.receiveSegment$volatile$FU.get(hISPj7KHQ72);
                            while (true) {
                                if (hISPj7KHQ72.OooOoO0()) {
                                    C8347OooO0O0 oooO0O0 = this.continuation;
                                    C8255OooO0o0.OooOO0(oooO0O0);
                                    this.continuation = null;
                                    this.receiveResult = C8533eyd3OXAZgV.OooO0oo();
                                    Throwable OooOOo = hISPj7KHQ7.OooOOo();
                                    if (OooOOo == null) {
                                        oooO0O0.resumeWith(Result.m4391constructorimpl(Boolean.FALSE));
                                    } else {
                                        oooO0O0.resumeWith(Result.m4391constructorimpl(Wja3o2vx62.HISPj7KHQ7(OooOOo)));
                                    }
                                } else {
                                    long andIncrement2 = HISPj7KHQ7.receivers$volatile$FU.getAndIncrement(hISPj7KHQ72);
                                    long j3 = (long) C8533eyd3OXAZgV.HISPj7KHQ7;
                                    long j4 = andIncrement2 / j3;
                                    int i2 = (int) (andIncrement2 % j3);
                                    if (oooO00o2.o0000OO0 != j4) {
                                        C8519OooO00o OooOOo02 = hISPj7KHQ72.OooOOo0(j4, oooO00o2);
                                        if (OooOOo02 != null) {
                                            oooO00o2 = OooOOo02;
                                        }
                                    }
                                    Object Oooo0OO3 = hISPj7KHQ72.Oooo0OO(oooO00o2, i2, this, andIncrement2);
                                    if (Oooo0OO3 == C8533eyd3OXAZgV.SUSPEND) {
                                        HISPj7KHQ7(oooO00o2, i2);
                                        break;
                                    } else if (Oooo0OO3 == C8533eyd3OXAZgV.FAILED) {
                                        if (andIncrement2 < hISPj7KHQ72.OooOo0O()) {
                                            oooO00o2.Wja3o2vx62();
                                        }
                                    } else if (Oooo0OO3 != C8533eyd3OXAZgV.SUSPEND_NO_WAITER) {
                                        oooO00o2.Wja3o2vx62();
                                        this.receiveResult = Oooo0OO3;
                                        this.continuation = null;
                                        bool = Boolean.TRUE;
                                        if (function12 != null) {
                                            function1 = kotlinx.coroutines.internal.Wja3o2vx62.HISPj7KHQ7(function12, Oooo0OO3, Oooo000.getContext());
                                        }
                                    } else {
                                        throw new IllegalStateException("unexpected".toString());
                                    }
                                }
                            }
                        } else {
                            oooO00o.Wja3o2vx62();
                            this.receiveResult = Oooo0OO2;
                            this.continuation = null;
                            bool = Boolean.TRUE;
                            if (function12 != null) {
                                function1 = kotlinx.coroutines.internal.Wja3o2vx62.HISPj7KHQ7(function12, Oooo0OO2, Oooo000.getContext());
                            }
                        }
                        Oooo000.OooOO0O(function1, bool);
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
                this.receiveResult = Oooo0OO;
                return Boolean.TRUE;
            }
        }
        this.receiveResult = C8533eyd3OXAZgV.OooO0oo();
        Throwable OooOOo2 = hISPj7KHQ7.OooOOo();
        if (OooOOo2 == null) {
            return Boolean.FALSE;
        }
        int i3 = C8568OooOOOO.HISPj7KHQ7;
        throw OooOOo2;
    }

    public final Object eyd3OXAZgV() {
        Object obj = this.receiveResult;
        if (obj != C8533eyd3OXAZgV.NO_RECEIVE_RESULT) {
            this.receiveResult = C8533eyd3OXAZgV.NO_RECEIVE_RESULT;
            if (obj != C8533eyd3OXAZgV.OooO0oo()) {
                return obj;
            }
            Throwable OooOOoo = this.o0000OO0.OooOOoo();
            int i = C8568OooOOOO.HISPj7KHQ7;
            throw OooOOoo;
        }
        throw new IllegalStateException("`hasNext()` has not been invoked".toString());
    }
}
