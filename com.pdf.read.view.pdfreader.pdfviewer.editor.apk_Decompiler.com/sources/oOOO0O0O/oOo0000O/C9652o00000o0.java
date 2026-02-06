package oOOO0O0O.oOo0000O;

import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.logging.Level;
import java.util.logging.Logger;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

/* renamed from: oOOO0O0O.oOo0000O.o00000o0  reason: case insensitive filesystem */
public abstract class C9652o00000o0 {
    private static final Logger logger = Logger.getLogger(C9652o00000o0.class.getName());

    public static Object HISPj7KHQ7(String str) {
        JsonReader jsonReader = new JsonReader(new StringReader(str));
        try {
            return Wja3o2vx62(jsonReader);
        } finally {
            try {
                jsonReader.close();
            } catch (IOException e) {
                logger.log(Level.WARNING, "Failed to close", e);
            }
        }
    }

    public static Object Wja3o2vx62(JsonReader jsonReader) {
        C5505OooOOO0.OoooOoO(jsonReader.hasNext(), "unexpected end of JSON");
        boolean z = false;
        switch (C9651o00000Oo.HISPj7KHQ7[jsonReader.peek().ordinal()]) {
            case 1:
                jsonReader.beginArray();
                ArrayList arrayList = new ArrayList();
                while (jsonReader.hasNext()) {
                    arrayList.add(Wja3o2vx62(jsonReader));
                }
                if (jsonReader.peek() == JsonToken.END_ARRAY) {
                    z = true;
                }
                C5505OooOOO0.OoooOoO(z, "Bad token: " + jsonReader.getPath());
                jsonReader.endArray();
                return Collections.unmodifiableList(arrayList);
            case 2:
                jsonReader.beginObject();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                while (jsonReader.hasNext()) {
                    linkedHashMap.put(jsonReader.nextName(), Wja3o2vx62(jsonReader));
                }
                if (jsonReader.peek() == JsonToken.END_OBJECT) {
                    z = true;
                }
                C5505OooOOO0.OoooOoO(z, "Bad token: " + jsonReader.getPath());
                jsonReader.endObject();
                return Collections.unmodifiableMap(linkedHashMap);
            case 3:
                return jsonReader.nextString();
            case 4:
                return Double.valueOf(jsonReader.nextDouble());
            case 5:
                return Boolean.valueOf(jsonReader.nextBoolean());
            case 6:
                jsonReader.nextNull();
                return null;
            default:
                throw new IllegalStateException("Bad token: " + jsonReader.getPath());
        }
    }
}
