package com.bytedance.adsdk.vDE.eV;

import android.graphics.PointF;
import android.util.JsonReader;
import com.bytedance.adsdk.vDE.Eq.Is.vZ;
import com.bytedance.adsdk.vDE.Eq.vDE.vDE;
import com.bytedance.adsdk.vDE.bTR;
import java.io.IOException;

class rJU {
    public static vDE Is(JsonReader jsonReader, bTR btr, int i) throws IOException {
        boolean z = i == 3;
        boolean z2 = false;
        String str = null;
        vZ<PointF, PointF> vZVar = null;
        com.bytedance.adsdk.vDE.Eq.Is.rJU rju = null;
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
                    if (jsonReader.nextInt() != 3) {
                        z = false;
                        break;
                    } else {
                        z = true;
                        break;
                    }
                case 1:
                    vZVar = Is.vDE(jsonReader, btr);
                    break;
                case 2:
                    rju = EM.Eq(jsonReader, btr);
                    break;
                case 3:
                    z2 = jsonReader.nextBoolean();
                    break;
                case 4:
                    str = jsonReader.nextString();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        return new vDE(str, vZVar, rju, z, z2);
    }
}
