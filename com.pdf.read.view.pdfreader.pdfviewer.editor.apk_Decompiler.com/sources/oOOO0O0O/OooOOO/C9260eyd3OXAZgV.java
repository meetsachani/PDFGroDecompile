package oOOO0O0O.oOOOOo;

import com.google.gson.Gson;
import com.google.gson.JsonIOException;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import oOOO0O0O.oOOOOo0o.C9265OooO0o0;
import okhttp3.ResponseBody;

/* renamed from: oOOO0O0O.oOOOOo.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C9260eyd3OXAZgV implements C9265OooO0o0 {
    private final TypeAdapter<Object> adapter;
    private final Gson gson;

    public C9260eyd3OXAZgV(Gson gson2, TypeAdapter typeAdapter) {
        this.gson = gson2;
        this.adapter = typeAdapter;
    }

    public final Object convert(Object obj) {
        ResponseBody responseBody = (ResponseBody) obj;
        JsonReader newJsonReader = this.gson.newJsonReader(responseBody.charStream());
        try {
            Object read = this.adapter.read(newJsonReader);
            if (newJsonReader.peek() == JsonToken.END_DOCUMENT) {
                return read;
            }
            throw new JsonIOException("JSON document was not fully consumed.");
        } finally {
            responseBody.close();
        }
    }
}
