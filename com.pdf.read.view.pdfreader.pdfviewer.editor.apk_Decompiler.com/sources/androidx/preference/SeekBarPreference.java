package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.preference.Preference;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import oOOO0O0O.o00OOoo.C2332OooO0Oo;
import oOOO0O0O.o00OOoo.C2333OooO0o0;
import oOOO0O0O.o00OOoo.OooO0o;

public class SeekBarPreference extends Preference {
    private static final String TAG = "SeekBarPreference";
    private int mMax;
    private final SeekBar.OnSeekBarChangeListener mSeekBarChangeListener = new C2333OooO0o0(this);
    private int mSeekBarIncrement;
    private final View.OnKeyListener mSeekBarKeyListener = new OooO0o(this, 0);
    private TextView mSeekBarValueTextView;
    private boolean mShowSeekBarValue;
    public final int o0000OO;
    public int o0000OO0;
    public boolean o0000OOO;
    public final boolean o0000OOo;
    public final boolean o0000Oo0;

    public static class SavedState extends Preference.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Object();
        public final int o0000OO;
        public final int o0000OO0;
        public final int o0000OOO;

        public SavedState(Parcel parcel) {
            super(parcel);
            this.o0000OO0 = parcel.readInt();
            this.o0000OO = parcel.readInt();
            this.o0000OOO = parcel.readInt();
        }

        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.o0000OO0);
            parcel.writeInt(this.o0000OO);
            parcel.writeInt(this.o0000OOO);
        }
    }

    public SeekBarPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.seekBarPreferenceStyle);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2332OooO0Oo.OyIbF7L6XB, R.attr.seekBarPreferenceStyle, 0);
        int i = obtainStyledAttributes.getInt(3, 0);
        this.o0000OO = i;
        int i2 = obtainStyledAttributes.getInt(1, 100);
        i2 = i2 < i ? i : i2;
        if (i2 != this.mMax) {
            this.mMax = i2;
        }
        int i3 = obtainStyledAttributes.getInt(4, 0);
        if (i3 != this.mSeekBarIncrement) {
            this.mSeekBarIncrement = Math.min(this.mMax - i, Math.abs(i3));
        }
        this.o0000OOo = obtainStyledAttributes.getBoolean(2, true);
        this.mShowSeekBarValue = obtainStyledAttributes.getBoolean(5, false);
        this.o0000Oo0 = obtainStyledAttributes.getBoolean(6, false);
        obtainStyledAttributes.recycle();
    }

    public final void OooO(int i) {
        TextView textView = this.mSeekBarValueTextView;
        if (textView != null) {
            textView.setText(String.valueOf(i));
        }
    }

    public final Object OooO0OO(TypedArray typedArray, int i) {
        return Integer.valueOf(typedArray.getInt(i, 0));
    }

    public final void OooO0oo(SeekBar seekBar) {
        int progress = seekBar.getProgress();
        int i = this.o0000OO;
        int i2 = progress + i;
        int i3 = this.o0000OO0;
        if (i2 != i3) {
            if (i2 >= i) {
                i = i2;
            }
            int i4 = this.mMax;
            if (i > i4) {
                i = i4;
            }
            if (i != i3) {
                this.o0000OO0 = i;
                OooO(i);
            }
        }
    }
}
