package oOOO0O0O.o00O00;

import android.os.Bundle;
import android.text.SpannableString;
import android.text.Spanned;
import oOOO0O0O.o00O00O.C1919OooOo0o;

public abstract class DxDJysLV5r {
    private static final String FIELD_END_INDEX = Integer.toString(1, 36);
    private static final String FIELD_FLAGS = Integer.toString(2, 36);
    private static final String FIELD_PARAMS = Integer.toString(4, 36);
    private static final String FIELD_START_INDEX = Integer.toString(0, 36);
    private static final String FIELD_TYPE = Integer.toString(3, 36);
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private static final int HORIZONTAL_TEXT_IN_VERTICAL_CONTEXT = 3;
    private static final int RUBY = 1;
    private static final int TEXT_EMPHASIS = 2;
    private static final int UNKNOWN = -1;

    static {
        int i = C1919OooOo0o.HISPj7KHQ7;
    }

    public static Bundle HISPj7KHQ7(Spanned spanned, Object obj, int i, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        bundle2.putInt(FIELD_START_INDEX, spanned.getSpanStart(obj));
        bundle2.putInt(FIELD_END_INDEX, spanned.getSpanEnd(obj));
        bundle2.putInt(FIELD_FLAGS, spanned.getSpanFlags(obj));
        bundle2.putInt(FIELD_TYPE, i);
        if (bundle != null) {
            bundle2.putBundle(FIELD_PARAMS, bundle);
        }
        return bundle2;
    }

    public static void Wja3o2vx62(Bundle bundle, SpannableString spannableString) {
        int i = bundle.getInt(FIELD_START_INDEX);
        int i2 = bundle.getInt(FIELD_END_INDEX);
        int i3 = bundle.getInt(FIELD_FLAGS);
        int i4 = bundle.getInt(FIELD_TYPE, -1);
        Bundle bundle2 = bundle.getBundle(FIELD_PARAMS);
        if (i4 == 1) {
            bundle2.getClass();
            spannableString.setSpan(R7N8DF4OVS.HISPj7KHQ7(bundle2), i, i2, i3);
        } else if (i4 == 2) {
            bundle2.getClass();
            spannableString.setSpan(cWbN6pumKk.HISPj7KHQ7(bundle2), i, i2, i3);
        } else if (i4 == 3) {
            spannableString.setSpan(new Object(), i, i2, i3);
        }
    }
}
