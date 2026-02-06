package oOOO0O0O.o0oo00oO;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o000OOo0.Wja3o2vx62;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.o00OoOo.C2516DxDJysLV5r;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.o0oOoO.C6368HISPj7KHQ7;
import oOOO0O0O.o0oOoOOo.C6378HISPj7KHQ7;
import oOOO0O0O.o0oOoOoO.C6399OooO0o;
import oOOO0O0O.oO0Ooooo.C8064SJowARcXwM;
import oOOO0O0O.oO0Ooooo.C8065Wja3o2vx62;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.o0oo00oO.DxDJysLV5r  reason: case insensitive filesystem */
public final class C6470DxDJysLV5r extends Dialog {
    private int currentDocumentPosition;
    private boolean isPasswordVisible;
    @Nullable
    private C6399OooO0o mBinding;
    @NotNull
    private final Function0<Unit> onProcessCancel;
    @NotNull
    private final Function1<ArrayList<MasterDocsEntity>, Unit> onProcessCompleted;
    @NotNull
    private final ArrayList<MasterDocsEntity> passwordProtectedDocuments;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C6470DxDJysLV5r(Context context, ArrayList arrayList, C2516DxDJysLV5r dxDJysLV5r, C6368HISPj7KHQ7 hISPj7KHQ7) {
        super(context);
        C8255OooO0o0.OooOOO0(context, "context");
        this.passwordProtectedDocuments = arrayList;
        this.onProcessCompleted = dxDJysLV5r;
        this.onProcessCancel = hISPj7KHQ7;
    }

    public static Unit HISPj7KHQ7(C6470DxDJysLV5r dxDJysLV5r, View view) {
        TransformationMethod transformationMethod;
        C8255OooO0o0.OooOOO0(view, "it");
        C6399OooO0o oooO0o = dxDJysLV5r.mBinding;
        if (oooO0o != null) {
            boolean z = !dxDJysLV5r.isPasswordVisible;
            dxDJysLV5r.isPasswordVisible = z;
            AppCompatImageView appCompatImageView = oooO0o.eyd3OXAZgV;
            if (z) {
                appCompatImageView.setImageResource(R.drawable.eye);
                transformationMethod = HideReturnsTransformationMethod.getInstance();
            } else {
                appCompatImageView.setImageResource(R.drawable.eyes_slash);
                transformationMethod = PasswordTransformationMethod.getInstance();
            }
            AppCompatEditText appCompatEditText = oooO0o.HISPj7KHQ7;
            appCompatEditText.setTransformationMethod(transformationMethod);
            Editable text = appCompatEditText.getText();
            if (text != null) {
                appCompatEditText.setSelection(text.length());
            }
        }
        return Unit.INSTANCE;
    }

    public static Unit Wja3o2vx62(C6470DxDJysLV5r dxDJysLV5r, View view) {
        C8255OooO0o0.OooOOO0(view, "it");
        dxDJysLV5r.dismiss();
        dxDJysLV5r.onProcessCancel.invoke();
        return Unit.INSTANCE;
    }

    public static Unit eyd3OXAZgV(C6470DxDJysLV5r dxDJysLV5r, View view) {
        String str;
        AppCompatEditText appCompatEditText;
        Editable text;
        C8255OooO0o0.OooOOO0(view, "it");
        C6399OooO0o oooO0o = dxDJysLV5r.mBinding;
        if (oooO0o == null || (appCompatEditText = oooO0o.HISPj7KHQ7) == null || (text = appCompatEditText.getText()) == null || (str = text.toString()) == null) {
            str = "";
        }
        MasterDocsEntity masterDocsEntity = (MasterDocsEntity) OooOO0.o0000O00(dxDJysLV5r.currentDocumentPosition, dxDJysLV5r.passwordProtectedDocuments);
        if (masterDocsEntity != null) {
            if (!C3595DxDJysLV5r.OooOOO0(str)) {
                dxDJysLV5r.DxDJysLV5r(dxDJysLV5r.getContext().getResources().getString(R.string.password_cannot_be_empty));
            } else {
                int i = C6378HISPj7KHQ7.HISPj7KHQ7;
                Context context = dxDJysLV5r.getContext();
                C8255OooO0o0.OooOO0o(context, "getContext(...)");
                if (C6378HISPj7KHQ7.OooOOo(context, masterDocsEntity.getFilePath(), str)) {
                    masterDocsEntity.setPassword(str);
                    int i2 = dxDJysLV5r.currentDocumentPosition + 1;
                    dxDJysLV5r.currentDocumentPosition = i2;
                    if (i2 < dxDJysLV5r.passwordProtectedDocuments.size()) {
                        MasterDocsEntity masterDocsEntity2 = dxDJysLV5r.passwordProtectedDocuments.get(dxDJysLV5r.currentDocumentPosition);
                        C8255OooO0o0.OooOO0o(masterDocsEntity2, "get(...)");
                        dxDJysLV5r.BsUTWEAMAI(masterDocsEntity2);
                    } else {
                        dxDJysLV5r.dismiss();
                        dxDJysLV5r.onProcessCompleted.invoke(dxDJysLV5r.passwordProtectedDocuments);
                    }
                } else {
                    dxDJysLV5r.DxDJysLV5r(dxDJysLV5r.getContext().getResources().getString(R.string.incorrect_password));
                }
            }
        }
        return Unit.INSTANCE;
    }

    public final void BsUTWEAMAI(MasterDocsEntity masterDocsEntity) {
        C6399OooO0o oooO0o = this.mBinding;
        if (oooO0o != null) {
            Context context = getContext();
            C8255OooO0o0.OooOO0o(context, "getContext(...)");
            int color = Wja3o2vx62.getColor(context, R.color.app_text_color);
            Context context2 = getContext();
            C8255OooO0o0.OooOO0o(context2, "getContext(...)");
            int color2 = Wja3o2vx62.getColor(context2, R.color.home_title_color);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            Object[] objArr = {new ForegroundColorSpan(color), new AbsoluteSizeSpan(getContext().getResources().getDimensionPixelSize(R.dimen._12sdp))};
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append(masterDocsEntity.getName());
            for (int i = 0; i < 2; i++) {
                spannableStringBuilder.setSpan(objArr[i], length, spannableStringBuilder.length(), 17);
            }
            spannableStringBuilder.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            Object[] objArr2 = {new ForegroundColorSpan(color2), new AbsoluteSizeSpan(getContext().getResources().getDimensionPixelSize(R.dimen._12sdp))};
            int length2 = spannableStringBuilder.length();
            spannableStringBuilder.append(getContext().getString(R.string.multiple_password_description));
            for (int i2 = 0; i2 < 2; i2++) {
                spannableStringBuilder.setSpan(objArr2[i2], length2, spannableStringBuilder.length(), 17);
            }
            oooO0o.OooO00o.setText(new SpannedString(spannableStringBuilder));
            Editable text = oooO0o.HISPj7KHQ7.getText();
            if (text != null) {
                text.clear();
            }
            LinearLayout linearLayout = oooO0o.DxDJysLV5r;
            C8255OooO0o0.OooOO0o(linearLayout, "llErrorTip");
            linearLayout.setVisibility(8);
            TextView textView = oooO0o.BsUTWEAMAI;
            textView.setVisibility(0);
            ArrayList<MasterDocsEntity> arrayList = this.passwordProtectedDocuments;
            ArrayList arrayList2 = new ArrayList();
            for (T next : arrayList) {
                MasterDocsEntity masterDocsEntity2 = (MasterDocsEntity) next;
                if (masterDocsEntity2.isProtected() && masterDocsEntity2.getPassword().length() == 0) {
                    arrayList2.add(next);
                }
            }
            int size = arrayList2.size();
            Context context3 = getContext();
            C8255OooO0o0.OooOO0o(context3, "getContext(...)");
            textView.setText("(" + size + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + C3607eyd3OXAZgV.OooOo0o(R.string.files, context3) + ")");
        }
    }

    public final void DxDJysLV5r(String str) {
        C6399OooO0o oooO0o = this.mBinding;
        if (oooO0o != null) {
            C5505OooOOO0.o0000OO0(oooO0o.R7N8DF4OVS).start();
            LinearLayout linearLayout = oooO0o.DxDJysLV5r;
            C8255OooO0o0.OooOO0o(linearLayout, "llErrorTip");
            linearLayout.setVisibility(0);
            oooO0o.OyIbF7L6XB.setText(str);
            AppCompatEditText appCompatEditText = oooO0o.HISPj7KHQ7;
            C8255OooO0o0.OooOO0o(appCompatEditText, "etPassword");
            C8065Wja3o2vx62.eyd3OXAZgV(appCompatEditText);
        }
    }

    public final void dismiss() {
        super.dismiss();
        this.mBinding = null;
    }

    public final void onCreate(Bundle bundle) {
        T t;
        AppCompatTextView appCompatTextView;
        AppCompatTextView appCompatTextView2;
        AppCompatTextView appCompatTextView3;
        AppCompatTextView appCompatTextView4;
        super.onCreate(bundle);
        Unit unit = null;
        View inflate = getLayoutInflater().inflate(R.layout.pdfprodialog_enter_password, (ViewGroup) null, false);
        int i = R.id.et_password;
        AppCompatEditText appCompatEditText = (AppCompatEditText) HISPj7KHQ7.OooOO0o(R.id.et_password, inflate);
        if (appCompatEditText != null) {
            i = R.id.imgDialogLine;
            View OooOO0o = HISPj7KHQ7.OooOO0o(R.id.imgDialogLine, inflate);
            if (OooOO0o != null) {
                i = R.id.iv_visible;
                AppCompatImageView appCompatImageView = (AppCompatImageView) HISPj7KHQ7.OooOO0o(R.id.iv_visible, inflate);
                if (appCompatImageView != null) {
                    i = R.id.layoutLinear;
                    if (((LinearLayoutCompat) HISPj7KHQ7.OooOO0o(R.id.layoutLinear, inflate)) != null) {
                        i = R.id.ll_error_tip;
                        LinearLayout linearLayout = (LinearLayout) HISPj7KHQ7.OooOO0o(R.id.ll_error_tip, inflate);
                        if (linearLayout != null) {
                            i = R.id.remainingItems;
                            TextView textView = (TextView) HISPj7KHQ7.OooOO0o(R.id.remainingItems, inflate);
                            if (textView != null) {
                                ConstraintLayout constraintLayout = (ConstraintLayout) inflate;
                                int i2 = R.id.tv_bt_negative;
                                AppCompatTextView appCompatTextView5 = (AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.tv_bt_negative, inflate);
                                if (appCompatTextView5 != null) {
                                    i2 = R.id.tv_bt_positive;
                                    AppCompatTextView appCompatTextView6 = (AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.tv_bt_positive, inflate);
                                    if (appCompatTextView6 != null) {
                                        i2 = R.id.tvError;
                                        AppCompatTextView appCompatTextView7 = (AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.tvError, inflate);
                                        if (appCompatTextView7 != null) {
                                            i2 = R.id.tv_hint;
                                            AppCompatTextView appCompatTextView8 = (AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.tv_hint, inflate);
                                            if (appCompatTextView8 != null) {
                                                i2 = R.id.tv_title;
                                                AppCompatTextView appCompatTextView9 = (AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.tv_title, inflate);
                                                if (appCompatTextView9 != null) {
                                                    this.mBinding = new C6399OooO0o(constraintLayout, appCompatEditText, OooOO0o, appCompatImageView, linearLayout, textView, constraintLayout, appCompatTextView5, appCompatTextView6, appCompatTextView7, appCompatTextView8, appCompatTextView9);
                                                    setContentView(constraintLayout);
                                                    setCanceledOnTouchOutside(false);
                                                    setCancelable(false);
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
                                                        window4.setDimAmount(0.5f);
                                                    }
                                                    if (getWindow() != null) {
                                                        Unit unit2 = Unit.INSTANCE;
                                                    }
                                                    C6399OooO0o oooO0o = this.mBinding;
                                                    if (oooO0o != null) {
                                                        this.isPasswordVisible = false;
                                                        AppCompatEditText appCompatEditText2 = oooO0o.HISPj7KHQ7;
                                                        appCompatEditText2.setInputType(128);
                                                        appCompatEditText2.setTransformationMethod(PasswordTransformationMethod.getInstance());
                                                        LinearLayout linearLayout2 = oooO0o.DxDJysLV5r;
                                                        C8255OooO0o0.OooOO0o(linearLayout2, "llErrorTip");
                                                        linearLayout2.setVisibility(8);
                                                    }
                                                    C6399OooO0o oooO0o2 = this.mBinding;
                                                    if (oooO0o2 != null) {
                                                        AppCompatImageView appCompatImageView2 = oooO0o2.eyd3OXAZgV;
                                                        C8255OooO0o0.OooOO0o(appCompatImageView2, "ivVisible");
                                                        com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(appCompatImageView2, new C6476eyd3OXAZgV(this, 0));
                                                        AppCompatTextView appCompatTextView10 = oooO0o2.SJowARcXwM;
                                                        C8255OooO0o0.OooOO0o(appCompatTextView10, "tvBtPositive");
                                                        com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(appCompatTextView10, new C6476eyd3OXAZgV(this, 1));
                                                        AppCompatTextView appCompatTextView11 = oooO0o2.cWbN6pumKk;
                                                        C8255OooO0o0.OooOO0o(appCompatTextView11, "tvBtNegative");
                                                        com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(appCompatTextView11, new C6476eyd3OXAZgV(this, 2));
                                                    }
                                                    C6399OooO0o oooO0o3 = this.mBinding;
                                                    if (!(oooO0o3 == null || (appCompatTextView4 = oooO0o3.OooO0O0) == null)) {
                                                        appCompatTextView4.setText(R.string.dialog_remove_password_tittle);
                                                    }
                                                    C6399OooO0o oooO0o4 = this.mBinding;
                                                    if (!(oooO0o4 == null || (appCompatTextView3 = oooO0o4.SJowARcXwM) == null)) {
                                                        appCompatTextView3.setText(R.string.unlock);
                                                    }
                                                    C6399OooO0o oooO0o5 = this.mBinding;
                                                    if (!(oooO0o5 == null || (appCompatTextView2 = oooO0o5.OooO00o) == null)) {
                                                        appCompatTextView2.setText(R.string.password_rquired);
                                                    }
                                                    C6399OooO0o oooO0o6 = this.mBinding;
                                                    if (!(oooO0o6 == null || (appCompatTextView = oooO0o6.OyIbF7L6XB) == null)) {
                                                        appCompatTextView.setText(R.string.dialog_password_invalid);
                                                    }
                                                    Iterator<T> it2 = this.passwordProtectedDocuments.iterator();
                                                    while (true) {
                                                        if (!it2.hasNext()) {
                                                            t = null;
                                                            break;
                                                        }
                                                        t = it2.next();
                                                        if (((MasterDocsEntity) t).isProtected()) {
                                                            break;
                                                        }
                                                    }
                                                    MasterDocsEntity masterDocsEntity = (MasterDocsEntity) t;
                                                    if (masterDocsEntity != null) {
                                                        BsUTWEAMAI(masterDocsEntity);
                                                        Window window5 = getWindow();
                                                        if (window5 != null) {
                                                            C6399OooO0o oooO0o7 = this.mBinding;
                                                            C8255OooO0o0.OooOO0(oooO0o7);
                                                            C8064SJowARcXwM.DxDJysLV5r(oooO0o7.R7N8DF4OVS, window5);
                                                            unit = Unit.INSTANCE;
                                                        }
                                                        if (unit != null) {
                                                            return;
                                                        }
                                                    }
                                                    dismiss();
                                                    return;
                                                }
                                            }
                                        }
                                    }
                                }
                                i = i2;
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i)));
    }
}
