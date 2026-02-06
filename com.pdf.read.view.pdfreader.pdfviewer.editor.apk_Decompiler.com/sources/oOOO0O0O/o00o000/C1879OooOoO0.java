package oOOO0O0O.o00O000;

import android.net.Uri;
import android.os.Bundle;
import oOOO0O0O.o00O00O.C1919OooOo0o;

/* renamed from: oOOO0O0O.o00O000.OooOoO0  reason: case insensitive filesystem */
public final class C1879OooOoO0 {
    public static final C1879OooOoO0 DxDJysLV5r = new C1879OooOoO0(new Object());
    private static final String FIELD_EXTRAS = Integer.toString(2, 36);
    private static final String FIELD_MEDIA_URI = Integer.toString(0, 36);
    private static final String FIELD_SEARCH_QUERY = Integer.toString(1, 36);
    public final Uri HISPj7KHQ7;
    public final String Wja3o2vx62;
    public final Bundle eyd3OXAZgV;

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.o00O000.OooOo, java.lang.Object] */
    static {
        int i = C1919OooOo0o.HISPj7KHQ7;
    }

    public C1879OooOoO0(OooOo oooOo) {
        this.HISPj7KHQ7 = oooOo.mediaUri;
        this.Wja3o2vx62 = oooOo.searchQuery;
        this.eyd3OXAZgV = oooOo.extras;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1879OooOoO0)) {
            return false;
        }
        C1879OooOoO0 oooOoO0 = (C1879OooOoO0) obj;
        if (C1919OooOo0o.HISPj7KHQ7(this.HISPj7KHQ7, oooOoO0.HISPj7KHQ7) && C1919OooOo0o.HISPj7KHQ7(this.Wja3o2vx62, oooOoO0.Wja3o2vx62)) {
            if ((this.eyd3OXAZgV == null) == (oooOoO0.eyd3OXAZgV == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = 0;
        Uri uri = this.HISPj7KHQ7;
        int hashCode = (uri == null ? 0 : uri.hashCode()) * 31;
        String str = this.Wja3o2vx62;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        if (this.eyd3OXAZgV != null) {
            i = 1;
        }
        return hashCode2 + i;
    }
}
