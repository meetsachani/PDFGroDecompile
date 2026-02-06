package com.bytedance.adsdk.vDE.eV;

import android.util.JsonReader;
import com.artifex.sonui.editor.R;
import com.bytedance.adsdk.vDE.Eq.Is.vDE;
import com.bytedance.adsdk.vDE.Eq.vDE.eAq;
import com.bytedance.adsdk.vDE.bTR;
import com.mbridge.msdk.foundation.controller.a;
import java.io.IOException;

class by {
    public static eAq Is(JsonReader jsonReader, bTR btr) throws IOException {
        String str = null;
        vDE vde = null;
        vDE vde2 = null;
        com.bytedance.adsdk.vDE.Eq.Is.eAq eaq = null;
        boolean z = false;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.getClass();
            char c = 65535;
            switch (nextName.hashCode()) {
                case R.styleable.AppCompatTheme_textAppearanceListItemSmall:
                    if (nextName.equals(a.q)) {
                        c = 0;
                        break;
                    }
                    break;
                case 111:
                    if (nextName.equals("o")) {
                        c = 1;
                        break;
                    }
                    break;
                case 3324:
                    if (nextName.equals("hd")) {
                        c = 2;
                        break;
                    }
                    break;
                case 3519:
                    if (nextName.equals("nm")) {
                        c = 3;
                        break;
                    }
                    break;
                case 3710:
                    if (nextName.equals("tr")) {
                        c = 4;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    vde = EM.Is(jsonReader, btr, false);
                    break;
                case 1:
                    vde2 = EM.Is(jsonReader, btr, false);
                    break;
                case 2:
                    z = jsonReader.nextBoolean();
                    break;
                case 3:
                    str = jsonReader.nextString();
                    break;
                case 4:
                    eaq = Eq.Is(jsonReader, btr);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        return new eAq(str, vde, vde2, eaq, z);
    }
}
