package oOOO0O0O.o0oOo0o0;

import com.google.android.exoplayer2.text.SubtitleDecoderException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.regex.Pattern;
import oOOO0O0O.o0Oo0O0.C4560HISPj7KHQ7;
import oOOO0O0O.o0Oo0O0.C4567Wja3o2vx62;
import oOOO0O0O.o0Oo0O0.OooO00o;
import oOOO0O0O.o0Oo0O0.OyIbF7L6XB;
import oOOO0O0O.o0Oo0Oo.C4643OooOoo0;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;
import oOOO0O0O.o0Ooo0oO.C5391OyIbF7L6XB;
import oOOO0O0O.o0o0Oo.SJowARcXwM;

/* renamed from: oOOO0O0O.o0oOo0o0.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C4834HISPj7KHQ7 extends OyIbF7L6XB {
    private static final int BOX_HEADER_SIZE = 8;
    private static final int TYPE_payl = 1885436268;
    private static final int TYPE_sttg = 1937011815;
    private static final int TYPE_vttc = 1987343459;
    private final C4643OooOoo0 sampleData = new C4643OooOoo0();

    public C4834HISPj7KHQ7() {
        super("Mp4WebvttDecoder");
    }

    public final OooO00o R7N8DF4OVS(byte[] bArr, int i, boolean z) {
        C4567Wja3o2vx62 wja3o2vx62;
        this.sampleData.OooOoO0(bArr, i);
        ArrayList arrayList = new ArrayList();
        while (this.sampleData.HISPj7KHQ7() > 0) {
            if (this.sampleData.HISPj7KHQ7() >= 8) {
                int OooO00o = this.sampleData.OooO00o();
                if (this.sampleData.OooO00o() == TYPE_vttc) {
                    C4643OooOoo0 oooOoo0 = this.sampleData;
                    int i2 = OooO00o - 8;
                    CharSequence charSequence = null;
                    C4560HISPj7KHQ7 hISPj7KHQ7 = null;
                    while (i2 > 0) {
                        if (i2 >= 8) {
                            int OooO00o2 = oooOoo0.OooO00o();
                            int OooO00o3 = oooOoo0.OooO00o();
                            int i3 = OooO00o2 - 8;
                            byte[] DxDJysLV5r = oooOoo0.DxDJysLV5r();
                            int BsUTWEAMAI = oooOoo0.BsUTWEAMAI();
                            int i4 = C4650Oooo0o0.HISPj7KHQ7;
                            String str = new String(DxDJysLV5r, BsUTWEAMAI, i3, C5391OyIbF7L6XB.eyd3OXAZgV);
                            oooOoo0.OooOoo0(i3);
                            i2 = (i2 - 8) - i3;
                            if (OooO00o3 == TYPE_sttg) {
                                SJowARcXwM sJowARcXwM = new SJowARcXwM();
                                C4835OooO00o.BsUTWEAMAI(str, sJowARcXwM);
                                hISPj7KHQ7 = sJowARcXwM.Wja3o2vx62();
                            } else if (OooO00o3 == TYPE_payl) {
                                charSequence = C4835OooO00o.R7N8DF4OVS((String) null, str.trim(), Collections.emptyList());
                            }
                        } else {
                            throw new SubtitleDecoderException("Incomplete vtt cue box header found.");
                        }
                    }
                    if (charSequence == null) {
                        charSequence = "";
                    }
                    if (hISPj7KHQ7 != null) {
                        hISPj7KHQ7.OooO0o(charSequence);
                        wja3o2vx62 = hISPj7KHQ7.HISPj7KHQ7();
                    } else {
                        Pattern pattern = C4835OooO00o.HISPj7KHQ7;
                        SJowARcXwM sJowARcXwM2 = new SJowARcXwM();
                        sJowARcXwM2.eyd3OXAZgV = charSequence;
                        wja3o2vx62 = sJowARcXwM2.Wja3o2vx62().HISPj7KHQ7();
                    }
                    arrayList.add(wja3o2vx62);
                } else {
                    this.sampleData.OooOoo0(OooO00o - 8);
                }
            } else {
                throw new SubtitleDecoderException("Incomplete Mp4Webvtt Top Level box header found.");
            }
        }
        return new C4841Wja3o2vx62(arrayList);
    }
}
