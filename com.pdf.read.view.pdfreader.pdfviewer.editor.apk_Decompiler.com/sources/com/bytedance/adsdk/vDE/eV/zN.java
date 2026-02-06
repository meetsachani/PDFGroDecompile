package com.bytedance.adsdk.vDE.eV;

import android.graphics.PointF;
import android.util.JsonReader;
import android.util.JsonToken;
import java.io.IOException;

public class zN implements oGK<PointF> {
    public static final zN Is = new zN();

    private zN() {
    }

    /* renamed from: Is */
    public PointF vDE(JsonReader jsonReader, float f) throws IOException {
        JsonToken peek = jsonReader.peek();
        if (peek == JsonToken.BEGIN_ARRAY) {
            return Dv.vDE(jsonReader, f);
        }
        if (peek == JsonToken.BEGIN_OBJECT) {
            return Dv.vDE(jsonReader, f);
        }
        if (peek == JsonToken.NUMBER) {
            PointF pointF = new PointF(((float) jsonReader.nextDouble()) * f, ((float) jsonReader.nextDouble()) * f);
            while (jsonReader.hasNext()) {
                jsonReader.skipValue();
            }
            return pointF;
        }
        throw new IllegalArgumentException("Cannot convert json to point. Next token is ".concat(String.valueOf(peek)));
    }
}
