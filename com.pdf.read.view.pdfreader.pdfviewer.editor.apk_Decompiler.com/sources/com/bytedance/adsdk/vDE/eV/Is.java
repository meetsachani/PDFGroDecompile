package com.bytedance.adsdk.vDE.eV;

import android.graphics.PointF;
import android.util.JsonReader;
import android.util.JsonToken;
import com.artifex.sonui.editor.R;
import com.bytedance.adsdk.vDE.Eq.Is.VH;
import com.bytedance.adsdk.vDE.Eq.Is.eV;
import com.bytedance.adsdk.vDE.Eq.Is.vDE;
import com.bytedance.adsdk.vDE.Eq.Is.vZ;
import com.bytedance.adsdk.vDE.bTR;
import com.bytedance.adsdk.vDE.rJU.rJU;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.IOException;
import java.util.ArrayList;

public class Is {
    public static eV Is(JsonReader jsonReader, bTR btr) throws IOException {
        ArrayList arrayList = new ArrayList();
        if (jsonReader.peek() == JsonToken.BEGIN_ARRAY) {
            jsonReader.beginArray();
            while (jsonReader.hasNext()) {
                arrayList.add(SSI.Is(jsonReader, btr));
            }
            jsonReader.endArray();
            feP.Is(arrayList);
        } else {
            arrayList.add(new com.bytedance.adsdk.vDE.bTR.Is(Dv.vDE(jsonReader, rJU.Is())));
        }
        return new eV(arrayList);
    }

    public static vZ<PointF, PointF> vDE(JsonReader jsonReader, bTR btr) throws IOException {
        jsonReader.beginObject();
        eV eVVar = null;
        vDE vde = null;
        vDE vde2 = null;
        boolean z = false;
        while (jsonReader.peek() != JsonToken.END_OBJECT) {
            String nextName = jsonReader.nextName();
            nextName.getClass();
            char c = 65535;
            switch (nextName.hashCode()) {
                case 107:
                    if (nextName.equals(CampaignEx.JSON_KEY_AD_K)) {
                        c = 0;
                        break;
                    }
                    break;
                case R.styleable.AppCompatTheme_windowNoTitle:
                    if (nextName.equals("x")) {
                        c = 1;
                        break;
                    }
                    break;
                case TPAT_ERROR_VALUE:
                    if (nextName.equals("y")) {
                        c = 2;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    eVVar = Is(jsonReader, btr);
                    continue;
                case 1:
                    if (jsonReader.peek() != JsonToken.STRING) {
                        vde = EM.Is(jsonReader, btr);
                        continue;
                    }
                    break;
                case 2:
                    if (jsonReader.peek() != JsonToken.STRING) {
                        vde2 = EM.Is(jsonReader, btr);
                        continue;
                    }
                    break;
                default:
                    jsonReader.skipValue();
                    continue;
            }
            z = true;
            jsonReader.skipValue();
            continue;
        }
        jsonReader.endObject();
        if (z) {
            btr.Is("Lottie doesn't support expressions.");
        }
        return eVVar != null ? eVVar : new VH(vde, vde2);
    }
}
