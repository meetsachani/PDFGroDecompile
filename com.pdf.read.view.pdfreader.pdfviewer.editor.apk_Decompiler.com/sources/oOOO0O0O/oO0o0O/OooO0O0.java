package oOOO0O0O.oO0O0O;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.EmptyList;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.C8335OooOOOo;
import org.jetbrains.annotations.NotNull;

public final class OooO0O0 {
    @NotNull
    private final List<OooO0OO> params;
    private final double quality;
    @NotNull
    private final String value;

    public OooO0O0(String str, List list) {
        Double d;
        Object obj;
        String Wja3o2vx62;
        Double OoooooO;
        C8255OooO0o0.OooOOO0(str, "value");
        C8255OooO0o0.OooOOO0(list, "params");
        this.value = str;
        this.params = list;
        Iterator it2 = list.iterator();
        while (true) {
            d = null;
            if (!it2.hasNext()) {
                obj = null;
                break;
            }
            obj = it2.next();
            if (C8255OooO0o0.OooO0o(((OooO0OO) obj).HISPj7KHQ7(), CampaignEx.JSON_KEY_AD_Q)) {
                break;
            }
        }
        OooO0OO oooO0OO = (OooO0OO) obj;
        double d2 = 1.0d;
        if (!(oooO0OO == null || (Wja3o2vx62 = oooO0OO.Wja3o2vx62()) == null || (OoooooO = C8335OooOOOo.OoooooO(Wja3o2vx62)) == null)) {
            double doubleValue = OoooooO.doubleValue();
            if (0.0d <= doubleValue && doubleValue <= 1.0d) {
                d = OoooooO;
            }
            if (d != null) {
                d2 = d.doubleValue();
            }
        }
        this.quality = d2;
    }

    public final List HISPj7KHQ7() {
        return this.params;
    }

    public final String Wja3o2vx62() {
        return this.value;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OooO0O0)) {
            return false;
        }
        OooO0O0 oooO0O0 = (OooO0O0) obj;
        return C8255OooO0o0.OooO0o(this.value, oooO0O0.value) && C8255OooO0o0.OooO0o(this.params, oooO0O0.params);
    }

    public final int hashCode() {
        return this.params.hashCode() + (this.value.hashCode() * 31);
    }

    public final String toString() {
        return "HeaderValue(value=" + this.value + ", params=" + this.params + ')';
    }

    public OooO0O0(String str) {
        this(str, EmptyList.INSTANCE);
    }
}
