package oOOO0O0O.o0O000o0;

import com.box.androidsdk.content.requests.BoxRequest;
import java.io.ByteArrayInputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;

public class DxDJysLV5r {
    public final HttpURLConnection HISPj7KHQ7;

    public DxDJysLV5r(URL url, BoxRequest.Methods methods) {
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        this.HISPj7KHQ7 = httpURLConnection;
        httpURLConnection.setRequestMethod(methods.toString());
    }

    public void HISPj7KHQ7(ByteArrayInputStream byteArrayInputStream) {
        HttpURLConnection httpURLConnection = this.HISPj7KHQ7;
        httpURLConnection.setDoOutput(true);
        OutputStream outputStream = httpURLConnection.getOutputStream();
        while (true) {
            int read = byteArrayInputStream.read();
            if (read != -1) {
                outputStream.write(read);
            } else {
                outputStream.close();
                return;
            }
        }
    }
}
