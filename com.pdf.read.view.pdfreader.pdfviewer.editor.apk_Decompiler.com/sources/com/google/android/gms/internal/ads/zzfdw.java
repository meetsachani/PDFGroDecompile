package com.google.android.gms.internal.ads;

import android.os.ParcelFileDescriptor;
import com.google.android.gms.common.util.IOUtils;
import java.io.IOException;
import java.io.InputStream;

public final /* synthetic */ class zzfdw implements Runnable {
    public final /* synthetic */ InputStream zza;
    public final /* synthetic */ ParcelFileDescriptor zzb;

    public /* synthetic */ zzfdw(InputStream inputStream, ParcelFileDescriptor parcelFileDescriptor) {
        this.zza = inputStream;
        this.zzb = parcelFileDescriptor;
    }

    public final void run() {
        ParcelFileDescriptor.AutoCloseOutputStream autoCloseOutputStream;
        InputStream inputStream = this.zza;
        try {
            autoCloseOutputStream = new ParcelFileDescriptor.AutoCloseOutputStream(this.zzb);
            IOUtils.copyStream(inputStream, autoCloseOutputStream);
            autoCloseOutputStream.close();
            if (inputStream != null) {
                inputStream.close();
                return;
            }
            return;
            throw th;
            throw th;
        } catch (IOException unused) {
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
    }
}
