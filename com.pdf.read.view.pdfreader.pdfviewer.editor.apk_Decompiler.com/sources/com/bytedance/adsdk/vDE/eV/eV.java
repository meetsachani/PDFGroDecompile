package com.bytedance.adsdk.vDE.eV;

import android.util.JsonReader;
import com.bytedance.adsdk.vDE.Eq.vDE.Is;
import com.bytedance.adsdk.vDE.bTR;
import java.io.IOException;

class eV {
    public static Is Is(JsonReader jsonReader, bTR btr) throws IOException {
        Is is = null;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.getClass();
            if (!nextName.equals("ef")) {
                jsonReader.skipValue();
            } else {
                jsonReader.beginArray();
                while (jsonReader.hasNext()) {
                    Is vDE = vDE(jsonReader, btr);
                    if (vDE != null) {
                        is = vDE;
                    }
                }
                jsonReader.endArray();
            }
        }
        return is;
    }

    private static Is vDE(JsonReader jsonReader, bTR btr) throws IOException {
        jsonReader.beginObject();
        Is is = null;
        while (true) {
            boolean z = false;
            while (true) {
                if (jsonReader.hasNext()) {
                    String nextName = jsonReader.nextName();
                    nextName.getClass();
                    if (!nextName.equals("v")) {
                        if (!nextName.equals("ty")) {
                            jsonReader.skipValue();
                        } else if (jsonReader.nextInt() == 0) {
                            z = true;
                        }
                    } else if (z) {
                        is = new Is(EM.Is(jsonReader, btr));
                    } else {
                        jsonReader.skipValue();
                    }
                } else {
                    jsonReader.endObject();
                    return is;
                }
            }
        }
    }
}
