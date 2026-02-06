package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.ArrayList;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o0OOoo0o.C4487HISPj7KHQ7;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

public final class TextInformationFrame extends Id3Frame {
    public static final Parcelable.Creator<TextInformationFrame> CREATOR = new C4487HISPj7KHQ7(18);
    public final String o0000OO;
    public final String o0000OOO;

    public TextInformationFrame(String str, String str2, String str3) {
        super(str);
        this.o0000OO = str2;
        this.o0000OOO = str3;
    }

    public static ArrayList HISPj7KHQ7(String str) {
        ArrayList arrayList = new ArrayList();
        try {
            if (str.length() >= 10) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(8, 10))));
            } else if (str.length() >= 7) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
            } else if (str.length() >= 4) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
            }
            return arrayList;
        } catch (NumberFormatException unused) {
            return new ArrayList();
        }
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: No exception handlers in catch block: Catch:{  } */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooOOOo(oOOO0O0O.o0OOo0O.C4185OoooOoo r10) {
        /*
            r9 = this;
            r0 = 4
            java.lang.String r1 = r9.o0000OO0
            r1.getClass()
            r2 = 3
            r3 = 0
            r4 = 2
            r5 = 1
            java.lang.String r6 = r9.o0000OOO
            r7 = -1
            int r8 = r1.hashCode()
            switch(r8) {
                case 82815: goto L_0x0126;
                case 82878: goto L_0x011a;
                case 82897: goto L_0x010e;
                case 83253: goto L_0x0102;
                case 83254: goto L_0x00f6;
                case 83255: goto L_0x00ea;
                case 83341: goto L_0x00de;
                case 83378: goto L_0x00d2;
                case 83536: goto L_0x00c4;
                case 83552: goto L_0x00b6;
                case 2567331: goto L_0x00a8;
                case 2569357: goto L_0x009a;
                case 2569891: goto L_0x008c;
                case 2570401: goto L_0x007f;
                case 2570410: goto L_0x0072;
                case 2571565: goto L_0x0065;
                case 2575251: goto L_0x0058;
                case 2581512: goto L_0x004b;
                case 2581513: goto L_0x003e;
                case 2581514: goto L_0x0031;
                case 2583398: goto L_0x0024;
                case 2590194: goto L_0x0017;
                default: goto L_0x0014;
            }
        L_0x0014:
            r1 = r7
            goto L_0x0131
        L_0x0017:
            java.lang.String r8 = "TYER"
            boolean r1 = r1.equals(r8)
            if (r1 != 0) goto L_0x0020
            goto L_0x0014
        L_0x0020:
            r1 = 21
            goto L_0x0131
        L_0x0024:
            java.lang.String r8 = "TRCK"
            boolean r1 = r1.equals(r8)
            if (r1 != 0) goto L_0x002d
            goto L_0x0014
        L_0x002d:
            r1 = 20
            goto L_0x0131
        L_0x0031:
            java.lang.String r8 = "TPE3"
            boolean r1 = r1.equals(r8)
            if (r1 != 0) goto L_0x003a
            goto L_0x0014
        L_0x003a:
            r1 = 19
            goto L_0x0131
        L_0x003e:
            java.lang.String r8 = "TPE2"
            boolean r1 = r1.equals(r8)
            if (r1 != 0) goto L_0x0047
            goto L_0x0014
        L_0x0047:
            r1 = 18
            goto L_0x0131
        L_0x004b:
            java.lang.String r8 = "TPE1"
            boolean r1 = r1.equals(r8)
            if (r1 != 0) goto L_0x0054
            goto L_0x0014
        L_0x0054:
            r1 = 17
            goto L_0x0131
        L_0x0058:
            java.lang.String r8 = "TIT2"
            boolean r1 = r1.equals(r8)
            if (r1 != 0) goto L_0x0061
            goto L_0x0014
        L_0x0061:
            r1 = 16
            goto L_0x0131
        L_0x0065:
            java.lang.String r8 = "TEXT"
            boolean r1 = r1.equals(r8)
            if (r1 != 0) goto L_0x006e
            goto L_0x0014
        L_0x006e:
            r1 = 15
            goto L_0x0131
        L_0x0072:
            java.lang.String r8 = "TDRL"
            boolean r1 = r1.equals(r8)
            if (r1 != 0) goto L_0x007b
            goto L_0x0014
        L_0x007b:
            r1 = 14
            goto L_0x0131
        L_0x007f:
            java.lang.String r8 = "TDRC"
            boolean r1 = r1.equals(r8)
            if (r1 != 0) goto L_0x0088
            goto L_0x0014
        L_0x0088:
            r1 = 13
            goto L_0x0131
        L_0x008c:
            java.lang.String r8 = "TDAT"
            boolean r1 = r1.equals(r8)
            if (r1 != 0) goto L_0x0096
            goto L_0x0014
        L_0x0096:
            r1 = 12
            goto L_0x0131
        L_0x009a:
            java.lang.String r8 = "TCOM"
            boolean r1 = r1.equals(r8)
            if (r1 != 0) goto L_0x00a4
            goto L_0x0014
        L_0x00a4:
            r1 = 11
            goto L_0x0131
        L_0x00a8:
            java.lang.String r8 = "TALB"
            boolean r1 = r1.equals(r8)
            if (r1 != 0) goto L_0x00b2
            goto L_0x0014
        L_0x00b2:
            r1 = 10
            goto L_0x0131
        L_0x00b6:
            java.lang.String r8 = "TYE"
            boolean r1 = r1.equals(r8)
            if (r1 != 0) goto L_0x00c0
            goto L_0x0014
        L_0x00c0:
            r1 = 9
            goto L_0x0131
        L_0x00c4:
            java.lang.String r8 = "TXT"
            boolean r1 = r1.equals(r8)
            if (r1 != 0) goto L_0x00ce
            goto L_0x0014
        L_0x00ce:
            r1 = 8
            goto L_0x0131
        L_0x00d2:
            java.lang.String r8 = "TT2"
            boolean r1 = r1.equals(r8)
            if (r1 != 0) goto L_0x00dc
            goto L_0x0014
        L_0x00dc:
            r1 = 7
            goto L_0x0131
        L_0x00de:
            java.lang.String r8 = "TRK"
            boolean r1 = r1.equals(r8)
            if (r1 != 0) goto L_0x00e8
            goto L_0x0014
        L_0x00e8:
            r1 = 6
            goto L_0x0131
        L_0x00ea:
            java.lang.String r8 = "TP3"
            boolean r1 = r1.equals(r8)
            if (r1 != 0) goto L_0x00f4
            goto L_0x0014
        L_0x00f4:
            r1 = 5
            goto L_0x0131
        L_0x00f6:
            java.lang.String r8 = "TP2"
            boolean r1 = r1.equals(r8)
            if (r1 != 0) goto L_0x0100
            goto L_0x0014
        L_0x0100:
            r1 = r0
            goto L_0x0131
        L_0x0102:
            java.lang.String r8 = "TP1"
            boolean r1 = r1.equals(r8)
            if (r1 != 0) goto L_0x010c
            goto L_0x0014
        L_0x010c:
            r1 = r2
            goto L_0x0131
        L_0x010e:
            java.lang.String r8 = "TDA"
            boolean r1 = r1.equals(r8)
            if (r1 != 0) goto L_0x0118
            goto L_0x0014
        L_0x0118:
            r1 = r4
            goto L_0x0131
        L_0x011a:
            java.lang.String r8 = "TCM"
            boolean r1 = r1.equals(r8)
            if (r1 != 0) goto L_0x0124
            goto L_0x0014
        L_0x0124:
            r1 = r5
            goto L_0x0131
        L_0x0126:
            java.lang.String r8 = "TAL"
            boolean r1 = r1.equals(r8)
            if (r1 != 0) goto L_0x0130
            goto L_0x0014
        L_0x0130:
            r1 = r3
        L_0x0131:
            switch(r1) {
                case 0: goto L_0x01fb;
                case 1: goto L_0x01f7;
                case 2: goto L_0x01d8;
                case 3: goto L_0x01d4;
                case 4: goto L_0x01d0;
                case 5: goto L_0x01cc;
                case 6: goto L_0x01a4;
                case 7: goto L_0x01a0;
                case 8: goto L_0x019c;
                case 9: goto L_0x0190;
                case 10: goto L_0x01fb;
                case 11: goto L_0x01f7;
                case 12: goto L_0x01d8;
                case 13: goto L_0x0163;
                case 14: goto L_0x0136;
                case 15: goto L_0x019c;
                case 16: goto L_0x01a0;
                case 17: goto L_0x01d4;
                case 18: goto L_0x01d0;
                case 19: goto L_0x01cc;
                case 20: goto L_0x01a4;
                case 21: goto L_0x0190;
                default: goto L_0x0134;
            }
        L_0x0134:
            goto L_0x01fe
        L_0x0136:
            java.util.ArrayList r0 = HISPj7KHQ7(r6)
            int r1 = r0.size()
            if (r1 == r5) goto L_0x0158
            if (r1 == r4) goto L_0x014f
            if (r1 == r2) goto L_0x0146
            goto L_0x01fe
        L_0x0146:
            java.lang.Object r1 = r0.get(r4)
            java.lang.Integer r1 = (java.lang.Integer) r1
            r10.OoooO0(r1)
        L_0x014f:
            java.lang.Object r1 = r0.get(r5)
            java.lang.Integer r1 = (java.lang.Integer) r1
            r10.OoooO0O(r1)
        L_0x0158:
            java.lang.Object r0 = r0.get(r3)
            java.lang.Integer r0 = (java.lang.Integer) r0
            r10.OoooO(r0)
            goto L_0x01fe
        L_0x0163:
            java.util.ArrayList r0 = HISPj7KHQ7(r6)
            int r1 = r0.size()
            if (r1 == r5) goto L_0x0185
            if (r1 == r4) goto L_0x017c
            if (r1 == r2) goto L_0x0173
            goto L_0x01fe
        L_0x0173:
            java.lang.Object r1 = r0.get(r4)
            java.lang.Integer r1 = (java.lang.Integer) r1
            r10.Oooo0oo(r1)
        L_0x017c:
            java.lang.Object r1 = r0.get(r5)
            java.lang.Integer r1 = (java.lang.Integer) r1
            r10.Oooo(r1)
        L_0x0185:
            java.lang.Object r0 = r0.get(r3)
            java.lang.Integer r0 = (java.lang.Integer) r0
            r10.OoooO00(r0)
            goto L_0x01fe
        L_0x0190:
            int r0 = java.lang.Integer.parseInt(r6)     // Catch:{  }
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch:{  }
            r10.OoooO00(r0)     // Catch:{  }
            goto L_0x01fe
        L_0x019c:
            r10.Ooooo00(r6)
            goto L_0x01fe
        L_0x01a0:
            r10.OoooOOO(r6)
            goto L_0x01fe
        L_0x01a4:
            int r0 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.HISPj7KHQ7
            java.lang.String r0 = "/"
            java.lang.String[] r0 = r6.split(r0, r7)
            r1 = r0[r3]     // Catch:{  }
            int r1 = java.lang.Integer.parseInt(r1)     // Catch:{  }
            int r2 = r0.length     // Catch:{  }
            if (r2 <= r5) goto L_0x01c0
            r0 = r0[r5]     // Catch:{  }
            int r0 = java.lang.Integer.parseInt(r0)     // Catch:{  }
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch:{  }
            goto L_0x01c1
        L_0x01c0:
            r0 = 0
        L_0x01c1:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{  }
            r10.OoooOoO(r1)     // Catch:{  }
            r10.OoooOo0(r0)     // Catch:{  }
            goto L_0x01fe
        L_0x01cc:
            r10.Oooo000(r6)
            goto L_0x01fe
        L_0x01d0:
            r10.OooOoO0(r6)
            goto L_0x01fe
        L_0x01d4:
            r10.OooOoOO(r6)
            goto L_0x01fe
        L_0x01d8:
            java.lang.String r0 = r6.substring(r4, r0)     // Catch:{ NumberFormatException -> 0x01fe }
            int r0 = java.lang.Integer.parseInt(r0)     // Catch:{ NumberFormatException -> 0x01fe }
            java.lang.String r1 = r6.substring(r3, r4)     // Catch:{ NumberFormatException -> 0x01fe }
            int r1 = java.lang.Integer.parseInt(r1)     // Catch:{ NumberFormatException -> 0x01fe }
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch:{ NumberFormatException -> 0x01fe }
            r10.Oooo(r0)     // Catch:{ NumberFormatException -> 0x01fe }
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)     // Catch:{ NumberFormatException -> 0x01fe }
            r10.Oooo0oo(r0)     // Catch:{ NumberFormatException -> 0x01fe }
            goto L_0x01fe
        L_0x01f7:
            r10.OooOooo(r6)
            goto L_0x01fe
        L_0x01fb:
            r10.OooOoO(r6)
        L_0x01fe:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.metadata.id3.TextInformationFrame.OooOOOo(oOOO0O0O.o0OOo0O.OoooOoo):void");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || TextInformationFrame.class != obj.getClass()) {
            return false;
        }
        TextInformationFrame textInformationFrame = (TextInformationFrame) obj;
        return C4650Oooo0o0.HISPj7KHQ7(this.o0000OO0, textInformationFrame.o0000OO0) && C4650Oooo0o0.HISPj7KHQ7(this.o0000OO, textInformationFrame.o0000OO) && C4650Oooo0o0.HISPj7KHQ7(this.o0000OOO, textInformationFrame.o0000OOO);
    }

    public final int hashCode() {
        int HISPj7KHQ7 = OooOOO0.HISPj7KHQ7(IronSourceError.ERROR_NON_EXISTENT_INSTANCE, 31, this.o0000OO0);
        int i = 0;
        String str = this.o0000OO;
        int hashCode = (HISPj7KHQ7 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.o0000OOO;
        if (str2 != null) {
            i = str2.hashCode();
        }
        return hashCode + i;
    }

    public final String toString() {
        return this.o0000OO0 + ": description=" + this.o0000OO + ": value=" + this.o0000OOO;
    }

    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.o0000OO0);
        parcel.writeString(this.o0000OO);
        parcel.writeString(this.o0000OOO);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public TextInformationFrame(android.os.Parcel r3) {
        /*
            r2 = this;
            java.lang.String r0 = r3.readString()
            int r1 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.HISPj7KHQ7
            r2.<init>(r0)
            java.lang.String r0 = r3.readString()
            r2.o0000OO = r0
            java.lang.String r3 = r3.readString()
            r2.o0000OOO = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.metadata.id3.TextInformationFrame.<init>(android.os.Parcel):void");
    }
}
