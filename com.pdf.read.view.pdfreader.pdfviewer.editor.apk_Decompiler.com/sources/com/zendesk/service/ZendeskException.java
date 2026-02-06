package com.zendesk.service;

import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO00ooOO.C7545DxDJysLV5r;
import oOOO0O0O.oOOOOo0o.C9290Oooo0oO;
import oOOO0O0O.oOo000Oo.C9738HISPj7KHQ7;
import oOOO0O0O.oOo000Oo.C9740Wja3o2vx62;
import oOOO0O0O.oOo000Oo.C9742eyd3OXAZgV;
import retrofit2.HttpException;

public class ZendeskException extends Exception {
    private final C9738HISPj7KHQ7 errorResponse;

    public ZendeskException(String str) {
        super(str);
        this.errorResponse = new C9740Wja3o2vx62(getMessage());
    }

    private static String message(C9290Oooo0oO oooo0oO) {
        StringBuilder sb = new StringBuilder();
        if (oooo0oO != null) {
            if (C7545DxDJysLV5r.HISPj7KHQ7(oooo0oO.DxDJysLV5r())) {
                sb.append(oooo0oO.DxDJysLV5r());
            } else {
                sb.append(oooo0oO.Wja3o2vx62());
            }
        }
        return sb.toString();
    }

    public C9738HISPj7KHQ7 errorResponse() {
        return this.errorResponse;
    }

    public String toString() {
        C9738HISPj7KHQ7 hISPj7KHQ7 = this.errorResponse;
        String str = "null";
        String reason = hISPj7KHQ7 == null ? str : hISPj7KHQ7.getReason();
        String obj = super.toString();
        Throwable cause = getCause();
        if (cause != null) {
            str = cause.toString();
        }
        return C2371HISPj7KHQ7.OooO0oO(OooOOO0.OooO0oo("ZendeskException{details=", obj, ",errorResponse=", reason, ",cause="), str, "}");
    }

    public ZendeskException(Throwable th) {
        super(th);
        this.errorResponse = th instanceof ZendeskException ? ((ZendeskException) th).errorResponse() : th instanceof HttpException ? C9742eyd3OXAZgV.eyd3OXAZgV(th) : new C9740Wja3o2vx62(th.getMessage());
    }

    public ZendeskException(C9290Oooo0oO oooo0oO) {
        super(message(oooo0oO));
        this.errorResponse = C9742eyd3OXAZgV.Wja3o2vx62(oooo0oO);
    }

    public ZendeskException(C9738HISPj7KHQ7 hISPj7KHQ7) {
        super(hISPj7KHQ7.getReason());
        this.errorResponse = hISPj7KHQ7;
    }
}
