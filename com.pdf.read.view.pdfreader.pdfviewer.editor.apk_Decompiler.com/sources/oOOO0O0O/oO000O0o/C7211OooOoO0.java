package oOOO0O0O.oO000O0O;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.dialogs.ViewMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.o00o000o.C2695HISPj7KHQ7;
import oOOO0O0O.o0oo00o.C6460BsUTWEAMAI;
import oOOO0O0O.o0oooo0O.C7134Wja3o2vx62;
import oOOO0O0O.o0oooooo.C7188eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO000O0O.OooOoO0  reason: case insensitive filesystem */
public final class C7211OooOoO0 extends C7134Wja3o2vx62 {
    public static final /* synthetic */ int o0000OO = 0;
    /* access modifiers changed from: private */
    public static boolean scrollingDirection;
    @Nullable
    private Function1<? super ViewMode, Unit> onViewModeSelectedListener;

    public static Unit OooO(C7211OooOoO0 oooOoO0, View view) {
        C8255OooO0o0.OooOOO0(view, "it");
        Function1<? super ViewMode, Unit> function1 = oooOoO0.onViewModeSelectedListener;
        if (function1 != null) {
            function1.invoke(ViewMode.VERTICAL);
        }
        oooOoO0.OooOO0O(true);
        oooOoO0.dismiss();
        return Unit.INSTANCE;
    }

    public static Unit OooO0oo(C7211OooOoO0 oooOoO0, View view) {
        C8255OooO0o0.OooOOO0(view, "it");
        Function1<? super ViewMode, Unit> function1 = oooOoO0.onViewModeSelectedListener;
        if (function1 != null) {
            function1.invoke(ViewMode.HORIZONTAL);
        }
        oooOoO0.OooOO0O(false);
        oooOoO0.dismiss();
        return Unit.INSTANCE;
    }

    public final C2695HISPj7KHQ7 OooO0o0() {
        View inflate = getLayoutInflater().inflate(R.layout.bottom_sheet_view_mode, (ViewGroup) null, false);
        int i = R.id.clHorizontalMode;
        ConstraintLayout constraintLayout = (ConstraintLayout) HISPj7KHQ7.OooOO0o(R.id.clHorizontalMode, inflate);
        if (constraintLayout != null) {
            i = R.id.clVerticalMode;
            ConstraintLayout constraintLayout2 = (ConstraintLayout) HISPj7KHQ7.OooOO0o(R.id.clVerticalMode, inflate);
            if (constraintLayout2 != null) {
                i = R.id.handle;
                if (((ImageView) HISPj7KHQ7.OooOO0o(R.id.handle, inflate)) != null) {
                    i = R.id.ivHorizontal;
                    if (((AppCompatImageView) HISPj7KHQ7.OooOO0o(R.id.ivHorizontal, inflate)) != null) {
                        i = R.id.ivRadioHorizontal;
                        AppCompatImageView appCompatImageView = (AppCompatImageView) HISPj7KHQ7.OooOO0o(R.id.ivRadioHorizontal, inflate);
                        if (appCompatImageView != null) {
                            i = R.id.ivRadioVertical;
                            AppCompatImageView appCompatImageView2 = (AppCompatImageView) HISPj7KHQ7.OooOO0o(R.id.ivRadioVertical, inflate);
                            if (appCompatImageView2 != null) {
                                i = R.id.ivVertical;
                                if (((AppCompatImageView) HISPj7KHQ7.OooOO0o(R.id.ivVertical, inflate)) != null) {
                                    i = R.id.textView;
                                    if (((TextView) HISPj7KHQ7.OooOO0o(R.id.textView, inflate)) != null) {
                                        i = R.id.tvHorizontal;
                                        if (((AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.tvHorizontal, inflate)) != null) {
                                            i = R.id.tvVertical;
                                            if (((AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.tvVertical, inflate)) != null) {
                                                return new C7188eyd3OXAZgV((ConstraintLayout) inflate, constraintLayout, constraintLayout2, appCompatImageView, appCompatImageView2);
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

    public final void OooOO0O(boolean z) {
        C7188eyd3OXAZgV eyd3oxazgv = (C7188eyd3OXAZgV) OooO0o();
        if (eyd3oxazgv != null) {
            AppCompatImageView appCompatImageView = eyd3oxazgv.DxDJysLV5r;
            AppCompatImageView appCompatImageView2 = eyd3oxazgv.eyd3OXAZgV;
            if (z) {
                appCompatImageView2.setImageResource(R.drawable.ic_view_mode_radio_on);
                appCompatImageView.setImageResource(R.drawable.ic_view_mode_radio_off);
                return;
            }
            appCompatImageView2.setImageResource(R.drawable.ic_view_mode_radio_off);
            appCompatImageView.setImageResource(R.drawable.ic_view_mode_radio_on);
        }
    }

    public final void OooOO0o(C6460BsUTWEAMAI bsUTWEAMAI) {
        this.onViewModeSelectedListener = bsUTWEAMAI;
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        OooOO0O(scrollingDirection);
        C7188eyd3OXAZgV eyd3oxazgv = (C7188eyd3OXAZgV) OooO0o();
        if (eyd3oxazgv != null) {
            ConstraintLayout constraintLayout = eyd3oxazgv.Wja3o2vx62;
            C8255OooO0o0.OooOO0o(constraintLayout, "clVerticalMode");
            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(constraintLayout, new OooOo(this, 0));
            ConstraintLayout constraintLayout2 = eyd3oxazgv.HISPj7KHQ7;
            C8255OooO0o0.OooOO0o(constraintLayout2, "clHorizontalMode");
            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(constraintLayout2, new OooOo(this, 1));
        }
    }
}
