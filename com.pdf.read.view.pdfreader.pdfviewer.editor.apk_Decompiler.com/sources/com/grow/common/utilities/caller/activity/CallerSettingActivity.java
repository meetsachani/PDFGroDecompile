package com.grow.common.utilities.caller.activity;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.eyd3OXAZgV;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.radiobutton.MaterialRadioButton;
import com.grow.common.utilities.caller.CallerBaseActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helper.Mode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import oOOO0O0O.Oooo000.C0600OooOoO0;
import oOOO0O0O.Oooo000.OooOo00;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0o0Oo0o.C6302R7N8DF4OVS;
import oOOO0O0O.o0o0Oo0o.C6304cWbN6pumKk;
import oOOO0O0O.o0o0OoOO.C6316HISPj7KHQ7;
import oOOO0O0O.oO0OOooo.C7893HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOOO0OO0.Wja3o2vx62;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class CallerSettingActivity extends CallerBaseActivity {
    public static final /* synthetic */ int o0000OO = 0;
    @Nullable
    private C6316HISPj7KHQ7 binding;
    @NotNull
    private final OooOo00 onBackPressedCallback = new C0600OooOoO0((AppCompatActivity) this, 2);

    public static Unit OooO0o0(CallerSettingActivity callerSettingActivity, View view) {
        C8255OooO0o0.OooOOO0(view, "it");
        callerSettingActivity.onBackPressedCallback.DxDJysLV5r();
        return Unit.INSTANCE;
    }

    public final void OooO0o(Mode mode) {
        MaterialRadioButton materialRadioButton;
        MaterialRadioButton materialRadioButton2;
        C6316HISPj7KHQ7 hISPj7KHQ7 = this.binding;
        if (hISPj7KHQ7 != null) {
            hISPj7KHQ7.R7N8DF4OVS.setChecked(false);
            hISPj7KHQ7.BsUTWEAMAI.setChecked(false);
        }
        int i = C6304cWbN6pumKk.HISPj7KHQ7[mode.ordinal()];
        if (i == 1) {
            C6316HISPj7KHQ7 hISPj7KHQ72 = this.binding;
            if (!(hISPj7KHQ72 == null || (materialRadioButton = hISPj7KHQ72.R7N8DF4OVS) == null)) {
                materialRadioButton.setChecked(true);
            }
        } else if (i == 2) {
            C6316HISPj7KHQ7 hISPj7KHQ73 = this.binding;
            if (!(hISPj7KHQ73 == null || (materialRadioButton2 = hISPj7KHQ73.BsUTWEAMAI) == null)) {
                materialRadioButton2.setChecked(true);
            }
        } else {
            throw new NoWhenBranchMatchedException();
        }
        boolean OooO0o = C8255OooO0o0.OooO0o(mode.name(), "ALWAYS_ON");
        int i2 = C7893HISPj7KHQ7.HISPj7KHQ7;
        C7893HISPj7KHQ7.eyd3OXAZgV(Boolean.valueOf(OooO0o), C3607eyd3OXAZgV.OooOo0o(R.string.pref_key_is_call_end_screen_enable_from_setting, this));
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        eyd3OXAZgV.HISPj7KHQ7(this);
        View inflate = getLayoutInflater().inflate(R.layout.activity_caller_setting, (ViewGroup) null, false);
        int i = R.id.conToolbar;
        if (((ConstraintLayout) HISPj7KHQ7.OooOO0o(R.id.conToolbar, inflate)) != null) {
            i = R.id.cvAlwaysOff;
            MaterialCardView materialCardView = (MaterialCardView) HISPj7KHQ7.OooOO0o(R.id.cvAlwaysOff, inflate);
            if (materialCardView != null) {
                i = R.id.cv_always_on;
                MaterialCardView materialCardView2 = (MaterialCardView) HISPj7KHQ7.OooOO0o(R.id.cv_always_on, inflate);
                if (materialCardView2 != null) {
                    i = R.id.divider;
                    View OooOO0o = HISPj7KHQ7.OooOO0o(R.id.divider, inflate);
                    if (OooOO0o != null) {
                        i = R.id.ivBack;
                        AppCompatImageView appCompatImageView = (AppCompatImageView) HISPj7KHQ7.OooOO0o(R.id.ivBack, inflate);
                        if (appCompatImageView != null) {
                            ConstraintLayout constraintLayout = (ConstraintLayout) inflate;
                            i = R.id.nestedScrollView;
                            if (((NestedScrollView) HISPj7KHQ7.OooOO0o(R.id.nestedScrollView, inflate)) != null) {
                                i = R.id.rbAlwaysOff;
                                MaterialRadioButton materialRadioButton = (MaterialRadioButton) HISPj7KHQ7.OooOO0o(R.id.rbAlwaysOff, inflate);
                                if (materialRadioButton != null) {
                                    i = R.id.rbAlwaysOn;
                                    MaterialRadioButton materialRadioButton2 = (MaterialRadioButton) HISPj7KHQ7.OooOO0o(R.id.rbAlwaysOn, inflate);
                                    if (materialRadioButton2 != null) {
                                        i = R.id.tvAlwaysOff;
                                        if (((AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.tvAlwaysOff, inflate)) != null) {
                                            i = R.id.tvAlwaysOffDescription;
                                            if (((AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.tvAlwaysOffDescription, inflate)) != null) {
                                                i = R.id.tvAlwaysOn;
                                                if (((AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.tvAlwaysOn, inflate)) != null) {
                                                    i = R.id.tv_always_on_description;
                                                    if (((AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.tv_always_on_description, inflate)) != null) {
                                                        i = R.id.tvSubTitle;
                                                        if (((AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.tvSubTitle, inflate)) != null) {
                                                            i = R.id.tvTitle;
                                                            if (((AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.tvTitle, inflate)) != null) {
                                                                C6316HISPj7KHQ7 hISPj7KHQ7 = new C6316HISPj7KHQ7(constraintLayout, materialCardView, materialCardView2, OooOO0o, appCompatImageView, materialRadioButton, materialRadioButton2);
                                                                this.binding = hISPj7KHQ7;
                                                                setContentView((View) hISPj7KHQ7.HISPj7KHQ7());
                                                                com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.OooO0Oo(R.string.screen_caller_setting, this);
                                                                OooO0o(Wja3o2vx62.OooOoo0(this) ? Mode.ALWAYS_ON : Mode.ALWAYS_OFF);
                                                                getOnBackPressedDispatcher().R7N8DF4OVS(this, this.onBackPressedCallback);
                                                                C6316HISPj7KHQ7 hISPj7KHQ72 = this.binding;
                                                                if (hISPj7KHQ72 != null) {
                                                                    AppCompatImageView appCompatImageView2 = hISPj7KHQ72.DxDJysLV5r;
                                                                    C8255OooO0o0.OooOO0o(appCompatImageView2, "ivBack");
                                                                    com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(appCompatImageView2, new C6302R7N8DF4OVS(this, 0));
                                                                    MaterialCardView materialCardView3 = hISPj7KHQ72.Wja3o2vx62;
                                                                    C8255OooO0o0.OooOO0o(materialCardView3, "cvAlwaysOn");
                                                                    com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(materialCardView3, new C6302R7N8DF4OVS(this, 1));
                                                                    MaterialCardView materialCardView4 = hISPj7KHQ72.HISPj7KHQ7;
                                                                    C8255OooO0o0.OooOO0o(materialCardView4, "cvAlwaysOff");
                                                                    com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(materialCardView4, new C6302R7N8DF4OVS(this, 2));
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
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i)));
    }
}
