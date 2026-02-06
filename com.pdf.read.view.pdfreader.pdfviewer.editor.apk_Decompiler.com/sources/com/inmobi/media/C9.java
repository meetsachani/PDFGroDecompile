package com.inmobi.media;

import com.iab.omid.library.inmobi.adsession.AdSessionContext;
import com.iab.omid.library.inmobi.adsession.ImpressionType;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public abstract class C9 {
    public static C6104z9 a(String str, Ya ya, boolean z, String str2, byte b2, String str3) {
        AdSessionContext adSessionContext;
        C8255OooO0o0.OooOOO0(str, "creativeType");
        if (ya != null) {
            H9 h9 = G9.a;
            h9.getClass();
            adSessionContext = AdSessionContext.createHtmlAdSessionContext(h9.f4358b, ya, str2, str3);
            C8255OooO0o0.OooOO0o(adSessionContext, "createHtmlAdSessionContext(...)");
        } else {
            adSessionContext = null;
        }
        ImpressionType impressionType = b2 == 1 ? ImpressionType.DEFINED_BY_JAVASCRIPT : b2 == 2 ? ImpressionType.UNSPECIFIED : b2 == 3 ? ImpressionType.LOADED : b2 == 4 ? ImpressionType.BEGIN_TO_RENDER : b2 == 5 ? ImpressionType.ONE_PIXEL : b2 == 6 ? ImpressionType.VIEWABLE : b2 == 7 ? ImpressionType.AUDIBLE : b2 == 0 ? ImpressionType.OTHER : ImpressionType.OTHER;
        int hashCode = str.hashCode();
        if (hashCode == -284840886) {
            boolean equals = str.equals("unknown");
            return null;
        } else if (hashCode != 93166550) {
            if (hashCode != 112202875) {
                if (hashCode == 1425678798 && str.equals("nonvideo")) {
                    return new C6104z9("html_display_ad", impressionType, adSessionContext, false);
                }
                return null;
            } else if (!str.equals("video")) {
                return null;
            } else {
                return new C6104z9("html_video_ad", impressionType, adSessionContext, z);
            }
        } else if (!str.equals(MimeTypes.BASE_TYPE_AUDIO)) {
            return null;
        } else {
            return new C6104z9("html_audio_ad", impressionType, adSessionContext, z);
        }
    }
}
