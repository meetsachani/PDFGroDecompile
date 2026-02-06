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
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity;
import java.io.File;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.o0oOoo.C6412SJowARcXwM;
import oOOO0O0O.oO00Ooo.C7386Wja3o2vx62;
import oOOO0O0O.oO0Ooooo.C8064SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.o0oo00oO.OooO0Oo  reason: case insensitive filesystem */
public final class C6472OooO0Oo extends Dialog {
    private int Whare;
    @NotNull
    private final AppCompatImageView btnShowPassword;
    @NotNull
    private final AppCompatEditText edtPassword;
    @NotNull
    private LinearLayout llError;
    @Nullable
    private final C6412SJowARcXwM mListener;
    @NotNull
    private final MasterDocsEntity mPdfMode;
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
    public C6472OooO0Oo(int i, Context context, MasterDocsEntity masterDocsEntity, C6412SJowARcXwM sJowARcXwM) {
        super(context);
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(masterDocsEntity, "FileHolderModel");
        setContentView(R.layout.pdfprodialog_enter_password);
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
        this.mListener = sJowARcXwM;
        this.mPdfMode = masterDocsEntity;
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
        this.tvTittle.setText(R.string.dialog_remove_password_tittle);
        this.tv_bt_positive.setText(i != 0 ? R.string.remove : R.string.unlock);
        this.tvDes.setText(i != 0 ? R.string.dialog_remove_password_des : R.string.password_rquired);
        this.tvError.setText(R.string.dialog_password_invalid);
        View findViewById5 = findViewById(R.id.root);
        C8255OooO0o0.OooOO0O(findViewById5, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        ConstraintLayout constraintLayout = (ConstraintLayout) findViewById5;
        this.rootLayout = constraintLayout;
        View findViewById6 = findViewById(R.id.et_password);
        C8255OooO0o0.OooOO0O(findViewById6, "null cannot be cast to non-null type androidx.appcompat.widget.AppCompatEditText");
        AppCompatEditText appCompatEditText = (AppCompatEditText) findViewById6;
        this.edtPassword = appCompatEditText;
        appCompatEditText.setHint(R.string.dialog_remove_password_hint);
        View findViewById7 = findViewById(R.id.ll_error_tip);
        C8255OooO0o0.OooOO0O(findViewById7, "null cannot be cast to non-null type android.widget.LinearLayout");
        this.llError = (LinearLayout) findViewById7;
        appCompatEditText.setInputType(128);
        appCompatEditText.setTransformationMethod(new PasswordTransformationMethod());
        View findViewById8 = findViewById(R.id.iv_visible);
        C8255OooO0o0.OooOO0O(findViewById8, "null cannot be cast to non-null type androidx.appcompat.widget.AppCompatImageView");
        AppCompatImageView appCompatImageView = (AppCompatImageView) findViewById8;
        this.btnShowPassword = appCompatImageView;
        appCompatImageView.setOnClickListener(new OooO0OO(this, 0));
        View findViewById9 = findViewById(R.id.tv_bt_negative);
        if (findViewById9 != null) {
            findViewById9.setOnClickListener(new OooO0OO(this, 1));
        }
        View findViewById10 = findViewById(R.id.tv_bt_positive);
        if (findViewById10 != null) {
            findViewById10.setOnClickListener(new OooO0OO(this, 2));
        }
        Window window2 = getWindow();
        if (window2 != null) {
            C8064SJowARcXwM.DxDJysLV5r(constraintLayout, window2);
        }
    }

    public final void HISPj7KHQ7() {
        int i;
        boolean z = !this.showPass;
        this.showPass = z;
        if (z) {
            this.edtPassword.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
            i = R.drawable.eye;
        } else {
            this.edtPassword.setTransformationMethod(PasswordTransformationMethod.getInstance());
            i = R.drawable.eyes_slash;
        }
        this.btnShowPassword.setImageResource(i);
        Editable text = this.edtPassword.getText();
        if (text != null && !TextUtils.isEmpty(text.toString())) {
            this.edtPassword.setSelection(text.toString().length());
        }
    }

    public final void Wja3o2vx62() {
        if (this.edtPassword.getText() != null) {
            Editable text = this.edtPassword.getText();
            C8255OooO0o0.OooOO0(text);
            if (text.length() > 0) {
                try {
                    if (this.Whare == 1) {
                        C7386Wja3o2vx62.OooOOO(new File(this.mPdfMode.getFilePath()), String.valueOf(this.edtPassword.getText())).close();
                        C6412SJowARcXwM sJowARcXwM = this.mListener;
                        if (sJowARcXwM != null) {
                            sJowARcXwM.OyIbF7L6XB(String.valueOf(this.edtPassword.getText()));
                            dismiss();
                            return;
                        }
                        return;
                    }
                    C6412SJowARcXwM sJowARcXwM2 = this.mListener;
                    if (sJowARcXwM2 != null) {
                        sJowARcXwM2.OyIbF7L6XB(String.valueOf(this.edtPassword.getText()));
                        dismiss();
                        return;
                    }
                    return;
                } catch (Exception unused) {
                    C5505OooOOO0.o0000OO0(this.rootLayout).start();
                    this.llError.setVisibility(0);
                    return;
                }
            }
        }
        C5505OooOOO0.o0000OO0(this.rootLayout).start();
        this.tvError.setText(R.string.toast_please_set_password);
    }
}
