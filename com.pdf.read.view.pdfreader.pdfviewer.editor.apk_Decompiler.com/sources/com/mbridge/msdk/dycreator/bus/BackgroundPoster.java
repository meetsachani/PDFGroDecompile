package com.mbridge.msdk.dycreator.bus;

import android.util.Log;

final class BackgroundPoster implements Runnable {
    private final PendingPostQueue a = new PendingPostQueue();

    /* renamed from: b  reason: collision with root package name */
    private volatile boolean f5497b;
    private final EventBus c;

    public BackgroundPoster(EventBus eventBus) {
        this.c = eventBus;
    }

    public void enqueue(Subscription subscription, Object obj) {
        PendingPost a2 = PendingPost.a(subscription, obj);
        synchronized (this) {
            try {
                this.a.a(a2);
                if (!this.f5497b) {
                    this.f5497b = true;
                    EventBus.n.execute(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void run() {
        while (true) {
            try {
                PendingPost a2 = this.a.a(1000);
                if (a2 == null) {
                    synchronized (this) {
                        a2 = this.a.a();
                        if (a2 == null) {
                            this.f5497b = false;
                            this.f5497b = false;
                            return;
                        }
                    }
                }
                this.c.a(a2);
            } catch (InterruptedException e) {
                try {
                    Log.w("Event", Thread.currentThread().getName() + " was interruppted", e);
                    this.f5497b = false;
                    return;
                } catch (Throwable th) {
                    this.f5497b = false;
                    throw th;
                }
            }
        }
    }
}
