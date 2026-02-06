package com.bytedance.adsdk.vDE.eV;

import android.util.JsonReader;
import com.bytedance.adsdk.vDE.Eq.Is.Is;
import com.bytedance.adsdk.vDE.Eq.Is.PLq;
import com.bytedance.adsdk.vDE.bTR;
import java.io.IOException;

public class vDE {
    public static PLq Is(JsonReader jsonReader, bTR btr) throws IOException {
        jsonReader.beginObject();
        PLq pLq = null;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.getClass();
            if (!nextName.equals("a")) {
                jsonReader.skipValue();
            } else {
                pLq = vDE(jsonReader, btr);
            }
        }
        jsonReader.endObject();
        return pLq == null ? new PLq((Is) null, (Is) null, (com.bytedance.adsdk.vDE.Eq.Is.vDE) null, (com.bytedance.adsdk.vDE.Eq.Is.vDE) null) : pLq;
    }

    private static PLq vDE(JsonReader jsonReader, bTR btr) throws IOException {
        jsonReader.beginObject();
        Is is = null;
        Is is2 = null;
        com.bytedance.adsdk.vDE.Eq.Is.vDE vde = null;
        com.bytedance.adsdk.vDE.Eq.Is.vDE vde2 = null;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.getClass();
            char c = 65535;
            switch (nextName.hashCode()) {
                case 116:
                    if (nextName.equals("t")) {
                        c = 0;
                        break;
                    }
                    break;
                case 3261:
                    if (nextName.equals("fc")) {
                        c = 1;
                        break;
                    }
                    break;
                case 3664:
                    if (nextName.equals("sc")) {
                        c = 2;
                        break;
                    }
                    break;
                case 3684:
                    if (nextName.equals("sw")) {
                        c = 3;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    vde2 = EM.Is(jsonReader, btr);
                    break;
                case 1:
                    is = EM.bTR(jsonReader, btr);
                    break;
                case 2:
                    is2 = EM.bTR(jsonReader, btr);
                    break;
                case 3:
                    vde = EM.Is(jsonReader, btr);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return new PLq(is, is2, vde, vde2);
    }
}
