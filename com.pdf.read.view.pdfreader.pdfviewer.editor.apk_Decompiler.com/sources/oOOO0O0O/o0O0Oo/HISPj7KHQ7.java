package oOOO0O0O.o0o0Oo;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.ArrayList;
import java.util.Collections;
import java.util.regex.Pattern;
import oOOO0O0O.o00O00.Wja3o2vx62;
import oOOO0O0O.o00O00O.C1913OooOOOo;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O00O.R7N8DF4OVS;
import oOOO0O0O.o00OO0o.C2265OooO0oO;
import oOOO0O0O.o00OO0o.C2266OooO0oo;
import oOOO0O0O.o00OO0o.C2274eyd3OXAZgV;
import oOOO0O0O.o0Ooo0oO.C5391OyIbF7L6XB;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

public final class HISPj7KHQ7 implements C2266OooO0oo {
    private static final int BOX_HEADER_SIZE = 8;
    private static final int TYPE_payl = 1885436268;
    private static final int TYPE_sttg = 1937011815;
    private static final int TYPE_vttc = 1987343459;
    private final C1913OooOOOo parsableByteArray = new C1913OooOOOo();

    public final void HISPj7KHQ7(byte[] bArr, int i, int i2, C2265OooO0oO oooO0oO, R7N8DF4OVS r7n8df4ovs) {
        Wja3o2vx62 wja3o2vx62;
        int i3 = i;
        this.parsableByteArray.OooOoo0(bArr, i3 + i2);
        this.parsableByteArray.OooOooO(i3);
        ArrayList arrayList = new ArrayList();
        while (this.parsableByteArray.HISPj7KHQ7() > 0) {
            C8253OooO0Oo.OooO(this.parsableByteArray.HISPj7KHQ7() >= 8, "Incomplete Mp4Webvtt Top Level box header found.");
            int OooO0OO = this.parsableByteArray.OooO0OO();
            if (this.parsableByteArray.OooO0OO() == TYPE_vttc) {
                C1913OooOOOo oooOOOo = this.parsableByteArray;
                int i4 = OooO0OO - 8;
                CharSequence charSequence = null;
                oOOO0O0O.o00O00.HISPj7KHQ7 hISPj7KHQ7 = null;
                while (i4 > 0) {
                    C8253OooO0Oo.OooO(i4 >= 8, "Incomplete vtt cue box header found.");
                    int OooO0OO2 = oooOOOo.OooO0OO();
                    int OooO0OO3 = oooOOOo.OooO0OO();
                    int i5 = OooO0OO2 - 8;
                    byte[] DxDJysLV5r = oooOOOo.DxDJysLV5r();
                    int BsUTWEAMAI = oooOOOo.BsUTWEAMAI();
                    int i6 = C1919OooOo0o.HISPj7KHQ7;
                    String str = new String(DxDJysLV5r, BsUTWEAMAI, i5, C5391OyIbF7L6XB.eyd3OXAZgV);
                    oooOOOo.OooOooo(i5);
                    i4 = (i4 - 8) - i5;
                    if (OooO0OO3 == TYPE_sttg) {
                        SJowARcXwM sJowARcXwM = new SJowARcXwM();
                        OyIbF7L6XB.BsUTWEAMAI(str, sJowARcXwM);
                        hISPj7KHQ7 = sJowARcXwM.HISPj7KHQ7();
                    } else if (OooO0OO3 == TYPE_payl) {
                        charSequence = OyIbF7L6XB.R7N8DF4OVS((String) null, str.trim(), Collections.emptyList());
                    }
                }
                if (charSequence == null) {
                    charSequence = "";
                }
                if (hISPj7KHQ7 != null) {
                    hISPj7KHQ7.OooO0o(charSequence);
                    wja3o2vx62 = hISPj7KHQ7.HISPj7KHQ7();
                } else {
                    Pattern pattern = OyIbF7L6XB.HISPj7KHQ7;
                    SJowARcXwM sJowARcXwM2 = new SJowARcXwM();
                    sJowARcXwM2.eyd3OXAZgV = charSequence;
                    wja3o2vx62 = sJowARcXwM2.HISPj7KHQ7().HISPj7KHQ7();
                }
                arrayList.add(wja3o2vx62);
            } else {
                this.parsableByteArray.OooOooo(OooO0OO - 8);
            }
        }
        r7n8df4ovs.accept(new C2274eyd3OXAZgV(arrayList, C.TIME_UNSET, C.TIME_UNSET));
    }

    public final int eyd3OXAZgV() {
        return 2;
    }
}
