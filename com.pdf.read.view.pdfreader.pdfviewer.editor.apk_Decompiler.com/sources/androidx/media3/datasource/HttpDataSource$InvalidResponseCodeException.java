package androidx.media3.datasource;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import oOOO0O0O.o00O00OO.OyIbF7L6XB;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public final class HttpDataSource$InvalidResponseCodeException extends HttpDataSource$HttpDataSourceException {
    public final Map<String, List<String>> headerFields;
    public final byte[] responseBody;
    public final int responseCode;
    public final String responseMessage;

    public HttpDataSource$InvalidResponseCodeException(int i, String str, IOException iOException, Map<String, List<String>> map, OyIbF7L6XB oyIbF7L6XB, byte[] bArr) {
        super(C2371HISPj7KHQ7.cWbN6pumKk(i, "Response code: "), iOException, oyIbF7L6XB, 2004, 1);
        this.responseCode = i;
        this.responseMessage = str;
        this.headerFields = map;
        this.responseBody = bArr;
    }
}
