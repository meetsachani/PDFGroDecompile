package oOOO0O0O.o0oOo0;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.media.ExifInterface;
import java.io.File;
import java.util.Locale;
import kotlin.Pair;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.oO0oO.OyIbF7L6XB;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0oOo0.Wja3o2vx62  reason: case insensitive filesystem */
public abstract class C6340Wja3o2vx62 {
    private static final String separator = File.separator;

    public static final Bitmap BsUTWEAMAI(File file, Bitmap bitmap) {
        C8255OooO0o0.OooOOO0(file, "imageFile");
        int attributeInt = new ExifInterface(file.getAbsolutePath()).getAttributeInt("Orientation", 0);
        Matrix matrix = new Matrix();
        if (attributeInt == 3) {
            matrix.postRotate(180.0f);
        } else if (attributeInt == 6) {
            matrix.postRotate(90.0f);
        } else if (attributeInt == 8) {
            matrix.postRotate(270.0f);
        }
        Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
        C8255OooO0o0.OooOO0o(createBitmap, "createBitmap(...)");
        return createBitmap;
    }

    public static final Bitmap DxDJysLV5r(File file, int i, int i2) {
        C8255OooO0o0.OooOOO0(file, "imageFile");
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(file.getAbsolutePath(), options);
        options.inSampleSize = HISPj7KHQ7(options, i, i2);
        options.inJustDecodeBounds = false;
        Bitmap decodeFile = BitmapFactory.decodeFile(file.getAbsolutePath(), options);
        C8255OooO0o0.OooOO0o(decodeFile, "run(...)");
        return decodeFile;
    }

    public static final int HISPj7KHQ7(BitmapFactory.Options options, int i, int i2) {
        Pair pair = new Pair(Integer.valueOf(options.outHeight), Integer.valueOf(options.outWidth));
        int intValue = ((Number) pair.component1()).intValue();
        int intValue2 = ((Number) pair.component2()).intValue();
        int i3 = 1;
        if (intValue > i2 || intValue2 > i) {
            int i4 = intValue / 2;
            int i5 = intValue2 / 2;
            while (i4 / i3 >= i2 && i5 / i3 >= i) {
                i3 *= 2;
            }
        }
        return i3;
    }

    public static final Bitmap R7N8DF4OVS(File file) {
        C8255OooO0o0.OooOOO0(file, "imageFile");
        Bitmap decodeFile = BitmapFactory.decodeFile(file.getAbsolutePath());
        C8255OooO0o0.OooOO0(decodeFile);
        return BsUTWEAMAI(file, decodeFile);
    }

    public static /* synthetic */ File SJowARcXwM(File file, Bitmap bitmap, Bitmap.CompressFormat compressFormat, int i, int i2) {
        if ((i2 & 4) != 0) {
            compressFormat = Wja3o2vx62(file);
        }
        if ((i2 & 8) != 0) {
            i = 100;
        }
        return cWbN6pumKk(file, bitmap, compressFormat, i);
    }

    public static final Bitmap.CompressFormat Wja3o2vx62(File file) {
        C8255OooO0o0.OooOOO0(file, "<this>");
        String Oooo0 = OyIbF7L6XB.Oooo0(file);
        Locale locale = Locale.getDefault();
        C8255OooO0o0.OooOO0o(locale, "getDefault(...)");
        String lowerCase = Oooo0.toLowerCase(locale);
        C8255OooO0o0.OooOO0o(lowerCase, "toLowerCase(...)");
        return lowerCase.equals("png") ? Bitmap.CompressFormat.PNG : lowerCase.equals("webp") ? Bitmap.CompressFormat.WEBP : Bitmap.CompressFormat.JPEG;
    }

    /* JADX WARNING: Removed duplicated region for block: B:25:0x0067  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.io.File cWbN6pumKk(java.io.File r4, android.graphics.Bitmap r5, android.graphics.Bitmap.CompressFormat r6, int r7) {
        /*
            java.lang.String r0 = "imageFile"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r4, r0)
            java.lang.String r0 = "format"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r6, r0)
            android.graphics.Bitmap$CompressFormat r0 = Wja3o2vx62(r4)
            if (r6 != r0) goto L_0x0012
            r0 = r4
            goto L_0x0040
        L_0x0012:
            java.io.File r0 = new java.io.File
            java.lang.String r1 = r4.getAbsolutePath()
            java.lang.String r2 = "getAbsolutePath(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r2)
            java.lang.String r1 = oOOO0O0O.oO0oOo00.OooOO0.o0000o(r1, r1)
            int[] r2 = oOOO0O0O.o0oOo0.C6339HISPj7KHQ7.HISPj7KHQ7
            int r3 = r6.ordinal()
            r2 = r2[r3]
            r3 = 1
            if (r2 == r3) goto L_0x0035
            r3 = 2
            if (r2 == r3) goto L_0x0032
            java.lang.String r2 = "jpg"
            goto L_0x0037
        L_0x0032:
            java.lang.String r2 = "webp"
            goto L_0x0037
        L_0x0035:
            java.lang.String r2 = "png"
        L_0x0037:
            java.lang.String r3 = "."
            java.lang.String r1 = oOOO0O0O.OoooOoo.C0810OooO0o.OooO0oo(r1, r3, r2)
            r0.<init>(r1)
        L_0x0040:
            r4.delete()
            java.io.File r4 = r0.getParentFile()
            if (r4 == 0) goto L_0x004c
            r4.mkdirs()
        L_0x004c:
            r4 = 0
            java.io.FileOutputStream r1 = new java.io.FileOutputStream     // Catch:{ all -> 0x0062 }
            java.lang.String r2 = r0.getAbsolutePath()     // Catch:{ all -> 0x0062 }
            r1.<init>(r2)     // Catch:{ all -> 0x0062 }
            r5.compress(r6, r7, r1)     // Catch:{ all -> 0x0060 }
            r1.flush()
            r1.close()
            return r0
        L_0x0060:
            r4 = move-exception
            goto L_0x0065
        L_0x0062:
            r5 = move-exception
            r1 = r4
            r4 = r5
        L_0x0065:
            if (r1 == 0) goto L_0x006d
            r1.flush()
            r1.close()
        L_0x006d:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0oOo0.C6340Wja3o2vx62.cWbN6pumKk(java.io.File, android.graphics.Bitmap, android.graphics.Bitmap$CompressFormat, int):java.io.File");
    }

    public static final File eyd3OXAZgV(Context context, File file) {
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(file, "imageFile");
        String path = context.getCacheDir().getPath();
        String str = separator;
        File file2 = new File(C2371HISPj7KHQ7.OyIbF7L6XB(C3038OoooO.OooO0o(path, str, "compressor", str), file.getName()));
        OyIbF7L6XB.Oooo00O(file, file2);
        return file2;
    }
}
