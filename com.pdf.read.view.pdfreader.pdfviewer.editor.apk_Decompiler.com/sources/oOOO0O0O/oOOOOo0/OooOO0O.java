package oOOO0O0O.OooOoO0;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.media.AudioManager;
import android.os.Bundle;
import android.supportv1.v7.appcompat.R;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import oOOO0O0O.OooOO0.C0420OooOoo0;
import oOOO0O0O.OooOo.BsUTWEAMAI;
import oOOO0O0O.OooOo0O.C0454DxDJysLV5r;
import oOOO0O0O.OooOo0O.C0456R7N8DF4OVS;
import oOOO0O0O.OooOo0O.cWbN6pumKk;
import oOOO0O0O.OooOoo.C0479BsUTWEAMAI;
import oOOO0O0O.OooOoo.C0480DxDJysLV5r;
import oOOO0O0O.OooOoo.C0484eyd3OXAZgV;
import oOOO0O0O.OooOoo.OooO00o;
import oOOO0O0O.OooOooO.C0497R7N8DF4OVS;
import oOOO0O0O.OooOooO.C0500cWbN6pumKk;
import oOOO0O0O.OooOooo.C0512OooO0oO;
import oOOO0O0O.OooOooo.C0530OooOooo;
import oOOO0O0O.OooOooo.C0564eyd3OXAZgV;
import oOOO0O0O.OooOooo.Oooo000;
import oOOO0O0O.OooOooo.o0OOO0o;
import oOOO0O0O.OooOooo.oo000o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public final class OooOO0O extends OyIbF7L6XB implements C0497R7N8DF4OVS, LayoutInflater.Factory2 {
    private static final boolean DEBUG = false;
    private static final boolean IS_PRE_LOLLIPOP = false;
    private static final String KEY_LOCAL_NIGHT_MODE = "appcompat:local_night_mode";
    private static boolean sInstalledExceptionHandler;
    private static final int[] sWindowBackgroundStyleable = {16842836};
    private C0464OooO0Oo mActionMenuPresenterCallback;
    private OooOOOO mAppCompatViewInflater;
    private boolean mApplyDayNightCalled;
    private C0466OooO0oO mAutoNightModeManager;
    private boolean mClosingActionMenu;
    private Oooo000 mDecorContentParent;
    private boolean mEnableDefaultActionBarUp;
    private boolean mFeatureIndeterminateProgress;
    private boolean mFeatureProgress;
    private boolean mHandleNativeActionModes = true;
    private final Runnable mInvalidatePanelMenuRunnable = new OooO00o(this, 0);
    private int mLocalNightMode = -100;
    private boolean mLongPressBackDown;
    private OooOO0 mPanelMenuPresenterCallback;
    private OooO[] mPanels;
    private OooO mPreparedPanel;
    private View mStatusGuard;
    private ViewGroup mSubDecor;
    private boolean mSubDecorInstalled;
    private Rect mTempRect1;
    private Rect mTempRect2;
    private CharSequence mTitle;
    private TextView mTitleView;
    public OooO00o o000;
    public PopupWindow o0000OO;
    public C0484eyd3OXAZgV o0000OO0;
    public C0564eyd3OXAZgV o0000OOO;
    public final SJowARcXwM o0000OOo;
    public final Context o0000Oo;
    public final OooO0o o0000Oo0;
    public cWbN6pumKk o0000OoO = null;
    public boolean o0000o;
    public boolean o0000o0;
    public int o0000o0O;
    public boolean o0000o0o;
    public boolean o0000oO0;
    public OooO00o o0000oOO;
    public final Window.Callback o0000oOo;
    public boolean o0000oo0;
    public boolean o0000ooO;
    public final Window o000O000;
    public boolean o000OoO;

    public OooOO0O(Context context, Window window, SJowARcXwM sJowARcXwM) {
        this.o0000Oo = context;
        this.o000O000 = window;
        this.o0000OOo = sJowARcXwM;
        Window.Callback callback = window.getCallback();
        this.o0000oOo = callback;
        if (!(callback instanceof OooO0o)) {
            OooO0o oooO0o = new OooO0o(this, callback);
            this.o0000Oo0 = oooO0o;
            window.setCallback(oooO0o);
            oo000o OooO0o = oo000o.OooO0o(context, (AttributeSet) null, sWindowBackgroundStyleable);
            Drawable R7N8DF4OVS = OooO0o.R7N8DF4OVS(0);
            if (R7N8DF4OVS != null) {
                window.setBackgroundDrawable(R7N8DF4OVS);
            }
            OooO0o.OooO0oo();
            return;
        }
        throw new IllegalStateException("AppCompat has already installed itself into the Window");
    }

    public final void BsUTWEAMAI() {
        LayoutInflater from = LayoutInflater.from(this.o0000Oo);
        if (from.getFactory() == null) {
            from.setFactory2(this);
        } else if (!(from.getFactory2() instanceof OooOO0O)) {
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
    }

    public final boolean HISPj7KHQ7(C0500cWbN6pumKk cwbn6pumkk, MenuItem menuItem) {
        OooO OooOOOo;
        Window.Callback callback = this.o000O000.getCallback();
        if (callback == null || this.o0000o || (OooOOOo = OooOOOo(cwbn6pumkk.OooO())) == null) {
            return false;
        }
        return callback.onMenuItemSelected(OooOOOo.DxDJysLV5r, menuItem);
    }

    public final void OooO(int i, OooO oooO, C0500cWbN6pumKk cwbn6pumkk) {
        if (cwbn6pumkk == null) {
            if (oooO == null && i >= 0) {
                OooO[] oooOArr = this.mPanels;
                if (i < oooOArr.length) {
                    oooO = oooOArr[i];
                }
            }
            if (oooO != null) {
                cwbn6pumkk = oooO.OooO0OO;
            }
        }
        if ((oooO == null || oooO.SJowARcXwM) && !this.o0000o) {
            this.o0000oOo.onPanelClosed(i, cwbn6pumkk);
        }
    }

    public final void OooO00o(Bundle bundle) {
        int i = this.mLocalNightMode;
        if (i != -100) {
            bundle.putInt(KEY_LOCAL_NIGHT_MODE, i);
        }
    }

    public final void OooO0O0() {
        OooOOo();
        C0466OooO0oO oooO0oO = this.mAutoNightModeManager;
        if (oooO0oO != null) {
            oooO0oO.HISPj7KHQ7();
        }
    }

    public final boolean OooO0OO(int i) {
        if (i == 8) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
            i = 108;
        } else if (i == 9) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
            i = 109;
        }
        if (this.o000OoO && i == 108) {
            return false;
        }
        if (this.o0000o0 && i == 1) {
            this.o0000o0 = false;
        }
        if (i == 1) {
            OooOoOO();
            this.o000OoO = true;
            return true;
        } else if (i == 2) {
            OooOoOO();
            this.mFeatureProgress = true;
            return true;
        } else if (i == 5) {
            OooOoOO();
            this.mFeatureIndeterminateProgress = true;
            return true;
        } else if (i == 10) {
            OooOoOO();
            this.o0000ooO = true;
            return true;
        } else if (i == 108) {
            OooOoOO();
            this.o0000o0 = true;
            return true;
        } else if (i != 109) {
            return this.o000O000.requestFeature(i);
        } else {
            OooOoOO();
            this.o0000oo0 = true;
            return true;
        }
    }

    public final void OooO0Oo(int i) {
        OooOOOO();
        ViewGroup viewGroup = (ViewGroup) this.mSubDecor.findViewById(16908290);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.o0000Oo).inflate(i, viewGroup);
        this.o0000oOo.onContentChanged();
    }

    public final void OooO0o(View view, ViewGroup.LayoutParams layoutParams) {
        OooOOOO();
        ViewGroup viewGroup = (ViewGroup) this.mSubDecor.findViewById(16908290);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.o0000oOo.onContentChanged();
    }

    public final void OooO0o0(View view) {
        OooOOOO();
        ViewGroup viewGroup = (ViewGroup) this.mSubDecor.findViewById(16908290);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.o0000oOo.onContentChanged();
    }

    public final void OooO0oO(CharSequence charSequence) {
        this.mTitle = charSequence;
        TextView textView = this.mTitleView;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public final void OooO0oo() {
        C0530OooOooo oooOooo = (C0530OooOooo) this.mSubDecor.findViewById(16908290);
        View decorView = this.o000O000.getDecorView();
        oooOooo.HISPj7KHQ7(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        TypedArray obtainStyledAttributes = this.o0000Oo.obtainStyledAttributes(R.styleable.AppCompatTheme);
        obtainStyledAttributes.getValue(R.styleable.AppCompatTheme_windowMinWidthMajor, oooOooo.getMinWidthMajor());
        obtainStyledAttributes.getValue(R.styleable.AppCompatTheme_windowMinWidthMinor, oooOooo.getMinWidthMinor());
        if (obtainStyledAttributes.hasValue(R.styleable.AppCompatTheme_windowFixedWidthMajor)) {
            obtainStyledAttributes.getValue(R.styleable.AppCompatTheme_windowFixedWidthMajor, oooOooo.getFixedWidthMajor());
        }
        if (obtainStyledAttributes.hasValue(R.styleable.AppCompatTheme_windowFixedWidthMinor)) {
            obtainStyledAttributes.getValue(R.styleable.AppCompatTheme_windowFixedWidthMinor, oooOooo.getFixedWidthMinor());
        }
        if (obtainStyledAttributes.hasValue(R.styleable.AppCompatTheme_windowFixedHeightMajor)) {
            obtainStyledAttributes.getValue(R.styleable.AppCompatTheme_windowFixedHeightMajor, oooOooo.getFixedHeightMajor());
        }
        if (obtainStyledAttributes.hasValue(R.styleable.AppCompatTheme_windowFixedHeightMinor)) {
            obtainStyledAttributes.getValue(R.styleable.AppCompatTheme_windowFixedHeightMinor, oooOooo.getFixedHeightMinor());
        }
        obtainStyledAttributes.recycle();
        oooOooo.requestLayout();
    }

    public final void OooOO0(OooO oooO, boolean z) {
        C0467OooO0oo oooO0oo;
        if (z) {
            int i = oooO.DxDJysLV5r;
        }
        WindowManager windowManager = (WindowManager) this.o0000Oo.getSystemService("window");
        if (!(windowManager == null || !oooO.SJowARcXwM || (oooO0oo = oooO.eyd3OXAZgV) == null)) {
            windowManager.removeView(oooO0oo);
            if (z) {
                OooO(oooO.DxDJysLV5r, oooO, (C0500cWbN6pumKk) null);
            }
        }
        oooO.OyIbF7L6XB = false;
        oooO.cWbN6pumKk = false;
        oooO.SJowARcXwM = false;
        oooO.OooO0o = null;
        oooO.OooO0Oo = true;
        if (this.mPreparedPanel == oooO) {
            this.mPreparedPanel = null;
        }
    }

    public final ViewGroup OooOO0O() {
        ViewGroup viewGroup;
        TypedArray obtainStyledAttributes = this.o0000Oo.obtainStyledAttributes(R.styleable.AppCompatTheme);
        if (obtainStyledAttributes.hasValue(R.styleable.AppCompatTheme_windowActionBar)) {
            if (obtainStyledAttributes.getBoolean(R.styleable.AppCompatTheme_windowNoTitle, false)) {
                OooO0OO(1);
            } else if (obtainStyledAttributes.getBoolean(R.styleable.AppCompatTheme_windowActionBar, false)) {
                OooO0OO(108);
            }
            if (obtainStyledAttributes.getBoolean(R.styleable.AppCompatTheme_windowActionBarOverlay, false)) {
                OooO0OO(109);
            }
            if (obtainStyledAttributes.getBoolean(R.styleable.AppCompatTheme_windowActionModeOverlay, false)) {
                OooO0OO(10);
            }
            this.o0000oO0 = obtainStyledAttributes.getBoolean(R.styleable.AppCompatTheme_android_windowIsFloating, false);
            obtainStyledAttributes.recycle();
            this.o000O000.getDecorView();
            LayoutInflater from = LayoutInflater.from(this.o0000Oo);
            if (this.o000OoO) {
                viewGroup = (ViewGroup) from.inflate(this.o0000ooO ? R.layout.abc_screen_simple_overlay_action_mode : R.layout.abc_screen_simple, (ViewGroup) null);
                C0456R7N8DF4OVS.cWbN6pumKk(viewGroup, new OooO0O0(this));
            } else if (this.o0000oO0) {
                viewGroup = (ViewGroup) from.inflate(R.layout.abc_dialog_title_material, (ViewGroup) null);
                this.o0000oo0 = false;
                this.o0000o0 = false;
            } else if (this.o0000o0) {
                TypedValue typedValue = new TypedValue();
                this.o0000Oo.getTheme().resolveAttribute(R.attr.actionBarTheme, typedValue, true);
                C2371HISPj7KHQ7.OooOOo(((ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new C0480DxDJysLV5r(this.o0000Oo, typedValue.resourceId) : this.o0000Oo).inflate(R.layout.abc_screen_toolbar, (ViewGroup) null)).findViewById(R.id.decor_content_parent));
                this.o000O000.getCallback();
                throw null;
            } else {
                viewGroup = null;
            }
            if (viewGroup != null) {
                this.mTitleView = (TextView) viewGroup.findViewById(R.id.title);
                o0OOO0o.Wja3o2vx62(viewGroup);
                C0530OooOooo oooOooo = (C0530OooOooo) viewGroup.findViewById(R.id.action_bar_activity_content);
                ViewGroup viewGroup2 = (ViewGroup) this.o000O000.findViewById(16908290);
                if (viewGroup2 != null) {
                    while (viewGroup2.getChildCount() > 0) {
                        View childAt = viewGroup2.getChildAt(0);
                        viewGroup2.removeViewAt(0);
                        oooOooo.addView(childAt);
                    }
                    viewGroup2.setId(-1);
                    oooOooo.setId(16908290);
                    if (viewGroup2 instanceof FrameLayout) {
                        ((FrameLayout) viewGroup2).setForeground((Drawable) null);
                    }
                }
                this.o000O000.setContentView(viewGroup);
                oooOooo.setAttachListener(new OooO0O0(this));
                return viewGroup;
            }
            throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.o0000o0 + ", windowActionBarOverlay: " + this.o0000oo0 + ", android:windowIsFloating: " + this.o0000oO0 + ", windowActionModeOverlay: " + this.o0000ooO + ", windowNoTitle: " + this.o000OoO + " }");
        }
        obtainStyledAttributes.recycle();
        throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x006a, code lost:
        if (((org.xmlpull.v1.XmlPullParser) r12).getDepth() > 1) goto L_0x006c;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.view.View OooOO0o(android.view.View r9, java.lang.String r10, android.content.Context r11, android.util.AttributeSet r12) {
        /*
            r8 = this;
            oOOO0O0O.OooOoO0.OooOOOO r0 = r8.mAppCompatViewInflater
            if (r0 != 0) goto L_0x0059
            android.content.Context r0 = r8.o0000Oo
            int[] r1 = android.supportv1.v7.appcompat.R.styleable.AppCompatTheme
            android.content.res.TypedArray r0 = r0.obtainStyledAttributes(r1)
            int r1 = android.supportv1.v7.appcompat.R.styleable.AppCompatTheme_viewInflaterClass
            java.lang.String r0 = r0.getString(r1)
            if (r0 == 0) goto L_0x0052
            java.lang.Class<oOOO0O0O.OooOoO0.OooOOOO> r1 = oOOO0O0O.OooOoO0.OooOOOO.class
            java.lang.String r1 = r1.getName()
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L_0x0021
            goto L_0x0052
        L_0x0021:
            java.lang.Class r1 = java.lang.Class.forName(r0)     // Catch:{ all -> 0x0033 }
            r2 = 0
            java.lang.reflect.Constructor r1 = r1.getDeclaredConstructor(r2)     // Catch:{ all -> 0x0033 }
            java.lang.Object r1 = r1.newInstance(r2)     // Catch:{ all -> 0x0033 }
            oOOO0O0O.OooOoO0.OooOOOO r1 = (oOOO0O0O.OooOoO0.OooOOOO) r1     // Catch:{ all -> 0x0033 }
            r8.mAppCompatViewInflater = r1     // Catch:{ all -> 0x0033 }
            goto L_0x0059
        L_0x0033:
            r1 = move-exception
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Failed to instantiate custom view inflater "
            r2.<init>(r3)
            r2.append(r0)
            java.lang.String r0 = ". Falling back to default."
            r2.append(r0)
            java.lang.String r0 = "AppCompatDelegate"
            java.lang.String r2 = r2.toString()
            android.util.Log.i(r0, r2, r1)
            oOOO0O0O.OooOoO0.OooOOOO r0 = new oOOO0O0O.OooOoO0.OooOOOO
            r0.<init>()
            goto L_0x0057
        L_0x0052:
            oOOO0O0O.OooOoO0.OooOOOO r0 = new oOOO0O0O.OooOoO0.OooOOOO
            r0.<init>()
        L_0x0057:
            r8.mAppCompatViewInflater = r0
        L_0x0059:
            boolean r7 = IS_PRE_LOLLIPOP
            r0 = 0
            if (r7 == 0) goto L_0x0094
            boolean r1 = r12 instanceof org.xmlpull.v1.XmlPullParser
            r2 = 1
            if (r1 == 0) goto L_0x006e
            r1 = r12
            org.xmlpull.v1.XmlPullParser r1 = (org.xmlpull.v1.XmlPullParser) r1
            int r1 = r1.getDepth()
            if (r1 <= r2) goto L_0x0094
        L_0x006c:
            r0 = r2
            goto L_0x0094
        L_0x006e:
            r1 = r9
            android.view.ViewParent r1 = (android.view.ViewParent) r1
            if (r1 != 0) goto L_0x0074
            goto L_0x0094
        L_0x0074:
            android.view.Window r3 = r8.o000O000
            android.view.View r3 = r3.getDecorView()
        L_0x007a:
            if (r1 != 0) goto L_0x007d
            goto L_0x006c
        L_0x007d:
            if (r1 == r3) goto L_0x0094
            boolean r4 = r1 instanceof android.view.View
            if (r4 == 0) goto L_0x0094
            r4 = r1
            android.view.View r4 = (android.view.View) r4
            int r5 = oOOO0O0O.OooOo0O.C0456R7N8DF4OVS.HISPj7KHQ7
            boolean r4 = r4.isAttachedToWindow()
            if (r4 == 0) goto L_0x008f
            goto L_0x0094
        L_0x008f:
            android.view.ViewParent r1 = r1.getParent()
            goto L_0x007a
        L_0x0094:
            r6 = r0
            oOOO0O0O.OooOoO0.OooOOOO r1 = r8.mAppCompatViewInflater
            int r0 = oOOO0O0O.OooOooo.o00oO0O.HISPj7KHQ7
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            android.view.View r9 = r1.HISPj7KHQ7(r2, r3, r4, r5, r6, r7)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.OooOoO0.OooOO0O.OooOO0o(android.view.View, java.lang.String, android.content.Context, android.util.AttributeSet):android.view.View");
    }

    public final void OooOOO(int i) {
        OooO OooOOo0 = OooOOo0(i);
        if (OooOOo0.OooO0OO != null) {
            Bundle bundle = new Bundle();
            OooOOo0.OooO0OO.OooOOo(bundle);
            if (bundle.size() > 0) {
                OooOOo0.BsUTWEAMAI = bundle;
            }
            OooOOo0.OooO0OO.OooOoO0();
            OooOOo0.OooO0OO.clear();
        }
        OooOOo0.OooO0o0 = true;
        OooOOo0.OooO0Oo = true;
    }

    public final boolean OooOOO0(KeyEvent keyEvent) {
        boolean z;
        boolean z2;
        Window.Callback callback = this.o0000oOo;
        if (((callback instanceof C0454DxDJysLV5r) || (callback instanceof OooOOO0)) && this.o000O000.getDecorView() != null) {
            int i = C0456R7N8DF4OVS.HISPj7KHQ7;
        }
        boolean z3 = true;
        if (keyEvent.getKeyCode() == 82 && callback.dispatchKeyEvent(keyEvent)) {
            return true;
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyEvent.getAction() == 0) {
            if (keyCode == 4) {
                if ((keyEvent.getFlags() & 128) == 0) {
                    z3 = false;
                }
                this.mLongPressBackDown = z3;
            } else if (keyCode == 82) {
                if (keyEvent.getRepeatCount() != 0) {
                    return true;
                }
                OooO OooOOo0 = OooOOo0(0);
                if (OooOOo0.SJowARcXwM) {
                    return true;
                }
                OooOo(OooOOo0, keyEvent);
                return true;
            }
        } else if (keyCode == 4) {
            boolean z4 = this.mLongPressBackDown;
            this.mLongPressBackDown = false;
            OooO OooOOo02 = OooOOo0(0);
            if (!OooOOo02.SJowARcXwM) {
                C0484eyd3OXAZgV eyd3oxazgv = this.o0000OO0;
                if (eyd3oxazgv != null) {
                    eyd3oxazgv.Wja3o2vx62();
                    z = true;
                } else {
                    OooOOo();
                    z = false;
                }
                if (z) {
                    return true;
                }
            } else if (z4) {
                return true;
            } else {
                OooOO0(OooOOo02, true);
                return true;
            }
        } else if (keyCode == 82) {
            if (this.o0000OO0 != null) {
                return true;
            }
            OooO OooOOo03 = OooOOo0(0);
            boolean z5 = OooOOo03.SJowARcXwM;
            if (z5 || OooOOo03.cWbN6pumKk) {
                OooOO0(OooOOo03, true);
            } else {
                if (OooOOo03.OyIbF7L6XB) {
                    if (OooOOo03.OooO0o0) {
                        OooOOo03.OyIbF7L6XB = false;
                        z2 = OooOo(OooOOo03, keyEvent);
                    } else {
                        z2 = true;
                    }
                    if (z2) {
                        OooOo0O(OooOOo03, keyEvent);
                        z5 = true;
                    }
                }
                z5 = false;
            }
            if (!z5) {
                return true;
            }
            AudioManager audioManager = (AudioManager) this.o0000Oo.getSystemService(MimeTypes.BASE_TYPE_AUDIO);
            if (audioManager != null) {
                audioManager.playSoundEffect(0);
                return true;
            }
            Log.w("AppCompatDelegate", "Couldn't get audio manager");
            return true;
        }
        return false;
    }

    public final void OooOOOO() {
        TextView textView;
        if (!this.mSubDecorInstalled) {
            this.mSubDecor = OooOO0O();
            Window.Callback callback = this.o0000oOo;
            CharSequence title = callback instanceof Activity ? ((Activity) callback).getTitle() : this.mTitle;
            if (!TextUtils.isEmpty(title) && (textView = this.mTitleView) != null) {
                textView.setText(title);
            }
            OooO0oo();
            this.mSubDecorInstalled = true;
            OooO OooOOo0 = OooOOo0(0);
            if (!this.o0000o && OooOOo0.OooO0OO == null) {
                OooOOoo(108);
            }
        }
    }

    public final OooO OooOOOo(C0500cWbN6pumKk cwbn6pumkk) {
        OooO[] oooOArr = this.mPanels;
        int length = oooOArr != null ? oooOArr.length : 0;
        for (int i = 0; i < length; i++) {
            OooO oooO = oooOArr[i];
            if (oooO != null && oooO.OooO0OO == cwbn6pumkk) {
                return oooO;
            }
        }
        return null;
    }

    public final void OooOOo() {
        OooOOOO();
        if (this.o0000o0) {
            Window.Callback callback = this.o0000oOo;
            if (callback instanceof Activity) {
                new C0473OooOo0((Activity) callback);
                throw null;
            } else if (callback instanceof Dialog) {
                new C0473OooOo0((Dialog) callback);
                throw null;
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v0, resolved type: oOOO0O0O.OooOoO0.OooO[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v1, resolved type: java.lang.Object[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v0, resolved type: oOOO0O0O.OooOoO0.OooO} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v2, resolved type: oOOO0O0O.OooOoO0.OooO[]} */
    /* JADX WARNING: type inference failed for: r2v1, types: [java.lang.Object, oOOO0O0O.OooOoO0.OooO] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.OooOoO0.OooO OooOOo0(int r5) {
        /*
            r4 = this;
            oOOO0O0O.OooOoO0.OooO[] r0 = r4.mPanels
            r1 = 0
            if (r0 == 0) goto L_0x0008
            int r2 = r0.length
            if (r2 > r5) goto L_0x0015
        L_0x0008:
            int r2 = r5 + 1
            oOOO0O0O.OooOoO0.OooO[] r2 = new oOOO0O0O.OooOoO0.OooO[r2]
            if (r0 == 0) goto L_0x0012
            int r3 = r0.length
            java.lang.System.arraycopy(r0, r1, r2, r1, r3)
        L_0x0012:
            r4.mPanels = r2
            r0 = r2
        L_0x0015:
            r2 = r0[r5]
            if (r2 != 0) goto L_0x0024
            oOOO0O0O.OooOoO0.OooO r2 = new oOOO0O0O.OooOoO0.OooO
            r2.<init>()
            r2.DxDJysLV5r = r5
            r2.OooO0Oo = r1
            r0[r5] = r2
        L_0x0024:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.OooOoO0.OooOO0O.OooOOo0(int):oOOO0O0O.OooOoO0.OooO");
    }

    public final void OooOOoo(int i) {
        this.o0000o0O = (1 << i) | this.o0000o0O;
        if (!this.o0000o0o) {
            View decorView = this.o000O000.getDecorView();
            Runnable runnable = this.mInvalidatePanelMenuRunnable;
            int i2 = C0456R7N8DF4OVS.HISPj7KHQ7;
            decorView.postOnAnimation(runnable);
            this.o0000o0o = true;
        }
    }

    public final boolean OooOo(OooO oooO, KeyEvent keyEvent) {
        if (this.o0000o) {
            return false;
        }
        if (oooO.OyIbF7L6XB) {
            return true;
        }
        OooO oooO2 = this.mPreparedPanel;
        if (!(oooO2 == null || oooO2 == oooO)) {
            OooOO0(oooO2, false);
        }
        Window.Callback callback = this.o000O000.getCallback();
        int i = oooO.DxDJysLV5r;
        if (callback != null) {
            oooO.Wja3o2vx62 = callback.onCreatePanelView(i);
        }
        if (oooO.Wja3o2vx62 == null) {
            C0500cWbN6pumKk cwbn6pumkk = oooO.OooO0OO;
            if (cwbn6pumkk == null || oooO.OooO0o0) {
                if (cwbn6pumkk == null) {
                    C0500cWbN6pumKk cwbn6pumkk2 = new C0500cWbN6pumKk(this.o0000Oo);
                    cwbn6pumkk2.OooOOoo(this);
                    oooO.Wja3o2vx62(cwbn6pumkk2);
                    if (oooO.OooO0OO == null) {
                        return false;
                    }
                }
                oooO.OooO0OO.OooOoO0();
                if (!callback.onCreatePanelMenu(i, oooO.OooO0OO)) {
                    oooO.Wja3o2vx62((C0500cWbN6pumKk) null);
                    return false;
                }
                oooO.OooO0o0 = false;
            }
            oooO.OooO0OO.OooOoO0();
            Bundle bundle = oooO.BsUTWEAMAI;
            if (bundle != null) {
                oooO.OooO0OO.OooOOo0(bundle);
                oooO.BsUTWEAMAI = null;
            }
            if (!callback.onPreparePanel(0, oooO.Wja3o2vx62, oooO.OooO0OO)) {
                oooO.OooO0OO.OooOo();
                return false;
            }
            oooO.OooO0OO.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
            oooO.OooO0OO.OooOo();
        }
        oooO.OyIbF7L6XB = true;
        oooO.cWbN6pumKk = false;
        this.mPreparedPanel = oooO;
        return true;
    }

    public final boolean OooOo0(KeyEvent keyEvent) {
        OooOOo();
        OooO oooO = this.mPreparedPanel;
        if (oooO == null || !OooOo0o(oooO, keyEvent.getKeyCode(), keyEvent)) {
            if (this.mPreparedPanel == null) {
                OooO OooOOo0 = OooOOo0(0);
                OooOo(OooOOo0, keyEvent);
                boolean OooOo0o = OooOo0o(OooOOo0, keyEvent.getKeyCode(), keyEvent);
                OooOOo0.OyIbF7L6XB = false;
                if (OooOo0o) {
                    return true;
                }
            }
            return false;
        }
        OooO oooO2 = this.mPreparedPanel;
        if (oooO2 != null) {
            oooO2.cWbN6pumKk = true;
        }
        return true;
    }

    public final boolean OooOo00() {
        return this.mHandleNativeActionModes;
    }

    public final void OooOo0O(OooO oooO, KeyEvent keyEvent) {
        int i;
        ViewGroup.LayoutParams layoutParams;
        if (!oooO.SJowARcXwM && !this.o0000o) {
            int i2 = oooO.DxDJysLV5r;
            Context context = this.o0000Oo;
            if (i2 != 0 || (context.getResources().getConfiguration().screenLayout & 15) != 4) {
                Window.Callback callback = this.o000O000.getCallback();
                if (callback == null || callback.onMenuOpened(i2, oooO.OooO0OO)) {
                    WindowManager windowManager = (WindowManager) context.getSystemService("window");
                    if (windowManager != null && OooOo(oooO, keyEvent)) {
                        C0467OooO0oo oooO0oo = oooO.eyd3OXAZgV;
                        if (oooO0oo == null || oooO.OooO0Oo) {
                            if (oooO0oo == null) {
                                OooOOo();
                                oooO.eyd3OXAZgV(context);
                                oooO.eyd3OXAZgV = new C0467OooO0oo(this, oooO.OooO0O0);
                                oooO.R7N8DF4OVS = 81;
                            } else if (oooO.OooO0Oo && oooO0oo.getChildCount() > 0) {
                                oooO.eyd3OXAZgV.removeAllViews();
                            }
                            View view = oooO.Wja3o2vx62;
                            if (view != null) {
                                oooO.OooO0o = view;
                                ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                                if (layoutParams2 == null) {
                                    layoutParams2 = new ViewGroup.LayoutParams(-2, -2);
                                }
                                oooO.eyd3OXAZgV.setBackgroundResource(oooO.HISPj7KHQ7);
                                ViewParent parent = oooO.OooO0o.getParent();
                                if (parent != null && (parent instanceof ViewGroup)) {
                                    ((ViewGroup) parent).removeView(oooO.OooO0o);
                                }
                                oooO.eyd3OXAZgV.addView(oooO.OooO0o, layoutParams2);
                                if (!oooO.OooO0o.hasFocus()) {
                                    oooO.OooO0o.requestFocus();
                                }
                            } else if (oooO.OooO0OO != null) {
                                if (this.mPanelMenuPresenterCallback == null) {
                                    this.mPanelMenuPresenterCallback = new OooOO0(this);
                                }
                                oooO.HISPj7KHQ7(this.mPanelMenuPresenterCallback);
                                oooO.OooO0o = null;
                                return;
                            } else {
                                return;
                            }
                        } else {
                            View view2 = oooO.Wja3o2vx62;
                            if (!(view2 == null || (layoutParams = view2.getLayoutParams()) == null || layoutParams.width != -1)) {
                                i = -1;
                                oooO.cWbN6pumKk = false;
                                WindowManager.LayoutParams layoutParams3 = new WindowManager.LayoutParams(i, -2, 0, 0, 1002, 8519680, -3);
                                layoutParams3.gravity = oooO.R7N8DF4OVS;
                                layoutParams3.windowAnimations = oooO.OooO0oO;
                                windowManager.addView(oooO.eyd3OXAZgV, layoutParams3);
                                oooO.SJowARcXwM = true;
                                return;
                            }
                        }
                        i = -2;
                        oooO.cWbN6pumKk = false;
                        WindowManager.LayoutParams layoutParams32 = new WindowManager.LayoutParams(i, -2, 0, 0, 1002, 8519680, -3);
                        layoutParams32.gravity = oooO.R7N8DF4OVS;
                        layoutParams32.windowAnimations = oooO.OooO0oO;
                        windowManager.addView(oooO.eyd3OXAZgV, layoutParams32);
                        oooO.SJowARcXwM = true;
                        return;
                    }
                    return;
                }
                OooOO0(oooO, true);
            }
        }
    }

    public final boolean OooOo0o(OooO oooO, int i, KeyEvent keyEvent) {
        C0500cWbN6pumKk cwbn6pumkk;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((oooO.OyIbF7L6XB || OooOo(oooO, keyEvent)) && (cwbn6pumkk = oooO.OooO0OO) != null) {
            return cwbn6pumkk.performShortcut(i, keyEvent, 1);
        }
        return false;
    }

    public final C0484eyd3OXAZgV OooOoO(C0465OooO0o0 oooO0o0) {
        C0480DxDJysLV5r dxDJysLV5r;
        cWbN6pumKk cwbn6pumkk = this.o0000OoO;
        if (cwbn6pumkk != null) {
            cwbn6pumkk.Wja3o2vx62();
        }
        C0484eyd3OXAZgV eyd3oxazgv = this.o0000OO0;
        if (eyd3oxazgv != null) {
            eyd3oxazgv.Wja3o2vx62();
        }
        if (this.o0000OOo != null) {
            boolean z = this.o0000o;
        }
        boolean z2 = false;
        if (this.o0000OOO == null) {
            if (this.o0000oO0) {
                TypedValue typedValue = new TypedValue();
                Resources.Theme theme = this.o0000Oo.getTheme();
                theme.resolveAttribute(R.attr.actionBarTheme, typedValue, true);
                if (typedValue.resourceId != 0) {
                    Resources.Theme newTheme = this.o0000Oo.getResources().newTheme();
                    newTheme.setTo(theme);
                    newTheme.applyStyle(typedValue.resourceId, true);
                    C0480DxDJysLV5r dxDJysLV5r2 = new C0480DxDJysLV5r(this.o0000Oo, 0);
                    dxDJysLV5r2.getTheme().setTo(newTheme);
                    dxDJysLV5r = dxDJysLV5r2;
                } else {
                    dxDJysLV5r = this.o0000Oo;
                }
                this.o0000OOO = new C0564eyd3OXAZgV(dxDJysLV5r);
                PopupWindow popupWindow = new PopupWindow(dxDJysLV5r, (AttributeSet) null, R.attr.actionModePopupWindowStyle);
                this.o0000OO = popupWindow;
                BsUTWEAMAI.HISPj7KHQ7(popupWindow);
                this.o0000OO.setContentView(this.o0000OOO);
                this.o0000OO.setWidth(-1);
                dxDJysLV5r.getTheme().resolveAttribute(R.attr.actionBarSize, typedValue, true);
                this.o0000OOO.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, dxDJysLV5r.getResources().getDisplayMetrics()));
                this.o0000OO.setHeight(-2);
                this.o000 = new OooO00o(this, 1);
            } else {
                C2371HISPj7KHQ7.OooOOo(this.mSubDecor.findViewById(R.id.action_mode_bar_stub));
            }
        }
        if (this.o0000OOO != null) {
            cWbN6pumKk cwbn6pumkk2 = this.o0000OoO;
            if (cwbn6pumkk2 != null) {
                cwbn6pumkk2.Wja3o2vx62();
            }
            this.o0000OOO.cWbN6pumKk();
            Context context = this.o0000OOO.getContext();
            C0564eyd3OXAZgV eyd3oxazgv2 = this.o0000OOO;
            if (this.o0000OO == null) {
                z2 = true;
            }
            C0479BsUTWEAMAI bsUTWEAMAI = new C0479BsUTWEAMAI(context, eyd3oxazgv2, oooO0o0, z2);
            if (!oooO0o0.Wja3o2vx62(bsUTWEAMAI, bsUTWEAMAI.DxDJysLV5r())) {
                this.o0000OO0 = null;
            } else {
                bsUTWEAMAI.OooO00o();
                this.o0000OOO.DxDJysLV5r(bsUTWEAMAI);
                throw null;
            }
        }
        return this.o0000OO0;
    }

    public final boolean OooOoO0() {
        ViewGroup viewGroup;
        if (this.mSubDecorInstalled && (viewGroup = this.mSubDecor) != null) {
            int i = C0456R7N8DF4OVS.HISPj7KHQ7;
            if (viewGroup.isLaidOut()) {
                return true;
            }
        }
        return false;
    }

    public final void OooOoOO() {
        if (this.mSubDecorInstalled) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    public final int OooOoo0(int i) {
        boolean z;
        boolean z2;
        C0564eyd3OXAZgV eyd3oxazgv = this.o0000OOO;
        int i2 = 0;
        if (eyd3oxazgv == null || !(eyd3oxazgv.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            z = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.o0000OOO.getLayoutParams();
            z = true;
            if (this.o0000OOO.isShown()) {
                if (this.mTempRect1 == null) {
                    this.mTempRect1 = new Rect();
                    this.mTempRect2 = new Rect();
                }
                Rect rect = this.mTempRect1;
                Rect rect2 = this.mTempRect2;
                rect.set(0, i, 0, 0);
                o0OOO0o.HISPj7KHQ7(this.mSubDecor, rect, rect2);
                if (marginLayoutParams.topMargin != (rect2.top == 0 ? i : 0)) {
                    marginLayoutParams.topMargin = i;
                    View view = this.mStatusGuard;
                    if (view == null) {
                        View view2 = new View(this.o0000Oo);
                        this.mStatusGuard = view2;
                        view2.setBackgroundColor(this.o0000Oo.getResources().getColor(R.color.abc_input_method_navigation_guard));
                        this.mSubDecor.addView(this.mStatusGuard, -1, new ViewGroup.LayoutParams(-1, i));
                    } else {
                        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                        if (layoutParams.height != i) {
                            layoutParams.height = i;
                            this.mStatusGuard.setLayoutParams(layoutParams);
                        }
                    }
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (this.mStatusGuard == null) {
                    z = false;
                }
                if (!this.o0000ooO && z) {
                    i = 0;
                }
            } else {
                if (marginLayoutParams.topMargin != 0) {
                    marginLayoutParams.topMargin = 0;
                } else {
                    z = false;
                }
                z2 = z;
                z = false;
            }
            if (z2) {
                this.o0000OOO.setLayoutParams(marginLayoutParams);
            }
        }
        View view3 = this.mStatusGuard;
        if (view3 != null) {
            if (!z) {
                i2 = 8;
            }
            view3.setVisibility(i2);
        }
        return i;
    }

    public final void OyIbF7L6XB() {
        if (this.o0000o0o) {
            this.o000O000.getDecorView().removeCallbacks(this.mInvalidatePanelMenuRunnable);
        }
        this.o0000o = true;
        C0466OooO0oO oooO0oO = this.mAutoNightModeManager;
        if (oooO0oO != null) {
            oooO0oO.HISPj7KHQ7();
        }
    }

    public final void R7N8DF4OVS() {
        OooOOo();
        OooOOoo(0);
    }

    public final void SJowARcXwM(Bundle bundle) {
        String str;
        Window.Callback callback = this.o0000oOo;
        if (callback instanceof Activity) {
            try {
                Activity activity = (Activity) callback;
                str = C0420OooOoo0.HISPj7KHQ7(activity, activity.getComponentName());
            } catch (PackageManager.NameNotFoundException e) {
                throw new IllegalArgumentException(e);
            } catch (IllegalArgumentException unused) {
                str = null;
            }
            if (str != null) {
                this.mEnableDefaultActionBarUp = true;
            }
        }
        if (bundle != null && this.mLocalNightMode == -100) {
            this.mLocalNightMode = bundle.getInt(KEY_LOCAL_NIGHT_MODE, -100);
        }
    }

    public final void Wja3o2vx62(View view, ViewGroup.LayoutParams layoutParams) {
        OooOOOO();
        ((ViewGroup) this.mSubDecor.findViewById(16908290)).addView(view, layoutParams);
        this.o0000oOo.onContentChanged();
    }

    public final void cWbN6pumKk(Configuration configuration) {
        if (this.o0000o0 && this.mSubDecorInstalled) {
            OooOOo();
        }
        C0512OooO0oO.OyIbF7L6XB().OooO0oO(this.o0000Oo);
        eyd3OXAZgV();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0070, code lost:
        if ((r2.getPackageManager().getActivityInfo(new android.content.ComponentName(r2, r2.getClass()), 0).configChanges & 512) == 0) goto L_0x007b;
     */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x003d  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x0098  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean eyd3OXAZgV() {
        /*
            r10 = this;
            int r0 = r10.mLocalNightMode
            r1 = -100
            if (r0 == r1) goto L_0x0007
            goto L_0x000b
        L_0x0007:
            int r0 = oOOO0O0O.OooOoO0.OyIbF7L6XB.DxDJysLV5r()
        L_0x000b:
            android.content.Context r2 = r10.o0000Oo
            r3 = -1
            if (r0 == r1) goto L_0x0022
            if (r0 == 0) goto L_0x0014
            r1 = r0
            goto L_0x0039
        L_0x0014:
            java.lang.Class<android.app.UiModeManager> r1 = android.app.UiModeManager.class
            java.lang.Object r1 = r2.getSystemService(r1)
            android.app.UiModeManager r1 = (android.app.UiModeManager) r1
            int r1 = r1.getNightMode()
            if (r1 != 0) goto L_0x0024
        L_0x0022:
            r1 = r3
            goto L_0x0039
        L_0x0024:
            oOOO0O0O.OooOoO0.OooO0oO r1 = r10.mAutoNightModeManager
            if (r1 != 0) goto L_0x0033
            oOOO0O0O.OooOoO0.OooO0oO r1 = new oOOO0O0O.OooOoO0.OooO0oO
            oOOO0O0O.OooOoO0.OooOOo r4 = oOOO0O0O.OooOoO0.C0470OooOOo.HISPj7KHQ7(r2)
            r1.<init>(r10, r4)
            r10.mAutoNightModeManager = r1
        L_0x0033:
            oOOO0O0O.OooOoO0.OooO0oO r1 = r10.mAutoNightModeManager
            int r1 = r1.eyd3OXAZgV()
        L_0x0039:
            r4 = 1
            r5 = 0
            if (r1 == r3) goto L_0x0096
            android.content.res.Resources r3 = r2.getResources()
            android.content.res.Configuration r6 = r3.getConfiguration()
            int r7 = r6.uiMode
            r8 = 2
            if (r1 != r8) goto L_0x004d
            r1 = 32
            goto L_0x004f
        L_0x004d:
            r1 = 16
        L_0x004f:
            r7 = r7 & 48
            if (r7 == r1) goto L_0x0096
            boolean r7 = r10.mApplyDayNightCalled
            if (r7 == 0) goto L_0x0082
            boolean r7 = r2 instanceof android.app.Activity
            if (r7 == 0) goto L_0x0082
            android.content.pm.PackageManager r7 = r2.getPackageManager()
            android.content.ComponentName r8 = new android.content.ComponentName     // Catch:{ NameNotFoundException -> 0x0073 }
            java.lang.Class r9 = r2.getClass()     // Catch:{ NameNotFoundException -> 0x0073 }
            r8.<init>(r2, r9)     // Catch:{ NameNotFoundException -> 0x0073 }
            android.content.pm.ActivityInfo r5 = r7.getActivityInfo(r8, r5)     // Catch:{ NameNotFoundException -> 0x0073 }
            int r5 = r5.configChanges     // Catch:{ NameNotFoundException -> 0x0073 }
            r5 = r5 & 512(0x200, float:7.175E-43)
            if (r5 != 0) goto L_0x0082
            goto L_0x007b
        L_0x0073:
            r1 = move-exception
            java.lang.String r3 = "AppCompatDelegate"
            java.lang.String r5 = "Exception while getting ActivityInfo"
            android.util.Log.d(r3, r5, r1)
        L_0x007b:
            r1 = r2
            android.app.Activity r1 = (android.app.Activity) r1
            r1.recreate()
            goto L_0x0095
        L_0x0082:
            android.content.res.Configuration r5 = new android.content.res.Configuration
            r5.<init>(r6)
            android.util.DisplayMetrics r6 = r3.getDisplayMetrics()
            int r7 = r5.uiMode
            r7 = r7 & -49
            r1 = r1 | r7
            r5.uiMode = r1
            r3.updateConfiguration(r5, r6)
        L_0x0095:
            r5 = r4
        L_0x0096:
            if (r0 != 0) goto L_0x00ac
            oOOO0O0O.OooOoO0.OooO0oO r0 = r10.mAutoNightModeManager
            if (r0 != 0) goto L_0x00a7
            oOOO0O0O.OooOoO0.OooO0oO r0 = new oOOO0O0O.OooOoO0.OooO0oO
            oOOO0O0O.OooOoO0.OooOOo r1 = oOOO0O0O.OooOoO0.C0470OooOOo.HISPj7KHQ7(r2)
            r0.<init>(r10, r1)
            r10.mAutoNightModeManager = r0
        L_0x00a7:
            oOOO0O0O.OooOoO0.OooO0oO r0 = r10.mAutoNightModeManager
            r0.DxDJysLV5r()
        L_0x00ac:
            r10.mApplyDayNightCalled = r4
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.OooOoO0.OooOO0O.eyd3OXAZgV():boolean");
    }

    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return OooOO0o(view, str, context, attributeSet);
    }

    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return OooOO0o((View) null, str, context, attributeSet);
    }
}
