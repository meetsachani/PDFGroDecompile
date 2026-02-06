package androidx.preference;

import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.preference.Preference;
import oOOO0O0O.o00OOoo.C2339Wja3o2vx62;

public class EditTextPreference extends DialogPreference {
    private C2339Wja3o2vx62 mOnBindEditTextListener;
    private String mText;

    public static class SavedState extends Preference.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Object();
        public final String o0000OO0;

        public SavedState(Parcel parcel) {
            super(parcel);
            this.o0000OO0 = parcel.readString();
        }

        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeString(this.o0000OO0);
        }
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public EditTextPreference(android.content.Context r4, android.util.AttributeSet r5) {
        /*
            r3 = this;
            r0 = 2130969094(0x7f040206, float:1.754686E38)
            r1 = 16842898(0x1010092, float:2.3693967E-38)
            int r0 = oOOO0O0O.o000OOoO.C1448OooO0oo.HISPj7KHQ7(r4, r0, r1)
            r3.<init>(r4, r5, r0)
            int[] r1 = oOOO0O0O.o00OOoo.C2332OooO0Oo.eyd3OXAZgV
            r2 = 0
            android.content.res.TypedArray r4 = r4.obtainStyledAttributes(r5, r1, r0, r2)
            boolean r5 = r4.getBoolean(r2, r2)
            boolean r5 = r4.getBoolean(r2, r5)
            if (r5 == 0) goto L_0x0025
            oOOO0O0O.o00OOoo.eyd3OXAZgV r5 = oOOO0O0O.o00OOoo.C2341eyd3OXAZgV.Wja3o2vx62()
            r3.OooO0o(r5)
        L_0x0025:
            r4.recycle()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.preference.EditTextPreference.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    public final Object OooO0OO(TypedArray typedArray, int i) {
        return typedArray.getString(i);
    }

    public final boolean OooO0oO() {
        return TextUtils.isEmpty(this.mText) || super.OooO0oO();
    }

    public final String OooO0oo() {
        return this.mText;
    }
}
