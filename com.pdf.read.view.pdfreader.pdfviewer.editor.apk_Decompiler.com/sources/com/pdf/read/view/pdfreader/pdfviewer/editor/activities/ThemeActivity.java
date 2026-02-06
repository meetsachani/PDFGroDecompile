package com.pdf.read.view.pdfreader.pdfviewer.editor.activities;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.activity.ParentBaseActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.extantion.AdsLocalExtKt;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.preferences.PreferenceHolder;
import kotlin.Unit;
import oOOO0O0O.o.eyd3OXAZgV;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0oooOoO.C7053OooOOOO;
import oOOO0O0O.o0oooOoO.C7073Oooo0o0;
import oOOO0O0O.oO000Ooo.C7217OooO0oO;
import oOOO0O0O.oO0OOooo.C7893HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;
import org.jetbrains.annotations.Nullable;

public final class ThemeActivity extends ParentBaseActivity {
    public static final /* synthetic */ int o0000OOO = 0;
    @Nullable
    private C7217OooO0oO binding;
    private int selectedThemeMode = -1;

    public static Unit OooO0o0(ThemeActivity themeActivity, View view) {
        C8255OooO0o0.OooOOO0(view, "it");
        int i = C7893HISPj7KHQ7.HISPj7KHQ7;
        C7893HISPj7KHQ7.eyd3OXAZgV(Integer.valueOf(themeActivity.selectedThemeMode), "themeMode");
        String OooOo0o = C3607eyd3OXAZgV.OooOo0o(R.string.event_key_set_app_theme_, themeActivity);
        int i2 = themeActivity.selectedThemeMode;
        String str = "system";
        if (i2 != -1) {
            if (i2 == 1) {
                str = "light";
            } else if (i2 == 2) {
                str = "dark";
            }
        }
        HISPj7KHQ7.OooO0o((Bundle) null, OooOo0o.concat(str));
        themeActivity.finish();
        return Unit.INSTANCE;
    }

    public final void OooO0o(int i) {
        this.selectedThemeMode = i;
        int i2 = C7893HISPj7KHQ7.HISPj7KHQ7;
        C7893HISPj7KHQ7.eyd3OXAZgV(Integer.valueOf(i), "themeMode");
        String OooOo0o = C3607eyd3OXAZgV.OooOo0o(R.string.event_key_set_app_theme_, this);
        int i3 = this.selectedThemeMode;
        String str = "system";
        if (i3 != -1) {
            if (i3 == 1) {
                str = "light";
            } else if (i3 == 2) {
                str = "dark";
            }
        }
        HISPj7KHQ7.OooO0o((Bundle) null, OooOo0o.concat(str));
        HISPj7KHQ7.HISPj7KHQ7(i);
        OooO0oO(i);
        recreate();
    }

    public final void OooO0oO(int i) {
        C7217OooO0oO oooO0oO = this.binding;
        if (oooO0oO != null) {
            AppCompatImageView appCompatImageView = oooO0oO.SJowARcXwM;
            appCompatImageView.setImageResource(R.drawable.ic_theme_un_check);
            AppCompatImageView appCompatImageView2 = oooO0oO.R7N8DF4OVS;
            appCompatImageView2.setImageResource(R.drawable.ic_theme_un_check);
            AppCompatImageView appCompatImageView3 = oooO0oO.cWbN6pumKk;
            appCompatImageView3.setImageResource(R.drawable.ic_theme_un_check);
            LinearLayoutCompat linearLayoutCompat = oooO0oO.OooO00o;
            linearLayoutCompat.setSelected(false);
            LinearLayoutCompat linearLayoutCompat2 = oooO0oO.Wja3o2vx62;
            linearLayoutCompat2.setSelected(false);
            LinearLayoutCompat linearLayoutCompat3 = oooO0oO.OyIbF7L6XB;
            linearLayoutCompat3.setSelected(false);
            if (i == -1) {
                appCompatImageView.setImageResource(R.drawable.ic_theme_check);
                linearLayoutCompat.setSelected(true);
            } else if (i == 1) {
                appCompatImageView3.setImageResource(R.drawable.ic_theme_check);
                linearLayoutCompat3.setSelected(true);
            } else if (i != 2) {
                appCompatImageView.setImageResource(R.drawable.ic_theme_check);
                linearLayoutCompat.setSelected(true);
            } else {
                appCompatImageView2.setImageResource(R.drawable.ic_theme_check);
                linearLayoutCompat2.setSelected(true);
            }
        }
    }

    public final void onBackPressedCallback(boolean z) {
        int i = C7893HISPj7KHQ7.HISPj7KHQ7;
        C7893HISPj7KHQ7.eyd3OXAZgV(Integer.valueOf(this.selectedThemeMode), "themeMode");
        finish();
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        HISPj7KHQ7.OooO0Oo(R.string.screen_theme, this);
        FrameLayout frameLayout = null;
        View inflate = getLayoutInflater().inflate(R.layout.activity_theme_selection, (ViewGroup) null, false);
        int i = R.id.appBar;
        if (((ConstraintLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.appBar, inflate)) != null) {
            i = R.id.btnApply;
            AppCompatImageView appCompatImageView = (AppCompatImageView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.btnApply, inflate);
            if (appCompatImageView != null) {
                i = R.id.darkLayout;
                LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.darkLayout, inflate);
                if (linearLayoutCompat != null) {
                    i = R.id.divider;
                    View OooOO0o = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.divider, inflate);
                    if (OooOO0o != null) {
                        i = R.id.flNative;
                        FrameLayout frameLayout2 = (FrameLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.flNative, inflate);
                        if (frameLayout2 != null) {
                            i = R.id.ivBack;
                            AppCompatImageView appCompatImageView2 = (AppCompatImageView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.ivBack, inflate);
                            if (appCompatImageView2 != null) {
                                i = R.id.ivDarkCheck;
                                AppCompatImageView appCompatImageView3 = (AppCompatImageView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.ivDarkCheck, inflate);
                                if (appCompatImageView3 != null) {
                                    i = R.id.ivLightCheck;
                                    AppCompatImageView appCompatImageView4 = (AppCompatImageView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.ivLightCheck, inflate);
                                    if (appCompatImageView4 != null) {
                                        i = R.id.ivSystemCheck;
                                        AppCompatImageView appCompatImageView5 = (AppCompatImageView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.ivSystemCheck, inflate);
                                        if (appCompatImageView5 != null) {
                                            i = R.id.lightLayout;
                                            LinearLayoutCompat linearLayoutCompat2 = (LinearLayoutCompat) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.lightLayout, inflate);
                                            if (linearLayoutCompat2 != null) {
                                                i = R.id.rbLightMode;
                                                if (((AppCompatTextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.rbLightMode, inflate)) != null) {
                                                    i = R.id.systemLayout;
                                                    LinearLayoutCompat linearLayoutCompat3 = (LinearLayoutCompat) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.systemLayout, inflate);
                                                    if (linearLayoutCompat3 != null) {
                                                        i = R.id.themeLayout;
                                                        if (((LinearLayoutCompat) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.themeLayout, inflate)) != null) {
                                                            i = R.id.tvAppTheme;
                                                            if (((AppCompatTextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.tvAppTheme, inflate)) != null) {
                                                                i = R.id.tvDarkThemeName;
                                                                if (((AppCompatTextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.tvDarkThemeName, inflate)) != null) {
                                                                    i = R.id.tvThemeName;
                                                                    if (((AppCompatTextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.tvThemeName, inflate)) != null) {
                                                                        C7217OooO0oO oooO0oO = new C7217OooO0oO((ConstraintLayout) inflate, appCompatImageView, linearLayoutCompat, OooOO0o, frameLayout2, appCompatImageView2, appCompatImageView3, appCompatImageView4, appCompatImageView5, linearLayoutCompat2, linearLayoutCompat3);
                                                                        this.binding = oooO0oO;
                                                                        setContentView((View) oooO0oO.HISPj7KHQ7());
                                                                        StatusbarColorUpdate(getColor(R.color.common_background_color));
                                                                        C9591OooOO0o.SJowARcXwM(getOnBackPressedDispatcher(), (LifecycleOwner) null, new C7073Oooo0o0(this, 0), 3);
                                                                        C7217OooO0oO oooO0oO2 = this.binding;
                                                                        if (oooO0oO2 != null) {
                                                                            AppCompatImageView appCompatImageView6 = oooO0oO2.BsUTWEAMAI;
                                                                            C8255OooO0o0.OooOO0o(appCompatImageView6, "ivBack");
                                                                            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(appCompatImageView6, new C7073Oooo0o0(this, 1));
                                                                            LinearLayoutCompat linearLayoutCompat4 = oooO0oO2.OyIbF7L6XB;
                                                                            C8255OooO0o0.OooOO0o(linearLayoutCompat4, "lightLayout");
                                                                            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(linearLayoutCompat4, new C7073Oooo0o0(this, 2));
                                                                            LinearLayoutCompat linearLayoutCompat5 = oooO0oO2.Wja3o2vx62;
                                                                            C8255OooO0o0.OooOO0o(linearLayoutCompat5, "darkLayout");
                                                                            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(linearLayoutCompat5, new C7073Oooo0o0(this, 3));
                                                                            LinearLayoutCompat linearLayoutCompat6 = oooO0oO2.OooO00o;
                                                                            C8255OooO0o0.OooOO0o(linearLayoutCompat6, "systemLayout");
                                                                            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(linearLayoutCompat6, new C7073Oooo0o0(this, 4));
                                                                            AppCompatImageView appCompatImageView7 = oooO0oO2.HISPj7KHQ7;
                                                                            C8255OooO0o0.OooOO0o(appCompatImageView7, "btnApply");
                                                                            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(appCompatImageView7, new C7073Oooo0o0(this, 5));
                                                                        }
                                                                        int i2 = C7893HISPj7KHQ7.HISPj7KHQ7;
                                                                        int intValue = ((Number) C7893HISPj7KHQ7.Wja3o2vx62(-1, "themeMode")).intValue();
                                                                        this.selectedThemeMode = intValue;
                                                                        OooO0oO(intValue);
                                                                        AdsControlModel HISPj7KHQ7 = eyd3OXAZgV.HISPj7KHQ7();
                                                                        String OooOo0o = C3607eyd3OXAZgV.OooOo0o(R.string.screen_theme, this);
                                                                        String smallType = HISPj7KHQ7.getType().getSmallType();
                                                                        boolean nativeBannerEnabled = HISPj7KHQ7.getControl().getThemeScreen().getNativeBannerEnabled();
                                                                        ViewGroup Wja3o2vx62 = AdsLocalExtKt.Wja3o2vx62(this, HISPj7KHQ7.getType().getSmallType(), (String) null, 6);
                                                                        C7217OooO0oO oooO0oO3 = this.binding;
                                                                        if (oooO0oO3 != null) {
                                                                            frameLayout = oooO0oO3.DxDJysLV5r;
                                                                        }
                                                                        com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV.OooO(this, OooOo0o, smallType, nativeBannerEnabled, Wja3o2vx62, frameLayout, false, new C7053OooOOOO(23), new C7053OooOOOO(24), 1808);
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

    public final void onResume() {
        C7217OooO0oO oooO0oO;
        FrameLayout frameLayout;
        C7217OooO0oO oooO0oO2;
        FrameLayout frameLayout2;
        super.onResume();
        if (PreferenceHolder.INSTANCE.isSubscribed(this) && (oooO0oO = this.binding) != null && (frameLayout = oooO0oO.DxDJysLV5r) != null && frameLayout.getVisibility() == 0 && (oooO0oO2 = this.binding) != null && (frameLayout2 = oooO0oO2.DxDJysLV5r) != null) {
            com.grow.commondata.utils.HISPj7KHQ7.HISPj7KHQ7(frameLayout2);
        }
    }
}
