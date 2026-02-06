package oOOO0O0O.o00O00OO;

import oOOO0O0O.o0Ooo0oO.C5380OooOOo0;

public final class OooO0OO implements BsUTWEAMAI {
    private boolean allowCrossProtocolRedirects;
    private int connectTimeoutMs = 8000;
    private C5380OooOOo0 contentTypePredicate;
    private boolean crossProtocolRedirectsForceOriginal;
    private final OooO defaultRequestProperties = new OooO();
    private boolean keepPostFor302Redirects;
    private int readTimeoutMs = 8000;
    private OooOOO0 transferListener;
    private String userAgent;

    public final void HISPj7KHQ7(String str) {
        this.userAgent = str;
    }

    public final R7N8DF4OVS createDataSource() {
        OooO0o oooO0o = new OooO0o(this.userAgent, this.connectTimeoutMs, this.readTimeoutMs, this.allowCrossProtocolRedirects, this.crossProtocolRedirectsForceOriginal, this.defaultRequestProperties, this.contentTypePredicate, this.keepPostFor302Redirects);
        OooOOO0 oooOOO0 = this.transferListener;
        if (oooOOO0 != null) {
            oooO0o.Wja3o2vx62(oooOOO0);
        }
        return oooO0o;
    }
}
