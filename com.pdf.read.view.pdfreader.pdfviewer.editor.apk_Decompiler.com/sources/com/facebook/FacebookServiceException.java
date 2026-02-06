package com.facebook;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class FacebookServiceException extends FacebookException {
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    private static final long serialVersionUID = 1;
    @NotNull
    private final FacebookRequestError requestError;

    public static final class Companion {
        public Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public FacebookServiceException(@NotNull FacebookRequestError facebookRequestError, @Nullable String str) {
        super(str);
        C8255OooO0o0.OooOOO0(facebookRequestError, "requestError");
        this.requestError = facebookRequestError;
    }

    @NotNull
    public final FacebookRequestError getRequestError() {
        return this.requestError;
    }

    @NotNull
    public String toString() {
        String str = "{FacebookServiceException: httpResponseCode: " + this.requestError.getRequestStatusCode() + ", facebookErrorCode: " + this.requestError.getErrorCode() + ", facebookErrorType: " + this.requestError.getErrorType() + ", message: " + this.requestError.getErrorMessage() + "}";
        C8255OooO0o0.OooOO0o(str, "StringBuilder()\n        …(\"}\")\n        .toString()");
        return str;
    }
}
