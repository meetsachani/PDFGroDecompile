package com.itextpdf.text.html.simpleparser;

import com.facebook.AuthenticationTokenClaims;
import com.facebook.appevents.UserDataStore;
import com.ironsource.dc;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.HashMap;
import oOOO0O0O.o0OOoOo0.C4456OooO0O0;
import oOOO0O0O.o0ooO00O.C6667HISPj7KHQ7;
import oOOO0O0O.o0ooO00O.C6668Wja3o2vx62;

@Deprecated
public class HTMLTagProcessors extends HashMap<String, C6667HISPj7KHQ7> {
    public static final C6667HISPj7KHQ7 A = new C6668Wja3o2vx62(5);
    public static final C6667HISPj7KHQ7 BR = new C6668Wja3o2vx62(6);
    public static final C6667HISPj7KHQ7 DIV = new C4456OooO0O0(29);
    public static final C6667HISPj7KHQ7 EM_STRONG_STRIKE_SUP_SUP = new C6668Wja3o2vx62(4);
    public static final C6667HISPj7KHQ7 H = new C6668Wja3o2vx62(10);
    public static final C6667HISPj7KHQ7 HR = new C6668Wja3o2vx62(8);
    public static final C6667HISPj7KHQ7 IMG = new C6668Wja3o2vx62(3);
    public static final C6667HISPj7KHQ7 LI = new C6668Wja3o2vx62(11);
    public static final C6667HISPj7KHQ7 PRE = new C6668Wja3o2vx62(12);
    public static final C6667HISPj7KHQ7 SPAN = new C6668Wja3o2vx62(9);
    public static final C6667HISPj7KHQ7 TABLE = new C6668Wja3o2vx62(0);
    public static final C6667HISPj7KHQ7 TD = new C6668Wja3o2vx62(2);
    public static final C6667HISPj7KHQ7 TR = new C6668Wja3o2vx62(1);
    public static final C6667HISPj7KHQ7 UL_OL = new C6668Wja3o2vx62(7);
    private static final long serialVersionUID = -959260811961222824L;

    public HTMLTagProcessors() {
        put("a", A);
        C6667HISPj7KHQ7 hISPj7KHQ7 = EM_STRONG_STRIKE_SUP_SUP;
        put(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, hISPj7KHQ7);
        C6667HISPj7KHQ7 hISPj7KHQ72 = DIV;
        put("body", hISPj7KHQ72);
        put(TtmlNode.TAG_BR, BR);
        put(TtmlNode.TAG_DIV, hISPj7KHQ72);
        put(UserDataStore.EMAIL, hISPj7KHQ7);
        C6667HISPj7KHQ7 hISPj7KHQ73 = SPAN;
        put("font", hISPj7KHQ73);
        C6667HISPj7KHQ7 hISPj7KHQ74 = H;
        put("h1", hISPj7KHQ74);
        put("h2", hISPj7KHQ74);
        put("h3", hISPj7KHQ74);
        put("h4", hISPj7KHQ74);
        put("h5", hISPj7KHQ74);
        put("h6", hISPj7KHQ74);
        put("hr", HR);
        put("i", hISPj7KHQ7);
        put("img", IMG);
        put("li", LI);
        C6667HISPj7KHQ7 hISPj7KHQ75 = UL_OL;
        put("ol", hISPj7KHQ75);
        put(TtmlNode.TAG_P, hISPj7KHQ72);
        put("pre", PRE);
        put("s", hISPj7KHQ7);
        put(TtmlNode.TAG_SPAN, hISPj7KHQ73);
        put("strike", hISPj7KHQ7);
        put("strong", hISPj7KHQ7);
        put(AuthenticationTokenClaims.JSON_KEY_SUB, hISPj7KHQ7);
        put("sup", hISPj7KHQ7);
        put(dc.Q, TABLE);
        C6667HISPj7KHQ7 hISPj7KHQ76 = TD;
        put("td", hISPj7KHQ76);
        put("th", hISPj7KHQ76);
        put("tr", TR);
        put("u", hISPj7KHQ7);
        put("ul", hISPj7KHQ75);
    }
}
