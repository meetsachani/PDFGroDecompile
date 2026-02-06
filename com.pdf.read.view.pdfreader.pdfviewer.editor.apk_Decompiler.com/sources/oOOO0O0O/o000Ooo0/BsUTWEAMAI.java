package oOOO0O0O.o000OOo0;

import android.content.LocusId;
import android.os.Build;
import android.text.TextUtils;
import com.ironsource.d9;
import oOOO0O0O.o000OOO.R7N8DF4OVS;

public final class BsUTWEAMAI {
    private final String mId;
    private final LocusId mWrapped;

    public BsUTWEAMAI(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.mId = str;
            if (Build.VERSION.SDK_INT >= 29) {
                this.mWrapped = R7N8DF4OVS.HISPj7KHQ7(str);
            } else {
                this.mWrapped = null;
            }
        } else {
            throw new IllegalArgumentException("id cannot be empty");
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || BsUTWEAMAI.class != obj.getClass()) {
            return false;
        }
        BsUTWEAMAI bsUTWEAMAI = (BsUTWEAMAI) obj;
        String str = this.mId;
        return str == null ? bsUTWEAMAI.mId == null : str.equals(bsUTWEAMAI.mId);
    }

    public final int hashCode() {
        String str = this.mId;
        return 31 + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LocusIdCompat[");
        int length = this.mId.length();
        sb.append(length + "_chars");
        sb.append(d9.i.e);
        return sb.toString();
    }
}
