package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzgxh;
import com.google.android.gms.internal.ads.zzgxi;
import java.io.IOException;
import java.io.OutputStream;
import java.util.List;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public abstract class zzgxi<MessageType extends zzgxi<MessageType, BuilderType>, BuilderType extends zzgxh<MessageType, BuilderType>> implements zzhas {
    protected int zzq = 0;

    public static <T> void zzaQ(Iterable<T> iterable, List<? super T> list) {
        zzgxh.zzbd(iterable, list);
    }

    public static void zzaR(zzgxz zzgxz) throws IllegalArgumentException {
        if (!zzgxz.zzp()) {
            throw new IllegalArgumentException("Byte string is not UTF-8.");
        }
    }

    private String zzdI(String str) {
        return C2371HISPj7KHQ7.OooO00o("Serializing ", getClass().getName(), " to a ", str, " threw an IOException (should never happen).");
    }

    public int zzaL() {
        throw new UnsupportedOperationException();
    }

    public int zzaM(zzhbl zzhbl) {
        return zzaL();
    }

    public zzgxz zzaN() {
        try {
            int zzaY = zzaY();
            zzgxz zzgxz = zzgxz.zzb;
            byte[] bArr = new byte[zzaY];
            int i = zzgym.zzf;
            zzgyi zzgyi = new zzgyi(bArr, 0, zzaY);
            zzcZ(zzgyi);
            zzgyi.zzF();
            return new zzgxw(bArr);
        } catch (IOException e) {
            throw new RuntimeException(zzdI("ByteString"), e);
        }
    }

    public zzhax zzaO() {
        throw new UnsupportedOperationException("mutableCopy() is not implemented.");
    }

    public zzhbw zzaP() {
        return new zzhbw(this);
    }

    public void zzaS(int i) {
        throw new UnsupportedOperationException();
    }

    public void zzaT(OutputStream outputStream) throws IOException {
        int zzaY = zzaY();
        zzgyk zzgyk = new zzgyk(outputStream, zzgym.zzB(zzgym.zzD(zzaY) + zzaY));
        zzgyk.zzu(zzaY);
        zzcZ(zzgyk);
        zzgyk.zzK();
    }

    public void zzaU(OutputStream outputStream) throws IOException {
        zzgyk zzgyk = new zzgyk(outputStream, zzgym.zzB(zzaY()));
        zzcZ(zzgyk);
        zzgyk.zzK();
    }

    public byte[] zzaV() {
        try {
            int zzaY = zzaY();
            byte[] bArr = new byte[zzaY];
            int i = zzgym.zzf;
            zzgyi zzgyi = new zzgyi(bArr, 0, zzaY);
            zzcZ(zzgyi);
            zzgyi.zzF();
            return bArr;
        } catch (IOException e) {
            throw new RuntimeException(zzdI("byte array"), e);
        }
    }
}
