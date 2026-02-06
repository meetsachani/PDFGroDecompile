package com.bytedance.sdk.openadsdk.core.PLq;

import android.text.TextUtils;
import android.view.View;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import com.iab.omid.library.bytedance2.adsession.AdEvents;
import com.iab.omid.library.bytedance2.adsession.AdSession;
import com.iab.omid.library.bytedance2.adsession.AdSessionConfiguration;
import com.iab.omid.library.bytedance2.adsession.AdSessionContext;
import com.iab.omid.library.bytedance2.adsession.CreativeType;
import com.iab.omid.library.bytedance2.adsession.ImpressionType;
import com.iab.omid.library.bytedance2.adsession.Owner;
import com.iab.omid.library.bytedance2.adsession.Partner;
import com.iab.omid.library.bytedance2.adsession.VerificationScriptResource;
import com.iab.omid.library.bytedance2.adsession.media.MediaEvents;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class Da {
    @NonNull
    public static bTR Is(@NonNull View view, @NonNull Set<nO> set) {
        AdSession Is = Is(CreativeType.VIDEO, set, Owner.NATIVE);
        return new VH(Is, AdEvents.createAdEvents(Is), view, MediaEvents.createMediaEvents(Is));
    }

    public static bTR Is(WebView webView) {
        Partner Is = eV.Is();
        if (Is != null) {
            AdSession createAdSession = AdSession.createAdSession(AdSessionConfiguration.createAdSessionConfiguration(CreativeType.HTML_DISPLAY, ImpressionType.BEGIN_TO_RENDER, Owner.NATIVE, Owner.NONE, false), AdSessionContext.createHtmlAdSessionContext(Is, webView, "", ""));
            return new bTR(createAdSession, AdEvents.createAdEvents(createAdSession), webView);
        }
        throw new IllegalArgumentException("Parameter 'partner' may not be null.");
    }

    private static AdSession Is(CreativeType creativeType, Set<nO> set, Owner owner) {
        List<VerificationScriptResource> Is = Is(set);
        Is.isEmpty();
        Partner Is2 = eV.Is();
        if (Is2 == null) {
            return null;
        }
        return AdSession.createAdSession(AdSessionConfiguration.createAdSessionConfiguration(creativeType, ImpressionType.BEGIN_TO_RENDER, Owner.NATIVE, owner, false), AdSessionContext.createNativeAdSessionContext(Is2, eV.vDE(), Is, "", ""));
    }

    private static List<VerificationScriptResource> Is(Set<nO> set) {
        ArrayList arrayList = new ArrayList();
        for (nO next : set) {
            try {
                if (!TextUtils.isEmpty(next.Is())) {
                    if (!TextUtils.isEmpty(next.vDE())) {
                        arrayList.add(VerificationScriptResource.createVerificationScriptResourceWithParameters(next.Is(), next.Eq(), next.vDE()));
                    }
                }
                arrayList.add(VerificationScriptResource.createVerificationScriptResourceWithoutParameters(next.Eq()));
            } catch (Throwable unused) {
            }
        }
        return arrayList;
    }
}
