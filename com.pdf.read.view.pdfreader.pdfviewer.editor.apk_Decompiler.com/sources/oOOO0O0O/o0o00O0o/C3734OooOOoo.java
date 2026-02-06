package oOOO0O0O.o0O00o0o;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.os.ParcelFileDescriptor;
import com.bumptech.glide.load.data.HISPj7KHQ7;
import java.util.List;
import oOOO0O0O.o0O00OOO.Wja3o2vx62;
import oOOO0O0O.o0OoO00O.C4734eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;

/* renamed from: oOOO0O0O.o0O00o0o.OooOOoo  reason: case insensitive filesystem */
public final class C3734OooOOoo implements OooOo00 {
    private final Wja3o2vx62 byteArrayPool;
    private final HISPj7KHQ7 dataRewinder;
    private final List<C4734eyd3OXAZgV> parsers;

    public C3734OooOOoo(ParcelFileDescriptor parcelFileDescriptor, List list, Wja3o2vx62 wja3o2vx62) {
        C8368OooOo0o.OooOOo0(wja3o2vx62, "Argument must not be null");
        this.byteArrayPool = wja3o2vx62;
        C8368OooOo0o.OooOOo0(list, "Argument must not be null");
        this.parsers = list;
        this.dataRewinder = new HISPj7KHQ7(parcelFileDescriptor);
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x003e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.bumptech.glide.load.ImageHeaderParser$ImageType DxDJysLV5r() {
        /*
            r10 = this;
            java.util.List<oOOO0O0O.o0OoO00O.eyd3OXAZgV> r0 = r10.parsers
            com.bumptech.glide.load.data.HISPj7KHQ7 r1 = r10.dataRewinder
            oOOO0O0O.o0O00OOO.Wja3o2vx62 r2 = r10.byteArrayPool
            int r3 = r0.size()
            r4 = 0
        L_0x000b:
            if (r4 >= r3) goto L_0x0045
            java.lang.Object r5 = r0.get(r4)
            oOOO0O0O.o0OoO00O.eyd3OXAZgV r5 = (oOOO0O0O.o0OoO00O.C4734eyd3OXAZgV) r5
            r6 = 0
            com.bumptech.glide.load.resource.bitmap.HISPj7KHQ7 r7 = new com.bumptech.glide.load.resource.bitmap.HISPj7KHQ7     // Catch:{ all -> 0x003b }
            java.io.FileInputStream r8 = new java.io.FileInputStream     // Catch:{ all -> 0x003b }
            android.os.ParcelFileDescriptor r9 = r1.eyd3OXAZgV()     // Catch:{ all -> 0x003b }
            java.io.FileDescriptor r9 = r9.getFileDescriptor()     // Catch:{ all -> 0x003b }
            r8.<init>(r9)     // Catch:{ all -> 0x003b }
            r7.<init>(r8, r2)     // Catch:{ all -> 0x003b }
            com.bumptech.glide.load.ImageHeaderParser$ImageType r5 = r5.DxDJysLV5r(r7)     // Catch:{ all -> 0x0038 }
            r7.release()
            r1.eyd3OXAZgV()
            com.bumptech.glide.load.ImageHeaderParser$ImageType r6 = com.bumptech.glide.load.ImageHeaderParser$ImageType.UNKNOWN
            if (r5 == r6) goto L_0x0035
            goto L_0x0047
        L_0x0035:
            int r4 = r4 + 1
            goto L_0x000b
        L_0x0038:
            r0 = move-exception
            r6 = r7
            goto L_0x003c
        L_0x003b:
            r0 = move-exception
        L_0x003c:
            if (r6 == 0) goto L_0x0041
            r6.release()
        L_0x0041:
            r1.eyd3OXAZgV()
            throw r0
        L_0x0045:
            com.bumptech.glide.load.ImageHeaderParser$ImageType r5 = com.bumptech.glide.load.ImageHeaderParser$ImageType.UNKNOWN
        L_0x0047:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0O00o0o.C3734OooOOoo.DxDJysLV5r():com.bumptech.glide.load.ImageHeaderParser$ImageType");
    }

    public final Bitmap HISPj7KHQ7(BitmapFactory.Options options) {
        return BitmapFactory.decodeFileDescriptor(this.dataRewinder.eyd3OXAZgV().getFileDescriptor(), (Rect) null, options);
    }

    public final void Wja3o2vx62() {
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x003e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int eyd3OXAZgV() {
        /*
            r11 = this;
            java.util.List<oOOO0O0O.o0OoO00O.eyd3OXAZgV> r0 = r11.parsers
            com.bumptech.glide.load.data.HISPj7KHQ7 r1 = r11.dataRewinder
            oOOO0O0O.o0O00OOO.Wja3o2vx62 r2 = r11.byteArrayPool
            int r3 = r0.size()
            r4 = 0
        L_0x000b:
            r5 = -1
            if (r4 >= r3) goto L_0x0045
            java.lang.Object r6 = r0.get(r4)
            oOOO0O0O.o0OoO00O.eyd3OXAZgV r6 = (oOOO0O0O.o0OoO00O.C4734eyd3OXAZgV) r6
            r7 = 0
            com.bumptech.glide.load.resource.bitmap.HISPj7KHQ7 r8 = new com.bumptech.glide.load.resource.bitmap.HISPj7KHQ7     // Catch:{ all -> 0x003b }
            java.io.FileInputStream r9 = new java.io.FileInputStream     // Catch:{ all -> 0x003b }
            android.os.ParcelFileDescriptor r10 = r1.eyd3OXAZgV()     // Catch:{ all -> 0x003b }
            java.io.FileDescriptor r10 = r10.getFileDescriptor()     // Catch:{ all -> 0x003b }
            r9.<init>(r10)     // Catch:{ all -> 0x003b }
            r8.<init>(r9, r2)     // Catch:{ all -> 0x003b }
            int r6 = r6.HISPj7KHQ7(r8, r2)     // Catch:{ all -> 0x0038 }
            r8.release()
            r1.eyd3OXAZgV()
            if (r6 == r5) goto L_0x0035
            r5 = r6
            goto L_0x0045
        L_0x0035:
            int r4 = r4 + 1
            goto L_0x000b
        L_0x0038:
            r0 = move-exception
            r7 = r8
            goto L_0x003c
        L_0x003b:
            r0 = move-exception
        L_0x003c:
            if (r7 == 0) goto L_0x0041
            r7.release()
        L_0x0041:
            r1.eyd3OXAZgV()
            throw r0
        L_0x0045:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0O00o0o.C3734OooOOoo.eyd3OXAZgV():int");
    }
}
