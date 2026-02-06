package oOOO0O0O.o0oooOoO;

import android.content.Intent;
import android.os.Bundle;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.HomeActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.SplashActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.features.redirection.RedirectionUtilsKt;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;

public final /* synthetic */ class Oooo0 implements Function0 {
    public final /* synthetic */ SplashActivity o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ Oooo0(SplashActivity splashActivity, int i) {
        this.o0000OO0 = i;
        this.o0000OO = splashActivity;
    }

    public final Object invoke() {
        SplashActivity splashActivity = this.o0000OO;
        switch (this.o0000OO0) {
            case 0:
                int i = SplashActivity.o0000OOO;
                splashActivity.OooOOO();
                return Unit.INSTANCE;
            case 1:
                return SplashActivity.OooO0o(splashActivity);
            case 2:
                int i2 = SplashActivity.o0000OOO;
                SplashActivity splashActivity2 = this.o0000OO;
                Bundle extras = splashActivity2.getIntent().getExtras();
                if (extras == null) {
                    SplashActivity.OooO0oO(splashActivity2);
                } else if (extras.containsKey(C3607eyd3OXAZgV.OooOo0o(R.string.key_internal_redirection, splashActivity2))) {
                    try {
                        String string = extras.getString(splashActivity2.getResources().getString(R.string.key_is_from));
                        String string2 = extras.getString(splashActivity2.getResources().getString(R.string.key_internal_redirection));
                        String string3 = extras.getString(splashActivity2.getResources().getString(R.string.key_internal_external_value));
                        if (C8337OooOOo0.o00Oo0(string, splashActivity2.getResources().getString(R.string.key_open_from_sticky_notification), false)) {
                            Bundle bundle = new Bundle(0);
                            bundle.putString(C3607eyd3OXAZgV.OooOo0o(R.string.event_name_tag, splashActivity2), string3);
                            Unit unit = Unit.INSTANCE;
                            HISPj7KHQ7.OooO0o0(splashActivity2, R.string.event_key_sticky_notification_click, bundle);
                        } else if (!C8255OooO0o0.OooO0o(string, splashActivity2.getResources().getString(R.string.key_open_from_application)) && !C8255OooO0o0.OooO0o(string, splashActivity2.getResources().getString(R.string.key_open_from_deeplink))) {
                            Bundle bundle2 = new Bundle(0);
                            bundle2.putString(C3607eyd3OXAZgV.OooOo0o(R.string.event_name_tag, splashActivity2), string3);
                            Unit unit2 = Unit.INSTANCE;
                            HISPj7KHQ7.OooO0o0(splashActivity2, R.string.event_key_notification_click, bundle2);
                        }
                        if (C3595DxDJysLV5r.OooOOO0(string3)) {
                            splashActivity2.loadAutoInterstitialAds();
                            Intent intent = new Intent(splashActivity2, HomeActivity.class);
                            String valueOf = String.valueOf(string);
                            String valueOf2 = String.valueOf(string2);
                            String valueOf3 = String.valueOf(string3);
                            String string4 = extras.getString(splashActivity2.getResources().getString(R.string.key_id), "");
                            C8255OooO0o0.OooOO0o(string4, "getString(...)");
                            RedirectionUtilsKt.modifyRedirectionIntent(intent, splashActivity2, valueOf, valueOf2, valueOf3, string4);
                            Unit unit3 = Unit.INSTANCE;
                            splashActivity2.startActivity(intent, (Bundle) null);
                            splashActivity2.finish();
                        } else {
                            SplashActivity.OooO0oO(splashActivity2);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        SplashActivity.OooO0oO(splashActivity2);
                    }
                } else {
                    SplashActivity.OooO0oO(splashActivity2);
                }
                return Unit.INSTANCE;
            default:
                int i3 = SplashActivity.o0000OOO;
                splashActivity.OooOOO();
                return Unit.INSTANCE;
        }
    }
}
