package oOOO0O0O.o0oOoOoo;

import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.view.View;
import android.widget.EditText;
import androidx.annotation.Nullable;
import com.facebook.cWbN6pumKk;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;

/* renamed from: oOOO0O0O.o0oOoOoo.OooOO0O  reason: case insensitive filesystem */
public final class C5635OooOO0O extends C5631OooO0o0 {
    @Nullable
    private EditText editText;
    private int iconResId = R.drawable.design_password_eye;
    private final View.OnClickListener onIconClickListener = new cWbN6pumKk(this, 23);

    public C5635OooOO0O(C5629OooO0Oo oooO0Oo, int i) {
        super(oooO0Oo);
        if (i != 0) {
            this.iconResId = i;
        }
    }

    public static void OooOO0O(C5635OooOO0O oooOO0O) {
        EditText editText2 = oooOO0O.editText;
        if (editText2 != null) {
            int selectionEnd = editText2.getSelectionEnd();
            EditText editText3 = oooOO0O.editText;
            if (editText3 == null || !(editText3.getTransformationMethod() instanceof PasswordTransformationMethod)) {
                oooOO0O.editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
            } else {
                oooOO0O.editText.setTransformationMethod((TransformationMethod) null);
            }
            if (selectionEnd >= 0) {
                oooOO0O.editText.setSelection(selectionEnd);
            }
            oooOO0O.OooO0oo();
        }
    }

    public final int DxDJysLV5r() {
        return this.iconResId;
    }

    public final void OooO() {
        EditText editText2 = this.editText;
        if (editText2 == null) {
            return;
        }
        if (editText2.getInputType() == 16 || editText2.getInputType() == 128 || editText2.getInputType() == 144 || editText2.getInputType() == 224) {
            this.editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
    }

    public final boolean OooO0O0() {
        return true;
    }

    public final boolean OooO0OO() {
        EditText editText2 = this.editText;
        return !(editText2 != null && (editText2.getTransformationMethod() instanceof PasswordTransformationMethod));
    }

    public final void OooO0Oo(EditText editText2) {
        this.editText = editText2;
        OooO0oo();
    }

    public final void OooOO0() {
        EditText editText2 = this.editText;
        if (editText2 != null) {
            editText2.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
    }

    public final View.OnClickListener R7N8DF4OVS() {
        return this.onIconClickListener;
    }

    public final void Wja3o2vx62() {
        OooO0oo();
    }

    public final int eyd3OXAZgV() {
        return R.string.password_toggle_content_description;
    }
}
