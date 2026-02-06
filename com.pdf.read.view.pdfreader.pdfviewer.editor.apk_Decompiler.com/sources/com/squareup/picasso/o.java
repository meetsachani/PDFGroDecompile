package com.squareup.picasso;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.provider.MediaStore;
import com.ironsource.d9;
import com.squareup.picasso.Picasso;
import com.squareup.picasso.y;
import java.io.IOException;
import java.io.InputStream;

class o extends g {

    /* renamed from: b  reason: collision with root package name */
    private static final String[] f6870b = {d9.h.n};

    public enum a {
        MICRO(3, 96, 96),
        MINI(1, 512, 384),
        FULL(2, -1, -1);
        
        final int d;
        final int e;
        final int f;

        private a(int i, int i2, int i3) {
            this.d = i;
            this.e = i2;
            this.f = i3;
        }
    }

    public o(Context context) {
        super(context);
    }

    public static int a(ContentResolver contentResolver, Uri uri) {
        Cursor cursor = null;
        try {
            Cursor query = contentResolver.query(uri, f6870b, (String) null, (String[]) null, (String) null);
            if (query != null) {
                if (query.moveToFirst()) {
                    int i = query.getInt(0);
                    query.close();
                    return i;
                }
            }
            if (query != null) {
                query.close();
            }
            return 0;
        } catch (RuntimeException unused) {
            if (cursor != null) {
                cursor.close();
            }
            return 0;
        } catch (Throwable th) {
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
    }

    public static a a(int i, int i2) {
        a aVar = a.MICRO;
        if (i <= aVar.e && i2 <= aVar.f) {
            return aVar;
        }
        a aVar2 = a.MINI;
        return (i > aVar2.e || i2 > aVar2.f) ? a.FULL : aVar2;
    }

    public y.a a(w wVar, int i) throws IOException {
        Bitmap bitmap;
        w wVar2 = wVar;
        ContentResolver contentResolver = this.a.getContentResolver();
        int a2 = a(contentResolver, wVar2.d);
        String type = contentResolver.getType(wVar2.d);
        boolean z = type != null && type.startsWith("video/");
        if (wVar.d()) {
            a a3 = a(wVar2.h, wVar2.i);
            if (!z && a3 == a.FULL) {
                return new y.a((Bitmap) null, b(wVar), Picasso.d.DISK, a2);
            }
            long parseId = ContentUris.parseId(wVar2.d);
            BitmapFactory.Options c = y.c(wVar);
            c.inJustDecodeBounds = true;
            BitmapFactory.Options options = c;
            y.a(wVar2.h, wVar2.i, a3.e, a3.f, c, wVar);
            if (z) {
                bitmap = MediaStore.Video.Thumbnails.getThumbnail(contentResolver, parseId, a3 == a.FULL ? 1 : a3.d, options);
            } else {
                bitmap = MediaStore.Images.Thumbnails.getThumbnail(contentResolver, parseId, a3.d, options);
            }
            if (bitmap != null) {
                return new y.a(bitmap, (InputStream) null, Picasso.d.DISK, a2);
            }
        }
        return new y.a((Bitmap) null, b(wVar), Picasso.d.DISK, a2);
    }

    public boolean a(w wVar) {
        Uri uri = wVar.d;
        return "content".equals(uri.getScheme()) && "media".equals(uri.getAuthority());
    }
}
