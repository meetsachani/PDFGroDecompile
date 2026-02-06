package oOOO0O0O.o0OOoo;

import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.dvbsi.AppInfoTable;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.o0OOoo0o.C4486DxDJysLV5r;
import oOOO0O0O.o0Oo0Oo.C4641OooOoOO;
import oOOO0O0O.o0Ooo0oO.C5391OyIbF7L6XB;

/* renamed from: oOOO0O0O.o0OOoo.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C4466HISPj7KHQ7 extends DxDJysLV5r {
    private static final int DESCRIPTOR_SIMPLE_APPLICATION_LOCATION = 21;
    private static final int DESCRIPTOR_TRANSPORT_PROTOCOL = 2;
    private static final int TRANSPORT_PROTOCOL_HTTP = 3;

    public final Metadata OooO0O0(C4486DxDJysLV5r dxDJysLV5r, ByteBuffer byteBuffer) {
        if (byteBuffer.get() != 116) {
            return null;
        }
        C4641OooOoOO oooOoOO = new C4641OooOoOO(byteBuffer.array(), byteBuffer.limit());
        oooOoOO.OooO0o0(12);
        int DxDJysLV5r = (oooOoOO.DxDJysLV5r() + oooOoOO.SJowARcXwM(12)) - 4;
        oooOoOO.OooO0o0(44);
        oooOoOO.OooO0o(oooOoOO.SJowARcXwM(12));
        oooOoOO.OooO0o0(16);
        ArrayList arrayList = new ArrayList();
        while (oooOoOO.DxDJysLV5r() < DxDJysLV5r) {
            oooOoOO.OooO0o0(48);
            int SJowARcXwM = oooOoOO.SJowARcXwM(8);
            oooOoOO.OooO0o0(4);
            int DxDJysLV5r2 = oooOoOO.DxDJysLV5r() + oooOoOO.SJowARcXwM(12);
            String str = null;
            String str2 = null;
            while (oooOoOO.DxDJysLV5r() < DxDJysLV5r2) {
                int SJowARcXwM2 = oooOoOO.SJowARcXwM(8);
                int SJowARcXwM3 = oooOoOO.SJowARcXwM(8);
                int DxDJysLV5r3 = oooOoOO.DxDJysLV5r() + SJowARcXwM3;
                if (SJowARcXwM2 == 2) {
                    int SJowARcXwM4 = oooOoOO.SJowARcXwM(16);
                    oooOoOO.OooO0o0(8);
                    if (SJowARcXwM4 != 3) {
                    }
                    while (oooOoOO.DxDJysLV5r() < DxDJysLV5r3) {
                        int SJowARcXwM5 = oooOoOO.SJowARcXwM(8);
                        Charset charset = C5391OyIbF7L6XB.HISPj7KHQ7;
                        byte[] bArr = new byte[SJowARcXwM5];
                        oooOoOO.OooO00o(SJowARcXwM5, bArr);
                        str = new String(bArr, charset);
                        int SJowARcXwM6 = oooOoOO.SJowARcXwM(8);
                        for (int i = 0; i < SJowARcXwM6; i++) {
                            oooOoOO.OooO0o(oooOoOO.SJowARcXwM(8));
                        }
                    }
                } else if (SJowARcXwM2 == 21) {
                    Charset charset2 = C5391OyIbF7L6XB.HISPj7KHQ7;
                    byte[] bArr2 = new byte[SJowARcXwM3];
                    oooOoOO.OooO00o(SJowARcXwM3, bArr2);
                    str2 = new String(bArr2, charset2);
                }
                oooOoOO.OooO0OO(DxDJysLV5r3 * 8);
            }
            oooOoOO.OooO0OO(DxDJysLV5r2 * 8);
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
