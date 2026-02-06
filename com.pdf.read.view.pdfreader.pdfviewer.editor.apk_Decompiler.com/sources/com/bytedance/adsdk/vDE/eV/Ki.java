package com.bytedance.adsdk.vDE.eV;

import android.util.JsonReader;
import com.bytedance.adsdk.vDE.Eq.Is.vDE;
import com.bytedance.adsdk.vDE.Eq.vDE.Dv;
import com.bytedance.adsdk.vDE.bTR;
import java.io.IOException;

class Ki {
    public static Dv Is(JsonReader jsonReader, bTR btr) throws IOException {
        String str = null;
        Dv.Is is = null;
        vDE vde = null;
        vDE vde2 = null;
        vDE vde3 = null;
        boolean z = false;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.getClass();
            char c = 65535;
            switch (nextName.hashCode()) {
                case 101:
                    if (nextName.equals("e")) {
                        c = 0;
                        break;
                    }
                    break;
                case 109:
                    if (nextName.equals("m")) {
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
                case 115:
                    if (nextName.equals("s")) {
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
                    vde2 = EM.Is(jsonReader, btr, false);
                    break;
                case 1:
                    is = Dv.Is.Is(jsonReader.nextInt());
                    break;
                case 2:
                    vde3 = EM.Is(jsonReader, btr, false);
                    break;
                case 3:
                    vde = EM.Is(jsonReader, btr, false);
                    break;
                case 4:
                    z = jsonReader.nextBoolean();
                    break;
                case 5:
                    str = jsonReader.nextString();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        return new Dv(str, is, vde, vde2, vde3, z);
    }
}
