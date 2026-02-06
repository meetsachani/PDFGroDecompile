package oOOO0O0O.oOOOOo;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonWriter;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import oOOO0O0O.o00oo000.C3243Wja3o2vx62;
import oOOO0O0O.oOOOOo0o.C9265OooO0o0;
import okhttp3.MediaType;
import okhttp3.RequestBody;

/* renamed from: oOOO0O0O.oOOOOo.Wja3o2vx62  reason: case insensitive filesystem */
public final class C9259Wja3o2vx62 implements C9265OooO0o0 {
    private static final MediaType MEDIA_TYPE = MediaType.get("application/json; charset=UTF-8");
    private static final Charset UTF_8 = Charset.forName(C.UTF8_NAME);
    private final TypeAdapter<Object> adapter;
    private final Gson gson;

    public C9259Wja3o2vx62(Gson gson2, TypeAdapter typeAdapter) {
        this.gson = gson2;
        this.adapter = typeAdapter;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.oO0oooOO.OyIbF7L6XB, java.lang.Object] */
    public final Object convert(Object obj) {
        ? obj2 = new Object();
        JsonWriter newJsonWriter = this.gson.newJsonWriter(new OutputStreamWriter(new C3243Wja3o2vx62(obj2, 2), UTF_8));
        this.adapter.write(newJsonWriter, obj);
        newJsonWriter.close();
        return RequestBody.create(MEDIA_TYPE, obj2.o0ooOOo());
    }
}
