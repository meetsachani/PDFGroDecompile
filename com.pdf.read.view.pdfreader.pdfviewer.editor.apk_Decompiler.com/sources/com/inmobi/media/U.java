package com.inmobi.media;

import com.inmobi.ads.InMobiAdRequestStatus;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class U {
    public final C5919m9 a;

    /* renamed from: b  reason: collision with root package name */
    public final InMobiAdRequestStatus f4426b;

    public U(C5919m9 m9Var) {
        C8255OooO0o0.OooOOO0(m9Var, "mResponse");
        this.a = m9Var;
        C5859i9 i9Var = m9Var.c;
        if (i9Var != null) {
            switch (T.a[i9Var.a.ordinal()]) {
                case 1:
                    this.f4426b = new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.NETWORK_UNREACHABLE);
                    return;
                case 2:
                    InMobiAdRequestStatus inMobiAdRequestStatus = new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.REQUEST_INVALID);
                    this.f4426b = inMobiAdRequestStatus;
                    C5859i9 i9Var2 = m9Var.c;
                    String str = i9Var2 != null ? i9Var2.f4512b : null;
                    if (str != null) {
                        inMobiAdRequestStatus.setCustomMessage(str);
                        return;
                    }
                    return;
                case 3:
                    this.f4426b = new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.REQUEST_TIMED_OUT);
                    return;
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                    this.f4426b = new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.SERVER_ERROR);
                    return;
                case 9:
                    this.f4426b = new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.GDPR_COMPLIANCE_ENFORCED);
                    return;
                default:
                    this.f4426b = new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR);
                    return;
            }
        }
    }
}
