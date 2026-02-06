package com.bytedance.sdk.component.vDE.Is.Is.Is;

import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;

public class bTR extends InputStream {
    InputStream Is;
    HttpURLConnection vDE;

    public bTR(InputStream inputStream, HttpURLConnection httpURLConnection) {
        this.Is = inputStream;
        this.vDE = httpURLConnection;
    }

    public int available() throws IOException {
        InputStream inputStream = this.Is;
        if (inputStream != null) {
            return inputStream.available();
        }
        return 0;
    }

    public void close() throws IOException {
        InputStream inputStream = this.Is;
        if (inputStream != null) {
            inputStream.close();
            this.Is = null;
        }
        HttpURLConnection httpURLConnection = this.vDE;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
            this.vDE = null;
        }
    }

    public synchronized void mark(int i) {
        InputStream inputStream = this.Is;
        if (inputStream != null) {
            inputStream.mark(i);
        }
    }

    public boolean markSupported() {
        InputStream inputStream = this.Is;
        if (inputStream != null) {
            return inputStream.markSupported();
        }
        return false;
    }

    public int read() throws IOException {
        InputStream inputStream = this.Is;
        if (inputStream != null) {
            return inputStream.read();
        }
        return 0;
    }

    public void reset() throws IOException {
        InputStream inputStream = this.Is;
        if (inputStream != null) {
            inputStream.reset();
        }
    }

    public long skip(long j) throws IOException {
        InputStream inputStream = this.Is;
        if (inputStream != null) {
            return inputStream.skip(j);
        }
        return 0;
    }

    public int read(byte[] bArr) throws IOException {
        InputStream inputStream = this.Is;
        if (inputStream != null) {
            return inputStream.read(bArr);
        }
        return 0;
    }

    public int read(byte[] bArr, int i, int i2) throws IOException {
        InputStream inputStream = this.Is;
        if (inputStream != null) {
            return inputStream.read(bArr, i, i2);
        }
        return 0;
    }
}
