package oOOO0O0O.oO000oOo;

import android.app.Activity;
import android.os.Bundle;
import com.google.android.ump.ConsentForm;
import com.google.android.ump.FormError;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.SplashActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o0o00OOO.C4784OyIbF7L6XB;

/* renamed from: oOOO0O0O.oO000oOo.Wja3o2vx62  reason: case insensitive filesystem */
public final /* synthetic */ class C7247Wja3o2vx62 implements ConsentForm.OnConsentFormDismissedListener {
    public final /* synthetic */ Activity HISPj7KHQ7;
    public final /* synthetic */ C4784OyIbF7L6XB Wja3o2vx62;

    public /* synthetic */ C7247Wja3o2vx62(Activity activity, C4784OyIbF7L6XB oyIbF7L6XB) {
        this.HISPj7KHQ7 = activity;
        this.Wja3o2vx62 = oyIbF7L6XB;
    }

    public final void onConsentFormDismissed(FormError formError) {
        if (formError != null) {
            HISPj7KHQ7.OooO0o((Bundle) null, this.HISPj7KHQ7.getResources().getString(R.string.event_key_consent_gather_fail_load_i_true));
        }
        C4784OyIbF7L6XB oyIbF7L6XB = this.Wja3o2vx62;
        SplashActivity.OooO0o0((SplashActivity) oyIbF7L6XB.o0000OO, (Function1) oyIbF7L6XB.o0000OOO, formError);
    }
}
