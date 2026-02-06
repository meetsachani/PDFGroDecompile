package oOOO0O0O.o0oooOoO;

import android.telephony.TelephonyManager;
import com.google.android.ump.ConsentForm;
import com.google.android.ump.FormError;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.SettingActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.extantion.HISPj7KHQ7;
import java.util.Locale;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final /* synthetic */ class Oooo000 implements ConsentForm.OnConsentFormDismissedListener {
    public final /* synthetic */ SettingActivity HISPj7KHQ7;

    public /* synthetic */ Oooo000(SettingActivity settingActivity) {
        this.HISPj7KHQ7 = settingActivity;
    }

    public final void onConsentFormDismissed(FormError formError) {
        int i = SettingActivity.o0000OOO;
        SettingActivity settingActivity = this.HISPj7KHQ7;
        Object systemService = settingActivity.getSystemService("phone");
        C8255OooO0o0.OooOO0O(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
        String networkCountryIso = ((TelephonyManager) systemService).getNetworkCountryIso();
        C8255OooO0o0.OooOO0(networkCountryIso);
        String lowerCase = networkCountryIso.toLowerCase(Locale.ROOT);
        C8255OooO0o0.OooOO0o(lowerCase, "toLowerCase(...)");
        if (!HISPj7KHQ7.DxDJysLV5r(settingActivity, lowerCase)) {
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helpers.HISPj7KHQ7.OooO0Oo(settingActivity, C3607eyd3OXAZgV.OooOo0o(R.string.consent_not_available_region, settingActivity));
        }
    }
}
