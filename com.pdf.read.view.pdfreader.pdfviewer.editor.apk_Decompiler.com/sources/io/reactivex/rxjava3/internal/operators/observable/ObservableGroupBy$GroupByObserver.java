package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0o000O.C8081OooO0Oo;
import oOOO0O0O.oO0o0O00.SJowARcXwM;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

public final class ObservableGroupBy$GroupByObserver<T, K, V> extends AtomicInteger implements C8081OooO0Oo, C9997Wja3o2vx62 {
    static final Object NULL_KEY = new Object();
    private static final long serialVersionUID = -3688291656102519502L;
    final int bufferSize;
    final AtomicBoolean cancelled = new AtomicBoolean();
    final boolean delayError;
    final C8081OooO0Oo downstream;
    final Map<Object, HISPj7KHQ7> groups;
    final SJowARcXwM keySelector;
    C9997Wja3o2vx62 upstream;
    final SJowARcXwM valueSelector;

    public ObservableGroupBy$GroupByObserver(C8081OooO0Oo oooO0Oo, SJowARcXwM sJowARcXwM, SJowARcXwM sJowARcXwM2, int i, boolean z) {
        this.downstream = oooO0Oo;
        this.keySelector = sJowARcXwM;
        this.valueSelector = sJowARcXwM2;
        this.bufferSize = i;
        this.delayError = z;
        this.groups = new ConcurrentHashMap();
        lazySet(1);
    }

    public void cancel(K k) {
        if (k == null) {
            k = NULL_KEY;
        }
        this.groups.remove(k);
        if (decrementAndGet() == 0) {
            this.upstream.dispose();
        }
    }

    public void dispose() {
        if (this.cancelled.compareAndSet(false, true) && decrementAndGet() == 0) {
            this.upstream.dispose();
        }
    }

    public boolean isDisposed() {
        return this.cancelled.get();
    }

    public void onComplete() {
        ArrayList arrayList = new ArrayList(this.groups.values());
        this.groups.clear();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((HISPj7KHQ7) it2.next()).o0000OO.onComplete();
        }
        this.downstream.onComplete();
    }

    public void onError(Throwable th) {
        ArrayList arrayList = new ArrayList(this.groups.values());
        this.groups.clear();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((HISPj7KHQ7) it2.next()).o0000OO.onError(th);
        }
        this.downstream.onError(th);
    }

    public void onNext(T t) {
        boolean z;
        try {
            Object apply = this.keySelector.apply(t);
            Object obj = apply != null ? apply : NULL_KEY;
            HISPj7KHQ7 hISPj7KHQ7 = this.groups.get(obj);
            if (hISPj7KHQ7 != null) {
                z = false;
            } else if (!this.cancelled.get()) {
                hISPj7KHQ7 = new HISPj7KHQ7(apply, new ObservableGroupBy$State(this.bufferSize, this, apply, this.delayError));
                this.groups.put(obj, hISPj7KHQ7);
                getAndIncrement();
                z = true;
            } else {
                return;
            }
            try {
                ObservableGroupBy$State observableGroupBy$State = hISPj7KHQ7.o0000OO;
                Object apply2 = this.valueSelector.apply(t);
                Objects.requireNonNull(apply2, "The value supplied is null");
                observableGroupBy$State.onNext(apply2);
                if (z) {
                    this.downstream.onNext(hISPj7KHQ7);
                    if (observableGroupBy$State.tryAbandon()) {
                        cancel(apply);
                        observableGroupBy$State.onComplete();
                    }
                }
            } catch (Throwable th) {
                C3607eyd3OXAZgV.Oooo0OO(th);
                this.upstream.dispose();
                if (z) {
                    this.downstream.onNext(hISPj7KHQ7);
                }
                onError(th);
            }
        } catch (Throwable th2) {
            C3607eyd3OXAZgV.Oooo0OO(th2);
            this.upstream.dispose();
            onError(th2);
        }
    }

    public void onSubscribe(C9997Wja3o2vx62 wja3o2vx62) {
        if (DisposableHelper.validate(this.upstream, wja3o2vx62)) {
            this.upstream = wja3o2vx62;
            this.downstream.onSubscribe(this);
        }
    }
}
