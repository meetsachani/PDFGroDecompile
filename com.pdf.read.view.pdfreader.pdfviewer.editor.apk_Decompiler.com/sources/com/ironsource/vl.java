package com.ironsource;

import com.facebook.login.LoginLogger;
import com.ironsource.hr;
import kotlin.NoWhenBranchMatchedException;

public final class vl {
    /* access modifiers changed from: private */
    public static final String b(hr hrVar) {
        if (hrVar instanceof hr.b) {
            return "success";
        }
        if (hrVar instanceof hr.a) {
            return LoginLogger.EVENT_EXTRAS_FAILURE;
        }
        throw new NoWhenBranchMatchedException();
    }
}
