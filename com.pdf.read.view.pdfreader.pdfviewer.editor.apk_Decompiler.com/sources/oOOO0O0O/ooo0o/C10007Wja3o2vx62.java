package oOOO0O0O.ooo0o;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8362OooOOo0;
import oOOO0O0O.oO0oOoO0.C8395OoooOoO;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.ooo0o.Wja3o2vx62  reason: case insensitive filesystem */
public final class C10007Wja3o2vx62 implements C9872eyd3OXAZgV {
    private static final /* synthetic */ AtomicReferenceFieldUpdater jobCancellationHandler$FU;
    private static final /* synthetic */ AtomicReferenceFieldUpdater state$FU;
    @NotNull
    private volatile /* synthetic */ Object jobCancellationHandler = null;
    @NotNull
    private volatile /* synthetic */ Object state = null;

    static {
        Class<C10007Wja3o2vx62> cls = C10007Wja3o2vx62.class;
        Class<Object> cls2 = Object.class;
        state$FU = AtomicReferenceFieldUpdater.newUpdater(cls, cls2, "state");
        jobCancellationHandler$FU = AtomicReferenceFieldUpdater.newUpdater(cls, cls2, "jobCancellationHandler");
    }

    /* JADX WARNING: Removed duplicated region for block: B:1:0x0005 A[LOOP:0: B:1:0x0005->B:4:0x0011, LOOP_START] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void HISPj7KHQ7(oOOO0O0O.ooo0o.C10007Wja3o2vx62 r2, oOOO0O0O.ooo0o.C10002HISPj7KHQ7 r3) {
        /*
            r2.getClass()
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = jobCancellationHandler$FU
        L_0x0005:
            r1 = 0
            boolean r1 = r0.compareAndSet(r2, r3, r1)
            if (r1 == 0) goto L_0x000d
            goto L_0x0013
        L_0x000d:
            java.lang.Object r1 = r0.get(r2)
            if (r1 == r3) goto L_0x0005
        L_0x0013:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.ooo0o.C10007Wja3o2vx62.HISPj7KHQ7(oOOO0O0O.ooo0o.Wja3o2vx62, oOOO0O0O.ooo0o.HISPj7KHQ7):void");
    }

    public static final void Wja3o2vx62(C10007Wja3o2vx62 wja3o2vx62, C8395OoooOoO ooooOoO, Throwable th) {
        while (true) {
            Object obj = wja3o2vx62.state;
            if (obj instanceof C9872eyd3OXAZgV) {
                C9872eyd3OXAZgV eyd3oxazgv = (C9872eyd3OXAZgV) obj;
                if (eyd3oxazgv.getContext().get(C8362OooOOo0.o0000OO) == ooooOoO) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = state$FU;
                    while (true) {
                        if (atomicReferenceFieldUpdater.compareAndSet(wja3o2vx62, obj, (Object) null)) {
                            C8255OooO0o0.OooOO0O(obj, "null cannot be cast to non-null type kotlin.coroutines.Continuation<T of io.ktor.utils.io.internal.CancellableReusableContinuation>");
                            eyd3oxazgv.resumeWith(Result.m4391constructorimpl(Wja3o2vx62.HISPj7KHQ7(th)));
                            return;
                        } else if (atomicReferenceFieldUpdater.get(wja3o2vx62) != obj) {
                        }
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        }
    }

    public final void BsUTWEAMAI(Throwable th) {
        C8255OooO0o0.OooOOO0(th, "cause");
        resumeWith(Result.m4391constructorimpl(Wja3o2vx62.HISPj7KHQ7(th)));
        C10002HISPj7KHQ7 hISPj7KHQ7 = (C10002HISPj7KHQ7) jobCancellationHandler$FU.getAndSet(this, (Object) null);
        if (hISPj7KHQ7 != null) {
            hISPj7KHQ7.HISPj7KHQ7();
        }
    }

    public final Object R7N8DF4OVS(C9872eyd3OXAZgV eyd3oxazgv) {
        while (true) {
            Object obj = this.state;
            if (obj == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = state$FU;
                while (!atomicReferenceFieldUpdater.compareAndSet(this, (Object) null, eyd3oxazgv)) {
                    if (atomicReferenceFieldUpdater.get(this) != null) {
                    }
                }
                C8395OoooOoO ooooOoO = (C8395OoooOoO) eyd3oxazgv.getContext().get(C8362OooOOo0.o0000OO);
                C10002HISPj7KHQ7 hISPj7KHQ7 = (C10002HISPj7KHQ7) this.jobCancellationHandler;
                if ((hISPj7KHQ7 != null ? hISPj7KHQ7.Wja3o2vx62() : null) != ooooOoO) {
                    if (ooooOoO == null) {
                        C10002HISPj7KHQ7 hISPj7KHQ72 = (C10002HISPj7KHQ7) jobCancellationHandler$FU.getAndSet(this, (Object) null);
                        if (hISPj7KHQ72 != null) {
                            hISPj7KHQ72.HISPj7KHQ7();
                        }
                    } else {
                        C10002HISPj7KHQ7 hISPj7KHQ73 = new C10002HISPj7KHQ7(this, ooooOoO);
                        while (true) {
                            Object obj2 = this.jobCancellationHandler;
                            C10002HISPj7KHQ7 hISPj7KHQ74 = (C10002HISPj7KHQ7) obj2;
                            if (hISPj7KHQ74 != null && hISPj7KHQ74.Wja3o2vx62() == ooooOoO) {
                                hISPj7KHQ73.HISPj7KHQ7();
                                break;
                            }
                            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = jobCancellationHandler$FU;
                            while (true) {
                                if (atomicReferenceFieldUpdater2.compareAndSet(this, obj2, hISPj7KHQ73)) {
                                    if (hISPj7KHQ74 != null) {
                                        hISPj7KHQ74.HISPj7KHQ7();
                                    }
                                } else if (atomicReferenceFieldUpdater2.get(this) != obj2) {
                                }
                            }
                        }
                    }
                }
                return CoroutineSingletons.COROUTINE_SUSPENDED;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3 = state$FU;
            while (!atomicReferenceFieldUpdater3.compareAndSet(this, obj, (Object) null)) {
                if (atomicReferenceFieldUpdater3.get(this) != obj) {
                }
            }
            if (!(obj instanceof Throwable)) {
                return obj;
            }
            throw ((Throwable) obj);
        }
    }

    public final void eyd3OXAZgV(Boolean bool) {
        resumeWith(Result.m4391constructorimpl(bool));
        C10002HISPj7KHQ7 hISPj7KHQ7 = (C10002HISPj7KHQ7) jobCancellationHandler$FU.getAndSet(this, (Object) null);
        if (hISPj7KHQ7 != null) {
            hISPj7KHQ7.HISPj7KHQ7();
        }
    }

    public final C9869SJowARcXwM getContext() {
        C9869SJowARcXwM context;
        Object obj = this.state;
        C9872eyd3OXAZgV eyd3oxazgv = obj instanceof C9872eyd3OXAZgV ? (C9872eyd3OXAZgV) obj : null;
        return (eyd3oxazgv == null || (context = eyd3oxazgv.getContext()) == null) ? EmptyCoroutineContext.INSTANCE : context;
    }

    public final void resumeWith(Object obj) {
        Object obj2;
        while (true) {
            Object obj3 = this.state;
            if (obj3 == null) {
                obj2 = Result.m4394exceptionOrNullimpl(obj);
                if (obj2 == null) {
                    Wja3o2vx62.Wja3o2vx62(obj);
                    obj2 = obj;
                }
            } else if (obj3 instanceof C9872eyd3OXAZgV) {
                obj2 = null;
            } else {
                return;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = state$FU;
            while (true) {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj3, obj2)) {
                    if (obj3 instanceof C9872eyd3OXAZgV) {
                        ((C9872eyd3OXAZgV) obj3).resumeWith(obj);
                        return;
                    }
                    return;
                } else if (atomicReferenceFieldUpdater.get(this) != obj3) {
                }
            }
        }
    }
}
