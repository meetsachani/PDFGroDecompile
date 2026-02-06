package oOOO0O0O.oO000O0O;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moloco.sdk.acm.db.eyd3OXAZgV;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import kotlin.Unit;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.o0oo0OoO.C6600OooOo00;
import oOOO0O0O.o0oooooo.C7152OooO00o;
import oOOO0O0O.oO0Ooooo.C8064SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOoO.C8301R7N8DF4OVS;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO000O0O.OooO0oO  reason: case insensitive filesystem */
public final class C7201OooO0oO extends Dialog {
    @NotNull
    private final Context context;
    @Nullable
    private C7152OooO00o mBinding;
    @Nullable
    private OooO0o mListener;
    private int pageCount;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C7201OooO0oO(Context context2, OooO0o oooO0o, int i) {
        super(context2);
        C8255OooO0o0.OooOOO0(context2, "context");
        this.context = context2;
        this.mListener = oooO0o;
        this.pageCount = i;
    }

    /* JADX WARNING: type inference failed for: r2v0, types: [oOOO0O0O.oO0oOOoO.SJowARcXwM, oOOO0O0O.oO0oOOoO.R7N8DF4OVS] */
    public static Unit HISPj7KHQ7(C7152OooO00o oooO00o, C7201OooO0oO oooO0oO, View view) {
        C8255OooO0o0.OooOOO0(view, "it");
        String valueOf = String.valueOf(oooO00o.eyd3OXAZgV.getText());
        int i = oooO0oO.pageCount;
        if (!TextUtils.isEmpty(valueOf) && TextUtils.isDigitsOnly(valueOf)) {
            try {
                if (new C8301R7N8DF4OVS(1, i, 1).SJowARcXwM(Integer.parseInt(valueOf))) {
                    oooO0oO.dismiss();
                    OooO0o oooO0o = oooO0oO.mListener;
                    if (oooO0o != null) {
                        oooO0o.HISPj7KHQ7(Integer.parseInt(valueOf) - 1);
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        oooO00o.eyd3OXAZgV.setError(oooO0oO.context.getString(R.string.invalid_page_number));
        return Unit.INSTANCE;
    }

    public static void Wja3o2vx62(C7201OooO0oO oooO0oO) {
        InputMethodManager inputMethodManager = (InputMethodManager) oooO0oO.context.getSystemService("input_method");
        if (inputMethodManager != null) {
            C7152OooO00o oooO00o = oooO0oO.mBinding;
            inputMethodManager.showSoftInput(oooO00o != null ? oooO00o.eyd3OXAZgV : null, 0);
        }
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        View inflate = getLayoutInflater().inflate(R.layout.dialog_goto_page, (ViewGroup) null, false);
        int i = R.id.btnCancel;
        AppCompatTextView appCompatTextView = (AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.btnCancel, inflate);
        if (appCompatTextView != null) {
            i = R.id.btnOK;
            AppCompatTextView appCompatTextView2 = (AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.btnOK, inflate);
            if (appCompatTextView2 != null) {
                i = R.id.edtContent;
                AppCompatEditText appCompatEditText = (AppCompatEditText) HISPj7KHQ7.OooOO0o(R.id.edtContent, inflate);
                if (appCompatEditText != null) {
                    i = R.id.layoutLinear;
                    if (((LinearLayoutCompat) HISPj7KHQ7.OooOO0o(R.id.layoutLinear, inflate)) != null) {
                        i = R.id.tvTitleDialog;
                        if (((AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.tvTitleDialog, inflate)) != null) {
                            C7152OooO00o oooO00o = new C7152OooO00o((ConstraintLayout) inflate, appCompatTextView, appCompatTextView2, appCompatEditText);
                            this.mBinding = oooO00o;
                            ConstraintLayout HISPj7KHQ7 = oooO00o.HISPj7KHQ7();
                            if (HISPj7KHQ7 != null) {
                                setContentView(HISPj7KHQ7);
                            }
                            C7152OooO00o oooO00o2 = this.mBinding;
                            if (oooO00o2 != null) {
                                Window window = getWindow();
                                if (window != null) {
                                    window.setLayout(-1, -2);
                                }
                                Window window2 = getWindow();
                                if (window2 != null) {
                                    C3038OoooO.OooOO0o(window2, 0);
                                }
                                Window window3 = getWindow();
                                if (window3 != null) {
                                    window3.setGravity(80);
                                }
                                Window window4 = getWindow();
                                if (window4 != null) {
                                    C8064SJowARcXwM.DxDJysLV5r(oooO00o2.HISPj7KHQ7(), window4);
                                }
                                StringBuilder sb = new StringBuilder();
                                sb.append(this.context.getString(R.string.enter_page_number));
                                sb.append(" (1-");
                                String OooO0Oo = C2371HISPj7KHQ7.OooO0Oo(sb, this.pageCount, ')');
                                AppCompatEditText appCompatEditText2 = oooO00o2.eyd3OXAZgV;
                                appCompatEditText2.setHint(OooO0Oo);
                                AppCompatTextView appCompatTextView3 = oooO00o2.HISPj7KHQ7;
                                C8255OooO0o0.OooOO0o(appCompatTextView3, "btnCancel");
                                com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(appCompatTextView3, new eyd3OXAZgV(this, 20));
                                AppCompatTextView appCompatTextView4 = oooO00o2.Wja3o2vx62;
                                C8255OooO0o0.OooOO0o(appCompatTextView4, "btnOK");
                                com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(appCompatTextView4, new C7199OooO0Oo(1, oooO00o2, this));
                                appCompatEditText2.requestFocus();
                                appCompatEditText2.postDelayed(new C6600OooOo00((Object) this, 15), 500);
                                return;
                            }
                            return;
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i)));
    }

    public final void setOnDismissListener(DialogInterface.OnDismissListener onDismissListener) {
        super.setOnDismissListener(onDismissListener);
        this.mBinding = null;
    }
}
