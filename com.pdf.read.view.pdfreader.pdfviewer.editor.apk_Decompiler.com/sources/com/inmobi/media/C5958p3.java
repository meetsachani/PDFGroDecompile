package com.inmobi.media;

import android.os.Bundle;
import oOOO0O0O.o000oOoO.C1669eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.p3  reason: case insensitive filesystem */
public final class C5958p3 extends C1669eyd3OXAZgV {
    public final /* synthetic */ C5973q3 a;

    public C5958p3(C5973q3 q3Var) {
        this.a = q3Var;
    }

    public final void onActivityLayout(int i, int i2, int i3, int i4, int i5, Bundle bundle) {
        C5762c2 c2Var;
        C8255OooO0o0.OooOOO0(bundle, "extras");
        super.onActivityLayout(i, i2, i3, i4, i5, bundle);
        C5837h2 h2Var = this.a.c;
        if (h2Var != null && (c2Var = h2Var.c) != null) {
            c2Var.a(i, i2, i3, i4, i5);
        }
    }

    public final void onNavigationEvent(int i, Bundle bundle) {
        C5762c2 c2Var;
        C5837h2 h2Var = this.a.c;
        if (h2Var != null) {
            C5986r3 r3Var = h2Var.i;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 6 && r3Var.d == null) {
                            if (r3Var.e == 4) {
                                r3Var.d = Boolean.TRUE;
                            } else {
                                r3Var.d = Boolean.FALSE;
                            }
                            if (C8255OooO0o0.OooO0o(r3Var.d, Boolean.TRUE)) {
                                C5762c2 c2Var2 = r3Var.a;
                                if (c2Var2 != null) {
                                    c2Var2.a(C5841h6.LPCompleteSuccess, r3Var.f4563b, (Integer) 8003);
                                }
                                C5762c2 c2Var3 = r3Var.a;
                                if (c2Var3 != null) {
                                    c2Var3.c();
                                }
                            } else {
                                C5762c2 c2Var4 = r3Var.a;
                                if (c2Var4 != null) {
                                    c2Var4.a(C5841h6.LPCompleteFailed, r3Var.f4563b, (Integer) 8005);
                                }
                            }
                        }
                    } else if (r3Var.d == null) {
                        r3Var.d = Boolean.FALSE;
                        C5762c2 c2Var5 = r3Var.a;
                        if (c2Var5 != null) {
                            c2Var5.a(C5841h6.LPCompleteFailed, r3Var.f4563b, (Integer) 8004);
                        }
                    }
                } else if (r3Var.d == null) {
                    r3Var.d = Boolean.TRUE;
                    C5762c2 c2Var6 = r3Var.a;
                    if (c2Var6 != null) {
                        c2Var6.a(C5841h6.LPCompleteSuccess, r3Var.f4563b, (Integer) null);
                    }
                    C5762c2 c2Var7 = r3Var.a;
                    if (c2Var7 != null) {
                        c2Var7.c();
                    }
                }
            } else if (!r3Var.c) {
                r3Var.c = true;
                C5762c2 c2Var8 = r3Var.a;
                if (c2Var8 != null) {
                    c2Var8.a(C5841h6.LPPageStart, r3Var.f4563b, (Integer) null);
                }
            }
            r3Var.e = i;
            if (i == 5) {
                C5762c2 c2Var9 = h2Var.c;
                if (c2Var9 != null) {
                    c2Var9.b();
                }
            } else if (i == 6 && (c2Var = h2Var.c) != null) {
                c2Var.a();
            }
        }
    }
}
