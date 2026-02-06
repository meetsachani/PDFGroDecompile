package com.bytedance.adsdk.vDE.eV;

import android.util.JsonReader;
import java.io.IOException;

public class eAq implements oGK<Float> {
    public static final eAq Is = new eAq();

    private eAq() {
    }

    /* renamed from: Is */
    public Float vDE(JsonReader jsonReader, float f) throws IOException {
        return Float.valueOf(Dv.vDE(jsonReader) * f);
    }
}
