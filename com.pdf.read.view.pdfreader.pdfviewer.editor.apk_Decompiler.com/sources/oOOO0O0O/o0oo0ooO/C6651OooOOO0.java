package oOOO0O0O.o0oo0ooo;

/* renamed from: oOOO0O0O.o0oo0ooo.OooOOO0  reason: case insensitive filesystem */
public abstract class C6651OooOOO0 {
    public static final C6652OooOOOO HISPj7KHQ7 = new C6652OooOOOO(612.0f, 792.0f);
    public static final C6652OooOOOO Wja3o2vx62 = new C6652OooOOOO(595.0f, 842.0f);

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0009, code lost:
        r1 = r3[r4];
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0015, code lost:
        r3 = r3[r4 + 1];
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean BsUTWEAMAI(char[] r3, int r4) {
        /*
            r0 = 0
            if (r4 < 0) goto L_0x0024
            int r1 = r3.length
            int r1 = r1 + -2
            if (r4 <= r1) goto L_0x0009
            goto L_0x0024
        L_0x0009:
            char r1 = r3[r4]
            r2 = 55296(0xd800, float:7.7486E-41)
            if (r1 < r2) goto L_0x0024
            r2 = 56319(0xdbff, float:7.892E-41)
            if (r1 > r2) goto L_0x0024
            r1 = 1
            int r4 = r4 + r1
            char r3 = r3[r4]
            r4 = 56320(0xdc00, float:7.8921E-41)
            if (r3 < r4) goto L_0x0024
            r4 = 57343(0xdfff, float:8.0355E-41)
            if (r3 > r4) goto L_0x0024
            r0 = r1
        L_0x0024:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0oo0ooo.C6651OooOOO0.BsUTWEAMAI(char[], int):boolean");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x000c, code lost:
        r1 = r4.charAt(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x001a, code lost:
        r3 = r4.charAt(r3 + 1);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean DxDJysLV5r(int r3, java.lang.String r4) {
        /*
            r0 = 0
            if (r3 < 0) goto L_0x002b
            int r1 = r4.length()
            int r1 = r1 + -2
            if (r3 <= r1) goto L_0x000c
            goto L_0x002b
        L_0x000c:
            char r1 = r4.charAt(r3)
            r2 = 55296(0xd800, float:7.7486E-41)
            if (r1 < r2) goto L_0x002b
            r2 = 56319(0xdbff, float:7.892E-41)
            if (r1 > r2) goto L_0x002b
            r1 = 1
            int r3 = r3 + r1
            char r3 = r4.charAt(r3)
            r4 = 56320(0xdc00, float:7.8921E-41)
            if (r3 < r4) goto L_0x002b
            r4 = 57343(0xdfff, float:8.0355E-41)
            if (r3 > r4) goto L_0x002b
            r0 = r1
        L_0x002b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0oo0ooo.C6651OooOOO0.DxDJysLV5r(int, java.lang.String):boolean");
    }

    public static int HISPj7KHQ7(int i, String str) {
        return str.charAt(i + 1) + ((str.charAt(i) - 55296) * 1024) + 9216;
    }

    public static int Wja3o2vx62(char[] cArr, int i) {
        return ((cArr[i] - 55296) * 1024) + cArr[i + 1] + 9216;
    }

    public static char eyd3OXAZgV(char c) {
        switch (c) {
            case 913:
                return 'A';
            case 914:
                return 'B';
            case 915:
                return 'G';
            case 916:
                return 'D';
            case 917:
                return 'E';
            case 918:
                return 'Z';
            case 919:
                return 'H';
            case 920:
                return 'Q';
            case 921:
                return 'I';
            case 922:
                return 'K';
            case 923:
                return 'L';
            case 924:
                return 'M';
            case 925:
                return 'N';
            case 926:
                return 'X';
            case 927:
                return 'O';
            case 928:
                return 'P';
            case 929:
                return 'R';
            default:
                switch (c) {
                    case 931:
                        return 'S';
                    case 932:
                        return 'T';
                    case 933:
                        return 'U';
                    case 934:
                        return 'F';
                    case 935:
                        return 'C';
                    case 936:
                        return 'Y';
                    case 937:
                        return 'W';
                    default:
                        switch (c) {
                            case 945:
                                return 'a';
                            case 946:
                                return 'b';
                            case 947:
                                return 'g';
                            case 948:
                                return 'd';
                            case 949:
                                return 'e';
                            case 950:
                                return 'z';
                            case 951:
                                return 'h';
                            case 952:
                                return 'q';
                            case 953:
                                return 'i';
                            case 954:
                                return 'k';
                            case 955:
                                return 'l';
                            case 956:
                                return 'm';
                            case 957:
                                return 'n';
                            case 958:
                                return 'x';
                            case 959:
                                return 'o';
                            case 960:
                                return 'p';
                            case 961:
                                return 'r';
                            case 962:
                                return 'V';
                            case 963:
                                return 's';
                            case 964:
                                return 't';
                            case 965:
                                return 'u';
                            case 966:
                                return 'f';
                            case 967:
                                return 'c';
                            case 968:
                                return 'y';
                            case 969:
                                return 'w';
                            default:
                                return ' ';
                        }
                }
        }
    }
}
