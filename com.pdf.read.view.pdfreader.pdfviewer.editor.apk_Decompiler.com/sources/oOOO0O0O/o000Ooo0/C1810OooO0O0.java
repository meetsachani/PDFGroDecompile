package oOOO0O0O.o000ooO0;

import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.SparseArray;
import android.widget.TextView;

/* renamed from: oOOO0O0O.o000ooO0.OooO0O0  reason: case insensitive filesystem */
public final class C1810OooO0O0 extends OooO0OO {
    private final C1817SJowARcXwM mEmojiInputFilter;
    private boolean mEnabled = true;
    private final TextView mTextView;

    public C1810OooO0O0(TextView textView) {
        this.mTextView = textView;
        this.mEmojiInputFilter = new C1817SJowARcXwM(textView);
    }

    public final TransformationMethod BsUTWEAMAI(TransformationMethod transformationMethod) {
        return this.mEnabled ? (!(transformationMethod instanceof C1814OooO0oo) && !(transformationMethod instanceof PasswordTransformationMethod)) ? new C1814OooO0oo(transformationMethod) : transformationMethod : transformationMethod instanceof C1814OooO0oo ? ((C1814OooO0oo) transformationMethod).HISPj7KHQ7() : transformationMethod;
    }

    public final void DxDJysLV5r(boolean z) {
        this.mEnabled = z;
        this.mTextView.setTransformationMethod(BsUTWEAMAI(this.mTextView.getTransformationMethod()));
        this.mTextView.setFilters(HISPj7KHQ7(this.mTextView.getFilters()));
    }

    public final InputFilter[] HISPj7KHQ7(InputFilter[] inputFilterArr) {
        if (!this.mEnabled) {
            SparseArray sparseArray = new SparseArray(1);
            for (int i = 0; i < inputFilterArr.length; i++) {
                InputFilter inputFilter = inputFilterArr[i];
                if (inputFilter instanceof C1817SJowARcXwM) {
                    sparseArray.put(i, inputFilter);
                }
            }
            if (sparseArray.size() == 0) {
                return inputFilterArr;
            }
            int length = inputFilterArr.length;
            InputFilter[] inputFilterArr2 = new InputFilter[(inputFilterArr.length - sparseArray.size())];
            int i2 = 0;
            for (int i3 = 0; i3 < length; i3++) {
                if (sparseArray.indexOfKey(i3) < 0) {
                    inputFilterArr2[i2] = inputFilterArr[i3];
                    i2++;
                }
            }
            return inputFilterArr2;
        }
        for (C1817SJowARcXwM sJowARcXwM : inputFilterArr) {
            if (sJowARcXwM == this.mEmojiInputFilter) {
                return inputFilterArr;
            }
        }
        InputFilter[] inputFilterArr3 = new InputFilter[(inputFilterArr.length + 1)];
        System.arraycopy(inputFilterArr, 0, inputFilterArr3, 0, r0);
        inputFilterArr3[r0] = this.mEmojiInputFilter;
        return inputFilterArr3;
    }

    public final void R7N8DF4OVS(boolean z) {
        this.mEnabled = z;
    }

    public final boolean Wja3o2vx62() {
        return this.mEnabled;
    }

    public final void eyd3OXAZgV(boolean z) {
        if (z) {
            this.mTextView.setTransformationMethod(BsUTWEAMAI(this.mTextView.getTransformationMethod()));
        }
    }
}
