package com.pdf.read.view.pdfreader.pdfviewer.editor.service;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.provider.Settings;
import androidx.annotation.Keep;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.AppScanningActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.model.RCCommonDetailsModel;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.preferences.PreferenceHolder;
import com.pdf.read.view.pdfreader.pdfviewer.editor.enums.PackageActions;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o.eyd3OXAZgV;
import oOOO0O0O.o0o0OoO.C6308Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.OooOO0;
import oOOO0O0O.oOOO0OO0.Wja3o2vx62;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
public final class AppInstallReceiver extends BroadcastReceiver {
    private final void openAppScanningScreen(Context context, String str, PackageActions packageActions) {
        if (HISPj7KHQ7.OyIbF7L6XB(context)) {
            validateConditions(context, str, new C6308Wja3o2vx62(context, 6, packageActions, str));
        }
    }

    /* access modifiers changed from: private */
    public static final Unit openAppScanningScreen$lambda$0(Context context, PackageActions packageActions, String str, boolean z) {
        if (z) {
            Intent intent = new Intent(context, AppScanningActivity.class);
            intent.putExtra("custom_action", packageActions.name());
            intent.putExtra("package_name", str);
            intent.addFlags(268435456);
            intent.addFlags(1073741824);
            context.startActivity(intent);
        }
        return Unit.INSTANCE;
    }

    private final void validateConditions(Context context, String str, Function1<? super Boolean, Unit> function1) {
        RCCommonDetailsModel eyd3OXAZgV;
        if (str == null || OooOO0.o0000Ooo(str) || (eyd3OXAZgV = eyd3OXAZgV.eyd3OXAZgV()) == null || !eyd3OXAZgV.getWantToShowAppScanningScreen() || PreferenceHolder.INSTANCE.isSubscribed(context) || !Settings.canDrawOverlays(context)) {
            function1.invoke(Boolean.FALSE);
        } else {
            function1.invoke(Boolean.TRUE);
        }
    }

    public void onReceive(@Nullable Context context, @NotNull Intent intent) {
        String str;
        C8255OooO0o0.OooOOO0(intent, SDKConstants.PARAM_INTENT);
        Uri data = intent.getData();
        String schemeSpecificPart = data != null ? data.getSchemeSpecificPart() : null;
        boolean booleanExtra = intent.getBooleanExtra("android.intent.extra.REPLACING", false);
        String action = intent.getAction();
        if (action != null) {
            switch (action.hashCode()) {
                case -810471698:
                    str = "android.intent.action.PACKAGE_REPLACED";
                    break;
                case 172491798:
                    str = "android.intent.action.PACKAGE_CHANGED";
                    break;
                case 525384130:
                    if (action.equals("android.intent.action.PACKAGE_REMOVED") && !booleanExtra && context != null && Settings.canDrawOverlays(context) && Wja3o2vx62.OooOoo(context)) {
                        openAppScanningScreen(context, schemeSpecificPart, PackageActions.ACTION_REMOVED);
                        return;
                    }
                    return;
                case 1544582882:
                    if (action.equals("android.intent.action.PACKAGE_ADDED") && !booleanExtra && context != null && Settings.canDrawOverlays(context) && Wja3o2vx62.OooOoo(context)) {
                        openAppScanningScreen(context, schemeSpecificPart, PackageActions.ACTION_ADDED);
                        return;
                    }
                    return;
                default:
                    return;
            }
            action.equals(str);
        }
    }
}
