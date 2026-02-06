package oOOO0O0O.oO000O0O;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.itextpdf.text.xml.xmp.PdfSchema;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import kotlin.Unit;
import oOOO0O0O.Oooo0.DxDJysLV5r;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.o00o000o.C2695HISPj7KHQ7;
import oOOO0O0O.o0OOOo0o.C4056HISPj7KHQ7;
import oOOO0O0O.o0oooo0O.C7134Wja3o2vx62;
import oOOO0O0O.o0oooooo.C7160OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO000O0O.OooOo0  reason: case insensitive filesystem */
public final class C7208OooOo0 extends C7134Wja3o2vx62 {
    @Nullable
    private final DxDJysLV5r defaultSetLauncher;
    @NotNull
    private final FragmentActivity mContext;

    public C7208OooOo0(FragmentActivity fragmentActivity, DxDJysLV5r dxDJysLV5r) {
        super(fragmentActivity);
        this.mContext = fragmentActivity;
        this.defaultSetLauncher = dxDJysLV5r;
    }

    public static Unit OooO(C7208OooOo0 oooOo0, String str, String str2) {
        C8255OooO0o0.OooOOO0(str, "mimeType");
        C8255OooO0o0.OooOOO0(str2, "packageName");
        FragmentActivity fragmentActivity = oooOo0.mContext;
        DxDJysLV5r dxDJysLV5r = oooOo0.defaultSetLauncher;
        C8255OooO0o0.OooOOO0(fragmentActivity, "activity");
        new OooOOO(fragmentActivity, PdfSchema.DEFAULT_XPATH_ID, str2, dxDJysLV5r).show();
        return Unit.INSTANCE;
    }

    public static Unit OooO0oo(C7208OooOo0 oooOo0, View view) {
        C8255OooO0o0.OooOOO0(view, "it");
        C8259OooOO0O.OooooO0(oooOo0.mContext, PdfSchema.DEFAULT_XPATH_ID, new C4056HISPj7KHQ7(oooOo0, 9));
        oooOo0.dismiss();
        return Unit.INSTANCE;
    }

    public final C2695HISPj7KHQ7 OooO0o0() {
        View inflate = getLayoutInflater().inflate(R.layout.dialog_set_default_dialog, (ViewGroup) null, false);
        ConstraintLayout constraintLayout = (ConstraintLayout) inflate;
        int i = R.id.clSetAsDefault;
        if (((ConstraintLayout) HISPj7KHQ7.OooOO0o(R.id.clSetAsDefault, inflate)) != null) {
            i = R.id.clSetAsDefaultHint;
            if (((ConstraintLayout) HISPj7KHQ7.OooOO0o(R.id.clSetAsDefaultHint, inflate)) != null) {
                i = R.id.clStepOne;
                if (((ConstraintLayout) HISPj7KHQ7.OooOO0o(R.id.clStepOne, inflate)) != null) {
                    i = R.id.clStepTwo;
                    if (((ConstraintLayout) HISPj7KHQ7.OooOO0o(R.id.clStepTwo, inflate)) != null) {
                        i = R.id.imgDialogLine;
                        View OooOO0o = HISPj7KHQ7.OooOO0o(R.id.imgDialogLine, inflate);
                        if (OooOO0o != null) {
                            i = R.id.imgFileCorrupted;
                            if (((AppCompatImageView) HISPj7KHQ7.OooOO0o(R.id.imgFileCorrupted, inflate)) != null) {
                                i = R.id.ivPdfList;
                                if (((AppCompatImageView) HISPj7KHQ7.OooOO0o(R.id.ivPdfList, inflate)) != null) {
                                    i = R.id.tvOk;
                                    AppCompatTextView appCompatTextView = (AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.tvOk, inflate);
                                    if (appCompatTextView != null) {
                                        i = R.id.tvSetAsDefault;
                                        AppCompatTextView appCompatTextView2 = (AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.tvSetAsDefault, inflate);
                                        if (appCompatTextView2 != null) {
                                            i = R.id.tvStepOne;
                                            if (((AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.tvStepOne, inflate)) != null) {
                                                i = R.id.tvStepOneText;
                                                if (((AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.tvStepOneText, inflate)) != null) {
                                                    i = R.id.tvStepTwo;
                                                    if (((AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.tvStepTwo, inflate)) != null) {
                                                        i = R.id.tvStepTwoText;
                                                        if (((AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.tvStepTwoText, inflate)) != null) {
                                                            i = R.id.tvSubTitle;
                                                            if (((TextView) HISPj7KHQ7.OooOO0o(R.id.tvSubTitle, inflate)) != null) {
                                                                i = R.id.tvTitle;
                                                                if (((TextView) HISPj7KHQ7.OooOO0o(R.id.tvTitle, inflate)) != null) {
                                                                    return new C7160OooOO0(OooOO0o, appCompatTextView, appCompatTextView2, constraintLayout);
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i)));
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C7160OooOO0 oooOO0 = (C7160OooOO0) OooO0o();
        if (oooOO0 != null) {
            AppCompatTextView appCompatTextView = oooOO0.Wja3o2vx62;
            C8255OooO0o0.OooOO0o(appCompatTextView, "tvOk");
            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(appCompatTextView, new OooOo00(this, 0));
            AppCompatTextView appCompatTextView2 = oooOO0.eyd3OXAZgV;
            C8255OooO0o0.OooOO0o(appCompatTextView2, "tvSetAsDefault");
            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(appCompatTextView2, new OooOo00(this, 1));
        }
    }
}
