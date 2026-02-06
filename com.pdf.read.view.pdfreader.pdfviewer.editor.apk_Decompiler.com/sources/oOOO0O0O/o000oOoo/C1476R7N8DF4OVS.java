package oOOO0O0O.o000OoOo;

import android.util.Base64;
import java.util.List;

/* renamed from: oOOO0O0O.o000OoOo.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C1476R7N8DF4OVS {
    private final List<List<byte[]>> mCertificates;
    private final int mCertificatesArray = 0;
    private final String mIdentifier;
    private final String mProviderAuthority;
    private final String mProviderPackage;
    private final String mQuery;

    public C1476R7N8DF4OVS(String str, String str2, String str3, List list) {
        str.getClass();
        this.mProviderAuthority = str;
        str2.getClass();
        this.mProviderPackage = str2;
        this.mQuery = str3;
        list.getClass();
        this.mCertificates = list;
        this.mIdentifier = str + "-" + str2 + "-" + str3;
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
