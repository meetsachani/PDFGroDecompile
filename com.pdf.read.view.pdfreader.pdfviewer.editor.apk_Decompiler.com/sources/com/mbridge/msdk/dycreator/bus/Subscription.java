package com.mbridge.msdk.dycreator.bus;

final class Subscription {
    final Object a;

    /* renamed from: b  reason: collision with root package name */
    final SubscriberMethod f5504b;

    public Subscription(Object obj, SubscriberMethod subscriberMethod) {
        this.a = obj;
        this.f5504b = subscriberMethod;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Subscription)) {
            return false;
        }
        Subscription subscription = (Subscription) obj;
        return this.a == subscription.a && this.f5504b.equals(subscription.f5504b);
    }

    public int hashCode() {
        return this.f5504b.d.hashCode() + this.a.hashCode();
    }
}
