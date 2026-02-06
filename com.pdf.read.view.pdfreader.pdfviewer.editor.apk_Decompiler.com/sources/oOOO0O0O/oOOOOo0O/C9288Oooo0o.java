package oOOO0O0O.oOOOOo0o;

import java.lang.reflect.Method;
import java.util.ArrayList;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.Request;

/* renamed from: oOOO0O0O.oOOOOo0o.Oooo0o  reason: case insensitive filesystem */
public final class C9288Oooo0o {
    public final String HISPj7KHQ7;
    public final boolean Wja3o2vx62;
    private final HttpUrl baseUrl;
    private final MediaType contentType;
    private final boolean hasBody;
    private final Headers headers;
    private final boolean isFormEncoded;
    private final boolean isMultipart;
    private final Method method;
    private final Oooo000[] parameterHandlers;
    private final String relativeUrl;

    public C9288Oooo0o(C9289Oooo0o0 oooo0o0) {
        this.method = oooo0o0.Wja3o2vx62;
        this.baseUrl = oooo0o0.HISPj7KHQ7.Wja3o2vx62;
        this.HISPj7KHQ7 = oooo0o0.OooO0o0;
        this.relativeUrl = oooo0o0.OooO;
        this.headers = oooo0o0.OooOO0;
        this.contentType = oooo0o0.OooOO0O;
        this.hasBody = oooo0o0.OooO0o;
        this.isFormEncoded = oooo0o0.OooO0oO;
        this.isMultipart = oooo0o0.OooO0oo;
        this.parameterHandlers = oooo0o0.OooOOO0;
        this.Wja3o2vx62 = oooo0o0.OooOOO;
    }

    public final Request HISPj7KHQ7(Object[] objArr) {
        Oooo000[] oooo000Arr = this.parameterHandlers;
        int length = objArr.length;
        if (length == oooo000Arr.length) {
            C9287Oooo0OO oooo0OO = new C9287Oooo0OO(this.HISPj7KHQ7, this.baseUrl, this.relativeUrl, this.headers, this.contentType, this.hasBody, this.isFormEncoded, this.isMultipart);
            if (this.Wja3o2vx62) {
                length--;
            }
            ArrayList arrayList = new ArrayList(length);
            for (int i = 0; i < length; i++) {
                arrayList.add(objArr[i]);
                oooo000Arr[i].HISPj7KHQ7(oooo0OO, objArr[i]);
            }
            return oooo0OO.OyIbF7L6XB().tag(OooOO0.class, new OooOO0(this.method, arrayList)).build();
        }
        throw new IllegalArgumentException(C2371HISPj7KHQ7.OooO0o0(C2371HISPj7KHQ7.OooOO0(length, "Argument count (", ") doesn't match expected count ("), oooo000Arr.length, ")"));
    }
}
