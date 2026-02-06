package oOOO0O0O.oO0000o;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moloco.sdk.acm.db.eyd3OXAZgV;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import nl.dionsegijn.konfetti.xml.KonfettiView;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.o0oooooo.C7156OooO0o;
import oOOO0O0O.oO0oO0.OooOO0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0ooO.C8615DxDJysLV5r;
import oOOO0O0O.oO0ooO.C8617Wja3o2vx62;
import oOOO0O0O.oO0ooOO0.C8759DxDJysLV5r;
import oOOO0O0O.oO0ooOO0.C8762eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO0000o.Wja3o2vx62  reason: case insensitive filesystem */
public final class C7190Wja3o2vx62 extends Dialog implements DialogInterface.OnDismissListener {
    @NotNull
    private final Function0<Unit> callback;
    @Nullable
    private C7156OooO0o mBinding;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C7190Wja3o2vx62(Context context, Function0 function0) {
        super(context, R.style.applicationDialog);
        C8255OooO0o0.OooOOO0(context, "mContext");
        this.callback = function0;
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        WindowManager.LayoutParams layoutParams = null;
        View inflate = getLayoutInflater().inflate(R.layout.dialog_premium_purchase_confirm, (ViewGroup) null, false);
        int i = R.id.clAnim;
        if (((ConstraintLayout) HISPj7KHQ7.OooOO0o(R.id.clAnim, inflate)) != null) {
            i = R.id.clTitle;
            if (((ConstraintLayout) HISPj7KHQ7.OooOO0o(R.id.clTitle, inflate)) != null) {
                i = R.id.clTopView;
                if (((ConstraintLayout) HISPj7KHQ7.OooOO0o(R.id.clTopView, inflate)) != null) {
                    i = R.id.imgPro;
                    if (((AppCompatImageView) HISPj7KHQ7.OooOO0o(R.id.imgPro, inflate)) != null) {
                        i = R.id.konfettiView;
                        KonfettiView konfettiView = (KonfettiView) HISPj7KHQ7.OooOO0o(R.id.konfettiView, inflate);
                        if (konfettiView != null) {
                            i = R.id.tvContent;
                            if (((AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.tvContent, inflate)) != null) {
                                i = R.id.tvPaywallConfirm;
                                AppCompatTextView appCompatTextView = (AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.tvPaywallConfirm, inflate);
                                if (appCompatTextView != null) {
                                    i = R.id.tvTitle;
                                    if (((AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.tvTitle, inflate)) != null) {
                                        i = R.id.tvTitleAppName;
                                        if (((AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.tvTitleAppName, inflate)) != null) {
                                            C7156OooO0o oooO0o = new C7156OooO0o((ConstraintLayout) inflate, konfettiView, appCompatTextView);
                                            this.mBinding = oooO0o;
                                            ConstraintLayout HISPj7KHQ7 = oooO0o.HISPj7KHQ7();
                                            if (HISPj7KHQ7 != null) {
                                                setContentView(HISPj7KHQ7);
                                            }
                                            if (getWindow() != null) {
                                                int i2 = (int) (((double) getContext().getResources().getDisplayMetrics().widthPixels) * 0.9d);
                                                Window window = getWindow();
                                                if (window != null) {
                                                    window.setLayout(i2, -2);
                                                }
                                                Window window2 = getWindow();
                                                if (window2 != null) {
                                                    layoutParams = window2.getAttributes();
                                                }
                                                if (layoutParams != null) {
                                                    layoutParams.gravity = 17;
                                                    layoutParams.verticalMargin = 0.0f;
                                                    Window window3 = getWindow();
                                                    if (window3 != null) {
                                                        window3.setAttributes(layoutParams);
                                                    }
                                                }
                                                Window window4 = getWindow();
                                                if (window4 != null) {
                                                    C3038OoooO.OooOO0o(window4, 0);
                                                }
                                                Window window5 = getWindow();
                                                if (window5 != null) {
                                                    window5.setDimAmount(0.9f);
                                                }
                                            }
                                            setCanceledOnTouchOutside(true);
                                            setOnDismissListener(this);
                                            C7156OooO0o oooO0o2 = this.mBinding;
                                            if (oooO0o2 != null) {
                                                AppCompatTextView appCompatTextView2 = oooO0o2.Wja3o2vx62;
                                                C8255OooO0o0.OooOO0o(appCompatTextView2, "tvPaywallConfirm");
                                                com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(appCompatTextView2, new eyd3OXAZgV(this, 16));
                                                List o00Ooo = OooOO0O.o00Ooo(16572810, 16740973, 16003181, 11832815);
                                                C8759DxDJysLV5r dxDJysLV5r = new C8759DxDJysLV5r(new C8762eyd3OXAZgV(TimeUnit.MILLISECONDS));
                                                dxDJysLV5r.eyd3OXAZgV();
                                                oooO0o2.HISPj7KHQ7.HISPj7KHQ7(new C8617Wja3o2vx62(o00Ooo, new C8615DxDJysLV5r(0.01d), dxDJysLV5r));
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
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i)));
    }

    public final void onDismiss(DialogInterface dialogInterface) {
        this.mBinding = null;
        this.callback.invoke();
    }
}
