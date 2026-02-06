package com.bytedance.adsdk.vDE.eV;

import android.graphics.PointF;
import android.util.JsonReader;
import com.bytedance.adsdk.vDE.Eq.Is.vDE;
import com.bytedance.adsdk.vDE.Eq.Is.vZ;
import com.bytedance.adsdk.vDE.Eq.vDE.nO;
import com.bytedance.adsdk.vDE.bTR;
import com.ironsource.ne;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.IOException;

class aW {
    public static nO Is(JsonReader jsonReader, bTR btr, int i) throws IOException {
        JsonReader jsonReader2 = jsonReader;
        bTR btr2 = btr;
        boolean z = false;
        boolean z2 = i == 3;
        String str = null;
        nO.Is is = null;
        vDE vde = null;
        vZ<PointF, PointF> vZVar = null;
        vDE vde2 = null;
        vDE vde3 = null;
        vDE vde4 = null;
        vDE vde5 = null;
        vDE vde6 = null;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.getClass();
            char c = 65535;
            switch (nextName.hashCode()) {
                case 100:
                    if (nextName.equals("d")) {
                        c = 0;
                        break;
                    }
                    break;
                case 112:
                    if (nextName.equals(TtmlNode.TAG_P)) {
                        c = 1;
                        break;
                    }
                    break;
                case 114:
                    if (nextName.equals(CampaignEx.JSON_KEY_AD_R)) {
                        c = 2;
                        break;
                    }
                    break;
                case 3324:
                    if (nextName.equals("hd")) {
                        c = 3;
                        break;
                    }
                    break;
                case 3369:
                    if (nextName.equals("ir")) {
                        c = 4;
                        break;
                    }
                    break;
                case 3370:
                    if (nextName.equals("is")) {
                        c = 5;
                        break;
                    }
                    break;
                case 3519:
                    if (nextName.equals("nm")) {
                        c = 6;
                        break;
                    }
                    break;
                case 3555:
                    if (nextName.equals("or")) {
                        c = 7;
                        break;
                    }
                    break;
                case 3556:
                    if (nextName.equals(ne.E)) {
                        c = 8;
                        break;
                    }
                    break;
                case 3588:
                    if (nextName.equals("pt")) {
                        c = 9;
                        break;
                    }
                    break;
                case 3686:
                    if (nextName.equals("sy")) {
                        c = 10;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    if (jsonReader.nextInt() != 3) {
                        z2 = false;
                        break;
                    } else {
                        z2 = true;
                        break;
                    }
                case 1:
                    vZVar = Is.vDE(jsonReader, btr);
                    break;
                case 2:
                    vde2 = EM.Is(jsonReader2, btr2, false);
                    break;
                case 3:
                    z = jsonReader.nextBoolean();
                    break;
                case 4:
                    vde3 = EM.Is(jsonReader, btr);
                    break;
                case 5:
                    vde5 = EM.Is(jsonReader2, btr2, false);
                    break;
                case 6:
                    str = jsonReader.nextString();
                    break;
                case 7:
                    vde4 = EM.Is(jsonReader, btr);
                    break;
                case 8:
                    vde6 = EM.Is(jsonReader2, btr2, false);
                    break;
                case 9:
                    vde = EM.Is(jsonReader2, btr2, false);
                    break;
                case 10:
                    is = nO.Is.Is(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        return new nO(str, is, vde, vZVar, vde2, vde3, vde4, vde5, vde6, z, z2);
    }
}
