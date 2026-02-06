package oOOO0O0O.o00O000;

import android.os.Bundle;
import oOOO0O0O.o00O00O.C1919OooOo0o;

public final class OooOOO0 {
    private static final String FIELD_LANGUAGE_INDEX = Integer.toString(0, 36);
    private static final String FIELD_VALUE_INDEX = Integer.toString(1, 36);
    public final String HISPj7KHQ7;
    public final String Wja3o2vx62;

    static {
        int i = C1919OooOo0o.HISPj7KHQ7;
    }

    public OooOOO0(String str, String str2) {
        this.HISPj7KHQ7 = C1919OooOo0o.OooOo0o(str);
        this.Wja3o2vx62 = str2;
    }

    public static OooOOO0 HISPj7KHQ7(Bundle bundle) {
        String string = bundle.getString(FIELD_LANGUAGE_INDEX);
        String string2 = bundle.getString(FIELD_VALUE_INDEX);
        string2.getClass();
        return new OooOOO0(string, string2);
    }

    public final Bundle Wja3o2vx62() {
        Bundle bundle = new Bundle();
        String str = this.HISPj7KHQ7;
        if (str != null) {
            bundle.putString(FIELD_LANGUAGE_INDEX, str);
        }
        bundle.putString(FIELD_VALUE_INDEX, this.Wja3o2vx62);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || OooOOO0.class != obj.getClass()) {
            return false;
        }
        OooOOO0 oooOOO0 = (OooOOO0) obj;
        return C1919OooOo0o.HISPj7KHQ7(this.HISPj7KHQ7, oooOOO0.HISPj7KHQ7) && C1919OooOo0o.HISPj7KHQ7(this.Wja3o2vx62, oooOOO0.Wja3o2vx62);
    }

    public final int hashCode() {
        int hashCode = this.Wja3o2vx62.hashCode() * 31;
        String str = this.HISPj7KHQ7;
        return hashCode + (str != null ? str.hashCode() : 0);
    }
}
