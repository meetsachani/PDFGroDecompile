package oOOO0O0O.o0O00Ooo;

import android.app.Activity;
import android.content.res.AssetFileDescriptor;
import android.graphics.Bitmap;
import android.media.MediaExtractor;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Base64;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import oOOO0O0O.o0O00OO.C3627OooOoo;
import oOOO0O0O.o0O00o.C3714Wja3o2vx62;
import oOOO0O0O.o0O00o00.OooO0O0;
import oOOO0O0O.o0O00o0o.C3721OooO;
import oOOO0O0O.o0O00o0o.C3745Oooo00O;
import oOOO0O0O.o0O00o0o.C3746Oooo00o;
import oOOO0O0O.o0O0O0Oo.C3755OooO0oO;
import oOOO0O0O.o0O0O0Oo.OooO;
import oOOO0O0O.o0O0O0Oo.OyIbF7L6XB;
import oOOO0O0O.o0O0O0Oo.SJowARcXwM;
import oOOO0O0O.o0O0OO.C3780DxDJysLV5r;
import oOOO0O0O.o0O0OO.C3781HISPj7KHQ7;
import oOOO0O0O.o0O0OO0O.Wja3o2vx62;
import oOOO0O0O.o0O0o00o.DxDJysLV5r;
import oOOO0O0O.o0O0o00o.eyd3OXAZgV;
import oOOO0O0O.o0O0o0Oo.C3845Wja3o2vx62;
import oOOO0O0O.o0O0oo0o.C3947DxDJysLV5r;
import oOOO0O0O.o0OOo0oO.C4317OooO0o0;
import oOOO0O0O.o0OOo0oO.C4319OooO0oo;
import oOOO0O0O.o0OOo0oO.C4333OooOo0O;
import oOOO0O0O.o0OOo0oO.C4336OooOoO0;
import oOOO0O0O.o0OOo0oO.C4346eyd3OXAZgV;
import oOOO0O0O.o0OoO00O.C4731SJowARcXwM;
import oOOO0O0O.o0oO0O0o.C4809R7N8DF4OVS;

/* renamed from: oOOO0O0O.o0O00Ooo.cWbN6pumKk  reason: case insensitive filesystem */
public final class C3711cWbN6pumKk implements C3655BsUTWEAMAI, C3682OooOooo, C3661OooO0OO, C3669OooOOOo, C3721OooO, C3746Oooo00o, OyIbF7L6XB, SJowARcXwM, OooO, C3755OooO0oO, C3780DxDJysLV5r, C3781HISPj7KHQ7, DxDJysLV5r, C3845Wja3o2vx62, C3947DxDJysLV5r, C4346eyd3OXAZgV, C4319OooO0oo {
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C3711cWbN6pumKk(int i) {
        this.o0000OO0 = i;
    }

    public static HttpURLConnection OooOO0O(String str) {
        return (HttpURLConnection) new URL(str).openConnection();
    }

    /* JADX WARNING: type inference failed for: r3v15, types: [oOOO0O0O.o0OOO0OO.HISPj7KHQ7, java.lang.Object] */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x007b A[SYNTHETIC, Splitter:B:45:0x007b] */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x0081 A[Catch:{ MalformedURLException -> 0x0027, ProtocolException -> 0x0024, IllegalStateException -> 0x0021, IllegalArgumentException -> 0x001e, SecurityException -> 0x001b, NullPointerException -> 0x0018, Exception -> 0x0015 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static oOOO0O0O.o0OOOOOo.C4023Wja3o2vx62 OooOO0o(java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, int r8, int r9, java.lang.String r10) {
        /*
            r0 = 0
            r1 = 0
            java.net.HttpURLConnection r2 = OooOO0O(r3)     // Catch:{ MalformedURLException -> 0x0027, ProtocolException -> 0x0024, IllegalStateException -> 0x0021, IllegalArgumentException -> 0x001e, SecurityException -> 0x001b, NullPointerException -> 0x0018, Exception -> 0x0015 }
            if (r2 != 0) goto L_0x002a
            oOOO0O0O.o0OO0o00.cWbN6pumKk r4 = new oOOO0O0O.o0OO0o00.cWbN6pumKk     // Catch:{ MalformedURLException -> 0x0027, ProtocolException -> 0x0024, IllegalStateException -> 0x0021, IllegalArgumentException -> 0x001e, SecurityException -> 0x001b, NullPointerException -> 0x0018, Exception -> 0x0015 }
            com.five_corp.ad.internal.n r5 = com.five_corp.ad.internal.n.HTTP_URL_CONNECTION_FAILS_TO_OPEN_WITHOUT_EXCEPTION     // Catch:{ MalformedURLException -> 0x0027, ProtocolException -> 0x0024, IllegalStateException -> 0x0021, IllegalArgumentException -> 0x001e, SecurityException -> 0x001b, NullPointerException -> 0x0018, Exception -> 0x0015 }
            r4.<init>(r5, r1, r1)     // Catch:{ MalformedURLException -> 0x0027, ProtocolException -> 0x0024, IllegalStateException -> 0x0021, IllegalArgumentException -> 0x001e, SecurityException -> 0x001b, NullPointerException -> 0x0018, Exception -> 0x0015 }
            oOOO0O0O.o0OOOOOo.Wja3o2vx62 r5 = new oOOO0O0O.o0OOOOOo.Wja3o2vx62     // Catch:{ MalformedURLException -> 0x0027, ProtocolException -> 0x0024, IllegalStateException -> 0x0021, IllegalArgumentException -> 0x001e, SecurityException -> 0x001b, NullPointerException -> 0x0018, Exception -> 0x0015 }
            r5.<init>(r0, r4, r1)     // Catch:{ MalformedURLException -> 0x0027, ProtocolException -> 0x0024, IllegalStateException -> 0x0021, IllegalArgumentException -> 0x001e, SecurityException -> 0x001b, NullPointerException -> 0x0018, Exception -> 0x0015 }
            return r5
        L_0x0015:
            r3 = move-exception
            goto L_0x0094
        L_0x0018:
            r3 = move-exception
            goto L_0x00a3
        L_0x001b:
            r3 = move-exception
            goto L_0x00b2
        L_0x001e:
            r3 = move-exception
            goto L_0x00c1
        L_0x0021:
            r3 = move-exception
            goto L_0x00d0
        L_0x0024:
            r3 = move-exception
            goto L_0x00df
        L_0x0027:
            r4 = move-exception
            goto L_0x00ee
        L_0x002a:
            r2.setUseCaches(r0)     // Catch:{ MalformedURLException -> 0x0027, ProtocolException -> 0x0024, IllegalStateException -> 0x0021, IllegalArgumentException -> 0x001e, SecurityException -> 0x001b, NullPointerException -> 0x0018, Exception -> 0x0015 }
            r2.setConnectTimeout(r8)     // Catch:{ MalformedURLException -> 0x0027, ProtocolException -> 0x0024, IllegalStateException -> 0x0021, IllegalArgumentException -> 0x001e, SecurityException -> 0x001b, NullPointerException -> 0x0018, Exception -> 0x0015 }
            r2.setReadTimeout(r9)     // Catch:{ MalformedURLException -> 0x0027, ProtocolException -> 0x0024, IllegalStateException -> 0x0021, IllegalArgumentException -> 0x001e, SecurityException -> 0x001b, NullPointerException -> 0x0018, Exception -> 0x0015 }
            r2.setRequestMethod(r4)     // Catch:{ MalformedURLException -> 0x0027, ProtocolException -> 0x0024, IllegalStateException -> 0x0021, IllegalArgumentException -> 0x001e, SecurityException -> 0x001b, NullPointerException -> 0x0018, Exception -> 0x0015 }
            if (r6 == 0) goto L_0x003d
            java.lang.String r4 = "Range"
            r2.setRequestProperty(r4, r6)     // Catch:{ MalformedURLException -> 0x0027, ProtocolException -> 0x0024, IllegalStateException -> 0x0021, IllegalArgumentException -> 0x001e, SecurityException -> 0x001b, NullPointerException -> 0x0018, Exception -> 0x0015 }
        L_0x003d:
            if (r7 == 0) goto L_0x0044
            java.lang.String r4 = "Accept-Encoding"
            r2.setRequestProperty(r4, r7)     // Catch:{ MalformedURLException -> 0x0027, ProtocolException -> 0x0024, IllegalStateException -> 0x0021, IllegalArgumentException -> 0x001e, SecurityException -> 0x001b, NullPointerException -> 0x0018, Exception -> 0x0015 }
        L_0x0044:
            if (r10 == 0) goto L_0x004b
            java.lang.String r4 = "Content-Type"
            r2.setRequestProperty(r4, r10)     // Catch:{ MalformedURLException -> 0x0027, ProtocolException -> 0x0024, IllegalStateException -> 0x0021, IllegalArgumentException -> 0x001e, SecurityException -> 0x001b, NullPointerException -> 0x0018, Exception -> 0x0015 }
        L_0x004b:
            r4 = 1
            if (r5 == 0) goto L_0x0085
            r2.setDoOutput(r4)     // Catch:{ MalformedURLException -> 0x0027, ProtocolException -> 0x0024, IllegalStateException -> 0x0021, IllegalArgumentException -> 0x001e, SecurityException -> 0x001b, NullPointerException -> 0x0018, Exception -> 0x0015 }
            java.io.OutputStream r6 = r2.getOutputStream()     // Catch:{ IOException -> 0x0069, all -> 0x0066 }
            java.nio.charset.Charset r7 = java.nio.charset.StandardCharsets.UTF_8     // Catch:{ IOException -> 0x0064 }
            byte[] r5 = r5.getBytes(r7)     // Catch:{ IOException -> 0x0064 }
            r6.write(r5)     // Catch:{ IOException -> 0x0064 }
            r6.close()     // Catch:{ MalformedURLException -> 0x0027, ProtocolException -> 0x0024, IllegalStateException -> 0x0021, IllegalArgumentException -> 0x001e, SecurityException -> 0x001b, NullPointerException -> 0x0018, Exception -> 0x0015 }
            goto L_0x0085
        L_0x0062:
            r4 = move-exception
            goto L_0x007f
        L_0x0064:
            r4 = move-exception
            goto L_0x006b
        L_0x0066:
            r4 = move-exception
            r6 = r1
            goto L_0x007f
        L_0x0069:
            r4 = move-exception
            r6 = r1
        L_0x006b:
            oOOO0O0O.o0OO0o00.cWbN6pumKk r5 = new oOOO0O0O.o0OO0o00.cWbN6pumKk     // Catch:{ all -> 0x0062 }
            com.five_corp.ad.internal.n r7 = com.five_corp.ad.internal.n.HTTP_URL_CONNECTION_OUTPUT_STREAM_IO_EXCEPTION     // Catch:{ all -> 0x0062 }
            java.lang.String r8 = "URL connection output stream io exception"
            r5.<init>(r7, r8, r4)     // Catch:{ all -> 0x0062 }
            oOOO0O0O.o0OOOOOo.Wja3o2vx62 r4 = new oOOO0O0O.o0OOOOOo.Wja3o2vx62     // Catch:{ all -> 0x0062 }
            r4.<init>(r0, r5, r1)     // Catch:{ all -> 0x0062 }
            if (r6 == 0) goto L_0x007e
            r6.close()     // Catch:{ MalformedURLException -> 0x0027, ProtocolException -> 0x0024, IllegalStateException -> 0x0021, IllegalArgumentException -> 0x001e, SecurityException -> 0x001b, NullPointerException -> 0x0018, Exception -> 0x0015 }
        L_0x007e:
            return r4
        L_0x007f:
            if (r6 == 0) goto L_0x0084
            r6.close()     // Catch:{ MalformedURLException -> 0x0027, ProtocolException -> 0x0024, IllegalStateException -> 0x0021, IllegalArgumentException -> 0x001e, SecurityException -> 0x001b, NullPointerException -> 0x0018, Exception -> 0x0015 }
        L_0x0084:
            throw r4     // Catch:{ MalformedURLException -> 0x0027, ProtocolException -> 0x0024, IllegalStateException -> 0x0021, IllegalArgumentException -> 0x001e, SecurityException -> 0x001b, NullPointerException -> 0x0018, Exception -> 0x0015 }
        L_0x0085:
            oOOO0O0O.o0OOO0OO.HISPj7KHQ7 r3 = new oOOO0O0O.o0OOO0OO.HISPj7KHQ7
            r3.<init>()
            r3.HISPj7KHQ7 = r2
            r3.Wja3o2vx62 = r1
            oOOO0O0O.o0OOOOOo.Wja3o2vx62 r5 = new oOOO0O0O.o0OOOOOo.Wja3o2vx62
            r5.<init>(r4, r1, r3)
            return r5
        L_0x0094:
            oOOO0O0O.o0OO0o00.cWbN6pumKk r4 = new oOOO0O0O.o0OO0o00.cWbN6pumKk
            com.five_corp.ad.internal.n r5 = com.five_corp.ad.internal.n.HTTP_URL_CONNECTION_OPEN_CONNECTION
            java.lang.String r6 = "fail to open url connection"
            r4.<init>(r5, r6, r3)
            oOOO0O0O.o0OOOOOo.Wja3o2vx62 r3 = new oOOO0O0O.o0OOOOOo.Wja3o2vx62
            r3.<init>(r0, r4, r1)
            return r3
        L_0x00a3:
            oOOO0O0O.o0OO0o00.cWbN6pumKk r4 = new oOOO0O0O.o0OO0o00.cWbN6pumKk
            com.five_corp.ad.internal.n r5 = com.five_corp.ad.internal.n.HTTP_URL_CONNECTION_NULL_POINTER_EXCEPTION
            java.lang.String r6 = "null pointer exception on create url connection"
            r4.<init>(r5, r6, r3)
            oOOO0O0O.o0OOOOOo.Wja3o2vx62 r3 = new oOOO0O0O.o0OOOOOo.Wja3o2vx62
            r3.<init>(r0, r4, r1)
            return r3
        L_0x00b2:
            oOOO0O0O.o0OO0o00.cWbN6pumKk r4 = new oOOO0O0O.o0OO0o00.cWbN6pumKk
            com.five_corp.ad.internal.n r5 = com.five_corp.ad.internal.n.HTTP_URL_CONNECTION_SECURITY_EXCEPTION
            java.lang.String r6 = "security exception on create url connection"
            r4.<init>(r5, r6, r3)
            oOOO0O0O.o0OOOOOo.Wja3o2vx62 r3 = new oOOO0O0O.o0OOOOOo.Wja3o2vx62
            r3.<init>(r0, r4, r1)
            return r3
        L_0x00c1:
            oOOO0O0O.o0OO0o00.cWbN6pumKk r4 = new oOOO0O0O.o0OO0o00.cWbN6pumKk
            com.five_corp.ad.internal.n r5 = com.five_corp.ad.internal.n.HTTP_URL_CONNECTION_ILLEGAL_PARAMETER
            java.lang.String r6 = "illegal timeout parameter"
            r4.<init>(r5, r6, r3)
            oOOO0O0O.o0OOOOOo.Wja3o2vx62 r3 = new oOOO0O0O.o0OOOOOo.Wja3o2vx62
            r3.<init>(r0, r4, r1)
            return r3
        L_0x00d0:
            oOOO0O0O.o0OO0o00.cWbN6pumKk r4 = new oOOO0O0O.o0OO0o00.cWbN6pumKk
            com.five_corp.ad.internal.n r5 = com.five_corp.ad.internal.n.HTTP_URL_CONNECTION_ILLEGAL_STATE_ON_INIT
            java.lang.String r6 = "illegal state exception on create url connection"
            r4.<init>(r5, r6, r3)
            oOOO0O0O.o0OOOOOo.Wja3o2vx62 r3 = new oOOO0O0O.o0OOOOOo.Wja3o2vx62
            r3.<init>(r0, r4, r1)
            return r3
        L_0x00df:
            oOOO0O0O.o0OO0o00.cWbN6pumKk r4 = new oOOO0O0O.o0OO0o00.cWbN6pumKk
            com.five_corp.ad.internal.n r5 = com.five_corp.ad.internal.n.HTTP_URL_CONNECTION_PROTOCOL_EXCEPTION
            java.lang.String r6 = "protocol exception on create url connection"
            r4.<init>(r5, r6, r3)
            oOOO0O0O.o0OOOOOo.Wja3o2vx62 r3 = new oOOO0O0O.o0OOOOOo.Wja3o2vx62
            r3.<init>(r0, r4, r1)
            return r3
        L_0x00ee:
            oOOO0O0O.o0OO0o00.cWbN6pumKk r5 = new oOOO0O0O.o0OO0o00.cWbN6pumKk
            com.five_corp.ad.internal.n r6 = com.five_corp.ad.internal.n.HTTP_URL_CONNECTION_MALFORMED_URL
            java.lang.String r7 = "malformed URL: "
            java.lang.String r3 = oOOO0O0O.OoooOoo.C0810OooO0o.OooO0o(r7, r3)
            r5.<init>(r6, r3, r4)
            oOOO0O0O.o0OOOOOo.Wja3o2vx62 r3 = new oOOO0O0O.o0OOOOOo.Wja3o2vx62
            r3.<init>(r0, r5, r1)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0O00Ooo.C3711cWbN6pumKk.OooOO0o(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, int, java.lang.String):oOOO0O0O.o0OOOOOo.Wja3o2vx62");
    }

    private final void OooOOO() {
    }

    private final void OooOOOO(Object obj) {
    }

    private final void OooOOOo(C4333OooOo0O oooOo0O) {
    }

    public void BsUTWEAMAI(C4333OooOo0O oooOo0O) {
        switch (this.o0000OO0) {
            case 28:
                return;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public long DxDJysLV5r(long j) {
        return j;
    }

    public Class HISPj7KHQ7() {
        switch (this.o0000OO0) {
            case 0:
                return InputStream.class;
            case 4:
                return ParcelFileDescriptor.class;
            default:
                return InputStream.class;
        }
    }

    public Object OooO(byte[] bArr) {
        return new ByteArrayInputStream(bArr);
    }

    /* JADX WARNING: type inference failed for: r4v2, types: [oOOO0O0O.o0O00Ooo.OooOooO, java.lang.Object] */
    public C3681OooOooO OooO00o(C3690Oooo0oO oooo0oO) {
        switch (this.o0000OO0) {
            case 1:
                return new C3709SJowARcXwM(new C3711cWbN6pumKk(0));
            case 2:
                return new Object();
            case 6:
                return new C3697OoooOOO(oooo0oO.eyd3OXAZgV(Uri.class, AssetFileDescriptor.class));
            case 7:
                return new C3697OoooOOO(oooo0oO.eyd3OXAZgV(Uri.class, ParcelFileDescriptor.class));
            case 8:
                return new C3697OoooOOO(oooo0oO.eyd3OXAZgV(Uri.class, InputStream.class));
            case 9:
                return new C3706OooooOo(oooo0oO.eyd3OXAZgV(C3670OooOOo.class, InputStream.class));
            default:
                return new OooO0O0(oooo0oO.eyd3OXAZgV(C3670OooOOo.class, InputStream.class));
        }
    }

    public void OooO0O0(Object obj) {
        switch (this.o0000OO0) {
            case 19:
                return;
            default:
                ((List) obj).clear();
                return;
        }
    }

    public void OooO0OO(eyd3OXAZgV eyd3oxazgv) {
    }

    public Set OooO0Oo() {
        return Collections.emptySet();
    }

    public void OooO0o(MediaExtractor mediaExtractor, Object obj) {
        switch (this.o0000OO0) {
            case 12:
                AssetFileDescriptor assetFileDescriptor = (AssetFileDescriptor) obj;
                mediaExtractor.setDataSource(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), assetFileDescriptor.getLength());
                return;
            case 13:
                mediaExtractor.setDataSource(new C3745Oooo00O((ByteBuffer) obj));
                return;
            default:
                mediaExtractor.setDataSource(((ParcelFileDescriptor) obj).getFileDescriptor());
                return;
        }
    }

    public Object OooO0o0(File file) {
        switch (this.o0000OO0) {
            case 4:
                return ParcelFileDescriptor.open(file, 268435456);
            default:
                return new FileInputStream(file);
        }
    }

    public void OooO0oO(Bitmap bitmap, oOOO0O0O.o0O00OOO.DxDJysLV5r dxDJysLV5r) {
    }

    public void OooO0oo() {
    }

    public void OooOO0(MediaMetadataRetriever mediaMetadataRetriever, Object obj) {
        switch (this.o0000OO0) {
            case 12:
                AssetFileDescriptor assetFileDescriptor = (AssetFileDescriptor) obj;
                mediaMetadataRetriever.setDataSource(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), assetFileDescriptor.getLength());
                return;
            case 13:
                mediaMetadataRetriever.setDataSource(new C3745Oooo00O((ByteBuffer) obj));
                return;
            default:
                mediaMetadataRetriever.setDataSource(((ParcelFileDescriptor) obj).getFileDescriptor());
                return;
        }
    }

    public ByteArrayInputStream OooOOO0(String str) {
        if (str.startsWith("data:image")) {
            int indexOf = str.indexOf(44);
            if (indexOf == -1) {
                throw new IllegalArgumentException("Missing comma in data URL.");
            } else if (str.substring(0, indexOf).endsWith(";base64")) {
                return new ByteArrayInputStream(Base64.decode(str.substring(indexOf + 1), 0));
            } else {
                throw new IllegalArgumentException("Not a base64 image data URL.");
            }
        } else {
            throw new IllegalArgumentException("Not a valid image data URL.");
        }
    }

    public void OyIbF7L6XB(oOOO0O0O.o0O0O0Oo.OooO0O0 oooO0O0) {
        oooO0O0.onStart();
    }

    public void R7N8DF4OVS(Activity activity) {
    }

    public C3627OooOoo SJowARcXwM(C3627OooOoo oooOoo, C4731SJowARcXwM sJowARcXwM) {
        byte[] bArr;
        ByteBuffer HISPj7KHQ7 = ((C4809R7N8DF4OVS) oooOoo.get()).HISPj7KHQ7();
        int i = Wja3o2vx62.HISPj7KHQ7;
        oOOO0O0O.o000O.SJowARcXwM sJowARcXwM2 = (HISPj7KHQ7.isReadOnly() || !HISPj7KHQ7.hasArray()) ? null : new oOOO0O0O.o000O.SJowARcXwM((Object) HISPj7KHQ7.array(), HISPj7KHQ7.arrayOffset(), HISPj7KHQ7.limit());
        if (sJowARcXwM2 != null && sJowARcXwM2.o0000OO0 == 0 && sJowARcXwM2.o0000OO == ((byte[]) sJowARcXwM2.o0000OOO).length) {
            bArr = HISPj7KHQ7.array();
        } else {
            ByteBuffer asReadOnlyBuffer = HISPj7KHQ7.asReadOnlyBuffer();
            byte[] bArr2 = new byte[asReadOnlyBuffer.limit()];
            ByteBuffer byteBuffer = (ByteBuffer) asReadOnlyBuffer.position(0);
            asReadOnlyBuffer.get(bArr2);
            bArr = bArr2;
        }
        return new C3714Wja3o2vx62(bArr);
    }

    public Object Wja3o2vx62() {
        return new ArrayList();
    }

    public void cWbN6pumKk(oOOO0O0O.o0O0O0Oo.OooO0O0 oooO0O0) {
    }

    public void endTracks() {
        switch (this.o0000OO0) {
            case 28:
                return;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public void eyd3OXAZgV(Object obj) {
        switch (this.o0000OO0) {
            case 4:
                ((ParcelFileDescriptor) obj).close();
                return;
            default:
                ((InputStream) obj).close();
                return;
        }
    }

    public C4336OooOoO0 track(int i, int i2) {
        switch (this.o0000OO0) {
            case 28:
                return new C4317OooO0o0();
            default:
                throw new UnsupportedOperationException();
        }
    }
}
