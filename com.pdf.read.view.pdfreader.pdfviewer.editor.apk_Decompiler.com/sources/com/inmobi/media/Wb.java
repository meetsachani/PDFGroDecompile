package com.inmobi.media;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Log;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.io.File;
import java.io.FileOutputStream;
import java.util.UUID;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class Wb implements C5940o0 {
    public final byte[] a;

    /* renamed from: b  reason: collision with root package name */
    public final String f4436b;

    public Wb(String str, byte[] bArr) {
        C8255OooO0o0.OooOOO0(bArr, "imageBytes");
        C8255OooO0o0.OooOOO0(str, FirebaseAnalytics.Param.LOCATION);
        this.a = bArr;
        this.f4436b = str;
    }

    public final Object a() {
        byte[] bArr = this.a;
        Bitmap decodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
        C8255OooO0o0.OooOO0(decodeByteArray);
        String uuid = UUID.randomUUID().toString();
        C8255OooO0o0.OooOO0o(uuid, "toString(...)");
        String concat = uuid.concat(".jpg");
        File file = new File(this.f4436b);
        if (!file.exists()) {
            file.mkdirs();
        }
        decodeByteArray.compress(Bitmap.CompressFormat.JPEG, 100, new FileOutputStream(new File(this.f4436b + '/' + concat)));
        Log.i("StoreProcess", "screenshot file saved");
        return this.f4436b + '/' + concat;
    }
}
