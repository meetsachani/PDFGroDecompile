package oOOO0O0O.Oooo0o0;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.Toolbar;
import com.moloco.sdk.acm.eventprocessing.eyd3OXAZgV;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.util.ArrayList;
import oOOO0O0O.Oooo.C0573HISPj7KHQ7;
import oOOO0O0O.Oooo.C0576OooO0OO;
import oOOO0O0O.Oooo.C0583Wja3o2vx62;
import oOOO0O0O.Oooo.C0585eyd3OXAZgV;
import oOOO0O0O.Oooo0OO.C0615HISPj7KHQ7;
import oOOO0O0O.OoooO0.C0660BsUTWEAMAI;
import oOOO0O0O.OoooO0.C0710OoooOo0;
import oOOO0O0O.OoooO0.o000000O;
import oOOO0O0O.OoooO0.o0000O0O;
import oOOO0O0O.OoooO0.o000OO;
import oOOO0O0O.OoooO00.C0744OooO0Oo;
import oOOO0O0O.o000Oooo.C1542Oooo0oo;
import oOOO0O0O.o000Oooo.C1545OoooO00;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o000Oooo.C1552OoooOoo;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.Oooo0o0.Oooo0oo  reason: case insensitive filesystem */
public final class C0645Oooo0oo extends C0618HISPj7KHQ7 implements C0660BsUTWEAMAI {
    private static final long FADE_IN_DURATION_MS = 200;
    private static final long FADE_OUT_DURATION_MS = 100;
    private static final int INVALID_POSITION = -1;
    private static final String TAG = "WindowDecorActionBar";
    private static final Interpolator sHideInterpolator = new AccelerateInterpolator();
    private static final Interpolator sShowInterpolator = new DecelerateInterpolator();
    public ActionBarContextView BsUTWEAMAI;
    public C0710OoooOo0 DxDJysLV5r;
    public Context HISPj7KHQ7;
    public boolean OooO00o = true;
    public boolean OooO0O0;
    public C0576OooO0OO OooO0OO;
    public boolean OooO0Oo;
    public final C0643Oooo0o0 OooO0o = new C0643Oooo0o0(this, 1);
    public final C0643Oooo0o0 OooO0o0 = new C0643Oooo0o0(this, 0);
    public final eyd3OXAZgV OooO0oO = new eyd3OXAZgV(this, 5);
    public C0583Wja3o2vx62 OyIbF7L6XB;
    public final View R7N8DF4OVS;
    public C0642Oooo0o SJowARcXwM;
    public ActionBarOverlayLayout Wja3o2vx62;
    public C0642Oooo0o cWbN6pumKk;
    public ActionBarContainer eyd3OXAZgV;
    private Activity mActivity;
    private int mCurWindowVisibility = 0;
    private boolean mDisplayHomeAsUpSet;
    private boolean mHasEmbeddedTabs;
    private boolean mLastMenuVisibility;
    private ArrayList<Object> mMenuVisibilityListeners = new ArrayList<>();
    private boolean mNowShowing = true;
    private int mSavedTabPosition = -1;
    private C0644Oooo0oO mSelectedTab;
    private boolean mShowHideAnimationEnabled;
    private boolean mShowingForMode;
    private ArrayList<C0644Oooo0oO> mTabs = new ArrayList<>();
    private Context mThemedContext;

    public C0645Oooo0oo(Dialog dialog) {
        OooOO0(dialog.getWindow().getDecorView());
    }

    public final Context BsUTWEAMAI() {
        if (this.mThemedContext == null) {
            TypedValue typedValue = new TypedValue();
            this.HISPj7KHQ7.getTheme().resolveAttribute(R.attr.actionBarWidgetTheme, typedValue, true);
            int i = typedValue.resourceId;
            if (i != 0) {
                this.mThemedContext = new ContextThemeWrapper(this.HISPj7KHQ7, i);
            } else {
                this.mThemedContext = this.HISPj7KHQ7;
            }
        }
        return this.mThemedContext;
    }

    public final int DxDJysLV5r() {
        return ((o000OO) this.DxDJysLV5r).HISPj7KHQ7();
    }

    public final void OooO(boolean z) {
        C1552OoooOoo ooooOoo;
        C1552OoooOoo ooooOoo2;
        if (z) {
            if (!this.mShowingForMode) {
                this.mShowingForMode = true;
                ActionBarOverlayLayout actionBarOverlayLayout = this.Wja3o2vx62;
                if (actionBarOverlayLayout != null) {
                    actionBarOverlayLayout.setShowingForActionMode(true);
                }
                OooOOO(false);
            }
        } else if (this.mShowingForMode) {
            this.mShowingForMode = false;
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.Wja3o2vx62;
            if (actionBarOverlayLayout2 != null) {
                actionBarOverlayLayout2.setShowingForActionMode(false);
            }
            OooOOO(false);
        }
        if (this.eyd3OXAZgV.isLaidOut()) {
            if (z) {
                o000OO o000oo = (o000OO) this.DxDJysLV5r;
                ooooOoo2 = C1550OoooOo0.Wja3o2vx62(o000oo.HISPj7KHQ7);
                ooooOoo2.HISPj7KHQ7(0.0f);
                ooooOoo2.cWbN6pumKk(FADE_OUT_DURATION_MS);
                ooooOoo2.OyIbF7L6XB(new o0000O0O(o000oo, 4));
                ooooOoo = this.BsUTWEAMAI.BsUTWEAMAI(0, FADE_IN_DURATION_MS);
            } else {
                o000OO o000oo2 = (o000OO) this.DxDJysLV5r;
                C1552OoooOoo Wja3o2vx622 = C1550OoooOo0.Wja3o2vx62(o000oo2.HISPj7KHQ7);
                Wja3o2vx622.HISPj7KHQ7(1.0f);
                Wja3o2vx622.cWbN6pumKk(FADE_IN_DURATION_MS);
                Wja3o2vx622.OyIbF7L6XB(new o0000O0O(o000oo2, 0));
                C1552OoooOoo ooooOoo3 = Wja3o2vx622;
                ooooOoo2 = this.BsUTWEAMAI.BsUTWEAMAI(8, FADE_OUT_DURATION_MS);
                ooooOoo = ooooOoo3;
            }
            C0576OooO0OO oooO0OO = new C0576OooO0OO();
            ArrayList arrayList = oooO0OO.HISPj7KHQ7;
            arrayList.add(ooooOoo2);
            ooooOoo.OooO00o(ooooOoo2.eyd3OXAZgV());
            arrayList.add(ooooOoo);
            oooO0OO.cWbN6pumKk();
        } else if (z) {
            ((o000OO) this.DxDJysLV5r).HISPj7KHQ7.setVisibility(4);
            this.BsUTWEAMAI.setVisibility(0);
        } else {
            ((o000OO) this.DxDJysLV5r).HISPj7KHQ7.setVisibility(0);
            this.BsUTWEAMAI.setVisibility(8);
        }
    }

    public final void OooO0OO(boolean z) {
        if (!this.mDisplayHomeAsUpSet) {
            OooO0Oo(z);
        }
    }

    public final void OooO0Oo(boolean z) {
        OooOO0o(z ? 4 : 0, 4);
    }

    public final void OooO0o(boolean z) {
        C0576OooO0OO oooO0OO;
        this.mShowHideAnimationEnabled = z;
        if (!z && (oooO0OO = this.OooO0OO) != null) {
            oooO0OO.HISPj7KHQ7();
        }
    }

    public final void OooO0o0() {
        OooOO0o(16, 16);
    }

    public final void OooO0oO(CharSequence charSequence) {
        ((o000OO) this.DxDJysLV5r).SJowARcXwM(charSequence);
    }

    public final C0585eyd3OXAZgV OooO0oo(OooOOO0 oooOOO0) {
        C0642Oooo0o oooo0o = this.cWbN6pumKk;
        if (oooo0o != null) {
            oooo0o.HISPj7KHQ7();
        }
        this.Wja3o2vx62.setHideOnContentScrollEnabled(false);
        this.BsUTWEAMAI.OooO00o();
        C0642Oooo0o oooo0o2 = new C0642Oooo0o(this, this.BsUTWEAMAI.getContext(), oooOOO0);
        if (!oooo0o2.OooOO0()) {
            return null;
        }
        this.cWbN6pumKk = oooo0o2;
        oooo0o2.OooO00o();
        this.BsUTWEAMAI.cWbN6pumKk(oooo0o2);
        OooO(true);
        return oooo0o2;
    }

    public final void OooOO0(View view) {
        C0710OoooOo0 ooooOo0;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(R.id.decor_content_parent);
        this.Wja3o2vx62 = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        View findViewById = view.findViewById(R.id.action_bar);
        if (findViewById instanceof C0710OoooOo0) {
            ooooOo0 = (C0710OoooOo0) findViewById;
        } else if (findViewById instanceof Toolbar) {
            ooooOo0 = ((Toolbar) findViewById).getWrapper();
        } else {
            throw new IllegalStateException("Can't make a decor toolbar out of ".concat(findViewById != null ? findViewById.getClass().getSimpleName() : "null"));
        }
        this.DxDJysLV5r = ooooOo0;
        this.BsUTWEAMAI = (ActionBarContextView) view.findViewById(R.id.action_context_bar);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(R.id.action_bar_container);
        this.eyd3OXAZgV = actionBarContainer;
        C0710OoooOo0 ooooOo02 = this.DxDJysLV5r;
        if (ooooOo02 == null || this.BsUTWEAMAI == null || actionBarContainer == null) {
            throw new IllegalStateException(C0645Oooo0oo.class.getSimpleName().concat(" can only be used with a compatible window decor layout"));
        }
        this.HISPj7KHQ7 = ((o000OO) ooooOo02).HISPj7KHQ7.getContext();
        if ((((o000OO) this.DxDJysLV5r).HISPj7KHQ7() & 4) != 0) {
            this.mDisplayHomeAsUpSet = true;
        }
        C0573HISPj7KHQ7 Wja3o2vx622 = C0573HISPj7KHQ7.Wja3o2vx62(this.HISPj7KHQ7);
        boolean HISPj7KHQ72 = Wja3o2vx622.HISPj7KHQ7();
        this.DxDJysLV5r.getClass();
        OooOOO0(Wja3o2vx622.BsUTWEAMAI());
        TypedArray obtainStyledAttributes = this.HISPj7KHQ7.obtainStyledAttributes((AttributeSet) null, C0615HISPj7KHQ7.HISPj7KHQ7, R.attr.actionBarStyle, 0);
        if (obtainStyledAttributes.getBoolean(14, false)) {
            if (this.Wja3o2vx62.OooO0o0()) {
                this.OooO0Oo = true;
                this.Wja3o2vx62.setHideOnContentScrollEnabled(true);
            } else {
                throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
            }
        }
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(12, 0);
        if (dimensionPixelSize != 0) {
            ActionBarContainer actionBarContainer2 = this.eyd3OXAZgV;
            int i = C1550OoooOo0.HISPj7KHQ7;
            C1545OoooO00.OooO0OO(actionBarContainer2, (float) dimensionPixelSize);
        }
        obtainStyledAttributes.recycle();
    }

    public final void OooOO0O(int i) {
        this.mCurWindowVisibility = i;
    }

    public final void OooOO0o(int i, int i2) {
        int HISPj7KHQ72 = ((o000OO) this.DxDJysLV5r).HISPj7KHQ7();
        if ((i2 & 4) != 0) {
            this.mDisplayHomeAsUpSet = true;
        }
        ((o000OO) this.DxDJysLV5r).eyd3OXAZgV((i & i2) | ((~i2) & HISPj7KHQ72));
    }

    public final void OooOOO(boolean z) {
        boolean z2 = this.mShowingForMode || !this.OooO0O0;
        View view = this.R7N8DF4OVS;
        eyd3OXAZgV eyd3oxazgv = this.OooO0oO;
        if (z2) {
            if (!this.mNowShowing) {
                this.mNowShowing = true;
                C0576OooO0OO oooO0OO = this.OooO0OO;
                if (oooO0OO != null) {
                    oooO0OO.HISPj7KHQ7();
                }
                this.eyd3OXAZgV.setVisibility(0);
                int i = this.mCurWindowVisibility;
                C0643Oooo0o0 oooo0o0 = this.OooO0o;
                if (i != 0 || (!this.mShowHideAnimationEnabled && !z)) {
                    this.eyd3OXAZgV.setAlpha(1.0f);
                    this.eyd3OXAZgV.setTranslationY(0.0f);
                    if (this.OooO00o && view != null) {
                        view.setTranslationY(0.0f);
                    }
                    oooo0o0.eyd3OXAZgV((View) null);
                } else {
                    this.eyd3OXAZgV.setTranslationY(0.0f);
                    float f = (float) (-this.eyd3OXAZgV.getHeight());
                    if (z) {
                        int[] iArr = {0, 0};
                        this.eyd3OXAZgV.getLocationInWindow(iArr);
                        f -= (float) iArr[1];
                    }
                    this.eyd3OXAZgV.setTranslationY(f);
                    C0576OooO0OO oooO0OO2 = new C0576OooO0OO();
                    C1552OoooOoo Wja3o2vx622 = C1550OoooOo0.Wja3o2vx62(this.eyd3OXAZgV);
                    Wja3o2vx622.OooO0o0(0.0f);
                    Wja3o2vx622.OooO0O0(eyd3oxazgv);
                    oooO0OO2.eyd3OXAZgV(Wja3o2vx622);
                    if (this.OooO00o && view != null) {
                        view.setTranslationY(f);
                        C1552OoooOoo Wja3o2vx623 = C1550OoooOo0.Wja3o2vx62(view);
                        Wja3o2vx623.OooO0o0(0.0f);
                        oooO0OO2.eyd3OXAZgV(Wja3o2vx623);
                    }
                    oooO0OO2.BsUTWEAMAI(sShowInterpolator);
                    oooO0OO2.DxDJysLV5r();
                    oooO0OO2.R7N8DF4OVS(oooo0o0);
                    this.OooO0OO = oooO0OO2;
                    oooO0OO2.cWbN6pumKk();
                }
                ActionBarOverlayLayout actionBarOverlayLayout = this.Wja3o2vx62;
                if (actionBarOverlayLayout != null) {
                    int i2 = C1550OoooOo0.HISPj7KHQ7;
                    C1542Oooo0oo.eyd3OXAZgV(actionBarOverlayLayout);
                }
            }
        } else if (this.mNowShowing) {
            this.mNowShowing = false;
            C0576OooO0OO oooO0OO3 = this.OooO0OO;
            if (oooO0OO3 != null) {
                oooO0OO3.HISPj7KHQ7();
            }
            int i3 = this.mCurWindowVisibility;
            C0643Oooo0o0 oooo0o02 = this.OooO0o0;
            if (i3 != 0 || (!this.mShowHideAnimationEnabled && !z)) {
                oooo0o02.eyd3OXAZgV((View) null);
                return;
            }
            this.eyd3OXAZgV.setAlpha(1.0f);
            this.eyd3OXAZgV.setTransitioning(true);
            C0576OooO0OO oooO0OO4 = new C0576OooO0OO();
            float f2 = (float) (-this.eyd3OXAZgV.getHeight());
            if (z) {
                int[] iArr2 = {0, 0};
                this.eyd3OXAZgV.getLocationInWindow(iArr2);
                f2 -= (float) iArr2[1];
            }
            C1552OoooOoo Wja3o2vx624 = C1550OoooOo0.Wja3o2vx62(this.eyd3OXAZgV);
            Wja3o2vx624.OooO0o0(f2);
            Wja3o2vx624.OooO0O0(eyd3oxazgv);
            oooO0OO4.eyd3OXAZgV(Wja3o2vx624);
            if (this.OooO00o && view != null) {
                C1552OoooOoo Wja3o2vx625 = C1550OoooOo0.Wja3o2vx62(view);
                Wja3o2vx625.OooO0o0(f2);
                oooO0OO4.eyd3OXAZgV(Wja3o2vx625);
            }
            oooO0OO4.BsUTWEAMAI(sHideInterpolator);
            oooO0OO4.DxDJysLV5r();
            oooO0OO4.R7N8DF4OVS(oooo0o02);
            this.OooO0OO = oooO0OO4;
            oooO0OO4.cWbN6pumKk();
        }
    }

    public final void OooOOO0(boolean z) {
        this.mHasEmbeddedTabs = z;
        if (!z) {
            ((o000OO) this.DxDJysLV5r).DxDJysLV5r();
            this.eyd3OXAZgV.setTabContainer((o000000O) null);
        } else {
            this.eyd3OXAZgV.setTabContainer((o000000O) null);
            ((o000OO) this.DxDJysLV5r).DxDJysLV5r();
        }
        boolean z2 = false;
        boolean z3 = ((o000OO) this.DxDJysLV5r).Wja3o2vx62() == 2;
        ((o000OO) this.DxDJysLV5r).HISPj7KHQ7.setCollapsible(!this.mHasEmbeddedTabs && z3);
        ActionBarOverlayLayout actionBarOverlayLayout = this.Wja3o2vx62;
        if (!this.mHasEmbeddedTabs && z3) {
            z2 = true;
        }
        actionBarOverlayLayout.setHasNonEmbeddedTabs(z2);
    }

    public final boolean OyIbF7L6XB(int i, KeyEvent keyEvent) {
        C0744OooO0Oo eyd3OXAZgV2;
        C0642Oooo0o oooo0o = this.cWbN6pumKk;
        if (oooo0o == null || (eyd3OXAZgV2 = oooo0o.eyd3OXAZgV()) == null) {
            return false;
        }
        boolean z = true;
        if (KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() == 1) {
            z = false;
        }
        eyd3OXAZgV2.setQwertyMode(z);
        return eyd3OXAZgV2.performShortcut(i, keyEvent, 0);
    }

    public final boolean Wja3o2vx62() {
        C0710OoooOo0 ooooOo0 = this.DxDJysLV5r;
        if (ooooOo0 == null || !((o000OO) ooooOo0).HISPj7KHQ7.OooO0o0()) {
            return false;
        }
        ((o000OO) this.DxDJysLV5r).HISPj7KHQ7.DxDJysLV5r();
        return true;
    }

    public final void cWbN6pumKk() {
        OooOOO0(C0573HISPj7KHQ7.Wja3o2vx62(this.HISPj7KHQ7).BsUTWEAMAI());
    }

    public final void eyd3OXAZgV(boolean z) {
        if (z != this.mLastMenuVisibility) {
            this.mLastMenuVisibility = z;
            if (this.mMenuVisibilityListeners.size() > 0) {
                C2371HISPj7KHQ7.OooOo00(this.mMenuVisibilityListeners.get(0));
                throw null;
            }
        }
    }

    public C0645Oooo0oo(boolean z, Activity activity) {
        this.mActivity = activity;
        View decorView = activity.getWindow().getDecorView();
        OooOO0(decorView);
        if (!z) {
            this.R7N8DF4OVS = decorView.findViewById(16908290);
        }
    }
}
