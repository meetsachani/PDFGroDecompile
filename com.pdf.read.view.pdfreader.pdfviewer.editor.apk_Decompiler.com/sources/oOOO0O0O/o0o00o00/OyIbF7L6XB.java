package oOOO0O0O.o0O00o00;

import android.content.Context;
import android.net.Uri;
import androidx.annotation.Nullable;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import java.io.FileNotFoundException;
import oOOO0O0O.o0O00O0o.BsUTWEAMAI;
import oOOO0O0O.o0O00O0o.DxDJysLV5r;
import oOOO0O0O.o0O00Ooo.C3681OooOooO;
import oOOO0O0O.o0OoO00O.C4731SJowARcXwM;

public final class OyIbF7L6XB implements BsUTWEAMAI {
    private static final String[] PROJECTION = {"_data"};
    private final Context context;
    private final Class<Object> dataClass;
    @Nullable
    private volatile BsUTWEAMAI delegate;
    private final C3681OooOooO fileDelegate;
    private final int height;
    private volatile boolean isCancelled;
    private final C4731SJowARcXwM options;
    private final Uri uri;
    private final C3681OooOooO uriDelegate;
    private final int width;

    public OyIbF7L6XB(Context context2, C3681OooOooO oooOooO, C3681OooOooO oooOooO2, Uri uri2, int i, int i2, C4731SJowARcXwM sJowARcXwM, Class cls) {
        this.context = context2.getApplicationContext();
        this.fileDelegate = oooOooO;
        this.uriDelegate = oooOooO2;
        this.uri = uri2;
        this.width = i;
        this.height = i2;
        this.options = sJowARcXwM;
        this.dataClass = cls;
    }

    public final DataSource BsUTWEAMAI() {
        return DataSource.LOCAL;
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x0074  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.o0O00O0o.BsUTWEAMAI DxDJysLV5r() {
        /*
            r11 = this;
            boolean r0 = android.os.Environment.isExternalStorageLegacy()
            r1 = 0
            if (r0 == 0) goto L_0x0078
            oOOO0O0O.o0O00Ooo.OooOooO r0 = r11.fileDelegate
            android.net.Uri r8 = r11.uri
            java.lang.String r9 = "Failed to media store entry for: "
            java.lang.String r10 = "File path was empty in media store for: "
            android.content.Context r2 = r11.context     // Catch:{ all -> 0x0071 }
            android.content.ContentResolver r2 = r2.getContentResolver()     // Catch:{ all -> 0x0071 }
            java.lang.String[] r4 = PROJECTION     // Catch:{ all -> 0x0071 }
            r5 = 0
            r6 = 0
            r7 = 0
            r3 = r8
            android.database.Cursor r2 = r2.query(r3, r4, r5, r6, r7)     // Catch:{ all -> 0x0071 }
            if (r2 == 0) goto L_0x005f
            boolean r3 = r2.moveToFirst()     // Catch:{ all -> 0x004a }
            if (r3 == 0) goto L_0x005f
            java.lang.String r3 = "_data"
            int r3 = r2.getColumnIndexOrThrow(r3)     // Catch:{ all -> 0x004a }
            java.lang.String r3 = r2.getString(r3)     // Catch:{ all -> 0x004a }
            boolean r4 = android.text.TextUtils.isEmpty(r3)     // Catch:{ all -> 0x004a }
            if (r4 != 0) goto L_0x004d
            java.io.File r4 = new java.io.File     // Catch:{ all -> 0x004a }
            r4.<init>(r3)     // Catch:{ all -> 0x004a }
            r2.close()
            int r2 = r11.width
            int r3 = r11.height
            oOOO0O0O.o0OoO00O.SJowARcXwM r5 = r11.options
            oOOO0O0O.o0O00Ooo.OooOoo r0 = r0.Wja3o2vx62(r4, r2, r3, r5)
            goto L_0x00ba
        L_0x004a:
            r0 = move-exception
            r1 = r2
            goto L_0x0072
        L_0x004d:
            java.io.FileNotFoundException r0 = new java.io.FileNotFoundException     // Catch:{ all -> 0x004a }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x004a }
            r1.<init>(r10)     // Catch:{ all -> 0x004a }
            r1.append(r8)     // Catch:{ all -> 0x004a }
            java.lang.String r1 = r1.toString()     // Catch:{ all -> 0x004a }
            r0.<init>(r1)     // Catch:{ all -> 0x004a }
            throw r0     // Catch:{ all -> 0x004a }
        L_0x005f:
            java.io.FileNotFoundException r0 = new java.io.FileNotFoundException     // Catch:{ all -> 0x004a }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x004a }
            r1.<init>(r9)     // Catch:{ all -> 0x004a }
            r1.append(r8)     // Catch:{ all -> 0x004a }
            java.lang.String r1 = r1.toString()     // Catch:{ all -> 0x004a }
            r0.<init>(r1)     // Catch:{ all -> 0x004a }
            throw r0     // Catch:{ all -> 0x004a }
        L_0x0071:
            r0 = move-exception
        L_0x0072:
            if (r1 == 0) goto L_0x0077
            r1.close()
        L_0x0077:
            throw r0
        L_0x0078:
            android.net.Uri r0 = r11.uri
            boolean r2 = oOOO0O0O.o0O00O.Wja3o2vx62.HISPj7KHQ7(r0)
            if (r2 == 0) goto L_0x009b
            java.util.List r0 = r0.getPathSegments()
            java.lang.String r2 = "picker"
            boolean r0 = r0.contains(r2)
            if (r0 == 0) goto L_0x009b
            oOOO0O0O.o0O00Ooo.OooOooO r0 = r11.uriDelegate
            android.net.Uri r2 = r11.uri
            int r3 = r11.width
            int r4 = r11.height
            oOOO0O0O.o0OoO00O.SJowARcXwM r5 = r11.options
            oOOO0O0O.o0O00Ooo.OooOoo r0 = r0.Wja3o2vx62(r2, r3, r4, r5)
            goto L_0x00ba
        L_0x009b:
            android.content.Context r0 = r11.context
            java.lang.String r2 = "android.permission.ACCESS_MEDIA_LOCATION"
            int r0 = r0.checkSelfPermission(r2)
            if (r0 != 0) goto L_0x00ac
            android.net.Uri r0 = r11.uri
            android.net.Uri r0 = android.provider.MediaStore.setRequireOriginal(r0)
            goto L_0x00ae
        L_0x00ac:
            android.net.Uri r0 = r11.uri
        L_0x00ae:
            oOOO0O0O.o0O00Ooo.OooOooO r2 = r11.uriDelegate
            int r3 = r11.width
            int r4 = r11.height
            oOOO0O0O.o0OoO00O.SJowARcXwM r5 = r11.options
            oOOO0O0O.o0O00Ooo.OooOoo r0 = r2.Wja3o2vx62(r0, r3, r4, r5)
        L_0x00ba:
            if (r0 == 0) goto L_0x00be
            oOOO0O0O.o0O00O0o.BsUTWEAMAI r1 = r0.eyd3OXAZgV
        L_0x00be:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0O00o00.OyIbF7L6XB.DxDJysLV5r():oOOO0O0O.o0O00O0o.BsUTWEAMAI");
    }

    public final Class HISPj7KHQ7() {
        return this.dataClass;
    }

    public final void Wja3o2vx62() {
        BsUTWEAMAI bsUTWEAMAI = this.delegate;
        if (bsUTWEAMAI != null) {
            bsUTWEAMAI.Wja3o2vx62();
        }
    }

    public final void cancel() {
        this.isCancelled = true;
        BsUTWEAMAI bsUTWEAMAI = this.delegate;
        if (bsUTWEAMAI != null) {
            bsUTWEAMAI.cancel();
        }
    }

    public final void eyd3OXAZgV(Priority priority, DxDJysLV5r dxDJysLV5r) {
        try {
            BsUTWEAMAI DxDJysLV5r = DxDJysLV5r();
            if (DxDJysLV5r == null) {
                dxDJysLV5r.DxDJysLV5r(new IllegalArgumentException("Failed to build fetcher for: " + this.uri));
                return;
            }
            this.delegate = DxDJysLV5r;
            if (this.isCancelled) {
                cancel();
            } else {
                DxDJysLV5r.eyd3OXAZgV(priority, dxDJysLV5r);
            }
        } catch (FileNotFoundException e) {
            dxDJysLV5r.DxDJysLV5r(e);
        }
    }
}
