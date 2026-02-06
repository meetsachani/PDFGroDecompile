package oOOO0O0O.oO000O0O;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moloco.sdk.acm.db.eyd3OXAZgV;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import kotlin.Unit;
import oOOO0O0O.o0oooooo.C7186Wja3o2vx62;
import oOOO0O0O.oO000O0.HISPj7KHQ7;
import oOOO0O0O.oO0Ooooo.C8064SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO000O0O.OooOO0o  reason: case insensitive filesystem */
public final class C7203OooOO0o extends Dialog {
    @Nullable
    private C7186Wja3o2vx62 mBinding;
    @Nullable
    private final HISPj7KHQ7 mListener;
    @Nullable
    private final String oldName;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C7203OooOO0o(Context context, String str, HISPj7KHQ7 hISPj7KHQ7) {
        super(context);
        C8255OooO0o0.OooOOO0(context, "context");
        this.oldName = str;
        this.mListener = hISPj7KHQ7;
    }

    public static Unit HISPj7KHQ7(C7203OooOO0o oooOO0o, C7186Wja3o2vx62 wja3o2vx62) {
        boolean equals = TextUtils.equals(oooOO0o.oldName, String.valueOf(wja3o2vx62.eyd3OXAZgV.getText()));
        AppCompatEditText appCompatEditText = wja3o2vx62.eyd3OXAZgV;
        if (equals) {
            appCompatEditText.setError(oooOO0o.getContext().getString(R.string.same_name));
        } else if (C8259OooOO0O.Oooo(String.valueOf(appCompatEditText.getText()))) {
            HISPj7KHQ7 hISPj7KHQ7 = oooOO0o.mListener;
            if (hISPj7KHQ7 != null) {
                hISPj7KHQ7.HISPj7KHQ7(String.valueOf(appCompatEditText.getText()));
                oooOO0o.dismiss();
            }
        } else {
            appCompatEditText.setError(oooOO0o.getContext().getString(R.string.invalid_characters));
        }
        return Unit.INSTANCE;
    }

    public final void onCreate(Bundle bundle) {
        ConstraintLayout HISPj7KHQ7;
        Window window;
        super.onCreate(bundle);
        View inflate = getLayoutInflater().inflate(R.layout.bottom_dialog_rename, (ViewGroup) null, false);
        int i = R.id.btnCancel;
        AppCompatTextView appCompatTextView = (AppCompatTextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.btnCancel, inflate);
        if (appCompatTextView != null) {
            i = R.id.btnOK;
            AppCompatTextView appCompatTextView2 = (AppCompatTextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.btnOK, inflate);
            if (appCompatTextView2 != null) {
                i = R.id.edtContent;
                AppCompatEditText appCompatEditText = (AppCompatEditText) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.edtContent, inflate);
                if (appCompatEditText != null) {
                    i = R.id.imgDialogLine;
                    View OooOO0o = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.imgDialogLine, inflate);
                    if (OooOO0o != null) {
                        i = R.id.layoutConstraint;
                        if (((ConstraintLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.layoutConstraint, inflate)) != null) {
                            i = R.id.layoutLinear;
                            if (((LinearLayoutCompat) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.layoutLinear, inflate)) != null) {
                                i = R.id.tvTitleDialog;
                                if (((AppCompatTextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.tvTitleDialog, inflate)) != null) {
                                    C7186Wja3o2vx62 wja3o2vx62 = new C7186Wja3o2vx62((ConstraintLayout) inflate, appCompatTextView, appCompatTextView2, appCompatEditText, OooOO0o);
                                    this.mBinding = wja3o2vx62;
                                    ConstraintLayout HISPj7KHQ72 = wja3o2vx62.HISPj7KHQ7();
                                    if (HISPj7KHQ72 != null) {
                                        setContentView(HISPj7KHQ72);
                                        C7186Wja3o2vx62 wja3o2vx622 = this.mBinding;
                                        if (wja3o2vx622 != null) {
                                            String str = this.oldName;
                                            AppCompatEditText appCompatEditText2 = wja3o2vx622.eyd3OXAZgV;
                                            appCompatEditText2.setText(str);
                                            appCompatEditText2.setSelectAllOnFocus(true);
                                            AppCompatTextView appCompatTextView3 = wja3o2vx622.HISPj7KHQ7;
                                            C8255OooO0o0.OooOO0o(appCompatTextView3, "btnCancel");
                                            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(appCompatTextView3, new eyd3OXAZgV(this, 22));
                                            AppCompatTextView appCompatTextView4 = wja3o2vx622.Wja3o2vx62;
                                            C8255OooO0o0.OooOO0o(appCompatTextView4, "btnOK");
                                            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(appCompatTextView4, new C7199OooO0Oo(2, this, wja3o2vx622));
                                        }
                                        C7186Wja3o2vx62 wja3o2vx623 = this.mBinding;
                                        if (!(wja3o2vx623 == null || (HISPj7KHQ7 = wja3o2vx623.HISPj7KHQ7()) == null || (window = getWindow()) == null)) {
                                            C8064SJowARcXwM.DxDJysLV5r(HISPj7KHQ7, window);
                                        }
                                        Window window2 = getWindow();
                                        if (window2 != null) {
                                            window2.setLayout(-1, -2);
                                            window2.setBackgroundDrawable(new ColorDrawable(0));
                                            window2.setGravity(80);
                                            window2.setDimAmount(0.5f);
                                        }
                                        Window window3 = getWindow();
                                        if (window3 != null) {
                                            C8064SJowARcXwM.DxDJysLV5r(HISPj7KHQ72, window3);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i)));
    }

    public final void onStart() {
        AppCompatEditText appCompatEditText;
        super.onStart();
        C7186Wja3o2vx62 wja3o2vx62 = this.mBinding;
        if (wja3o2vx62 != null && (appCompatEditText = wja3o2vx62.eyd3OXAZgV) != null) {
            appCompatEditText.requestFocus();
            appCompatEditText.postDelayed(new OooOO0O(0, this, appCompatEditText), 100);
        }
    }
}
