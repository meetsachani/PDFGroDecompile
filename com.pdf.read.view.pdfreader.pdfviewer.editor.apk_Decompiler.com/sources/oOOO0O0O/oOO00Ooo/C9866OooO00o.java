package oOOO0O0O.oOo00OoO;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import oOOO0O0O.oO0oO0Oo.C8240Wja3o2vx62;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oOo00OoO.OooO00o  reason: case insensitive filesystem */
public final class C9866OooO00o implements C9872eyd3OXAZgV, C8240Wja3o2vx62 {
    @NotNull
    private static final C9867OyIbF7L6XB Companion = new Object();
    private static final AtomicReferenceFieldUpdater<C9866OooO00o, Object> RESULT = AtomicReferenceFieldUpdater.newUpdater(C9866OooO00o.class, Object.class, "result");
    @NotNull
    private final C9872eyd3OXAZgV<Object> delegate;
    @Nullable
    private volatile Object result;

    public C9866OooO00o(Object obj, C9872eyd3OXAZgV eyd3oxazgv) {
        this.delegate = eyd3oxazgv;
        this.result = obj;
    }

    public final Object HISPj7KHQ7() {
        Object obj = this.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.UNDECIDED;
        if (obj == coroutineSingletons) {
            AtomicReferenceFieldUpdater<C9866OooO00o, Object> atomicReferenceFieldUpdater = RESULT;
            CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, coroutineSingletons, coroutineSingletons2)) {
                if (atomicReferenceFieldUpdater.get(this) != coroutineSingletons) {
                    obj = this.result;
                }
            }
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }
        if (obj == CoroutineSingletons.RESUMED) {
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }
        if (!(obj instanceof Result.Failure)) {
            return obj;
        }
        throw ((Result.Failure) obj).exception;
    }

    public final C8240Wja3o2vx62 getCallerFrame() {
        C9872eyd3OXAZgV<Object> eyd3oxazgv = this.delegate;
        if (eyd3oxazgv instanceof C8240Wja3o2vx62) {
            return (C8240Wja3o2vx62) eyd3oxazgv;
        }
        return null;
    }

    public final C9869SJowARcXwM getContext() {
        return this.delegate.getContext();
    }

    public final void resumeWith(Object obj) {
        while (true) {
            Object obj2 = this.result;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.UNDECIDED;
            if (obj2 == coroutineSingletons) {
                AtomicReferenceFieldUpdater<C9866OooO00o, Object> atomicReferenceFieldUpdater = RESULT;
                while (!atomicReferenceFieldUpdater.compareAndSet(this, coroutineSingletons, obj)) {
                    if (atomicReferenceFieldUpdater.get(this) != coroutineSingletons) {
                    }
                }
                return;
            }
            CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (obj2 == coroutineSingletons2) {
                AtomicReferenceFieldUpdater<C9866OooO00o, Object> atomicReferenceFieldUpdater2 = RESULT;
                CoroutineSingletons coroutineSingletons3 = CoroutineSingletons.RESUMED;
                while (!atomicReferenceFieldUpdater2.compareAndSet(this, coroutineSingletons2, coroutineSingletons3)) {
                    if (atomicReferenceFieldUpdater2.get(this) != coroutineSingletons2) {
                    }
                }
                this.delegate.resumeWith(obj);
                return;
            }
            throw new IllegalStateException("Already resumed");
        }
    }

    public final String toString() {
        return "SafeContinuation for " + this.delegate;
    }

    public C9866OooO00o(C9872eyd3OXAZgV eyd3oxazgv) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.UNDECIDED;
        this.delegate = eyd3oxazgv;
        this.result = coroutineSingletons;
    }
}
