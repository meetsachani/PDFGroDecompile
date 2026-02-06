package oOOO0O0O.o0OoO00O;

import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import com.bumptech.glide.load.resource.bitmap.HISPj7KHQ7;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
import oOOO0O0O.o0O00OOO.Wja3o2vx62;

/* renamed from: oOOO0O0O.o0OoO00O.DxDJysLV5r  reason: case insensitive filesystem */
public abstract class C4725DxDJysLV5r {
    private static final int MARK_READ_LIMIT = 5242880;

    public static int HISPj7KHQ7(List list, InputStream inputStream, Wja3o2vx62 wja3o2vx62) {
        if (inputStream == null) {
            return -1;
        }
        if (!inputStream.markSupported()) {
            inputStream = new HISPj7KHQ7(inputStream, wja3o2vx62);
        }
        inputStream.mark(MARK_READ_LIMIT);
        int size = list.size();
        int i = 0;
        while (i < size) {
            try {
                int HISPj7KHQ7 = ((C4734eyd3OXAZgV) list.get(i)).HISPj7KHQ7(inputStream, wja3o2vx62);
                if (HISPj7KHQ7 != -1) {
                    return HISPj7KHQ7;
                }
                i++;
            } finally {
                inputStream.reset();
            }
        }
        return -1;
    }

    /* JADX INFO: finally extract failed */
    public static ImageHeaderParser$ImageType Wja3o2vx62(List list, InputStream inputStream, Wja3o2vx62 wja3o2vx62) {
        if (inputStream == null) {
            return ImageHeaderParser$ImageType.UNKNOWN;
        }
        if (!inputStream.markSupported()) {
            inputStream = new HISPj7KHQ7(inputStream, wja3o2vx62);
        }
        inputStream.mark(MARK_READ_LIMIT);
        int size = list.size();
        int i = 0;
        while (i < size) {
            try {
                ImageHeaderParser$ImageType DxDJysLV5r = ((C4734eyd3OXAZgV) list.get(i)).DxDJysLV5r(inputStream);
                inputStream.reset();
                if (DxDJysLV5r != ImageHeaderParser$ImageType.UNKNOWN) {
                    return DxDJysLV5r;
                }
                i++;
            } catch (Throwable th) {
                inputStream.reset();
                throw th;
            }
        }
        return ImageHeaderParser$ImageType.UNKNOWN;
    }

    /* JADX INFO: finally extract failed */
    public static ImageHeaderParser$ImageType eyd3OXAZgV(List list, ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            return ImageHeaderParser$ImageType.UNKNOWN;
        }
        int size = list.size();
        int i = 0;
        while (i < size) {
            try {
                ImageHeaderParser$ImageType Wja3o2vx62 = ((C4734eyd3OXAZgV) list.get(i)).Wja3o2vx62(byteBuffer);
                oOOO0O0O.o0O0OO0O.Wja3o2vx62.eyd3OXAZgV(byteBuffer);
                if (Wja3o2vx62 != ImageHeaderParser$ImageType.UNKNOWN) {
                    return Wja3o2vx62;
                }
                i++;
            } catch (Throwable th) {
                oOOO0O0O.o0O0OO0O.Wja3o2vx62.eyd3OXAZgV(byteBuffer);
                throw th;
            }
        }
        return ImageHeaderParser$ImageType.UNKNOWN;
    }
}
