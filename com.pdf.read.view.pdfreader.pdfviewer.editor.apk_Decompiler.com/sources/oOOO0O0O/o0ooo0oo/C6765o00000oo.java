package oOOO0O0O.o0ooO0OO;

import java.io.PrintWriter;

/* renamed from: oOOO0O0O.o0ooO0OO.o00000oo  reason: case insensitive filesystem */
public final class C6765o00000oo {
    private int[] Win2PSStd;
    private String[] WinChars;
    private int[] WinClass;
    private short ascender;
    private short ascent;
    private short avgwidth;
    private int bitoff;
    private int bits;
    private byte brkchar;
    private short capheight;
    private byte charset;
    private int chartab;
    private String copyright;
    private byte defchar;
    private short descender;
    private int device;
    private short extleading;
    private short extlen;
    private int face;
    private int firstchar;
    private int fontname;
    private int h_len;
    private short horres;
    private o0000 in;
    private short intleading;
    private boolean isMono;
    private byte italic;
    private int kernpairs;
    private byte kind;
    private int lastchar;
    private short maxwidth;
    private PrintWriter out;
    private byte overs;
    private short pixheight;
    private short pixwidth;
    private short points;
    private int psext;
    private int res1;
    private int res2;
    private short type;
    private byte uline;
    private short verres;
    private short vers;
    private short weight;
    private short widthby;
    private short xheight;

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v2, resolved type: java.lang.String[]} */
    /* JADX WARNING: type inference failed for: r9v0, types: [oOOO0O0O.o0ooO0OO.o00000oo, java.lang.Object] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void HISPj7KHQ7(oOOO0O0O.o0ooO0OO.o0000 r22, java.io.ByteArrayOutputStream r23) {
        /*
            r0 = 38
            r1 = 37
            r2 = 36
            r3 = 35
            r4 = 34
            r5 = 33
            r11 = 198(0xc6, float:2.77E-43)
            r12 = 75
            r13 = 60
            r14 = 45
            r15 = 32
            r16 = 197(0xc5, float:2.76E-43)
            r6 = 256(0x100, float:3.59E-43)
            r17 = 3
            r18 = 2
            r7 = 0
            r8 = 1
            oOOO0O0O.o0ooO0OO.o00000oo r9 = new oOOO0O0O.o0ooO0OO.o00000oo
            r9.<init>()
            int[] r10 = new int[r6]
            r10 = {0, 0, 0, 0, 197, 198, 199, 0, 202, 0, 205, 206, 207, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 32, 33, 34, 35, 36, 37, 38, 169, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 92, 93, 94, 95, 193, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 123, 124, 125, 126, 127, 128, 0, 184, 166, 185, 188, 178, 179, 195, 189, 0, 172, 234, 0, 0, 0, 0, 96, 0, 170, 186, 183, 177, 208, 196, 0, 0, 173, 250, 0, 0, 0, 0, 161, 162, 163, 168, 165, 0, 167, 200, 0, 227, 171, 0, 0, 0, 197, 0, 0, 0, 0, 194, 0, 182, 180, 203, 0, 235, 187, 0, 0, 0, 191, 0, 0, 0, 0, 0, 0, 225, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 233, 0, 0, 0, 0, 0, 0, 251, 0, 0, 0, 0, 0, 0, 241, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 249, 0, 0, 0, 0, 0, 0, 0} // fill-array
            r9.Win2PSStd = r10
            int[] r10 = new int[r6]
            r10 = {0, 0, 0, 0, 2, 2, 2, 0, 2, 0, 2, 2, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 0, 0, 2, 0, 2, 2, 2, 2, 2, 2, 2, 2, 2, 0, 0, 0, 0, 3, 3, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 0, 0, 2, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1} // fill-array
            r9.WinClass = r10
            java.lang.String[] r10 = new java.lang.String[r6]
            java.lang.String r19 = "W00"
            r10[r7] = r19
            java.lang.String r19 = "W01"
            r10[r8] = r19
            java.lang.String r19 = "W02"
            r10[r18] = r19
            java.lang.String r19 = "W03"
            r10[r17] = r19
            java.lang.String r19 = "macron"
            r20 = 4
            r10[r20] = r19
            java.lang.String r20 = "breve"
            r21 = 5
            r10[r21] = r20
            java.lang.String r20 = "dotaccent"
            r21 = 6
            r10[r21] = r20
            java.lang.String r20 = "W07"
            r21 = 7
            r10[r21] = r20
            java.lang.String r20 = "ring"
            r21 = 8
            r10[r21] = r20
            java.lang.String r20 = "W09"
            r21 = 9
            r10[r21] = r20
            java.lang.String r20 = "W0a"
            r21 = 10
            r10[r21] = r20
            java.lang.String r20 = "W0b"
            r21 = 11
            r10[r21] = r20
            java.lang.String r20 = "W0c"
            r21 = 12
            r10[r21] = r20
            java.lang.String r20 = "W0d"
            r21 = 13
            r10[r21] = r20
            java.lang.String r20 = "W0e"
            r21 = 14
            r10[r21] = r20
            java.lang.String r20 = "W0f"
            r21 = 15
            r10[r21] = r20
            java.lang.String r20 = "hungarumlaut"
            r21 = 16
            r10[r21] = r20
            java.lang.String r20 = "ogonek"
            r21 = 17
            r10[r21] = r20
            java.lang.String r20 = "caron"
            r21 = 18
            r10[r21] = r20
            java.lang.String r20 = "W13"
            r21 = 19
            r10[r21] = r20
            java.lang.String r20 = "W14"
            r21 = 20
            r10[r21] = r20
            java.lang.String r20 = "W15"
            r21 = 21
            r10[r21] = r20
            java.lang.String r20 = "W16"
            r21 = 22
            r10[r21] = r20
            java.lang.String r20 = "W17"
            r21 = 23
            r10[r21] = r20
            java.lang.String r20 = "W18"
            r21 = 24
            r10[r21] = r20
            java.lang.String r20 = "W19"
            r21 = 25
            r10[r21] = r20
            java.lang.String r20 = "W1a"
            r21 = 26
            r10[r21] = r20
            java.lang.String r20 = "W1b"
            r21 = 27
            r10[r21] = r20
            java.lang.String r20 = "W1c"
            r21 = 28
            r10[r21] = r20
            java.lang.String r20 = "W1d"
            r21 = 29
            r10[r21] = r20
            java.lang.String r20 = "W1e"
            r21 = 30
            r10[r21] = r20
            java.lang.String r20 = "W1f"
            r21 = 31
            r10[r21] = r20
            java.lang.String r20 = "space"
            r10[r15] = r20
            java.lang.String r20 = "exclam"
            r10[r5] = r20
            java.lang.String r5 = "quotedbl"
            r10[r4] = r5
            java.lang.String r4 = "numbersign"
            r10[r3] = r4
            java.lang.String r3 = "dollar"
            r10[r2] = r3
            java.lang.String r2 = "percent"
            r10[r1] = r2
            java.lang.String r1 = "ampersand"
            r10[r0] = r1
            java.lang.String r0 = "quotesingle"
            r1 = 39
            r10[r1] = r0
            java.lang.String r0 = "parenleft"
            r1 = 40
            r10[r1] = r0
            java.lang.String r0 = "parenright"
            r1 = 41
            r10[r1] = r0
            java.lang.String r0 = "asterisk"
            r1 = 42
            r10[r1] = r0
            java.lang.String r0 = "plus"
            r1 = 43
            r10[r1] = r0
            java.lang.String r0 = "comma"
            r1 = 44
            r10[r1] = r0
            java.lang.String r0 = "hyphen"
            r10[r14] = r0
            java.lang.String r0 = "period"
            r1 = 46
            r10[r1] = r0
            java.lang.String r0 = "slash"
            r1 = 47
            r10[r1] = r0
            java.lang.String r0 = "zero"
            r1 = 48
            r10[r1] = r0
            java.lang.String r0 = "one"
            r1 = 49
            r10[r1] = r0
            java.lang.String r0 = "two"
            r1 = 50
            r10[r1] = r0
            java.lang.String r0 = "three"
            r1 = 51
            r10[r1] = r0
            java.lang.String r0 = "four"
            r1 = 52
            r10[r1] = r0
            java.lang.String r0 = "five"
            r1 = 53
            r10[r1] = r0
            java.lang.String r0 = "six"
            r1 = 54
            r10[r1] = r0
            java.lang.String r0 = "seven"
            r1 = 55
            r10[r1] = r0
            java.lang.String r0 = "eight"
            r1 = 56
            r10[r1] = r0
            java.lang.String r0 = "nine"
            r1 = 57
            r10[r1] = r0
            java.lang.String r0 = "colon"
            r1 = 58
            r10[r1] = r0
            java.lang.String r0 = "semicolon"
            r1 = 59
            r10[r1] = r0
            java.lang.String r0 = "less"
            r10[r13] = r0
            java.lang.String r0 = "equal"
            r1 = 61
            r10[r1] = r0
            java.lang.String r0 = "greater"
            r1 = 62
            r10[r1] = r0
            java.lang.String r0 = "question"
            r1 = 63
            r10[r1] = r0
            java.lang.String r0 = "at"
            r1 = 64
            r10[r1] = r0
            java.lang.String r0 = "A"
            r1 = 65
            r10[r1] = r0
            java.lang.String r0 = "B"
            r1 = 66
            r10[r1] = r0
            java.lang.String r0 = "C"
            r1 = 67
            r10[r1] = r0
            java.lang.String r0 = "D"
            r1 = 68
            r10[r1] = r0
            java.lang.String r0 = "E"
            r1 = 69
            r10[r1] = r0
            java.lang.String r0 = "F"
            r1 = 70
            r10[r1] = r0
            java.lang.String r0 = "G"
            r1 = 71
            r10[r1] = r0
            java.lang.String r0 = "H"
            r1 = 72
            r10[r1] = r0
            java.lang.String r0 = "I"
            r1 = 73
            r10[r1] = r0
            java.lang.String r0 = "J"
            r1 = 74
            r10[r1] = r0
            java.lang.String r0 = "K"
            r10[r12] = r0
            java.lang.String r0 = "L"
            r1 = 76
            r10[r1] = r0
            java.lang.String r0 = "M"
            r1 = 77
            r10[r1] = r0
            java.lang.String r0 = "N"
            r1 = 78
            r10[r1] = r0
            java.lang.String r0 = "O"
            r1 = 79
            r10[r1] = r0
            java.lang.String r0 = "P"
            r1 = 80
            r10[r1] = r0
            java.lang.String r0 = "Q"
            r1 = 81
            r10[r1] = r0
            java.lang.String r0 = "R"
            r1 = 82
            r10[r1] = r0
            java.lang.String r0 = "S"
            r1 = 83
            r10[r1] = r0
            java.lang.String r0 = "T"
            r1 = 84
            r10[r1] = r0
            java.lang.String r0 = "U"
            r1 = 85
            r10[r1] = r0
            java.lang.String r0 = "V"
            r1 = 86
            r10[r1] = r0
            java.lang.String r0 = "W"
            r1 = 87
            r10[r1] = r0
            java.lang.String r0 = "X"
            r1 = 88
            r10[r1] = r0
            java.lang.String r0 = "Y"
            r1 = 89
            r10[r1] = r0
            java.lang.String r0 = "Z"
            r1 = 90
            r10[r1] = r0
            java.lang.String r0 = "bracketleft"
            r1 = 91
            r10[r1] = r0
            java.lang.String r0 = "backslash"
            r1 = 92
            r10[r1] = r0
            java.lang.String r0 = "bracketright"
            r1 = 93
            r10[r1] = r0
            java.lang.String r0 = "asciicircum"
            r1 = 94
            r10[r1] = r0
            java.lang.String r0 = "underscore"
            r1 = 95
            r10[r1] = r0
            java.lang.String r0 = "grave"
            r1 = 96
            r10[r1] = r0
            java.lang.String r0 = "a"
            r1 = 97
            r10[r1] = r0
            java.lang.String r0 = "b"
            r1 = 98
            r10[r1] = r0
            java.lang.String r0 = "c"
            r1 = 99
            r10[r1] = r0
            java.lang.String r0 = "d"
            r1 = 100
            r10[r1] = r0
            java.lang.String r0 = "e"
            r1 = 101(0x65, float:1.42E-43)
            r10[r1] = r0
            java.lang.String r0 = "f"
            r1 = 102(0x66, float:1.43E-43)
            r10[r1] = r0
            java.lang.String r0 = "g"
            r1 = 103(0x67, float:1.44E-43)
            r10[r1] = r0
            java.lang.String r0 = "h"
            r1 = 104(0x68, float:1.46E-43)
            r10[r1] = r0
            java.lang.String r0 = "i"
            r1 = 105(0x69, float:1.47E-43)
            r10[r1] = r0
            java.lang.String r0 = "j"
            r1 = 106(0x6a, float:1.49E-43)
            r10[r1] = r0
            java.lang.String r0 = "k"
            r1 = 107(0x6b, float:1.5E-43)
            r10[r1] = r0
            java.lang.String r0 = "l"
            r1 = 108(0x6c, float:1.51E-43)
            r10[r1] = r0
            java.lang.String r0 = "m"
            r1 = 109(0x6d, float:1.53E-43)
            r10[r1] = r0
            java.lang.String r0 = "n"
            r1 = 110(0x6e, float:1.54E-43)
            r10[r1] = r0
            java.lang.String r0 = "o"
            r1 = 111(0x6f, float:1.56E-43)
            r10[r1] = r0
            java.lang.String r0 = "p"
            r1 = 112(0x70, float:1.57E-43)
            r10[r1] = r0
            java.lang.String r0 = "q"
            r1 = 113(0x71, float:1.58E-43)
            r10[r1] = r0
            java.lang.String r0 = "r"
            r1 = 114(0x72, float:1.6E-43)
            r10[r1] = r0
            java.lang.String r0 = "s"
            r1 = 115(0x73, float:1.61E-43)
            r10[r1] = r0
            java.lang.String r0 = "t"
            r1 = 116(0x74, float:1.63E-43)
            r10[r1] = r0
            java.lang.String r0 = "u"
            r1 = 117(0x75, float:1.64E-43)
            r10[r1] = r0
            java.lang.String r0 = "v"
            r1 = 118(0x76, float:1.65E-43)
            r10[r1] = r0
            java.lang.String r0 = "w"
            r1 = 119(0x77, float:1.67E-43)
            r10[r1] = r0
            java.lang.String r0 = "x"
            r1 = 120(0x78, float:1.68E-43)
            r10[r1] = r0
            java.lang.String r0 = "y"
            r1 = 121(0x79, float:1.7E-43)
            r10[r1] = r0
            java.lang.String r0 = "z"
            r1 = 122(0x7a, float:1.71E-43)
            r10[r1] = r0
            java.lang.String r0 = "braceleft"
            r1 = 123(0x7b, float:1.72E-43)
            r10[r1] = r0
            java.lang.String r0 = "bar"
            r1 = 124(0x7c, float:1.74E-43)
            r10[r1] = r0
            java.lang.String r0 = "braceright"
            r1 = 125(0x7d, float:1.75E-43)
            r10[r1] = r0
            java.lang.String r0 = "asciitilde"
            r1 = 126(0x7e, float:1.77E-43)
            r10[r1] = r0
            java.lang.String r0 = "W7f"
            r1 = 127(0x7f, float:1.78E-43)
            r10[r1] = r0
            java.lang.String r0 = "euro"
            r1 = 128(0x80, float:1.794E-43)
            r10[r1] = r0
            java.lang.String r0 = "W81"
            r1 = 129(0x81, float:1.81E-43)
            r10[r1] = r0
            java.lang.String r0 = "quotesinglbase"
            r1 = 130(0x82, float:1.82E-43)
            r10[r1] = r0
            java.lang.String r0 = "florin"
            r1 = 131(0x83, float:1.84E-43)
            r10[r1] = r0
            java.lang.String r0 = "quotedblbase"
            r1 = 132(0x84, float:1.85E-43)
            r10[r1] = r0
            java.lang.String r0 = "ellipsis"
            r1 = 133(0x85, float:1.86E-43)
            r10[r1] = r0
            java.lang.String r0 = "dagger"
            r1 = 134(0x86, float:1.88E-43)
            r10[r1] = r0
            java.lang.String r0 = "daggerdbl"
            r1 = 135(0x87, float:1.89E-43)
            r10[r1] = r0
            java.lang.String r0 = "circumflex"
            r1 = 136(0x88, float:1.9E-43)
            r10[r1] = r0
            java.lang.String r0 = "perthousand"
            r1 = 137(0x89, float:1.92E-43)
            r10[r1] = r0
            java.lang.String r0 = "Scaron"
            r1 = 138(0x8a, float:1.93E-43)
            r10[r1] = r0
            java.lang.String r0 = "guilsinglleft"
            r1 = 139(0x8b, float:1.95E-43)
            r10[r1] = r0
            java.lang.String r0 = "OE"
            r1 = 140(0x8c, float:1.96E-43)
            r10[r1] = r0
            java.lang.String r0 = "W8d"
            r1 = 141(0x8d, float:1.98E-43)
            r10[r1] = r0
            java.lang.String r0 = "Zcaron"
            r1 = 142(0x8e, float:1.99E-43)
            r10[r1] = r0
            java.lang.String r0 = "W8f"
            r1 = 143(0x8f, float:2.0E-43)
            r10[r1] = r0
            java.lang.String r0 = "W90"
            r1 = 144(0x90, float:2.02E-43)
            r10[r1] = r0
            java.lang.String r0 = "quoteleft"
            r1 = 145(0x91, float:2.03E-43)
            r10[r1] = r0
            java.lang.String r0 = "quoteright"
            r1 = 146(0x92, float:2.05E-43)
            r10[r1] = r0
            java.lang.String r0 = "quotedblleft"
            r1 = 147(0x93, float:2.06E-43)
            r10[r1] = r0
            java.lang.String r0 = "quotedblright"
            r1 = 148(0x94, float:2.07E-43)
            r10[r1] = r0
            java.lang.String r0 = "bullet"
            r1 = 149(0x95, float:2.09E-43)
            r10[r1] = r0
            java.lang.String r0 = "endash"
            r1 = 150(0x96, float:2.1E-43)
            r10[r1] = r0
            java.lang.String r0 = "emdash"
            r1 = 151(0x97, float:2.12E-43)
            r10[r1] = r0
            java.lang.String r0 = "tilde"
            r1 = 152(0x98, float:2.13E-43)
            r10[r1] = r0
            java.lang.String r0 = "trademark"
            r1 = 153(0x99, float:2.14E-43)
            r10[r1] = r0
            java.lang.String r0 = "scaron"
            r1 = 154(0x9a, float:2.16E-43)
            r10[r1] = r0
            java.lang.String r0 = "guilsinglright"
            r1 = 155(0x9b, float:2.17E-43)
            r10[r1] = r0
            java.lang.String r0 = "oe"
            r1 = 156(0x9c, float:2.19E-43)
            r10[r1] = r0
            java.lang.String r0 = "W9d"
            r1 = 157(0x9d, float:2.2E-43)
            r10[r1] = r0
            java.lang.String r0 = "zcaron"
            r1 = 158(0x9e, float:2.21E-43)
            r10[r1] = r0
            java.lang.String r0 = "Ydieresis"
            r1 = 159(0x9f, float:2.23E-43)
            r10[r1] = r0
            java.lang.String r0 = "reqspace"
            r1 = 160(0xa0, float:2.24E-43)
            r10[r1] = r0
            java.lang.String r0 = "exclamdown"
            r1 = 161(0xa1, float:2.26E-43)
            r10[r1] = r0
            java.lang.String r0 = "cent"
            r1 = 162(0xa2, float:2.27E-43)
            r10[r1] = r0
            java.lang.String r0 = "sterling"
            r1 = 163(0xa3, float:2.28E-43)
            r10[r1] = r0
            java.lang.String r0 = "currency"
            r1 = 164(0xa4, float:2.3E-43)
            r10[r1] = r0
            java.lang.String r0 = "yen"
            r1 = 165(0xa5, float:2.31E-43)
            r10[r1] = r0
            java.lang.String r0 = "brokenbar"
            r1 = 166(0xa6, float:2.33E-43)
            r10[r1] = r0
            java.lang.String r0 = "section"
            r1 = 167(0xa7, float:2.34E-43)
            r10[r1] = r0
            java.lang.String r0 = "dieresis"
            r1 = 168(0xa8, float:2.35E-43)
            r10[r1] = r0
            java.lang.String r0 = "copyright"
            r1 = 169(0xa9, float:2.37E-43)
            r10[r1] = r0
            java.lang.String r0 = "ordfeminine"
            r1 = 170(0xaa, float:2.38E-43)
            r10[r1] = r0
            java.lang.String r0 = "guillemotleft"
            r1 = 171(0xab, float:2.4E-43)
            r10[r1] = r0
            java.lang.String r0 = "logicalnot"
            r1 = 172(0xac, float:2.41E-43)
            r10[r1] = r0
            java.lang.String r0 = "syllable"
            r1 = 173(0xad, float:2.42E-43)
            r10[r1] = r0
            java.lang.String r0 = "registered"
            r1 = 174(0xae, float:2.44E-43)
            r10[r1] = r0
            r0 = 175(0xaf, float:2.45E-43)
            r10[r0] = r19
            java.lang.String r0 = "degree"
            r1 = 176(0xb0, float:2.47E-43)
            r10[r1] = r0
            java.lang.String r0 = "plusminus"
            r1 = 177(0xb1, float:2.48E-43)
            r10[r1] = r0
            java.lang.String r0 = "twosuperior"
            r1 = 178(0xb2, float:2.5E-43)
            r10[r1] = r0
            java.lang.String r0 = "threesuperior"
            r1 = 179(0xb3, float:2.51E-43)
            r10[r1] = r0
            java.lang.String r0 = "acute"
            r1 = 180(0xb4, float:2.52E-43)
            r10[r1] = r0
            java.lang.String r0 = "mu"
            r1 = 181(0xb5, float:2.54E-43)
            r10[r1] = r0
            java.lang.String r0 = "paragraph"
            r1 = 182(0xb6, float:2.55E-43)
            r10[r1] = r0
            java.lang.String r0 = "periodcentered"
            r1 = 183(0xb7, float:2.56E-43)
            r10[r1] = r0
            java.lang.String r0 = "cedilla"
            r1 = 184(0xb8, float:2.58E-43)
            r10[r1] = r0
            java.lang.String r0 = "onesuperior"
            r1 = 185(0xb9, float:2.59E-43)
            r10[r1] = r0
            java.lang.String r0 = "ordmasculine"
            r1 = 186(0xba, float:2.6E-43)
            r10[r1] = r0
            java.lang.String r0 = "guillemotright"
            r1 = 187(0xbb, float:2.62E-43)
            r10[r1] = r0
            java.lang.String r0 = "onequarter"
            r1 = 188(0xbc, float:2.63E-43)
            r10[r1] = r0
            java.lang.String r0 = "onehalf"
            r1 = 189(0xbd, float:2.65E-43)
            r10[r1] = r0
            java.lang.String r0 = "threequarters"
            r1 = 190(0xbe, float:2.66E-43)
            r10[r1] = r0
            java.lang.String r0 = "questiondown"
            r1 = 191(0xbf, float:2.68E-43)
            r10[r1] = r0
            java.lang.String r0 = "Agrave"
            r1 = 192(0xc0, float:2.69E-43)
            r10[r1] = r0
            java.lang.String r0 = "Aacute"
            r1 = 193(0xc1, float:2.7E-43)
            r10[r1] = r0
            java.lang.String r0 = "Acircumflex"
            r1 = 194(0xc2, float:2.72E-43)
            r10[r1] = r0
            java.lang.String r0 = "Atilde"
            r1 = 195(0xc3, float:2.73E-43)
            r10[r1] = r0
            java.lang.String r0 = "Adieresis"
            r1 = 196(0xc4, float:2.75E-43)
            r10[r1] = r0
            java.lang.String r0 = "Aring"
            r10[r16] = r0
            java.lang.String r0 = "AE"
            r10[r11] = r0
            java.lang.String r0 = "Ccedilla"
            r1 = 199(0xc7, float:2.79E-43)
            r10[r1] = r0
            java.lang.String r0 = "Egrave"
            r1 = 200(0xc8, float:2.8E-43)
            r10[r1] = r0
            java.lang.String r0 = "Eacute"
            r1 = 201(0xc9, float:2.82E-43)
            r10[r1] = r0
            java.lang.String r0 = "Ecircumflex"
            r1 = 202(0xca, float:2.83E-43)
            r10[r1] = r0
            java.lang.String r0 = "Edieresis"
            r1 = 203(0xcb, float:2.84E-43)
            r10[r1] = r0
            java.lang.String r0 = "Igrave"
            r1 = 204(0xcc, float:2.86E-43)
            r10[r1] = r0
            java.lang.String r0 = "Iacute"
            r1 = 205(0xcd, float:2.87E-43)
            r10[r1] = r0
            java.lang.String r0 = "Icircumflex"
            r1 = 206(0xce, float:2.89E-43)
            r10[r1] = r0
            java.lang.String r0 = "Idieresis"
            r1 = 207(0xcf, float:2.9E-43)
            r10[r1] = r0
            java.lang.String r0 = "Eth"
            r1 = 208(0xd0, float:2.91E-43)
            r10[r1] = r0
            java.lang.String r0 = "Ntilde"
            r1 = 209(0xd1, float:2.93E-43)
            r10[r1] = r0
            java.lang.String r0 = "Ograve"
            r1 = 210(0xd2, float:2.94E-43)
            r10[r1] = r0
            java.lang.String r0 = "Oacute"
            r1 = 211(0xd3, float:2.96E-43)
            r10[r1] = r0
            java.lang.String r0 = "Ocircumflex"
            r1 = 212(0xd4, float:2.97E-43)
            r10[r1] = r0
            java.lang.String r0 = "Otilde"
            r1 = 213(0xd5, float:2.98E-43)
            r10[r1] = r0
            java.lang.String r0 = "Odieresis"
            r1 = 214(0xd6, float:3.0E-43)
            r10[r1] = r0
            java.lang.String r0 = "multiply"
            r1 = 215(0xd7, float:3.01E-43)
            r10[r1] = r0
            java.lang.String r0 = "Oslash"
            r1 = 216(0xd8, float:3.03E-43)
            r10[r1] = r0
            java.lang.String r0 = "Ugrave"
            r1 = 217(0xd9, float:3.04E-43)
            r10[r1] = r0
            java.lang.String r0 = "Uacute"
            r1 = 218(0xda, float:3.05E-43)
            r10[r1] = r0
            java.lang.String r0 = "Ucircumflex"
            r1 = 219(0xdb, float:3.07E-43)
            r10[r1] = r0
            java.lang.String r0 = "Udieresis"
            r1 = 220(0xdc, float:3.08E-43)
            r10[r1] = r0
            java.lang.String r0 = "Yacute"
            r1 = 221(0xdd, float:3.1E-43)
            r10[r1] = r0
            java.lang.String r0 = "Thorn"
            r1 = 222(0xde, float:3.11E-43)
            r10[r1] = r0
            java.lang.String r0 = "germandbls"
            r1 = 223(0xdf, float:3.12E-43)
            r10[r1] = r0
            java.lang.String r0 = "agrave"
            r1 = 224(0xe0, float:3.14E-43)
            r10[r1] = r0
            java.lang.String r0 = "aacute"
            r1 = 225(0xe1, float:3.15E-43)
            r10[r1] = r0
            java.lang.String r0 = "acircumflex"
            r1 = 226(0xe2, float:3.17E-43)
            r10[r1] = r0
            java.lang.String r0 = "atilde"
            r1 = 227(0xe3, float:3.18E-43)
            r10[r1] = r0
            java.lang.String r0 = "adieresis"
            r1 = 228(0xe4, float:3.2E-43)
            r10[r1] = r0
            java.lang.String r0 = "aring"
            r1 = 229(0xe5, float:3.21E-43)
            r10[r1] = r0
            java.lang.String r0 = "ae"
            r1 = 230(0xe6, float:3.22E-43)
            r10[r1] = r0
            java.lang.String r0 = "ccedilla"
            r1 = 231(0xe7, float:3.24E-43)
            r10[r1] = r0
            java.lang.String r0 = "egrave"
            r1 = 232(0xe8, float:3.25E-43)
            r10[r1] = r0
            java.lang.String r0 = "eacute"
            r1 = 233(0xe9, float:3.27E-43)
            r10[r1] = r0
            java.lang.String r0 = "ecircumflex"
            r1 = 234(0xea, float:3.28E-43)
            r10[r1] = r0
            java.lang.String r0 = "edieresis"
            r1 = 235(0xeb, float:3.3E-43)
            r10[r1] = r0
            java.lang.String r0 = "igrave"
            r1 = 236(0xec, float:3.31E-43)
            r10[r1] = r0
            java.lang.String r0 = "iacute"
            r1 = 237(0xed, float:3.32E-43)
            r10[r1] = r0
            java.lang.String r0 = "icircumflex"
            r1 = 238(0xee, float:3.34E-43)
            r10[r1] = r0
            java.lang.String r0 = "idieresis"
            r1 = 239(0xef, float:3.35E-43)
            r10[r1] = r0
            java.lang.String r0 = "eth"
            r1 = 240(0xf0, float:3.36E-43)
            r10[r1] = r0
            java.lang.String r0 = "ntilde"
            r1 = 241(0xf1, float:3.38E-43)
            r10[r1] = r0
            java.lang.String r0 = "ograve"
            r1 = 242(0xf2, float:3.39E-43)
            r10[r1] = r0
            java.lang.String r0 = "oacute"
            r1 = 243(0xf3, float:3.4E-43)
            r10[r1] = r0
            java.lang.String r0 = "ocircumflex"
            r1 = 244(0xf4, float:3.42E-43)
            r10[r1] = r0
            java.lang.String r0 = "otilde"
            r1 = 245(0xf5, float:3.43E-43)
            r10[r1] = r0
            java.lang.String r0 = "odieresis"
            r1 = 246(0xf6, float:3.45E-43)
            r10[r1] = r0
            java.lang.String r0 = "divide"
            r1 = 247(0xf7, float:3.46E-43)
            r10[r1] = r0
            java.lang.String r0 = "oslash"
            r1 = 248(0xf8, float:3.48E-43)
            r10[r1] = r0
            java.lang.String r0 = "ugrave"
            r1 = 249(0xf9, float:3.49E-43)
            r10[r1] = r0
            java.lang.String r0 = "uacute"
            r1 = 250(0xfa, float:3.5E-43)
            r10[r1] = r0
            java.lang.String r0 = "ucircumflex"
            r1 = 251(0xfb, float:3.52E-43)
            r10[r1] = r0
            java.lang.String r0 = "udieresis"
            r1 = 252(0xfc, float:3.53E-43)
            r10[r1] = r0
            java.lang.String r0 = "yacute"
            r1 = 253(0xfd, float:3.55E-43)
            r10[r1] = r0
            java.lang.String r0 = "thorn"
            r1 = 254(0xfe, float:3.56E-43)
            r10[r1] = r0
            java.lang.String r0 = "ydieresis"
            r1 = 255(0xff, float:3.57E-43)
            r10[r1] = r0
            r9.WinChars = r10
            r0 = r22
            r9.in = r0
            java.io.PrintWriter r0 = new java.io.PrintWriter
            java.io.OutputStreamWriter r1 = new java.io.OutputStreamWriter
            java.lang.String r2 = "ISO-8859-1"
            r3 = r23
            r1.<init>(r3, r2)
            r0.<init>(r1)
            r9.out = r0
            oOOO0O0O.o0ooO0OO.o0000 r0 = r9.in
            r3 = 0
            r0.OooO00o(r3)
            oOOO0O0O.o0ooO0OO.o0000 r0 = r9.in
            short r0 = r0.R7N8DF4OVS()
            r9.vers = r0
            oOOO0O0O.o0ooO0OO.o0000 r0 = r9.in
            int r0 = r0.BsUTWEAMAI()
            r9.h_len = r0
            byte[] r0 = new byte[r13]
            oOOO0O0O.o0ooO0OO.o0000 r1 = r9.in
            r1.getClass()
            r1.readFully(r0, r7, r13)
            r1 = r7
        L_0x064b:
            if (r1 >= r13) goto L_0x0654
            byte r3 = r0[r1]
            if (r3 != 0) goto L_0x0652
            goto L_0x0654
        L_0x0652:
            int r1 = r1 + r8
            goto L_0x064b
        L_0x0654:
            java.lang.String r3 = new java.lang.String
            r3.<init>(r0, r7, r1, r2)
            r9.copyright = r3
            oOOO0O0O.o0ooO0OO.o0000 r0 = r9.in
            short r0 = r0.R7N8DF4OVS()
            r9.type = r0
            oOOO0O0O.o0ooO0OO.o0000 r0 = r9.in
            short r0 = r0.R7N8DF4OVS()
            r9.points = r0
            oOOO0O0O.o0ooO0OO.o0000 r0 = r9.in
            short r0 = r0.R7N8DF4OVS()
            r9.verres = r0
            oOOO0O0O.o0ooO0OO.o0000 r0 = r9.in
            short r0 = r0.R7N8DF4OVS()
            r9.horres = r0
            oOOO0O0O.o0ooO0OO.o0000 r0 = r9.in
            short r0 = r0.R7N8DF4OVS()
            r9.ascent = r0
            oOOO0O0O.o0ooO0OO.o0000 r0 = r9.in
            short r0 = r0.R7N8DF4OVS()
            r9.intleading = r0
            oOOO0O0O.o0ooO0OO.o0000 r0 = r9.in
            short r0 = r0.R7N8DF4OVS()
            r9.extleading = r0
            oOOO0O0O.o0ooO0OO.o0000 r0 = r9.in
            int r0 = r0.read()
            byte r0 = (byte) r0
            r9.italic = r0
            oOOO0O0O.o0ooO0OO.o0000 r0 = r9.in
            int r0 = r0.read()
            byte r0 = (byte) r0
            r9.uline = r0
            oOOO0O0O.o0ooO0OO.o0000 r0 = r9.in
            int r0 = r0.read()
            byte r0 = (byte) r0
            r9.overs = r0
            oOOO0O0O.o0ooO0OO.o0000 r0 = r9.in
            short r0 = r0.R7N8DF4OVS()
            r9.weight = r0
            oOOO0O0O.o0ooO0OO.o0000 r0 = r9.in
            int r0 = r0.read()
            byte r0 = (byte) r0
            r9.charset = r0
            oOOO0O0O.o0ooO0OO.o0000 r0 = r9.in
            short r0 = r0.R7N8DF4OVS()
            r9.pixwidth = r0
            oOOO0O0O.o0ooO0OO.o0000 r0 = r9.in
            short r0 = r0.R7N8DF4OVS()
            r9.pixheight = r0
            oOOO0O0O.o0ooO0OO.o0000 r0 = r9.in
            int r0 = r0.read()
            byte r0 = (byte) r0
            r9.kind = r0
            oOOO0O0O.o0ooO0OO.o0000 r0 = r9.in
            short r0 = r0.R7N8DF4OVS()
            r9.avgwidth = r0
            oOOO0O0O.o0ooO0OO.o0000 r0 = r9.in
            short r0 = r0.R7N8DF4OVS()
            r9.maxwidth = r0
            oOOO0O0O.o0ooO0OO.o0000 r0 = r9.in
            int r0 = r0.read()
            r9.firstchar = r0
            oOOO0O0O.o0ooO0OO.o0000 r0 = r9.in
            int r0 = r0.read()
            r9.lastchar = r0
            oOOO0O0O.o0ooO0OO.o0000 r0 = r9.in
            int r0 = r0.read()
            byte r0 = (byte) r0
            r9.defchar = r0
            oOOO0O0O.o0ooO0OO.o0000 r0 = r9.in
            int r0 = r0.read()
            byte r0 = (byte) r0
            r9.brkchar = r0
            oOOO0O0O.o0ooO0OO.o0000 r0 = r9.in
            short r0 = r0.R7N8DF4OVS()
            r9.widthby = r0
            oOOO0O0O.o0ooO0OO.o0000 r0 = r9.in
            int r0 = r0.BsUTWEAMAI()
            r9.device = r0
            oOOO0O0O.o0ooO0OO.o0000 r0 = r9.in
            int r0 = r0.BsUTWEAMAI()
            r9.face = r0
            oOOO0O0O.o0ooO0OO.o0000 r0 = r9.in
            int r0 = r0.BsUTWEAMAI()
            r9.bits = r0
            oOOO0O0O.o0ooO0OO.o0000 r0 = r9.in
            int r0 = r0.BsUTWEAMAI()
            r9.bitoff = r0
            oOOO0O0O.o0ooO0OO.o0000 r0 = r9.in
            short r0 = r0.R7N8DF4OVS()
            r9.extlen = r0
            oOOO0O0O.o0ooO0OO.o0000 r0 = r9.in
            int r0 = r0.BsUTWEAMAI()
            r9.psext = r0
            oOOO0O0O.o0ooO0OO.o0000 r0 = r9.in
            int r0 = r0.BsUTWEAMAI()
            r9.chartab = r0
            oOOO0O0O.o0ooO0OO.o0000 r0 = r9.in
            int r0 = r0.BsUTWEAMAI()
            r9.res1 = r0
            oOOO0O0O.o0ooO0OO.o0000 r0 = r9.in
            int r0 = r0.BsUTWEAMAI()
            r9.kernpairs = r0
            oOOO0O0O.o0ooO0OO.o0000 r0 = r9.in
            int r0 = r0.BsUTWEAMAI()
            r9.res2 = r0
            oOOO0O0O.o0ooO0OO.o0000 r0 = r9.in
            int r0 = r0.BsUTWEAMAI()
            r9.fontname = r0
            int r0 = r9.h_len
            long r0 = (long) r0
            oOOO0O0O.o0ooO0OO.o0000 r2 = r9.in
            long r2 = r2.Wja3o2vx62()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L_0x0a78
            short r0 = r9.extlen
            r1 = 30
            if (r0 != r1) goto L_0x0a78
            int r0 = r9.fontname
            if (r0 < r12) goto L_0x0a78
            r1 = 512(0x200, float:7.175E-43)
            if (r0 > r1) goto L_0x0a78
            oOOO0O0O.o0ooO0OO.o0000 r0 = r9.in
            int r1 = r9.psext
            int r1 = r1 + 14
            long r1 = (long) r1
            r0.OooO00o(r1)
            oOOO0O0O.o0ooO0OO.o0000 r0 = r9.in
            short r0 = r0.R7N8DF4OVS()
            r9.capheight = r0
            oOOO0O0O.o0ooO0OO.o0000 r0 = r9.in
            short r0 = r0.R7N8DF4OVS()
            r9.xheight = r0
            oOOO0O0O.o0ooO0OO.o0000 r0 = r9.in
            short r0 = r0.R7N8DF4OVS()
            r9.ascender = r0
            oOOO0O0O.o0ooO0OO.o0000 r0 = r9.in
            short r0 = r0.R7N8DF4OVS()
            r9.descender = r0
            java.io.PrintWriter r0 = r9.out
            java.lang.String r1 = "StartFontMetrics 2.0\n"
            r0.print(r1)
            java.lang.String r0 = r9.copyright
            int r0 = r0.length()
            r1 = 10
            if (r0 <= 0) goto L_0x07d8
            java.io.PrintWriter r0 = r9.out
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Comment "
            r2.<init>(r3)
            java.lang.String r3 = r9.copyright
            r2.append(r3)
            r2.append(r1)
            java.lang.String r2 = r2.toString()
            r0.print(r2)
        L_0x07d8:
            java.io.PrintWriter r0 = r9.out
            java.lang.String r2 = "FontName "
            r0.print(r2)
            oOOO0O0O.o0ooO0OO.o0000 r0 = r9.in
            int r2 = r9.fontname
            long r2 = (long) r2
            r0.OooO00o(r2)
            java.lang.String r0 = r9.DxDJysLV5r()
            java.io.PrintWriter r2 = r9.out
            r2.print(r0)
            java.io.PrintWriter r2 = r9.out
            java.lang.String r3 = "\nEncodingScheme "
            r2.print(r3)
            byte r2 = r9.charset
            if (r2 == 0) goto L_0x0803
            java.io.PrintWriter r2 = r9.out
            java.lang.String r3 = "FontSpecific\n"
            r2.print(r3)
            goto L_0x080a
        L_0x0803:
            java.io.PrintWriter r2 = r9.out
            java.lang.String r3 = "AdobeStandardEncoding\n"
            r2.print(r3)
        L_0x080a:
            java.io.PrintWriter r2 = r9.out
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "FullName "
            r3.<init>(r4)
            java.lang.String r4 = r0.replace(r14, r15)
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            r2.print(r3)
            int r2 = r9.face
            if (r2 == 0) goto L_0x0842
            oOOO0O0O.o0ooO0OO.o0000 r3 = r9.in
            long r4 = (long) r2
            r3.OooO00o(r4)
            java.io.PrintWriter r2 = r9.out
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "\nFamilyName "
            r3.<init>(r4)
            java.lang.String r4 = r9.DxDJysLV5r()
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            r2.print(r3)
        L_0x0842:
            java.io.PrintWriter r2 = r9.out
            java.lang.String r3 = "\nWeight "
            r2.print(r3)
            short r2 = r9.weight
            r3 = 475(0x1db, float:6.66E-43)
            if (r2 > r3) goto L_0x0894
            java.lang.String r2 = r0.toLowerCase()
            java.lang.String r3 = "bold"
            int r2 = r2.indexOf(r3)
            if (r2 < 0) goto L_0x085c
            goto L_0x0894
        L_0x085c:
            short r2 = r9.weight
            r3 = 325(0x145, float:4.55E-43)
            if (r2 >= r3) goto L_0x0864
            if (r2 != 0) goto L_0x0870
        L_0x0864:
            java.lang.String r2 = r0.toLowerCase()
            java.lang.String r3 = "light"
            int r2 = r2.indexOf(r3)
            if (r2 < 0) goto L_0x0878
        L_0x0870:
            java.io.PrintWriter r2 = r9.out
            java.lang.String r3 = "Light"
            r2.print(r3)
            goto L_0x089b
        L_0x0878:
            java.lang.String r2 = r0.toLowerCase()
            java.lang.String r3 = "black"
            int r2 = r2.indexOf(r3)
            if (r2 < 0) goto L_0x088c
            java.io.PrintWriter r2 = r9.out
            java.lang.String r3 = "Black"
            r2.print(r3)
            goto L_0x089b
        L_0x088c:
            java.io.PrintWriter r2 = r9.out
            java.lang.String r3 = "Medium"
            r2.print(r3)
            goto L_0x089b
        L_0x0894:
            java.io.PrintWriter r2 = r9.out
            java.lang.String r3 = "Bold"
            r2.print(r3)
        L_0x089b:
            java.io.PrintWriter r2 = r9.out
            java.lang.String r3 = "\nItalicAngle "
            r2.print(r3)
            byte r2 = r9.italic
            if (r2 != 0) goto L_0x08bb
            java.lang.String r0 = r0.toLowerCase()
            java.lang.String r2 = "italic"
            int r0 = r0.indexOf(r2)
            if (r0 < 0) goto L_0x08b3
            goto L_0x08bb
        L_0x08b3:
            java.io.PrintWriter r0 = r9.out
            java.lang.String r2 = "0"
            r0.print(r2)
            goto L_0x08c2
        L_0x08bb:
            java.io.PrintWriter r0 = r9.out
            java.lang.String r2 = "-12.00"
            r0.print(r2)
        L_0x08c2:
            java.io.PrintWriter r0 = r9.out
            java.lang.String r2 = "\nIsFixedPitch "
            r0.print(r2)
            byte r0 = r9.kind
            r0 = r0 & r8
            if (r0 == 0) goto L_0x08df
            short r0 = r9.avgwidth
            short r2 = r9.maxwidth
            if (r0 != r2) goto L_0x08d5
            goto L_0x08df
        L_0x08d5:
            java.io.PrintWriter r0 = r9.out
            java.lang.String r2 = "false"
            r0.print(r2)
            r9.isMono = r7
            goto L_0x08e8
        L_0x08df:
            java.io.PrintWriter r0 = r9.out
            java.lang.String r2 = "true"
            r0.print(r2)
            r9.isMono = r8
        L_0x08e8:
            java.io.PrintWriter r0 = r9.out
            java.lang.String r2 = "\nFontBBox"
            r0.print(r2)
            boolean r0 = r9.isMono
            if (r0 == 0) goto L_0x08f9
            r0 = -20
            r9.eyd3OXAZgV(r0)
            goto L_0x08fe
        L_0x08f9:
            r0 = -100
            r9.eyd3OXAZgV(r0)
        L_0x08fe:
            short r0 = r9.descender
            int r0 = r0 + 5
            int r0 = -r0
            r9.eyd3OXAZgV(r0)
            short r0 = r9.maxwidth
            int r0 = r0 + r1
            r9.eyd3OXAZgV(r0)
            short r0 = r9.ascent
            int r0 = r0 + 5
            r9.eyd3OXAZgV(r0)
            java.io.PrintWriter r0 = r9.out
            java.lang.String r2 = "\nCapHeight"
            r0.print(r2)
            short r0 = r9.capheight
            r9.eyd3OXAZgV(r0)
            java.io.PrintWriter r0 = r9.out
            java.lang.String r2 = "\nXHeight"
            r0.print(r2)
            short r0 = r9.xheight
            r9.eyd3OXAZgV(r0)
            java.io.PrintWriter r0 = r9.out
            java.lang.String r2 = "\nDescender"
            r0.print(r2)
            short r0 = r9.descender
            int r0 = -r0
            r9.eyd3OXAZgV(r0)
            java.io.PrintWriter r0 = r9.out
            java.lang.String r2 = "\nAscender"
            r0.print(r2)
            short r0 = r9.ascender
            r9.eyd3OXAZgV(r0)
            java.io.PrintWriter r0 = r9.out
            r0.print(r1)
            int r0 = r9.lastchar
            int r2 = r9.firstchar
            int r0 = r0 - r2
            int r0 = r0 + r8
            int[] r2 = new int[r0]
            oOOO0O0O.o0ooO0OO.o0000 r3 = r9.in
            int r4 = r9.chartab
            long r4 = (long) r4
            r3.OooO00o(r4)
            r3 = r7
        L_0x095a:
            if (r3 >= r0) goto L_0x0966
            oOOO0O0O.o0ooO0OO.o0000 r4 = r9.in
            int r4 = r4.OyIbF7L6XB()
            r2[r3] = r4
            int r3 = r3 + r8
            goto L_0x095a
        L_0x0966:
            int[] r3 = new int[r6]
            byte r4 = r9.charset
            if (r4 != 0) goto L_0x097c
            int r4 = r9.firstchar
        L_0x096e:
            int r5 = r9.lastchar
            if (r4 > r5) goto L_0x097c
            int[] r5 = r9.Win2PSStd
            r5 = r5[r4]
            if (r5 == 0) goto L_0x097a
            r3[r5] = r4
        L_0x097a:
            int r4 = r4 + r8
            goto L_0x096e
        L_0x097c:
            java.io.PrintWriter r4 = r9.out
            java.lang.String r5 = "StartCharMetrics"
            r4.print(r5)
            r9.eyd3OXAZgV(r0)
            java.io.PrintWriter r0 = r9.out
            r0.print(r1)
            byte r0 = r9.charset
            if (r0 == 0) goto L_0x09a3
            int r0 = r9.firstchar
        L_0x0991:
            int r3 = r9.lastchar
            if (r0 > r3) goto L_0x09d6
            int r3 = r9.firstchar
            int r3 = r0 - r3
            r3 = r2[r3]
            if (r3 == 0) goto L_0x09a1
            r4 = 0
            r9.Wja3o2vx62(r0, r3, r4)
        L_0x09a1:
            int r0 = r0 + r8
            goto L_0x0991
        L_0x09a3:
            r0 = r7
        L_0x09a4:
            if (r0 >= r6) goto L_0x09be
            r4 = r3[r0]
            if (r4 == 0) goto L_0x09bc
            int r5 = r9.firstchar
            int r5 = r4 - r5
            r5 = r2[r5]
            java.lang.String[] r10 = r9.WinChars
            r10 = r10[r4]
            r9.Wja3o2vx62(r0, r5, r10)
            int r5 = r9.firstchar
            int r4 = r4 - r5
            r2[r4] = r7
        L_0x09bc:
            int r0 = r0 + r8
            goto L_0x09a4
        L_0x09be:
            int r0 = r9.firstchar
        L_0x09c0:
            int r3 = r9.lastchar
            if (r0 > r3) goto L_0x09d6
            int r3 = r9.firstchar
            int r3 = r0 - r3
            r3 = r2[r3]
            if (r3 == 0) goto L_0x09d4
            java.lang.String[] r4 = r9.WinChars
            r4 = r4[r0]
            r5 = -1
            r9.Wja3o2vx62(r5, r3, r4)
        L_0x09d4:
            int r0 = r0 + r8
            goto L_0x09c0
        L_0x09d6:
            java.io.PrintWriter r0 = r9.out
            java.lang.String r2 = "EndCharMetrics\n"
            r0.print(r2)
            int r0 = r9.kernpairs
            if (r0 != 0) goto L_0x09e3
            goto L_0x0a6b
        L_0x09e3:
            oOOO0O0O.o0ooO0OO.o0000 r2 = r9.in
            long r3 = (long) r0
            r2.OooO00o(r3)
            oOOO0O0O.o0ooO0OO.o0000 r0 = r9.in
            int r0 = r0.OyIbF7L6XB()
            int r0 = r0 * 3
            int[] r2 = new int[r0]
            r3 = r7
            r4 = r3
        L_0x09f5:
            if (r3 >= r0) goto L_0x0a19
            int r5 = r3 + 1
            oOOO0O0O.o0ooO0OO.o0000 r6 = r9.in
            int r6 = r6.read()
            r2[r3] = r6
            int r6 = r3 + 2
            oOOO0O0O.o0ooO0OO.o0000 r10 = r9.in
            int r10 = r10.read()
            r2[r5] = r10
            int r3 = r3 + 3
            oOOO0O0O.o0ooO0OO.o0000 r5 = r9.in
            short r5 = r5.R7N8DF4OVS()
            r2[r6] = r5
            if (r5 == 0) goto L_0x09f5
            int r4 = r4 + r8
            goto L_0x09f5
        L_0x0a19:
            if (r4 != 0) goto L_0x0a1c
            goto L_0x0a6b
        L_0x0a1c:
            java.io.PrintWriter r3 = r9.out
            java.lang.String r5 = "StartKernData\nStartKernPairs"
            r3.print(r5)
            r9.eyd3OXAZgV(r4)
            java.io.PrintWriter r3 = r9.out
            r3.print(r1)
        L_0x0a2b:
            if (r7 >= r0) goto L_0x0a64
            int r3 = r7 + 2
            r4 = r2[r3]
            if (r4 == 0) goto L_0x0a61
            java.io.PrintWriter r4 = r9.out
            java.lang.String r5 = "KPX "
            r4.print(r5)
            java.io.PrintWriter r4 = r9.out
            java.lang.String[] r5 = r9.WinChars
            r6 = r2[r7]
            r5 = r5[r6]
            r4.print(r5)
            java.io.PrintWriter r4 = r9.out
            r4.print(r15)
            java.io.PrintWriter r4 = r9.out
            java.lang.String[] r5 = r9.WinChars
            int r6 = r7 + 1
            r6 = r2[r6]
            r5 = r5[r6]
            r4.print(r5)
            r3 = r2[r3]
            r9.eyd3OXAZgV(r3)
            java.io.PrintWriter r3 = r9.out
            r3.print(r1)
        L_0x0a61:
            int r7 = r7 + 3
            goto L_0x0a2b
        L_0x0a64:
            java.io.PrintWriter r0 = r9.out
            java.lang.String r1 = "EndKernPairs\nEndKernData\n"
            r0.print(r1)
        L_0x0a6b:
            java.io.PrintWriter r0 = r9.out
            java.lang.String r1 = "EndFontMetrics\n"
            r0.print(r1)
            java.io.PrintWriter r0 = r9.out
            r0.flush()
            return
        L_0x0a78:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r1 = "not.a.valid.pfm.file"
            java.lang.Object[] r2 = new java.lang.Object[r7]
            java.lang.String r1 = oOOO0O0O.o0ooO00.C6665HISPj7KHQ7.Wja3o2vx62(r1, r2)
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0ooO0OO.C6765o00000oo.HISPj7KHQ7(oOOO0O0O.o0ooO0OO.o0000, java.io.ByteArrayOutputStream):void");
    }

    public final String DxDJysLV5r() {
        StringBuffer stringBuffer = new StringBuffer();
        while (true) {
            int read = this.in.read();
            if (read <= 0) {
                return stringBuffer.toString();
            }
            stringBuffer.append((char) read);
        }
    }

    public final void Wja3o2vx62(int i, int i2, String str) {
        this.out.print("C ");
        eyd3OXAZgV(i);
        this.out.print(" ; WX ");
        eyd3OXAZgV(i2);
        if (str != null) {
            this.out.print(" ; N ");
            this.out.print(str);
        }
        this.out.print(" ;\n");
    }

    public final void eyd3OXAZgV(int i) {
        this.out.print(' ');
        this.out.print(i);
    }
}
