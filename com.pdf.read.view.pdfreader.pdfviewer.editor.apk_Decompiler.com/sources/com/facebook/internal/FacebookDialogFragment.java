package com.facebook.internal;

import android.app.Dialog;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Message;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.cWbN6pumKk;
import com.facebook.FacebookException;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class FacebookDialogFragment extends cWbN6pumKk {
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    @NotNull
    public static final String TAG = "FacebookDialogFragment";
    @Nullable
    private Dialog innerDialog;

    public static final class Companion {
        public Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
        }
    }

    @Nullable
    public final Dialog getInnerDialog() {
        return this.innerDialog;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v3, resolved type: android.os.Bundle} */
    /* JADX WARNING: type inference failed for: r5v0 */
    /* JADX WARNING: type inference failed for: r5v6 */
    /* JADX WARNING: type inference failed for: r5v7 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void initDialog$facebook_common_release() {
        /*
            r6 = this;
            android.app.Dialog r0 = r6.innerDialog
            if (r0 == 0) goto L_0x0005
            return
        L_0x0005:
            androidx.fragment.app.FragmentActivity r0 = r6.getActivity()
            if (r0 != 0) goto L_0x000c
            return
        L_0x000c:
            android.content.Intent r1 = r0.getIntent()
            java.lang.String r2 = "intent"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r2)
            android.os.Bundle r1 = com.facebook.internal.NativeProtocol.getMethodArgumentsFromIntent(r1)
            r2 = 0
            if (r1 == 0) goto L_0x0022
            java.lang.String r3 = "is_fallback"
            boolean r2 = r1.getBoolean(r3, r2)
        L_0x0022:
            java.lang.String r3 = "null cannot be cast to non-null type kotlin.String"
            java.lang.String r4 = "FacebookDialogFragment"
            r5 = 0
            if (r2 != 0) goto L_0x0061
            if (r1 == 0) goto L_0x0032
            java.lang.String r2 = "action"
            java.lang.String r2 = r1.getString(r2)
            goto L_0x0033
        L_0x0032:
            r2 = r5
        L_0x0033:
            if (r1 == 0) goto L_0x003b
            java.lang.String r5 = "params"
            android.os.Bundle r5 = r1.getBundle(r5)
        L_0x003b:
            boolean r1 = com.facebook.internal.Utility.isNullOrEmpty((java.lang.String) r2)
            if (r1 == 0) goto L_0x004a
            java.lang.String r1 = "Cannot start a WebDialog with an empty/missing 'actionName'"
            com.facebook.internal.Utility.logd((java.lang.String) r4, (java.lang.String) r1)
            r0.finish()
            return
        L_0x004a:
            com.facebook.internal.WebDialog$Builder r1 = new com.facebook.internal.WebDialog$Builder
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r2, r3)
            r1.<init>(r0, r2, r5)
            com.facebook.internal.R7N8DF4OVS r0 = new com.facebook.internal.R7N8DF4OVS
            r2 = 0
            r0.<init>(r6, r2)
            com.facebook.internal.WebDialog$Builder r0 = r1.setOnCompleteListener(r0)
            com.facebook.internal.WebDialog r0 = r0.build()
            goto L_0x009d
        L_0x0061:
            if (r1 == 0) goto L_0x0069
            java.lang.String r2 = "url"
            java.lang.String r5 = r1.getString(r2)
        L_0x0069:
            boolean r1 = com.facebook.internal.Utility.isNullOrEmpty((java.lang.String) r5)
            if (r1 == 0) goto L_0x0078
            java.lang.String r1 = "Cannot start a fallback WebDialog with an empty/missing 'url'"
            com.facebook.internal.Utility.logd((java.lang.String) r4, (java.lang.String) r1)
            r0.finish()
            return
        L_0x0078:
            java.lang.String r1 = com.facebook.FacebookSdk.getApplicationId()
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            r2 = 1
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r1, r2)
            java.lang.String r2 = "fb%s://bridge/"
            java.lang.String r1 = java.lang.String.format(r2, r1)
            com.facebook.internal.FacebookWebFallbackDialog$Companion r2 = com.facebook.internal.FacebookWebFallbackDialog.Companion
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r5, r3)
            com.facebook.internal.FacebookWebFallbackDialog r0 = r2.newInstance(r0, r5, r1)
            com.facebook.internal.R7N8DF4OVS r1 = new com.facebook.internal.R7N8DF4OVS
            r2 = 1
            r1.<init>(r6, r2)
            r0.setOnCompleteListener(r1)
        L_0x009d:
            r6.innerDialog = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.internal.FacebookDialogFragment.initDialog$facebook_common_release():void");
    }

    public void onConfigurationChanged(@NotNull Configuration configuration) {
        C8255OooO0o0.OooOOO0(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        if ((this.innerDialog instanceof WebDialog) && isResumed()) {
            Dialog dialog = this.innerDialog;
            C8255OooO0o0.OooOO0O(dialog, "null cannot be cast to non-null type com.facebook.internal.WebDialog");
            ((WebDialog) dialog).resize();
        }
    }

    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        initDialog$facebook_common_release();
    }

    @NotNull
    public Dialog onCreateDialog(@Nullable Bundle bundle) {
        Dialog dialog = this.innerDialog;
        if (dialog != null) {
            return dialog;
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            Intent intent = activity.getIntent();
            C8255OooO0o0.OooOO0o(intent, "fragmentActivity.intent");
            activity.setResult(-1, NativeProtocol.createProtocolResultIntent(intent, (Bundle) null, (FacebookException) null));
            activity.finish();
        }
        setShowsDialog(false);
        return super.onCreateDialog(bundle);
    }

    public void onDestroyView() {
        Dialog dialog = getDialog();
        if (dialog != null && getRetainInstance()) {
            dialog.setDismissMessage((Message) null);
        }
        super.onDestroyView();
    }

    public void onResume() {
        super.onResume();
        Dialog dialog = this.innerDialog;
        if (dialog instanceof WebDialog) {
            C8255OooO0o0.OooOO0O(dialog, "null cannot be cast to non-null type com.facebook.internal.WebDialog");
            ((WebDialog) dialog).resize();
        }
    }

    public final void setInnerDialog(@Nullable Dialog dialog) {
        this.innerDialog = dialog;
    }
}
