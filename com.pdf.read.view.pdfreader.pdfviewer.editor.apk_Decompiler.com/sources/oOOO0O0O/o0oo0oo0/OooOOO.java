package oOOO0O0O.o0Oo0Oo0;

import androidx.annotation.Nullable;
import oOOO0O0O.o0Ooo0oO.C5380OooOOo0;

public final class OooOOO implements OooO0OO {
    private boolean allowCrossProtocolRedirects;
    private int connectTimeoutMs = 8000;
    @Nullable
    private C5380OooOOo0 contentTypePredicate;
    private final OooOo00 defaultRequestProperties = new OooOo00();
    private boolean keepPostFor302Redirects;
    private int readTimeoutMs = 8000;
    @Nullable
    private C4676Oooo00o transferListener;
    @Nullable
    private String userAgent;

    public final void HISPj7KHQ7(String str) {
        this.userAgent = str;
    }

    public final C4656OooO0Oo createDataSource() {
        C4661OooOOOo oooOOOo = new C4661OooOOOo(this.userAgent, this.connectTimeoutMs, this.readTimeoutMs, this.allowCrossProtocolRedirects, this.defaultRequestProperties, this.contentTypePredicate, this.keepPostFor302Redirects);
        C4676Oooo00o oooo00o = this.transferListener;
        if (oooo00o != null) {
            oooOOOo.Wja3o2vx62(oooo00o);
        }
        return oooOOOo;
    }
}
