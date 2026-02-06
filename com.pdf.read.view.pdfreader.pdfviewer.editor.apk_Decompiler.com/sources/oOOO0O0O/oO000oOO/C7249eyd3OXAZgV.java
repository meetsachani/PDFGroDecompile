package oOOO0O0O.oO000oOo;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.google.android.ump.ConsentInformation;
import com.google.android.ump.ConsentRequestParameters;
import com.google.android.ump.FormError;
import com.google.android.ump.UserMessagingPlatform;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.SplashActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.preferences.PreferenceHolder;
import java.util.Locale;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o00o0000.OyIbF7L6XB;
import oOOO0O0O.o0o00OOO.C4784OyIbF7L6XB;
import oOOO0O0O.o0ooO00O.C6668Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO000oOo.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C7249eyd3OXAZgV {
    public static final C6668Wja3o2vx62 HISPj7KHQ7 = new C6668Wja3o2vx62(22);
    /* access modifiers changed from: private */
    @Nullable
    public static volatile C7249eyd3OXAZgV instance;
    @NotNull
    private final ConsentInformation consentInformation;

    public C7249eyd3OXAZgV(Context context) {
        ConsentInformation consentInformation2 = UserMessagingPlatform.getConsentInformation(context);
        C8255OooO0o0.OooOO0o(consentInformation2, "getConsentInformation(...)");
        this.consentInformation = consentInformation2;
    }

    public final boolean DxDJysLV5r() {
        return this.consentInformation.canRequestAds();
    }

    public final void eyd3OXAZgV(Activity activity, C4784OyIbF7L6XB oyIbF7L6XB) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        boolean OyIbF7L6XB = HISPj7KHQ7.OyIbF7L6XB(activity);
        Function1 function1 = (Function1) oyIbF7L6XB.o0000OOO;
        SplashActivity splashActivity = (SplashActivity) oyIbF7L6XB.o0000OO;
        if (OyIbF7L6XB) {
            PreferenceHolder preferenceHolder = PreferenceHolder.INSTANCE;
            if (!preferenceHolder.isSubscribed(activity)) {
                String lowerCase = preferenceHolder.getCountryCode(activity).toLowerCase(Locale.ROOT);
                C8255OooO0o0.OooOO0o(lowerCase, "toLowerCase(...)");
                if (com.pdf.read.view.pdfreader.pdfviewer.editor.base.extantion.HISPj7KHQ7.DxDJysLV5r(activity, lowerCase)) {
                    String string = activity.getResources().getString(R.string.event_key_consent_gather_);
                    int consentStatus = this.consentInformation.getConsentStatus();
                    HISPj7KHQ7.OooO0o((Bundle) null, string + consentStatus);
                    ConsentRequestParameters build = new ConsentRequestParameters.Builder().build();
                    C8255OooO0o0.OooOO0o(build, "build(...)");
                    this.consentInformation.requestConsentInfoUpdate(activity, build, new OyIbF7L6XB(activity, 21, this, oyIbF7L6XB), new C4784OyIbF7L6XB(15, activity, oyIbF7L6XB));
                    return;
                }
                preferenceHolder.setGdprProcessCompleted(activity, true);
                SplashActivity.OooO0o0(splashActivity, function1, (FormError) null);
                return;
            }
        }
        HISPj7KHQ7.OooO0o((Bundle) null, activity.getResources().getString(R.string.event_key_consent_gather_fail_load_i_false));
        SplashActivity.OooO0o0(splashActivity, function1, (FormError) null);
    }
}
