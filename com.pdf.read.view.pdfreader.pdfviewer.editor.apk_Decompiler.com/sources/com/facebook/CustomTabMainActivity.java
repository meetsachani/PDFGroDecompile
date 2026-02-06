package com.facebook;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Bundle;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.facebook.internal.CustomTab;
import com.facebook.internal.InstagramCustomTab;
import com.facebook.internal.NativeProtocol;
import com.facebook.internal.Utility;
import com.facebook.login.LoginTargetApp;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class CustomTabMainActivity extends Activity {
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    @NotNull
    public static final String EXTRA_ACTION = "CustomTabMainActivity.extra_action";
    @NotNull
    public static final String EXTRA_CHROME_PACKAGE = "CustomTabMainActivity.extra_chromePackage";
    @NotNull
    public static final String EXTRA_PARAMS = "CustomTabMainActivity.extra_params";
    @NotNull
    public static final String EXTRA_TARGET_APP = "CustomTabMainActivity.extra_targetApp";
    @NotNull
    public static final String EXTRA_URL = "CustomTabMainActivity.extra_url";
    @NotNull
    public static final String NO_ACTIVITY_EXCEPTION = "CustomTabMainActivity.no_activity_exception";
    @NotNull
    public static final String REFRESH_ACTION = "CustomTabMainActivity.action_refresh";
    @Nullable
    private BroadcastReceiver redirectReceiver;
    private boolean shouldCloseCustomTab = true;

    public static final class Companion {
        public Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
        }

        public static final Bundle access$parseResponseUri(Companion companion, String str) {
            companion.getClass();
            Uri parse = Uri.parse(str);
            Bundle parseUrlQueryString = Utility.parseUrlQueryString(parse.getQuery());
            parseUrlQueryString.putAll(Utility.parseUrlQueryString(parse.getFragment()));
            return parseUrlQueryString;
        }
    }

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LoginTargetApp.values().length];
            try {
                iArr[LoginTargetApp.INSTAGRAM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final void HISPj7KHQ7(int i, Intent intent) {
        BroadcastReceiver broadcastReceiver = this.redirectReceiver;
        if (broadcastReceiver != null) {
            LocalBroadcastManager.getInstance(this).unregisterReceiver(broadcastReceiver);
        }
        if (intent != null) {
            String stringExtra = intent.getStringExtra(EXTRA_URL);
            Bundle access$parseResponseUri = stringExtra != null ? Companion.access$parseResponseUri(Companion, stringExtra) : new Bundle();
            Intent intent2 = getIntent();
            C8255OooO0o0.OooOO0o(intent2, SDKConstants.PARAM_INTENT);
            Intent createProtocolResultIntent = NativeProtocol.createProtocolResultIntent(intent2, access$parseResponseUri, (FacebookException) null);
            if (createProtocolResultIntent != null) {
                intent = createProtocolResultIntent;
            }
            setResult(i, intent);
        } else {
            Intent intent3 = getIntent();
            C8255OooO0o0.OooOO0o(intent3, SDKConstants.PARAM_INTENT);
            setResult(i, NativeProtocol.createProtocolResultIntent(intent3, (Bundle) null, (FacebookException) null));
        }
        finish();
    }

    public final void onCreate(Bundle bundle) {
        String stringExtra;
        super.onCreate(bundle);
        String str = CustomTabActivity.CUSTOM_TAB_REDIRECT_ACTION;
        if (C8255OooO0o0.OooO0o(str, getIntent().getAction())) {
            setResult(0);
            finish();
        } else if (bundle == null && (stringExtra = getIntent().getStringExtra(EXTRA_ACTION)) != null) {
            Bundle bundleExtra = getIntent().getBundleExtra(EXTRA_PARAMS);
            boolean openCustomTab = (WhenMappings.$EnumSwitchMapping$0[LoginTargetApp.Companion.fromString(getIntent().getStringExtra(EXTRA_TARGET_APP)).ordinal()] == 1 ? new InstagramCustomTab(stringExtra, bundleExtra) : new CustomTab(stringExtra, bundleExtra)).openCustomTab(this, getIntent().getStringExtra(EXTRA_CHROME_PACKAGE));
            this.shouldCloseCustomTab = false;
            if (!openCustomTab) {
                setResult(0, getIntent().putExtra(NO_ACTIVITY_EXCEPTION, true));
                finish();
                return;
            }
            CustomTabMainActivity$onCreate$redirectReceiver$1 customTabMainActivity$onCreate$redirectReceiver$1 = new CustomTabMainActivity$onCreate$redirectReceiver$1(this);
            this.redirectReceiver = customTabMainActivity$onCreate$redirectReceiver$1;
            LocalBroadcastManager.getInstance(this).registerReceiver(customTabMainActivity$onCreate$redirectReceiver$1, new IntentFilter(str));
        }
    }

    public final void onNewIntent(Intent intent) {
        C8255OooO0o0.OooOOO0(intent, SDKConstants.PARAM_INTENT);
        super.onNewIntent(intent);
        if (C8255OooO0o0.OooO0o(REFRESH_ACTION, intent.getAction())) {
            LocalBroadcastManager.getInstance(this).sendBroadcast(new Intent(CustomTabActivity.DESTROY_ACTION));
            HISPj7KHQ7(-1, intent);
        } else if (C8255OooO0o0.OooO0o(CustomTabActivity.CUSTOM_TAB_REDIRECT_ACTION, intent.getAction())) {
            HISPj7KHQ7(-1, intent);
        }
    }

    public final void onResume() {
        super.onResume();
        if (this.shouldCloseCustomTab) {
            HISPj7KHQ7(0, (Intent) null);
        }
        this.shouldCloseCustomTab = true;
    }
}
