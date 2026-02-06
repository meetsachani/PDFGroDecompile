package com.facebook.internal;

import com.facebook.LoggingBehavior;
import com.facebook.internal.Logger;
import java.io.BufferedInputStream;
import java.io.IOException;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.eyd3OXAZgV;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

/* renamed from: com.facebook.internal.OooO0o0  reason: case insensitive filesystem */
public abstract class C3564OooO0o0 {
    private static final int HEADER_VERSION = 0;

    public static JSONObject HISPj7KHQ7(BufferedInputStream bufferedInputStream) {
        if (bufferedInputStream.read() != 0) {
            return null;
        }
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < 3; i3++) {
            int read = bufferedInputStream.read();
            if (read == -1) {
                Logger.Companion companion = Logger.Companion;
                LoggingBehavior loggingBehavior = LoggingBehavior.CACHE;
                String tag = FileLruCache.Companion.getTAG();
                C8255OooO0o0.OooOO0o(tag, "TAG");
                companion.log(loggingBehavior, tag, "readHeader: stream.read returned -1 while reading header size");
                return null;
            }
            i2 = (i2 << 8) + (read & 255);
        }
        byte[] bArr = new byte[i2];
        while (i < i2) {
            int read2 = bufferedInputStream.read(bArr, i, i2 - i);
            if (read2 < 1) {
                Logger.Companion companion2 = Logger.Companion;
                LoggingBehavior loggingBehavior2 = LoggingBehavior.CACHE;
                String tag2 = FileLruCache.Companion.getTAG();
                C8255OooO0o0.OooOO0o(tag2, "TAG");
                companion2.log(loggingBehavior2, tag2, "readHeader: stream.read stopped at " + Integer.valueOf(i) + " when expected " + i2);
                return null;
            }
            i += read2;
        }
        try {
            Object nextValue = new JSONTokener(new String(bArr, eyd3OXAZgV.HISPj7KHQ7)).nextValue();
            if (nextValue instanceof JSONObject) {
                return (JSONObject) nextValue;
            }
            Logger.Companion companion3 = Logger.Companion;
            LoggingBehavior loggingBehavior3 = LoggingBehavior.CACHE;
            String tag3 = FileLruCache.Companion.getTAG();
            C8255OooO0o0.OooOO0o(tag3, "TAG");
            companion3.log(loggingBehavior3, tag3, "readHeader: expected JSONObject, got " + nextValue.getClass().getCanonicalName());
            return null;
        } catch (JSONException e) {
            throw new IOException(e.getMessage());
        }
    }
}
