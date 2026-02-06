package androidx.preference;

import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.preference.Preference;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public class MultiSelectListPreference extends DialogPreference {
    private CharSequence[] mEntries;
    private CharSequence[] mEntryValues;
    private Set<String> mValues = new HashSet();

    public static class SavedState extends Preference.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Object();
        public final HashSet o0000OO0;

        public SavedState(Parcel parcel) {
            super(parcel);
            int readInt = parcel.readInt();
            HashSet hashSet = new HashSet();
            this.o0000OO0 = hashSet;
            String[] strArr = new String[readInt];
            parcel.readStringArray(strArr);
            Collections.addAll(hashSet, strArr);
        }

        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            HashSet hashSet = this.o0000OO0;
            parcel.writeInt(hashSet.size());
            parcel.writeStringArray((String[]) hashSet.toArray(new String[hashSet.size()]));
        }
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public MultiSelectListPreference(android.content.Context r4, android.util.AttributeSet r5) {
        /*
            r3 = this;
            r0 = 2130969056(0x7f0401e0, float:1.7546783E38)
            r1 = 16842897(0x1010091, float:2.3693964E-38)
            int r0 = oOOO0O0O.o000OOoO.C1448OooO0oo.HISPj7KHQ7(r4, r0, r1)
            r3.<init>(r4, r5, r0)
            java.util.HashSet r1 = new java.util.HashSet
            r1.<init>()
            r3.mValues = r1
            int[] r1 = oOOO0O0O.o00OOoo.C2332OooO0Oo.BsUTWEAMAI
            r2 = 0
            android.content.res.TypedArray r4 = r4.obtainStyledAttributes(r5, r1, r0, r2)
            r5 = 2
            java.lang.CharSequence[] r5 = r4.getTextArray(r5)
            if (r5 != 0) goto L_0x0026
            java.lang.CharSequence[] r5 = r4.getTextArray(r2)
        L_0x0026:
            r3.mEntries = r5
            r5 = 3
            java.lang.CharSequence[] r5 = r4.getTextArray(r5)
            if (r5 != 0) goto L_0x0034
            r5 = 1
            java.lang.CharSequence[] r5 = r4.getTextArray(r5)
        L_0x0034:
            r3.mEntryValues = r5
            r4.recycle()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.preference.MultiSelectListPreference.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    public final Object OooO0OO(TypedArray typedArray, int i) {
        CharSequence[] textArray = typedArray.getTextArray(i);
        HashSet hashSet = new HashSet();
        for (CharSequence charSequence : textArray) {
            hashSet.add(charSequence.toString());
        }
        return hashSet;
    }
}
