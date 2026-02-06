package com.bytedance.adsdk.vDE.EM;

import com.ironsource.ko;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;

public class vDE implements rJU {
    public EM Is(String str) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        httpURLConnection.setRequestMethod(ko.a);
        httpURLConnection.connect();
        return new Is(httpURLConnection);
    }
}
