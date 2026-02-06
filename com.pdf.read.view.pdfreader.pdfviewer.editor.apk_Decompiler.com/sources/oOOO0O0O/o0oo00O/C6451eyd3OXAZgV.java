package oOOO0O0O.o0oo00O;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;

/* renamed from: oOOO0O0O.o0oo00O.eyd3OXAZgV  reason: case insensitive filesystem */
public abstract class C6451eyd3OXAZgV {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private static final int MAX_WIDTH = 1600;
    private static final String SCHEME_CONTENT = "content";
    private static final String TAG = "eyd3OXAZgV";

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x002c, code lost:
        r1 = r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x002e, code lost:
        r6 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:?, code lost:
        r4 = new android.graphics.Point(0, 0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0037, code lost:
        if (r1 != null) goto L_0x0039;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:?, code lost:
        r1.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x003d, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:?, code lost:
        r2.printStackTrace();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x00b5, code lost:
        if (r1 != null) goto L_0x00b7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:?, code lost:
        r1.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x00bb, code lost:
        r7 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x00bc, code lost:
        r7.printStackTrace();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x00bf, code lost:
        throw r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0023, code lost:
        r6 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0024, code lost:
        r1 = r3;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:16:0x0031 */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x00b7 A[SYNTHETIC, Splitter:B:44:0x00b7] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023 A[ExcHandler: all (th java.lang.Throwable), Splitter:B:3:0x0011] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static android.graphics.Point HISPj7KHQ7(android.net.Uri r6, androidx.fragment.app.FragmentActivity r7) {
        /*
            android.content.ContentResolver r0 = r7.getContentResolver()
            r1 = 0
            android.graphics.BitmapFactory$Options r2 = new android.graphics.BitmapFactory$Options     // Catch:{ FileNotFoundException -> 0x0031 }
            r2.<init>()     // Catch:{ FileNotFoundException -> 0x0031 }
            r3 = 1
            r2.inJustDecodeBounds = r3     // Catch:{ FileNotFoundException -> 0x0031 }
            java.io.InputStream r3 = r0.openInputStream(r6)     // Catch:{ FileNotFoundException -> 0x0031 }
            android.graphics.BitmapFactory.decodeStream(r3, r1, r2)     // Catch:{ FileNotFoundException -> 0x002c, all -> 0x0023 }
            int r1 = r2.outWidth     // Catch:{ FileNotFoundException -> 0x002c, all -> 0x0023 }
            int r2 = r2.outHeight     // Catch:{ FileNotFoundException -> 0x002c, all -> 0x0023 }
            android.graphics.Point r4 = new android.graphics.Point     // Catch:{ FileNotFoundException -> 0x002c, all -> 0x0023 }
            r4.<init>(r1, r2)     // Catch:{ FileNotFoundException -> 0x002c, all -> 0x0023 }
            if (r3 == 0) goto L_0x0041
            r3.close()     // Catch:{ IOException -> 0x0027, all -> 0x0023 }
            goto L_0x0041
        L_0x0023:
            r6 = move-exception
            r1 = r3
            goto L_0x00b5
        L_0x0027:
            r1 = move-exception
            r1.printStackTrace()     // Catch:{ FileNotFoundException -> 0x002c, all -> 0x0023 }
            goto L_0x0041
        L_0x002c:
            r1 = r3
            goto L_0x0031
        L_0x002e:
            r6 = move-exception
            goto L_0x00b5
        L_0x0031:
            android.graphics.Point r4 = new android.graphics.Point     // Catch:{ all -> 0x002e }
            r2 = 0
            r4.<init>(r2, r2)     // Catch:{ all -> 0x002e }
            if (r1 == 0) goto L_0x0041
            r1.close()     // Catch:{ IOException -> 0x003d }
            goto L_0x0041
        L_0x003d:
            r2 = move-exception
            r2.printStackTrace()     // Catch:{ all -> 0x002e }
        L_0x0041:
            int r1 = r4.x
            int r2 = r4.y
            java.lang.String r0 = Wja3o2vx62(r0, r6)     // Catch:{ IOException -> 0x0066 }
            java.lang.String r3 = "filename"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r0, r3)     // Catch:{ IOException -> 0x0066 }
            android.media.ExifInterface r3 = new android.media.ExifInterface     // Catch:{ IOException -> 0x0066 }
            r3.<init>(r0)     // Catch:{ IOException -> 0x0066 }
            java.lang.String r0 = "Orientation"
            r5 = -1
            int r6 = r3.getAttributeInt(r0, r5)     // Catch:{ IOException -> 0x0066 }
            r0 = 6
            if (r6 == r0) goto L_0x0061
            r0 = 8
            if (r6 != r0) goto L_0x0079
        L_0x0061:
            int r1 = r4.y
            int r2 = r4.x
            goto L_0x0079
        L_0x0066:
            java.lang.String r0 = TAG
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "could not read exif info of the image: "
            r3.<init>(r4)
            r3.append(r6)
            java.lang.String r6 = r3.toString()
            android.util.Log.e(r0, r6)
        L_0x0079:
            if (r2 != 0) goto L_0x0083
            android.graphics.Point r6 = new android.graphics.Point
            r7 = 1600(0x640, float:2.242E-42)
            r6.<init>(r7, r7)
            return r6
        L_0x0083:
            android.util.DisplayMetrics r6 = new android.util.DisplayMetrics
            r6.<init>()
            android.view.WindowManager r7 = r7.getWindowManager()
            android.view.Display r7 = r7.getDefaultDisplay()
            r7.getMetrics(r6)
            int r7 = r6.widthPixels
            float r7 = (float) r7
            int r6 = r6.heightPixels
            float r6 = (float) r6
            float r0 = (float) r1
            float r7 = r7 / r0
            float r1 = (float) r2
            float r6 = r6 / r1
            int r2 = (r7 > r6 ? 1 : (r7 == r6 ? 0 : -1))
            if (r2 <= 0) goto L_0x00ab
            android.graphics.Point r2 = new android.graphics.Point
            float r0 = r0 * r7
            int r7 = (int) r0
            float r1 = r1 * r6
            int r6 = (int) r1
            r2.<init>(r7, r6)
            return r2
        L_0x00ab:
            android.graphics.Point r2 = new android.graphics.Point
            float r0 = r0 * r7
            int r7 = (int) r0
            float r1 = r1 * r6
            int r6 = (int) r1
            r2.<init>(r7, r6)
            return r2
        L_0x00b5:
            if (r1 == 0) goto L_0x00bf
            r1.close()     // Catch:{ IOException -> 0x00bb }
            goto L_0x00bf
        L_0x00bb:
            r7 = move-exception
            r7.printStackTrace()
        L_0x00bf:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0oo00O.C6451eyd3OXAZgV.HISPj7KHQ7(android.net.Uri, androidx.fragment.app.FragmentActivity):android.graphics.Point");
    }

    public static String Wja3o2vx62(ContentResolver contentResolver, Uri uri) {
        if (uri == null) {
            return null;
        }
        if (!"content".equals(uri.getScheme())) {
            return uri.getPath();
        }
        Cursor query = contentResolver.query(uri, new String[]{"_data"}, (String) null, (String[]) null, (String) null);
        if (query != null) {
            try {
                if (query.moveToFirst()) {
                    String string = query.getString(query.getColumnIndex("_data"));
                    query.close();
                    return string;
                }
            } catch (Throwable th) {
                th.addSuppressed(th);
            }
        }
        if (query != null) {
            query.close();
        }
        return null;
        throw th;
    }
}
