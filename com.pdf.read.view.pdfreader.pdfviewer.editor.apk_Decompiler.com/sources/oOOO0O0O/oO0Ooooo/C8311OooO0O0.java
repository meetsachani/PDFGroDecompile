package oOOO0O0O.oO0oOOoo;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Result;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0o.C8271HISPj7KHQ7;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO0oOOoo.OooO0O0  reason: case insensitive filesystem */
public final class C8311OooO0O0 extends C8312OooO0OO implements Iterator, C9872eyd3OXAZgV, C8271HISPj7KHQ7 {
    @Nullable
    private Iterator<Object> nextIterator;
    @Nullable
    private C9872eyd3OXAZgV<? super Unit> nextStep;
    @Nullable
    private Object nextValue;
    private int state;

    public final Object BsUTWEAMAI(Iterator it2, C9872eyd3OXAZgV eyd3oxazgv) {
        if (!it2.hasNext()) {
            return Unit.INSTANCE;
        }
        this.nextIterator = it2;
        this.state = 2;
        this.nextStep = eyd3oxazgv;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        HISPj7KHQ7.OooOo(eyd3oxazgv);
        return coroutineSingletons;
    }

    public final CoroutineSingletons HISPj7KHQ7(Object obj, C9872eyd3OXAZgV eyd3oxazgv) {
        this.nextValue = obj;
        this.state = 3;
        this.nextStep = eyd3oxazgv;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        HISPj7KHQ7.OooOo(eyd3oxazgv);
        return coroutineSingletons;
    }

    public final RuntimeException R7N8DF4OVS() {
        int i = this.state;
        if (i == 4) {
            return new NoSuchElementException();
        }
        if (i == 5) {
            return new IllegalStateException("Iterator has failed.");
        }
        return new IllegalStateException("Unexpected state of the iterator: " + this.state);
    }

    public final void SJowARcXwM(C9872eyd3OXAZgV eyd3oxazgv) {
        this.nextStep = eyd3oxazgv;
    }

    public final C9869SJowARcXwM getContext() {
        return EmptyCoroutineContext.INSTANCE;
    }

    public final boolean hasNext() {
        while (true) {
            int i = this.state;
            if (i != 0) {
                if (i == 1) {
                    Iterator<Object> it2 = this.nextIterator;
                    C8255OooO0o0.OooOO0(it2);
                    if (it2.hasNext()) {
                        this.state = 2;
                        return true;
                    }
                    this.nextIterator = null;
                } else if (i == 2 || i == 3) {
                    return true;
                } else {
                    if (i == 4) {
                        return false;
                    }
                    throw R7N8DF4OVS();
                }
            }
            this.state = 5;
            C9872eyd3OXAZgV<? super Unit> eyd3oxazgv = this.nextStep;
            C8255OooO0o0.OooOO0(eyd3oxazgv);
            this.nextStep = null;
            eyd3oxazgv.resumeWith(Result.m4391constructorimpl(Unit.INSTANCE));
        }
    }

    public final Object next() {
        int i = this.state;
        if (i == 0 || i == 1) {
            if (hasNext()) {
                return next();
            }
            throw new NoSuchElementException();
        } else if (i == 2) {
            this.state = 1;
            Iterator<Object> it2 = this.nextIterator;
            C8255OooO0o0.OooOO0(it2);
            return it2.next();
        } else if (i == 3) {
            this.state = 0;
            Object obj = this.nextValue;
            this.nextValue = null;
            return obj;
        } else {
            throw R7N8DF4OVS();
        }
    }

    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final void resumeWith(Object obj) {
        Wja3o2vx62.Wja3o2vx62(obj);
        this.state = 4;
    }
}
