package oOOO0O0O.o0OOOoO;

import android.util.JsonReader;
import android.util.JsonToken;
import java.io.BufferedReader;
import java.io.IOException;

public abstract class Oooo000 {
    private static final String LOG_TAG = "LogResponseInternal";

    public static C4074OooOo0 HISPj7KHQ7(BufferedReader bufferedReader) {
        JsonReader jsonReader = new JsonReader(bufferedReader);
        try {
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                if (!jsonReader.nextName().equals("nextRequestWaitMillis")) {
                    jsonReader.skipValue();
                } else if (jsonReader.peek() == JsonToken.STRING) {
                    return new C4074OooOo0(Long.parseLong(jsonReader.nextString()));
                } else {
                    C4074OooOo0 oooOo0 = new C4074OooOo0(jsonReader.nextLong());
                    jsonReader.close();
                    return oooOo0;
                }
            }
            throw new IOException("Response is missing nextRequestWaitMillis field.");
        } finally {
            jsonReader.close();
        }
    }
}
