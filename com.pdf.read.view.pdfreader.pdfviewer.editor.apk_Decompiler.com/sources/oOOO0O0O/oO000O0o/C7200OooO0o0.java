package oOOO0O0O.oO000O0O;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Looper;
import android.text.Editable;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AlphaAnimation;
import android.view.animation.TranslateAnimation;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.DeviceExtKt;
import kotlin.Unit;
import oOOO0O0O.o000OOo0.Wja3o2vx62;
import oOOO0O0O.o0oOo0OO.C6349BsUTWEAMAI;
import oOOO0O0O.o0oOoOOo.C6380R7N8DF4OVS;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.o0oooooo.C7183OyIbF7L6XB;
import oOOO0O0O.oO000O0.HISPj7KHQ7;
import oOOO0O0O.oO0Ooooo.C8063R7N8DF4OVS;
import oOOO0O0O.oO0Ooooo.C8064SJowARcXwM;
import oOOO0O0O.oO0Ooooo.C8065Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;
import oOOO0O0O.oO0oOo00.OooOO0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO000O0O.OooO0o0  reason: case insensitive filesystem */
public final class C7200OooO0o0 extends Dialog {
    @NotNull
    private final String actName;
    @NotNull
    private final Activity context;
    private final boolean isInterstitialAdEnable;
    @Nullable
    private C7183OyIbF7L6XB mBinding;
    @Nullable
    private final HISPj7KHQ7 mListener;
    @Nullable
    private final String suggestName;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C7200OooO0o0(Activity activity, String str, HISPj7KHQ7 hISPj7KHQ7, String str2, boolean z) {
        super(activity);
        C8255OooO0o0.OooOOO0(activity, "context");
        C8255OooO0o0.OooOOO0(str2, "actName");
        this.context = activity;
        this.suggestName = str;
        this.mListener = hISPj7KHQ7;
        this.actName = str2;
        this.isInterstitialAdEnable = z;
    }

    public static Unit HISPj7KHQ7(C7200OooO0o0 oooO0o0, C7183OyIbF7L6XB oyIbF7L6XB) {
        oooO0o0.mListener.HISPj7KHQ7(String.valueOf(oyIbF7L6XB.DxDJysLV5r.getText()));
        return Unit.INSTANCE;
    }

    public static Unit Wja3o2vx62(C7200OooO0o0 oooO0o0, View view) {
        C8255OooO0o0.OooOOO0(view, "it");
        int i = C8065Wja3o2vx62.HISPj7KHQ7;
        C8065Wja3o2vx62.DxDJysLV5r(view);
        C7183OyIbF7L6XB oyIbF7L6XB = oooO0o0.mBinding;
        if (oyIbF7L6XB != null) {
            AppCompatEditText appCompatEditText = oyIbF7L6XB.DxDJysLV5r;
            if (!C8259OooOO0O.Oooo(String.valueOf(appCompatEditText.getText()))) {
                LinearLayoutCompat linearLayoutCompat = oyIbF7L6XB.BsUTWEAMAI;
                linearLayoutCompat.setVisibility(0);
                oyIbF7L6XB.R7N8DF4OVS.setText(oooO0o0.context.getString(R.string.dialog_rename_error_2));
                C8063R7N8DF4OVS r7n8df4ovs = new C8063R7N8DF4OVS();
                if (C8255OooO0o0.OooO0o(Looper.myLooper(), Looper.getMainLooper()) && appCompatEditText.isAttachedToWindow() && appCompatEditText.getWidth() > 0 && appCompatEditText.getHeight() > 0) {
                    Context context2 = appCompatEditText.getContext();
                    C8255OooO0o0.OooOO0o(context2, "getContext(...)");
                    int color = Wja3o2vx62.getColor(context2, R.color.red_500);
                    Context context3 = appCompatEditText.getContext();
                    C8255OooO0o0.OooOO0o(context3, "getContext(...)");
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setShape(0);
                    gradientDrawable.setCornerRadius(context3.getResources().getDisplayMetrics().density * ((float) 12));
                    gradientDrawable.setColor(0);
                    gradientDrawable.setStroke(6, color);
                    appCompatEditText.setBackground(gradientDrawable);
                    if (r7n8df4ovs.DxDJysLV5r()) {
                        appCompatEditText.getContext();
                        int i2 = DeviceExtKt.HISPj7KHQ7;
                        C8065Wja3o2vx62.DxDJysLV5r(appCompatEditText);
                    }
                    appCompatEditText.getContext();
                    int i3 = DeviceExtKt.HISPj7KHQ7;
                    if (r7n8df4ovs.eyd3OXAZgV()) {
                        int HISPj7KHQ7 = r7n8df4ovs.HISPj7KHQ7();
                        long Wja3o2vx62 = r7n8df4ovs.Wja3o2vx62();
                        float BsUTWEAMAI = r7n8df4ovs.BsUTWEAMAI();
                        if (appCompatEditText.isAttachedToWindow()) {
                            int OoooO00 = C6676OooO0o.OoooO00(HISPj7KHQ7, 1, 10);
                            long OoooO0O = C6676OooO0o.OoooO0O(Wja3o2vx62, 50, 2000);
                            TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, C6676OooO0o.Oooo(BsUTWEAMAI, 5.0f, 100.0f), 0.0f, 0.0f);
                            translateAnimation.setDuration(OoooO0O / ((long) OoooO00));
                            translateAnimation.setRepeatMode(2);
                            translateAnimation.setRepeatCount((OoooO00 * 2) - 1);
                            translateAnimation.setInterpolator(new AccelerateDecelerateInterpolator());
                            translateAnimation.setAnimationListener(new C6380R7N8DF4OVS(2, appCompatEditText));
                            appCompatEditText.post(new OooOO0O(8, appCompatEditText, translateAnimation));
                        }
                        if (linearLayoutCompat.isAttachedToWindow()) {
                            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                            alphaAnimation.setDuration(300);
                            alphaAnimation.setFillAfter(true);
                            linearLayoutCompat.post(new OooOO0O(9, linearLayoutCompat, alphaAnimation));
                        }
                    }
                }
            } else if (oooO0o0.mListener != null) {
                eyd3OXAZgV.OooOOoo(oooO0o0.context, oooO0o0.actName, (String) null, oooO0o0.isInterstitialAdEnable, false, new C7199OooO0Oo(0, oooO0o0, oyIbF7L6XB), 116);
                oooO0o0.dismiss();
            }
        }
        return Unit.INSTANCE;
    }

    public static Unit eyd3OXAZgV(C7200OooO0o0 oooO0o0, View view) {
        AppCompatEditText appCompatEditText;
        Editable text;
        C8255OooO0o0.OooOOO0(view, "it");
        int i = C8065Wja3o2vx62.HISPj7KHQ7;
        C8065Wja3o2vx62.DxDJysLV5r(view);
        C7183OyIbF7L6XB oyIbF7L6XB = oooO0o0.mBinding;
        if (!(oyIbF7L6XB == null || (appCompatEditText = oyIbF7L6XB.DxDJysLV5r) == null || (text = appCompatEditText.getText()) == null)) {
            text.clear();
        }
        return Unit.INSTANCE;
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawableResource(17170445);
        }
        int i = 0;
        View inflate = getLayoutInflater().inflate(R.layout.dialog_file_name_bottomsheet, (ViewGroup) null, false);
        int i2 = R.id.btnCancel;
        AppCompatTextView appCompatTextView = (AppCompatTextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.btnCancel, inflate);
        if (appCompatTextView != null) {
            i2 = R.id.btnClear;
            AppCompatImageView appCompatImageView = (AppCompatImageView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.btnClear, inflate);
            if (appCompatImageView != null) {
                i2 = R.id.btnSave;
                AppCompatTextView appCompatTextView2 = (AppCompatTextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.btnSave, inflate);
                if (appCompatTextView2 != null) {
                    i2 = R.id.etName;
                    AppCompatEditText appCompatEditText = (AppCompatEditText) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.etName, inflate);
                    if (appCompatEditText != null) {
                        i2 = R.id.imgDialogLine;
                        if (((AppCompatImageView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.imgDialogLine, inflate)) != null) {
                            i2 = R.id.layoutConstraint;
                            if (((ConstraintLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.layoutConstraint, inflate)) != null) {
                                i2 = R.id.layoutLinear;
                                if (((LinearLayoutCompat) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.layoutLinear, inflate)) != null) {
                                    i2 = R.id.ll_error_tip;
                                    LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.ll_error_tip, inflate);
                                    if (linearLayoutCompat != null) {
                                        i2 = R.id.tv_error_tip;
                                        AppCompatTextView appCompatTextView3 = (AppCompatTextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.tv_error_tip, inflate);
                                        if (appCompatTextView3 != null) {
                                            i2 = R.id.tvLabelFileName;
                                            if (((AppCompatTextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.tvLabelFileName, inflate)) != null) {
                                                i2 = R.id.tvTitle;
                                                AppCompatTextView appCompatTextView4 = (AppCompatTextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.tvTitle, inflate);
                                                if (appCompatTextView4 != null) {
                                                    C7183OyIbF7L6XB oyIbF7L6XB = new C7183OyIbF7L6XB((ConstraintLayout) inflate, appCompatTextView, appCompatImageView, appCompatTextView2, appCompatEditText, linearLayoutCompat, appCompatTextView3, appCompatTextView4);
                                                    this.mBinding = oyIbF7L6XB;
                                                    ConstraintLayout HISPj7KHQ7 = oyIbF7L6XB.HISPj7KHQ7();
                                                    if (HISPj7KHQ7 != null) {
                                                        setContentView(HISPj7KHQ7);
                                                        Window window2 = getWindow();
                                                        if (window2 != null) {
                                                            window2.setLayout(-1, -2);
                                                        }
                                                        Window window3 = getWindow();
                                                        if (window3 != null) {
                                                            C8064SJowARcXwM.DxDJysLV5r(HISPj7KHQ7, window3);
                                                        }
                                                    }
                                                    C7183OyIbF7L6XB oyIbF7L6XB2 = this.mBinding;
                                                    if (oyIbF7L6XB2 != null) {
                                                        oyIbF7L6XB2.cWbN6pumKk.setText(R.string.dialog_file_name_tittle);
                                                        String str = this.suggestName;
                                                        AppCompatEditText appCompatEditText2 = oyIbF7L6XB2.DxDJysLV5r;
                                                        appCompatEditText2.setText(str);
                                                        String str2 = this.suggestName;
                                                        if (str2 == null || OooOO0.o0000Ooo(str2)) {
                                                            i = 8;
                                                        }
                                                        AppCompatImageView appCompatImageView2 = oyIbF7L6XB2.Wja3o2vx62;
                                                        appCompatImageView2.setVisibility(i);
                                                        appCompatEditText2.setSelectAllOnFocus(true);
                                                        appCompatEditText2.addTextChangedListener(new C6349BsUTWEAMAI(oyIbF7L6XB2, 4));
                                                        AppCompatTextView appCompatTextView5 = oyIbF7L6XB2.HISPj7KHQ7;
                                                        C8255OooO0o0.OooOO0o(appCompatTextView5, "btnCancel");
                                                        com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(appCompatTextView5, new OooO0OO(this, 0));
                                                        AppCompatTextView appCompatTextView6 = oyIbF7L6XB2.eyd3OXAZgV;
                                                        C8255OooO0o0.OooOO0o(appCompatTextView6, "btnSave");
                                                        com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(appCompatTextView6, new OooO0OO(this, 1));
                                                        com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(appCompatImageView2, new OooO0OO(this, 2));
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
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i2)));
    }

    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.mBinding = null;
    }
}
