package oOOO0O0O.o00O0oOo;

import androidx.media3.common.Metadata;
import androidx.media3.extractor.metadata.dvbsi.AppInfoTable;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o00O00O.OooOOOO;
import oOOO0O0O.o00O0oOO.C2240Wja3o2vx62;
import oOOO0O0O.o0Ooo0oO.C5391OyIbF7L6XB;
import oOOO0O0O.oOOO0OO0.Wja3o2vx62;

/* renamed from: oOOO0O0O.o00O0oOo.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C2241HISPj7KHQ7 extends Wja3o2vx62 {
    private static final int DESCRIPTOR_SIMPLE_APPLICATION_LOCATION = 21;
    private static final int DESCRIPTOR_TRANSPORT_PROTOCOL = 2;
    private static final int TRANSPORT_PROTOCOL_HTTP = 3;

    public final Metadata OooOOOo(C2240Wja3o2vx62 wja3o2vx62, ByteBuffer byteBuffer) {
        if (byteBuffer.get() != 116) {
            return null;
        }
        OooOOOO oooOOOO = new OooOOOO(byteBuffer.array(), byteBuffer.limit());
        oooOOOO.OooO0oO(12);
        int DxDJysLV5r = (oooOOOO.DxDJysLV5r() + oooOOOO.SJowARcXwM(12)) - 4;
        oooOOOO.OooO0oO(44);
        oooOOOO.OooO0oo(oooOOOO.SJowARcXwM(12));
        oooOOOO.OooO0oO(16);
        ArrayList arrayList = new ArrayList();
        while (oooOOOO.DxDJysLV5r() < DxDJysLV5r) {
            oooOOOO.OooO0oO(48);
            int SJowARcXwM = oooOOOO.SJowARcXwM(8);
            oooOOOO.OooO0oO(4);
            int DxDJysLV5r2 = oooOOOO.DxDJysLV5r() + oooOOOO.SJowARcXwM(12);
            String str = null;
            String str2 = null;
            while (oooOOOO.DxDJysLV5r() < DxDJysLV5r2) {
                int SJowARcXwM2 = oooOOOO.SJowARcXwM(8);
                int SJowARcXwM3 = oooOOOO.SJowARcXwM(8);
                int DxDJysLV5r3 = oooOOOO.DxDJysLV5r() + SJowARcXwM3;
                if (SJowARcXwM2 == 2) {
                    int SJowARcXwM4 = oooOOOO.SJowARcXwM(16);
                    oooOOOO.OooO0oO(8);
                    if (SJowARcXwM4 != 3) {
                    }
                    while (oooOOOO.DxDJysLV5r() < DxDJysLV5r3) {
                        int SJowARcXwM5 = oooOOOO.SJowARcXwM(8);
                        Charset charset = C5391OyIbF7L6XB.HISPj7KHQ7;
                        byte[] bArr = new byte[SJowARcXwM5];
                        oooOOOO.OooO0O0(SJowARcXwM5, bArr);
                        str = new String(bArr, charset);
                        int SJowARcXwM6 = oooOOOO.SJowARcXwM(8);
                        for (int i = 0; i < SJowARcXwM6; i++) {
                            oooOOOO.OooO0oo(oooOOOO.SJowARcXwM(8));
                        }
                    }
                } else if (SJowARcXwM2 == 21) {
                    Charset charset2 = C5391OyIbF7L6XB.HISPj7KHQ7;
                    byte[] bArr2 = new byte[SJowARcXwM3];
                    oooOOOO.OooO0O0(SJowARcXwM3, bArr2);
                    str2 = new String(bArr2, charset2);
                }
                oooOOOO.OooO0o0(DxDJysLV5r3 * 8);
            }
            oooOOOO.OooO0o0(DxDJysLV5r2 * 8);
            if (!(str == null || str2 == null)) {
                arrayList.add(new AppInfoTable(SJowARcXwM, str.concat(str2)));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata((List) arrayList);
    }
}
