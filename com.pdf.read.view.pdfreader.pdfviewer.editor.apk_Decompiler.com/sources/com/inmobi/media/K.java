package com.inmobi.media;

import com.inmobi.ads.InMobiAdRequestStatus;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class K extends RuntimeException {
    public final InMobiAdRequestStatus a;

    /* renamed from: b  reason: collision with root package name */
    public final short f4370b;

    public K(InMobiAdRequestStatus inMobiAdRequestStatus, short s) {
        C8255OooO0o0.OooOOO0(inMobiAdRequestStatus, "status");
        this.a = inMobiAdRequestStatus;
        this.f4370b = s;
    }

    public final String getMessage() {
        return this.a.getMessage();
    }
}
