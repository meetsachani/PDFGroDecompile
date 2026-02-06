package oOOO0O0O.o00O000;

import android.net.Uri;
import com.google.common.collect.ImmutableList;
import java.util.List;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o0Ooo.o00O0O;

/* renamed from: oOOO0O0O.o00O000.OooOo0o  reason: case insensitive filesystem */
public final class C1877OooOo0o {
    private static final String FIELD_ADS_CONFIGURATION = Integer.toString(3, 36);
    private static final String FIELD_CUSTOM_CACHE_KEY = Integer.toString(5, 36);
    private static final String FIELD_DRM_CONFIGURATION = Integer.toString(2, 36);
    private static final String FIELD_IMAGE_DURATION_MS = Integer.toString(7, 36);
    private static final String FIELD_MIME_TYPE = Integer.toString(1, 36);
    private static final String FIELD_STREAM_KEYS = Integer.toString(4, 36);
    private static final String FIELD_SUBTITLE_CONFIGURATION = Integer.toString(6, 36);
    private static final String FIELD_URI = Integer.toString(0, 36);
    public final String BsUTWEAMAI;
    public final List DxDJysLV5r;
    public final Uri HISPj7KHQ7;
    public final ImmutableList R7N8DF4OVS;
    public final long SJowARcXwM;
    public final String Wja3o2vx62;
    public final Object cWbN6pumKk;
    public final OooOo00 eyd3OXAZgV;

    static {
        int i = C1919OooOo0o.HISPj7KHQ7;
    }

    public C1877OooOo0o(Uri uri, String str, OooOo00 oooOo00, List list, String str2, ImmutableList immutableList, Object obj, long j) {
        this.HISPj7KHQ7 = uri;
        this.Wja3o2vx62 = C1886Oooo00O.OyIbF7L6XB(str);
        this.eyd3OXAZgV = oooOo00;
        this.DxDJysLV5r = list;
        this.BsUTWEAMAI = str2;
        this.R7N8DF4OVS = immutableList;
        o00O0O builder = ImmutableList.builder();
        for (int i = 0; i < immutableList.size(); i++) {
            builder.OooooO0(new C1882OooOoo0(((C1882OooOoo0) immutableList.get(i)).HISPj7KHQ7()));
        }
        builder.OoooooO();
        this.cWbN6pumKk = obj;
        this.SJowARcXwM = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1877OooOo0o)) {
            return false;
        }
        C1877OooOo0o oooOo0o = (C1877OooOo0o) obj;
        return this.HISPj7KHQ7.equals(oooOo0o.HISPj7KHQ7) && C1919OooOo0o.HISPj7KHQ7(this.Wja3o2vx62, oooOo0o.Wja3o2vx62) && C1919OooOo0o.HISPj7KHQ7(this.eyd3OXAZgV, oooOo0o.eyd3OXAZgV) && C1919OooOo0o.HISPj7KHQ7((Object) null, (Object) null) && this.DxDJysLV5r.equals(oooOo0o.DxDJysLV5r) && C1919OooOo0o.HISPj7KHQ7(this.BsUTWEAMAI, oooOo0o.BsUTWEAMAI) && this.R7N8DF4OVS.equals(oooOo0o.R7N8DF4OVS) && C1919OooOo0o.HISPj7KHQ7(this.cWbN6pumKk, oooOo0o.cWbN6pumKk) && Long.valueOf(this.SJowARcXwM).equals(Long.valueOf(oooOo0o.SJowARcXwM));
    }

    public final int hashCode() {
        int hashCode = this.HISPj7KHQ7.hashCode() * 31;
        int i = 0;
        String str = this.Wja3o2vx62;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        OooOo00 oooOo00 = this.eyd3OXAZgV;
        int hashCode3 = (this.DxDJysLV5r.hashCode() + ((hashCode2 + (oooOo00 == null ? 0 : oooOo00.hashCode())) * 961)) * 31;
        String str2 = this.BsUTWEAMAI;
        int hashCode4 = (this.R7N8DF4OVS.hashCode() + ((hashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31;
        Object obj = this.cWbN6pumKk;
        if (obj != null) {
            i = obj.hashCode();
        }
        return (int) ((((long) (hashCode4 + i)) * 31) + this.SJowARcXwM);
    }
}
