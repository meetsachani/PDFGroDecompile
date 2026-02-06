package com.mbridge.msdk.dycreator.bus;

class AsyncPoster implements Runnable {
    private final PendingPostQueue a = new PendingPostQueue();

    /* renamed from: b  reason: collision with root package name */
    private final EventBus f5496b;

    public AsyncPoster(EventBus eventBus) {
        this.f5496b = eventBus;
    }

    public void enqueue(Subscription subscription, Object obj) {
        this.a.a(PendingPost.a(subscription, obj));
        EventBus.n.execute(this);
    }

    public void run() {
        PendingPost a2 = this.a.a();
        if (a2 != null) {
            this.f5496b.a(a2);
            return;
        }
        throw new IllegalStateException("No pending post available");
    }
}
