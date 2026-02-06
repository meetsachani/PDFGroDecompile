package oOOO0O0O.o00OoO0o;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.Inflater;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public abstract class OooO00o {
    public static final byte[] BsUTWEAMAI = {48, 48, 49, 0};
    public static final byte[] DxDJysLV5r = {48, 48, 53, 0};
    public static final byte[] HISPj7KHQ7 = {48, 49, 53, 0};
    public static final byte[] R7N8DF4OVS = {48, 48, 49, 0};
    public static final byte[] Wja3o2vx62 = {48, 49, 48, 0};
    public static final byte[] cWbN6pumKk = {48, 48, 50, 0};
    public static final byte[] eyd3OXAZgV = {48, 48, 57, 0};

    public static long BsUTWEAMAI(InputStream inputStream, int i) {
        byte[] eyd3OXAZgV2 = eyd3OXAZgV(inputStream, i);
        long j = 0;
        for (int i2 = 0; i2 < i; i2++) {
            j += ((long) (eyd3OXAZgV2[i2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)) << (i2 * 8);
        }
        return j;
    }

    public static byte[] DxDJysLV5r(FileInputStream fileInputStream, int i, int i2) {
        Inflater inflater = new Inflater();
        try {
            byte[] bArr = new byte[i2];
            byte[] bArr2 = new byte[2048];
            int i3 = 0;
            int i4 = 0;
            while (!inflater.finished() && !inflater.needsDictionary() && i3 < i) {
                int read = fileInputStream.read(bArr2);
                if (read >= 0) {
                    inflater.setInput(bArr2, 0, read);
                    i4 += inflater.inflate(bArr, i4, i2 - i4);
                    i3 += read;
                } else {
                    throw new IllegalStateException("Invalid zip data. Stream ended after $totalBytesRead bytes. Expected " + i + " bytes");
                }
            }
            if (i3 != i) {
                throw new IllegalStateException("Didn't read enough bytes during decompression. expected=" + i + " actual=" + i3);
            } else if (inflater.finished()) {
                inflater.end();
                return bArr;
            } else {
                throw new IllegalStateException("Inflater did not finish");
            }
        } catch (DataFormatException e) {
            throw new IllegalStateException(e.getMessage());
        } catch (Throwable th) {
            inflater.end();
            throw th;
        }
    }

    public static byte[] HISPj7KHQ7(byte[] bArr) {
        DeflaterOutputStream deflaterOutputStream;
        Deflater deflater = new Deflater(1);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream, deflater);
            deflaterOutputStream.write(bArr);
            deflaterOutputStream.close();
            deflater.end();
            return byteArrayOutputStream.toByteArray();
        } catch (Throwable th) {
            deflater.end();
            throw th;
        }
        throw th;
    }

    public static void R7N8DF4OVS(ByteArrayOutputStream byteArrayOutputStream, long j, int i) {
        byte[] bArr = new byte[i];
        for (int i2 = 0; i2 < i; i2++) {
            bArr[i2] = (byte) ((int) ((j >> (i2 * 8)) & 255));
        }
        byteArrayOutputStream.write(bArr);
    }

    public static boolean Wja3o2vx62(File file) {
        if (file.isDirectory()) {
            File[] listFiles = file.listFiles();
            if (listFiles == null) {
                return false;
            }
            int length = listFiles.length;
            boolean z = true;
            for (int i = 0; i < length; i++) {
                z = Wja3o2vx62(listFiles[i]) && z;
            }
            return z;
        }
        file.delete();
        return true;
    }

    public static void cWbN6pumKk(int i, ByteArrayOutputStream byteArrayOutputStream) {
        R7N8DF4OVS(byteArrayOutputStream, (long) i, 2);
    }

    public static byte[] eyd3OXAZgV(InputStream inputStream, int i) {
        byte[] bArr = new byte[i];
        int i2 = 0;
        while (i2 < i) {
            int read = inputStream.read(bArr, i2, i - i2);
            if (read >= 0) {
                i2 += read;
            } else {
                throw new IllegalStateException(C2371HISPj7KHQ7.cWbN6pumKk(i, "Not enough bytes to read: "));
            }
        }
        return bArr;
    }
}
