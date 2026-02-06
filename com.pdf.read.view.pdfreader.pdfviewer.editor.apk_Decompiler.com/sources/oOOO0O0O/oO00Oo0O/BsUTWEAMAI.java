package oOOO0O0O.oO00oO0O;

import android.webkit.WebView;
import com.iab.omid.library.vungle.Omid;
import com.iab.omid.library.vungle.adsession.AdSession;
import com.iab.omid.library.vungle.adsession.AdSessionConfiguration;
import com.iab.omid.library.vungle.adsession.AdSessionContext;
import com.iab.omid.library.vungle.adsession.CreativeType;
import com.iab.omid.library.vungle.adsession.ImpressionType;
import com.iab.omid.library.vungle.adsession.Owner;
import com.iab.omid.library.vungle.adsession.Partner;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.oO0OOOo0.OooOO0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class BsUTWEAMAI implements R7N8DF4OVS {
    @NotNull
    public static final C7507eyd3OXAZgV Companion = new C7507eyd3OXAZgV((C8263OyIbF7L6XB) null);
    /* access modifiers changed from: private */
    public static final long DESTROY_DELAY_MS = TimeUnit.SECONDS.toMillis(1);
    @Nullable
    private AdSession adSession;
    private final boolean enabled;
    private boolean started;

    public /* synthetic */ BsUTWEAMAI(boolean z, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(z);
    }

    public void onPageFinished(@NotNull WebView webView) {
        C8255OooO0o0.OooOOO0(webView, "webView");
        if (this.started && this.adSession == null) {
            CreativeType creativeType = CreativeType.DEFINED_BY_JAVASCRIPT;
            ImpressionType impressionType = ImpressionType.DEFINED_BY_JAVASCRIPT;
            Owner owner = Owner.JAVASCRIPT;
            AdSession createAdSession = AdSession.createAdSession(AdSessionConfiguration.createAdSessionConfiguration(creativeType, impressionType, owner, owner, false), AdSessionContext.createHtmlAdSessionContext(Partner.createPartner(OooOO0O.OMSDK_PARTNER_NAME, OooOO0O.VERSION_NAME), webView, (String) null, (String) null));
            this.adSession = createAdSession;
            if (createAdSession != null) {
                createAdSession.registerAdView(webView);
            }
            AdSession adSession2 = this.adSession;
            if (adSession2 != null) {
                adSession2.start();
            }
        }
    }

    public final void start() {
        if (this.enabled && Omid.isActive()) {
            this.started = true;
        }
    }

    public final long stop() {
        long j;
        AdSession adSession2;
        if (!this.started || (adSession2 = this.adSession) == null) {
            j = 0;
        } else {
            if (adSession2 != null) {
                adSession2.finish();
            }
            j = DESTROY_DELAY_MS;
        }
        this.started = false;
        this.adSession = null;
        return j;
    }

    private BsUTWEAMAI(boolean z) {
        this.enabled = z;
    }
}
