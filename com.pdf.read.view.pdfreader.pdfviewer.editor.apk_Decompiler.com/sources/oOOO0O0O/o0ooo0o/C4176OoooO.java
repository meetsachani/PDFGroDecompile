package oOOO0O0O.o0OOo0O;

import android.net.Uri;
import com.google.common.collect.ImmutableList;
import java.util.List;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;
import oOOO0O0O.o0Ooo.o00O0O;

/* renamed from: oOOO0O0O.o0OOo0O.OoooO  reason: case insensitive filesystem */
public abstract class C4176OoooO {
    public final String BsUTWEAMAI;
    public final List DxDJysLV5r;
    public final Uri HISPj7KHQ7;
    public final ImmutableList R7N8DF4OVS;
    public final String Wja3o2vx62;
    public final Object cWbN6pumKk;
    public final C4178OoooO00 eyd3OXAZgV;

    public C4176OoooO(Uri uri, String str, C4178OoooO00 ooooO00, List list, String str2, ImmutableList immutableList, Object obj) {
        this.HISPj7KHQ7 = uri;
        this.Wja3o2vx62 = str;
        this.eyd3OXAZgV = ooooO00;
        this.DxDJysLV5r = list;
        this.BsUTWEAMAI = str2;
        this.R7N8DF4OVS = immutableList;
        o00O0O builder = ImmutableList.builder();
        for (int i = 0; i < immutableList.size(); i++) {
            builder.OooooO0(new C4182OoooOOo(((C4182OoooOOo) immutableList.get(i)).HISPj7KHQ7()));
        }
        builder.OoooooO();
        this.cWbN6pumKk = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4176OoooO)) {
            return false;
        }
        C4176OoooO ooooO = (C4176OoooO) obj;
        return this.HISPj7KHQ7.equals(ooooO.HISPj7KHQ7) && C4650Oooo0o0.HISPj7KHQ7(this.Wja3o2vx62, ooooO.Wja3o2vx62) && C4650Oooo0o0.HISPj7KHQ7(this.eyd3OXAZgV, ooooO.eyd3OXAZgV) && C4650Oooo0o0.HISPj7KHQ7((Object) null, (Object) null) && this.DxDJysLV5r.equals(ooooO.DxDJysLV5r) && C4650Oooo0o0.HISPj7KHQ7(this.BsUTWEAMAI, ooooO.BsUTWEAMAI) && this.R7N8DF4OVS.equals(ooooO.R7N8DF4OVS) && C4650Oooo0o0.HISPj7KHQ7(this.cWbN6pumKk, ooooO.cWbN6pumKk);
    }

    public final int hashCode() {
        int hashCode = this.HISPj7KHQ7.hashCode() * 31;
        int i = 0;
        String str = this.Wja3o2vx62;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        C4178OoooO00 ooooO00 = this.eyd3OXAZgV;
        int hashCode3 = (this.DxDJysLV5r.hashCode() + ((hashCode2 + (ooooO00 == null ? 0 : ooooO00.hashCode())) * 961)) * 31;
        String str2 = this.BsUTWEAMAI;
        int hashCode4 = (this.R7N8DF4OVS.hashCode() + ((hashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31;
        Object obj = this.cWbN6pumKk;
        if (obj != null) {
            i = obj.hashCode();
        }
        return hashCode4 + i;
    }
}
