package oOOO0O0O.o00o00o;

import android.content.Context;
import java.io.InputStream;
import java.util.zip.GZIPInputStream;

/* renamed from: oOOO0O0O.o00o00o.OooO0O0  reason: case insensitive filesystem */
public final class C2728OooO0O0 {
    private Context mContext;

    public C2728OooO0O0(Context context) {
        this.mContext = context;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:155:0x02be, code lost:
        if (r5.equals("js") == false) goto L_0x002d;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String HISPj7KHQ7(java.lang.String r5) {
        /*
            r0 = 1
            r1 = -1
            r2 = 46
            r3 = 0
            if (r5 != 0) goto L_0x0009
            goto L_0x032f
        L_0x0009:
            java.lang.String r4 = java.net.URLConnection.guessContentTypeFromName(r5)
            if (r4 == 0) goto L_0x0012
            r3 = r4
            goto L_0x032f
        L_0x0012:
            int r4 = r5.lastIndexOf(r2)
            if (r4 != r1) goto L_0x001a
            goto L_0x032f
        L_0x001a:
            int r4 = r4 + r0
            java.lang.String r5 = r5.substring(r4)
            java.lang.String r5 = r5.toLowerCase()
            r5.getClass()
            int r4 = r5.hashCode()
            switch(r4) {
                case 3315: goto L_0x02c2;
                case 3401: goto L_0x02b8;
                case 97669: goto L_0x02ac;
                case 98819: goto L_0x02a0;
                case 102340: goto L_0x0294;
                case 103649: goto L_0x0288;
                case 104085: goto L_0x027c;
                case 105441: goto L_0x0270;
                case 106458: goto L_0x0263;
                case 106479: goto L_0x0255;
                case 108089: goto L_0x0247;
                case 108150: goto L_0x0239;
                case 108272: goto L_0x022b;
                case 108273: goto L_0x021d;
                case 108324: goto L_0x020f;
                case 109961: goto L_0x0201;
                case 109967: goto L_0x01f3;
                case 109973: goto L_0x01e5;
                case 109982: goto L_0x01d7;
                case 110834: goto L_0x01c9;
                case 111030: goto L_0x01bb;
                case 111145: goto L_0x01ad;
                case 114276: goto L_0x019f;
                case 114791: goto L_0x0191;
                case 114833: goto L_0x0183;
                case 117484: goto L_0x0175;
                case 118660: goto L_0x0167;
                case 118807: goto L_0x0159;
                case 120609: goto L_0x014b;
                case 3000872: goto L_0x013d;
                case 3145576: goto L_0x012f;
                case 3213227: goto L_0x0121;
                case 3259225: goto L_0x0113;
                case 3268712: goto L_0x0105;
                case 3271912: goto L_0x00f7;
                case 3358085: goto L_0x00e9;
                case 3418175: goto L_0x00db;
                case 3529614: goto L_0x00cd;
                case 3542678: goto L_0x00bf;
                case 3559925: goto L_0x00b1;
                case 3642020: goto L_0x00a4;
                case 3645337: goto L_0x0097;
                case 3645340: goto L_0x008a;
                case 3655064: goto L_0x007d;
                case 3678569: goto L_0x0070;
                case 96488848: goto L_0x0063;
                case 103877016: goto L_0x0057;
                case 106703064: goto L_0x004a;
                case 109418142: goto L_0x003d;
                case 114035747: goto L_0x0030;
                default: goto L_0x002d;
            }
        L_0x002d:
            r0 = r1
            goto L_0x02cd
        L_0x0030:
            java.lang.String r0 = "xhtml"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L_0x0039
            goto L_0x002d
        L_0x0039:
            r0 = 49
            goto L_0x02cd
        L_0x003d:
            java.lang.String r0 = "shtml"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L_0x0046
            goto L_0x002d
        L_0x0046:
            r0 = 48
            goto L_0x02cd
        L_0x004a:
            java.lang.String r0 = "pjpeg"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L_0x0053
            goto L_0x002d
        L_0x0053:
            r0 = 47
            goto L_0x02cd
        L_0x0057:
            java.lang.String r0 = "mhtml"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L_0x0060
            goto L_0x002d
        L_0x0060:
            r0 = r2
            goto L_0x02cd
        L_0x0063:
            java.lang.String r0 = "ehtml"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L_0x006c
            goto L_0x002d
        L_0x006c:
            r0 = 45
            goto L_0x02cd
        L_0x0070:
            java.lang.String r0 = "xhtm"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L_0x0079
            goto L_0x002d
        L_0x0079:
            r0 = 44
            goto L_0x02cd
        L_0x007d:
            java.lang.String r0 = "woff"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L_0x0086
            goto L_0x002d
        L_0x0086:
            r0 = 43
            goto L_0x02cd
        L_0x008a:
            java.lang.String r0 = "webp"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L_0x0093
            goto L_0x002d
        L_0x0093:
            r0 = 42
            goto L_0x02cd
        L_0x0097:
            java.lang.String r0 = "webm"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L_0x00a0
            goto L_0x002d
        L_0x00a0:
            r0 = 41
            goto L_0x02cd
        L_0x00a4:
            java.lang.String r0 = "wasm"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L_0x00ad
            goto L_0x002d
        L_0x00ad:
            r0 = 40
            goto L_0x02cd
        L_0x00b1:
            java.lang.String r0 = "tiff"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L_0x00bb
            goto L_0x002d
        L_0x00bb:
            r0 = 39
            goto L_0x02cd
        L_0x00bf:
            java.lang.String r0 = "svgz"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L_0x00c9
            goto L_0x002d
        L_0x00c9:
            r0 = 38
            goto L_0x02cd
        L_0x00cd:
            java.lang.String r0 = "shtm"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L_0x00d7
            goto L_0x002d
        L_0x00d7:
            r0 = 37
            goto L_0x02cd
        L_0x00db:
            java.lang.String r0 = "opus"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L_0x00e5
            goto L_0x002d
        L_0x00e5:
            r0 = 36
            goto L_0x02cd
        L_0x00e9:
            java.lang.String r0 = "mpeg"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L_0x00f3
            goto L_0x002d
        L_0x00f3:
            r0 = 35
            goto L_0x02cd
        L_0x00f7:
            java.lang.String r0 = "json"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L_0x0101
            goto L_0x002d
        L_0x0101:
            r0 = 34
            goto L_0x02cd
        L_0x0105:
            java.lang.String r0 = "jpeg"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L_0x010f
            goto L_0x002d
        L_0x010f:
            r0 = 33
            goto L_0x02cd
        L_0x0113:
            java.lang.String r0 = "jfif"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L_0x011d
            goto L_0x002d
        L_0x011d:
            r0 = 32
            goto L_0x02cd
        L_0x0121:
            java.lang.String r0 = "html"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L_0x012b
            goto L_0x002d
        L_0x012b:
            r0 = 31
            goto L_0x02cd
        L_0x012f:
            java.lang.String r0 = "flac"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L_0x0139
            goto L_0x002d
        L_0x0139:
            r0 = 30
            goto L_0x02cd
        L_0x013d:
            java.lang.String r0 = "apng"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L_0x0147
            goto L_0x002d
        L_0x0147:
            r0 = 29
            goto L_0x02cd
        L_0x014b:
            java.lang.String r0 = "zip"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L_0x0155
            goto L_0x002d
        L_0x0155:
            r0 = 28
            goto L_0x02cd
        L_0x0159:
            java.lang.String r0 = "xml"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L_0x0163
            goto L_0x002d
        L_0x0163:
            r0 = 27
            goto L_0x02cd
        L_0x0167:
            java.lang.String r0 = "xht"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L_0x0171
            goto L_0x002d
        L_0x0171:
            r0 = 26
            goto L_0x02cd
        L_0x0175:
            java.lang.String r0 = "wav"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L_0x017f
            goto L_0x002d
        L_0x017f:
            r0 = 25
            goto L_0x02cd
        L_0x0183:
            java.lang.String r0 = "tif"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L_0x018d
            goto L_0x002d
        L_0x018d:
            r0 = 24
            goto L_0x02cd
        L_0x0191:
            java.lang.String r0 = "tgz"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L_0x019b
            goto L_0x002d
        L_0x019b:
            r0 = 23
            goto L_0x02cd
        L_0x019f:
            java.lang.String r0 = "svg"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L_0x01a9
            goto L_0x002d
        L_0x01a9:
            r0 = 22
            goto L_0x02cd
        L_0x01ad:
            java.lang.String r0 = "png"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L_0x01b7
            goto L_0x002d
        L_0x01b7:
            r0 = 21
            goto L_0x02cd
        L_0x01bb:
            java.lang.String r0 = "pjp"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L_0x01c5
            goto L_0x002d
        L_0x01c5:
            r0 = 20
            goto L_0x02cd
        L_0x01c9:
            java.lang.String r0 = "pdf"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L_0x01d3
            goto L_0x002d
        L_0x01d3:
            r0 = 19
            goto L_0x02cd
        L_0x01d7:
            java.lang.String r0 = "ogv"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L_0x01e1
            goto L_0x002d
        L_0x01e1:
            r0 = 18
            goto L_0x02cd
        L_0x01e5:
            java.lang.String r0 = "ogm"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L_0x01ef
            goto L_0x002d
        L_0x01ef:
            r0 = 17
            goto L_0x02cd
        L_0x01f3:
            java.lang.String r0 = "ogg"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L_0x01fd
            goto L_0x002d
        L_0x01fd:
            r0 = 16
            goto L_0x02cd
        L_0x0201:
            java.lang.String r0 = "oga"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L_0x020b
            goto L_0x002d
        L_0x020b:
            r0 = 15
            goto L_0x02cd
        L_0x020f:
            java.lang.String r0 = "mpg"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L_0x0219
            goto L_0x002d
        L_0x0219:
            r0 = 14
            goto L_0x02cd
        L_0x021d:
            java.lang.String r0 = "mp4"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L_0x0227
            goto L_0x002d
        L_0x0227:
            r0 = 13
            goto L_0x02cd
        L_0x022b:
            java.lang.String r0 = "mp3"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L_0x0235
            goto L_0x002d
        L_0x0235:
            r0 = 12
            goto L_0x02cd
        L_0x0239:
            java.lang.String r0 = "mjs"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L_0x0243
            goto L_0x002d
        L_0x0243:
            r0 = 11
            goto L_0x02cd
        L_0x0247:
            java.lang.String r0 = "mht"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L_0x0251
            goto L_0x002d
        L_0x0251:
            r0 = 10
            goto L_0x02cd
        L_0x0255:
            java.lang.String r0 = "m4v"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L_0x025f
            goto L_0x002d
        L_0x025f:
            r0 = 9
            goto L_0x02cd
        L_0x0263:
            java.lang.String r0 = "m4a"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L_0x026d
            goto L_0x002d
        L_0x026d:
            r0 = 8
            goto L_0x02cd
        L_0x0270:
            java.lang.String r0 = "jpg"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L_0x027a
            goto L_0x002d
        L_0x027a:
            r0 = 7
            goto L_0x02cd
        L_0x027c:
            java.lang.String r0 = "ico"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L_0x0286
            goto L_0x002d
        L_0x0286:
            r0 = 6
            goto L_0x02cd
        L_0x0288:
            java.lang.String r0 = "htm"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L_0x0292
            goto L_0x002d
        L_0x0292:
            r0 = 5
            goto L_0x02cd
        L_0x0294:
            java.lang.String r0 = "gif"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L_0x029e
            goto L_0x002d
        L_0x029e:
            r0 = 4
            goto L_0x02cd
        L_0x02a0:
            java.lang.String r0 = "css"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L_0x02aa
            goto L_0x002d
        L_0x02aa:
            r0 = 3
            goto L_0x02cd
        L_0x02ac:
            java.lang.String r0 = "bmp"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L_0x02b6
            goto L_0x002d
        L_0x02b6:
            r0 = 2
            goto L_0x02cd
        L_0x02b8:
            java.lang.String r2 = "js"
            boolean r5 = r5.equals(r2)
            if (r5 != 0) goto L_0x02cd
            goto L_0x002d
        L_0x02c2:
            java.lang.String r0 = "gz"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L_0x02cc
            goto L_0x002d
        L_0x02cc:
            r0 = 0
        L_0x02cd:
            switch(r0) {
                case 0: goto L_0x032d;
                case 1: goto L_0x032a;
                case 2: goto L_0x0327;
                case 3: goto L_0x0324;
                case 4: goto L_0x0321;
                case 5: goto L_0x031e;
                case 6: goto L_0x031b;
                case 7: goto L_0x0318;
                case 8: goto L_0x0315;
                case 9: goto L_0x0312;
                case 10: goto L_0x030f;
                case 11: goto L_0x032a;
                case 12: goto L_0x030c;
                case 13: goto L_0x0312;
                case 14: goto L_0x0309;
                case 15: goto L_0x0306;
                case 16: goto L_0x0306;
                case 17: goto L_0x0303;
                case 18: goto L_0x0303;
                case 19: goto L_0x0300;
                case 20: goto L_0x0318;
                case 21: goto L_0x02fd;
                case 22: goto L_0x02fa;
                case 23: goto L_0x032d;
                case 24: goto L_0x02f7;
                case 25: goto L_0x02f4;
                case 26: goto L_0x02f1;
                case 27: goto L_0x02ee;
                case 28: goto L_0x02eb;
                case 29: goto L_0x02e8;
                case 30: goto L_0x02e5;
                case 31: goto L_0x031e;
                case 32: goto L_0x0318;
                case 33: goto L_0x0318;
                case 34: goto L_0x02e2;
                case 35: goto L_0x0309;
                case 36: goto L_0x0306;
                case 37: goto L_0x031e;
                case 38: goto L_0x02fa;
                case 39: goto L_0x02f7;
                case 40: goto L_0x02de;
                case 41: goto L_0x02da;
                case 42: goto L_0x02d6;
                case 43: goto L_0x02d2;
                case 44: goto L_0x02f1;
                case 45: goto L_0x031e;
                case 46: goto L_0x030f;
                case 47: goto L_0x0318;
                case 48: goto L_0x031e;
                case 49: goto L_0x02f1;
                default: goto L_0x02d0;
            }
        L_0x02d0:
            goto L_0x032f
        L_0x02d2:
            java.lang.String r3 = "application/font-woff"
            goto L_0x032f
        L_0x02d6:
            java.lang.String r3 = "image/webp"
            goto L_0x032f
        L_0x02da:
            java.lang.String r3 = "video/webm"
            goto L_0x032f
        L_0x02de:
            java.lang.String r3 = "application/wasm"
            goto L_0x032f
        L_0x02e2:
            java.lang.String r3 = "application/json"
            goto L_0x032f
        L_0x02e5:
            java.lang.String r3 = "audio/flac"
            goto L_0x032f
        L_0x02e8:
            java.lang.String r3 = "image/apng"
            goto L_0x032f
        L_0x02eb:
            java.lang.String r3 = "application/zip"
            goto L_0x032f
        L_0x02ee:
            java.lang.String r3 = "text/xml"
            goto L_0x032f
        L_0x02f1:
            java.lang.String r3 = "application/xhtml+xml"
            goto L_0x032f
        L_0x02f4:
            java.lang.String r3 = "audio/wav"
            goto L_0x032f
        L_0x02f7:
            java.lang.String r3 = "image/tiff"
            goto L_0x032f
        L_0x02fa:
            java.lang.String r3 = "image/svg+xml"
            goto L_0x032f
        L_0x02fd:
            java.lang.String r3 = "image/png"
            goto L_0x032f
        L_0x0300:
            java.lang.String r3 = "application/pdf"
            goto L_0x032f
        L_0x0303:
            java.lang.String r3 = "video/ogg"
            goto L_0x032f
        L_0x0306:
            java.lang.String r3 = "audio/ogg"
            goto L_0x032f
        L_0x0309:
            java.lang.String r3 = "video/mpeg"
            goto L_0x032f
        L_0x030c:
            java.lang.String r3 = "audio/mpeg"
            goto L_0x032f
        L_0x030f:
            java.lang.String r3 = "multipart/related"
            goto L_0x032f
        L_0x0312:
            java.lang.String r3 = "video/mp4"
            goto L_0x032f
        L_0x0315:
            java.lang.String r3 = "audio/x-m4a"
            goto L_0x032f
        L_0x0318:
            java.lang.String r3 = "image/jpeg"
            goto L_0x032f
        L_0x031b:
            java.lang.String r3 = "image/x-icon"
            goto L_0x032f
        L_0x031e:
            java.lang.String r3 = "text/html"
            goto L_0x032f
        L_0x0321:
            java.lang.String r3 = "image/gif"
            goto L_0x032f
        L_0x0324:
            java.lang.String r3 = "text/css"
            goto L_0x032f
        L_0x0327:
            java.lang.String r3 = "image/bmp"
            goto L_0x032f
        L_0x032a:
            java.lang.String r3 = "application/javascript"
            goto L_0x032f
        L_0x032d:
            java.lang.String r3 = "application/gzip"
        L_0x032f:
            if (r3 != 0) goto L_0x0333
            java.lang.String r3 = "text/plain"
        L_0x0333:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00o00o.C2728OooO0O0.HISPj7KHQ7(java.lang.String):java.lang.String");
    }

    public final InputStream Wja3o2vx62(String str) {
        if (str.length() > 1 && str.charAt(0) == '/') {
            str = str.substring(1);
        }
        InputStream open = this.mContext.getAssets().open(str, 2);
        return str.endsWith(".svgz") ? new GZIPInputStream(open) : open;
    }
}
