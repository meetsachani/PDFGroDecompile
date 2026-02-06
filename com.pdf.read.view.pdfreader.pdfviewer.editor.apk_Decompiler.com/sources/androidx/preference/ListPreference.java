package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import androidx.preference.Preference;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import oOOO0O0O.o000OOoO.C1448OooO0oo;
import oOOO0O0O.o00OOoo.C2327DxDJysLV5r;
import oOOO0O0O.o00OOoo.C2332OooO0Oo;

public class ListPreference extends DialogPreference {
    private static final String TAG = "ListPreference";
    private CharSequence[] mEntries;
    private CharSequence[] mEntryValues;
    private String mSummary;
    private String mValue;
    private boolean mValueSet;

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

    public ListPreference(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2332OooO0Oo.DxDJysLV5r, i, 0);
        CharSequence[] textArray = obtainStyledAttributes.getTextArray(2);
        this.mEntries = textArray == null ? obtainStyledAttributes.getTextArray(0) : textArray;
        CharSequence[] textArray2 = obtainStyledAttributes.getTextArray(3);
        this.mEntryValues = textArray2 == null ? obtainStyledAttributes.getTextArray(1) : textArray2;
        if (obtainStyledAttributes.getBoolean(4, obtainStyledAttributes.getBoolean(4, false))) {
            OooO0o(C2327DxDJysLV5r.Wja3o2vx62());
        }
        obtainStyledAttributes.recycle();
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, C2332OooO0Oo.R7N8DF4OVS, i, 0);
        String string = obtainStyledAttributes2.getString(33);
        this.mSummary = string == null ? obtainStyledAttributes2.getString(7) : string;
        obtainStyledAttributes2.recycle();
    }

    public final CharSequence DxDJysLV5r() {
        if (BsUTWEAMAI() != null) {
            return BsUTWEAMAI().HISPj7KHQ7(this);
        }
        Object OooO = OooO();
        CharSequence DxDJysLV5r = super.DxDJysLV5r();
        String str = this.mSummary;
        if (str == null) {
            return DxDJysLV5r;
        }
        if (OooO == null) {
            OooO = "";
        }
        String format = String.format(str, new Object[]{OooO});
        if (TextUtils.equals(format, DxDJysLV5r)) {
            return DxDJysLV5r;
        }
        Log.w(TAG, "Setting a summary with a String formatting marker is no longer supported. You should use a SummaryProvider instead.");
        return format;
    }

    public final CharSequence OooO() {
        int i;
        CharSequence[] charSequenceArr;
        CharSequence[] charSequenceArr2;
        String str = this.mValue;
        if (str != null && (charSequenceArr2 = this.mEntryValues) != null) {
            i = charSequenceArr2.length - 1;
            while (true) {
                if (i < 0) {
                    break;
                } else if (TextUtils.equals(this.mEntryValues[i].toString(), str)) {
                    break;
                } else {
                    i--;
                }
            }
        }
        i = -1;
        if (i < 0 || (charSequenceArr = this.mEntries) == null) {
            return null;
        }
        return charSequenceArr[i];
    }

    public final Object OooO0OO(TypedArray typedArray, int i) {
        return typedArray.getString(i);
    }

    public final CharSequence[] OooO0oo() {
        return this.mEntries;
    }

    public final CharSequence[] OooOO0() {
        return this.mEntryValues;
    }

    public final String OooOO0O() {
        return this.mValue;
    }

    public final void OooOO0o(String str) {
        boolean z = !TextUtils.equals(this.mValue, str);
        if (z || !this.mValueSet) {
            this.mValue = str;
            this.mValueSet = true;
            if (z) {
                OyIbF7L6XB();
            }
        }
    }

    public ListPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C1448OooO0oo.HISPj7KHQ7(context, R.attr.dialogPreferenceStyle, 16842897));
    }
}
