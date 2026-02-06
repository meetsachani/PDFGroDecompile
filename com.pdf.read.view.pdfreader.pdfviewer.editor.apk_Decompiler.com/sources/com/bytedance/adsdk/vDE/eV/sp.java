package com.bytedance.adsdk.vDE.eV;

import android.util.JsonReader;
import com.bytedance.adsdk.vDE.Eq.vDE.Eq;
import com.bytedance.adsdk.vDE.Eq.vDE.YWK;
import com.bytedance.adsdk.vDE.bTR;
import java.io.IOException;
import java.util.ArrayList;

class sp {
    public static YWK Is(JsonReader jsonReader, bTR btr) throws IOException {
        ArrayList arrayList = new ArrayList();
        String str = null;
        boolean z = false;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.getClass();
            char c = 65535;
            switch (nextName.hashCode()) {
                case 3324:
                    if (nextName.equals("hd")) {
                        c = 0;
                        break;
                    }
                    break;
                case 3371:
                    if (nextName.equals("it")) {
                        c = 1;
                        break;
                    }
                    break;
                case 3519:
                    if (nextName.equals("nm")) {
                        c = 2;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    z = jsonReader.nextBoolean();
                    break;
                case 1:
                    jsonReader.beginArray();
                    while (jsonReader.hasNext()) {
                        Eq Is = Da.Is(jsonReader, btr);
                        if (Is != null) {
                            arrayList.add(Is);
                        }
                    }
                    jsonReader.endArray();
                    break;
                case 2:
                    str = jsonReader.nextString();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        return new YWK(str, arrayList, z);
    }
}
