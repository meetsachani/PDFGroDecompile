package oOOO0O0O.Oooo0o0;

import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.Toolbar;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.LinkedHashSet;
import java.util.Locale;
import oOOO0O0O.Oooo.C0571BsUTWEAMAI;
import oOOO0O0O.Oooo.C0574OooO00o;
import oOOO0O0O.Oooo.C0585eyd3OXAZgV;
import oOOO0O0O.Oooo0OO.C0615HISPj7KHQ7;
import oOOO0O0O.OoooO0.C0677OooOOOO;
import oOOO0O0O.OoooO0.C0709OoooOOo;
import oOOO0O0O.OoooO0.C0733o0000OOo;
import oOOO0O0O.OoooO0.C0734o0000Ooo;
import oOOO0O0O.OoooO00.C0744OooO0Oo;
import oOOO0O0O.OoooO00.OooO0O0;
import oOOO0O0O.OoooOo0.C0787OooOOo;
import oOOO0O0O.o000OOO.OyIbF7L6XB;
import oOOO0O0O.o000OOo0.Wja3o2vx62;
import oOOO0O0O.o000OOoO.C1446OooO0o0;
import oOOO0O0O.o000OOoO.OooO0o;
import oOOO0O0O.o000OoOO.C1456BsUTWEAMAI;
import oOOO0O0O.o000OoOO.C1463cWbN6pumKk;
import oOOO0O0O.o000Oooo.C1544OoooO0;
import oOOO0O0O.o000Oooo.C1545OoooO00;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o000Oooo.C1552OoooOoo;
import oOOO0O0O.o000Oooo.oo0o0Oo;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public final class OooOo extends C0621OooO0oO implements OooO0O0, LayoutInflater.Factory2 {
    private static final boolean IS_PRE_LOLLIPOP = false;
    private static final boolean sCanReturnDifferentContext = (!"robolectric".equals(Build.FINGERPRINT));
    private static boolean sInstalledExceptionHandler;
    private static final C0787OooOOo sLocalNightModes = new C0787OooOOo();
    private static final int[] sWindowBackgroundStyleable = {16842836};
    private C0623OooOO0o mActionMenuPresenterCallback;
    private int mActivityHandlesConfigFlags;
    private boolean mActivityHandlesConfigFlagsChecked;
    private C0635OooOoo0 mAppCompatViewInflater;
    private C0626OooOOo0 mAppCompatWindowCallback;
    private C0627OooOOoo mAutoBatteryNightModeManager;
    private C0627OooOOoo mAutoTimeNightModeManager;
    private OnBackInvokedCallback mBackCallback;
    private boolean mBaseContextAttached;
    private boolean mClosingActionMenu;
    private boolean mCreated;
    private C0709OoooOOo mDecorContentParent;
    private OnBackInvokedDispatcher mDispatcher;
    private Configuration mEffectiveConfiguration;
    private boolean mEnableDefaultActionBarUp;
    private boolean mFeatureIndeterminateProgress;
    private boolean mFeatureProgress;
    private boolean mHandleNativeActionModes = true;
    private final Runnable mInvalidatePanelMenuRunnable = new C0622OooO0oo(this, 0);
    private C0637OooOooo mLayoutIncludeDetector;
    private int mLocalNightMode = -100;
    private boolean mLongPressBackDown;
    private C0630OooOo0o mPanelMenuPresenterCallback;
    private C0629OooOo0O[] mPanels;
    private C0629OooOo0O mPreparedPanel;
    private View mStatusGuard;
    private boolean mSubDecorInstalled;
    private Rect mTempRect1;
    private Rect mTempRect2;
    private int mThemeResId;
    private CharSequence mTitle;
    private TextView mTitleView;
    public boolean o000;
    public final Object o0000OO;
    public final Context o0000OOO;
    public Window o0000OOo;
    public C0618HISPj7KHQ7 o0000Oo;
    public final OooO0O0 o0000Oo0;
    public C0574OooO00o o0000OoO;
    public C0622OooO0oo o0000o;
    public C0585eyd3OXAZgV o0000o0;
    public ActionBarContextView o0000o0O;
    public PopupWindow o0000o0o;
    public C1552OoooOoo o0000oO0 = null;
    public ViewGroup o0000oOO;
    public boolean o0000oOo;
    public boolean o0000oo0;
    public boolean o0000ooO;
    public boolean o000O000;
    public boolean o000O0o;
    public boolean o000OoO;
    public int o000Ooo;

    public OooOo(Context context, Window window, OooO0O0 oooO0O0, Object obj) {
        AppCompatActivity appCompatActivity = null;
        this.o0000OOO = context;
        this.o0000Oo0 = oooO0O0;
        this.o0000OO = obj;
        if (obj instanceof Dialog) {
            while (true) {
                if (context != null) {
                    if (!(context instanceof AppCompatActivity)) {
                        if (!(context instanceof ContextWrapper)) {
                            break;
                        }
                        context = ((ContextWrapper) context).getBaseContext();
                    } else {
                        appCompatActivity = (AppCompatActivity) context;
                        break;
                    }
                } else {
                    break;
                }
            }
            if (appCompatActivity != null) {
                this.mLocalNightMode = ((OooOo) appCompatActivity.getDelegate()).mLocalNightMode;
            }
        }
        if (this.mLocalNightMode == -100) {
            C0787OooOOo oooOOo = sLocalNightModes;
            Integer num = (Integer) oooOOo.get(this.o0000OO.getClass().getName());
            if (num != null) {
                this.mLocalNightMode = num.intValue();
                oooOOo.remove(this.o0000OO.getClass().getName());
            }
        }
        if (window != null) {
            OooOo0o(window);
        }
        C0677OooOOOO.SJowARcXwM();
    }

    public static C1456BsUTWEAMAI OooOo(Context context) {
        C1456BsUTWEAMAI OooO00o;
        C1456BsUTWEAMAI bsUTWEAMAI;
        if (Build.VERSION.SDK_INT >= 33 || (OooO00o = C0621OooO0oO.OooO00o()) == null) {
            return null;
        }
        C1456BsUTWEAMAI Wja3o2vx62 = OooOOOO.Wja3o2vx62(context.getApplicationContext().getResources().getConfiguration());
        if (OooO00o.DxDJysLV5r()) {
            bsUTWEAMAI = C1456BsUTWEAMAI.eyd3OXAZgV();
        } else {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int i = 0;
            while (true) {
                if (i >= Wja3o2vx62.BsUTWEAMAI() + OooO00o.BsUTWEAMAI()) {
                    break;
                }
                Locale Wja3o2vx622 = i < OooO00o.BsUTWEAMAI() ? OooO00o.Wja3o2vx62(i) : Wja3o2vx62.Wja3o2vx62(i - OooO00o.BsUTWEAMAI());
                if (Wja3o2vx622 != null) {
                    linkedHashSet.add(Wja3o2vx622);
                }
                i++;
            }
            bsUTWEAMAI = new C1456BsUTWEAMAI(new C1463cWbN6pumKk(new LocaleList((Locale[]) linkedHashSet.toArray(new Locale[linkedHashSet.size()]))));
        }
        return bsUTWEAMAI.DxDJysLV5r() ? Wja3o2vx62 : bsUTWEAMAI;
    }

    public static Configuration OooOoo0(Context context, int i, C1456BsUTWEAMAI bsUTWEAMAI, Configuration configuration, boolean z) {
        int i2 = i != 1 ? i != 2 ? z ? 0 : context.getApplicationContext().getResources().getConfiguration().uiMode & 48 : 32 : 16;
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = 0.0f;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i2 | (configuration2.uiMode & -49);
        if (bsUTWEAMAI != null) {
            OooOOOO.DxDJysLV5r(configuration2, bsUTWEAMAI);
        }
        return configuration2;
    }

    public final Context BsUTWEAMAI(Context context) {
        this.mBaseContextAttached = true;
        int i = this.mLocalNightMode;
        if (i == -100) {
            i = C0621OooO0oO.SJowARcXwM();
        }
        int Oooo0o = Oooo0o(i, context);
        if (C0621OooO0oO.OooO0Oo(context)) {
            C0621OooO0oO.OooOo0(context);
        }
        C1456BsUTWEAMAI OooOo = OooOo(context);
        Configuration configuration = null;
        if (context instanceof ContextThemeWrapper) {
            try {
                ((ContextThemeWrapper) context).applyOverrideConfiguration(OooOoo0(context, Oooo0o, OooOo, (Configuration) null, false));
                return context;
            } catch (IllegalStateException unused) {
            }
        }
        if (context instanceof C0571BsUTWEAMAI) {
            try {
                ((C0571BsUTWEAMAI) context).HISPj7KHQ7(OooOoo0(context, Oooo0o, OooOo, (Configuration) null, false));
                return context;
            } catch (IllegalStateException unused2) {
            }
        }
        if (!sCanReturnDifferentContext) {
            return context;
        }
        Configuration configuration2 = new Configuration();
        configuration2.uiMode = -1;
        configuration2.fontScale = 0.0f;
        Configuration configuration3 = context.createConfigurationContext(configuration2).getResources().getConfiguration();
        Configuration configuration4 = context.getResources().getConfiguration();
        configuration3.uiMode = configuration4.uiMode;
        if (!configuration3.equals(configuration4)) {
            configuration = new Configuration();
            configuration.fontScale = 0.0f;
            if (configuration3.diff(configuration4) != 0) {
                float f = configuration3.fontScale;
                float f2 = configuration4.fontScale;
                if (f != f2) {
                    configuration.fontScale = f2;
                }
                int i2 = configuration3.mcc;
                int i3 = configuration4.mcc;
                if (i2 != i3) {
                    configuration.mcc = i3;
                }
                int i4 = configuration3.mnc;
                int i5 = configuration4.mnc;
                if (i4 != i5) {
                    configuration.mnc = i5;
                }
                OooOOOO.HISPj7KHQ7(configuration3, configuration4, configuration);
                int i6 = configuration3.touchscreen;
                int i7 = configuration4.touchscreen;
                if (i6 != i7) {
                    configuration.touchscreen = i7;
                }
                int i8 = configuration3.keyboard;
                int i9 = configuration4.keyboard;
                if (i8 != i9) {
                    configuration.keyboard = i9;
                }
                int i10 = configuration3.keyboardHidden;
                int i11 = configuration4.keyboardHidden;
                if (i10 != i11) {
                    configuration.keyboardHidden = i11;
                }
                int i12 = configuration3.navigation;
                int i13 = configuration4.navigation;
                if (i12 != i13) {
                    configuration.navigation = i13;
                }
                int i14 = configuration3.navigationHidden;
                int i15 = configuration4.navigationHidden;
                if (i14 != i15) {
                    configuration.navigationHidden = i15;
                }
                int i16 = configuration3.orientation;
                int i17 = configuration4.orientation;
                if (i16 != i17) {
                    configuration.orientation = i17;
                }
                int i18 = configuration3.screenLayout & 15;
                int i19 = configuration4.screenLayout & 15;
                if (i18 != i19) {
                    configuration.screenLayout |= i19;
                }
                int i20 = configuration3.screenLayout & PsExtractor.AUDIO_STREAM;
                int i21 = configuration4.screenLayout & PsExtractor.AUDIO_STREAM;
                if (i20 != i21) {
                    configuration.screenLayout |= i21;
                }
                int i22 = configuration3.screenLayout & 48;
                int i23 = configuration4.screenLayout & 48;
                if (i22 != i23) {
                    configuration.screenLayout |= i23;
                }
                int i24 = configuration3.screenLayout & 768;
                int i25 = configuration4.screenLayout & 768;
                if (i24 != i25) {
                    configuration.screenLayout |= i25;
                }
                int i26 = configuration3.colorMode & 3;
                int i27 = configuration4.colorMode & 3;
                if (i26 != i27) {
                    configuration.colorMode |= i27;
                }
                int i28 = configuration3.colorMode & 12;
                int i29 = configuration4.colorMode & 12;
                if (i28 != i29) {
                    configuration.colorMode |= i29;
                }
                int i30 = configuration3.uiMode & 15;
                int i31 = configuration4.uiMode & 15;
                if (i30 != i31) {
                    configuration.uiMode |= i31;
                }
                int i32 = configuration3.uiMode & 48;
                int i33 = configuration4.uiMode & 48;
                if (i32 != i33) {
                    configuration.uiMode |= i33;
                }
                int i34 = configuration3.screenWidthDp;
                int i35 = configuration4.screenWidthDp;
                if (i34 != i35) {
                    configuration.screenWidthDp = i35;
                }
                int i36 = configuration3.screenHeightDp;
                int i37 = configuration4.screenHeightDp;
                if (i36 != i37) {
                    configuration.screenHeightDp = i37;
                }
                int i38 = configuration3.smallestScreenWidthDp;
                int i39 = configuration4.smallestScreenWidthDp;
                if (i38 != i39) {
                    configuration.smallestScreenWidthDp = i39;
                }
                int i40 = configuration3.densityDpi;
                int i41 = configuration4.densityDpi;
                if (i40 != i41) {
                    configuration.densityDpi = i41;
                }
            }
        }
        Configuration OooOoo0 = OooOoo0(context, Oooo0o, OooOo, configuration, true);
        C0571BsUTWEAMAI bsUTWEAMAI = new C0571BsUTWEAMAI(context, 2132017933);
        bsUTWEAMAI.HISPj7KHQ7(OooOoo0);
        try {
            if (context.getTheme() != null) {
                Resources.Theme theme = bsUTWEAMAI.getTheme();
                if (Build.VERSION.SDK_INT >= 29) {
                    OooO0o.HISPj7KHQ7(theme);
                } else {
                    C1446OooO0o0.HISPj7KHQ7(theme);
                }
            }
        } catch (NullPointerException unused3) {
        }
        return bsUTWEAMAI;
    }

    public final void OooO0O0() {
        LayoutInflater from = LayoutInflater.from(this.o0000OOO);
        if (from.getFactory() == null) {
            from.setFactory2(this);
        } else if (!(from.getFactory2() instanceof OooOo)) {
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
    }

    public final void OooO0OO() {
        if (this.o0000Oo != null) {
            Oooo0O0();
            if (!this.o0000Oo.R7N8DF4OVS()) {
                Oooo0OO(0);
            }
        }
    }

    public final void OooO0o() {
        String str;
        this.mBaseContextAttached = true;
        OooOo0O(false, true);
        Oooo00O();
        Object obj = this.o0000OO;
        if (obj instanceof Activity) {
            try {
                Activity activity = (Activity) obj;
                str = OyIbF7L6XB.eyd3OXAZgV(activity, activity.getComponentName());
            } catch (PackageManager.NameNotFoundException e) {
                throw new IllegalArgumentException(e);
            } catch (IllegalArgumentException unused) {
                str = null;
            }
            if (str != null) {
                C0618HISPj7KHQ7 hISPj7KHQ7 = this.o0000Oo;
                if (hISPj7KHQ7 == null) {
                    this.mEnableDefaultActionBarUp = true;
                } else {
                    hISPj7KHQ7.OooO0OO(true);
                }
            }
            C0621OooO0oO.Wja3o2vx62(this);
        }
        this.mEffectiveConfiguration = new Configuration(this.o0000OOO.getResources().getConfiguration());
        this.mCreated = true;
    }

    public final void OooO0o0(Configuration configuration) {
        if (this.o0000oOo && this.mSubDecorInstalled) {
            Oooo0O0();
            C0618HISPj7KHQ7 hISPj7KHQ7 = this.o0000Oo;
            if (hISPj7KHQ7 != null) {
                hISPj7KHQ7.cWbN6pumKk();
            }
        }
        C0677OooOOOO Wja3o2vx62 = C0677OooOOOO.Wja3o2vx62();
        Context context = this.o0000OOO;
        Wja3o2vx62.cWbN6pumKk(context);
        this.mEffectiveConfiguration = new Configuration(context.getResources().getConfiguration());
        OooOo0O(false, false);
    }

    public final void OooO0oO() {
        Object obj = this.o0000OO;
        if (obj instanceof Activity) {
            C0621OooO0oO.OooO0oo(this);
        }
        if (this.o000O0o) {
            this.o0000OOo.getDecorView().removeCallbacks(this.mInvalidatePanelMenuRunnable);
        }
        this.o000OoO = true;
        if (this.mLocalNightMode == -100 || !(obj instanceof Activity) || !((Activity) obj).isChangingConfigurations()) {
            sLocalNightModes.remove(obj.getClass().getName());
        } else {
            sLocalNightModes.put(obj.getClass().getName(), Integer.valueOf(this.mLocalNightMode));
        }
        C0618HISPj7KHQ7 hISPj7KHQ7 = this.o0000Oo;
        if (hISPj7KHQ7 != null) {
            hISPj7KHQ7.SJowARcXwM();
        }
        C0627OooOOoo oooOOoo = this.mAutoTimeNightModeManager;
        if (oooOOoo != null) {
            oooOOoo.HISPj7KHQ7();
        }
        C0627OooOOoo oooOOoo2 = this.mAutoBatteryNightModeManager;
        if (oooOOoo2 != null) {
            oooOOoo2.HISPj7KHQ7();
        }
    }

    public final boolean OooOO0(int i) {
        if (i == 8) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
            i = 108;
        } else if (i == 9) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
            i = 109;
        }
        if (this.o000O000 && i == 108) {
            return false;
        }
        if (this.o0000oOo && i == 1) {
            this.o0000oOo = false;
        }
        if (i == 1) {
            OoooO();
            this.o000O000 = true;
            return true;
        } else if (i == 2) {
            OoooO();
            this.mFeatureProgress = true;
            return true;
        } else if (i == 5) {
            OoooO();
            this.mFeatureIndeterminateProgress = true;
            return true;
        } else if (i == 10) {
            OoooO();
            this.o0000ooO = true;
            return true;
        } else if (i == 108) {
            OoooO();
            this.o0000oOo = true;
            return true;
        } else if (i != 109) {
            return this.o0000OOo.requestFeature(i);
        } else {
            OoooO();
            this.o0000oo0 = true;
            return true;
        }
    }

    public final boolean OooOO0o(C0744OooO0Oo oooO0Oo, MenuItem menuItem) {
        C0629OooOo0O Oooo00o;
        Window.Callback callback = this.o0000OOo.getCallback();
        if (callback == null || this.o000OoO || (Oooo00o = Oooo00o(oooO0Oo.OooO())) == null) {
            return false;
        }
        return callback.onMenuItemSelected(Oooo00o.HISPj7KHQ7, menuItem);
    }

    public final void OooOOO(View view) {
        Oooo000();
        ViewGroup viewGroup = (ViewGroup) this.o0000oOO.findViewById(16908290);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.mAppCompatWindowCallback.Wja3o2vx62(this.o0000OOo.getCallback());
    }

    public final void OooOOO0(int i) {
        Oooo000();
        ViewGroup viewGroup = (ViewGroup) this.o0000oOO.findViewById(16908290);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.o0000OOO).inflate(i, viewGroup);
        this.mAppCompatWindowCallback.Wja3o2vx62(this.o0000OOo.getCallback());
    }

    public final void OooOOOO(View view, ViewGroup.LayoutParams layoutParams) {
        Oooo000();
        ViewGroup viewGroup = (ViewGroup) this.o0000oOO.findViewById(16908290);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.mAppCompatWindowCallback.Wja3o2vx62(this.o0000OOo.getCallback());
    }

    public final void OooOOo(int i) {
        this.mThemeResId = i;
    }

    public final void OooOOo0(Toolbar toolbar) {
        Object obj = this.o0000OO;
        if (obj instanceof Activity) {
            Oooo0O0();
            C0618HISPj7KHQ7 hISPj7KHQ7 = this.o0000Oo;
            if (!(hISPj7KHQ7 instanceof C0645Oooo0oo)) {
                this.o0000OoO = null;
                if (hISPj7KHQ7 != null) {
                    hISPj7KHQ7.SJowARcXwM();
                }
                this.o0000Oo = null;
                if (toolbar != null) {
                    C0639Oooo00o oooo00o = new C0639Oooo00o(toolbar, obj instanceof Activity ? ((Activity) obj).getTitle() : this.mTitle, this.mAppCompatWindowCallback);
                    this.o0000Oo = oooo00o;
                    this.mAppCompatWindowCallback.cWbN6pumKk(oooo00o.eyd3OXAZgV);
                    toolbar.setBackInvokedCallbackEnabled(true);
                } else {
                    this.mAppCompatWindowCallback.cWbN6pumKk((Oooo000) null);
                }
                OooO0OO();
                return;
            }
            throw new IllegalStateException("This Activity already has an action bar supplied by the window decor. Do not request Window.FEATURE_SUPPORT_ACTION_BAR and set windowActionBar to false in your theme to use a Toolbar instead.");
        }
    }

    public final void OooOOoo(CharSequence charSequence) {
        this.mTitle = charSequence;
        C0709OoooOOo ooooOOo = this.mDecorContentParent;
        if (ooooOOo != null) {
            ooooOOo.setWindowTitle(charSequence);
            return;
        }
        C0618HISPj7KHQ7 hISPj7KHQ7 = this.o0000Oo;
        if (hISPj7KHQ7 != null) {
            hISPj7KHQ7.OooO0oO(charSequence);
            return;
        }
        TextView textView = this.mTitleView;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:28:0x0046  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x004a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.Oooo.C0585eyd3OXAZgV OooOo00(oOOO0O0O.Oooo.C0583Wja3o2vx62 r9) {
        /*
            r8 = this;
            r0 = 1
            if (r9 == 0) goto L_0x01a2
            oOOO0O0O.Oooo.eyd3OXAZgV r1 = r8.o0000o0
            if (r1 == 0) goto L_0x000a
            r1.HISPj7KHQ7()
        L_0x000a:
            oOOO0O0O.Oooo0o0.OooOOO0 r1 = new oOOO0O0O.Oooo0o0.OooOOO0
            r1.<init>(r8, r9)
            r8.Oooo0O0()
            oOOO0O0O.Oooo0o0.HISPj7KHQ7 r9 = r8.o0000Oo
            oOOO0O0O.Oooo0o0.OooO0O0 r2 = r8.o0000Oo0
            if (r9 == 0) goto L_0x0025
            oOOO0O0O.Oooo.eyd3OXAZgV r9 = r9.OooO0oo(r1)
            r8.o0000o0 = r9
            if (r9 == 0) goto L_0x0025
            if (r2 == 0) goto L_0x0025
            r2.onSupportActionModeStarted(r9)
        L_0x0025:
            oOOO0O0O.Oooo.eyd3OXAZgV r9 = r8.o0000o0
            if (r9 != 0) goto L_0x019c
            oOOO0O0O.o000Oooo.OoooOoo r9 = r8.o0000oO0
            if (r9 == 0) goto L_0x0030
            r9.Wja3o2vx62()
        L_0x0030:
            oOOO0O0O.Oooo.eyd3OXAZgV r9 = r8.o0000o0
            if (r9 == 0) goto L_0x0037
            r9.HISPj7KHQ7()
        L_0x0037:
            r9 = 0
            if (r2 == 0) goto L_0x0043
            boolean r3 = r8.o000OoO
            if (r3 != 0) goto L_0x0043
            oOOO0O0O.Oooo.eyd3OXAZgV r3 = r2.onWindowStartingSupportActionMode(r1)     // Catch:{ AbstractMethodError -> 0x0043 }
            goto L_0x0044
        L_0x0043:
            r3 = r9
        L_0x0044:
            if (r3 == 0) goto L_0x004a
            r8.o0000o0 = r3
            goto L_0x018c
        L_0x004a:
            androidx.appcompat.widget.ActionBarContextView r3 = r8.o0000o0O
            r4 = 0
            if (r3 != 0) goto L_0x00ff
            boolean r3 = r8.o000
            android.content.Context r5 = r8.o0000OOO
            if (r3 == 0) goto L_0x00d2
            android.util.TypedValue r3 = new android.util.TypedValue
            r3.<init>()
            android.content.res.Resources$Theme r6 = r5.getTheme()
            r7 = 2130968593(0x7f040011, float:1.7545844E38)
            r6.resolveAttribute(r7, r3, r0)
            int r7 = r3.resourceId
            if (r7 == 0) goto L_0x0085
            android.content.res.Resources r7 = r5.getResources()
            android.content.res.Resources$Theme r7 = r7.newTheme()
            r7.setTo(r6)
            int r6 = r3.resourceId
            r7.applyStyle(r6, r0)
            oOOO0O0O.Oooo.BsUTWEAMAI r6 = new oOOO0O0O.Oooo.BsUTWEAMAI
            r6.<init>((android.content.Context) r5, (int) r4)
            android.content.res.Resources$Theme r5 = r6.getTheme()
            r5.setTo(r7)
            r5 = r6
        L_0x0085:
            androidx.appcompat.widget.ActionBarContextView r6 = new androidx.appcompat.widget.ActionBarContextView
            r6.<init>(r5, r9)
            r8.o0000o0O = r6
            android.widget.PopupWindow r6 = new android.widget.PopupWindow
            r7 = 2130968608(0x7f040020, float:1.7545874E38)
            r6.<init>(r5, r9, r7)
            r8.o0000o0o = r6
            r7 = 2
            r6.setWindowLayoutType(r7)
            android.widget.PopupWindow r6 = r8.o0000o0o
            androidx.appcompat.widget.ActionBarContextView r7 = r8.o0000o0O
            r6.setContentView(r7)
            android.widget.PopupWindow r6 = r8.o0000o0o
            r7 = -1
            r6.setWidth(r7)
            android.content.res.Resources$Theme r6 = r5.getTheme()
            r7 = 2130968587(0x7f04000b, float:1.7545832E38)
            r6.resolveAttribute(r7, r3, r0)
            int r3 = r3.data
            android.content.res.Resources r5 = r5.getResources()
            android.util.DisplayMetrics r5 = r5.getDisplayMetrics()
            int r3 = android.util.TypedValue.complexToDimensionPixelSize(r3, r5)
            androidx.appcompat.widget.ActionBarContextView r5 = r8.o0000o0O
            r5.setContentHeight(r3)
            android.widget.PopupWindow r3 = r8.o0000o0o
            r5 = -2
            r3.setHeight(r5)
            oOOO0O0O.Oooo0o0.OooO0oo r3 = new oOOO0O0O.Oooo0o0.OooO0oo
            r3.<init>(r8, r0)
            r8.o0000o = r3
            goto L_0x00ff
        L_0x00d2:
            android.view.ViewGroup r3 = r8.o0000oOO
            r6 = 2131361874(0x7f0a0052, float:1.8343513E38)
            android.view.View r3 = r3.findViewById(r6)
            androidx.appcompat.widget.ViewStubCompat r3 = (androidx.appcompat.widget.ViewStubCompat) r3
            if (r3 == 0) goto L_0x00ff
            r8.Oooo0O0()
            oOOO0O0O.Oooo0o0.HISPj7KHQ7 r6 = r8.o0000Oo
            if (r6 == 0) goto L_0x00eb
            android.content.Context r6 = r6.BsUTWEAMAI()
            goto L_0x00ec
        L_0x00eb:
            r6 = r9
        L_0x00ec:
            if (r6 != 0) goto L_0x00ef
            goto L_0x00f0
        L_0x00ef:
            r5 = r6
        L_0x00f0:
            android.view.LayoutInflater r5 = android.view.LayoutInflater.from(r5)
            r3.setLayoutInflater(r5)
            android.view.View r3 = r3.HISPj7KHQ7()
            androidx.appcompat.widget.ActionBarContextView r3 = (androidx.appcompat.widget.ActionBarContextView) r3
            r8.o0000o0O = r3
        L_0x00ff:
            androidx.appcompat.widget.ActionBarContextView r3 = r8.o0000o0O
            if (r3 == 0) goto L_0x018c
            oOOO0O0O.o000Oooo.OoooOoo r3 = r8.o0000oO0
            if (r3 == 0) goto L_0x010a
            r3.Wja3o2vx62()
        L_0x010a:
            androidx.appcompat.widget.ActionBarContextView r3 = r8.o0000o0O
            r3.OooO00o()
            oOOO0O0O.Oooo.R7N8DF4OVS r3 = new oOOO0O0O.Oooo.R7N8DF4OVS
            androidx.appcompat.widget.ActionBarContextView r5 = r8.o0000o0O
            android.content.Context r5 = r5.getContext()
            androidx.appcompat.widget.ActionBarContextView r6 = r8.o0000o0O
            android.widget.PopupWindow r7 = r8.o0000o0o
            if (r7 != 0) goto L_0x011f
            r7 = r0
            goto L_0x0120
        L_0x011f:
            r7 = r4
        L_0x0120:
            r3.<init>(r5, r6, r1, r7)
            oOOO0O0O.OoooO00.OooO0Oo r5 = r3.eyd3OXAZgV()
            boolean r1 = r1.eyd3OXAZgV(r3, r5)
            if (r1 == 0) goto L_0x018a
            r3.OooO00o()
            androidx.appcompat.widget.ActionBarContextView r9 = r8.o0000o0O
            r9.cWbN6pumKk(r3)
            r8.o0000o0 = r3
            boolean r9 = r8.OoooO0O()
            r1 = 1065353216(0x3f800000, float:1.0)
            if (r9 == 0) goto L_0x0159
            androidx.appcompat.widget.ActionBarContextView r9 = r8.o0000o0O
            r3 = 0
            r9.setAlpha(r3)
            androidx.appcompat.widget.ActionBarContextView r9 = r8.o0000o0O
            oOOO0O0O.o000Oooo.OoooOoo r9 = oOOO0O0O.o000Oooo.C1550OoooOo0.Wja3o2vx62(r9)
            r9.HISPj7KHQ7(r1)
            r8.o0000oO0 = r9
            oOOO0O0O.Oooo0o0.OooOO0 r1 = new oOOO0O0O.Oooo0o0.OooOO0
            r1.<init>(r8, r0)
            r9.OyIbF7L6XB(r1)
            goto L_0x017a
        L_0x0159:
            androidx.appcompat.widget.ActionBarContextView r9 = r8.o0000o0O
            r9.setAlpha(r1)
            androidx.appcompat.widget.ActionBarContextView r9 = r8.o0000o0O
            r9.setVisibility(r4)
            androidx.appcompat.widget.ActionBarContextView r9 = r8.o0000o0O
            android.view.ViewParent r9 = r9.getParent()
            boolean r9 = r9 instanceof android.view.View
            if (r9 == 0) goto L_0x017a
            androidx.appcompat.widget.ActionBarContextView r9 = r8.o0000o0O
            android.view.ViewParent r9 = r9.getParent()
            android.view.View r9 = (android.view.View) r9
            int r0 = oOOO0O0O.o000Oooo.C1550OoooOo0.HISPj7KHQ7
            oOOO0O0O.o000Oooo.C1542Oooo0oo.eyd3OXAZgV(r9)
        L_0x017a:
            android.widget.PopupWindow r9 = r8.o0000o0o
            if (r9 == 0) goto L_0x018c
            android.view.Window r9 = r8.o0000OOo
            android.view.View r9 = r9.getDecorView()
            oOOO0O0O.Oooo0o0.OooO0oo r0 = r8.o0000o
            r9.post(r0)
            goto L_0x018c
        L_0x018a:
            r8.o0000o0 = r9
        L_0x018c:
            oOOO0O0O.Oooo.eyd3OXAZgV r9 = r8.o0000o0
            if (r9 == 0) goto L_0x0195
            if (r2 == 0) goto L_0x0195
            r2.onSupportActionModeStarted(r9)
        L_0x0195:
            r8.OoooOO0()
            oOOO0O0O.Oooo.eyd3OXAZgV r9 = r8.o0000o0
            r8.o0000o0 = r9
        L_0x019c:
            r8.OoooOO0()
            oOOO0O0O.Oooo.eyd3OXAZgV r9 = r8.o0000o0
            return r9
        L_0x01a2:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "ActionMode callback can not be null."
            r9.<init>(r0)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.Oooo0o0.OooOo.OooOo00(oOOO0O0O.Oooo.Wja3o2vx62):oOOO0O0O.Oooo.eyd3OXAZgV");
    }

    /* JADX WARNING: Removed duplicated region for block: B:100:0x0167  */
    /* JADX WARNING: Removed duplicated region for block: B:102:0x016e  */
    /* JADX WARNING: Removed duplicated region for block: B:104:0x017f  */
    /* JADX WARNING: Removed duplicated region for block: B:108:0x0194  */
    /* JADX WARNING: Removed duplicated region for block: B:113:0x019e  */
    /* JADX WARNING: Removed duplicated region for block: B:117:0x01af  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x007e  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x0094  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x0096  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x009c  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x009f  */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x00c9  */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x00ea A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:97:0x015d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean OooOo0O(boolean r17, boolean r18) {
        /*
            r16 = this;
            r1 = r16
            boolean r0 = r1.o000OoO
            r2 = 0
            if (r0 == 0) goto L_0x0008
            return r2
        L_0x0008:
            int r0 = r1.mLocalNightMode
            r3 = -100
            if (r0 == r3) goto L_0x0010
        L_0x000e:
            r3 = r0
            goto L_0x0015
        L_0x0010:
            int r0 = oOOO0O0O.Oooo0o0.C0621OooO0oO.SJowARcXwM()
            goto L_0x000e
        L_0x0015:
            android.content.Context r4 = r1.o0000OOO
            int r5 = r1.Oooo0o(r3, r4)
            int r0 = android.os.Build.VERSION.SDK_INT
            r6 = 33
            r7 = 0
            if (r0 >= r6) goto L_0x0027
            oOOO0O0O.o000OoOO.BsUTWEAMAI r6 = OooOo(r4)
            goto L_0x0028
        L_0x0027:
            r6 = r7
        L_0x0028:
            if (r18 != 0) goto L_0x0038
            if (r6 == 0) goto L_0x0038
            android.content.res.Resources r6 = r4.getResources()
            android.content.res.Configuration r6 = r6.getConfiguration()
            oOOO0O0O.o000OoOO.BsUTWEAMAI r6 = oOOO0O0O.Oooo0o0.OooOOOO.Wja3o2vx62(r6)
        L_0x0038:
            android.content.res.Configuration r8 = OooOoo0(r4, r5, r6, r7, r2)
            boolean r9 = r1.mActivityHandlesConfigFlagsChecked
            r10 = 1
            java.lang.Object r11 = r1.o0000OO
            if (r9 != 0) goto L_0x0076
            boolean r9 = r11 instanceof android.app.Activity
            if (r9 == 0) goto L_0x0076
            android.content.pm.PackageManager r9 = r4.getPackageManager()
            if (r9 != 0) goto L_0x004f
            r0 = r2
            goto L_0x007a
        L_0x004f:
            r12 = 29
            if (r0 < r12) goto L_0x0056
            r0 = 269221888(0x100c0000, float:2.7610132E-29)
            goto L_0x0058
        L_0x0056:
            r0 = 786432(0xc0000, float:1.102026E-39)
        L_0x0058:
            android.content.ComponentName r12 = new android.content.ComponentName     // Catch:{ NameNotFoundException -> 0x006c }
            java.lang.Class r13 = r11.getClass()     // Catch:{ NameNotFoundException -> 0x006c }
            r12.<init>(r4, r13)     // Catch:{ NameNotFoundException -> 0x006c }
            android.content.pm.ActivityInfo r0 = r9.getActivityInfo(r12, r0)     // Catch:{ NameNotFoundException -> 0x006c }
            if (r0 == 0) goto L_0x0076
            int r0 = r0.configChanges     // Catch:{ NameNotFoundException -> 0x006c }
            r1.mActivityHandlesConfigFlags = r0     // Catch:{ NameNotFoundException -> 0x006c }
            goto L_0x0076
        L_0x006c:
            r0 = move-exception
            java.lang.String r9 = "AppCompatDelegate"
            java.lang.String r12 = "Exception while getting ActivityInfo"
            android.util.Log.d(r9, r12, r0)
            r1.mActivityHandlesConfigFlags = r2
        L_0x0076:
            r1.mActivityHandlesConfigFlagsChecked = r10
            int r0 = r1.mActivityHandlesConfigFlags
        L_0x007a:
            android.content.res.Configuration r9 = r1.mEffectiveConfiguration
            if (r9 != 0) goto L_0x0086
            android.content.res.Resources r9 = r4.getResources()
            android.content.res.Configuration r9 = r9.getConfiguration()
        L_0x0086:
            int r12 = r9.uiMode
            r12 = r12 & 48
            int r13 = r8.uiMode
            r13 = r13 & 48
            oOOO0O0O.o000OoOO.BsUTWEAMAI r9 = oOOO0O0O.Oooo0o0.OooOOOO.Wja3o2vx62(r9)
            if (r6 != 0) goto L_0x0096
            r14 = r7
            goto L_0x009a
        L_0x0096:
            oOOO0O0O.o000OoOO.BsUTWEAMAI r14 = oOOO0O0O.Oooo0o0.OooOOOO.Wja3o2vx62(r8)
        L_0x009a:
            if (r12 == r13) goto L_0x009f
            r12 = 512(0x200, float:7.175E-43)
            goto L_0x00a0
        L_0x009f:
            r12 = r2
        L_0x00a0:
            if (r14 == 0) goto L_0x00aa
            boolean r9 = r9.equals(r14)
            if (r9 != 0) goto L_0x00aa
            r12 = r12 | 8196(0x2004, float:1.1485E-41)
        L_0x00aa:
            int r9 = ~r0
            r9 = r9 & r12
            if (r9 == 0) goto L_0x00e7
            if (r17 == 0) goto L_0x00e7
            boolean r9 = r1.mBaseContextAttached
            if (r9 == 0) goto L_0x00e7
            boolean r9 = sCanReturnDifferentContext
            if (r9 != 0) goto L_0x00bc
            boolean r9 = r1.mCreated
            if (r9 == 0) goto L_0x00e7
        L_0x00bc:
            boolean r9 = r11 instanceof android.app.Activity
            if (r9 == 0) goto L_0x00e7
            r9 = r11
            android.app.Activity r9 = (android.app.Activity) r9
            boolean r15 = r9.isChild()
            if (r15 != 0) goto L_0x00e7
            int r15 = android.os.Build.VERSION.SDK_INT
            r2 = 31
            if (r15 < r2) goto L_0x00e2
            r2 = r12 & 8192(0x2000, float:1.14794E-41)
            if (r2 == 0) goto L_0x00e2
            android.view.Window r2 = r9.getWindow()
            android.view.View r2 = r2.getDecorView()
            int r8 = r8.getLayoutDirection()
            r2.setLayoutDirection(r8)
        L_0x00e2:
            r9.recreate()
            r2 = r10
            goto L_0x00e8
        L_0x00e7:
            r2 = 0
        L_0x00e8:
            if (r2 != 0) goto L_0x0152
            if (r12 == 0) goto L_0x0152
            r0 = r0 & r12
            if (r0 != r12) goto L_0x00f1
            r2 = r10
            goto L_0x00f2
        L_0x00f1:
            r2 = 0
        L_0x00f2:
            android.content.res.Resources r0 = r4.getResources()
            android.content.res.Configuration r8 = new android.content.res.Configuration
            android.content.res.Configuration r9 = r0.getConfiguration()
            r8.<init>(r9)
            android.content.res.Configuration r9 = r0.getConfiguration()
            int r9 = r9.uiMode
            r9 = r9 & -49
            r9 = r9 | r13
            r8.uiMode = r9
            if (r14 == 0) goto L_0x010f
            oOOO0O0O.Oooo0o0.OooOOOO.DxDJysLV5r(r8, r14)
        L_0x010f:
            r0.updateConfiguration(r8, r7)
            int r0 = r1.mThemeResId
            if (r0 == 0) goto L_0x0122
            r4.setTheme(r0)
            android.content.res.Resources$Theme r0 = r4.getTheme()
            int r7 = r1.mThemeResId
            r0.applyStyle(r7, r10)
        L_0x0122:
            if (r2 == 0) goto L_0x0153
            boolean r0 = r11 instanceof android.app.Activity
            if (r0 == 0) goto L_0x0153
            r0 = r11
            android.app.Activity r0 = (android.app.Activity) r0
            boolean r2 = r0 instanceof androidx.lifecycle.LifecycleOwner
            if (r2 == 0) goto L_0x0146
            r2 = r0
            androidx.lifecycle.LifecycleOwner r2 = (androidx.lifecycle.LifecycleOwner) r2
            androidx.lifecycle.Lifecycle r2 = r2.getLifecycle()
            androidx.lifecycle.Lifecycle$State r2 = r2.getCurrentState()
            androidx.lifecycle.Lifecycle$State r7 = androidx.lifecycle.Lifecycle.State.CREATED
            boolean r2 = r2.isAtLeast(r7)
            if (r2 == 0) goto L_0x0153
            r0.onConfigurationChanged(r8)
            goto L_0x0153
        L_0x0146:
            boolean r2 = r1.mCreated
            if (r2 == 0) goto L_0x0153
            boolean r2 = r1.o000OoO
            if (r2 != 0) goto L_0x0153
            r0.onConfigurationChanged(r8)
            goto L_0x0153
        L_0x0152:
            r10 = r2
        L_0x0153:
            if (r10 == 0) goto L_0x016c
            boolean r0 = r11 instanceof androidx.appcompat.app.AppCompatActivity
            if (r0 == 0) goto L_0x016c
            r0 = r12 & 512(0x200, float:7.175E-43)
            if (r0 == 0) goto L_0x0163
            r0 = r11
            androidx.appcompat.app.AppCompatActivity r0 = (androidx.appcompat.app.AppCompatActivity) r0
            r0.onNightModeChanged(r5)
        L_0x0163:
            r0 = r12 & 4
            if (r0 == 0) goto L_0x016c
            androidx.appcompat.app.AppCompatActivity r11 = (androidx.appcompat.app.AppCompatActivity) r11
            r11.onLocalesChanged(r6)
        L_0x016c:
            if (r14 == 0) goto L_0x017d
            android.content.res.Resources r0 = r4.getResources()
            android.content.res.Configuration r0 = r0.getConfiguration()
            oOOO0O0O.o000OoOO.BsUTWEAMAI r0 = oOOO0O0O.Oooo0o0.OooOOOO.Wja3o2vx62(r0)
            oOOO0O0O.Oooo0o0.OooOOOO.eyd3OXAZgV(r0)
        L_0x017d:
            if (r3 != 0) goto L_0x0194
            oOOO0O0O.Oooo0o0.OooOOoo r0 = r1.mAutoTimeNightModeManager
            if (r0 != 0) goto L_0x018e
            oOOO0O0O.Oooo0o0.OooOo00 r0 = new oOOO0O0O.Oooo0o0.OooOo00
            oOOO0O0O.Oooo0o0.Oooo0OO r2 = oOOO0O0O.Oooo0o0.C0641Oooo0OO.HISPj7KHQ7(r4)
            r0.<init>(r1, r2)
            r1.mAutoTimeNightModeManager = r0
        L_0x018e:
            oOOO0O0O.Oooo0o0.OooOOoo r0 = r1.mAutoTimeNightModeManager
            r0.BsUTWEAMAI()
            goto L_0x019b
        L_0x0194:
            oOOO0O0O.Oooo0o0.OooOOoo r0 = r1.mAutoTimeNightModeManager
            if (r0 == 0) goto L_0x019b
            r0.HISPj7KHQ7()
        L_0x019b:
            r0 = 3
            if (r3 != r0) goto L_0x01af
            oOOO0O0O.Oooo0o0.OooOOoo r0 = r1.mAutoBatteryNightModeManager
            if (r0 != 0) goto L_0x01a9
            oOOO0O0O.Oooo0o0.OooOOo r0 = new oOOO0O0O.Oooo0o0.OooOOo
            r0.<init>(r1, r4)
            r1.mAutoBatteryNightModeManager = r0
        L_0x01a9:
            oOOO0O0O.Oooo0o0.OooOOoo r0 = r1.mAutoBatteryNightModeManager
            r0.BsUTWEAMAI()
            goto L_0x01b6
        L_0x01af:
            oOOO0O0O.Oooo0o0.OooOOoo r0 = r1.mAutoBatteryNightModeManager
            if (r0 == 0) goto L_0x01b6
            r0.HISPj7KHQ7()
        L_0x01b6:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.Oooo0o0.OooOo.OooOo0O(boolean, boolean):boolean");
    }

    public final void OooOo0o(Window window) {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        OnBackInvokedCallback onBackInvokedCallback;
        if (this.o0000OOo == null) {
            Window.Callback callback = window.getCallback();
            if (!(callback instanceof C0626OooOOo0)) {
                C0626OooOOo0 oooOOo0 = new C0626OooOOo0(this, callback);
                this.mAppCompatWindowCallback = oooOOo0;
                window.setCallback(oooOOo0);
                int[] iArr = sWindowBackgroundStyleable;
                Context context = this.o0000OOO;
                C0734o0000Ooo o0000ooo = new C0734o0000Ooo(context, context.obtainStyledAttributes((AttributeSet) null, iArr));
                Drawable SJowARcXwM = o0000ooo.SJowARcXwM(0);
                if (SJowARcXwM != null) {
                    window.setBackgroundDrawable(SJowARcXwM);
                }
                o0000ooo.OooOOO0();
                this.o0000OOo = window;
                if (Build.VERSION.SDK_INT >= 33 && (onBackInvokedDispatcher = this.mDispatcher) == null) {
                    if (!(onBackInvokedDispatcher == null || (onBackInvokedCallback = this.mBackCallback) == null)) {
                        C0624OooOOOo.eyd3OXAZgV(onBackInvokedDispatcher, onBackInvokedCallback);
                        this.mBackCallback = null;
                    }
                    Object obj = this.o0000OO;
                    if (obj instanceof Activity) {
                        Activity activity = (Activity) obj;
                        if (activity.getWindow() != null) {
                            this.mDispatcher = C0624OooOOOo.HISPj7KHQ7(activity);
                            OoooOO0();
                            return;
                        }
                    }
                    this.mDispatcher = null;
                    OoooOO0();
                    return;
                }
                return;
            }
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        throw new IllegalStateException("AppCompat has already installed itself into the Window");
    }

    public final void OooOoO(C0744OooO0Oo oooO0Oo) {
        if (!this.mClosingActionMenu) {
            this.mClosingActionMenu = true;
            ((ActionBarOverlayLayout) this.mDecorContentParent).OyIbF7L6XB();
            Window.Callback callback = this.o0000OOo.getCallback();
            if (callback != null && !this.o000OoO) {
                callback.onPanelClosed(108, oooO0Oo);
            }
            this.mClosingActionMenu = false;
        }
    }

    public final void OooOoO0(int i, C0629OooOo0O oooOo0O, C0744OooO0Oo oooO0Oo) {
        if (oooO0Oo == null) {
            if (oooOo0O == null && i >= 0) {
                C0629OooOo0O[] oooOo0OArr = this.mPanels;
                if (i < oooOo0OArr.length) {
                    oooOo0O = oooOo0OArr[i];
                }
            }
            if (oooOo0O != null) {
                oooO0Oo = oooOo0O.SJowARcXwM;
            }
        }
        if ((oooOo0O == null || oooOo0O.OooO0Oo) && !this.o000OoO) {
            this.mAppCompatWindowCallback.eyd3OXAZgV(this.o0000OOo.getCallback(), i, oooO0Oo);
        }
    }

    public final void OooOoOO(C0629OooOo0O oooOo0O, boolean z) {
        C0628OooOo0 oooOo0;
        C0709OoooOOo ooooOOo;
        if (!z || oooOo0O.HISPj7KHQ7 != 0 || (ooooOOo = this.mDecorContentParent) == null || !((ActionBarOverlayLayout) ooooOOo).OooO0oO()) {
            WindowManager windowManager = (WindowManager) this.o0000OOO.getSystemService("window");
            if (!(windowManager == null || !oooOo0O.OooO0Oo || (oooOo0 = oooOo0O.BsUTWEAMAI) == null)) {
                windowManager.removeView(oooOo0);
                if (z) {
                    OooOoO0(oooOo0O.HISPj7KHQ7, oooOo0O, (C0744OooO0Oo) null);
                }
            }
            oooOo0O.OooO0O0 = false;
            oooOo0O.OooO0OO = false;
            oooOo0O.OooO0Oo = false;
            oooOo0O.R7N8DF4OVS = null;
            oooOo0O.OooO0o0 = true;
            if (this.mPreparedPanel == oooOo0O) {
                this.mPreparedPanel = null;
            }
            if (oooOo0O.HISPj7KHQ7 == 0) {
                OoooOO0();
                return;
            }
            return;
        }
        OooOoO(oooOo0O.SJowARcXwM);
    }

    public final void OooOoo() {
        C0709OoooOOo ooooOOo = this.mDecorContentParent;
        if (ooooOOo != null) {
            ((ActionBarOverlayLayout) ooooOOo).OyIbF7L6XB();
        }
        if (this.o0000o0o != null) {
            this.o0000OOo.getDecorView().removeCallbacks(this.o0000o);
            if (this.o0000o0o.isShowing()) {
                try {
                    this.o0000o0o.dismiss();
                } catch (IllegalArgumentException unused) {
                }
            }
            this.o0000o0o = null;
        }
        C1552OoooOoo ooooOoo = this.o0000oO0;
        if (ooooOoo != null) {
            ooooOoo.Wja3o2vx62();
        }
        C0744OooO0Oo oooO0Oo = Oooo0(0).SJowARcXwM;
        if (oooO0Oo != null) {
            oooO0Oo.BsUTWEAMAI(true);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:59:0x00d4  */
    /* JADX WARNING: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean OooOooO(android.view.KeyEvent r7) {
        /*
            r6 = this;
            java.lang.Object r0 = r6.o0000OO
            boolean r1 = r0 instanceof oOOO0O0O.o000Oooo.OooOO0O
            if (r1 != 0) goto L_0x000a
            boolean r0 = r0 instanceof oOOO0O0O.Oooo0o0.C0631OooOoO
            if (r0 == 0) goto L_0x0014
        L_0x000a:
            android.view.Window r0 = r6.o0000OOo
            android.view.View r0 = r0.getDecorView()
            if (r0 == 0) goto L_0x0014
            int r0 = oOOO0O0O.o000Oooo.C1550OoooOo0.HISPj7KHQ7
        L_0x0014:
            int r0 = r7.getKeyCode()
            r1 = 1
            r2 = 82
            if (r0 != r2) goto L_0x002c
            oOOO0O0O.Oooo0o0.OooOOo0 r0 = r6.mAppCompatWindowCallback
            android.view.Window r3 = r6.o0000OOo
            android.view.Window$Callback r3 = r3.getCallback()
            boolean r0 = r0.HISPj7KHQ7(r3, r7)
            if (r0 == 0) goto L_0x002c
            return r1
        L_0x002c:
            int r0 = r7.getKeyCode()
            int r3 = r7.getAction()
            r4 = 0
            r5 = 4
            if (r3 != 0) goto L_0x005f
            if (r0 == r5) goto L_0x0050
            if (r0 == r2) goto L_0x003d
            goto L_0x005c
        L_0x003d:
            int r0 = r7.getRepeatCount()
            if (r0 != 0) goto L_0x00f4
            oOOO0O0O.Oooo0o0.OooOo0O r0 = r6.Oooo0(r4)
            boolean r2 = r0.OooO0Oo
            if (r2 != 0) goto L_0x00f4
            r6.OoooO0(r0, r7)
            goto L_0x00f4
        L_0x0050:
            int r7 = r7.getFlags()
            r7 = r7 & 128(0x80, float:1.794E-43)
            if (r7 == 0) goto L_0x0059
            goto L_0x005a
        L_0x0059:
            r1 = r4
        L_0x005a:
            r6.mLongPressBackDown = r1
        L_0x005c:
            r1 = r4
            goto L_0x00f4
        L_0x005f:
            if (r0 == r5) goto L_0x00ee
            if (r0 == r2) goto L_0x0064
            goto L_0x005c
        L_0x0064:
            oOOO0O0O.Oooo.eyd3OXAZgV r0 = r6.o0000o0
            if (r0 == 0) goto L_0x006a
            goto L_0x00f4
        L_0x006a:
            oOOO0O0O.Oooo0o0.OooOo0O r0 = r6.Oooo0(r4)
            oOOO0O0O.OoooO0.OoooOOo r2 = r6.mDecorContentParent
            android.content.Context r3 = r6.o0000OOO
            if (r2 == 0) goto L_0x00ac
            androidx.appcompat.widget.ActionBarOverlayLayout r2 = (androidx.appcompat.widget.ActionBarOverlayLayout) r2
            boolean r2 = r2.SJowARcXwM()
            if (r2 == 0) goto L_0x00ac
            android.view.ViewConfiguration r2 = android.view.ViewConfiguration.get(r3)
            boolean r2 = r2.hasPermanentMenuKey()
            if (r2 != 0) goto L_0x00ac
            oOOO0O0O.OoooO0.OoooOOo r2 = r6.mDecorContentParent
            androidx.appcompat.widget.ActionBarOverlayLayout r2 = (androidx.appcompat.widget.ActionBarOverlayLayout) r2
            boolean r2 = r2.OooO0oO()
            if (r2 != 0) goto L_0x00a3
            boolean r2 = r6.o000OoO
            if (r2 != 0) goto L_0x00cc
            boolean r7 = r6.OoooO0(r0, r7)
            if (r7 == 0) goto L_0x00cc
            oOOO0O0O.OoooO0.OoooOOo r7 = r6.mDecorContentParent
            androidx.appcompat.widget.ActionBarOverlayLayout r7 = (androidx.appcompat.widget.ActionBarOverlayLayout) r7
            boolean r7 = r7.OooOO0O()
            goto L_0x00d2
        L_0x00a3:
            oOOO0O0O.OoooO0.OoooOOo r7 = r6.mDecorContentParent
            androidx.appcompat.widget.ActionBarOverlayLayout r7 = (androidx.appcompat.widget.ActionBarOverlayLayout) r7
            boolean r7 = r7.OooO0O0()
            goto L_0x00d2
        L_0x00ac:
            boolean r2 = r0.OooO0Oo
            if (r2 != 0) goto L_0x00ce
            boolean r5 = r0.OooO0OO
            if (r5 == 0) goto L_0x00b5
            goto L_0x00ce
        L_0x00b5:
            boolean r2 = r0.OooO0O0
            if (r2 == 0) goto L_0x00cc
            boolean r2 = r0.OooO0o
            if (r2 == 0) goto L_0x00c4
            r0.OooO0O0 = r4
            boolean r2 = r6.OoooO0(r0, r7)
            goto L_0x00c5
        L_0x00c4:
            r2 = r1
        L_0x00c5:
            if (r2 == 0) goto L_0x00cc
            r6.Oooo(r0, r7)
            r7 = r1
            goto L_0x00d2
        L_0x00cc:
            r7 = r4
            goto L_0x00d2
        L_0x00ce:
            r6.OooOoOO(r0, r1)
            r7 = r2
        L_0x00d2:
            if (r7 == 0) goto L_0x00f4
            android.content.Context r7 = r3.getApplicationContext()
            java.lang.String r0 = "audio"
            java.lang.Object r7 = r7.getSystemService(r0)
            android.media.AudioManager r7 = (android.media.AudioManager) r7
            if (r7 == 0) goto L_0x00e6
            r7.playSoundEffect(r4)
            goto L_0x00f4
        L_0x00e6:
            java.lang.String r7 = "AppCompatDelegate"
            java.lang.String r0 = "Couldn't get audio manager"
            android.util.Log.w(r7, r0)
            goto L_0x00f4
        L_0x00ee:
            boolean r7 = r6.Oooo0oO()
            if (r7 == 0) goto L_0x005c
        L_0x00f4:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.Oooo0o0.OooOo.OooOooO(android.view.KeyEvent):boolean");
    }

    public final void OooOooo(int i) {
        C0629OooOo0O Oooo0 = Oooo0(i);
        if (Oooo0.SJowARcXwM != null) {
            Bundle bundle = new Bundle();
            Oooo0.SJowARcXwM.OooOo0O(bundle);
            if (bundle.size() > 0) {
                Oooo0.OooO0oO = bundle;
            }
            Oooo0.SJowARcXwM.OooOooO();
            Oooo0.SJowARcXwM.clear();
        }
        Oooo0.OooO0o = true;
        Oooo0.OooO0o0 = true;
        if ((i == 108 || i == 0) && this.mDecorContentParent != null) {
            C0629OooOo0O Oooo02 = Oooo0(0);
            Oooo02.OooO0O0 = false;
            OoooO0(Oooo02, (KeyEvent) null);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:70:0x0153, code lost:
        if (r3 != null) goto L_0x0155;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:0x0173, code lost:
        if (r3.o0000Oo0.getCount() > 0) goto L_0x0175;
     */
    /* JADX WARNING: Removed duplicated region for block: B:92:0x01d1  */
    /* JADX WARNING: Removed duplicated region for block: B:95:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void Oooo(oOOO0O0O.Oooo0o0.C0629OooOo0O r18, android.view.KeyEvent r19) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            boolean r2 = r1.OooO0Oo
            if (r2 != 0) goto L_0x01d7
            boolean r2 = r0.o000OoO
            if (r2 == 0) goto L_0x000e
            goto L_0x01d7
        L_0x000e:
            int r2 = r1.HISPj7KHQ7
            android.content.Context r3 = r0.o0000OOO
            if (r2 != 0) goto L_0x0024
            android.content.res.Resources r4 = r3.getResources()
            android.content.res.Configuration r4 = r4.getConfiguration()
            int r4 = r4.screenLayout
            r4 = r4 & 15
            r5 = 4
            if (r4 != r5) goto L_0x0024
            return
        L_0x0024:
            android.view.Window r4 = r0.o0000OOo
            android.view.Window$Callback r4 = r4.getCallback()
            r5 = 1
            if (r4 == 0) goto L_0x0039
            oOOO0O0O.OoooO00.OooO0Oo r6 = r1.SJowARcXwM
            boolean r4 = r4.onMenuOpened(r2, r6)
            if (r4 != 0) goto L_0x0039
            r0.OooOoOO(r1, r5)
            return
        L_0x0039:
            java.lang.String r4 = "window"
            java.lang.Object r4 = r3.getSystemService(r4)
            android.view.WindowManager r4 = (android.view.WindowManager) r4
            if (r4 != 0) goto L_0x0044
            return
        L_0x0044:
            boolean r6 = r17.OoooO0(r18, r19)
            if (r6 != 0) goto L_0x004b
            return
        L_0x004b:
            oOOO0O0O.Oooo0o0.OooOo0 r6 = r1.BsUTWEAMAI
            r7 = 0
            r8 = -2
            if (r6 == 0) goto L_0x0068
            boolean r9 = r1.OooO0o0
            if (r9 == 0) goto L_0x0056
            goto L_0x0068
        L_0x0056:
            android.view.View r3 = r1.cWbN6pumKk
            if (r3 == 0) goto L_0x01ae
            android.view.ViewGroup$LayoutParams r3 = r3.getLayoutParams()
            if (r3 == 0) goto L_0x01ae
            int r3 = r3.width
            r6 = -1
            if (r3 != r6) goto L_0x01ae
            r10 = r6
            goto L_0x01af
        L_0x0068:
            if (r6 != 0) goto L_0x00e3
            r17.Oooo0O0()
            oOOO0O0O.Oooo0o0.HISPj7KHQ7 r6 = r0.o0000Oo
            if (r6 == 0) goto L_0x0076
            android.content.Context r6 = r6.BsUTWEAMAI()
            goto L_0x0077
        L_0x0076:
            r6 = 0
        L_0x0077:
            if (r6 != 0) goto L_0x007a
            goto L_0x007b
        L_0x007a:
            r3 = r6
        L_0x007b:
            android.util.TypedValue r6 = new android.util.TypedValue
            r6.<init>()
            android.content.res.Resources r9 = r3.getResources()
            android.content.res.Resources$Theme r9 = r9.newTheme()
            android.content.res.Resources$Theme r10 = r3.getTheme()
            r9.setTo(r10)
            r10 = 2130968586(0x7f04000a, float:1.754583E38)
            r9.resolveAttribute(r10, r6, r5)
            int r10 = r6.resourceId
            if (r10 == 0) goto L_0x009c
            r9.applyStyle(r10, r5)
        L_0x009c:
            r10 = 2130969660(0x7f04043c, float:1.7548008E38)
            r9.resolveAttribute(r10, r6, r5)
            int r6 = r6.resourceId
            if (r6 == 0) goto L_0x00aa
            r9.applyStyle(r6, r5)
            goto L_0x00b0
        L_0x00aa:
            r6 = 2132017921(0x7f140301, float:1.9674134E38)
            r9.applyStyle(r6, r5)
        L_0x00b0:
            oOOO0O0O.Oooo.BsUTWEAMAI r6 = new oOOO0O0O.Oooo.BsUTWEAMAI
            r6.<init>((android.content.Context) r3, (int) r7)
            android.content.res.Resources$Theme r3 = r6.getTheme()
            r3.setTo(r9)
            r1.OooO00o = r6
            int[] r3 = oOOO0O0O.Oooo0OO.C0615HISPj7KHQ7.OooO00o
            android.content.res.TypedArray r3 = r6.obtainStyledAttributes(r3)
            r6 = 86
            int r6 = r3.getResourceId(r6, r7)
            r1.Wja3o2vx62 = r6
            int r6 = r3.getResourceId(r5, r7)
            r1.DxDJysLV5r = r6
            r3.recycle()
            oOOO0O0O.Oooo0o0.OooOo0 r3 = new oOOO0O0O.Oooo0o0.OooOo0
            oOOO0O0O.Oooo.BsUTWEAMAI r6 = r1.OooO00o
            r3.<init>(r0, r6)
            r1.BsUTWEAMAI = r3
            r3 = 81
            r1.eyd3OXAZgV = r3
            goto L_0x00f2
        L_0x00e3:
            boolean r3 = r1.OooO0o0
            if (r3 == 0) goto L_0x00f2
            int r3 = r6.getChildCount()
            if (r3 <= 0) goto L_0x00f2
            oOOO0O0O.Oooo0o0.OooOo0 r3 = r1.BsUTWEAMAI
            r3.removeAllViews()
        L_0x00f2:
            android.view.View r3 = r1.cWbN6pumKk
            if (r3 == 0) goto L_0x00f9
            r1.R7N8DF4OVS = r3
            goto L_0x0155
        L_0x00f9:
            oOOO0O0O.OoooO00.OooO0Oo r3 = r1.SJowARcXwM
            if (r3 != 0) goto L_0x00ff
            goto L_0x01d5
        L_0x00ff:
            oOOO0O0O.Oooo0o0.OooOo0o r3 = r0.mPanelMenuPresenterCallback
            if (r3 != 0) goto L_0x010a
            oOOO0O0O.Oooo0o0.OooOo0o r3 = new oOOO0O0O.Oooo0o0.OooOo0o
            r3.<init>(r0)
            r0.mPanelMenuPresenterCallback = r3
        L_0x010a:
            oOOO0O0O.Oooo0o0.OooOo0o r3 = r0.mPanelMenuPresenterCallback
            oOOO0O0O.OoooO00.OyIbF7L6XB r6 = r1.OyIbF7L6XB
            if (r6 != 0) goto L_0x0123
            oOOO0O0O.OoooO00.OyIbF7L6XB r6 = new oOOO0O0O.OoooO00.OyIbF7L6XB
            oOOO0O0O.Oooo.BsUTWEAMAI r9 = r1.OooO00o
            r6.<init>(r9)
            r1.OyIbF7L6XB = r6
            r6.R7N8DF4OVS(r3)
            oOOO0O0O.OoooO00.OooO0Oo r3 = r1.SJowARcXwM
            oOOO0O0O.OoooO00.OyIbF7L6XB r6 = r1.OyIbF7L6XB
            r3.Wja3o2vx62(r6)
        L_0x0123:
            oOOO0O0O.OoooO00.OyIbF7L6XB r3 = r1.OyIbF7L6XB
            oOOO0O0O.Oooo0o0.OooOo0 r6 = r1.BsUTWEAMAI
            androidx.appcompat.view.menu.ExpandedMenuView r9 = r3.o0000OOo
            if (r9 != 0) goto L_0x014f
            android.view.LayoutInflater r9 = r3.o0000OO
            r10 = 2131558413(0x7f0d000d, float:1.8742141E38)
            android.view.View r6 = r9.inflate(r10, r6, r7)
            androidx.appcompat.view.menu.ExpandedMenuView r6 = (androidx.appcompat.view.menu.ExpandedMenuView) r6
            r3.o0000OOo = r6
            oOOO0O0O.OoooO00.SJowARcXwM r6 = r3.o0000Oo0
            if (r6 != 0) goto L_0x0143
            oOOO0O0O.OoooO00.SJowARcXwM r6 = new oOOO0O0O.OoooO00.SJowARcXwM
            r6.<init>(r3)
            r3.o0000Oo0 = r6
        L_0x0143:
            androidx.appcompat.view.menu.ExpandedMenuView r6 = r3.o0000OOo
            oOOO0O0O.OoooO00.SJowARcXwM r9 = r3.o0000Oo0
            r6.setAdapter(r9)
            androidx.appcompat.view.menu.ExpandedMenuView r6 = r3.o0000OOo
            r6.setOnItemClickListener(r3)
        L_0x014f:
            androidx.appcompat.view.menu.ExpandedMenuView r3 = r3.o0000OOo
            r1.R7N8DF4OVS = r3
            if (r3 == 0) goto L_0x01d5
        L_0x0155:
            android.view.View r3 = r1.R7N8DF4OVS
            if (r3 != 0) goto L_0x015b
            goto L_0x01d5
        L_0x015b:
            android.view.View r3 = r1.cWbN6pumKk
            if (r3 == 0) goto L_0x0160
            goto L_0x0175
        L_0x0160:
            oOOO0O0O.OoooO00.OyIbF7L6XB r3 = r1.OyIbF7L6XB
            oOOO0O0O.OoooO00.SJowARcXwM r6 = r3.o0000Oo0
            if (r6 != 0) goto L_0x016d
            oOOO0O0O.OoooO00.SJowARcXwM r6 = new oOOO0O0O.OoooO00.SJowARcXwM
            r6.<init>(r3)
            r3.o0000Oo0 = r6
        L_0x016d:
            oOOO0O0O.OoooO00.SJowARcXwM r3 = r3.o0000Oo0
            int r3 = r3.getCount()
            if (r3 <= 0) goto L_0x01d5
        L_0x0175:
            android.view.View r3 = r1.R7N8DF4OVS
            android.view.ViewGroup$LayoutParams r3 = r3.getLayoutParams()
            if (r3 != 0) goto L_0x0182
            android.view.ViewGroup$LayoutParams r3 = new android.view.ViewGroup$LayoutParams
            r3.<init>(r8, r8)
        L_0x0182:
            int r6 = r1.Wja3o2vx62
            oOOO0O0O.Oooo0o0.OooOo0 r9 = r1.BsUTWEAMAI
            r9.setBackgroundResource(r6)
            android.view.View r6 = r1.R7N8DF4OVS
            android.view.ViewParent r6 = r6.getParent()
            boolean r9 = r6 instanceof android.view.ViewGroup
            if (r9 == 0) goto L_0x019a
            android.view.ViewGroup r6 = (android.view.ViewGroup) r6
            android.view.View r9 = r1.R7N8DF4OVS
            r6.removeView(r9)
        L_0x019a:
            oOOO0O0O.Oooo0o0.OooOo0 r6 = r1.BsUTWEAMAI
            android.view.View r9 = r1.R7N8DF4OVS
            r6.addView(r9, r3)
            android.view.View r3 = r1.R7N8DF4OVS
            boolean r3 = r3.hasFocus()
            if (r3 != 0) goto L_0x01ae
            android.view.View r3 = r1.R7N8DF4OVS
            r3.requestFocus()
        L_0x01ae:
            r10 = r8
        L_0x01af:
            r1.OooO0OO = r7
            android.view.WindowManager$LayoutParams r3 = new android.view.WindowManager$LayoutParams
            r13 = 0
            r14 = 1002(0x3ea, float:1.404E-42)
            r11 = -2
            r12 = 0
            r15 = 8519680(0x820000, float:1.1938615E-38)
            r16 = -3
            r9 = r3
            r9.<init>(r10, r11, r12, r13, r14, r15, r16)
            int r6 = r1.eyd3OXAZgV
            r3.gravity = r6
            int r6 = r1.DxDJysLV5r
            r3.windowAnimations = r6
            oOOO0O0O.Oooo0o0.OooOo0 r6 = r1.BsUTWEAMAI
            r4.addView(r6, r3)
            r1.OooO0Oo = r5
            if (r2 != 0) goto L_0x01d4
            r17.OoooOO0()
        L_0x01d4:
            return
        L_0x01d5:
            r1.OooO0o0 = r5
        L_0x01d7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.Oooo0o0.OooOo.Oooo(oOOO0O0O.Oooo0o0.OooOo0O, android.view.KeyEvent):void");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v0, resolved type: oOOO0O0O.Oooo0o0.OooOo0O[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v1, resolved type: java.lang.Object[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v0, resolved type: oOOO0O0O.Oooo0o0.OooOo0O} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v2, resolved type: oOOO0O0O.Oooo0o0.OooOo0O[]} */
    /* JADX WARNING: type inference failed for: r2v1, types: [java.lang.Object, oOOO0O0O.Oooo0o0.OooOo0O] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.Oooo0o0.C0629OooOo0O Oooo0(int r5) {
        /*
            r4 = this;
            oOOO0O0O.Oooo0o0.OooOo0O[] r0 = r4.mPanels
            r1 = 0
            if (r0 == 0) goto L_0x0008
            int r2 = r0.length
            if (r2 > r5) goto L_0x0015
        L_0x0008:
            int r2 = r5 + 1
            oOOO0O0O.Oooo0o0.OooOo0O[] r2 = new oOOO0O0O.Oooo0o0.C0629OooOo0O[r2]
            if (r0 == 0) goto L_0x0012
            int r3 = r0.length
            java.lang.System.arraycopy(r0, r1, r2, r1, r3)
        L_0x0012:
            r4.mPanels = r2
            r0 = r2
        L_0x0015:
            r2 = r0[r5]
            if (r2 != 0) goto L_0x0024
            oOOO0O0O.Oooo0o0.OooOo0O r2 = new oOOO0O0O.Oooo0o0.OooOo0O
            r2.<init>()
            r2.HISPj7KHQ7 = r5
            r2.OooO0o0 = r1
            r0[r5] = r2
        L_0x0024:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.Oooo0o0.OooOo.Oooo0(int):oOOO0O0O.Oooo0o0.OooOo0O");
    }

    public final void Oooo000() {
        ViewGroup viewGroup;
        if (!this.mSubDecorInstalled) {
            int[] iArr = C0615HISPj7KHQ7.OooO00o;
            Context context = this.o0000OOO;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(iArr);
            if (obtainStyledAttributes.hasValue(117)) {
                if (obtainStyledAttributes.getBoolean(126, false)) {
                    OooOO0(1);
                } else if (obtainStyledAttributes.getBoolean(117, false)) {
                    OooOO0(108);
                }
                if (obtainStyledAttributes.getBoolean(118, false)) {
                    OooOO0(109);
                }
                if (obtainStyledAttributes.getBoolean(119, false)) {
                    OooOO0(10);
                }
                this.o000 = obtainStyledAttributes.getBoolean(0, false);
                obtainStyledAttributes.recycle();
                Oooo00O();
                this.o0000OOo.getDecorView();
                LayoutInflater from = LayoutInflater.from(context);
                if (this.o000O000) {
                    viewGroup = this.o0000ooO ? (ViewGroup) from.inflate(R.layout.abc_screen_simple_overlay_action_mode, (ViewGroup) null) : (ViewGroup) from.inflate(R.layout.abc_screen_simple, (ViewGroup) null);
                } else if (this.o000) {
                    viewGroup = (ViewGroup) from.inflate(R.layout.abc_dialog_title_material, (ViewGroup) null);
                    this.o0000oo0 = false;
                    this.o0000oOo = false;
                } else if (this.o0000oOo) {
                    TypedValue typedValue = new TypedValue();
                    context.getTheme().resolveAttribute(R.attr.actionBarTheme, typedValue, true);
                    viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new C0571BsUTWEAMAI(context, typedValue.resourceId) : context).inflate(R.layout.abc_screen_toolbar, (ViewGroup) null);
                    C0709OoooOOo ooooOOo = (C0709OoooOOo) viewGroup.findViewById(R.id.decor_content_parent);
                    this.mDecorContentParent = ooooOOo;
                    ooooOOo.setWindowCallback(this.o0000OOo.getCallback());
                    if (this.o0000oo0) {
                        ((ActionBarOverlayLayout) this.mDecorContentParent).OooO0Oo(109);
                    }
                    if (this.mFeatureProgress) {
                        ((ActionBarOverlayLayout) this.mDecorContentParent).OooO0Oo(2);
                    }
                    if (this.mFeatureIndeterminateProgress) {
                        ((ActionBarOverlayLayout) this.mDecorContentParent).OooO0Oo(5);
                    }
                } else {
                    viewGroup = null;
                }
                if (viewGroup != null) {
                    OooO oooO = new OooO(this);
                    int i = C1550OoooOo0.HISPj7KHQ7;
                    C1545OoooO00.OooO0Oo(viewGroup, oooO);
                    if (this.mDecorContentParent == null) {
                        this.mTitleView = (TextView) viewGroup.findViewById(R.id.title);
                    }
                    try {
                        Method method = viewGroup.getClass().getMethod("makeOptionalFitsSystemWindows", (Class[]) null);
                        if (!method.isAccessible()) {
                            method.setAccessible(true);
                        }
                        method.invoke(viewGroup, (Object[]) null);
                    } catch (NoSuchMethodException unused) {
                        Log.d("ViewUtils", "Could not find method makeOptionalFitsSystemWindows. Oh well...");
                    } catch (InvocationTargetException e) {
                        Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e);
                    } catch (IllegalAccessException e2) {
                        Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e2);
                    }
                    ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(R.id.action_bar_activity_content);
                    ViewGroup viewGroup2 = (ViewGroup) this.o0000OOo.findViewById(16908290);
                    if (viewGroup2 != null) {
                        while (viewGroup2.getChildCount() > 0) {
                            View childAt = viewGroup2.getChildAt(0);
                            viewGroup2.removeViewAt(0);
                            contentFrameLayout.addView(childAt);
                        }
                        viewGroup2.setId(-1);
                        contentFrameLayout.setId(16908290);
                        if (viewGroup2 instanceof FrameLayout) {
                            ((FrameLayout) viewGroup2).setForeground((Drawable) null);
                        }
                    }
                    this.o0000OOo.setContentView(viewGroup);
                    contentFrameLayout.setAttachListener(new OooO(this));
                    this.o0000oOO = viewGroup;
                    Object obj = this.o0000OO;
                    CharSequence title = obj instanceof Activity ? ((Activity) obj).getTitle() : this.mTitle;
                    if (!TextUtils.isEmpty(title)) {
                        C0709OoooOOo ooooOOo2 = this.mDecorContentParent;
                        if (ooooOOo2 != null) {
                            ooooOOo2.setWindowTitle(title);
                        } else {
                            C0618HISPj7KHQ7 hISPj7KHQ7 = this.o0000Oo;
                            if (hISPj7KHQ7 != null) {
                                hISPj7KHQ7.OooO0oO(title);
                            } else {
                                TextView textView = this.mTitleView;
                                if (textView != null) {
                                    textView.setText(title);
                                }
                            }
                        }
                    }
                    ContentFrameLayout contentFrameLayout2 = (ContentFrameLayout) this.o0000oOO.findViewById(16908290);
                    View decorView = this.o0000OOo.getDecorView();
                    contentFrameLayout2.HISPj7KHQ7(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
                    TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(iArr);
                    obtainStyledAttributes2.getValue(Sdk$SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE, contentFrameLayout2.getMinWidthMajor());
                    obtainStyledAttributes2.getValue(Sdk$SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE, contentFrameLayout2.getMinWidthMinor());
                    if (obtainStyledAttributes2.hasValue(Sdk$SDKError.Reason.INVALID_ADS_ENDPOINT_VALUE)) {
                        obtainStyledAttributes2.getValue(Sdk$SDKError.Reason.INVALID_ADS_ENDPOINT_VALUE, contentFrameLayout2.getFixedWidthMajor());
                    }
                    if (obtainStyledAttributes2.hasValue(Sdk$SDKError.Reason.INVALID_RI_ENDPOINT_VALUE)) {
                        obtainStyledAttributes2.getValue(Sdk$SDKError.Reason.INVALID_RI_ENDPOINT_VALUE, contentFrameLayout2.getFixedWidthMinor());
                    }
                    if (obtainStyledAttributes2.hasValue(com.artifex.sonui.editor.R.styleable.AppCompatTheme_windowNoTitle)) {
                        obtainStyledAttributes2.getValue(com.artifex.sonui.editor.R.styleable.AppCompatTheme_windowNoTitle, contentFrameLayout2.getFixedHeightMajor());
                    }
                    if (obtainStyledAttributes2.hasValue(Sdk$SDKError.Reason.TPAT_ERROR_VALUE)) {
                        obtainStyledAttributes2.getValue(Sdk$SDKError.Reason.TPAT_ERROR_VALUE, contentFrameLayout2.getFixedHeightMinor());
                    }
                    obtainStyledAttributes2.recycle();
                    contentFrameLayout2.requestLayout();
                    this.mSubDecorInstalled = true;
                    C0629OooOo0O Oooo0 = Oooo0(0);
                    if (!this.o000OoO && Oooo0.SJowARcXwM == null) {
                        Oooo0OO(108);
                        return;
                    }
                    return;
                }
                StringBuilder sb = new StringBuilder("AppCompat does not support the current theme features: { windowActionBar: ");
                sb.append(this.o0000oOo);
                sb.append(", windowActionBarOverlay: ");
                sb.append(this.o0000oo0);
                sb.append(", android:windowIsFloating: ");
                sb.append(this.o000);
                sb.append(", windowActionModeOverlay: ");
                sb.append(this.o0000ooO);
                sb.append(", windowNoTitle: ");
                throw new IllegalArgumentException(C2371HISPj7KHQ7.OooO0O0(" }", sb, this.o000O000));
            }
            obtainStyledAttributes.recycle();
            throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
        }
    }

    public final void Oooo00O() {
        if (this.o0000OOo == null) {
            Object obj = this.o0000OO;
            if (obj instanceof Activity) {
                OooOo0o(((Activity) obj).getWindow());
            }
        }
        if (this.o0000OOo == null) {
            throw new IllegalStateException("We have not been given a Window");
        }
    }

    public final C0629OooOo0O Oooo00o(C0744OooO0Oo oooO0Oo) {
        C0629OooOo0O[] oooOo0OArr = this.mPanels;
        int length = oooOo0OArr != null ? oooOo0OArr.length : 0;
        for (int i = 0; i < length; i++) {
            C0629OooOo0O oooOo0O = oooOo0OArr[i];
            if (oooOo0O != null && oooOo0O.SJowARcXwM == oooO0Oo) {
                return oooOo0O;
            }
        }
        return null;
    }

    public final void Oooo0O0() {
        Oooo000();
        if (this.o0000oOo && this.o0000Oo == null) {
            Object obj = this.o0000OO;
            if (obj instanceof Activity) {
                this.o0000Oo = new C0645Oooo0oo(this.o0000oo0, (Activity) obj);
            } else if (obj instanceof Dialog) {
                this.o0000Oo = new C0645Oooo0oo((Dialog) obj);
            }
            C0618HISPj7KHQ7 hISPj7KHQ7 = this.o0000Oo;
            if (hISPj7KHQ7 != null) {
                hISPj7KHQ7.OooO0OO(this.mEnableDefaultActionBarUp);
            }
        }
    }

    public final void Oooo0OO(int i) {
        this.o000Ooo = (1 << i) | this.o000Ooo;
        if (!this.o000O0o) {
            View decorView = this.o0000OOo.getDecorView();
            Runnable runnable = this.mInvalidatePanelMenuRunnable;
            int i2 = C1550OoooOo0.HISPj7KHQ7;
            decorView.postOnAnimation(runnable);
            this.o000O0o = true;
        }
    }

    public final int Oooo0o(int i, Context context) {
        if (i == -100) {
            return -1;
        }
        if (i == -1) {
            return i;
        }
        if (i != 0) {
            if (i == 1 || i == 2) {
                return i;
            }
            if (i == 3) {
                if (this.mAutoBatteryNightModeManager == null) {
                    this.mAutoBatteryNightModeManager = new C0625OooOOo(this, context);
                }
                return this.mAutoBatteryNightModeManager.eyd3OXAZgV();
            }
            throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
        } else if (((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() == 0) {
            return -1;
        } else {
            if (this.mAutoTimeNightModeManager == null) {
                this.mAutoTimeNightModeManager = new OooOo00(this, C0641Oooo0OO.HISPj7KHQ7(context));
            }
            return this.mAutoTimeNightModeManager.eyd3OXAZgV();
        }
    }

    public final boolean Oooo0o0() {
        return this.mHandleNativeActionModes;
    }

    public final boolean Oooo0oO() {
        boolean z = this.mLongPressBackDown;
        this.mLongPressBackDown = false;
        C0629OooOo0O Oooo0 = Oooo0(0);
        if (Oooo0.OooO0Oo) {
            if (!z) {
                OooOoOO(Oooo0, true);
            }
            return true;
        }
        C0585eyd3OXAZgV eyd3oxazgv = this.o0000o0;
        if (eyd3oxazgv != null) {
            eyd3oxazgv.HISPj7KHQ7();
            return true;
        }
        Oooo0O0();
        C0618HISPj7KHQ7 hISPj7KHQ7 = this.o0000Oo;
        return hISPj7KHQ7 != null && hISPj7KHQ7.Wja3o2vx62();
    }

    public final boolean Oooo0oo(int i, KeyEvent keyEvent) {
        Oooo0O0();
        C0618HISPj7KHQ7 hISPj7KHQ7 = this.o0000Oo;
        if (hISPj7KHQ7 != null && hISPj7KHQ7.OyIbF7L6XB(i, keyEvent)) {
            return true;
        }
        C0629OooOo0O oooOo0O = this.mPreparedPanel;
        if (oooOo0O == null || !OoooO00(oooOo0O, keyEvent.getKeyCode(), keyEvent)) {
            if (this.mPreparedPanel == null) {
                C0629OooOo0O Oooo0 = Oooo0(0);
                OoooO0(Oooo0, keyEvent);
                boolean OoooO00 = OoooO00(Oooo0, keyEvent.getKeyCode(), keyEvent);
                Oooo0.OooO0O0 = false;
                if (OoooO00) {
                    return true;
                }
            }
            return false;
        }
        C0629OooOo0O oooOo0O2 = this.mPreparedPanel;
        if (oooOo0O2 != null) {
            oooOo0O2.OooO0OO = true;
        }
        return true;
    }

    public final void OoooO() {
        if (this.mSubDecorInstalled) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    public final boolean OoooO0(C0629OooOo0O oooOo0O, KeyEvent keyEvent) {
        C0709OoooOOo ooooOOo;
        C0709OoooOOo ooooOOo2;
        C0709OoooOOo ooooOOo3;
        Resources.Theme theme;
        C0709OoooOOo ooooOOo4;
        if (this.o000OoO) {
            return false;
        }
        if (oooOo0O.OooO0O0) {
            return true;
        }
        C0629OooOo0O oooOo0O2 = this.mPreparedPanel;
        if (!(oooOo0O2 == null || oooOo0O2 == oooOo0O)) {
            OooOoOO(oooOo0O2, false);
        }
        Window.Callback callback = this.o0000OOo.getCallback();
        int i = oooOo0O.HISPj7KHQ7;
        if (callback != null) {
            oooOo0O.cWbN6pumKk = callback.onCreatePanelView(i);
        }
        boolean z = i == 0 || i == 108;
        if (z && (ooooOOo4 = this.mDecorContentParent) != null) {
            ((ActionBarOverlayLayout) ooooOOo4).OooOO0();
        }
        if (oooOo0O.cWbN6pumKk == null && (!z || !(this.o0000Oo instanceof C0639Oooo00o))) {
            C0744OooO0Oo oooO0Oo = oooOo0O.SJowARcXwM;
            if (oooO0Oo == null || oooOo0O.OooO0o) {
                if (oooO0Oo == null) {
                    Context context = this.o0000OOO;
                    if ((i == 0 || i == 108) && this.mDecorContentParent != null) {
                        TypedValue typedValue = new TypedValue();
                        Resources.Theme theme2 = context.getTheme();
                        theme2.resolveAttribute(R.attr.actionBarTheme, typedValue, true);
                        if (typedValue.resourceId != 0) {
                            theme = context.getResources().newTheme();
                            theme.setTo(theme2);
                            theme.applyStyle(typedValue.resourceId, true);
                            theme.resolveAttribute(R.attr.actionBarWidgetTheme, typedValue, true);
                        } else {
                            theme2.resolveAttribute(R.attr.actionBarWidgetTheme, typedValue, true);
                            theme = null;
                        }
                        if (typedValue.resourceId != 0) {
                            if (theme == null) {
                                theme = context.getResources().newTheme();
                                theme.setTo(theme2);
                            }
                            theme.applyStyle(typedValue.resourceId, true);
                        }
                        if (theme != null) {
                            C0571BsUTWEAMAI bsUTWEAMAI = new C0571BsUTWEAMAI(context, 0);
                            bsUTWEAMAI.getTheme().setTo(theme);
                            context = bsUTWEAMAI;
                        }
                    }
                    C0744OooO0Oo oooO0Oo2 = new C0744OooO0Oo(context);
                    oooO0Oo2.OooOo(this);
                    C0744OooO0Oo oooO0Oo3 = oooOo0O.SJowARcXwM;
                    if (oooO0Oo2 != oooO0Oo3) {
                        if (oooO0Oo3 != null) {
                            oooO0Oo3.OooOOoo(oooOo0O.OyIbF7L6XB);
                        }
                        oooOo0O.SJowARcXwM = oooO0Oo2;
                        oOOO0O0O.OoooO00.OyIbF7L6XB oyIbF7L6XB = oooOo0O.OyIbF7L6XB;
                        if (oyIbF7L6XB != null) {
                            oooO0Oo2.Wja3o2vx62(oyIbF7L6XB);
                        }
                    }
                    if (oooOo0O.SJowARcXwM == null) {
                        return false;
                    }
                }
                if (z && (ooooOOo3 = this.mDecorContentParent) != null) {
                    if (this.mActionMenuPresenterCallback == null) {
                        this.mActionMenuPresenterCallback = new C0623OooOO0o(this);
                    }
                    ((ActionBarOverlayLayout) ooooOOo3).OooO(oooOo0O.SJowARcXwM, this.mActionMenuPresenterCallback);
                }
                oooOo0O.SJowARcXwM.OooOooO();
                if (!callback.onCreatePanelMenu(i, oooOo0O.SJowARcXwM)) {
                    C0744OooO0Oo oooO0Oo4 = oooOo0O.SJowARcXwM;
                    if (oooO0Oo4 != null) {
                        if (oooO0Oo4 != null) {
                            oooO0Oo4.OooOOoo(oooOo0O.OyIbF7L6XB);
                        }
                        oooOo0O.SJowARcXwM = null;
                    }
                    if (z && (ooooOOo2 = this.mDecorContentParent) != null) {
                        ((ActionBarOverlayLayout) ooooOOo2).OooO((Menu) null, this.mActionMenuPresenterCallback);
                    }
                    return false;
                }
                oooOo0O.OooO0o = false;
            }
            oooOo0O.SJowARcXwM.OooOooO();
            Bundle bundle = oooOo0O.OooO0oO;
            if (bundle != null) {
                oooOo0O.SJowARcXwM.OooOo00(bundle);
                oooOo0O.OooO0oO = null;
            }
            if (!callback.onPreparePanel(0, oooOo0O.cWbN6pumKk, oooOo0O.SJowARcXwM)) {
                if (z && (ooooOOo = this.mDecorContentParent) != null) {
                    ((ActionBarOverlayLayout) ooooOOo).OooO((Menu) null, this.mActionMenuPresenterCallback);
                }
                oooOo0O.SJowARcXwM.OooOoo();
                return false;
            }
            oooOo0O.SJowARcXwM.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
            oooOo0O.SJowARcXwM.OooOoo();
        }
        oooOo0O.OooO0O0 = true;
        oooOo0O.OooO0OO = false;
        this.mPreparedPanel = oooOo0O;
        return true;
    }

    public final boolean OoooO00(C0629OooOo0O oooOo0O, int i, KeyEvent keyEvent) {
        C0744OooO0Oo oooO0Oo;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((oooOo0O.OooO0O0 || OoooO0(oooOo0O, keyEvent)) && (oooO0Oo = oooOo0O.SJowARcXwM) != null) {
            return oooO0Oo.performShortcut(i, keyEvent, 1);
        }
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r0 = r1.o0000oOO;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean OoooO0O() {
        /*
            r1 = this;
            boolean r0 = r1.mSubDecorInstalled
            if (r0 == 0) goto L_0x0010
            android.view.ViewGroup r0 = r1.o0000oOO
            if (r0 == 0) goto L_0x0010
            boolean r0 = r0.isLaidOut()
            if (r0 == 0) goto L_0x0010
            r0 = 1
            goto L_0x0011
        L_0x0010:
            r0 = 0
        L_0x0011:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.Oooo0o0.OooOo.OoooO0O():boolean");
    }

    public final void OoooOO0() {
        OnBackInvokedCallback onBackInvokedCallback;
        if (Build.VERSION.SDK_INT >= 33) {
            boolean z = false;
            if (this.mDispatcher != null && (Oooo0(0).OooO0Oo || this.o0000o0 != null)) {
                z = true;
            }
            if (z && this.mBackCallback == null) {
                this.mBackCallback = C0624OooOOOo.Wja3o2vx62(this.mDispatcher, this);
            } else if (!z && (onBackInvokedCallback = this.mBackCallback) != null) {
                C0624OooOOOo.eyd3OXAZgV(this.mDispatcher, onBackInvokedCallback);
                this.mBackCallback = null;
            }
        }
    }

    public final void R7N8DF4OVS(C0744OooO0Oo oooO0Oo) {
        C0709OoooOOo ooooOOo = this.mDecorContentParent;
        if (ooooOOo == null || !((ActionBarOverlayLayout) ooooOOo).SJowARcXwM() || (ViewConfiguration.get(this.o0000OOO).hasPermanentMenuKey() && !((ActionBarOverlayLayout) this.mDecorContentParent).OooO0o())) {
            C0629OooOo0O Oooo0 = Oooo0(0);
            Oooo0.OooO0o0 = true;
            OooOoOO(Oooo0, false);
            Oooo(Oooo0, (KeyEvent) null);
            return;
        }
        Window.Callback callback = this.o0000OOo.getCallback();
        if (((ActionBarOverlayLayout) this.mDecorContentParent).OooO0oO()) {
            ((ActionBarOverlayLayout) this.mDecorContentParent).OooO0O0();
            if (!this.o000OoO) {
                callback.onPanelClosed(108, Oooo0(0).SJowARcXwM);
            }
        } else if (callback != null && !this.o000OoO) {
            if (this.o000O0o && (1 & this.o000Ooo) != 0) {
                this.o0000OOo.getDecorView().removeCallbacks(this.mInvalidatePanelMenuRunnable);
                this.mInvalidatePanelMenuRunnable.run();
            }
            C0629OooOo0O Oooo02 = Oooo0(0);
            C0744OooO0Oo oooO0Oo2 = Oooo02.SJowARcXwM;
            if (oooO0Oo2 != null && !Oooo02.OooO0o && callback.onPreparePanel(0, Oooo02.cWbN6pumKk, oooO0Oo2)) {
                callback.onMenuOpened(108, Oooo02.SJowARcXwM);
                ((ActionBarOverlayLayout) this.mDecorContentParent).OooOO0O();
            }
        }
    }

    public final void eyd3OXAZgV(View view, ViewGroup.LayoutParams layoutParams) {
        Oooo000();
        ((ViewGroup) this.o0000oOO.findViewById(16908290)).addView(view, layoutParams);
        this.mAppCompatWindowCallback.Wja3o2vx62(this.o0000OOo.getCallback());
    }

    public final int o000oOoO(oo0o0Oo oo0o0oo) {
        boolean z;
        boolean z2;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int i;
        int OooO0Oo = oo0o0oo.OooO0Oo();
        ActionBarContextView actionBarContextView = this.o0000o0O;
        int i2 = 0;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            z = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.o0000o0O.getLayoutParams();
            boolean z3 = true;
            if (this.o0000o0O.isShown()) {
                if (this.mTempRect1 == null) {
                    this.mTempRect1 = new Rect();
                    this.mTempRect2 = new Rect();
                }
                Rect rect = this.mTempRect1;
                Rect rect2 = this.mTempRect2;
                rect.set(oo0o0oo.OooO0O0(), oo0o0oo.OooO0Oo(), oo0o0oo.OooO0OO(), oo0o0oo.OooO00o());
                C0733o0000OOo.HISPj7KHQ7(this.o0000oOO, rect, rect2);
                int i3 = rect.top;
                int i4 = rect.left;
                int i5 = rect.right;
                ViewGroup viewGroup = this.o0000oOO;
                int i6 = C1550OoooOo0.HISPj7KHQ7;
                oo0o0Oo HISPj7KHQ7 = C1544OoooO0.HISPj7KHQ7(viewGroup);
                int OooO0O0 = HISPj7KHQ7 == null ? 0 : HISPj7KHQ7.OooO0O0();
                int OooO0OO = HISPj7KHQ7 == null ? 0 : HISPj7KHQ7.OooO0OO();
                if (marginLayoutParams2.topMargin == i3 && marginLayoutParams2.leftMargin == i4 && marginLayoutParams2.rightMargin == i5) {
                    z2 = false;
                } else {
                    marginLayoutParams2.topMargin = i3;
                    marginLayoutParams2.leftMargin = i4;
                    marginLayoutParams2.rightMargin = i5;
                    z2 = true;
                }
                Context context = this.o0000OOO;
                if (i3 <= 0 || this.mStatusGuard != null) {
                    View view = this.mStatusGuard;
                    if (!(view == null || ((marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams()).height == (i = marginLayoutParams2.topMargin) && marginLayoutParams.leftMargin == OooO0O0 && marginLayoutParams.rightMargin == OooO0OO))) {
                        marginLayoutParams.height = i;
                        marginLayoutParams.leftMargin = OooO0O0;
                        marginLayoutParams.rightMargin = OooO0OO;
                        this.mStatusGuard.setLayoutParams(marginLayoutParams);
                    }
                } else {
                    View view2 = new View(context);
                    this.mStatusGuard = view2;
                    view2.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams2.topMargin, 51);
                    layoutParams.leftMargin = OooO0O0;
                    layoutParams.rightMargin = OooO0OO;
                    this.o0000oOO.addView(this.mStatusGuard, -1, layoutParams);
                }
                View view3 = this.mStatusGuard;
                if (view3 == null) {
                    z3 = false;
                }
                if (z3 && view3.getVisibility() != 0) {
                    View view4 = this.mStatusGuard;
                    view4.setBackgroundColor((view4.getWindowSystemUiVisibility() & 8192) != 0 ? Wja3o2vx62.getColor(context, R.color.abc_decor_view_status_guard_light) : Wja3o2vx62.getColor(context, R.color.abc_decor_view_status_guard));
                }
                if (!this.o0000ooO && z3) {
                    OooO0Oo = 0;
                }
                z = z3;
                z3 = z2;
            } else if (marginLayoutParams2.topMargin != 0) {
                marginLayoutParams2.topMargin = 0;
                z = false;
            } else {
                z = false;
                z3 = false;
            }
            if (z3) {
                this.o0000o0O.setLayoutParams(marginLayoutParams2);
            }
        }
        View view5 = this.mStatusGuard;
        if (view5 != null) {
            if (!z) {
                i2 = 8;
            }
            view5.setVisibility(i2);
        }
        return OooO0Oo;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x007b, code lost:
        if (((org.xmlpull.v1.XmlPullParser) r13).getDepth() > 1) goto L_0x007d;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.view.View onCreateView(android.view.View r10, java.lang.String r11, android.content.Context r12, android.util.AttributeSet r13) {
        /*
            r9 = this;
            oOOO0O0O.Oooo0o0.OooOoo0 r0 = r9.mAppCompatViewInflater
            if (r0 != 0) goto L_0x0055
            int[] r0 = oOOO0O0O.Oooo0OO.C0615HISPj7KHQ7.OooO00o
            android.content.Context r1 = r9.o0000OOO
            android.content.res.TypedArray r0 = r1.obtainStyledAttributes(r0)
            r2 = 116(0x74, float:1.63E-43)
            java.lang.String r2 = r0.getString(r2)
            r0.recycle()
            if (r2 != 0) goto L_0x001f
            oOOO0O0O.Oooo0o0.OooOoo0 r0 = new oOOO0O0O.Oooo0o0.OooOoo0
            r0.<init>()
            r9.mAppCompatViewInflater = r0
            goto L_0x0055
        L_0x001f:
            java.lang.ClassLoader r0 = r1.getClassLoader()     // Catch:{ all -> 0x0035 }
            java.lang.Class r0 = r0.loadClass(r2)     // Catch:{ all -> 0x0035 }
            r1 = 0
            java.lang.reflect.Constructor r0 = r0.getDeclaredConstructor(r1)     // Catch:{ all -> 0x0035 }
            java.lang.Object r0 = r0.newInstance(r1)     // Catch:{ all -> 0x0035 }
            oOOO0O0O.Oooo0o0.OooOoo0 r0 = (oOOO0O0O.Oooo0o0.C0635OooOoo0) r0     // Catch:{ all -> 0x0035 }
            r9.mAppCompatViewInflater = r0     // Catch:{ all -> 0x0035 }
            goto L_0x0055
        L_0x0035:
            r0 = move-exception
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "Failed to instantiate custom view inflater "
            r1.<init>(r3)
            r1.append(r2)
            java.lang.String r2 = ". Falling back to default."
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "AppCompatDelegate"
            android.util.Log.i(r2, r1, r0)
            oOOO0O0O.Oooo0o0.OooOoo0 r0 = new oOOO0O0O.Oooo0o0.OooOoo0
            r0.<init>()
            r9.mAppCompatViewInflater = r0
        L_0x0055:
            boolean r0 = IS_PRE_LOLLIPOP
            r1 = 0
            if (r0 == 0) goto L_0x00a3
            oOOO0O0O.Oooo0o0.OooOooo r0 = r9.mLayoutIncludeDetector
            if (r0 != 0) goto L_0x0065
            oOOO0O0O.Oooo0o0.OooOooo r0 = new oOOO0O0O.Oooo0o0.OooOooo
            r0.<init>()
            r9.mLayoutIncludeDetector = r0
        L_0x0065:
            oOOO0O0O.Oooo0o0.OooOooo r0 = r9.mLayoutIncludeDetector
            boolean r0 = r0.HISPj7KHQ7(r13)
            r2 = 1
            if (r0 == 0) goto L_0x0070
            r7 = r2
            goto L_0x00a4
        L_0x0070:
            boolean r0 = r13 instanceof org.xmlpull.v1.XmlPullParser
            if (r0 == 0) goto L_0x007f
            r0 = r13
            org.xmlpull.v1.XmlPullParser r0 = (org.xmlpull.v1.XmlPullParser) r0
            int r0 = r0.getDepth()
            if (r0 <= r2) goto L_0x00a3
        L_0x007d:
            r1 = r2
            goto L_0x00a3
        L_0x007f:
            r0 = r10
            android.view.ViewParent r0 = (android.view.ViewParent) r0
            if (r0 != 0) goto L_0x0085
            goto L_0x00a3
        L_0x0085:
            android.view.Window r3 = r9.o0000OOo
            android.view.View r3 = r3.getDecorView()
        L_0x008b:
            if (r0 != 0) goto L_0x008e
            goto L_0x007d
        L_0x008e:
            if (r0 == r3) goto L_0x00a3
            boolean r4 = r0 instanceof android.view.View
            if (r4 == 0) goto L_0x00a3
            r4 = r0
            android.view.View r4 = (android.view.View) r4
            boolean r4 = r4.isAttachedToWindow()
            if (r4 == 0) goto L_0x009e
            goto L_0x00a3
        L_0x009e:
            android.view.ViewParent r0 = r0.getParent()
            goto L_0x008b
        L_0x00a3:
            r7 = r1
        L_0x00a4:
            oOOO0O0O.Oooo0o0.OooOoo0 r2 = r9.mAppCompatViewInflater
            boolean r8 = IS_PRE_LOLLIPOP
            int r0 = oOOO0O0O.OoooO0.o0000OO0.HISPj7KHQ7
            r3 = r10
            r4 = r11
            r5 = r12
            r6 = r13
            android.view.View r10 = r2.R7N8DF4OVS(r3, r4, r5, r6, r7, r8)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.Oooo0o0.OooOo.onCreateView(android.view.View, java.lang.String, android.content.Context, android.util.AttributeSet):android.view.View");
    }

    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView((View) null, str, context, attributeSet);
    }
}
