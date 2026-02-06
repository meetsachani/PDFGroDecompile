package oOOO0O0O.oOooo0o;

import androidx.navigation.R7N8DF4OVS;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.oOooo0o.OooO00o  reason: case insensitive filesystem */
public final class C3487OooO00o {
    private String action;
    private String mimeType;
    private String uriPattern;

    public final void DxDJysLV5r(String str) {
        C8255OooO0o0.OooOOO0(str, "uriPattern");
        this.uriPattern = str;
    }

    public final R7N8DF4OVS HISPj7KHQ7() {
        return new R7N8DF4OVS(this.uriPattern, this.action, this.mimeType);
    }

    public final void Wja3o2vx62(String str) {
        if (str.length() > 0) {
            this.action = str;
            return;
        }
        throw new IllegalArgumentException("The NavDeepLink cannot have an empty action.".toString());
    }

    public final void eyd3OXAZgV(String str) {
        this.mimeType = str;
    }
}
