package oOOO0O0O.o00oOooO;

import coil.network.HISPj7KHQ7;
import com.mbridge.msdk.foundation.download.Command;
import java.util.Date;
import oOOO0O0O.o00oOoOO.C3167R7N8DF4OVS;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import okhttp3.Headers;
import okhttp3.Request;

/* renamed from: oOOO0O0O.o00oOooO.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C3207HISPj7KHQ7 {
    private int ageSeconds = -1;
    private final HISPj7KHQ7 cacheResponse;
    private String etag;
    private Date expires;
    private Date lastModified;
    private String lastModifiedString;
    private long receivedResponseMillis;
    private final Request request;
    private long sentRequestMillis;
    private Date servedDate;
    private String servedDateString;

    public C3207HISPj7KHQ7(Request request2, HISPj7KHQ7 hISPj7KHQ7) {
        int i;
        this.request = request2;
        this.cacheResponse = hISPj7KHQ7;
        if (hISPj7KHQ7 != null) {
            this.sentRequestMillis = hISPj7KHQ7.BsUTWEAMAI();
            this.receivedResponseMillis = hISPj7KHQ7.eyd3OXAZgV();
            Headers DxDJysLV5r = hISPj7KHQ7.DxDJysLV5r();
            int size = DxDJysLV5r.size();
            for (int i2 = 0; i2 < size; i2++) {
                String name = DxDJysLV5r.name(i2);
                if (C8337OooOOo0.o00Oo0(name, "Date", true)) {
                    this.servedDate = DxDJysLV5r.getDate("Date");
                    this.servedDateString = DxDJysLV5r.value(i2);
                } else if (C8337OooOOo0.o00Oo0(name, "Expires", true)) {
                    this.expires = DxDJysLV5r.getDate("Expires");
                } else if (C8337OooOOo0.o00Oo0(name, "Last-Modified", true)) {
                    this.lastModified = DxDJysLV5r.getDate("Last-Modified");
                    this.lastModifiedString = DxDJysLV5r.value(i2);
                } else if (C8337OooOOo0.o00Oo0(name, Command.HTTP_HEADER_ETAG, true)) {
                    this.etag = DxDJysLV5r.value(i2);
                } else if (C8337OooOOo0.o00Oo0(name, "Age", true)) {
                    String value = DxDJysLV5r.value(i2);
                    int i3 = C3167R7N8DF4OVS.HISPj7KHQ7;
                    Long o0OOO0o = C8337OooOOo0.o0OOO0o(value);
                    if (o0OOO0o != null) {
                        long longValue = o0OOO0o.longValue();
                        i = longValue > 2147483647L ? Integer.MAX_VALUE : longValue < 0 ? 0 : (int) longValue;
                    } else {
                        i = -1;
                    }
                    this.ageSeconds = i;
                }
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:39:0x00db, code lost:
        if (r2 > 0) goto L_0x010d;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.o00oOooO.C3209Wja3o2vx62 HISPj7KHQ7() {
        /*
            r17 = this;
            r0 = r17
            coil.network.HISPj7KHQ7 r1 = r0.cacheResponse
            r2 = 0
            if (r1 != 0) goto L_0x000f
            oOOO0O0O.o00oOooO.Wja3o2vx62 r1 = new oOOO0O0O.o00oOooO.Wja3o2vx62
            okhttp3.Request r3 = r0.request
            r1.<init>(r3, r2)
            return r1
        L_0x000f:
            okhttp3.Request r1 = r0.request
            boolean r1 = r1.isHttps()
            if (r1 == 0) goto L_0x0027
            coil.network.HISPj7KHQ7 r1 = r0.cacheResponse
            boolean r1 = r1.R7N8DF4OVS()
            if (r1 != 0) goto L_0x0027
            oOOO0O0O.o00oOooO.Wja3o2vx62 r1 = new oOOO0O0O.o00oOooO.Wja3o2vx62
            okhttp3.Request r3 = r0.request
            r1.<init>(r3, r2)
            return r1
        L_0x0027:
            coil.network.HISPj7KHQ7 r1 = r0.cacheResponse
            okhttp3.CacheControl r1 = r1.HISPj7KHQ7()
            okhttp3.Request r3 = r0.request
            coil.network.HISPj7KHQ7 r4 = r0.cacheResponse
            okhttp3.CacheControl r3 = r3.cacheControl()
            boolean r3 = r3.noStore()
            if (r3 != 0) goto L_0x01a2
            okhttp3.CacheControl r3 = r4.HISPj7KHQ7()
            boolean r3 = r3.noStore()
            if (r3 != 0) goto L_0x01a2
            okhttp3.Headers r3 = r4.DxDJysLV5r()
            java.lang.String r4 = "Vary"
            java.lang.String r3 = r3.get(r4)
            java.lang.String r4 = "*"
            boolean r3 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r3, r4)
            if (r3 != 0) goto L_0x01a2
            okhttp3.Request r3 = r0.request
            okhttp3.CacheControl r3 = r3.cacheControl()
            boolean r4 = r3.noCache()
            if (r4 != 0) goto L_0x0199
            okhttp3.Request r4 = r0.request
            java.lang.String r5 = "If-Modified-Since"
            java.lang.String r6 = r4.header(r5)
            if (r6 != 0) goto L_0x0199
            java.lang.String r6 = "If-None-Match"
            java.lang.String r4 = r4.header(r6)
            if (r4 == 0) goto L_0x0077
            goto L_0x0199
        L_0x0077:
            java.util.Date r4 = r0.servedDate
            r7 = 0
            if (r4 == 0) goto L_0x0089
            long r9 = r0.receivedResponseMillis
            long r11 = r4.getTime()
            long r9 = r9 - r11
            long r9 = java.lang.Math.max(r7, r9)
            goto L_0x008a
        L_0x0089:
            r9 = r7
        L_0x008a:
            int r4 = r0.ageSeconds
            r11 = -1
            if (r4 == r11) goto L_0x009a
            java.util.concurrent.TimeUnit r12 = java.util.concurrent.TimeUnit.SECONDS
            long r13 = (long) r4
            long r12 = r12.toMillis(r13)
            long r9 = java.lang.Math.max(r9, r12)
        L_0x009a:
            long r12 = r0.receivedResponseMillis
            long r14 = r0.sentRequestMillis
            long r12 = r12 - r14
            long r14 = coil.util.Wja3o2vx62.HISPj7KHQ7()
            r16 = r3
            long r2 = r0.receivedResponseMillis
            long r14 = r14 - r2
            long r9 = r9 + r12
            long r9 = r9 + r14
            coil.network.HISPj7KHQ7 r2 = r0.cacheResponse
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r2)
            okhttp3.CacheControl r2 = r2.HISPj7KHQ7()
            int r3 = r2.maxAgeSeconds()
            if (r3 == r11) goto L_0x00c5
            java.util.concurrent.TimeUnit r3 = java.util.concurrent.TimeUnit.SECONDS
            int r2 = r2.maxAgeSeconds()
            long r12 = (long) r2
            long r2 = r3.toMillis(r12)
            goto L_0x010d
        L_0x00c5:
            java.util.Date r2 = r0.expires
            if (r2 == 0) goto L_0x00de
            java.util.Date r3 = r0.servedDate
            if (r3 == 0) goto L_0x00d2
            long r12 = r3.getTime()
            goto L_0x00d4
        L_0x00d2:
            long r12 = r0.receivedResponseMillis
        L_0x00d4:
            long r2 = r2.getTime()
            long r2 = r2 - r12
            int r12 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            if (r12 <= 0) goto L_0x010c
            goto L_0x010d
        L_0x00de:
            java.util.Date r2 = r0.lastModified
            if (r2 == 0) goto L_0x010c
            okhttp3.Request r2 = r0.request
            okhttp3.HttpUrl r2 = r2.url()
            java.lang.String r2 = r2.query()
            if (r2 != 0) goto L_0x010c
            java.util.Date r2 = r0.servedDate
            if (r2 == 0) goto L_0x00f7
            long r2 = r2.getTime()
            goto L_0x00f9
        L_0x00f7:
            long r2 = r0.sentRequestMillis
        L_0x00f9:
            java.util.Date r12 = r0.lastModified
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r12)
            long r12 = r12.getTime()
            long r2 = r2 - r12
            int r12 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            if (r12 <= 0) goto L_0x010c
            r12 = 10
            long r12 = (long) r12
            long r2 = r2 / r12
            goto L_0x010d
        L_0x010c:
            r2 = r7
        L_0x010d:
            int r12 = r16.maxAgeSeconds()
            if (r12 == r11) goto L_0x0122
            java.util.concurrent.TimeUnit r12 = java.util.concurrent.TimeUnit.SECONDS
            int r13 = r16.maxAgeSeconds()
            long r13 = (long) r13
            long r12 = r12.toMillis(r13)
            long r2 = java.lang.Math.min(r2, r12)
        L_0x0122:
            int r12 = r16.minFreshSeconds()
            if (r12 == r11) goto L_0x0134
            java.util.concurrent.TimeUnit r12 = java.util.concurrent.TimeUnit.SECONDS
            int r13 = r16.minFreshSeconds()
            long r13 = (long) r13
            long r12 = r12.toMillis(r13)
            goto L_0x0135
        L_0x0134:
            r12 = r7
        L_0x0135:
            boolean r14 = r1.mustRevalidate()
            if (r14 != 0) goto L_0x014c
            int r14 = r16.maxStaleSeconds()
            if (r14 == r11) goto L_0x014c
            java.util.concurrent.TimeUnit r7 = java.util.concurrent.TimeUnit.SECONDS
            int r8 = r16.maxStaleSeconds()
            long r14 = (long) r8
            long r7 = r7.toMillis(r14)
        L_0x014c:
            boolean r1 = r1.noCache()
            if (r1 != 0) goto L_0x0161
            long r9 = r9 + r12
            long r2 = r2 + r7
            int r1 = (r9 > r2 ? 1 : (r9 == r2 ? 0 : -1))
            if (r1 >= 0) goto L_0x0161
            oOOO0O0O.o00oOooO.Wja3o2vx62 r1 = new oOOO0O0O.o00oOooO.Wja3o2vx62
            coil.network.HISPj7KHQ7 r2 = r0.cacheResponse
            r3 = 0
            r1.<init>(r3, r2)
            return r1
        L_0x0161:
            java.lang.String r1 = r0.etag
            if (r1 == 0) goto L_0x0167
            r5 = r6
            goto L_0x017a
        L_0x0167:
            java.util.Date r1 = r0.lastModified
            if (r1 == 0) goto L_0x0171
            java.lang.String r1 = r0.lastModifiedString
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r1)
            goto L_0x017a
        L_0x0171:
            java.util.Date r1 = r0.servedDate
            if (r1 == 0) goto L_0x0190
            java.lang.String r1 = r0.servedDateString
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r1)
        L_0x017a:
            okhttp3.Request r2 = r0.request
            okhttp3.Request$Builder r2 = r2.newBuilder()
            okhttp3.Request$Builder r1 = r2.addHeader(r5, r1)
            okhttp3.Request r1 = r1.build()
            oOOO0O0O.o00oOooO.Wja3o2vx62 r2 = new oOOO0O0O.o00oOooO.Wja3o2vx62
            coil.network.HISPj7KHQ7 r3 = r0.cacheResponse
            r2.<init>(r1, r3)
            return r2
        L_0x0190:
            oOOO0O0O.o00oOooO.Wja3o2vx62 r1 = new oOOO0O0O.o00oOooO.Wja3o2vx62
            okhttp3.Request r2 = r0.request
            r3 = 0
            r1.<init>(r2, r3)
            return r1
        L_0x0199:
            r3 = r2
            oOOO0O0O.o00oOooO.Wja3o2vx62 r1 = new oOOO0O0O.o00oOooO.Wja3o2vx62
            okhttp3.Request r2 = r0.request
            r1.<init>(r2, r3)
            return r1
        L_0x01a2:
            r3 = r2
            oOOO0O0O.o00oOooO.Wja3o2vx62 r1 = new oOOO0O0O.o00oOooO.Wja3o2vx62
            okhttp3.Request r2 = r0.request
            r1.<init>(r2, r3)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00oOooO.C3207HISPj7KHQ7.HISPj7KHQ7():oOOO0O0O.o00oOooO.Wja3o2vx62");
    }
}
