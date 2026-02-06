package com.google.android.gms.internal.ads;

import android.media.MediaFormat;
import java.nio.ByteBuffer;
import java.util.List;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public final class zzed {
    public static void zza(MediaFormat mediaFormat, String str, int i) {
        if (i != -1) {
            mediaFormat.setInteger(str, i);
        }
    }

    public static void zzb(MediaFormat mediaFormat, List list) {
        for (int i = 0; i < list.size(); i++) {
            mediaFormat.setByteBuffer(C2371HISPj7KHQ7.cWbN6pumKk(i, "csd-"), ByteBuffer.wrap((byte[]) list.get(i)));
        }
    }
}
