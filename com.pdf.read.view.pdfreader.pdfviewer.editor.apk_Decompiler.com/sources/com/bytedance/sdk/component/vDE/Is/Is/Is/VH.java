package com.bytedance.sdk.component.vDE.Is.Is.Is;

import com.bytedance.sdk.component.vDE.Is.sWS;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;

public class VH extends sWS {
    HttpURLConnection Is;
    InputStream vDE;

    public VH(HttpURLConnection httpURLConnection) throws IOException {
        this.Is = httpURLConnection;
        this.vDE = new bTR(httpURLConnection.getInputStream(), httpURLConnection);
    }

    public byte[] EM() {
        try {
            byte[] bArr = new byte[1024];
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            while (true) {
                int read = this.vDE.read(bArr);
                if (read == -1) {
                    return byteArrayOutputStream.toByteArray();
                }
                byteArrayOutputStream.write(bArr, 0, read);
            }
        } catch (Exception unused) {
            return new byte[0];
        }
    }

    public InputStream Eq() {
        return this.vDE;
    }

    public long Is() {
        try {
            return (long) this.Is.getContentLength();
        } catch (Exception unused) {
            return 0;
        }
    }

    public void close() {
        try {
            this.vDE.close();
            this.Is.disconnect();
        } catch (Exception unused) {
        }
    }

    public com.bytedance.sdk.component.vDE.Is.VH eV() {
        if (this.Is.getContentType() != null) {
            return com.bytedance.sdk.component.vDE.Is.VH.Is(this.Is.getContentType());
        }
        return null;
    }

    public String vDE() {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(this.vDE));
            StringBuffer stringBuffer = new StringBuffer();
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine != null) {
                    stringBuffer.append(readLine + "\n");
                } else {
                    String stringBuffer2 = stringBuffer.toString();
                    close();
                    return stringBuffer2;
                }
            }
        } catch (Exception unused) {
            return "";
        }
    }

    public VH(HttpURLConnection httpURLConnection, InputStream inputStream) {
        this.Is = httpURLConnection;
        this.vDE = new bTR(inputStream, httpURLConnection);
    }
}
