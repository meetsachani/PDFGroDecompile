package oOOO0O0O.OooOOoo;

import android.util.Base64;
import java.util.List;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.OooOOoo.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C0431HISPj7KHQ7 {
    private final List<List<byte[]>> mCertificates;
    private final int mCertificatesArray = 0;
    private final String mIdentifier;
    private final String mProviderAuthority;
    private final String mProviderPackage;
    private final String mQuery;

    public C0431HISPj7KHQ7(String str, String str2, String str3, List list) {
        this.mProviderAuthority = str;
        this.mProviderPackage = str2;
        this.mQuery = str3;
        list.getClass();
        this.mCertificates = list;
        this.mIdentifier = C2371HISPj7KHQ7.OooO00o(str, "-", str2, "-", str3);
    }

    public final String BsUTWEAMAI() {
        return this.mProviderPackage;
    }

    public final String DxDJysLV5r() {
        return this.mProviderAuthority;
    }

    public final List HISPj7KHQ7() {
        return this.mCertificates;
    }

    public final String R7N8DF4OVS() {
        return this.mQuery;
    }

    public final int Wja3o2vx62() {
        return this.mCertificatesArray;
    }

    public final String eyd3OXAZgV() {
        return this.mIdentifier;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("FontRequest {mProviderAuthority: " + this.mProviderAuthority + ", mProviderPackage: " + this.mProviderPackage + ", mQuery: " + this.mQuery + ", mCertificates:");
        for (int i = 0; i < this.mCertificates.size(); i++) {
            sb.append(" [");
            List list = this.mCertificates.get(i);
            for (int i2 = 0; i2 < list.size(); i2++) {
                sb.append(" \"");
                sb.append(Base64.encodeToString((byte[]) list.get(i2), 0));
                sb.append("\"");
            }
            sb.append(" ]");
        }
        sb.append("}");
        sb.append("mCertificatesArray: " + this.mCertificatesArray);
        return sb.toString();
    }
}
