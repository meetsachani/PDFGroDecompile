package oOOO0O0O.o00OOooo;

import android.net.Uri;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class R7N8DF4OVS {
    private final long adSelectionId;
    private final Uri renderUri;

    static {
        Uri uri = Uri.EMPTY;
        C8255OooO0o0.OooOO0o(uri, "EMPTY");
        new R7N8DF4OVS(0, uri);
    }

    public R7N8DF4OVS(long j, Uri uri) {
        this.adSelectionId = j;
        this.renderUri = uri;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof R7N8DF4OVS)) {
            return false;
        }
        R7N8DF4OVS r7n8df4ovs = (R7N8DF4OVS) obj;
        return this.adSelectionId == r7n8df4ovs.adSelectionId && C8255OooO0o0.OooO0o(this.renderUri, r7n8df4ovs.renderUri);
    }

    public final int hashCode() {
        return this.renderUri.hashCode() + (Long.hashCode(this.adSelectionId) * 31);
    }

    public final String toString() {
        return "AdSelectionOutcome: adSelectionId=" + this.adSelectionId + ", renderUri=" + this.renderUri;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public R7N8DF4OVS(android.adservices.adselection.AdSelectionOutcome r4) {
        /*
            r3 = this;
            java.lang.String r0 = "response"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r4, r0)
            long r0 = r4.getAdSelectionId()
            android.net.Uri r4 = r4.getRenderUri()
            java.lang.String r2 = "response.renderUri"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r4, r2)
            r3.<init>(r0, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00OOooo.R7N8DF4OVS.<init>(android.adservices.adselection.AdSelectionOutcome):void");
    }
}
