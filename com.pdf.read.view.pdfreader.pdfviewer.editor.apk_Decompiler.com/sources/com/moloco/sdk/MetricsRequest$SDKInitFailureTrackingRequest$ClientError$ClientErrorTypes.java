package com.moloco.sdk;

import oOOO0O0O.o0o00oo0.C6132Oooo;
import oOOO0O0O.o0o00oo0.C6142OoooO0;
import oOOO0O0O.o0o00oo0.C6143OoooO00;

public enum MetricsRequest$SDKInitFailureTrackingRequest$ClientError$ClientErrorTypes implements C6132Oooo {
    UNKNOWN(0),
    HTTP_SSL_ERROR(1),
    HTTP_UKNOWN_HOST(2),
    HTTP_REQUEST_TIMEOUT(3),
    HTTP_SOCKET(4),
    ANDROID_WORK_MANAGER_ISSUE(5),
    UNRECOGNIZED(-1);
    
    public static final int ANDROID_WORK_MANAGER_ISSUE_VALUE = 5;
    public static final int HTTP_REQUEST_TIMEOUT_VALUE = 3;
    public static final int HTTP_SOCKET_VALUE = 4;
    public static final int HTTP_SSL_ERROR_VALUE = 1;
    public static final int HTTP_UKNOWN_HOST_VALUE = 2;
    public static final int UNKNOWN_VALUE = 0;
    private static final C6143OoooO00 internalValueMap = null;
    private final int value;

    static {
        internalValueMap = new C4949OooO0oO(9);
    }

    private MetricsRequest$SDKInitFailureTrackingRequest$ClientError$ClientErrorTypes(int i) {
        this.value = i;
    }

    public static MetricsRequest$SDKInitFailureTrackingRequest$ClientError$ClientErrorTypes forNumber(int i) {
        if (i == 0) {
            return UNKNOWN;
        }
        if (i == 1) {
            return HTTP_SSL_ERROR;
        }
        if (i == 2) {
            return HTTP_UKNOWN_HOST;
        }
        if (i == 3) {
            return HTTP_REQUEST_TIMEOUT;
        }
        if (i == 4) {
            return HTTP_SOCKET;
        }
        if (i != 5) {
            return null;
        }
        return ANDROID_WORK_MANAGER_ISSUE;
    }

    public static C6143OoooO00 internalGetValueMap() {
        return internalValueMap;
    }

    public static C6142OoooO0 internalGetVerifier() {
        return C4950OooO0oo.OooO00o;
    }

    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static MetricsRequest$SDKInitFailureTrackingRequest$ClientError$ClientErrorTypes valueOf(int i) {
        return forNumber(i);
    }
}
