package com.facebook.internal;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class Wja3o2vx62 implements ServiceConnection {
    @NotNull
    private final AtomicBoolean consumed = new AtomicBoolean(false);
    @NotNull
    private final BlockingQueue<IBinder> queue = new LinkedBlockingDeque();

    public final IBinder HISPj7KHQ7() {
        if (!this.consumed.compareAndSet(true, true)) {
            IBinder take = this.queue.take();
            C8255OooO0o0.OooOO0o(take, "queue.take()");
            return take;
        }
        throw new IllegalStateException("Binder already consumed".toString());
    }

    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (iBinder != null) {
            try {
                this.queue.put(iBinder);
            } catch (InterruptedException unused) {
            }
        }
    }

    public final void onServiceDisconnected(ComponentName componentName) {
    }
}
