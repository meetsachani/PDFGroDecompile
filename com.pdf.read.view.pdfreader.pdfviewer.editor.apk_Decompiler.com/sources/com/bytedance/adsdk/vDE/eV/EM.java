package com.bytedance.adsdk.vDE.eV;

import android.util.JsonReader;
import com.bytedance.adsdk.vDE.Eq.Is.Da;
import com.bytedance.adsdk.vDE.Eq.Is.Eq;
import com.bytedance.adsdk.vDE.Eq.Is.Is;
import com.bytedance.adsdk.vDE.Eq.Is.bTR;
import com.bytedance.adsdk.vDE.Eq.Is.nO;
import com.bytedance.adsdk.vDE.Eq.Is.rJU;
import com.bytedance.adsdk.vDE.Eq.Is.vDE;
import java.io.IOException;
import java.util.List;

public class EM {
    public static bTR EM(JsonReader jsonReader, com.bytedance.adsdk.vDE.bTR btr) throws IOException {
        return new bTR(Is(jsonReader, btr, JB.Is));
    }

    public static rJU Eq(JsonReader jsonReader, com.bytedance.adsdk.vDE.bTR btr) throws IOException {
        return new rJU(feP.Is(jsonReader, btr, com.bytedance.adsdk.vDE.rJU.rJU.Is(), zN.Is, true));
    }

    public static vDE Is(JsonReader jsonReader, com.bytedance.adsdk.vDE.bTR btr) throws IOException {
        return Is(jsonReader, btr, true);
    }

    public static Is bTR(JsonReader jsonReader, com.bytedance.adsdk.vDE.bTR btr) throws IOException {
        return new Is(Is(jsonReader, btr, bTR.Is));
    }

    public static Da eV(JsonReader jsonReader, com.bytedance.adsdk.vDE.bTR btr) throws IOException {
        return new Da(Is(jsonReader, com.bytedance.adsdk.vDE.rJU.rJU.Is(), btr, jT.Is));
    }

    public static nO rJU(JsonReader jsonReader, com.bytedance.adsdk.vDE.bTR btr) throws IOException {
        return new nO(Is(jsonReader, com.bytedance.adsdk.vDE.rJU.rJU.Is(), btr, VH.Is));
    }

    public static com.bytedance.adsdk.vDE.Eq.Is.EM vDE(JsonReader jsonReader, com.bytedance.adsdk.vDE.bTR btr) throws IOException {
        return new com.bytedance.adsdk.vDE.Eq.Is.EM(Is(jsonReader, btr, ID.Is));
    }

    public static vDE Is(JsonReader jsonReader, com.bytedance.adsdk.vDE.bTR btr, boolean z) throws IOException {
        return new vDE(Is(jsonReader, z ? com.bytedance.adsdk.vDE.rJU.rJU.Is() : 1.0f, btr, eAq.Is));
    }

    public static Eq Is(JsonReader jsonReader, com.bytedance.adsdk.vDE.bTR btr, int i) throws IOException {
        return new Eq(Is(jsonReader, btr, new sWS(i)));
    }

    private static <T> List<com.bytedance.adsdk.vDE.bTR.Is<T>> Is(JsonReader jsonReader, com.bytedance.adsdk.vDE.bTR btr, oGK<T> ogk) throws IOException {
        return feP.Is(jsonReader, btr, 1.0f, ogk, false);
    }

    private static <T> List<com.bytedance.adsdk.vDE.bTR.Is<T>> Is(JsonReader jsonReader, float f, com.bytedance.adsdk.vDE.bTR btr, oGK<T> ogk) throws IOException {
        return feP.Is(jsonReader, btr, f, ogk, false);
    }
}
