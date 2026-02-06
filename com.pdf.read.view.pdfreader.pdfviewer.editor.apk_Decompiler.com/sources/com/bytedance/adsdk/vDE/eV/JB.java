package com.bytedance.adsdk.vDE.eV;

import android.util.JsonReader;
import android.util.JsonToken;
import com.bytedance.adsdk.vDE.bTR.Eq;
import java.io.IOException;

public class JB implements oGK<Eq> {
    public static final JB Is = new JB();

    private JB() {
    }

    /* renamed from: Is */
    public Eq vDE(JsonReader jsonReader, float f) throws IOException {
        boolean z = jsonReader.peek() == JsonToken.BEGIN_ARRAY;
        if (z) {
            jsonReader.beginArray();
        }
        float nextDouble = (float) jsonReader.nextDouble();
        float nextDouble2 = (float) jsonReader.nextDouble();
        while (jsonReader.hasNext()) {
            jsonReader.skipValue();
        }
        if (z) {
            jsonReader.endArray();
        }
        return new Eq((nextDouble / 100.0f) * f, (nextDouble2 / 100.0f) * f);
    }
}
