package com.bytedance.adsdk.vDE.eV;

import android.util.JsonReader;
import com.bytedance.adsdk.vDE.Eq.Is.Is;
import com.bytedance.adsdk.vDE.Eq.Is.vDE;
import com.bytedance.adsdk.vDE.bTR;
import java.io.IOException;

public class PLq {
    private vDE EM;
    private vDE Eq;
    private Is Is;
    private vDE eV;
    private vDE vDE;

    private void vDE(JsonReader jsonReader, bTR btr) throws IOException {
        jsonReader.beginObject();
        String str = "";
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.getClass();
            if (nextName.equals("v")) {
                str.getClass();
                char c = 65535;
                switch (str.hashCode()) {
                    case 353103893:
                        if (str.equals("Distance")) {
                            c = 0;
                            break;
                        }
                        break;
                    case 397447147:
                        if (str.equals("Opacity")) {
                            c = 1;
                            break;
                        }
                        break;
                    case 1041377119:
                        if (str.equals("Direction")) {
                            c = 2;
                            break;
                        }
                        break;
                    case 1379387491:
                        if (str.equals("Shadow Color")) {
                            c = 3;
                            break;
                        }
                        break;
                    case 1383710113:
                        if (str.equals("Softness")) {
                            c = 4;
                            break;
                        }
                        break;
                }
                switch (c) {
                    case 0:
                        this.EM = EM.Is(jsonReader, btr);
                        break;
                    case 1:
                        this.vDE = EM.Is(jsonReader, btr, false);
                        break;
                    case 2:
                        this.Eq = EM.Is(jsonReader, btr, false);
                        break;
                    case 3:
                        this.Is = EM.bTR(jsonReader, btr);
                        break;
                    case 4:
                        this.eV = EM.Is(jsonReader, btr);
                        break;
                    default:
                        jsonReader.skipValue();
                        break;
                }
            } else if (!nextName.equals("nm")) {
                jsonReader.skipValue();
            } else {
                str = jsonReader.nextString();
            }
        }
        jsonReader.endObject();
    }

    public nO Is(JsonReader jsonReader, bTR btr) throws IOException {
        vDE vde;
        vDE vde2;
        vDE vde3;
        vDE vde4;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.getClass();
            if (!nextName.equals("ef")) {
                jsonReader.skipValue();
            } else {
                jsonReader.beginArray();
                while (jsonReader.hasNext()) {
                    vDE(jsonReader, btr);
                }
                jsonReader.endArray();
            }
        }
        Is is = this.Is;
        if (is == null || (vde = this.vDE) == null || (vde2 = this.Eq) == null || (vde3 = this.EM) == null || (vde4 = this.eV) == null) {
            return null;
        }
        return new nO(is, vde, vde2, vde3, vde4);
    }
}
