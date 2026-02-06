package com.itextpdf.text.pdf.codec;

import java.io.EOFException;
import java.io.IOException;
import java.io.Serializable;
import java.util.Enumeration;
import java.util.Hashtable;
import oOOO0O0O.o0ooO00.C6665HISPj7KHQ7;
import oOOO0O0O.o0ooO0OO.o0000;

public class TIFFDirectory implements Serializable {
    private static final long serialVersionUID = -168636766193675380L;
    private static final int[] sizeOfType = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8};
    long IFDOffset = 8;
    Hashtable<Integer, Integer> fieldIndex = new Hashtable<>();
    TIFFField[] fields;
    boolean isBigEndian;
    long nextIFDOffset = 0;
    int numEntries;

    public TIFFDirectory() {
    }

    public static int getNumDirectories(o0000 o0000) throws IOException {
        long HISPj7KHQ7 = o0000.HISPj7KHQ7();
        o0000.OooO00o(0);
        int readUnsignedShort = o0000.readUnsignedShort();
        int i = 0;
        if (isValidEndianTag(readUnsignedShort)) {
            boolean z = readUnsignedShort == 19789;
            if (readUnsignedShort(o0000, z) == 42) {
                o0000.OooO00o(4);
                long readUnsignedInt = readUnsignedInt(o0000, z);
                while (readUnsignedInt != 0) {
                    int i2 = i + 1;
                    try {
                        o0000.OooO00o(readUnsignedInt);
                        o0000.skip((long) (readUnsignedShort(o0000, z) * 12));
                        readUnsignedInt = readUnsignedInt(o0000, z);
                        i = i2;
                    } catch (EOFException unused) {
                    }
                }
                o0000.OooO00o(HISPj7KHQ7);
                return i;
            }
            throw new IllegalArgumentException(C6665HISPj7KHQ7.Wja3o2vx62("bad.magic.number.should.be.42", new Object[0]));
        }
        throw new IllegalArgumentException(C6665HISPj7KHQ7.Wja3o2vx62("bad.endianness.tag.not.0x4949.or.0x4d4d", new Object[0]));
    }

    /*  JADX ERROR: JadxRuntimeException in pass: InitCodeVariables
        jadx.core.utils.exceptions.JadxRuntimeException: Several immutable types in one variable: [char[], short[]], vars: [r13v7 ?, r13v6 ?, r13v9 ?, r13v10 ?, r13v11 ?, r13v14 ?, r13v15 ?, r13v16 ?, r13v19 ?, r13v20 ?, r13v21 ?, r13v22 ?]
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVarType(InitCodeVariables.java:102)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:78)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:69)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:51)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:32)
        */
    private void initialize(oOOO0O0O.o0ooO0OO.o0000 r20) throws java.io.IOException {
        /*
            r19 = this;
            r0 = r19
            r1 = r20
            long r2 = r20.Wja3o2vx62()
            long r4 = r20.HISPj7KHQ7()
            r0.IFDOffset = r4
            int r4 = r19.readUnsignedShort(r20)
            r0.numEntries = r4
            com.itextpdf.text.pdf.codec.TIFFField[] r4 = new com.itextpdf.text.pdf.codec.TIFFField[r4]
            r0.fields = r4
            r6 = 0
            r7 = r6
            r8 = 0
        L_0x001c:
            int r10 = r0.numEntries
            if (r7 >= r10) goto L_0x014e
            int r8 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r8 >= 0) goto L_0x014e
            int r8 = r19.readUnsignedShort(r20)
            int r9 = r19.readUnsignedShort(r20)
            long r10 = r19.readUnsignedInt(r20)
            int r10 = (int) r10
            long r11 = r20.HISPj7KHQ7()
            r13 = 4
            long r11 = r11 + r13
            int[] r13 = sizeOfType     // Catch:{ ArrayIndexOutOfBoundsException -> 0x0145 }
            r13 = r13[r9]     // Catch:{ ArrayIndexOutOfBoundsException -> 0x0145 }
            int r13 = r13 * r10
            r14 = 4
            if (r13 <= r14) goto L_0x004b
            long r13 = r19.readUnsignedInt(r20)     // Catch:{ ArrayIndexOutOfBoundsException -> 0x0145 }
            int r15 = (r13 > r2 ? 1 : (r13 == r2 ? 0 : -1))
            if (r15 >= 0) goto L_0x0145
            r1.OooO00o(r13)     // Catch:{ ArrayIndexOutOfBoundsException -> 0x0145 }
        L_0x004b:
            java.util.Hashtable<java.lang.Integer, java.lang.Integer> r13 = r0.fieldIndex
            java.lang.Integer r14 = java.lang.Integer.valueOf(r8)
            java.lang.Integer r15 = java.lang.Integer.valueOf(r7)
            r13.put(r14, r15)
            r13 = 2
            r14 = 1
            switch(r9) {
                case 1: goto L_0x00fd;
                case 2: goto L_0x00fd;
                case 3: goto L_0x00ee;
                case 4: goto L_0x00e0;
                case 5: goto L_0x00bc;
                case 6: goto L_0x00fd;
                case 7: goto L_0x00fd;
                case 8: goto L_0x00ae;
                case 9: goto L_0x00a0;
                case 10: goto L_0x007c;
                case 11: goto L_0x006e;
                case 12: goto L_0x0060;
                default: goto L_0x005d;
            }
        L_0x005d:
            r13 = 0
            goto L_0x013c
        L_0x0060:
            double[] r13 = new double[r10]
            r14 = r6
        L_0x0063:
            if (r14 >= r10) goto L_0x013c
            double r15 = r19.readDouble(r20)
            r13[r14] = r15
            int r14 = r14 + 1
            goto L_0x0063
        L_0x006e:
            float[] r13 = new float[r10]
            r14 = r6
        L_0x0071:
            if (r14 >= r10) goto L_0x013c
            float r15 = r19.readFloat(r20)
            r13[r14] = r15
            int r14 = r14 + 1
            goto L_0x0071
        L_0x007c:
            int[] r15 = new int[r13]
            r15[r14] = r13
            r15[r6] = r10
            java.lang.Class r13 = java.lang.Integer.TYPE
            java.lang.Object r13 = java.lang.reflect.Array.newInstance(r13, r15)
            int[][] r13 = (int[][]) r13
            r15 = r6
        L_0x008b:
            if (r15 >= r10) goto L_0x013c
            r16 = r13[r15]
            int r17 = r19.readInt(r20)
            r16[r6] = r17
            r16 = r13[r15]
            int r17 = r19.readInt(r20)
            r16[r14] = r17
            int r15 = r15 + 1
            goto L_0x008b
        L_0x00a0:
            int[] r13 = new int[r10]
            r14 = r6
        L_0x00a3:
            if (r14 >= r10) goto L_0x013c
            int r15 = r19.readInt(r20)
            r13[r14] = r15
            int r14 = r14 + 1
            goto L_0x00a3
        L_0x00ae:
            short[] r13 = new short[r10]
            r14 = r6
        L_0x00b1:
            if (r14 >= r10) goto L_0x013c
            short r15 = r19.readShort(r20)
            r13[r14] = r15
            int r14 = r14 + 1
            goto L_0x00b1
        L_0x00bc:
            int[] r15 = new int[r13]
            r15[r14] = r13
            r15[r6] = r10
            java.lang.Class r13 = java.lang.Long.TYPE
            java.lang.Object r13 = java.lang.reflect.Array.newInstance(r13, r15)
            long[][] r13 = (long[][]) r13
            r15 = r6
        L_0x00cb:
            if (r15 >= r10) goto L_0x013c
            r16 = r13[r15]
            long r17 = r19.readUnsignedInt(r20)
            r16[r6] = r17
            r16 = r13[r15]
            long r17 = r19.readUnsignedInt(r20)
            r16[r14] = r17
            int r15 = r15 + 1
            goto L_0x00cb
        L_0x00e0:
            long[] r13 = new long[r10]
            r14 = r6
        L_0x00e3:
            if (r14 >= r10) goto L_0x013c
            long r15 = r19.readUnsignedInt(r20)
            r13[r14] = r15
            int r14 = r14 + 1
            goto L_0x00e3
        L_0x00ee:
            char[] r13 = new char[r10]
            r14 = r6
        L_0x00f1:
            if (r14 >= r10) goto L_0x013c
            int r15 = r19.readUnsignedShort(r20)
            char r15 = (char) r15
            r13[r14] = r15
            int r14 = r14 + 1
            goto L_0x00f1
        L_0x00fd:
            byte[] r14 = new byte[r10]
            r1.readFully(r14, r6, r10)
            if (r9 != r13) goto L_0x013b
            java.util.ArrayList r13 = new java.util.ArrayList
            r13.<init>()
            r15 = r6
        L_0x010a:
            if (r15 >= r10) goto L_0x0125
        L_0x010c:
            if (r15 >= r10) goto L_0x0119
            int r17 = r15 + 1
            byte r15 = r14[r15]
            if (r15 == 0) goto L_0x0117
            r15 = r17
            goto L_0x010c
        L_0x0117:
            r15 = r17
        L_0x0119:
            java.lang.String r4 = new java.lang.String
            int r5 = r15 - r6
            r4.<init>(r14, r6, r5)
            r13.add(r4)
            r6 = r15
            goto L_0x010a
        L_0x0125:
            int r10 = r13.size()
            java.lang.String[] r4 = new java.lang.String[r10]
            r5 = 0
        L_0x012c:
            if (r5 >= r10) goto L_0x0139
            java.lang.Object r6 = r13.get(r5)
            java.lang.String r6 = (java.lang.String) r6
            r4[r5] = r6
            int r5 = r5 + 1
            goto L_0x012c
        L_0x0139:
            r13 = r4
            goto L_0x013c
        L_0x013b:
            r13 = r14
        L_0x013c:
            com.itextpdf.text.pdf.codec.TIFFField[] r4 = r0.fields
            com.itextpdf.text.pdf.codec.TIFFField r5 = new com.itextpdf.text.pdf.codec.TIFFField
            r5.<init>(r8, r9, r10, r13)
            r4[r7] = r5
        L_0x0145:
            r1.OooO00o(r11)
            int r7 = r7 + 1
            r8 = r11
            r6 = 0
            goto L_0x001c
        L_0x014e:
            long r1 = r19.readUnsignedInt(r20)     // Catch:{ Exception -> 0x0155 }
            r0.nextIFDOffset = r1     // Catch:{ Exception -> 0x0155 }
            goto L_0x0159
        L_0x0155:
            r1 = 0
            r0.nextIFDOffset = r1
        L_0x0159:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.itextpdf.text.pdf.codec.TIFFDirectory.initialize(oOOO0O0O.o0ooO0OO.o0000):void");
    }

    private static boolean isValidEndianTag(int i) {
        return i == 18761 || i == 19789;
    }

    private double readDouble(o0000 o0000) throws IOException {
        if (this.isBigEndian) {
            return o0000.readDouble();
        }
        return Double.longBitsToDouble((((long) o0000.BsUTWEAMAI()) << 32) + (((long) o0000.BsUTWEAMAI()) & 4294967295L));
    }

    private float readFloat(o0000 o0000) throws IOException {
        return this.isBigEndian ? o0000.readFloat() : Float.intBitsToFloat(o0000.BsUTWEAMAI());
    }

    private int readInt(o0000 o0000) throws IOException {
        return this.isBigEndian ? o0000.readInt() : o0000.BsUTWEAMAI();
    }

    private long readLong(o0000 o0000) throws IOException {
        if (this.isBigEndian) {
            return o0000.readLong();
        }
        return (((long) o0000.BsUTWEAMAI()) << 32) + (((long) o0000.BsUTWEAMAI()) & 4294967295L);
    }

    private short readShort(o0000 o0000) throws IOException {
        return this.isBigEndian ? o0000.readShort() : o0000.R7N8DF4OVS();
    }

    private long readUnsignedInt(o0000 o0000) throws IOException {
        if (this.isBigEndian) {
            return o0000.cWbN6pumKk();
        }
        return o0000.SJowARcXwM();
    }

    private int readUnsignedShort(o0000 o0000) throws IOException {
        if (this.isBigEndian) {
            return o0000.readUnsignedShort();
        }
        return o0000.OyIbF7L6XB();
    }

    public TIFFField getField(int i) {
        Integer num = this.fieldIndex.get(Integer.valueOf(i));
        if (num == null) {
            return null;
        }
        return this.fields[num.intValue()];
    }

    public byte getFieldAsByte(int i, int i2) {
        return this.fields[this.fieldIndex.get(Integer.valueOf(i)).intValue()].getAsBytes()[i2];
    }

    public double getFieldAsDouble(int i, int i2) {
        return this.fields[this.fieldIndex.get(Integer.valueOf(i)).intValue()].getAsDouble(i2);
    }

    public float getFieldAsFloat(int i, int i2) {
        return this.fields[this.fieldIndex.get(Integer.valueOf(i)).intValue()].getAsFloat(i2);
    }

    public long getFieldAsLong(int i, int i2) {
        return this.fields[this.fieldIndex.get(Integer.valueOf(i)).intValue()].getAsLong(i2);
    }

    public TIFFField[] getFields() {
        return this.fields;
    }

    public long getIFDOffset() {
        return this.IFDOffset;
    }

    public long getNextIFDOffset() {
        return this.nextIFDOffset;
    }

    public int getNumEntries() {
        return this.numEntries;
    }

    public int[] getTags() {
        int[] iArr = new int[this.fieldIndex.size()];
        Enumeration<Integer> keys = this.fieldIndex.keys();
        int i = 0;
        while (keys.hasMoreElements()) {
            iArr[i] = keys.nextElement().intValue();
            i++;
        }
        return iArr;
    }

    public boolean isBigEndian() {
        return this.isBigEndian;
    }

    public boolean isTagPresent(int i) {
        return this.fieldIndex.containsKey(Integer.valueOf(i));
    }

    public double getFieldAsDouble(int i) {
        return getFieldAsDouble(i, 0);
    }

    public float getFieldAsFloat(int i) {
        return getFieldAsFloat(i, 0);
    }

    public long getFieldAsLong(int i) {
        return getFieldAsLong(i, 0);
    }

    private static long readUnsignedInt(o0000 o0000, boolean z) throws IOException {
        if (z) {
            return o0000.cWbN6pumKk();
        }
        return o0000.SJowARcXwM();
    }

    private static int readUnsignedShort(o0000 o0000, boolean z) throws IOException {
        if (z) {
            return o0000.readUnsignedShort();
        }
        return o0000.OyIbF7L6XB();
    }

    public byte getFieldAsByte(int i) {
        return getFieldAsByte(i, 0);
    }

    public TIFFDirectory(o0000 o0000, int i) throws IOException {
        long HISPj7KHQ7 = o0000.HISPj7KHQ7();
        o0000.OooO00o(0);
        int readUnsignedShort = o0000.readUnsignedShort();
        if (isValidEndianTag(readUnsignedShort)) {
            this.isBigEndian = readUnsignedShort == 19789;
            if (readUnsignedShort(o0000) == 42) {
                long readUnsignedInt = readUnsignedInt(o0000);
                int i2 = 0;
                while (i2 < i) {
                    if (readUnsignedInt != 0) {
                        o0000.OooO00o(readUnsignedInt);
                        o0000.skip((long) (readUnsignedShort(o0000) * 12));
                        readUnsignedInt = readUnsignedInt(o0000);
                        i2++;
                    } else {
                        throw new IllegalArgumentException(C6665HISPj7KHQ7.Wja3o2vx62("directory.number.too.large", new Object[0]));
                    }
                }
                o0000.OooO00o(readUnsignedInt);
                initialize(o0000);
                o0000.OooO00o(HISPj7KHQ7);
                return;
            }
            throw new IllegalArgumentException(C6665HISPj7KHQ7.Wja3o2vx62("bad.magic.number.should.be.42", new Object[0]));
        }
        throw new IllegalArgumentException(C6665HISPj7KHQ7.Wja3o2vx62("bad.endianness.tag.not.0x4949.or.0x4d4d", new Object[0]));
    }

    public TIFFDirectory(o0000 o0000, long j, int i) throws IOException {
        long HISPj7KHQ7 = o0000.HISPj7KHQ7();
        o0000.OooO00o(0);
        int readUnsignedShort = o0000.readUnsignedShort();
        if (isValidEndianTag(readUnsignedShort)) {
            this.isBigEndian = readUnsignedShort == 19789;
            o0000.OooO00o(j);
            for (int i2 = 0; i2 < i; i2++) {
                o0000.OooO00o(j + ((long) (readUnsignedShort(o0000) * 12)));
                j = readUnsignedInt(o0000);
                o0000.OooO00o(j);
            }
            initialize(o0000);
            o0000.OooO00o(HISPj7KHQ7);
            return;
        }
        throw new IllegalArgumentException(C6665HISPj7KHQ7.Wja3o2vx62("bad.endianness.tag.not.0x4949.or.0x4d4d", new Object[0]));
    }
}
