package com.facebook.login.widget;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.facebook.AccessToken;
import com.facebook.AccessTokenTracker;
import com.facebook.CallbackManager;
import com.facebook.FacebookButtonBase;
import com.facebook.FacebookCallback;
import com.facebook.FacebookSdk;
import com.facebook.Profile;
import com.facebook.appevents.InternalAppEventsLogger;
import com.facebook.internal.AnalyticsEvents;
import com.facebook.internal.CallbackManagerImpl;
import com.facebook.internal.ServerProtocol;
import com.facebook.internal.Utility;
import com.facebook.internal.instrument.crashshield.CrashShieldHandler;
import com.facebook.login.DefaultAudience;
import com.facebook.login.LoginBehavior;
import com.facebook.login.LoginManager;
import com.facebook.login.LoginResult;
import com.facebook.login.LoginTargetApp;
import com.facebook.login.R;
import com.facebook.login.eyd3OXAZgV;
import com.facebook.login.widget.ToolTipPopup;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import kotlin.HISPj7KHQ7;
import kotlin.collections.EmptyList;
import oOOO0O0O.HISPj7KHQ7.Wja3o2vx62;
import oOOO0O0O.Oooo0.DxDJysLV5r;
import oOOO0O0O.Oooo0.OooO00o;
import oOOO0O0O.Oooo0O0.C0613Wja3o2vx62;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00ooOoO.C3419BsUTWEAMAI;
import oOOO0O0O.o0OO00oo.C3962HISPj7KHQ7;
import oOOO0O0O.oO0oO0.C8179OooO0oO;
import oOOO0O0O.oO0oO00o.C8197BsUTWEAMAI;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class LoginButton extends FacebookButtonBase {
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    private static final int MAX_BUTTON_TRANSPARENCY = 255;
    private static final int MIN_BUTTON_TRANSPARENCY = 0;
    private static final String TAG = LoginButton.class.getName();
    @Nullable
    private AccessTokenTracker accessTokenTracker;
    /* access modifiers changed from: private */
    @Nullable
    public DxDJysLV5r androidXLoginCaller;
    @Nullable
    private CallbackManager callbackManager;
    /* access modifiers changed from: private */
    public boolean confirmLogout;
    @Nullable
    private Float customButtonRadius;
    private int customButtonTransparency;
    @NotNull
    private final String loggerID;
    @NotNull
    private C8218SJowARcXwM loginManagerLazy;
    @Nullable
    private String loginText;
    @Nullable
    private String logoutText;
    @NotNull
    private final LoginButtonProperties properties;
    private boolean toolTipChecked;
    private long toolTipDisplayTime;
    @NotNull
    private ToolTipMode toolTipMode;
    @Nullable
    private ToolTipPopup toolTipPopup;
    @NotNull
    private ToolTipPopup.Style toolTipStyle;

    public static final class Companion {
        public Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
        }
    }

    public static class LoginButtonProperties {
        @NotNull
        private String authType = ServerProtocol.DIALOG_REREQUEST_AUTH_TYPE;
        @NotNull
        private DefaultAudience defaultAudience = DefaultAudience.FRIENDS;
        @NotNull
        private LoginBehavior loginBehavior = LoginBehavior.NATIVE_WITH_FALLBACK;
        @NotNull
        private LoginTargetApp loginTargetApp = LoginTargetApp.FACEBOOK;
        @Nullable
        private String messengerPageId;
        @NotNull
        private List<String> permissions = EmptyList.INSTANCE;
        private boolean resetMessengerState;
        private boolean shouldSkipAccountDeduplication;

        public final void clearPermissions() {
            this.permissions = EmptyList.INSTANCE;
        }

        @NotNull
        public final String getAuthType() {
            return this.authType;
        }

        @NotNull
        public final DefaultAudience getDefaultAudience() {
            return this.defaultAudience;
        }

        @NotNull
        public final LoginBehavior getLoginBehavior() {
            return this.loginBehavior;
        }

        @NotNull
        public final LoginTargetApp getLoginTargetApp() {
            return this.loginTargetApp;
        }

        @Nullable
        public final String getMessengerPageId() {
            return this.messengerPageId;
        }

        @NotNull
        public final List<String> getPermissions() {
            return this.permissions;
        }

        public final boolean getResetMessengerState() {
            return this.resetMessengerState;
        }

        public final boolean getShouldSkipAccountDeduplication() {
            return this.shouldSkipAccountDeduplication;
        }

        public final void setAuthType(@NotNull String str) {
            C8255OooO0o0.OooOOO0(str, "<set-?>");
            this.authType = str;
        }

        public final void setDefaultAudience(@NotNull DefaultAudience defaultAudience2) {
            C8255OooO0o0.OooOOO0(defaultAudience2, "<set-?>");
            this.defaultAudience = defaultAudience2;
        }

        public final void setLoginBehavior(@NotNull LoginBehavior loginBehavior2) {
            C8255OooO0o0.OooOOO0(loginBehavior2, "<set-?>");
            this.loginBehavior = loginBehavior2;
        }

        public final void setLoginTargetApp(@NotNull LoginTargetApp loginTargetApp2) {
            C8255OooO0o0.OooOOO0(loginTargetApp2, "<set-?>");
            this.loginTargetApp = loginTargetApp2;
        }

        public final void setMessengerPageId(@Nullable String str) {
            this.messengerPageId = str;
        }

        public final void setPermissions(@NotNull List<String> list) {
            C8255OooO0o0.OooOOO0(list, "<set-?>");
            this.permissions = list;
        }

        public final void setResetMessengerState(boolean z) {
            this.resetMessengerState = z;
        }
    }

    public class LoginClickListener implements View.OnClickListener {
        public LoginClickListener() {
        }

        public LoginManager HISPj7KHQ7() {
            LoginManager instance;
            LoginTargetApp loginTargetApp;
            LoginButton loginButton = LoginButton.this;
            if (CrashShieldHandler.isObjectCrashing(this)) {
                return null;
            }
            try {
                instance = LoginManager.Companion.getInstance();
                instance.setDefaultAudience(loginButton.getDefaultAudience());
                instance.setLoginBehavior(loginButton.getLoginBehavior());
                if (!CrashShieldHandler.isObjectCrashing(this)) {
                    loginTargetApp = LoginTargetApp.FACEBOOK;
                    instance.setLoginTargetApp(loginTargetApp);
                    instance.setAuthType(loginButton.getAuthType());
                    CrashShieldHandler.isObjectCrashing(this);
                    instance.setFamilyLogin(false);
                    instance.setShouldSkipAccountDeduplication(loginButton.getShouldSkipAccountDeduplication());
                    instance.setMessengerPageId(loginButton.getMessengerPageId());
                    instance.setResetMessengerState(loginButton.getResetMessengerState());
                    return instance;
                }
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, this);
                return null;
            }
            loginTargetApp = null;
            instance.setLoginTargetApp(loginTargetApp);
            instance.setAuthType(loginButton.getAuthType());
            CrashShieldHandler.isObjectCrashing(this);
            instance.setFamilyLogin(false);
            instance.setShouldSkipAccountDeduplication(loginButton.getShouldSkipAccountDeduplication());
            instance.setMessengerPageId(loginButton.getMessengerPageId());
            instance.setResetMessengerState(loginButton.getResetMessengerState());
            return instance;
        }

        public final void Wja3o2vx62() {
            LoginButton loginButton = LoginButton.this;
            if (!CrashShieldHandler.isObjectCrashing(this)) {
                try {
                    LoginManager HISPj7KHQ7 = HISPj7KHQ7();
                    DxDJysLV5r access$getAndroidXLoginCaller$p = loginButton.androidXLoginCaller;
                    if (access$getAndroidXLoginCaller$p != null) {
                        C0613Wja3o2vx62 HISPj7KHQ72 = access$getAndroidXLoginCaller$p.HISPj7KHQ7();
                        C8255OooO0o0.OooOO0O(HISPj7KHQ72, "null cannot be cast to non-null type com.facebook.login.LoginManager.FacebookLoginActivityResultContract");
                        LoginManager.FacebookLoginActivityResultContract facebookLoginActivityResultContract = (LoginManager.FacebookLoginActivityResultContract) HISPj7KHQ72;
                        CallbackManager callbackManager = loginButton.getCallbackManager();
                        if (callbackManager == null) {
                            callbackManager = new CallbackManagerImpl();
                        }
                        facebookLoginActivityResultContract.setCallbackManager(callbackManager);
                        access$getAndroidXLoginCaller$p.Wja3o2vx62(loginButton.getProperties().getPermissions());
                    } else if (loginButton.getFragment() != null) {
                        Fragment fragment = loginButton.getFragment();
                        if (fragment != null) {
                            HISPj7KHQ7.logIn(fragment, (Collection<String>) loginButton.getProperties().getPermissions(), loginButton.getLoggerID());
                        }
                    } else if (loginButton.getNativeFragment() != null) {
                        android.app.Fragment nativeFragment = loginButton.getNativeFragment();
                        if (nativeFragment != null) {
                            HISPj7KHQ7.logIn(nativeFragment, (Collection<String>) loginButton.getProperties().getPermissions(), loginButton.getLoggerID());
                        }
                    } else {
                        HISPj7KHQ7.logIn(loginButton.getActivity(), (Collection<String>) loginButton.getProperties().getPermissions(), loginButton.getLoggerID());
                    }
                } catch (Throwable th) {
                    CrashShieldHandler.handleThrowable(th, this);
                }
            }
        }

        public final void eyd3OXAZgV(Context context) {
            String str;
            LoginButton loginButton = LoginButton.this;
            if (!CrashShieldHandler.isObjectCrashing(this)) {
                try {
                    LoginManager HISPj7KHQ7 = HISPj7KHQ7();
                    if (loginButton.confirmLogout) {
                        String string = loginButton.getResources().getString(R.string.com_facebook_loginview_log_out_action);
                        C8255OooO0o0.OooOO0o(string, "resources.getString(R.st…loginview_log_out_action)");
                        String string2 = loginButton.getResources().getString(R.string.com_facebook_loginview_cancel_action);
                        C8255OooO0o0.OooOO0o(string2, "resources.getString(R.st…_loginview_cancel_action)");
                        Profile currentProfile = Profile.Companion.getCurrentProfile();
                        if ((currentProfile != null ? currentProfile.getName() : null) != null) {
                            String string3 = loginButton.getResources().getString(R.string.com_facebook_loginview_logged_in_as);
                            C8255OooO0o0.OooOO0o(string3, "resources.getString(R.st…k_loginview_logged_in_as)");
                            str = String.format(string3, Arrays.copyOf(new Object[]{currentProfile.getName()}, 1));
                        } else {
                            str = loginButton.getResources().getString(R.string.com_facebook_loginview_logged_in_using_facebook);
                            C8255OooO0o0.OooOO0o(str, "{\n          resources.ge…using_facebook)\n        }");
                        }
                        AlertDialog.Builder builder = new AlertDialog.Builder(context);
                        builder.setMessage(str).setCancelable(true).setPositiveButton(string, new eyd3OXAZgV(HISPj7KHQ7, 3)).setNegativeButton(string2, (DialogInterface.OnClickListener) null);
                        builder.create().show();
                        return;
                    }
                    HISPj7KHQ7.logOut();
                } catch (Throwable th) {
                    CrashShieldHandler.handleThrowable(th, this);
                }
            }
        }

        public void onClick(@NotNull View view) {
            LoginButton loginButton = LoginButton.this;
            if (!CrashShieldHandler.isObjectCrashing(this)) {
                try {
                    C8255OooO0o0.OooOOO0(view, "v");
                    loginButton.Wja3o2vx62(view);
                    AccessToken.Companion companion = AccessToken.Companion;
                    AccessToken currentAccessToken = companion.getCurrentAccessToken();
                    boolean isCurrentAccessTokenActive = companion.isCurrentAccessTokenActive();
                    if (isCurrentAccessTokenActive) {
                        Context context = loginButton.getContext();
                        C8255OooO0o0.OooOO0o(context, "context");
                        eyd3OXAZgV(context);
                    } else {
                        Wja3o2vx62();
                    }
                    InternalAppEventsLogger internalAppEventsLogger = new InternalAppEventsLogger(loginButton.getContext());
                    Bundle bundle = new Bundle();
                    int i = 1;
                    if (currentAccessToken != null) {
                        i = 0;
                    }
                    bundle.putInt("logging_in", i);
                    bundle.putInt("access_token_expired", isCurrentAccessTokenActive ? 1 : 0);
                    internalAppEventsLogger.logEventImplicitly(AnalyticsEvents.EVENT_LOGIN_VIEW_USAGE, bundle);
                } catch (Throwable th) {
                    CrashShieldHandler.handleThrowable(th, this);
                }
            }
        }
    }

    public enum ToolTipMode {
        AUTOMATIC(AnalyticsEvents.PARAMETER_SHARE_DIALOG_SHOW_AUTOMATIC, 0),
        DISPLAY_ALWAYS("display_always", 1),
        NEVER_DISPLAY("never_display", 2);
        
        @NotNull
        public static final Companion Companion = null;
        /* access modifiers changed from: private */
        @NotNull
        public static final ToolTipMode DEFAULT = null;
        private final int intValue;
        @NotNull
        private final String stringValue;

        public static final class Companion {
            public Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
            }

            @Nullable
            public final ToolTipMode fromInt(int i) {
                for (ToolTipMode toolTipMode : ToolTipMode.values()) {
                    if (toolTipMode.getIntValue() == i) {
                        return toolTipMode;
                    }
                }
                return null;
            }

            @NotNull
            public final ToolTipMode getDEFAULT() {
                return ToolTipMode.DEFAULT;
            }
        }

        static {
            ToolTipMode toolTipMode;
            Companion = new Companion((C8263OyIbF7L6XB) null);
            DEFAULT = toolTipMode;
        }

        private ToolTipMode(String str, int i) {
            this.stringValue = str;
            this.intValue = i;
        }

        public final int getIntValue() {
            return this.intValue;
        }

        @NotNull
        public String toString() {
            return this.stringValue;
        }
    }

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        /* JADX WARNING: Can't wrap try/catch for region: R(9:0|1|2|3|4|5|6|7|9) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        static {
            /*
                com.facebook.login.widget.LoginButton$ToolTipMode[] r0 = com.facebook.login.widget.LoginButton.ToolTipMode.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.facebook.login.widget.LoginButton$ToolTipMode r1 = com.facebook.login.widget.LoginButton.ToolTipMode.AUTOMATIC     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.facebook.login.widget.LoginButton$ToolTipMode r1 = com.facebook.login.widget.LoginButton.ToolTipMode.DISPLAY_ALWAYS     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                com.facebook.login.widget.LoginButton$ToolTipMode r1 = com.facebook.login.widget.LoginButton.ToolTipMode.NEVER_DISPLAY     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                $EnumSwitchMapping$0 = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facebook.login.widget.LoginButton.WhenMappings.<clinit>():void");
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public LoginButton(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, AnalyticsEvents.EVENT_LOGIN_BUTTON_CREATE, AnalyticsEvents.EVENT_LOGIN_BUTTON_DID_TAP);
        C8255OooO0o0.OooOOO0(context, "context");
        this.properties = new LoginButtonProperties();
        this.toolTipStyle = ToolTipPopup.Style.BLUE;
        this.toolTipMode = ToolTipMode.Companion.getDEFAULT();
        this.toolTipDisplayTime = ToolTipPopup.DEFAULT_POPUP_DISPLAY_TIME;
        this.loginManagerLazy = HISPj7KHQ7.Wja3o2vx62(LoginButton$loginManagerLazy$1.INSTANCE);
        this.customButtonTransparency = 255;
        this.loggerID = OooOOO0.cWbN6pumKk("randomUUID().toString()");
    }

    public final void OooO00o(String str) {
        if (!CrashShieldHandler.isObjectCrashing(this)) {
            try {
                ToolTipPopup toolTipPopup2 = new ToolTipPopup(str, this);
                toolTipPopup2.setStyle(this.toolTipStyle);
                toolTipPopup2.setNuxDisplayTime(this.toolTipDisplayTime);
                toolTipPopup2.show();
                this.toolTipPopup = toolTipPopup2;
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, this);
            }
        }
    }

    public final int OooO0O0(String str) {
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return 0;
        }
        try {
            return getCompoundPaddingLeft() + getCompoundDrawablePadding() + DxDJysLV5r(str) + getCompoundPaddingRight();
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, this);
            return 0;
        }
    }

    public final void OooO0OO(Context context, AttributeSet attributeSet, int i, int i2) {
        TypedArray obtainStyledAttributes;
        if (!CrashShieldHandler.isObjectCrashing(this)) {
            try {
                C8255OooO0o0.OooOOO0(context, "context");
                ToolTipMode.Companion companion = ToolTipMode.Companion;
                this.toolTipMode = companion.getDEFAULT();
                obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.com_facebook_login_view, i, i2);
                C8255OooO0o0.OooOO0o(obtainStyledAttributes, "context\n            .the…efStyleAttr, defStyleRes)");
                this.confirmLogout = obtainStyledAttributes.getBoolean(R.styleable.com_facebook_login_view_com_facebook_confirm_logout, true);
                setLoginText(obtainStyledAttributes.getString(R.styleable.com_facebook_login_view_com_facebook_login_text));
                setLogoutText(obtainStyledAttributes.getString(R.styleable.com_facebook_login_view_com_facebook_logout_text));
                ToolTipMode fromInt = companion.fromInt(obtainStyledAttributes.getInt(R.styleable.com_facebook_login_view_com_facebook_tooltip_mode, companion.getDEFAULT().getIntValue()));
                if (fromInt == null) {
                    fromInt = companion.getDEFAULT();
                }
                this.toolTipMode = fromInt;
                if (obtainStyledAttributes.hasValue(R.styleable.com_facebook_login_view_com_facebook_login_button_radius)) {
                    this.customButtonRadius = Float.valueOf(obtainStyledAttributes.getDimension(R.styleable.com_facebook_login_view_com_facebook_login_button_radius, 0.0f));
                }
                int integer = obtainStyledAttributes.getInteger(R.styleable.com_facebook_login_view_com_facebook_login_button_transparency, 255);
                this.customButtonTransparency = integer;
                int max = Math.max(0, integer);
                this.customButtonTransparency = max;
                this.customButtonTransparency = Math.min(255, max);
                obtainStyledAttributes.recycle();
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, this);
            }
        }
    }

    public final void OooO0Oo() {
        if (!CrashShieldHandler.isObjectCrashing(this)) {
            try {
                setCompoundDrawablesWithIntrinsicBounds(Wja3o2vx62.OooOoo0(getContext(), com.facebook.common.R.drawable.com_facebook_button_icon), (Drawable) null, (Drawable) null, (Drawable) null);
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, this);
            }
        }
    }

    public final void OooO0o() {
        if (!CrashShieldHandler.isObjectCrashing(this)) {
            try {
                Resources resources = getResources();
                if (isInEditMode() || !AccessToken.Companion.isCurrentAccessTokenActive()) {
                    String str = this.loginText;
                    if (str != null) {
                        setText(str);
                        return;
                    }
                    String string = resources.getString(getLoginButtonContinueLabel());
                    C8255OooO0o0.OooOO0o(string, "resources.getString(loginButtonContinueLabel)");
                    int width = getWidth();
                    if (width != 0 && OooO0O0(string) > width) {
                        string = resources.getString(R.string.com_facebook_loginview_log_in_button);
                        C8255OooO0o0.OooOO0o(string, "resources.getString(R.st…_loginview_log_in_button)");
                    }
                    setText(string);
                    return;
                }
                String str2 = this.logoutText;
                if (str2 == null) {
                    str2 = resources.getString(R.string.com_facebook_loginview_log_out_button);
                }
                setText(str2);
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, this);
            }
        }
    }

    public final void OooO0o0() {
        if (!CrashShieldHandler.isObjectCrashing(this)) {
            try {
                Float f = this.customButtonRadius;
                if (f != null) {
                    float floatValue = f.floatValue();
                    Drawable background = getBackground();
                    if (Build.VERSION.SDK_INT >= 29 && (background instanceof StateListDrawable)) {
                        int HISPj7KHQ7 = ((StateListDrawable) background).getStateCount();
                        for (int i = 0; i < HISPj7KHQ7; i++) {
                            Drawable OooO0OO = ((StateListDrawable) background).getStateDrawable(i);
                            GradientDrawable gradientDrawable = OooO0OO instanceof GradientDrawable ? (GradientDrawable) OooO0OO : null;
                            if (gradientDrawable != null) {
                                gradientDrawable.setCornerRadius(floatValue);
                            }
                        }
                    }
                    if (background instanceof GradientDrawable) {
                        ((GradientDrawable) background).setCornerRadius(floatValue);
                    }
                }
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, this);
            }
        }
    }

    public final void OyIbF7L6XB() {
        if (!CrashShieldHandler.isObjectCrashing(this)) {
            try {
                int i = WhenMappings.$EnumSwitchMapping$0[this.toolTipMode.ordinal()];
                if (i == 1) {
                    FacebookSdk.getExecutor().execute(new C3419BsUTWEAMAI(18, Utility.getMetadataApplicationId(getContext()), this));
                } else if (i == 2) {
                    String string = getResources().getString(R.string.com_facebook_tooltip_default);
                    C8255OooO0o0.OooOO0o(string, "resources.getString(R.st…facebook_tooltip_default)");
                    OooO00o(string);
                }
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, this);
            }
        }
    }

    public final void clearPermissions() {
        this.properties.clearPermissions();
    }

    public final void dismissToolTip() {
        ToolTipPopup toolTipPopup2 = this.toolTipPopup;
        if (toolTipPopup2 != null) {
            toolTipPopup2.dismiss();
        }
        this.toolTipPopup = null;
    }

    public final void eyd3OXAZgV(Context context, AttributeSet attributeSet, int i, int i2) {
        if (!CrashShieldHandler.isObjectCrashing(this)) {
            try {
                C8255OooO0o0.OooOOO0(context, "context");
                super.eyd3OXAZgV(context, attributeSet, i, i2);
                setInternalOnClickListener(getNewLoginClickListener());
                OooO0OO(context, attributeSet, i, i2);
                if (isInEditMode()) {
                    setBackgroundColor(getResources().getColor(com.facebook.common.R.color.com_facebook_blue));
                    setLoginText("Continue with Facebook");
                } else {
                    this.accessTokenTracker = new LoginButton$configureButton$1(this);
                }
                OooO0o();
                OooO0o0();
                if (!CrashShieldHandler.isObjectCrashing(this)) {
                    getBackground().setAlpha(this.customButtonTransparency);
                }
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, this);
                return;
            }
            OooO0Oo();
        }
    }

    @NotNull
    public final String getAuthType() {
        return this.properties.getAuthType();
    }

    @Nullable
    public final CallbackManager getCallbackManager() {
        return this.callbackManager;
    }

    @NotNull
    public final DefaultAudience getDefaultAudience() {
        return this.properties.getDefaultAudience();
    }

    public int getDefaultRequestCode() {
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return 0;
        }
        try {
            return CallbackManagerImpl.RequestCodeOffset.Login.toRequestCode();
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, this);
            return 0;
        }
    }

    public int getDefaultStyleResource() {
        return R.style.com_facebook_loginview_default_style;
    }

    @NotNull
    public final String getLoggerID() {
        return this.loggerID;
    }

    @NotNull
    public final LoginBehavior getLoginBehavior() {
        return this.properties.getLoginBehavior();
    }

    public final int getLoginButtonContinueLabel() {
        return R.string.com_facebook_loginview_log_in_button_continue;
    }

    @NotNull
    public final C8218SJowARcXwM getLoginManagerLazy() {
        return this.loginManagerLazy;
    }

    @NotNull
    public final LoginTargetApp getLoginTargetApp() {
        return this.properties.getLoginTargetApp();
    }

    @Nullable
    public final String getLoginText() {
        return this.loginText;
    }

    @Nullable
    public final String getLogoutText() {
        return this.logoutText;
    }

    @Nullable
    public final String getMessengerPageId() {
        return this.properties.getMessengerPageId();
    }

    @NotNull
    public LoginClickListener getNewLoginClickListener() {
        return new LoginClickListener();
    }

    @NotNull
    public final List<String> getPermissions() {
        return this.properties.getPermissions();
    }

    @NotNull
    public final LoginButtonProperties getProperties() {
        return this.properties;
    }

    public final boolean getResetMessengerState() {
        return this.properties.getResetMessengerState();
    }

    public final boolean getShouldSkipAccountDeduplication() {
        return this.properties.getShouldSkipAccountDeduplication();
    }

    public final long getToolTipDisplayTime() {
        return this.toolTipDisplayTime;
    }

    @NotNull
    public final ToolTipMode getToolTipMode() {
        return this.toolTipMode;
    }

    @NotNull
    public final ToolTipPopup.Style getToolTipStyle() {
        return this.toolTipStyle;
    }

    public final void onAttachedToWindow() {
        if (!CrashShieldHandler.isObjectCrashing(this)) {
            try {
                super.onAttachedToWindow();
                if (getContext() instanceof OooO00o) {
                    Context context = getContext();
                    C8255OooO0o0.OooOO0O(context, "null cannot be cast to non-null type androidx.activity.result.ActivityResultRegistryOwner");
                    this.androidXLoginCaller = ((OooO00o) context).getActivityResultRegistry().OooO00o("facebook-login", ((LoginManager) this.loginManagerLazy.getValue()).createLogInActivityResultContract(this.callbackManager, this.loggerID), new C3962HISPj7KHQ7(0));
                }
                AccessTokenTracker accessTokenTracker2 = this.accessTokenTracker;
                if (accessTokenTracker2 != null && accessTokenTracker2.isTracking()) {
                    accessTokenTracker2.startTracking();
                    OooO0o();
                }
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, this);
            }
        }
    }

    public final void onDetachedFromWindow() {
        if (!CrashShieldHandler.isObjectCrashing(this)) {
            try {
                super.onDetachedFromWindow();
                DxDJysLV5r dxDJysLV5r = this.androidXLoginCaller;
                if (dxDJysLV5r != null) {
                    dxDJysLV5r.eyd3OXAZgV();
                }
                AccessTokenTracker accessTokenTracker2 = this.accessTokenTracker;
                if (accessTokenTracker2 != null) {
                    accessTokenTracker2.stopTracking();
                }
                dismissToolTip();
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, this);
            }
        }
    }

    public final void onDraw(Canvas canvas) {
        if (!CrashShieldHandler.isObjectCrashing(this)) {
            try {
                C8255OooO0o0.OooOOO0(canvas, "canvas");
                super.onDraw(canvas);
                if (!this.toolTipChecked && !isInEditMode()) {
                    this.toolTipChecked = true;
                    OyIbF7L6XB();
                }
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, this);
            }
        }
    }

    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (!CrashShieldHandler.isObjectCrashing(this)) {
            try {
                super.onLayout(z, i, i2, i3, i4);
                OooO0o();
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, this);
            }
        }
    }

    public final void onMeasure(int i, int i2) {
        int compoundPaddingTop;
        Resources resources;
        int i3;
        if (!CrashShieldHandler.isObjectCrashing(this)) {
            try {
                Paint.FontMetrics fontMetrics = getPaint().getFontMetrics();
                compoundPaddingTop = getCompoundPaddingTop() + ((int) Math.ceil((double) (Math.abs(fontMetrics.top) + Math.abs(fontMetrics.bottom)))) + getCompoundPaddingBottom();
                resources = getResources();
                i3 = 0;
                if (!CrashShieldHandler.isObjectCrashing(this)) {
                    Resources resources2 = getResources();
                    String str = this.loginText;
                    if (str == null) {
                        str = resources2.getString(R.string.com_facebook_loginview_log_in_button_continue);
                        int OooO0O0 = OooO0O0(str);
                        if (View.resolveSize(OooO0O0, i) < OooO0O0) {
                            str = resources2.getString(R.string.com_facebook_loginview_log_in_button);
                        }
                    }
                    i3 = OooO0O0(str);
                }
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, this);
                return;
            }
            String str2 = this.logoutText;
            if (str2 == null) {
                str2 = resources.getString(R.string.com_facebook_loginview_log_out_button);
                C8255OooO0o0.OooOO0o(str2, "resources.getString(R.st…loginview_log_out_button)");
            }
            setMeasuredDimension(View.resolveSize(Math.max(i3, OooO0O0(str2)), i), compoundPaddingTop);
        }
    }

    public final void onVisibilityChanged(View view, int i) {
        if (!CrashShieldHandler.isObjectCrashing(this)) {
            try {
                C8255OooO0o0.OooOOO0(view, "changedView");
                super.onVisibilityChanged(view, i);
                if (i != 0) {
                    dismissToolTip();
                }
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, this);
            }
        }
    }

    public final void registerCallback(@NotNull CallbackManager callbackManager2, @NotNull FacebookCallback<LoginResult> facebookCallback) {
        C8255OooO0o0.OooOOO0(callbackManager2, "callbackManager");
        C8255OooO0o0.OooOOO0(facebookCallback, "callback");
        ((LoginManager) this.loginManagerLazy.getValue()).registerCallback(callbackManager2, facebookCallback);
        CallbackManager callbackManager3 = this.callbackManager;
        if (callbackManager3 == null) {
            this.callbackManager = callbackManager2;
        } else if (callbackManager3 != callbackManager2) {
            Log.w(TAG, "You're registering a callback on the one Facebook login button with two different callback managers. It's almost wrong and may cause unexpected results. Only the first callback manager will be used for handling activity result with androidx.");
        }
    }

    public final void setAuthType(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "value");
        this.properties.setAuthType(str);
    }

    public final void setDefaultAudience(@NotNull DefaultAudience defaultAudience) {
        C8255OooO0o0.OooOOO0(defaultAudience, "value");
        this.properties.setDefaultAudience(defaultAudience);
    }

    public final void setLoginBehavior(@NotNull LoginBehavior loginBehavior) {
        C8255OooO0o0.OooOOO0(loginBehavior, "value");
        this.properties.setLoginBehavior(loginBehavior);
    }

    public final void setLoginManagerLazy(@NotNull C8218SJowARcXwM sJowARcXwM) {
        C8255OooO0o0.OooOOO0(sJowARcXwM, "<set-?>");
        this.loginManagerLazy = sJowARcXwM;
    }

    public final void setLoginTargetApp(@NotNull LoginTargetApp loginTargetApp) {
        C8255OooO0o0.OooOOO0(loginTargetApp, "value");
        this.properties.setLoginTargetApp(loginTargetApp);
    }

    public final void setLoginText(@Nullable String str) {
        this.loginText = str;
        OooO0o();
    }

    public final void setLogoutText(@Nullable String str) {
        this.logoutText = str;
        OooO0o();
    }

    public final void setMessengerPageId(@Nullable String str) {
        this.properties.setMessengerPageId(str);
    }

    public final void setPermissions(@NotNull String... strArr) {
        C8255OooO0o0.OooOOO0(strArr, "permissions");
        LoginButtonProperties loginButtonProperties = this.properties;
        Object[] copyOf = Arrays.copyOf(strArr, strArr.length);
        C8255OooO0o0.OooOOO0(copyOf, "elements");
        loginButtonProperties.setPermissions(C8179OooO0oO.o00o0O(copyOf));
    }

    @C8197BsUTWEAMAI
    public final void setPublishPermissions(@NotNull List<String> list) {
        C8255OooO0o0.OooOOO0(list, "permissions");
        this.properties.setPermissions(list);
    }

    @C8197BsUTWEAMAI
    public final void setReadPermissions(@NotNull List<String> list) {
        C8255OooO0o0.OooOOO0(list, "permissions");
        this.properties.setPermissions(list);
    }

    public final void setResetMessengerState(boolean z) {
        this.properties.setResetMessengerState(z);
    }

    public final void setToolTipDisplayTime(long j) {
        this.toolTipDisplayTime = j;
    }

    public final void setToolTipMode(@NotNull ToolTipMode toolTipMode2) {
        C8255OooO0o0.OooOOO0(toolTipMode2, "<set-?>");
        this.toolTipMode = toolTipMode2;
    }

    public final void setToolTipStyle(@NotNull ToolTipPopup.Style style) {
        C8255OooO0o0.OooOOO0(style, "<set-?>");
        this.toolTipStyle = style;
    }

    public final void unregisterCallback(@NotNull CallbackManager callbackManager2) {
        C8255OooO0o0.OooOOO0(callbackManager2, "callbackManager");
        ((LoginManager) this.loginManagerLazy.getValue()).unregisterCallback(callbackManager2);
    }

    @C8197BsUTWEAMAI
    public final void setPublishPermissions(@NotNull String... strArr) {
        C8255OooO0o0.OooOOO0(strArr, "permissions");
        LoginButtonProperties loginButtonProperties = this.properties;
        Object[] copyOf = Arrays.copyOf(strArr, strArr.length);
        C8255OooO0o0.OooOOO0(copyOf, "elements");
        loginButtonProperties.setPermissions(C8179OooO0oO.o00o0O(copyOf));
    }

    @C8197BsUTWEAMAI
    public final void setReadPermissions(@NotNull String... strArr) {
        C8255OooO0o0.OooOOO0(strArr, "permissions");
        LoginButtonProperties loginButtonProperties = this.properties;
        Object[] copyOf = Arrays.copyOf(strArr, strArr.length);
        C8255OooO0o0.OooOOO0(copyOf, "elements");
        loginButtonProperties.setPermissions(C8179OooO0oO.o00o0O(copyOf));
    }

    public final void setPermissions(@NotNull List<String> list) {
        C8255OooO0o0.OooOOO0(list, "value");
        this.properties.setPermissions(list);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public LoginButton(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 0);
        C8255OooO0o0.OooOOO0(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public LoginButton(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0);
        C8255OooO0o0.OooOOO0(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public LoginButton(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
        C8255OooO0o0.OooOOO0(context, "context");
    }
}
