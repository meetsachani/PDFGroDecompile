package oOOO0O0O.OoooO0;

import android.content.res.TypedArray;
import android.text.InputFilter;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.widget.TextView;
import oOOO0O0O.Oooo0OO.C0615HISPj7KHQ7;
import oOOO0O0O.o000ooO0.C1812OooO0o0;

/* renamed from: oOOO0O0O.OoooO0.OooOOo  reason: case insensitive filesystem */
public final class C0679OooOOo {
    private final C1812OooO0o0 mEmojiTextViewHelper;
    private final TextView mView;

    public C0679OooOOo(TextView textView) {
        this.mView = textView;
        this.mEmojiTextViewHelper = new C1812OooO0o0(textView);
    }

    public final void BsUTWEAMAI(boolean z) {
        this.mEmojiTextViewHelper.DxDJysLV5r(z);
    }

    public final void DxDJysLV5r(boolean z) {
        this.mEmojiTextViewHelper.eyd3OXAZgV(z);
    }

    public final InputFilter[] HISPj7KHQ7(InputFilter[] inputFilterArr) {
        return this.mEmojiTextViewHelper.HISPj7KHQ7(inputFilterArr);
    }

    public final TransformationMethod R7N8DF4OVS(TransformationMethod transformationMethod) {
        return this.mEmojiTextViewHelper.BsUTWEAMAI(transformationMethod);
    }

    public final boolean Wja3o2vx62() {
        return this.mEmojiTextViewHelper.Wja3o2vx62();
    }

    /* JADX INFO: finally extract failed */
    public final void eyd3OXAZgV(AttributeSet attributeSet, int i) {
        TypedArray obtainStyledAttributes = this.mView.getContext().obtainStyledAttributes(attributeSet, C0615HISPj7KHQ7.OyIbF7L6XB, i, 0);
        try {
            boolean z = true;
            if (obtainStyledAttributes.hasValue(14)) {
                z = obtainStyledAttributes.getBoolean(14, true);
            }
            obtainStyledAttributes.recycle();
            BsUTWEAMAI(z);
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }
}
