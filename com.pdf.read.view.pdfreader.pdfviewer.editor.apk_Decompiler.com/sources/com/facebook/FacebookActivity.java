package com.facebook;

import android.content.res.Configuration;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.internal.instrument.crashshield.CrashShieldHandler;
import com.facebook.internal.logging.dumpsys.EndToEndDumper;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class FacebookActivity extends FragmentActivity {
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    @NotNull
    private static final String FRAGMENT_TAG = "SingleFragment";
    @NotNull
    public static final String PASS_THROUGH_CANCEL_ACTION = "PassThrough";
    private static final String TAG = FacebookActivity.class.getName();
    @Nullable
    private Fragment currentFragment;

    public static final class Companion {
        public Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
        }
    }

    public void dump(@NotNull String str, @Nullable FileDescriptor fileDescriptor, @NotNull PrintWriter printWriter, @Nullable String[] strArr) {
        if (!CrashShieldHandler.isObjectCrashing(this)) {
            try {
                C8255OooO0o0.OooOOO0(str, "prefix");
                C8255OooO0o0.OooOOO0(printWriter, "writer");
                EndToEndDumper instance = EndToEndDumper.Companion.getInstance();
                if (instance == null || !instance.maybeDump(str, printWriter, strArr)) {
                    super.dump(str, fileDescriptor, printWriter, strArr);
                }
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, this);
            }
        }
    }

    @Nullable
    public final Fragment getCurrentFragment() {
        return this.currentFragment;
    }

    public void onConfigurationChanged(@NotNull Configuration configuration) {
        C8255OooO0o0.OooOOO0(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        Fragment fragment = this.currentFragment;
        if (fragment != null) {
            fragment.onConfigurationChanged(configuration);
        }
    }

    /* JADX WARNING: type inference failed for: r6v9, types: [com.facebook.internal.FacebookDialogFragment, androidx.fragment.app.cWbN6pumKk, androidx.fragment.app.Fragment] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onCreate(@org.jetbrains.annotations.Nullable android.os.Bundle r6) {
        /*
            r5 = this;
            super.onCreate(r6)
            android.content.Intent r6 = r5.getIntent()
            boolean r0 = com.facebook.FacebookSdk.isInitialized()
            if (r0 != 0) goto L_0x0020
            java.lang.String r0 = TAG
            java.lang.String r1 = "Facebook SDK not initialized. Make sure you call sdkInitialize inside your Application's onCreate method."
            com.facebook.internal.Utility.logd((java.lang.String) r0, (java.lang.String) r1)
            android.content.Context r0 = r5.getApplicationContext()
            java.lang.String r1 = "applicationContext"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r1)
            com.facebook.FacebookSdk.sdkInitialize(r0)
        L_0x0020:
            int r0 = com.facebook.common.R.layout.com_facebook_activity_layout
            r5.setContentView((int) r0)
            java.lang.String r6 = r6.getAction()
            java.lang.String r0 = "PassThrough"
            boolean r6 = r0.equals(r6)
            r0 = 0
            if (r6 == 0) goto L_0x0058
            android.content.Intent r6 = r5.getIntent()
            java.lang.String r1 = "requestIntent"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r6, r1)
            android.os.Bundle r6 = com.facebook.internal.NativeProtocol.getMethodArgumentsFromIntent(r6)
            com.facebook.FacebookException r6 = com.facebook.internal.NativeProtocol.getExceptionFromErrorData(r6)
            android.content.Intent r1 = r5.getIntent()
            java.lang.String r2 = "intent"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r2)
            r2 = 0
            android.content.Intent r6 = com.facebook.internal.NativeProtocol.createProtocolResultIntent(r1, r2, r6)
            r5.setResult(r0, r6)
            r5.finish()
            return
        L_0x0058:
            android.content.Intent r6 = r5.getIntent()
            androidx.fragment.app.OooOO0O r1 = r5.getSupportFragmentManager()
            java.lang.String r2 = "supportFragmentManager"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r2)
            java.lang.String r2 = "SingleFragment"
            androidx.fragment.app.Fragment r3 = r1.Oooo00O(r2)
            if (r3 != 0) goto L_0x009d
            java.lang.String r6 = r6.getAction()
            java.lang.String r3 = "FacebookDialogFragment"
            boolean r6 = r3.equals(r6)
            r3 = 1
            if (r6 == 0) goto L_0x0087
            com.facebook.internal.FacebookDialogFragment r6 = new com.facebook.internal.FacebookDialogFragment
            r6.<init>()
            r6.setRetainInstance(r3)
            r6.show((androidx.fragment.app.OooOO0O) r1, (java.lang.String) r2)
        L_0x0085:
            r3 = r6
            goto L_0x009d
        L_0x0087:
            com.facebook.login.LoginFragment r6 = new com.facebook.login.LoginFragment
            r6.<init>()
            r6.setRetainInstance(r3)
            androidx.fragment.app.HISPj7KHQ7 r4 = new androidx.fragment.app.HISPj7KHQ7
            r4.<init>((androidx.fragment.app.OooOO0O) r1)
            int r1 = com.facebook.common.R.id.com_facebook_fragment_container
            r4.eyd3OXAZgV(r1, r6, r2, r3)
            r4.R7N8DF4OVS(r0)
            goto L_0x0085
        L_0x009d:
            r5.currentFragment = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.FacebookActivity.onCreate(android.os.Bundle):void");
    }
}
