package com.bytedance.adsdk.vDE.eV;

import android.graphics.Path;
import android.util.JsonReader;
import com.artifex.sonui.editor.R;
import com.bytedance.adsdk.vDE.Eq.Is.EM;
import com.bytedance.adsdk.vDE.Eq.Is.Is;
import com.bytedance.adsdk.vDE.Eq.vDE.sWS;
import com.bytedance.adsdk.vDE.bTR;
import com.mbridge.msdk.foundation.controller.a;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.IOException;
import java.util.Collections;

class Zgl {
    public static sWS Is(JsonReader jsonReader, bTR btr) throws IOException {
        EM em = null;
        String str = null;
        Is is = null;
        boolean z = false;
        boolean z2 = false;
        int i = 1;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.getClass();
            char c = 65535;
            switch (nextName.hashCode()) {
                case -396065730:
                    if (nextName.equals("fillEnabled")) {
                        c = 0;
                        break;
                    }
                    break;
                case R.styleable.AppCompatTheme_textAppearanceListItemSmall:
                    if (nextName.equals(a.q)) {
                        c = 1;
                        break;
                    }
                    break;
                case 111:
                    if (nextName.equals("o")) {
                        c = 2;
                        break;
                    }
                    break;
                case 114:
                    if (nextName.equals(CampaignEx.JSON_KEY_AD_R)) {
                        c = 3;
                        break;
                    }
                    break;
                case 3324:
                    if (nextName.equals("hd")) {
                        c = 4;
                        break;
                    }
                    break;
                case 3519:
                    if (nextName.equals("nm")) {
                        c = 5;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    z = jsonReader.nextBoolean();
                    break;
                case 1:
                    is = EM.bTR(jsonReader, btr);
                    break;
                case 2:
                    em = EM.vDE(jsonReader, btr);
                    break;
                case 3:
                    i = jsonReader.nextInt();
                    break;
                case 4:
                    z2 = jsonReader.nextBoolean();
                    break;
                case 5:
                    str = jsonReader.nextString();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        if (em == null) {
            em = new EM(Collections.singletonList(new com.bytedance.adsdk.vDE.bTR.Is(100)));
        }
        return new sWS(str, z, i == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD, is, em, z2);
    }
}
