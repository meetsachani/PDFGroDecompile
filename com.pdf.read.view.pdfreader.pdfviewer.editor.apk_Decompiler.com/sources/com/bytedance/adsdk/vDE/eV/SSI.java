package com.bytedance.adsdk.vDE.eV;

import android.util.JsonReader;
import android.util.JsonToken;
import com.bytedance.adsdk.vDE.Is.vDE.VH;
import com.bytedance.adsdk.vDE.bTR;
import com.bytedance.adsdk.vDE.rJU.rJU;
import java.io.IOException;

class SSI {
    public static VH Is(JsonReader jsonReader, bTR btr) throws IOException {
        return new VH(btr, ySz.Is(jsonReader, btr, rJU.Is(), hi.Is, jsonReader.peek() == JsonToken.BEGIN_OBJECT, false));
    }
}
