package oOOO0O0O.o0O000o;

import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public final class OooOOO0 extends ThreadPoolExecutor {
    private final ConcurrentHashMap<String, WeakReference<Runnable>> a = new ConcurrentHashMap<>();

    public OooOOO0(int i, int i2, TimeUnit timeUnit, LinkedBlockingQueue linkedBlockingQueue, OooOO0O oooOO0O) {
        super(i, i2, 3600, timeUnit, linkedBlockingQueue, oooOO0O);
    }

    public final Runnable HISPj7KHQ7(String str) {
        WeakReference weakReference = this.a.get(str);
        if (weakReference == null) {
            return null;
        }
        return (Runnable) weakReference.get();
    }

    public final void afterExecute(Runnable runnable, Throwable th) {
        super.afterExecute(runnable, th);
        this.a.remove(runnable.toString());
    }

    public final void beforeExecute(Thread thread, Runnable runnable) {
        super.beforeExecute(thread, runnable);
        this.a.put(runnable.toString(), new WeakReference(runnable));
    }
}
