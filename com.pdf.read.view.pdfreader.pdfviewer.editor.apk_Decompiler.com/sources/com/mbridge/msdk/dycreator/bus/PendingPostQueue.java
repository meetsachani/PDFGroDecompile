package com.mbridge.msdk.dycreator.bus;

final class PendingPostQueue {
    private PendingPost a;

    /* renamed from: b  reason: collision with root package name */
    private PendingPost f5501b;

    public synchronized void a(PendingPost pendingPost) {
        if (pendingPost != null) {
            try {
                PendingPost pendingPost2 = this.f5501b;
                if (pendingPost2 != null) {
                    pendingPost2.c = pendingPost;
                    this.f5501b = pendingPost;
                } else if (this.a == null) {
                    this.f5501b = pendingPost;
                    this.a = pendingPost;
                } else {
                    throw new IllegalStateException("Head present, but no tail");
                }
                notifyAll();
            } catch (Throwable th) {
                throw th;
            }
        } else {
            throw new NullPointerException("null cannot be enqueued");
        }
    }

    public synchronized PendingPost a() {
        PendingPost pendingPost;
        pendingPost = this.a;
        if (pendingPost != null) {
            PendingPost pendingPost2 = pendingPost.c;
            this.a = pendingPost2;
            if (pendingPost2 == null) {
                this.f5501b = null;
            }
        }
        return pendingPost;
    }

    public synchronized PendingPost a(int i) throws InterruptedException {
        try {
            if (this.a == null) {
                wait((long) i);
            }
        } catch (Throwable th) {
            throw th;
        }
        return a();
    }
}
