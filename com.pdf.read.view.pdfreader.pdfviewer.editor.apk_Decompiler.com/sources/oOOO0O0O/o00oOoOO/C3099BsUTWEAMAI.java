package oOOO0O0O.o00oOOOO;

import android.net.Uri;
import oOOO0O0O.o00oOo0O.OooO0OO;

/* renamed from: oOOO0O0O.o00oOOOO.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C3099BsUTWEAMAI implements C3102OooO00o {
    private final Uri data;
    private final OooO0OO options;

    public C3099BsUTWEAMAI(Uri uri, OooO0OO oooO0OO) {
        this.data = uri;
        this.options = oooO0OO;
    }

    /* JADX WARNING: Removed duplicated region for block: B:34:0x00d9  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00e0  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object HISPj7KHQ7(oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r7) {
        /*
            r6 = this;
            r7 = 3
            oOOO0O0O.o00oOo0O.OooO0OO r0 = r6.options
            android.content.Context r0 = r0.R7N8DF4OVS()
            android.content.ContentResolver r0 = r0.getContentResolver()
            android.net.Uri r1 = r6.data
            java.lang.String r2 = r1.getAuthority()
            java.lang.String r3 = "com.android.contacts"
            boolean r2 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r2, r3)
            java.lang.String r3 = "'."
            r4 = 0
            if (r2 == 0) goto L_0x0057
            java.lang.String r1 = r1.getLastPathSegment()
            java.lang.String r2 = "display_photo"
            boolean r1 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r1, r2)
            if (r1 == 0) goto L_0x0057
            android.net.Uri r7 = r6.data
            java.lang.String r1 = "r"
            android.content.res.AssetFileDescriptor r7 = r0.openAssetFileDescriptor(r7, r1)
            if (r7 == 0) goto L_0x0036
            java.io.FileInputStream r4 = r7.createInputStream()
        L_0x0036:
            if (r4 == 0) goto L_0x003a
            goto L_0x0105
        L_0x003a:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r0 = "Unable to find a contact photo associated with '"
            r7.<init>(r0)
            android.net.Uri r0 = r6.data
            r7.append(r0)
            r7.append(r3)
            java.lang.String r7 = r7.toString()
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r7 = r7.toString()
            r0.<init>(r7)
            throw r0
        L_0x0057:
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 29
            if (r1 < r2) goto L_0x00fd
            android.net.Uri r1 = r6.data
            java.lang.String r2 = r1.getAuthority()
            java.lang.String r5 = "media"
            boolean r2 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r2, r5)
            if (r2 != 0) goto L_0x006d
            goto L_0x00fd
        L_0x006d:
            java.util.List r1 = r1.getPathSegments()
            int r2 = r1.size()
            if (r2 < r7) goto L_0x00fd
            int r7 = r2 + -3
            java.lang.Object r7 = r1.get(r7)
            java.lang.String r5 = "audio"
            boolean r7 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r7, r5)
            if (r7 == 0) goto L_0x00fd
            int r2 = r2 + -2
            java.lang.Object r7 = r1.get(r2)
            java.lang.String r1 = "albums"
            boolean r7 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r7, r1)
            if (r7 == 0) goto L_0x00fd
            oOOO0O0O.o00oOo0O.OooO0OO r7 = r6.options
            oOOO0O0O.o00oOo0o.cWbN6pumKk r7 = r7.OooO0Oo()
            oOOO0O0O.o00oOo0o.eyd3OXAZgV r7 = r7.Wja3o2vx62()
            boolean r1 = r7 instanceof oOOO0O0O.o00oOo0o.C3147HISPj7KHQ7
            if (r1 == 0) goto L_0x00a4
            oOOO0O0O.o00oOo0o.HISPj7KHQ7 r7 = (oOOO0O0O.o00oOo0o.C3147HISPj7KHQ7) r7
            goto L_0x00a5
        L_0x00a4:
            r7 = r4
        L_0x00a5:
            if (r7 == 0) goto L_0x00d0
            oOOO0O0O.o00oOo0O.OooO0OO r1 = r6.options
            oOOO0O0O.o00oOo0o.cWbN6pumKk r1 = r1.OooO0Oo()
            oOOO0O0O.o00oOo0o.eyd3OXAZgV r1 = r1.HISPj7KHQ7()
            boolean r2 = r1 instanceof oOOO0O0O.o00oOo0o.C3147HISPj7KHQ7
            if (r2 == 0) goto L_0x00b8
            oOOO0O0O.o00oOo0o.HISPj7KHQ7 r1 = (oOOO0O0O.o00oOo0o.C3147HISPj7KHQ7) r1
            goto L_0x00b9
        L_0x00b8:
            r1 = r4
        L_0x00b9:
            if (r1 == 0) goto L_0x00d0
            android.os.Bundle r2 = new android.os.Bundle
            r5 = 1
            r2.<init>(r5)
            android.graphics.Point r5 = new android.graphics.Point
            int r7 = r7.HISPj7KHQ7
            int r1 = r1.HISPj7KHQ7
            r5.<init>(r7, r1)
            java.lang.String r7 = "android.content.extra.SIZE"
            r2.putParcelable(r7, r5)
            goto L_0x00d1
        L_0x00d0:
            r2 = r4
        L_0x00d1:
            android.net.Uri r7 = r6.data
            android.content.res.AssetFileDescriptor r7 = r0.openTypedAssetFile(r7, "image/*", r2, (android.os.CancellationSignal) null)
            if (r7 == 0) goto L_0x00dd
            java.io.FileInputStream r4 = r7.createInputStream()
        L_0x00dd:
            if (r4 == 0) goto L_0x00e0
            goto L_0x0105
        L_0x00e0:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r0 = "Unable to find a music thumbnail associated with '"
            r7.<init>(r0)
            android.net.Uri r0 = r6.data
            r7.append(r0)
            r7.append(r3)
            java.lang.String r7 = r7.toString()
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r7 = r7.toString()
            r0.<init>(r7)
            throw r0
        L_0x00fd:
            android.net.Uri r7 = r6.data
            java.io.InputStream r4 = r0.openInputStream(r7)
            if (r4 == 0) goto L_0x0136
        L_0x0105:
            oOOO0O0O.o00oOOOO.OooO0o0 r7 = new oOOO0O0O.o00oOOOO.OooO0o0
            oOOO0O0O.oO0oooOO.OooOOo0 r1 = oOOO0O0O.o00O0O.SJowARcXwM.OooOooo(r4)
            oOOO0O0O.oO0oooOO.OooOoOO r1 = oOOO0O0O.o00O0O.SJowARcXwM.OooO0Oo(r1)
            oOOO0O0O.o00oOo0O.OooO0OO r2 = r6.options
            android.content.Context r2 = r2.R7N8DF4OVS()
            oOOO0O0O.o00oOO.DxDJysLV5r r3 = new oOOO0O0O.o00oOO.DxDJysLV5r
            android.net.Uri r4 = r6.data
            r3.<init>(r4)
            oOOO0O0O.o00oOO.OooO0oo r4 = new oOOO0O0O.o00oOO.OooO0oo
            int r5 = oOOO0O0O.o00oOoOO.C3167R7N8DF4OVS.HISPj7KHQ7
            java.io.File r2 = r2.getCacheDir()
            r2.mkdirs()
            r4.<init>(r1, r2, r3)
            android.net.Uri r1 = r6.data
            java.lang.String r0 = r0.getType(r1)
            coil.decode.DataSource r1 = coil.decode.DataSource.DISK
            r7.<init>(r4, r0, r1)
            return r7
        L_0x0136:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r0 = "Unable to open '"
            r7.<init>(r0)
            android.net.Uri r0 = r6.data
            r7.append(r0)
            r7.append(r3)
            java.lang.String r7 = r7.toString()
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r7 = r7.toString()
            r0.<init>(r7)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00oOOOO.C3099BsUTWEAMAI.HISPj7KHQ7(oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }
}
