package com.pdf.read.view.pdfreader.pdfviewer.editor.feature.deeplink;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.grow.common.utilities.ads.AdModuleController;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.SplashActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.features.redirection.RedirectionUtilsKt;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.paywall.activity.PaywallActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helpers.HISPj7KHQ7;
import kotlin.Unit;
import oOOO0O0O.Oooo0.DxDJysLV5r;
import oOOO0O0O.Oooo0O0.OyIbF7L6XB;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0o000OO.C4762BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.Nullable;

public final class DeepLinkActivity extends AppCompatActivity {
    public static final /* synthetic */ int o0000OO = 0;
    @Nullable
    private DxDJysLV5r paywallLauncher;

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setFlags(512, 512);
        getWindow().setBackgroundDrawableResource(17170445);
        AdModuleController.Companion companion = AdModuleController.Companion;
        companion.with().setControlOnPreventOpenAdForSystemDialogAndShare(true);
        this.paywallLauncher = registerForActivityResult(new OyIbF7L6XB(2), new C4762BsUTWEAMAI(this, 25));
        Intent intent = getIntent();
        Uri data = intent != null ? intent.getData() : null;
        if (data == null || !data.isHierarchical()) {
            finishAffinity();
            return;
        }
        boolean booleanQueryParameter = data.getBooleanQueryParameter(getString(R.string.key_internal_redirection), true);
        String queryParameter = data.getQueryParameter(getString(R.string.key_internal_external_value));
        if (C3595DxDJysLV5r.OooOOO0(queryParameter)) {
            companion.with().setControlOnPreventOpenAdForSystemDialogAndShare(true);
            if (C8255OooO0o0.OooO0o(queryParameter, C3607eyd3OXAZgV.OooOo0o(R.string.key_redirect_subscription, this))) {
                companion.with().clearAdsCacheMap();
                HISPj7KHQ7.OooO00o(false);
                int i = com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.auto_interstitial.HISPj7KHQ7.HISPj7KHQ7;
                com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.auto_interstitial.HISPj7KHQ7.OooO0o(false);
                DxDJysLV5r dxDJysLV5r = this.paywallLauncher;
                if (com.pdf.read.view.pdfreader.pdfviewer.editor.base.extantion.HISPj7KHQ7.eyd3OXAZgV(this)) {
                    Intent intent2 = new Intent(this, PaywallActivity.class);
                    if (dxDJysLV5r != null) {
                        dxDJysLV5r.Wja3o2vx62(intent2);
                    } else {
                        startActivity(intent2);
                    }
                }
            } else {
                Intent intent3 = new Intent(this, SplashActivity.class);
                intent3.addFlags(268468224);
                String string = getResources().getString(R.string.key_open_from_deeplink);
                C8255OooO0o0.OooOO0o(string, "getString(...)");
                RedirectionUtilsKt.HISPj7KHQ7(intent3, this, string, String.valueOf(booleanQueryParameter), String.valueOf(queryParameter), 16);
                finishAffinity();
                Unit unit = Unit.INSTANCE;
                startActivity(intent3, (Bundle) null);
            }
        }
    }
}
