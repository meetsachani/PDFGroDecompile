package oOOO0O0O.o0OOoOo;

import oOOO0O0O.o0OOo0oO.C4319OooO0oo;
import oOOO0O0O.o0Oo0Oo.C4643OooOoo0;
import oOOO0O0O.o0Oo0Oo.C4649Oooo0OO;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

/* renamed from: oOOO0O0O.o0OOoOo.OooOoO0  reason: case insensitive filesystem */
public final class C4435OooOoO0 implements C4444Oooo0O0 {
    private static final int DEFAULT_SECTION_BUFFER_LENGTH = 32;
    private static final int MAX_SECTION_LENGTH = 4098;
    private static final int SECTION_HEADER_LENGTH = 3;
    private int bytesRead;
    private final C4429OooOo reader;
    private final C4643OooOoo0 sectionData = new C4643OooOoo0(32);
    private boolean sectionSyntaxIndicator;
    private int totalSectionLength;
    private boolean waitingForPayloadStart;

    public C4435OooOoO0(C4429OooOo oooOo) {
        this.reader = oooOo;
    }

    public final void HISPj7KHQ7(int i, C4643OooOoo0 oooOoo0) {
        boolean z = (i & 1) != 0;
        int BsUTWEAMAI = z ? oooOoo0.BsUTWEAMAI() + oooOoo0.OooOOOo() : -1;
        if (this.waitingForPayloadStart) {
            if (z) {
                this.waitingForPayloadStart = false;
                oooOoo0.OooOoOO(BsUTWEAMAI);
                this.bytesRead = 0;
            } else {
                return;
            }
        }
        while (oooOoo0.HISPj7KHQ7() > 0) {
            int i2 = this.bytesRead;
            if (i2 < 3) {
                if (i2 == 0) {
                    int OooOOOo = oooOoo0.OooOOOo();
                    oooOoo0.OooOoOO(oooOoo0.BsUTWEAMAI() - 1);
                    if (OooOOOo == 255) {
                        this.waitingForPayloadStart = true;
                        return;
                    }
                }
                int min = Math.min(oooOoo0.HISPj7KHQ7(), 3 - this.bytesRead);
                oooOoo0.OyIbF7L6XB(this.sectionData.DxDJysLV5r(), this.bytesRead, min);
                int i3 = this.bytesRead + min;
                this.bytesRead = i3;
                if (i3 == 3) {
                    this.sectionData.OooOoOO(0);
                    this.sectionData.OooOoO(3);
                    this.sectionData.OooOoo0(1);
                    int OooOOOo2 = this.sectionData.OooOOOo();
                    int OooOOOo3 = this.sectionData.OooOOOo();
                    this.sectionSyntaxIndicator = (OooOOOo2 & 128) != 0;
                    this.totalSectionLength = (((OooOOOo2 & 15) << 8) | OooOOOo3) + 3;
                    int Wja3o2vx62 = this.sectionData.Wja3o2vx62();
                    int i4 = this.totalSectionLength;
                    if (Wja3o2vx62 < i4) {
                        this.sectionData.eyd3OXAZgV(Math.min(MAX_SECTION_LENGTH, Math.max(i4, this.sectionData.Wja3o2vx62() * 2)));
                    }
                }
            } else {
                int min2 = Math.min(oooOoo0.HISPj7KHQ7(), this.totalSectionLength - this.bytesRead);
                oooOoo0.OyIbF7L6XB(this.sectionData.DxDJysLV5r(), this.bytesRead, min2);
                int i5 = this.bytesRead + min2;
                this.bytesRead = i5;
                int i6 = this.totalSectionLength;
                if (i5 != i6) {
                    continue;
                } else {
                    if (this.sectionSyntaxIndicator) {
                        if (C4650Oooo0o0.OooO0O0(this.totalSectionLength, this.sectionData.DxDJysLV5r()) != 0) {
                            this.waitingForPayloadStart = true;
                            return;
                        }
                        this.sectionData.OooOoO(this.totalSectionLength - 4);
                    } else {
                        this.sectionData.OooOoO(i6);
                    }
                    this.sectionData.OooOoOO(0);
                    this.reader.HISPj7KHQ7(this.sectionData);
                    this.bytesRead = 0;
                }
            }
        }
    }

    public final void Wja3o2vx62(C4649Oooo0OO oooo0OO, C4319OooO0oo oooO0oo, Oooo0 oooo0) {
        this.reader.Wja3o2vx62(oooo0OO, oooO0oo, oooo0);
        this.waitingForPayloadStart = true;
    }

    public final void seek() {
        this.waitingForPayloadStart = true;
    }
}
