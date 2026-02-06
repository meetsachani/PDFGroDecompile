package oOOO0O0O.o00O00;

import android.os.Bundle;
import oOOO0O0O.o00O00O.C1919OooOo0o;

public final class R7N8DF4OVS {
    private static final String FIELD_POSITION = Integer.toString(1, 36);
    private static final String FIELD_TEXT = Integer.toString(0, 36);
    public final String HISPj7KHQ7;
    public final int Wja3o2vx62;

    static {
        int i = C1919OooOo0o.HISPj7KHQ7;
    }

    public R7N8DF4OVS(String str, int i) {
        this.HISPj7KHQ7 = str;
        this.Wja3o2vx62 = i;
    }

    public static R7N8DF4OVS HISPj7KHQ7(Bundle bundle) {
        String string = bundle.getString(FIELD_TEXT);
        string.getClass();
        return new R7N8DF4OVS(string, bundle.getInt(FIELD_POSITION));
    }

    public final Bundle Wja3o2vx62() {
        Bundle bundle = new Bundle();
        bundle.putString(FIELD_TEXT, this.HISPj7KHQ7);
        bundle.putInt(FIELD_POSITION, this.Wja3o2vx62);
        return bundle;
    }
}
