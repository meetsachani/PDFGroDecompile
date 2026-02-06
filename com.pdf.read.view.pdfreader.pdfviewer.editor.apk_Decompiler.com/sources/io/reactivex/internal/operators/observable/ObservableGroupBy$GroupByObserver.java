package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOO0.C7781OooO;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0OOo0.C7867SJowARcXwM;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;

public final class ObservableGroupBy$GroupByObserver<T, K, V> extends AtomicInteger implements C7781OooO, Wja3o2vx62 {
    static final Object NULL_KEY = new Object();
    private static final long serialVersionUID = -3688291656102519502L;
    final int bufferSize;
    final AtomicBoolean cancelled = new AtomicBoolean();
    final boolean delayError;
    final C7781OooO downstream;
    final Map<Object, Wja3o2vx62> groups;
    final C7867SJowARcXwM keySelector;
    Wja3o2vx62 upstream;
    final C7867SJowARcXwM valueSelector;

    public ObservableGroupBy$GroupByObserver(C7781OooO oooO, C7867SJowARcXwM sJowARcXwM, C7867SJowARcXwM sJowARcXwM2, int i, boolean z) {
        this.downstream = oooO;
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
            ((Wja3o2vx62) it2.next()).o0000OO.onComplete();
        }
        this.downstream.onComplete();
    }

    public void onError(Throwable th) {
        ArrayList arrayList = new ArrayList(this.groups.values());
        this.groups.clear();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((Wja3o2vx62) it2.next()).o0000OO.onError(th);
        }
        this.downstream.onError(th);
    }

    public void onNext(T t) {
        try {
            Object apply = this.keySelector.apply(t);
            Object obj = apply != null ? apply : NULL_KEY;
            Wja3o2vx62 wja3o2vx62 = this.groups.get(obj);
            if (wja3o2vx62 == null) {
                if (!this.cancelled.get()) {
                    wja3o2vx62 = new Wja3o2vx62(apply, new ObservableGroupBy$State(this.bufferSize, this, apply, this.delayError));
                    this.groups.put(obj, wja3o2vx62);
                    getAndIncrement();
                    this.downstream.onNext(wja3o2vx62);
                } else {
                    return;
                }
            }
            try {
                Object apply2 = this.valueSelector.apply(t);
                C7880Wja3o2vx62.Wja3o2vx62(apply2, "The value supplied is null");
                wja3o2vx62.o0000OO.onNext(apply2);
            } catch (Throwable th) {
                DxDJysLV5r.OooOoo0(th);
                this.upstream.dispose();
                onError(th);
            }
        } catch (Throwable th2) {
            DxDJysLV5r.OooOoo0(th2);
            this.upstream.dispose();
            onError(th2);
        }
    }

    public void onSubscribe(Wja3o2vx62 wja3o2vx62) {
        if (DisposableHelper.validate(this.upstream, wja3o2vx62)) {
            this.upstream = wja3o2vx62;
            this.downstream.onSubscribe(this);
        }
    }
}
