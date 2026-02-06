package oOOO0O0O.o00OOOOo;

import java.io.RandomAccessFile;
import java.util.zip.ZipException;

public abstract class DxDJysLV5r {
    private static final int BUFFER_SIZE = 16384;
    private static final int ENDHDR = 22;
    private static final int ENDSIG = 101010256;

    /* JADX WARNING: type inference failed for: r0v6, types: [oOOO0O0O.o00OOOOo.eyd3OXAZgV, java.lang.Object] */
    public static eyd3OXAZgV HISPj7KHQ7(RandomAccessFile randomAccessFile) {
        long length = randomAccessFile.length();
        long j = length - 22;
        long j2 = 0;
        if (j >= 0) {
            long j3 = length - 65558;
            if (j3 >= 0) {
                j2 = j3;
            }
            int reverseBytes = Integer.reverseBytes(ENDSIG);
            do {
                randomAccessFile.seek(j);
                if (randomAccessFile.readInt() == reverseBytes) {
                    randomAccessFile.skipBytes(2);
                    randomAccessFile.skipBytes(2);
                    randomAccessFile.skipBytes(2);
                    randomAccessFile.skipBytes(2);
                    ? obj = new Object();
                    obj.Wja3o2vx62 = ((long) Integer.reverseBytes(randomAccessFile.readInt())) & 4294967295L;
                    obj.HISPj7KHQ7 = ((long) Integer.reverseBytes(randomAccessFile.readInt())) & 4294967295L;
                    return obj;
                }
                j--;
            } while (j >= j2);
            throw new ZipException("End Of Central Directory signature not found");
        }
        throw new ZipException("File too short to be a zip file: " + randomAccessFile.length());
    }
}
