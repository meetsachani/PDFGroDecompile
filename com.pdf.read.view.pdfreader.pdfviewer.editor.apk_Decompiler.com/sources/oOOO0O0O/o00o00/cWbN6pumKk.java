package oOOO0O0O.o00O00;

import android.os.Bundle;
import oOOO0O0O.o00O00O.C1919OooOo0o;

public final class cWbN6pumKk {
    private static final String FIELD_MARK_FILL = Integer.toString(1, 36);
    private static final String FIELD_MARK_SHAPE = Integer.toString(0, 36);
    private static final String FIELD_POSITION = Integer.toString(2, 36);
    public final int HISPj7KHQ7;
    public final int Wja3o2vx62;
    public final int eyd3OXAZgV;

    static {
        int i = C1919OooOo0o.HISPj7KHQ7;
    }

    public cWbN6pumKk(int i, int i2, int i3) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = i2;
        this.eyd3OXAZgV = i3;
    }

    public static cWbN6pumKk HISPj7KHQ7(Bundle bundle) {
        return new cWbN6pumKk(bundle.getInt(FIELD_MARK_SHAPE), bundle.getInt(FIELD_MARK_FILL), bundle.getInt(FIELD_POSITION));
    }

    public final Bundle Wja3o2vx62() {
        Bundle bundle = new Bundle();
        bundle.putInt(FIELD_MARK_SHAPE, this.HISPj7KHQ7);
        bundle.putInt(FIELD_MARK_FILL, this.Wja3o2vx62);
        bundle.putInt(FIELD_POSITION, this.eyd3OXAZgV);
        return bundle;
    }
}
