package com.bytedance.adsdk.vDE.eV;

import android.graphics.PointF;
import android.util.JsonReader;
import android.util.JsonToken;
import com.artifex.sonui.editor.R;
import com.bytedance.adsdk.vDE.Eq.Is;
import com.bytedance.adsdk.vDE.Eq.vDE.Bm;
import com.bytedance.adsdk.vDE.rJU.eV;
import com.mbridge.msdk.foundation.controller.a;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class jT implements oGK<Bm> {
    public static final jT Is = new jT();

    private jT() {
    }

    /* renamed from: Is */
    public Bm vDE(JsonReader jsonReader, float f) throws IOException {
        if (jsonReader.peek() == JsonToken.BEGIN_ARRAY) {
            jsonReader.beginArray();
        }
        jsonReader.beginObject();
        List<PointF> list = null;
        boolean z = false;
        List<PointF> list2 = null;
        List<PointF> list3 = null;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.getClass();
            char c = 65535;
            switch (nextName.hashCode()) {
                case R.styleable.AppCompatTheme_textAppearanceListItemSmall:
                    if (nextName.equals(a.q)) {
                        c = 0;
                        break;
                    }
                    break;
                case 105:
                    if (nextName.equals("i")) {
                        c = 1;
                        break;
                    }
                    break;
                case 111:
                    if (nextName.equals("o")) {
                        c = 2;
                        break;
                    }
                    break;
                case 118:
                    if (nextName.equals("v")) {
                        c = 3;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    z = jsonReader.nextBoolean();
                    break;
                case 1:
                    list2 = Dv.Is(jsonReader, f);
                    break;
                case 2:
                    list3 = Dv.Is(jsonReader, f);
                    break;
                case 3:
                    list = Dv.Is(jsonReader, f);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        if (jsonReader.peek() == JsonToken.END_ARRAY) {
            jsonReader.endArray();
        }
        if (list == null || list2 == null || list3 == null) {
            throw new IllegalArgumentException("Shape data was missing information.");
        } else if (list.isEmpty()) {
            return new Bm(new PointF(), false, Collections.emptyList());
        } else {
            int size = list.size();
            PointF pointF = list.get(0);
            ArrayList arrayList = new ArrayList(size);
            for (int i = 1; i < size; i++) {
                PointF pointF2 = list.get(i);
                int i2 = i - 1;
                arrayList.add(new Is(eV.Is(list.get(i2), list3.get(i2)), eV.Is(pointF2, list2.get(i)), pointF2));
            }
            if (z) {
                PointF pointF3 = list.get(0);
                int i3 = size - 1;
                arrayList.add(new Is(eV.Is(list.get(i3), list3.get(i3)), eV.Is(pointF3, list2.get(0)), pointF3));
            }
            return new Bm(pointF, z, arrayList);
        }
    }
}
