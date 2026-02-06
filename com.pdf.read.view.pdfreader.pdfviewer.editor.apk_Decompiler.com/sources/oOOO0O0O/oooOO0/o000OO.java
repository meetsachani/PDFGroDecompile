package oOOO0O0O.OoooO0;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Spinner;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.Wja3o2vx62;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import oOOO0O0O.Oooo0OO.C0615HISPj7KHQ7;
import oOOO0O0O.OoooO00.C0744OooO0Oo;
import oOOO0O0O.OoooO00.OooOOOO;
import oOOO0O0O.o000Oooo.C1550OoooOo0;

public final class o000OO implements C0710OoooOo0 {
    private static final int AFFECTS_LOGO_MASK = 3;
    private static final long DEFAULT_FADE_DURATION_MS = 200;
    private static final String TAG = "ToolbarWidgetWrapper";
    public boolean DxDJysLV5r;
    public final Toolbar HISPj7KHQ7;
    public CharSequence Wja3o2vx62;
    public Window.Callback eyd3OXAZgV;
    private Wja3o2vx62 mActionMenuPresenter;
    private View mCustomView;
    private int mDefaultNavigationContentDescription = 0;
    private Drawable mDefaultNavigationIcon;
    private int mDisplayOpts;
    private CharSequence mHomeDescription;
    private Drawable mIcon;
    private Drawable mLogo;
    private Drawable mNavIcon;
    private int mNavigationMode = 0;
    private Spinner mSpinner;
    private CharSequence mSubtitle;
    private View mTabView;
    private boolean mTitleSet;

    public o000OO(Toolbar toolbar, boolean z) {
        Drawable drawable;
        this.HISPj7KHQ7 = toolbar;
        this.Wja3o2vx62 = toolbar.getTitle();
        this.mSubtitle = toolbar.getSubtitle();
        this.mTitleSet = this.Wja3o2vx62 != null;
        this.mNavIcon = toolbar.getNavigationIcon();
        String str = null;
        C0734o0000Ooo OooOO0O = C0734o0000Ooo.OooOO0O(toolbar.getContext(), (AttributeSet) null, C0615HISPj7KHQ7.HISPj7KHQ7, R.attr.actionBarStyle, 0);
        int i = 15;
        this.mDefaultNavigationIcon = OooOO0O.cWbN6pumKk(15);
        if (z) {
            CharSequence OooO0oO = OooOO0O.OooO0oO(27);
            if (!TextUtils.isEmpty(OooO0oO)) {
                this.mTitleSet = true;
                this.Wja3o2vx62 = OooO0oO;
                if ((this.mDisplayOpts & 8) != 0) {
                    Toolbar toolbar2 = this.HISPj7KHQ7;
                    toolbar2.setTitle(OooO0oO);
                    if (this.mTitleSet) {
                        C1550OoooOo0.OooO0o(toolbar2.getRootView(), OooO0oO);
                    }
                }
            }
            CharSequence OooO0oO2 = OooOO0O.OooO0oO(25);
            if (!TextUtils.isEmpty(OooO0oO2)) {
                this.mSubtitle = OooO0oO2;
                if ((this.mDisplayOpts & 8) != 0) {
                    toolbar.setSubtitle(OooO0oO2);
                }
            }
            Drawable cWbN6pumKk = OooOO0O.cWbN6pumKk(20);
            if (cWbN6pumKk != null) {
                R7N8DF4OVS(cWbN6pumKk);
            }
            Drawable cWbN6pumKk2 = OooOO0O.cWbN6pumKk(17);
            if (cWbN6pumKk2 != null) {
                BsUTWEAMAI(cWbN6pumKk2);
            }
            if (this.mNavIcon == null && (drawable = this.mDefaultNavigationIcon) != null) {
                this.mNavIcon = drawable;
                int i2 = this.mDisplayOpts & 4;
                Toolbar toolbar3 = this.HISPj7KHQ7;
                if (i2 != 0) {
                    toolbar3.setNavigationIcon(drawable);
                } else {
                    toolbar3.setNavigationIcon((Drawable) null);
                }
            }
            eyd3OXAZgV(OooOO0O.OooO0O0(10, 0));
            int OooO0o0 = OooOO0O.OooO0o0(9, 0);
            if (OooO0o0 != 0) {
                View inflate = LayoutInflater.from(toolbar.getContext()).inflate(OooO0o0, toolbar, false);
                View view = this.mCustomView;
                if (!(view == null || (this.mDisplayOpts & 16) == 0)) {
                    toolbar.removeView(view);
                }
                this.mCustomView = inflate;
                if (!(inflate == null || (this.mDisplayOpts & 16) == 0)) {
                    toolbar.addView(inflate);
                }
                eyd3OXAZgV(this.mDisplayOpts | 16);
            }
            int OooO0Oo = OooOO0O.OooO0Oo(13, 0);
            if (OooO0Oo > 0) {
                ViewGroup.LayoutParams layoutParams = toolbar.getLayoutParams();
                layoutParams.height = OooO0Oo;
                toolbar.setLayoutParams(layoutParams);
            }
            int BsUTWEAMAI = OooOO0O.BsUTWEAMAI(7, -1);
            int BsUTWEAMAI2 = OooOO0O.BsUTWEAMAI(3, -1);
            if (BsUTWEAMAI >= 0 || BsUTWEAMAI2 >= 0) {
                toolbar.OooOOOO(Math.max(BsUTWEAMAI, 0), Math.max(BsUTWEAMAI2, 0));
            }
            int OooO0o02 = OooOO0O.OooO0o0(28, 0);
            if (OooO0o02 != 0) {
                toolbar.OooOOoo(OooO0o02, toolbar.getContext());
            }
            int OooO0o03 = OooOO0O.OooO0o0(26, 0);
            if (OooO0o03 != 0) {
                toolbar.OooOOo(OooO0o03, toolbar.getContext());
            }
            int OooO0o04 = OooOO0O.OooO0o0(22, 0);
            if (OooO0o04 != 0) {
                toolbar.setPopupTheme(OooO0o04);
            }
        } else {
            if (toolbar.getNavigationIcon() != null) {
                this.mDefaultNavigationIcon = toolbar.getNavigationIcon();
            } else {
                i = 11;
            }
            this.mDisplayOpts = i;
        }
        OooOO0O.OooOOO0();
        if (R.string.abc_action_bar_up_description != this.mDefaultNavigationContentDescription) {
            this.mDefaultNavigationContentDescription = R.string.abc_action_bar_up_description;
            if (TextUtils.isEmpty(toolbar.getNavigationContentDescription())) {
                int i3 = this.mDefaultNavigationContentDescription;
                this.mHomeDescription = i3 != 0 ? toolbar.getContext().getString(i3) : str;
                OyIbF7L6XB();
            }
        }
        this.mHomeDescription = toolbar.getNavigationContentDescription();
        toolbar.setNavigationOnClickListener(new o0000O0(this));
    }

    public final void BsUTWEAMAI(Drawable drawable) {
        this.mIcon = drawable;
        OooO00o();
    }

    public final void DxDJysLV5r() {
        Toolbar toolbar;
        View view = this.mTabView;
        if (view != null && view.getParent() == (toolbar = this.HISPj7KHQ7)) {
            toolbar.removeView(this.mTabView);
        }
        this.mTabView = null;
    }

    public final int HISPj7KHQ7() {
        return this.mDisplayOpts;
    }

    public final void OooO00o() {
        Drawable drawable;
        int i = this.mDisplayOpts;
        if ((i & 2) == 0) {
            drawable = null;
        } else if ((i & 1) != 0) {
            drawable = this.mLogo;
            if (drawable == null) {
                drawable = this.mIcon;
            }
        } else {
            drawable = this.mIcon;
        }
        this.HISPj7KHQ7.setLogo(drawable);
    }

    public final void OyIbF7L6XB() {
        if ((this.mDisplayOpts & 4) != 0) {
            boolean isEmpty = TextUtils.isEmpty(this.mHomeDescription);
            Toolbar toolbar = this.HISPj7KHQ7;
            if (isEmpty) {
                toolbar.setNavigationContentDescription(this.mDefaultNavigationContentDescription);
            } else {
                toolbar.setNavigationContentDescription(this.mHomeDescription);
            }
        }
    }

    public final void R7N8DF4OVS(Drawable drawable) {
        this.mLogo = drawable;
        OooO00o();
    }

    public final void SJowARcXwM(CharSequence charSequence) {
        if (!this.mTitleSet) {
            this.Wja3o2vx62 = charSequence;
            if ((this.mDisplayOpts & 8) != 0) {
                Toolbar toolbar = this.HISPj7KHQ7;
                toolbar.setTitle(charSequence);
                if (this.mTitleSet) {
                    C1550OoooOo0.OooO0o(toolbar.getRootView(), charSequence);
                }
            }
        }
    }

    public final int Wja3o2vx62() {
        return this.mNavigationMode;
    }

    public final void cWbN6pumKk(Menu menu, OooOOOO oooOOOO) {
        Wja3o2vx62 wja3o2vx62 = this.mActionMenuPresenter;
        Toolbar toolbar = this.HISPj7KHQ7;
        if (wja3o2vx62 == null) {
            Wja3o2vx62 wja3o2vx622 = new Wja3o2vx62(toolbar.getContext());
            this.mActionMenuPresenter = wja3o2vx622;
            wja3o2vx622.OooO0o();
        }
        this.mActionMenuPresenter.R7N8DF4OVS(oooOOOO);
        toolbar.OooOOOo((C0744OooO0Oo) menu, this.mActionMenuPresenter);
    }

    public final void eyd3OXAZgV(int i) {
        View view;
        int i2 = this.mDisplayOpts ^ i;
        this.mDisplayOpts = i;
        if (i2 != 0) {
            if ((i2 & 4) != 0) {
                if ((i & 4) != 0) {
                    OyIbF7L6XB();
                }
                int i3 = this.mDisplayOpts & 4;
                Toolbar toolbar = this.HISPj7KHQ7;
                if (i3 != 0) {
                    Drawable drawable = this.mNavIcon;
                    if (drawable == null) {
                        drawable = this.mDefaultNavigationIcon;
                    }
                    toolbar.setNavigationIcon(drawable);
                } else {
                    toolbar.setNavigationIcon((Drawable) null);
                }
            }
            if ((i2 & 3) != 0) {
                OooO00o();
            }
            int i4 = i2 & 8;
            Toolbar toolbar2 = this.HISPj7KHQ7;
            if (i4 != 0) {
                if ((i & 8) != 0) {
                    toolbar2.setTitle(this.Wja3o2vx62);
                    toolbar2.setSubtitle(this.mSubtitle);
                } else {
                    toolbar2.setTitle((CharSequence) null);
                    toolbar2.setSubtitle((CharSequence) null);
                }
            }
            if ((i2 & 16) != 0 && (view = this.mCustomView) != null) {
                if ((i & 16) != 0) {
                    toolbar2.addView(view);
                } else {
                    toolbar2.removeView(view);
                }
            }
        }
    }
}
