package oOOO0O0O.o0oO0Ooo;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: oOOO0O0O.o0oO0Ooo.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C4816HISPj7KHQ7 {
    private int corePoolSize;
    private int maximumPoolSize;
    private String name;
    private final boolean preventNetworkOperations;
    @NonNull
    private ThreadFactory threadFactory = new Object();
    private long threadTimeoutMillis;
    @NonNull
    private C4817R7N8DF4OVS uncaughtThrowableStrategy = C4817R7N8DF4OVS.OooOOoo;

    /* JADX WARNING: type inference failed for: r0v0, types: [java.lang.Object, java.util.concurrent.ThreadFactory] */
    public C4816HISPj7KHQ7(boolean z) {
        this.preventNetworkOperations = z;
    }

    public final C4819cWbN6pumKk HISPj7KHQ7() {
        if (!TextUtils.isEmpty(this.name)) {
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(this.corePoolSize, this.maximumPoolSize, this.threadTimeoutMillis, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new C4814BsUTWEAMAI(this.threadFactory, this.name, this.uncaughtThrowableStrategy, this.preventNetworkOperations));
            if (this.threadTimeoutMillis != 0) {
                threadPoolExecutor.allowCoreThreadTimeOut(true);
            }
            return new C4819cWbN6pumKk(threadPoolExecutor);
        }
        throw new IllegalArgumentException("Name must be non-null and non-empty, but given: " + this.name);
    }

    public final void Wja3o2vx62(String str) {
        this.name = str;
    }

    public final void eyd3OXAZgV(int i) {
        this.corePoolSize = i;
        this.maximumPoolSize = i;
    }
}
