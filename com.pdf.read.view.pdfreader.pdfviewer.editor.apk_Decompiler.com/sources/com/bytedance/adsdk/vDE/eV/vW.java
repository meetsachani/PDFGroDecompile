package com.bytedance.adsdk.vDE.eV;

import android.graphics.PointF;
import android.util.JsonReader;
import com.bytedance.adsdk.vDE.Eq.Is.rJU;
import com.bytedance.adsdk.vDE.Eq.Is.vDE;
import com.bytedance.adsdk.vDE.Eq.Is.vZ;
import com.bytedance.adsdk.vDE.Eq.vDE.PLq;
import com.bytedance.adsdk.vDE.bTR;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.IOException;

class vW {
    public static PLq Is(JsonReader jsonReader, bTR btr) throws IOException {
        String str = null;
        vZ<PointF, PointF> vZVar = null;
        rJU rju = null;
        vDE vde = null;
        boolean z = false;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.getClass();
            char c = 65535;
            switch (nextName.hashCode()) {
                case 112:
                    if (nextName.equals(TtmlNode.TAG_P)) {
                        c = 0;
                        break;
                    }
                    break;
                case 114:
                    if (nextName.equals(CampaignEx.JSON_KEY_AD_R)) {
                        c = 1;
                        break;
                    }
                    break;
                case 115:
                    if (nextName.equals("s")) {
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
                case 3519:
                    if (nextName.equals("nm")) {
                        c = 4;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    vZVar = Is.vDE(jsonReader, btr);
                    break;
                case 1:
                    vde = EM.Is(jsonReader, btr);
                    break;
                case 2:
                    rju = EM.Eq(jsonReader, btr);
                    break;
                case 3:
                    z = jsonReader.nextBoolean();
                    break;
                case 4:
                    str = jsonReader.nextString();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        return new PLq(str, vZVar, rju, vde, z);
    }
}
