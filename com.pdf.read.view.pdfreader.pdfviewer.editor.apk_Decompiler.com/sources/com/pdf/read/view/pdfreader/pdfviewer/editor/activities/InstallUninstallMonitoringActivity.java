package com.pdf.read.view.pdfreader.pdfviewer.editor.activities;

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
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.activity.ParentBaseActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helper.Mode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import oOOO0O0O.Oooo000.C0600OooOoO0;
import oOOO0O0O.Oooo000.OooOo00;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0oooOoO.C7039OooO;
import oOOO0O0O.o0oooOoO.C7047OooO0oo;
import oOOO0O0O.oO000Ooo.R7N8DF4OVS;
import oOOO0O0O.oO0OOooo.C7893HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOOO0OO0.Wja3o2vx62;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class InstallUninstallMonitoringActivity extends ParentBaseActivity {
    public static final /* synthetic */ int o0000OOO = 0;
    @Nullable
    private R7N8DF4OVS binding;
    @NotNull
    private final OooOo00 onBackPressedCallback = new C0600OooOoO0((AppCompatActivity) this, 4);

    public static Unit OooO0o0(InstallUninstallMonitoringActivity installUninstallMonitoringActivity, View view) {
        C8255OooO0o0.OooOOO0(view, "it");
        installUninstallMonitoringActivity.onBackPressedCallback.DxDJysLV5r();
        return Unit.INSTANCE;
    }

    public final void OooO0o(Mode mode) {
        MaterialRadioButton materialRadioButton;
        MaterialRadioButton materialRadioButton2;
        R7N8DF4OVS r7n8df4ovs = this.binding;
        if (r7n8df4ovs != null) {
            r7n8df4ovs.R7N8DF4OVS.setChecked(false);
            r7n8df4ovs.BsUTWEAMAI.setChecked(false);
        }
        int i = C7039OooO.HISPj7KHQ7[mode.ordinal()];
        if (i == 1) {
            R7N8DF4OVS r7n8df4ovs2 = this.binding;
            if (!(r7n8df4ovs2 == null || (materialRadioButton = r7n8df4ovs2.R7N8DF4OVS) == null)) {
                materialRadioButton.setChecked(true);
            }
        } else if (i == 2) {
            R7N8DF4OVS r7n8df4ovs3 = this.binding;
            if (!(r7n8df4ovs3 == null || (materialRadioButton2 = r7n8df4ovs3.BsUTWEAMAI) == null)) {
                materialRadioButton2.setChecked(true);
            }
        } else {
            throw new NoWhenBranchMatchedException();
        }
        boolean OooO0o = C8255OooO0o0.OooO0o(mode.name(), "ALWAYS_ON");
        int i2 = C7893HISPj7KHQ7.HISPj7KHQ7;
        C7893HISPj7KHQ7.eyd3OXAZgV(Boolean.valueOf(OooO0o), C3607eyd3OXAZgV.OooOo0o(R.string.pref_key_is_install_uninstall_monitoring_enable, this));
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        eyd3OXAZgV.HISPj7KHQ7(this);
        HISPj7KHQ7.OooO0Oo(R.string.screen_install_uninstall_monit, this);
        View inflate = getLayoutInflater().inflate(R.layout.activity_install_uninstall_monitoring, (ViewGroup) null, false);
        int i = R.id.conToolbar;
        if (((ConstraintLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.conToolbar, inflate)) != null) {
            i = R.id.cvAlwaysOff;
            ConstraintLayout constraintLayout = (ConstraintLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.cvAlwaysOff, inflate);
            if (constraintLayout != null) {
                i = R.id.cv_always_on;
                ConstraintLayout constraintLayout2 = (ConstraintLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.cv_always_on, inflate);
                if (constraintLayout2 != null) {
                    i = R.id.divider;
                    View OooOO0o = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.divider, inflate);
                    if (OooOO0o != null) {
                        i = R.id.ivBack;
                        AppCompatImageView appCompatImageView = (AppCompatImageView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.ivBack, inflate);
                        if (appCompatImageView != null) {
                            ConstraintLayout constraintLayout3 = (ConstraintLayout) inflate;
                            i = R.id.mcv_always_off;
                            if (((MaterialCardView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.mcv_always_off, inflate)) != null) {
                                i = R.id.mcv_always_on;
                                if (((MaterialCardView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.mcv_always_on, inflate)) != null) {
                                    i = R.id.nestedScrollView;
                                    if (((NestedScrollView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.nestedScrollView, inflate)) != null) {
                                        i = R.id.rbAlwaysOff;
                                        MaterialRadioButton materialRadioButton = (MaterialRadioButton) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.rbAlwaysOff, inflate);
                                        if (materialRadioButton != null) {
                                            i = R.id.rbAlwaysOn;
                                            MaterialRadioButton materialRadioButton2 = (MaterialRadioButton) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.rbAlwaysOn, inflate);
                                            if (materialRadioButton2 != null) {
                                                i = R.id.tvAlwaysOff;
                                                if (((AppCompatTextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.tvAlwaysOff, inflate)) != null) {
                                                    i = R.id.tvAlwaysOffDescription;
                                                    if (((AppCompatTextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.tvAlwaysOffDescription, inflate)) != null) {
                                                        i = R.id.tvAlwaysOn;
                                                        if (((AppCompatTextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.tvAlwaysOn, inflate)) != null) {
                                                            i = R.id.tv_always_on_description;
                                                            if (((AppCompatTextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.tv_always_on_description, inflate)) != null) {
                                                                i = R.id.tvSubTitle;
                                                                if (((AppCompatTextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.tvSubTitle, inflate)) != null) {
                                                                    i = R.id.tvTitle;
                                                                    if (((AppCompatTextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.tvTitle, inflate)) != null) {
                                                                        R7N8DF4OVS r7n8df4ovs = new R7N8DF4OVS(constraintLayout3, constraintLayout, constraintLayout2, OooOO0o, appCompatImageView, materialRadioButton, materialRadioButton2);
                                                                        this.binding = r7n8df4ovs;
                                                                        setContentView((View) r7n8df4ovs.HISPj7KHQ7());
                                                                        getOnBackPressedDispatcher().R7N8DF4OVS(this, this.onBackPressedCallback);
                                                                        R7N8DF4OVS r7n8df4ovs2 = this.binding;
                                                                        if (r7n8df4ovs2 != null) {
                                                                            AppCompatImageView appCompatImageView2 = r7n8df4ovs2.DxDJysLV5r;
                                                                            C8255OooO0o0.OooOO0o(appCompatImageView2, "ivBack");
                                                                            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(appCompatImageView2, new C7047OooO0oo(this, 0));
                                                                            ConstraintLayout constraintLayout4 = r7n8df4ovs2.Wja3o2vx62;
                                                                            C8255OooO0o0.OooOO0o(constraintLayout4, "cvAlwaysOn");
                                                                            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(constraintLayout4, new C7047OooO0oo(this, 1));
                                                                            ConstraintLayout constraintLayout5 = r7n8df4ovs2.HISPj7KHQ7;
                                                                            C8255OooO0o0.OooOO0o(constraintLayout5, "cvAlwaysOff");
                                                                            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(constraintLayout5, new C7047OooO0oo(this, 2));
                                                                        }
                                                                        OooO0o(Wja3o2vx62.OooOoo(this) ? Mode.ALWAYS_ON : Mode.ALWAYS_OFF);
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
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i)));
    }

    public final void onDestroy() {
        super.onDestroy();
        this.binding = null;
    }
}
