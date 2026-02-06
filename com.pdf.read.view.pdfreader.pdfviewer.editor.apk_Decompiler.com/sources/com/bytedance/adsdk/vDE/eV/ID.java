package com.bytedance.adsdk.vDE.eV;

import android.util.JsonReader;
import java.io.IOException;

public class ID implements oGK<Integer> {
    public static final ID Is = new ID();

    private ID() {
    }

    /* renamed from: Is */
    public Integer vDE(JsonReader jsonReader, float f) throws IOException {
        return Integer.valueOf(Math.round(Dv.vDE(jsonReader) * f));
    }
}
