package oOOO0O0O.o0oO0O0o;

import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
import oOOO0O0O.o0O00OO.C3627OooOoo;
import oOOO0O0O.o0O00OOO.Wja3o2vx62;
import oOOO0O0O.o0OoO00O.C4725DxDJysLV5r;
import oOOO0O0O.o0OoO00O.C4729OyIbF7L6XB;
import oOOO0O0O.o0OoO00O.C4731SJowARcXwM;
import oOOO0O0O.o0OoO00O.C4734eyd3OXAZgV;

public final class OooO0o implements C4729OyIbF7L6XB {
    private static final String TAG = "StreamGifDecoder";
    private final Wja3o2vx62 byteArrayPool;
    private final C4729OyIbF7L6XB byteBufferDecoder;
    private final List<C4734eyd3OXAZgV> parsers;

    public OooO0o(List list, C4813eyd3OXAZgV eyd3oxazgv, Wja3o2vx62 wja3o2vx62) {
        this.parsers = list;
        this.byteBufferDecoder = eyd3oxazgv;
        this.byteArrayPool = wja3o2vx62;
    }

    public final C3627OooOoo HISPj7KHQ7(Object obj, int i, int i2, C4731SJowARcXwM sJowARcXwM) {
        byte[] bArr;
        InputStream inputStream = (InputStream) obj;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(16384);
        try {
            byte[] bArr2 = new byte[16384];
            while (true) {
                int read = inputStream.read(bArr2);
                if (read == -1) {
                    break;
                }
                byteArrayOutputStream.write(bArr2, 0, read);
            }
            byteArrayOutputStream.flush();
            bArr = byteArrayOutputStream.toByteArray();
        } catch (IOException e) {
            if (Log.isLoggable(TAG, 5)) {
                Log.w(TAG, "Error reading data from stream", e);
            }
            bArr = null;
        }
        if (bArr == null) {
            return null;
        }
        return this.byteBufferDecoder.HISPj7KHQ7(ByteBuffer.wrap(bArr), i, i2, sJowARcXwM);
    }

    public final boolean Wja3o2vx62(Object obj, C4731SJowARcXwM sJowARcXwM) {
        return !((Boolean) sJowARcXwM.eyd3OXAZgV(C4807OooO0o0.Wja3o2vx62)).booleanValue() && C4725DxDJysLV5r.Wja3o2vx62(this.parsers, (InputStream) obj, this.byteArrayPool) == ImageHeaderParser$ImageType.GIF;
    }
}
