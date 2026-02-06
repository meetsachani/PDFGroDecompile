package com.bytedance.sdk.openadsdk.core.PLq.Is.Is;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.openadsdk.core.PLq.nO;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.IOException;
import java.util.HashSet;
import java.util.Set;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

public class EM {
    public static Set<nO> Is(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        nO Is;
        if (xmlPullParser == null) {
            return new HashSet();
        }
        HashSet hashSet = new HashSet();
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                if ("Verification".equals(xmlPullParser.getName())) {
                    String attributeValue = xmlPullParser.getAttributeValue(eV.bTR, "vendor");
                    String str = null;
                    String str2 = null;
                    String str3 = null;
                    while (true) {
                        if (xmlPullParser.getEventType() != 3 || !"Verification".equals(xmlPullParser.getName())) {
                            xmlPullParser.next();
                            if (xmlPullParser.getEventType() == 2) {
                                String name = xmlPullParser.getName();
                                name.getClass();
                                char c = 65535;
                                switch (name.hashCode()) {
                                    case 1335132887:
                                        if (name.equals("Tracking")) {
                                            c = 0;
                                            break;
                                        }
                                        break;
                                    case 1561251035:
                                        if (name.equals("JavaScriptResource")) {
                                            c = 1;
                                            break;
                                        }
                                        break;
                                    case 1749252741:
                                        if (name.equals("VerificationParameters")) {
                                            c = 2;
                                            break;
                                        }
                                        break;
                                }
                                switch (c) {
                                    case 0:
                                        if (!"verificationNotExecuted".equals(xmlPullParser.getAttributeValue(eV.bTR, NotificationCompat.CATEGORY_EVENT))) {
                                            break;
                                        } else {
                                            str3 = eV.vDE(xmlPullParser, "Tracking");
                                            break;
                                        }
                                    case 1:
                                        if (!CampaignEx.KEY_OMID.equals(xmlPullParser.getAttributeValue(eV.bTR, "apiFramework"))) {
                                            break;
                                        } else {
                                            str = eV.vDE(xmlPullParser, "JavaScriptResource");
                                            break;
                                        }
                                    case 2:
                                        str2 = eV.vDE(xmlPullParser, "VerificationParameters");
                                        break;
                                }
                            }
                        } else if (!TextUtils.isEmpty(str) && (Is = nO.Is(CampaignEx.KEY_OMID, str, attributeValue, str2, str3)) != null) {
                            hashSet.add(Is);
                        }
                    }
                } else {
                    eV.Is(xmlPullParser);
                }
            }
        }
        return hashSet;
    }
}
