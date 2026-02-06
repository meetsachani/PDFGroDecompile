package androidx.media3.extractor.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableList;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.ArrayList;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00O.BsUTWEAMAI;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

public final class TextInformationFrame extends Id3Frame {
    public static final Parcelable.Creator<TextInformationFrame> CREATOR = new BsUTWEAMAI(1);
    public final String o0000OO;
    public final ImmutableList o0000OOO;

    public TextInformationFrame(String str, String str2, ImmutableList immutableList) {
        super(str);
        C8253OooO0Oo.OooO0oo(!immutableList.isEmpty());
        this.o0000OO = str2;
        ImmutableList copyOf = ImmutableList.copyOf(immutableList);
        this.o0000OOO = copyOf;
        String str3 = (String) copyOf.get(0);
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

    /* JADX WARNING: No exception handlers in catch block: Catch:{  } */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void Oooo0o0(androidx.media3.common.eyd3OXAZgV r23) {
        /*
            r22 = this;
            r0 = r22
            r1 = r23
            r3 = 10
            r4 = 4
            java.lang.String r5 = r0.o0000OO0
            r5.getClass()
            r6 = 3
            r7 = 2
            r8 = 1
            com.google.common.collect.ImmutableList r9 = r0.o0000OOO
            r10 = 0
            r11 = -1
            int r12 = r5.hashCode()
            switch(r12) {
                case 82815: goto L_0x013a;
                case 82878: goto L_0x012f;
                case 82897: goto L_0x0124;
                case 83253: goto L_0x0119;
                case 83254: goto L_0x010e;
                case 83255: goto L_0x0103;
                case 83341: goto L_0x00f8;
                case 83378: goto L_0x00ed;
                case 83536: goto L_0x00df;
                case 83552: goto L_0x00d1;
                case 2567331: goto L_0x00c4;
                case 2569357: goto L_0x00b6;
                case 2569358: goto L_0x00a8;
                case 2569891: goto L_0x009a;
                case 2570401: goto L_0x008c;
                case 2570410: goto L_0x007e;
                case 2571565: goto L_0x0070;
                case 2575251: goto L_0x0062;
                case 2581512: goto L_0x0054;
                case 2581513: goto L_0x0046;
                case 2581514: goto L_0x0038;
                case 2583398: goto L_0x002a;
                case 2590194: goto L_0x001c;
                default: goto L_0x001a;
            }
        L_0x001a:
            goto L_0x0144
        L_0x001c:
            java.lang.String r12 = "TYER"
            boolean r5 = r5.equals(r12)
            if (r5 != 0) goto L_0x0026
            goto L_0x0144
        L_0x0026:
            r11 = 22
            goto L_0x0144
        L_0x002a:
            java.lang.String r12 = "TRCK"
            boolean r5 = r5.equals(r12)
            if (r5 != 0) goto L_0x0034
            goto L_0x0144
        L_0x0034:
            r11 = 21
            goto L_0x0144
        L_0x0038:
            java.lang.String r12 = "TPE3"
            boolean r5 = r5.equals(r12)
            if (r5 != 0) goto L_0x0042
            goto L_0x0144
        L_0x0042:
            r11 = 20
            goto L_0x0144
        L_0x0046:
            java.lang.String r12 = "TPE2"
            boolean r5 = r5.equals(r12)
            if (r5 != 0) goto L_0x0050
            goto L_0x0144
        L_0x0050:
            r11 = 19
            goto L_0x0144
        L_0x0054:
            java.lang.String r12 = "TPE1"
            boolean r5 = r5.equals(r12)
            if (r5 != 0) goto L_0x005e
            goto L_0x0144
        L_0x005e:
            r11 = 18
            goto L_0x0144
        L_0x0062:
            java.lang.String r12 = "TIT2"
            boolean r5 = r5.equals(r12)
            if (r5 != 0) goto L_0x006c
            goto L_0x0144
        L_0x006c:
            r11 = 17
            goto L_0x0144
        L_0x0070:
            java.lang.String r12 = "TEXT"
            boolean r5 = r5.equals(r12)
            if (r5 != 0) goto L_0x007a
            goto L_0x0144
        L_0x007a:
            r11 = 16
            goto L_0x0144
        L_0x007e:
            java.lang.String r12 = "TDRL"
            boolean r5 = r5.equals(r12)
            if (r5 != 0) goto L_0x0088
            goto L_0x0144
        L_0x0088:
            r11 = 15
            goto L_0x0144
        L_0x008c:
            java.lang.String r12 = "TDRC"
            boolean r5 = r5.equals(r12)
            if (r5 != 0) goto L_0x0096
            goto L_0x0144
        L_0x0096:
            r11 = 14
            goto L_0x0144
        L_0x009a:
            java.lang.String r12 = "TDAT"
            boolean r5 = r5.equals(r12)
            if (r5 != 0) goto L_0x00a4
            goto L_0x0144
        L_0x00a4:
            r11 = 13
            goto L_0x0144
        L_0x00a8:
            java.lang.String r12 = "TCON"
            boolean r5 = r5.equals(r12)
            if (r5 != 0) goto L_0x00b2
            goto L_0x0144
        L_0x00b2:
            r11 = 12
            goto L_0x0144
        L_0x00b6:
            java.lang.String r12 = "TCOM"
            boolean r5 = r5.equals(r12)
            if (r5 != 0) goto L_0x00c0
            goto L_0x0144
        L_0x00c0:
            r11 = 11
            goto L_0x0144
        L_0x00c4:
            java.lang.String r12 = "TALB"
            boolean r5 = r5.equals(r12)
            if (r5 != 0) goto L_0x00ce
            goto L_0x0144
        L_0x00ce:
            r11 = r3
            goto L_0x0144
        L_0x00d1:
            java.lang.String r12 = "TYE"
            boolean r5 = r5.equals(r12)
            if (r5 != 0) goto L_0x00db
            goto L_0x0144
        L_0x00db:
            r11 = 9
            goto L_0x0144
        L_0x00df:
            java.lang.String r12 = "TXT"
            boolean r5 = r5.equals(r12)
            if (r5 != 0) goto L_0x00e9
            goto L_0x0144
        L_0x00e9:
            r11 = 8
            goto L_0x0144
        L_0x00ed:
            java.lang.String r12 = "TT2"
            boolean r5 = r5.equals(r12)
            if (r5 != 0) goto L_0x00f6
            goto L_0x0144
        L_0x00f6:
            r11 = 7
            goto L_0x0144
        L_0x00f8:
            java.lang.String r12 = "TRK"
            boolean r5 = r5.equals(r12)
            if (r5 != 0) goto L_0x0101
            goto L_0x0144
        L_0x0101:
            r11 = 6
            goto L_0x0144
        L_0x0103:
            java.lang.String r12 = "TP3"
            boolean r5 = r5.equals(r12)
            if (r5 != 0) goto L_0x010c
            goto L_0x0144
        L_0x010c:
            r11 = 5
            goto L_0x0144
        L_0x010e:
            java.lang.String r12 = "TP2"
            boolean r5 = r5.equals(r12)
            if (r5 != 0) goto L_0x0117
            goto L_0x0144
        L_0x0117:
            r11 = r4
            goto L_0x0144
        L_0x0119:
            java.lang.String r12 = "TP1"
            boolean r5 = r5.equals(r12)
            if (r5 != 0) goto L_0x0122
            goto L_0x0144
        L_0x0122:
            r11 = r6
            goto L_0x0144
        L_0x0124:
            java.lang.String r12 = "TDA"
            boolean r5 = r5.equals(r12)
            if (r5 != 0) goto L_0x012d
            goto L_0x0144
        L_0x012d:
            r11 = r7
            goto L_0x0144
        L_0x012f:
            java.lang.String r12 = "TCM"
            boolean r5 = r5.equals(r12)
            if (r5 != 0) goto L_0x0138
            goto L_0x0144
        L_0x0138:
            r11 = r8
            goto L_0x0144
        L_0x013a:
            java.lang.String r12 = "TAL"
            boolean r5 = r5.equals(r12)
            if (r5 != 0) goto L_0x0143
            goto L_0x0144
        L_0x0143:
            r11 = r10
        L_0x0144:
            switch(r11) {
                case 0: goto L_0x02f7;
                case 1: goto L_0x02ed;
                case 2: goto L_0x02c8;
                case 3: goto L_0x02be;
                case 4: goto L_0x02b4;
                case 5: goto L_0x02aa;
                case 6: goto L_0x0280;
                case 7: goto L_0x0275;
                case 8: goto L_0x026a;
                case 9: goto L_0x0257;
                case 10: goto L_0x02f7;
                case 11: goto L_0x02ed;
                case 12: goto L_0x01af;
                case 13: goto L_0x02c8;
                case 14: goto L_0x017c;
                case 15: goto L_0x0149;
                case 16: goto L_0x026a;
                case 17: goto L_0x0275;
                case 18: goto L_0x02be;
                case 19: goto L_0x02b4;
                case 20: goto L_0x02aa;
                case 21: goto L_0x0280;
                case 22: goto L_0x0257;
                default: goto L_0x0147;
            }
        L_0x0147:
            goto L_0x0300
        L_0x0149:
            java.lang.Object r2 = r9.get(r10)
            java.lang.String r2 = (java.lang.String) r2
            java.util.ArrayList r2 = HISPj7KHQ7(r2)
            int r3 = r2.size()
            if (r3 == r8) goto L_0x0171
            if (r3 == r7) goto L_0x0168
            if (r3 == r6) goto L_0x015f
            goto L_0x0300
        L_0x015f:
            java.lang.Object r3 = r2.get(r7)
            java.lang.Integer r3 = (java.lang.Integer) r3
            r1.Oooo0O0(r3)
        L_0x0168:
            java.lang.Object r3 = r2.get(r8)
            java.lang.Integer r3 = (java.lang.Integer) r3
            r1.Oooo0OO(r3)
        L_0x0171:
            java.lang.Object r2 = r2.get(r10)
            java.lang.Integer r2 = (java.lang.Integer) r2
            r1.Oooo0o0(r2)
            goto L_0x0300
        L_0x017c:
            java.lang.Object r2 = r9.get(r10)
            java.lang.String r2 = (java.lang.String) r2
            java.util.ArrayList r2 = HISPj7KHQ7(r2)
            int r3 = r2.size()
            if (r3 == r8) goto L_0x01a4
            if (r3 == r7) goto L_0x019b
            if (r3 == r6) goto L_0x0192
            goto L_0x0300
        L_0x0192:
            java.lang.Object r3 = r2.get(r7)
            java.lang.Integer r3 = (java.lang.Integer) r3
            r1.Oooo00O(r3)
        L_0x019b:
            java.lang.Object r3 = r2.get(r8)
            java.lang.Integer r3 = (java.lang.Integer) r3
            r1.Oooo00o(r3)
        L_0x01a4:
            java.lang.Object r2 = r2.get(r10)
            java.lang.Integer r2 = (java.lang.Integer) r2
            r1.Oooo0(r2)
            goto L_0x0300
        L_0x01af:
            java.lang.Object r4 = r9.get(r10)
            java.lang.String r4 = (java.lang.String) r4
            r4.getClass()
            boolean r5 = r4.isEmpty()
            if (r5 == 0) goto L_0x01c1
        L_0x01be:
            r2 = 0
            goto L_0x0221
        L_0x01c1:
            char r5 = r4.charAt(r10)
            r6 = 45
            if (r5 != r6) goto L_0x01cb
            r5 = r8
            goto L_0x01cc
        L_0x01cb:
            r5 = r10
        L_0x01cc:
            int r6 = r4.length()
            if (r5 != r6) goto L_0x01d3
            goto L_0x01be
        L_0x01d3:
            int r6 = r5 + 1
            char r7 = r4.charAt(r5)
            int r7 = oOOO0O0O.o0OoooOO.C5485SJowARcXwM.HISPj7KHQ7(r7)
            if (r7 < 0) goto L_0x01be
            if (r7 < r3) goto L_0x01e2
            goto L_0x01be
        L_0x01e2:
            int r7 = -r7
            long r11 = (long) r7
            long r13 = (long) r3
            r15 = -9223372036854775808
            long r17 = r15 / r13
        L_0x01e9:
            int r7 = r4.length()
            if (r6 >= r7) goto L_0x0210
            int r7 = r6 + 1
            char r6 = r4.charAt(r6)
            int r6 = oOOO0O0O.o0OoooOO.C5485SJowARcXwM.HISPj7KHQ7(r6)
            if (r6 < 0) goto L_0x01be
            if (r6 >= r3) goto L_0x01be
            int r19 = (r11 > r17 ? 1 : (r11 == r17 ? 0 : -1))
            if (r19 >= 0) goto L_0x0202
            goto L_0x01be
        L_0x0202:
            long r11 = r11 * r13
            long r2 = (long) r6
            long r20 = r2 + r15
            int r6 = (r11 > r20 ? 1 : (r11 == r20 ? 0 : -1))
            if (r6 >= 0) goto L_0x020b
            goto L_0x01be
        L_0x020b:
            long r11 = r11 - r2
            r6 = r7
            r3 = 10
            goto L_0x01e9
        L_0x0210:
            if (r5 == 0) goto L_0x0217
            java.lang.Long r2 = java.lang.Long.valueOf(r11)
            goto L_0x0221
        L_0x0217:
            int r2 = (r11 > r15 ? 1 : (r11 == r15 ? 0 : -1))
            if (r2 != 0) goto L_0x021c
            goto L_0x01be
        L_0x021c:
            long r2 = -r11
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
        L_0x0221:
            if (r2 == 0) goto L_0x023a
            long r3 = r2.longValue()
            int r5 = r2.intValue()
            long r5 = (long) r5
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 == 0) goto L_0x0231
            goto L_0x023a
        L_0x0231:
            int r2 = r2.intValue()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            goto L_0x023b
        L_0x023a:
            r2 = 0
        L_0x023b:
            if (r2 != 0) goto L_0x0248
            java.lang.Object r2 = r9.get(r10)
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            r1.Oooo000(r2)
            goto L_0x0300
        L_0x0248:
            int r2 = r2.intValue()
            java.lang.String r2 = oOOO0O0O.o00O.DxDJysLV5r.HISPj7KHQ7(r2)
            if (r2 == 0) goto L_0x0300
            r1.Oooo000(r2)
            goto L_0x0300
        L_0x0257:
            java.lang.Object r2 = r9.get(r10)     // Catch:{  }
            java.lang.String r2 = (java.lang.String) r2     // Catch:{  }
            int r2 = java.lang.Integer.parseInt(r2)     // Catch:{  }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{  }
            r1.Oooo0(r2)     // Catch:{  }
            goto L_0x0300
        L_0x026a:
            java.lang.Object r2 = r9.get(r10)
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            r1.OoooO00(r2)
            goto L_0x0300
        L_0x0275:
            java.lang.Object r2 = r9.get(r10)
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            r1.Oooo0oO(r2)
            goto L_0x0300
        L_0x0280:
            java.lang.Object r2 = r9.get(r10)
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String[] r2 = oOOO0O0O.o00O00O.C1919OooOo0o.OooOooO(r2)
            r3 = r2[r10]     // Catch:{  }
            int r3 = java.lang.Integer.parseInt(r3)     // Catch:{  }
            int r4 = r2.length     // Catch:{  }
            if (r4 <= r8) goto L_0x029e
            r2 = r2[r8]     // Catch:{  }
            int r2 = java.lang.Integer.parseInt(r2)     // Catch:{  }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{  }
            goto L_0x029f
        L_0x029e:
            r2 = 0
        L_0x029f:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch:{  }
            r1.Oooo(r3)     // Catch:{  }
            r1.Oooo0oo(r2)     // Catch:{  }
            goto L_0x0300
        L_0x02aa:
            java.lang.Object r2 = r9.get(r10)
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            r1.OooOooO(r2)
            goto L_0x0300
        L_0x02b4:
            java.lang.Object r2 = r9.get(r10)
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            r1.OooOoO(r2)
            goto L_0x0300
        L_0x02be:
            java.lang.Object r2 = r9.get(r10)
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            r1.OooOoo0(r2)
            goto L_0x0300
        L_0x02c8:
            java.lang.Object r2 = r9.get(r10)     // Catch:{ NumberFormatException -> 0x0300 }
            java.lang.String r2 = (java.lang.String) r2     // Catch:{ NumberFormatException -> 0x0300 }
            java.lang.String r3 = r2.substring(r7, r4)     // Catch:{ NumberFormatException -> 0x0300 }
            int r3 = java.lang.Integer.parseInt(r3)     // Catch:{ NumberFormatException -> 0x0300 }
            java.lang.String r2 = r2.substring(r10, r7)     // Catch:{ NumberFormatException -> 0x0300 }
            int r2 = java.lang.Integer.parseInt(r2)     // Catch:{ NumberFormatException -> 0x0300 }
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch:{ NumberFormatException -> 0x0300 }
            r1.Oooo00o(r3)     // Catch:{ NumberFormatException -> 0x0300 }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ NumberFormatException -> 0x0300 }
            r1.Oooo00O(r2)     // Catch:{ NumberFormatException -> 0x0300 }
            goto L_0x0300
        L_0x02ed:
            java.lang.Object r2 = r9.get(r10)
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            r1.OooOoo(r2)
            goto L_0x0300
        L_0x02f7:
            java.lang.Object r2 = r9.get(r10)
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            r1.OooOoOO(r2)
        L_0x0300:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.extractor.metadata.id3.TextInformationFrame.Oooo0o0(androidx.media3.common.eyd3OXAZgV):void");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || TextInformationFrame.class != obj.getClass()) {
            return false;
        }
        TextInformationFrame textInformationFrame = (TextInformationFrame) obj;
        return C1919OooOo0o.HISPj7KHQ7(this.o0000OO0, textInformationFrame.o0000OO0) && C1919OooOo0o.HISPj7KHQ7(this.o0000OO, textInformationFrame.o0000OO) && this.o0000OOO.equals(textInformationFrame.o0000OOO);
    }

    public final int hashCode() {
        int HISPj7KHQ7 = OooOOO0.HISPj7KHQ7(IronSourceError.ERROR_NON_EXISTENT_INSTANCE, 31, this.o0000OO0);
        String str = this.o0000OO;
        return this.o0000OOO.hashCode() + ((HISPj7KHQ7 + (str != null ? str.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return this.o0000OO0 + ": description=" + this.o0000OO + ": values=" + this.o0000OOO;
    }

    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.o0000OO0);
        parcel.writeString(this.o0000OO);
        parcel.writeStringArray((String[]) this.o0000OOO.toArray(new String[0]));
    }
}
