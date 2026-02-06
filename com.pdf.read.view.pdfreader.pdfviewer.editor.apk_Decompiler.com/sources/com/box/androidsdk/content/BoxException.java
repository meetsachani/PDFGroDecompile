package com.box.androidsdk.content;

import com.box.androidsdk.content.models.BoxError;
import java.net.UnknownHostException;
import oOOO0O0O.o0O000o0.BsUTWEAMAI;

public class BoxException extends Exception {
    private static final long serialVersionUID = 1;
    private BsUTWEAMAI boxHttpResponse;
    private String response;
    /* access modifiers changed from: private */
    public final int responseCode;

    public enum ErrorType {
        INVALID_GRANT_TOKEN_EXPIRED("invalid_grant", 400),
        INVALID_GRANT_INVALID_TOKEN("invalid_grant", 400),
        ACCESS_DENIED("access_denied", 403),
        INVALID_REQUEST("invalid_request", 400),
        INVALID_CLIENT("invalid_client", 400),
        PASSWORD_RESET_REQUIRED("password_reset_required", 400),
        TERMS_OF_SERVICE_REQUIRED("terms_of_service_required", 400),
        NO_CREDIT_CARD_TRIAL_ENDED("no_credit_card_trial_ended", 400),
        TEMPORARILY_UNAVAILABLE("temporarily_unavailable", 429),
        SERVICE_BLOCKED("service_blocked", 400),
        UNAUTHORIZED_DEVICE("unauthorized_device", 400),
        GRACE_PERIOD_EXPIRED("grace_period_expired", 403),
        NETWORK_ERROR("bad_connection_network_error", 0),
        LOCATION_BLOCKED("access_from_location_blocked", 403),
        IP_BLOCKED("error_access_from_ip_not_allowed", 403),
        UNAUTHORIZED("unauthorized", 401),
        NEW_OWNER_NOT_COLLABORATOR("new_owner_not_collaborator", 400),
        INTERNAL_ERROR("internal_server_error", 500),
        OTHER("", 0);
        
        private final int mStatusCode;
        private final String mValue;

        private ErrorType(String str, int i) {
            this.mValue = str;
            this.mStatusCode = i;
        }

        public static ErrorType a(String str, int i) {
            if (i == 500) {
                return INTERNAL_ERROR;
            }
            for (ErrorType errorType : values()) {
                if (errorType.mStatusCode == i && errorType.mValue.equals(str)) {
                    return errorType;
                }
            }
            return OTHER;
        }
    }

    public static class MaxAttemptsExceeded extends BoxException {
        private final int mTimesTried;

        public MaxAttemptsExceeded(String str, int i) {
            this(str, i, (BsUTWEAMAI) null);
        }

        public MaxAttemptsExceeded(String str, int i, BsUTWEAMAI bsUTWEAMAI) {
            super(str + i, bsUTWEAMAI);
            this.mTimesTried = i;
        }
    }

    public static class RateLimitAttemptsExceeded extends MaxAttemptsExceeded {
        public RateLimitAttemptsExceeded(String str, int i, BsUTWEAMAI bsUTWEAMAI) {
            super(str, i, bsUTWEAMAI);
        }
    }

    public static class RefreshFailure extends BoxException {
        private static final ErrorType[] a = {ErrorType.INVALID_GRANT_INVALID_TOKEN, ErrorType.INVALID_GRANT_TOKEN_EXPIRED, ErrorType.ACCESS_DENIED, ErrorType.NO_CREDIT_CARD_TRIAL_ENDED, ErrorType.SERVICE_BLOCKED, ErrorType.INVALID_CLIENT, ErrorType.UNAUTHORIZED_DEVICE, ErrorType.GRACE_PERIOD_EXPIRED, ErrorType.UNAUTHORIZED};

        public RefreshFailure(BoxException boxException) {
            super(boxException.getMessage(), boxException.responseCode, boxException.b(), boxException);
        }

        public boolean e() {
            ErrorType d = d();
            for (ErrorType errorType : a) {
                if (d == errorType) {
                    return true;
                }
            }
            return false;
        }
    }

    public BoxException(String str) {
        super(str);
        this.responseCode = 0;
        this.boxHttpResponse = null;
        this.response = null;
    }

    public int a() {
        return this.responseCode;
    }

    public String b() {
        return this.response;
    }

    public BoxError c() {
        try {
            BoxError boxError = new BoxError();
            boxError.e(b());
            return boxError;
        } catch (Exception unused) {
            return null;
        }
    }

    public ErrorType d() {
        if (getCause() instanceof UnknownHostException) {
            return ErrorType.NETWORK_ERROR;
        }
        BoxError c = c();
        return ErrorType.a(c != null ? c.b() : null, a());
    }

    public BoxException(String str, int i, String str2, Throwable th) {
        super(str, a(th));
        this.responseCode = i;
        this.response = str2;
    }

    public BoxException(String str, Throwable th) {
        super(str, a(th));
        this.responseCode = 0;
        this.response = null;
    }

    private static Throwable a(Throwable th) {
        return th instanceof BoxException ? th.getCause() : th;
    }

    public BoxException(String str, BsUTWEAMAI bsUTWEAMAI) {
        super(str, (Throwable) null);
        this.boxHttpResponse = bsUTWEAMAI;
        this.responseCode = bsUTWEAMAI != null ? bsUTWEAMAI.Wja3o2vx62 : 0;
        try {
            this.response = bsUTWEAMAI.DxDJysLV5r();
        } catch (Exception unused) {
            this.response = null;
        }
    }
}
