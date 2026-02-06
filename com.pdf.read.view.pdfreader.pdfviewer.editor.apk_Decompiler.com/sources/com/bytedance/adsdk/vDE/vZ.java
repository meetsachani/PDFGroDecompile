package com.bytedance.adsdk.vDE;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;

public class vZ<T> {
    public static Executor Is = Executors.newCachedThreadPool();
    private final Handler EM;
    private final Set<PLq<Throwable>> Eq;
    /* access modifiers changed from: private */
    public volatile eAq<T> eV;
    private final Set<PLq<T>> vDE;

    public class Is extends FutureTask<eAq<T>> {
        public Is(Callable<eAq<T>> callable) {
            super(callable);
        }

        public void done() {
            if (!isCancelled()) {
                try {
                    vZ.this.Is((eAq) get());
                } catch (InterruptedException | ExecutionException e) {
                    vZ.this.Is(new eAq(e));
                }
            }
        }
    }

    public vZ(Callable<eAq<T>> callable) {
        this(callable, false);
    }

    public synchronized vZ<T> EM(PLq<Throwable> pLq) {
        this.Eq.remove(pLq);
        return this;
    }

    public synchronized vZ<T> Eq(PLq<Throwable> pLq) {
        try {
            eAq<T> eaq = this.eV;
            if (!(eaq == null || eaq.vDE() == null)) {
                pLq.Is(eaq.vDE());
            }
            this.Eq.add(pLq);
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    public synchronized vZ<T> vDE(PLq<T> pLq) {
        this.vDE.remove(pLq);
        return this;
    }

    public vZ(Callable<eAq<T>> callable, boolean z) {
        this.vDE = new LinkedHashSet(1);
        this.Eq = new LinkedHashSet(1);
        this.EM = new Handler(Looper.getMainLooper());
        this.eV = null;
        if (z) {
            try {
                Is(callable.call());
            } catch (Throwable th) {
                Is(new eAq(th));
            }
        } else {
            Is.execute(new Is(callable));
        }
    }

    /* access modifiers changed from: private */
    public void Is(eAq<T> eaq) {
        if (this.eV == null) {
            this.eV = eaq;
            Is();
            return;
        }
        throw new IllegalStateException("A task may only be set once.");
    }

    public synchronized vZ<T> Is(PLq<T> pLq) {
        try {
            eAq<T> eaq = this.eV;
            if (!(eaq == null || eaq.Is() == null)) {
                pLq.Is(eaq.Is());
            }
            this.vDE.add(pLq);
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    private void Is() {
        this.EM.post(new Runnable() {
            public void run() {
                eAq Is2 = vZ.this.eV;
                if (Is2 != null) {
                    if (Is2.Is() != null) {
                        vZ.this.Is(Is2.Is());
                    } else {
                        vZ.this.Is(Is2.vDE());
                    }
                }
            }
        });
    }

    /* access modifiers changed from: private */
    public synchronized void Is(T t) {
        Iterator it2 = new ArrayList(this.vDE).iterator();
        while (it2.hasNext()) {
            ((PLq) it2.next()).Is(t);
        }
    }

    /* access modifiers changed from: private */
    public synchronized void Is(Throwable th) {
        ArrayList arrayList = new ArrayList(this.Eq);
        if (!arrayList.isEmpty()) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ((PLq) it2.next()).Is(th);
            }
        }
    }
}
