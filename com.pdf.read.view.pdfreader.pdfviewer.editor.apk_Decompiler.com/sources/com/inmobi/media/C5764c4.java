package com.inmobi.media;

import android.util.SparseArray;
import kotlin.enums.HISPj7KHQ7;

/* renamed from: com.inmobi.media.c4  reason: case insensitive filesystem */
public enum C5764c4 {
    d("NETWORK_UNAVAILABLE_ERROR"),
    e("UNKNOWN_ERROR"),
    f("NETWORK_IO_ERROR"),
    g("OUT_OF_MEMORY_ERROR"),
    h("GZIP_DECOMPRESSION_FAILED"),
    i("BAD_REQUEST"),
    j("GDPR_COMPLIANCE_ENFORCED"),
    k("GENERIC_HTTP_2XX"),
    l("RESPONSE_PARSING_ERROR"),
    m("RETRY_ATTEMPTED"),
    n("NETWORK_UNAVAILABLE_CONTEXT_LOSS"),
    o("NETWORK_UNAVAILABLE_IDLE_MODE"),
    p("NETWORK_UNAVAILABLE_NO_CONNECTION_M_OR_ABOVE"),
    q("NETWORK_UNAVAILABLE_NO_CONNECTION_BELOW_M"),
    r("NETWORK_UNAVAILABLE_EXCEPTION"),
    s("NETWORK_PREPARE_FAIL"),
    t("NETWORK_UNAVAILABLE_CUSTOM_VALIDATOR"),
    u("HTTP_SEE_OTHER"),
    v("HTTP_SERVER_NOT_FOUND"),
    w("HTTP_MOVED_TEMP"),
    x("HTTP_BAD_GATEWAY"),
    y("HTTP_SERVER_NOT_AVAILABLE"),
    z("HTTP_GATEWAY_TIMEOUT");
    

    /* renamed from: b  reason: collision with root package name */
    public static final C5749b4 f4471b = null;
    public static final SparseArray c = null;
    public final int a;

    static {
        C5764c4[] c4VarArr;
        HISPj7KHQ7.HISPj7KHQ7(c4VarArr);
        f4471b = new C5749b4();
        c = new SparseArray();
        for (C5764c4 c4Var : values()) {
            c.put(c4Var.a, c4Var);
        }
    }

    /* access modifiers changed from: public */
    C5764c4(String str) {
        this.a = r2;
    }
}
