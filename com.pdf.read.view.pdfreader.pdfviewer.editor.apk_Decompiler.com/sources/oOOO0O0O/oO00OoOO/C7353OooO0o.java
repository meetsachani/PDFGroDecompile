package oOOO0O0O.oO00OoOO;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import com.gemalto.jp2.JP2Decoder;
import com.gemalto.jp2.JP2Encoder;
import com.tom_roush.pdfbox.filter.MissingImageReaderException;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.io.OutputStream;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oO00o00o.cWbN6pumKk;
import oOOO0O0O.oOOoOOO0.C9556DxDJysLV5r;
import oOOO0O0O.oOOoOOO0.C9559OooO00o;
import oOOO0O0O.oOOoOOO0.C9566OooO0oo;
import oOOO0O0O.oOOoOOO0.C9570OooOOO0;
import oOOO0O0O.oOOoOOO0.C9574Wja3o2vx62;

/* renamed from: oOOO0O0O.oO00OoOO.OooO0o  reason: case insensitive filesystem */
public final class C7353OooO0o extends C7352OooO0Oo {
    private static final int CACHE_SIZE = 1024;

    public static Bitmap R7N8DF4OVS(InputStream inputStream, C7351OooO0OO oooO0OO) {
        try {
            Class.forName("com.gemalto.jp2.JP2Decoder");
            Bitmap decode = new JP2Decoder(inputStream).decode();
            C9556DxDJysLV5r Wja3o2vx62 = oooO0OO.Wja3o2vx62();
            if (!Wja3o2vx62.OooOoOO(C9559OooO00o.o000oo00)) {
                Wja3o2vx62.o000OO(C9559OooO00o.o0OoO0o, (C9574Wja3o2vx62) null);
            }
            Wja3o2vx62.o0000O0(C9559OooO00o.o00OO0oo, decode.getWidth());
            Wja3o2vx62.o0000O0(C9559OooO00o.o000o0o0, decode.getHeight());
            if (!Wja3o2vx62.OooOo0o(C9559OooO00o.o000O00O)) {
                oooO0OO.eyd3OXAZgV(new cWbN6pumKk(decode.getColorSpace()));
            }
            return decode;
        } catch (ClassNotFoundException unused) {
            throw new MissingImageReaderException("Cannot read JPX image: JP2Android is not installed.");
        }
    }

    public final void DxDJysLV5r(InputStream inputStream, OutputStream outputStream, C9570OooOOO0 oooOOO0) {
        C4651Wja3o2vx62.OooOOOO(new ByteArrayInputStream(new JP2Encoder(BitmapFactory.decodeStream(inputStream)).encode()), outputStream);
        outputStream.flush();
    }

    public final C7351OooO0OO HISPj7KHQ7(InputStream inputStream, OutputStream outputStream, C9566OooO0oo oooO0oo, int i) {
        return Wja3o2vx62(inputStream, outputStream, oooO0oo, i, C7350OooO0O0.HISPj7KHQ7);
    }

    public final C7351OooO0OO Wja3o2vx62(InputStream inputStream, OutputStream outputStream, C9566OooO0oo oooO0oo, int i, C7349OooO00o oooO00o) {
        C7351OooO0OO oooO0OO = new C7351OooO0OO(new C9556DxDJysLV5r());
        oooO0OO.Wja3o2vx62().OooOOOo(oooO0oo);
        Bitmap R7N8DF4OVS = R7N8DF4OVS(inputStream, oooO0OO);
        int height = R7N8DF4OVS.getHeight() * R7N8DF4OVS.getWidth();
        int[] iArr = new int[height];
        R7N8DF4OVS.getPixels(iArr, 0, R7N8DF4OVS.getWidth(), 0, 0, R7N8DF4OVS.getWidth(), R7N8DF4OVS.getHeight());
        byte[] bArr = new byte[3072];
        int i2 = 0;
        for (int i3 = 0; i3 < height; i3++) {
            if (i2 + 3 >= 3072) {
                outputStream.write(bArr, 0, i2);
                i2 = 0;
            }
            int i4 = iArr[i3];
            bArr[i2] = (byte) Color.red(i4);
            bArr[i2 + 1] = (byte) Color.green(i4);
            bArr[i2 + 2] = (byte) Color.blue(i4);
            i2 += 3;
        }
        outputStream.write(bArr, 0, i2);
        return oooO0OO;
    }
}
