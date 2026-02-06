package oOOO0O0O.o00OOO;

import oOOO0O0O.o00O00O.C1913OooOOOo;
import oOOO0O0O.o00O00O.C1918OooOo0O;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O0OoO.C2186OooOOo;

/* renamed from: oOOO0O0O.o00OOO.OooOoo0  reason: case insensitive filesystem */
public final class C2312OooOoo0 implements C2321Oooo0oO {
    private static final int DEFAULT_SECTION_BUFFER_LENGTH = 32;
    private static final int MAX_SECTION_LENGTH = 4098;
    private static final int SECTION_HEADER_LENGTH = 3;
    private int bytesRead;
    private final C2310OooOoOO reader;
    private final C1913OooOOOo sectionData = new C1913OooOOOo(32);
    private boolean sectionSyntaxIndicator;
    private int totalSectionLength;
    private boolean waitingForPayloadStart;

    public C2312OooOoo0(C2310OooOoOO oooOoOO) {
        this.reader = oooOoOO;
    }

    public final void HISPj7KHQ7(C1918OooOo0O oooOo0O, C2186OooOOo oooOOo, C2319Oooo0o oooo0o) {
        this.reader.HISPj7KHQ7(oooOo0O, oooOOo, oooo0o);
        this.waitingForPayloadStart = true;
    }

    public final void Wja3o2vx62(int i, C1913OooOOOo oooOOOo) {
        boolean z = (i & 1) != 0;
        int BsUTWEAMAI = z ? oooOOOo.BsUTWEAMAI() + oooOOOo.OooOOo() : -1;
        if (this.waitingForPayloadStart) {
            if (z) {
                this.waitingForPayloadStart = false;
                oooOOOo.OooOooO(BsUTWEAMAI);
                this.bytesRead = 0;
            } else {
                return;
            }
        }
        while (oooOOOo.HISPj7KHQ7() > 0) {
            int i2 = this.bytesRead;
            if (i2 < 3) {
                if (i2 == 0) {
                    int OooOOo = oooOOOo.OooOOo();
                    oooOOOo.OooOooO(oooOOOo.BsUTWEAMAI() - 1);
                    if (OooOOo == 255) {
                        this.waitingForPayloadStart = true;
                        return;
                    }
                }
                int min = Math.min(oooOOOo.HISPj7KHQ7(), 3 - this.bytesRead);
                oooOOOo.OooO00o(this.sectionData.DxDJysLV5r(), this.bytesRead, min);
                int i3 = this.bytesRead + min;
                this.bytesRead = i3;
                if (i3 == 3) {
                    this.sectionData.OooOooO(0);
                    this.sectionData.OooOoo(3);
                    this.sectionData.OooOooo(1);
                    int OooOOo2 = this.sectionData.OooOOo();
                    int OooOOo3 = this.sectionData.OooOOo();
                    this.sectionSyntaxIndicator = (OooOOo2 & 128) != 0;
                    this.totalSectionLength = (((OooOOo2 & 15) << 8) | OooOOo3) + 3;
                    int Wja3o2vx62 = this.sectionData.Wja3o2vx62();
                    int i4 = this.totalSectionLength;
                    if (Wja3o2vx62 < i4) {
                        this.sectionData.eyd3OXAZgV(Math.min(MAX_SECTION_LENGTH, Math.max(i4, this.sectionData.Wja3o2vx62() * 2)));
                    }
                }
            } else {
                int min2 = Math.min(oooOOOo.HISPj7KHQ7(), this.totalSectionLength - this.bytesRead);
                oooOOOo.OooO00o(this.sectionData.DxDJysLV5r(), this.bytesRead, min2);
                int i5 = this.bytesRead + min2;
                this.bytesRead = i5;
                int i6 = this.totalSectionLength;
                if (i5 != i6) {
                    continue;
                } else {
                    if (this.sectionSyntaxIndicator) {
                        if (C1919OooOo0o.OooO0O0(0, this.totalSectionLength, -1, this.sectionData.DxDJysLV5r()) != 0) {
                            this.waitingForPayloadStart = true;
                            return;
                        }
                        this.sectionData.OooOoo(this.totalSectionLength - 4);
                    } else {
                        this.sectionData.OooOoo(i6);
                    }
                    this.sectionData.OooOooO(0);
                    this.reader.Wja3o2vx62(this.sectionData);
                    this.bytesRead = 0;
                }
            }
        }
    }

    public final void seek() {
        this.waitingForPayloadStart = true;
    }
}
