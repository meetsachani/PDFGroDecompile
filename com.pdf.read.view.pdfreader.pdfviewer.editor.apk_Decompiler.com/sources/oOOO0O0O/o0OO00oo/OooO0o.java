package oOOO0O0O.o0oo00oO;

import android.app.Dialog;
import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.grow.commondata.utils.HISPj7KHQ7;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.o0oOoo.C6412SJowARcXwM;
import oOOO0O0O.o0oooOoO.C7041OooO0O0;
import oOOO0O0O.oO0Ooooo.C8064SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class OooO0o extends Dialog {
    @NotNull
    private final AppCompatImageView btnShowPassword;
    @NotNull
    private final AppCompatEditText edtPassword;
    @NotNull
    private LinearLayout llError;
    @Nullable
    private final C6412SJowARcXwM mListener;
    @NotNull
    private final ConstraintLayout rootLayout;
    private boolean showPass;
    @NotNull
    private TextView tvDes;
    @NotNull
    private TextView tvError;
    @NotNull
    private TextView tvTittle;
    @NotNull
    private TextView tv_bt_positive;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public OooO0o(Context context, C7041OooO0O0 oooO0O0) {
        super(context);
        C8255OooO0o0.OooOOO0(context, "context");
        setContentView(R.layout.pdfprodialog_enter_password);
        this.mListener = oooO0O0;
        View findViewById = findViewById(R.id.tv_title);
        C8255OooO0o0.OooOO0O(findViewById, "null cannot be cast to non-null type android.widget.TextView");
        this.tvTittle = (TextView) findViewById;
        View findViewById2 = findViewById(R.id.tv_bt_positive);
        C8255OooO0o0.OooOO0O(findViewById2, "null cannot be cast to non-null type android.widget.TextView");
        this.tv_bt_positive = (TextView) findViewById2;
        View findViewById3 = findViewById(R.id.tv_hint);
        C8255OooO0o0.OooOO0O(findViewById3, "null cannot be cast to non-null type android.widget.TextView");
        this.tvDes = (TextView) findViewById3;
        View findViewById4 = findViewById(R.id.tvError);
        C8255OooO0o0.OooOO0O(findViewById4, "null cannot be cast to non-null type android.widget.TextView");
        this.tvError = (TextView) findViewById4;
        this.tvTittle.setText(R.string.str_set_password);
        this.tvDes.setText(R.string.str_set_password_des);
        this.tvError.setText(R.string.toast_please_set_password);
        this.tv_bt_positive.setText(R.string.lock);
        View findViewById5 = findViewById(R.id.root);
        C8255OooO0o0.OooOO0O(findViewById5, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        ConstraintLayout constraintLayout = (ConstraintLayout) findViewById5;
        this.rootLayout = constraintLayout;
        View findViewById6 = findViewById(R.id.et_password);
        C8255OooO0o0.OooOO0O(findViewById6, "null cannot be cast to non-null type androidx.appcompat.widget.AppCompatEditText");
        AppCompatEditText appCompatEditText = (AppCompatEditText) findViewById6;
        this.edtPassword = appCompatEditText;
        View findViewById7 = findViewById(R.id.ll_error_tip);
        C8255OooO0o0.OooOO0O(findViewById7, "null cannot be cast to non-null type android.widget.LinearLayout");
        this.llError = (LinearLayout) findViewById7;
        appCompatEditText.setInputType(128);
        appCompatEditText.setTransformationMethod(new PasswordTransformationMethod());
        View findViewById8 = findViewById(R.id.iv_visible);
        C8255OooO0o0.OooOO0O(findViewById8, "null cannot be cast to non-null type androidx.appcompat.widget.AppCompatImageView");
        AppCompatImageView appCompatImageView = (AppCompatImageView) findViewById8;
        this.btnShowPassword = appCompatImageView;
        Window window = getWindow();
        if (window != null) {
            window.setLayout(-1, -2);
        }
        if (window != null) {
            C3038OoooO.OooOO0o(window, 0);
        }
        if (window != null) {
            window.setGravity(80);
        }
        if (window != null) {
            window.setDimAmount(0.5f);
        }
        appCompatImageView.setOnClickListener(new C6473OooO0o0(this, 0));
        View findViewById9 = findViewById(R.id.tv_bt_negative);
        if (findViewById9 != null) {
            findViewById9.setOnClickListener(new C6473OooO0o0(this, 1));
        }
        View findViewById10 = findViewById(R.id.tv_bt_positive);
        if (findViewById10 != null) {
            findViewById10.setOnClickListener(new C6473OooO0o0(this, 2));
        }
        Window window2 = getWindow();
        if (window2 != null) {
            C8064SJowARcXwM.DxDJysLV5r(constraintLayout, window2);
        }
    }

    public static void HISPj7KHQ7(OooO0o oooO0o) {
        int i;
        boolean z = !oooO0o.showPass;
        oooO0o.showPass = z;
        if (z) {
            oooO0o.edtPassword.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
            i = R.drawable.eye;
        } else {
            oooO0o.edtPassword.setTransformationMethod(PasswordTransformationMethod.getInstance());
            i = R.drawable.eyes_slash;
        }
        oooO0o.btnShowPassword.setImageResource(i);
        Editable text = oooO0o.edtPassword.getText();
        if (text != null && !TextUtils.isEmpty(text.toString())) {
            oooO0o.edtPassword.setSelection(text.toString().length());
        }
    }

    public static void Wja3o2vx62(OooO0o oooO0o) {
        if (oooO0o.edtPassword.getText() != null) {
            Editable text = oooO0o.edtPassword.getText();
            C8255OooO0o0.OooOO0(text);
            if (text.length() > 0) {
                C6412SJowARcXwM sJowARcXwM = oooO0o.mListener;
                if (sJowARcXwM != null) {
                    sJowARcXwM.OyIbF7L6XB(String.valueOf(oooO0o.edtPassword.getText()));
                    oooO0o.dismiss();
                    return;
                }
                return;
            }
        }
        C5505OooOOO0.o0000OO0(oooO0o.rootLayout).start();
        HISPj7KHQ7.DxDJysLV5r(oooO0o.llError);
    }
}
