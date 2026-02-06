package androidx.media3.datasource;

import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00O00OO.OyIbF7L6XB;

public final class HttpDataSource$InvalidContentTypeException extends HttpDataSource$HttpDataSourceException {
    public final String contentType;

    public HttpDataSource$InvalidContentTypeException(String str, OyIbF7L6XB oyIbF7L6XB) {
        super(C0810OooO0o.OooO0o("Invalid content type: ", str), oyIbF7L6XB, 2003, 1);
        this.contentType = str;
    }
}
