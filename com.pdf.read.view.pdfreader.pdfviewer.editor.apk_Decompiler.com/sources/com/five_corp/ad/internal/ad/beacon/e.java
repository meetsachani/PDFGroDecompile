package com.five_corp.ad.internal.ad.beacon;

public enum e {
    IMPRESSION(1),
    VT_100(5),
    ERROR(6),
    PAUSE(8, 0),
    RESUME(9, 0),
    REWIND(10, 0),
    CLOSE(11),
    CLICK_BEACON(12, 0),
    VIEWABLE_IMPRESSION(22);
    
    public final int a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f4085b;

    /* access modifiers changed from: public */
    e(int i) {
        this.a = i;
        this.f4085b = false;
    }

    /* access modifiers changed from: public */
    e(int i, int i2) {
        this.a = i;
        this.f4085b = true;
    }
}
