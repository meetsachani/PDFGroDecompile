package com.bytedance.adsdk.vDE.eV;

import android.util.JsonReader;
import android.util.JsonToken;
import com.bytedance.adsdk.vDE.Is.vDE.VH;
import com.bytedance.adsdk.vDE.bTR;
import com.bytedance.adsdk.vDE.bTR.Is;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

class feP {
    public static <T> List<Is<T>> Is(JsonReader jsonReader, bTR btr, float f, oGK<T> ogk, boolean z) throws IOException {
        ArrayList arrayList = new ArrayList();
        if (jsonReader.peek() == JsonToken.STRING) {
            btr.Is("Lottie doesn't support expressions.");
            return arrayList;
        }
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.getClass();
            if (!nextName.equals(CampaignEx.JSON_KEY_AD_K)) {
                jsonReader.skipValue();
            } else if (jsonReader.peek() == JsonToken.BEGIN_ARRAY) {
                jsonReader.beginArray();
                if (jsonReader.peek() == JsonToken.NUMBER) {
                    arrayList.add(ySz.Is(jsonReader, btr, f, ogk, false, z));
                } else {
                    while (jsonReader.hasNext()) {
                        arrayList.add(ySz.Is(jsonReader, btr, f, ogk, true, z));
                    }
                }
                jsonReader.endArray();
            } else {
                arrayList.add(ySz.Is(jsonReader, btr, f, ogk, false, z));
            }
        }
        jsonReader.endObject();
        Is(arrayList);
        return arrayList;
    }

    public static <T> void Is(List<? extends Is<T>> list) {
        int i;
        T t;
        int size = list.size();
        int i2 = 0;
        while (true) {
            i = size - 1;
            if (i2 >= i) {
                break;
            }
            Is is = (Is) list.get(i2);
            i2++;
            Is is2 = (Is) list.get(i2);
            is.bTR = Float.valueOf(is2.rJU);
            if (is.vDE == null && (t = is2.Is) != null) {
                is.vDE = t;
                if (is instanceof VH) {
                    ((VH) is).Is();
                }
            }
        }
        Is is3 = (Is) list.get(i);
        if ((is3.Is == null || is3.vDE == null) && list.size() > 1) {
            list.remove(is3);
        }
    }
}
