package oOOO0O0O.o0ooO0OO;

import oOOO0O0O.o0ooO00.C6665HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0ooO0OO.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C6691BsUTWEAMAI {
    private static char[] baseTypes;
    private static final byte[] rtypes = new byte[65536];
    private byte[] embeddings;
    private byte[] initialTypes;
    private byte paragraphEmbeddingLevel = -1;
    private byte[] resultLevels;
    private byte[] resultTypes;
    private int textLength;

    /* JADX WARNING: type inference failed for: r5v0, types: [int] */
    /* JADX WARNING: Multi-variable type inference failed */
    static {
        /*
            r0 = 65536(0x10000, float:9.18355E-41)
            byte[] r0 = new byte[r0]
            rtypes = r0
            r0 = 0
            r1 = 1725(0x6bd, float:2.417E-42)
            char[] r1 = new char[r1]
            r1 = {0, 8, 14, 9, 9, 16, 10, 10, 15, 11, 11, 16, 12, 12, 17, 13, 13, 15, 14, 27, 14, 28, 30, 15, 31, 31, 16, 32, 32, 17, 33, 34, 18, 35, 37, 10, 38, 42, 18, 43, 43, 10, 44, 44, 12, 45, 45, 10, 46, 46, 12, 47, 47, 9, 48, 57, 8, 58, 58, 12, 59, 64, 18, 65, 90, 0, 91, 96, 18, 97, 122, 0, 123, 126, 18, 127, 132, 14, 133, 133, 15, 134, 159, 14, 160, 160, 12, 161, 161, 18, 162, 165, 10, 166, 169, 18, 170, 170, 0, 171, 175, 18, 176, 177, 10, 178, 179, 8, 180, 180, 18, 181, 181, 0, 182, 184, 18, 185, 185, 8, 186, 186, 0, 187, 191, 18, 192, 214, 0, 215, 215, 18, 216, 246, 0, 247, 247, 18, 248, 696, 0, 697, 698, 18, 699, 705, 0, 706, 719, 18, 720, 721, 0, 722, 735, 18, 736, 740, 0, 741, 749, 18, 750, 750, 0, 751, 767, 18, 768, 855, 13, 856, 860, 0, 861, 879, 13, 880, 883, 0, 884, 885, 18, 886, 893, 0, 894, 894, 18, 895, 899, 0, 900, 901, 18, 902, 902, 0, 903, 903, 18, 904, 1013, 0, 1014, 1014, 18, 1015, 1154, 0, 1155, 1158, 13, 1159, 1159, 0, 1160, 1161, 13, 1162, 1417, 0, 1418, 1418, 18, 1419, 1424, 0, 1425, 1441, 13, 1442, 1442, 0, 1443, 1465, 13, 1466, 1466, 0, 1467, 1469, 13, 1470, 1470, 3, 1471, 1471, 13, 1472, 1472, 3, 1473, 1474, 13, 1475, 1475, 3, 1476, 1476, 13, 1477, 1487, 0, 1488, 1514, 3, 1515, 1519, 0, 1520, 1524, 3, 1525, 1535, 0, 1536, 1539, 4, 1540, 1547, 0, 1548, 1548, 12, 1549, 1549, 4, 1550, 1551, 18, 1552, 1557, 13, 1558, 1562, 0, 1563, 1563, 4, 1564, 1566, 0, 1567, 1567, 4, 1568, 1568, 0, 1569, 1594, 4, 1595, 1599, 0, 1600, 1610, 4, 1611, 1624, 13, 1625, 1631, 0, 1632, 1641, 11, 1642, 1642, 10, 1643, 1644, 11, 1645, 1647, 4, 1648, 1648, 13, 1649, 1749, 4, 1750, 1756, 13, 1757, 1757, 4, 1758, 1764, 13, 1765, 1766, 4, 1767, 1768, 13, 1769, 1769, 18, 1770, 1773, 13, 1774, 1775, 4, 1776, 1785, 8, 1786, 1805, 4, 1806, 1806, 0, 1807, 1807, 14, 1808, 1808, 4, 1809, 1809, 13, 1810, 1839, 4, 1840, 1866, 13, 1867, 1868, 0, 1869, 1871, 4, 1872, 1919, 0, 1920, 1957, 4, 1958, 1968, 13, 1969, 1969, 4, 1970, 2304, 0, 2305, 2306, 13, 2307, 2363, 0, 2364, 2364, 13, 2365, 2368, 0, 2369, 2376, 13, 2377, 2380, 0, 2381, 2381, 13, 2382, 2384, 0, 2385, 2388, 13, 2389, 2401, 0, 2402, 2403, 13, 2404, 2432, 0, 2433, 2433, 13, 2434, 2491, 0, 2492, 2492, 13, 2493, 2496, 0, 2497, 2500, 13, 2501, 2508, 0, 2509, 2509, 13, 2510, 2529, 0, 2530, 2531, 13, 2532, 2545, 0, 2546, 2547, 10, 2548, 2560, 0, 2561, 2562, 13, 2563, 2619, 0, 2620, 2620, 13, 2621, 2624, 0, 2625, 2626, 13, 2627, 2630, 0, 2631, 2632, 13, 2633, 2634, 0, 2635, 2637, 13, 2638, 2671, 0, 2672, 2673, 13, 2674, 2688, 0, 2689, 2690, 13, 2691, 2747, 0, 2748, 2748, 13, 2749, 2752, 0, 2753, 2757, 13, 2758, 2758, 0, 2759, 2760, 13, 2761, 2764, 0, 2765, 2765, 13, 2766, 2785, 0, 2786, 2787, 13, 2788, 2800, 0, 2801, 2801, 10, 2802, 2816, 0, 2817, 2817, 13, 2818, 2875, 0, 2876, 2876, 13, 2877, 2878, 0, 2879, 2879, 13, 2880, 2880, 0, 2881, 2883, 13, 2884, 2892, 0, 2893, 2893, 13, 2894, 2901, 0, 2902, 2902, 13, 2903, 2945, 0, 2946, 2946, 13, 2947, 3007, 0, 3008, 3008, 13, 3009, 3020, 0, 3021, 3021, 13, 3022, 3058, 0, 3059, 3064, 18, 3065, 3065, 10, 3066, 3066, 18, 3067, 3133, 0, 3134, 3136, 13, 3137, 3141, 0, 3142, 3144, 13, 3145, 3145, 0, 3146, 3149, 13, 3150, 3156, 0, 3157, 3158, 13, 3159, 3259, 0, 3260, 3260, 13, 3261, 3275, 0, 3276, 3277, 13, 3278, 3392, 0, 3393, 3395, 13, 3396, 3404, 0, 3405, 3405, 13, 3406, 3529, 0, 3530, 3530, 13, 3531, 3537, 0, 3538, 3540, 13, 3541, 3541, 0, 3542, 3542, 13, 3543, 3632, 0, 3633, 3633, 13, 3634, 3635, 0, 3636, 3642, 13, 3643, 3646, 0, 3647, 3647, 10, 3648, 3654, 0, 3655, 3662, 13, 3663, 3760, 0, 3761, 3761, 13, 3762, 3763, 0, 3764, 3769, 13, 3770, 3770, 0, 3771, 3772, 13, 3773, 3783, 0, 3784, 3789, 13, 3790, 3863, 0, 3864, 3865, 13, 3866, 3892, 0, 3893, 3893, 13, 3894, 3894, 0, 3895, 3895, 13, 3896, 3896, 0, 3897, 3897, 13, 3898, 3901, 18, 3902, 3952, 0, 3953, 3966, 13, 3967, 3967, 0, 3968, 3972, 13, 3973, 3973, 0, 3974, 3975, 13, 3976, 3983, 0, 3984, 3991, 13, 3992, 3992, 0, 3993, 4028, 13, 4029, 4037, 0, 4038, 4038, 13, 4039, 4140, 0, 4141, 4144, 13, 4145, 4145, 0, 4146, 4146, 13, 4147, 4149, 0, 4150, 4151, 13, 4152, 4152, 0, 4153, 4153, 13, 4154, 4183, 0, 4184, 4185, 13, 4186, 5759, 0, 5760, 5760, 17, 5761, 5786, 0, 5787, 5788, 18, 5789, 5905, 0, 5906, 5908, 13, 5909, 5937, 0, 5938, 5940, 13, 5941, 5969, 0, 5970, 5971, 13, 5972, 6001, 0, 6002, 6003, 13, 6004, 6070, 0, 6071, 6077, 13, 6078, 6085, 0, 6086, 6086, 13, 6087, 6088, 0, 6089, 6099, 13, 6100, 6106, 0, 6107, 6107, 10, 6108, 6108, 0, 6109, 6109, 13, 6110, 6127, 0, 6128, 6137, 18, 6138, 6143, 0, 6144, 6154, 18, 6155, 6157, 13, 6158, 6158, 17, 6159, 6312, 0, 6313, 6313, 13, 6314, 6431, 0, 6432, 6434, 13, 6435, 6438, 0, 6439, 6443, 13, 6444, 6449, 0, 6450, 6450, 13, 6451, 6456, 0, 6457, 6459, 13, 6460, 6463, 0, 6464, 6464, 18, 6465, 6467, 0, 6468, 6469, 18, 6470, 6623, 0, 6624, 6655, 18, 6656, 8124, 0, 8125, 8125, 18, 8126, 8126, 0, 8127, 8129, 18, 8130, 8140, 0, 8141, 8143, 18, 8144, 8156, 0, 8157, 8159, 18, 8160, 8172, 0, 8173, 8175, 18, 8176, 8188, 0, 8189, 8190, 18, 8191, 8191, 0, 8192, 8202, 17, 8203, 8205, 14, 8206, 8206, 0, 8207, 8207, 3, 8208, 8231, 18, 8232, 8232, 17, 8233, 8233, 15, 8234, 8234, 1, 8235, 8235, 5, 8236, 8236, 7, 8237, 8237, 2, 8238, 8238, 6, 8239, 8239, 17, 8240, 8244, 10, 8245, 8276, 18, 8277, 8278, 0, 8279, 8279, 18, 8280, 8286, 0, 8287, 8287, 17, 8288, 8291, 14, 8292, 8297, 0, 8298, 8303, 14, 8304, 8304, 8, 8305, 8307, 0, 8308, 8313, 8, 8314, 8315, 10, 8316, 8318, 18, 8319, 8319, 0, 8320, 8329, 8, 8330, 8331, 10, 8332, 8334, 18, 8335, 8351, 0, 8352, 8369, 10, 8370, 8399, 0, 8400, 8426, 13, 8427, 8447, 0, 8448, 8449, 18, 8450, 8450, 0, 8451, 8454, 18, 8455, 8455, 0, 8456, 8457, 18, 8458, 8467, 0, 8468, 8468, 18, 8469, 8469, 0, 8470, 8472, 18, 8473, 8477, 0, 8478, 8483, 18, 8484, 8484, 0, 8485, 8485, 18, 8486, 8486, 0, 8487, 8487, 18, 8488, 8488, 0, 8489, 8489, 18, 8490, 8493, 0, 8494, 8494, 10, 8495, 8497, 0, 8498, 8498, 18, 8499, 8505, 0, 8506, 8507, 18, 8508, 8511, 0, 8512, 8516, 18, 8517, 8521, 0, 8522, 8523, 18, 8524, 8530, 0, 8531, 8543, 18, 8544, 8591, 0, 8592, 8721, 18, 8722, 8723, 10, 8724, 9013, 18, 9014, 9082, 0, 9083, 9108, 18, 9109, 9109, 0, 9110, 9168, 18, 9169, 9215, 0, 9216, 9254, 18, 9255, 9279, 0, 9280, 9290, 18, 9291, 9311, 0, 9312, 9371, 8, 9372, 9449, 0, 9450, 9450, 8, 9451, 9751, 18, 9752, 9752, 0, 9753, 9853, 18, 9854, 9855, 0, 9856, 9873, 18, 9874, 9887, 0, 9888, 9889, 18, 9890, 9984, 0, 9985, 9988, 18, 9989, 9989, 0, 9990, 9993, 18, 9994, 9995, 0, 9996, 10023, 18, 10024, 10024, 0, 10025, 10059, 18, 10060, 10060, 0, 10061, 10061, 18, 10062, 10062, 0, 10063, 10066, 18, 10067, 10069, 0, 10070, 10070, 18, 10071, 10071, 0, 10072, 10078, 18, 10079, 10080, 0, 10081, 10132, 18, 10133, 10135, 0, 10136, 10159, 18, 10160, 10160, 0, 10161, 10174, 18, 10175, 10191, 0, 10192, 10219, 18, 10220, 10223, 0, 10224, 11021, 18, 11022, 11903, 0, 11904, 11929, 18, 11930, 11930, 0, 11931, 12019, 18, 12020, 12031, 0, 12032, 12245, 18, 12246, 12271, 0, 12272, 12283, 18, 12284, 12287, 0, 12288, 12288, 17, 12289, 12292, 18, 12293, 12295, 0, 12296, 12320, 18, 12321, 12329, 0, 12330, 12335, 13, 12336, 12336, 18, 12337, 12341, 0, 12342, 12343, 18, 12344, 12348, 0, 12349, 12351, 18, 12352, 12440, 0, 12441, 12442, 13, 12443, 12444, 18, 12445, 12447, 0, 12448, 12448, 18, 12449, 12538, 0, 12539, 12539, 18, 12540, 12828, 0, 12829, 12830, 18, 12831, 12879, 0, 12880, 12895, 18, 12896, 12923, 0, 12924, 12925, 18, 12926, 12976, 0, 12977, 12991, 18, 12992, 13003, 0, 13004, 13007, 18, 13008, 13174, 0, 13175, 13178, 18, 13179, 13277, 0, 13278, 13279, 18, 13280, 13310, 0, 13311, 13311, 18, 13312, 19903, 0, 19904, 19967, 18, 19968, -23409, 0, -23408, -23354, 18, -23353, -1252, 0, -1251, -1251, 3, -1250, -1250, 13, -1249, -1240, 3, -1239, -1239, 10, -1238, -1226, 3, -1225, -1225, 0, -1224, -1220, 3, -1219, -1219, 0, -1218, -1218, 3, -1217, -1217, 0, -1216, -1215, 3, -1214, -1214, 0, -1213, -1212, 3, -1211, -1211, 0, -1210, -1201, 3, -1200, -1103, 4, -1102, -1070, 0, -1069, -707, 4, -706, -705, 18, -704, -689, 0, -688, -625, 4, -624, -623, 0, -622, -569, 4, -568, -529, 0, -528, -516, 4, -515, -515, 18, -514, -513, 0, -512, -497, 13, -496, -481, 0, -480, -477, 13, -476, -465, 0, -464, -433, 18, -432, -432, 12, -431, -431, 18, -430, -430, 12, -429, -429, 0, -428, -428, 18, -427, -427, 12, -426, -418, 18, -417, -417, 10, -416, -415, 18, -414, -413, 10, -412, -410, 18, -409, -409, 0, -408, -408, 18, -407, -406, 10, -405, -405, 18, -404, -401, 0, -400, -396, 4, -395, -395, 0, -394, -260, 4, -259, -258, 0, -257, -257, 14, -256, -256, 0, -255, -254, 18, -253, -251, 10, -250, -246, 18, -245, -245, 10, -244, -244, 12, -243, -243, 10, -242, -242, 12, -241, -241, 9, -240, -231, 8, -230, -230, 12, -229, -224, 18, -223, -198, 0, -197, -192, 18, -191, -166, 0, -165, -155, 18, -154, -33, 0, -32, -31, 10, -30, -28, 18, -27, -26, 10, -25, -25, 0, -24, -18, 18, -17, -8, 0, -7, -5, 14, -4, -3, 18, -2, -1, 0} // fill-array
            baseTypes = r1
        L_0x0010:
            char[] r1 = baseTypes
            int r2 = r1.length
            if (r0 >= r2) goto L_0x002d
            char r2 = r1[r0]
            int r3 = r0 + 1
            char r3 = r1[r3]
            int r4 = r0 + 2
            char r1 = r1[r4]
            byte r1 = (byte) r1
        L_0x0020:
            if (r2 > r3) goto L_0x002a
            byte[] r4 = rtypes
            int r5 = r2 + 1
            r4[r2] = r1
            r2 = r5
            goto L_0x0020
        L_0x002a:
            int r0 = r0 + 3
            goto L_0x0010
        L_0x002d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0ooO0OO.C6691BsUTWEAMAI.<clinit>():void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:105:0x017b  */
    /* JADX WARNING: Removed duplicated region for block: B:106:0x0180  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public C6691BsUTWEAMAI(byte r21, char[] r22, int r23) {
        /*
            r20 = this;
            r0 = r20
            r1 = r21
            r2 = r23
            r3 = 2
            r4 = 4
            r5 = 1
            r20.<init>()
            r6 = -1
            r0.paragraphEmbeddingLevel = r6
            byte[] r7 = new byte[r2]
            r0.initialTypes = r7
            r7 = 0
            r8 = r7
        L_0x0015:
            if (r8 >= r2) goto L_0x0023
            byte[] r9 = r0.initialTypes
            byte[] r10 = rtypes
            char r11 = r22[r8]
            byte r10 = r10[r11]
            r9[r8] = r10
            int r8 = r8 + r5
            goto L_0x0015
        L_0x0023:
            if (r1 == r6) goto L_0x0036
            if (r1 == 0) goto L_0x0036
            if (r1 != r5) goto L_0x002a
            goto L_0x0036
        L_0x002a:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "illegal.paragraph.embedding.level.1"
            java.lang.String r1 = oOOO0O0O.o0ooO00.C6665HISPj7KHQ7.HISPj7KHQ7(r1, r3)
            r2.<init>(r1)
            throw r2
        L_0x0036:
            r0.paragraphEmbeddingLevel = r1
            byte[] r1 = r0.initialTypes
            int r2 = r1.length
            r0.textLength = r2
            java.lang.Object r1 = r1.clone()
            byte[] r1 = (byte[]) r1
            r0.resultTypes = r1
            byte r1 = r0.paragraphEmbeddingLevel
            r2 = 3
            if (r1 != r6) goto L_0x0069
            r1 = r7
        L_0x004b:
            int r8 = r0.textLength
            if (r1 >= r8) goto L_0x005c
            byte[] r8 = r0.resultTypes
            byte r8 = r8[r1]
            if (r8 == 0) goto L_0x005d
            if (r8 == r4) goto L_0x005d
            if (r8 != r2) goto L_0x005a
            goto L_0x005d
        L_0x005a:
            int r1 = r1 + r5
            goto L_0x004b
        L_0x005c:
            r8 = r6
        L_0x005d:
            if (r8 != r6) goto L_0x0062
            r0.paragraphEmbeddingLevel = r7
            goto L_0x0069
        L_0x0062:
            if (r8 != 0) goto L_0x0067
            r0.paragraphEmbeddingLevel = r7
            goto L_0x0069
        L_0x0067:
            r0.paragraphEmbeddingLevel = r5
        L_0x0069:
            int r1 = r0.textLength
            byte[] r8 = new byte[r1]
            r0.resultLevels = r8
            byte r8 = r0.paragraphEmbeddingLevel
            r9 = r7
        L_0x0072:
            if (r9 >= r1) goto L_0x007a
            byte[] r10 = r0.resultLevels
            r10[r9] = r8
            int r9 = r9 + r5
            goto L_0x0072
        L_0x007a:
            byte[] r1 = r0.resultTypes
            byte r8 = r0.paragraphEmbeddingLevel
            int r9 = r1.length
            byte[] r10 = new byte[r9]
            r11 = 62
            byte[] r12 = new byte[r11]
            r13 = r7
            r15 = r13
            r16 = r15
            r17 = r16
            r7 = r8
            r14 = r7
        L_0x008d:
            r2 = 7
            r11 = 6
            r6 = 5
            if (r13 >= r9) goto L_0x0103
            r10[r13] = r14
            byte r4 = r1[r13]
            if (r4 == r5) goto L_0x00cc
            if (r4 == r3) goto L_0x00cc
            if (r4 == r6) goto L_0x00cc
            if (r4 == r11) goto L_0x00cc
            if (r4 == r2) goto L_0x00b1
            r2 = 15
            if (r4 == r2) goto L_0x00a5
            goto L_0x00b5
        L_0x00a5:
            r10[r13] = r8
            r7 = r8
            r14 = r7
            r6 = 62
            r15 = 0
            r16 = 0
            r17 = 0
            goto L_0x00fe
        L_0x00b1:
            if (r15 <= 0) goto L_0x00b8
            r2 = -1
            int r15 = r15 + r2
        L_0x00b5:
            r6 = 62
            goto L_0x00fe
        L_0x00b8:
            r2 = -1
            if (r16 <= 0) goto L_0x00c2
            r4 = 61
            if (r7 == r4) goto L_0x00c2
            int r16 = r16 + -1
            goto L_0x00b5
        L_0x00c2:
            if (r17 <= 0) goto L_0x00b5
            int r17 = r17 + -1
            byte r14 = r12[r17]
            r2 = r14 & 127(0x7f, float:1.78E-43)
            byte r7 = (byte) r2
            goto L_0x00b5
        L_0x00cc:
            if (r15 != 0) goto L_0x00fb
            if (r4 == r6) goto L_0x00db
            if (r4 != r11) goto L_0x00d3
            goto L_0x00db
        L_0x00d3:
            int r2 = r7 + 2
            r2 = r2 & -2
        L_0x00d7:
            byte r2 = (byte) r2
            r6 = 62
            goto L_0x00df
        L_0x00db:
            int r2 = r7 + 1
            r2 = r2 | r5
            goto L_0x00d7
        L_0x00df:
            if (r2 >= r6) goto L_0x00f4
            r12[r17] = r14
            int r17 = r17 + 1
            if (r4 == r3) goto L_0x00ec
            if (r4 != r11) goto L_0x00ea
            goto L_0x00ec
        L_0x00ea:
            r14 = r2
            goto L_0x00f0
        L_0x00ec:
            r4 = r2 | 128(0x80, float:1.794E-43)
            byte r4 = (byte) r4
            r14 = r4
        L_0x00f0:
            r10[r13] = r14
            r7 = r2
            goto L_0x00fe
        L_0x00f4:
            r2 = 60
            if (r7 != r2) goto L_0x00fd
            int r16 = r16 + 1
            goto L_0x00fe
        L_0x00fb:
            r6 = 62
        L_0x00fd:
            int r15 = r15 + r5
        L_0x00fe:
            int r13 = r13 + r5
            r11 = r6
            r2 = 3
            r6 = -1
            goto L_0x008d
        L_0x0103:
            r0.embeddings = r10
            r1 = 0
        L_0x0106:
            int r4 = r0.textLength
            if (r1 >= r4) goto L_0x0126
            byte[] r4 = r0.embeddings
            byte r4 = r4[r1]
            r7 = r4 & 128(0x80, float:1.794E-43)
            if (r7 == 0) goto L_0x0120
            r4 = r4 & 127(0x7f, float:1.78E-43)
            byte r4 = (byte) r4
            byte[] r7 = r0.resultTypes
            r8 = r4 & 1
            if (r8 != 0) goto L_0x011d
            r8 = 0
            goto L_0x011e
        L_0x011d:
            r8 = 3
        L_0x011e:
            r7[r1] = r8
        L_0x0120:
            byte[] r7 = r0.resultLevels
            r7[r1] = r4
            int r1 = r1 + r5
            goto L_0x0106
        L_0x0126:
            r1 = 0
            r4 = 0
        L_0x0128:
            int r7 = r0.textLength
            r8 = 14
            if (r1 >= r7) goto L_0x0153
            byte[] r7 = r0.initialTypes
            byte r7 = r7[r1]
            if (r7 == r5) goto L_0x0151
            if (r7 == r6) goto L_0x0151
            if (r7 == r3) goto L_0x0151
            if (r7 == r11) goto L_0x0151
            if (r7 == r2) goto L_0x0151
            if (r7 == r8) goto L_0x0151
            byte[] r7 = r0.embeddings
            byte r8 = r7[r1]
            r7[r4] = r8
            byte[] r7 = r0.resultTypes
            byte r8 = r7[r1]
            r7[r4] = r8
            byte[] r7 = r0.resultLevels
            byte r8 = r7[r1]
            r7[r4] = r8
            int r4 = r4 + r5
        L_0x0151:
            int r1 = r1 + r5
            goto L_0x0128
        L_0x0153:
            r0.textLength = r4
            byte r1 = r0.paragraphEmbeddingLevel
            r4 = 0
        L_0x0158:
            int r7 = r0.textLength
            if (r4 >= r7) goto L_0x031e
            byte[] r7 = r0.resultLevels
            byte r7 = r7[r4]
            int r1 = java.lang.Math.max(r1, r7)
            r1 = r1 & r5
            if (r1 != 0) goto L_0x0169
            r1 = 0
            goto L_0x016a
        L_0x0169:
            r1 = 3
        L_0x016a:
            int r9 = r4 + 1
            r10 = r9
        L_0x016d:
            int r12 = r0.textLength
            if (r10 >= r12) goto L_0x0179
            byte[] r13 = r0.resultLevels
            byte r13 = r13[r10]
            if (r13 != r7) goto L_0x0179
            int r10 = r10 + r5
            goto L_0x016d
        L_0x0179:
            if (r10 >= r12) goto L_0x0180
            byte[] r12 = r0.resultLevels
            byte r12 = r12[r10]
            goto L_0x0182
        L_0x0180:
            byte r12 = r0.paragraphEmbeddingLevel
        L_0x0182:
            int r12 = java.lang.Math.max(r12, r7)
            r12 = r12 & r5
            if (r12 != 0) goto L_0x018b
            r12 = 0
            goto L_0x018c
        L_0x018b:
            r12 = 3
        L_0x018c:
            r14 = r1
            r13 = r4
        L_0x018e:
            if (r13 >= r10) goto L_0x01a1
            byte[] r15 = r0.resultTypes
            byte r8 = r15[r13]
            r2 = 13
            if (r8 != r2) goto L_0x019b
            r15[r13] = r14
            goto L_0x019c
        L_0x019b:
            r14 = r8
        L_0x019c:
            int r13 = r13 + r5
            r2 = 7
            r8 = 14
            goto L_0x018e
        L_0x01a1:
            r2 = r4
        L_0x01a2:
            r8 = 8
            r13 = 11
            if (r2 >= r10) goto L_0x01cd
            byte[] r14 = r0.resultTypes
            byte r14 = r14[r2]
            if (r14 != r8) goto L_0x01ca
            int r8 = r2 + -1
        L_0x01b0:
            if (r8 < r4) goto L_0x01ca
            byte[] r14 = r0.resultTypes
            byte r15 = r14[r8]
            if (r15 == 0) goto L_0x01c5
            r11 = 3
            if (r15 == r11) goto L_0x01c5
            r11 = 4
            if (r15 != r11) goto L_0x01bf
            goto L_0x01c6
        L_0x01bf:
            r18 = -1
            int r8 = r8 + -1
            r11 = 6
            goto L_0x01b0
        L_0x01c5:
            r11 = 4
        L_0x01c6:
            if (r15 != r11) goto L_0x01ca
            r14[r2] = r13
        L_0x01ca:
            int r2 = r2 + r5
            r11 = 6
            goto L_0x01a2
        L_0x01cd:
            r2 = r4
        L_0x01ce:
            if (r2 >= r10) goto L_0x01dc
            byte[] r11 = r0.resultTypes
            byte r14 = r11[r2]
            r15 = 4
            if (r14 != r15) goto L_0x01da
            r14 = 3
            r11[r2] = r14
        L_0x01da:
            int r2 = r2 + r5
            goto L_0x01ce
        L_0x01dc:
            int r2 = r10 + -1
            r11 = 9
            r14 = 12
            if (r9 >= r2) goto L_0x0206
            byte[] r2 = r0.resultTypes
            byte r15 = r2[r9]
            if (r15 == r11) goto L_0x01ec
            if (r15 != r14) goto L_0x0203
        L_0x01ec:
            int r11 = r9 + -1
            byte r11 = r2[r11]
            int r19 = r9 + 1
            byte r6 = r2[r19]
            if (r11 != r8) goto L_0x01fb
            if (r6 != r8) goto L_0x01fb
            r2[r9] = r8
            goto L_0x0203
        L_0x01fb:
            if (r15 != r14) goto L_0x0203
            if (r11 != r13) goto L_0x0203
            if (r6 != r13) goto L_0x0203
            r2[r9] = r13
        L_0x0203:
            int r9 = r9 + r5
            r6 = 5
            goto L_0x01dc
        L_0x0206:
            r2 = r4
        L_0x0207:
            r6 = 10
            if (r2 >= r10) goto L_0x023b
            byte[] r9 = r0.resultTypes
            byte r9 = r9[r2]
            if (r9 != r6) goto L_0x0239
            byte[] r9 = new byte[r5]
            r15 = 0
            r9[r15] = r6
            int r6 = r0.HISPj7KHQ7(r2, r10, r9)
            if (r2 != r4) goto L_0x021e
            r9 = r1
            goto L_0x0224
        L_0x021e:
            byte[] r9 = r0.resultTypes
            int r15 = r2 + -1
            byte r9 = r9[r15]
        L_0x0224:
            if (r9 == r8) goto L_0x022e
            if (r6 != r10) goto L_0x022a
            r9 = r12
            goto L_0x022e
        L_0x022a:
            byte[] r9 = r0.resultTypes
            byte r9 = r9[r6]
        L_0x022e:
            if (r9 != r8) goto L_0x0238
        L_0x0230:
            if (r2 >= r6) goto L_0x0238
            byte[] r9 = r0.resultTypes
            r9[r2] = r8
            int r2 = r2 + r5
            goto L_0x0230
        L_0x0238:
            r2 = r6
        L_0x0239:
            int r2 = r2 + r5
            goto L_0x0207
        L_0x023b:
            r2 = r4
        L_0x023c:
            r9 = 18
            if (r2 >= r10) goto L_0x024f
            byte[] r15 = r0.resultTypes
            byte r3 = r15[r2]
            if (r3 == r11) goto L_0x024a
            if (r3 == r6) goto L_0x024a
            if (r3 != r14) goto L_0x024c
        L_0x024a:
            r15[r2] = r9
        L_0x024c:
            int r2 = r2 + r5
            r3 = 2
            goto L_0x023c
        L_0x024f:
            r2 = r4
        L_0x0250:
            if (r2 >= r10) goto L_0x0273
            byte[] r3 = r0.resultTypes
            byte r3 = r3[r2]
            if (r3 != r8) goto L_0x0271
            int r3 = r2 + -1
        L_0x025a:
            if (r3 < r4) goto L_0x0269
            byte[] r6 = r0.resultTypes
            byte r6 = r6[r3]
            if (r6 == 0) goto L_0x026a
            r11 = 3
            if (r6 != r11) goto L_0x0266
            goto L_0x026a
        L_0x0266:
            r11 = -1
            int r3 = r3 + r11
            goto L_0x025a
        L_0x0269:
            r6 = r1
        L_0x026a:
            if (r6 != 0) goto L_0x0271
            byte[] r3 = r0.resultTypes
            r6 = 0
            r3[r2] = r6
        L_0x0271:
            int r2 = r2 + r5
            goto L_0x0250
        L_0x0273:
            r2 = r4
        L_0x0274:
            if (r2 >= r10) goto L_0x02d8
            byte[] r3 = r0.resultTypes
            byte r3 = r3[r2]
            r6 = 16
            r11 = 17
            if (r3 == r11) goto L_0x028a
            if (r3 == r9) goto L_0x028a
            r11 = 15
            if (r3 == r11) goto L_0x0288
            if (r3 != r6) goto L_0x02d6
        L_0x0288:
            r3 = 4
            goto L_0x028d
        L_0x028a:
            r11 = 15
            goto L_0x0288
        L_0x028d:
            byte[] r6 = new byte[r3]
            r6 = {15, 16, 17, 18} // fill-array
            int r6 = r0.HISPj7KHQ7(r2, r10, r6)
            if (r2 != r4) goto L_0x029a
            r14 = r1
            goto L_0x02ad
        L_0x029a:
            byte[] r14 = r0.resultTypes
            int r15 = r2 + -1
            byte r14 = r14[r15]
            if (r14 == 0) goto L_0x02ad
            r15 = 3
            if (r14 != r15) goto L_0x02a6
            goto L_0x02ad
        L_0x02a6:
            if (r14 != r13) goto L_0x02aa
        L_0x02a8:
            r14 = 3
            goto L_0x02ad
        L_0x02aa:
            if (r14 != r8) goto L_0x02ad
            goto L_0x02a8
        L_0x02ad:
            if (r6 != r10) goto L_0x02b1
            r15 = r12
            goto L_0x02c2
        L_0x02b1:
            byte[] r15 = r0.resultTypes
            byte r15 = r15[r6]
            if (r15 == 0) goto L_0x02c2
            r3 = 3
            if (r15 != r3) goto L_0x02bb
            goto L_0x02c2
        L_0x02bb:
            if (r15 != r13) goto L_0x02bf
        L_0x02bd:
            r15 = 3
            goto L_0x02c2
        L_0x02bf:
            if (r15 != r8) goto L_0x02c2
            goto L_0x02bd
        L_0x02c2:
            if (r14 != r15) goto L_0x02c5
            goto L_0x02cd
        L_0x02c5:
            r3 = r7 & 1
            if (r3 != 0) goto L_0x02cb
            r3 = 0
            goto L_0x02cc
        L_0x02cb:
            r3 = 3
        L_0x02cc:
            r14 = r3
        L_0x02cd:
            if (r2 >= r6) goto L_0x02d5
            byte[] r3 = r0.resultTypes
            r3[r2] = r14
            int r2 = r2 + r5
            goto L_0x02cd
        L_0x02d5:
            r2 = r6
        L_0x02d6:
            int r2 = r2 + r5
            goto L_0x0274
        L_0x02d8:
            r11 = 15
            r1 = r7 & 1
            if (r1 != 0) goto L_0x0300
        L_0x02de:
            if (r4 >= r10) goto L_0x02fe
            byte[] r1 = r0.resultTypes
            byte r1 = r1[r4]
            if (r1 != 0) goto L_0x02e7
            goto L_0x02fc
        L_0x02e7:
            r2 = 3
            if (r1 != r2) goto L_0x02f3
            byte[] r1 = r0.resultLevels
            byte r2 = r1[r4]
            int r2 = r2 + r5
            byte r2 = (byte) r2
            r1[r4] = r2
            goto L_0x02fc
        L_0x02f3:
            byte[] r1 = r0.resultLevels
            byte r2 = r1[r4]
            r3 = 2
            int r2 = r2 + r3
            byte r2 = (byte) r2
            r1[r4] = r2
        L_0x02fc:
            int r4 = r4 + r5
            goto L_0x02de
        L_0x02fe:
            r2 = 3
            goto L_0x0314
        L_0x0300:
            if (r4 >= r10) goto L_0x02fe
            byte[] r1 = r0.resultTypes
            byte r1 = r1[r4]
            r2 = 3
            if (r1 != r2) goto L_0x030a
            goto L_0x0312
        L_0x030a:
            byte[] r1 = r0.resultLevels
            byte r3 = r1[r4]
            int r3 = r3 + r5
            byte r3 = (byte) r3
            r1[r4] = r3
        L_0x0312:
            int r4 = r4 + r5
            goto L_0x0300
        L_0x0314:
            r1 = r7
            r4 = r10
            r2 = 7
            r3 = 2
            r6 = 5
            r8 = 14
            r11 = 6
            goto L_0x0158
        L_0x031e:
            byte[] r1 = r0.initialTypes
            int r1 = r1.length
            r2 = -1
        L_0x0322:
            int r1 = r1 + r2
            if (r1 < 0) goto L_0x0369
            byte[] r3 = r0.initialTypes
            byte r3 = r3[r1]
            r4 = 5
            r6 = 2
            if (r3 == r5) goto L_0x0357
            if (r3 == r4) goto L_0x0357
            r8 = 6
            if (r3 == r6) goto L_0x0355
            r9 = 7
            if (r3 == r8) goto L_0x0352
            r10 = 14
            if (r3 == r9) goto L_0x0359
            if (r3 != r10) goto L_0x033c
            goto L_0x0359
        L_0x033c:
            int r7 = r7 + r2
            byte[] r2 = r0.embeddings
            byte r3 = r2[r7]
            r2[r1] = r3
            byte[] r2 = r0.resultTypes
            byte r3 = r2[r7]
            r2[r1] = r3
            byte[] r2 = r0.resultLevels
            byte r3 = r2[r7]
            r2[r1] = r3
            r3 = -1
            r11 = 0
            goto L_0x0367
        L_0x0352:
            r10 = 14
            goto L_0x0359
        L_0x0355:
            r9 = 7
            goto L_0x0352
        L_0x0357:
            r8 = 6
            goto L_0x0355
        L_0x0359:
            byte[] r2 = r0.embeddings
            r11 = 0
            r2[r1] = r11
            byte[] r2 = r0.resultTypes
            r2[r1] = r3
            byte[] r2 = r0.resultLevels
            r3 = -1
            r2[r1] = r3
        L_0x0367:
            r2 = r3
            goto L_0x0322
        L_0x0369:
            r3 = r2
            r11 = 0
            byte[] r1 = r0.resultLevels
            byte r2 = r1[r11]
            if (r2 != r3) goto L_0x0375
            byte r2 = r0.paragraphEmbeddingLevel
            r1[r11] = r2
        L_0x0375:
            r1 = r5
        L_0x0376:
            byte[] r2 = r0.initialTypes
            int r4 = r2.length
            if (r1 >= r4) goto L_0x0389
            byte[] r2 = r0.resultLevels
            byte r4 = r2[r1]
            if (r4 != r3) goto L_0x0387
            int r4 = r1 + -1
            byte r4 = r2[r4]
            r2[r1] = r4
        L_0x0387:
            int r1 = r1 + r5
            goto L_0x0376
        L_0x0389:
            int r1 = r2.length
            r0.textLength = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0ooO0OO.C6691BsUTWEAMAI.<init>(byte, char[], int):void");
    }

    public static boolean DxDJysLV5r(byte b2) {
        return b2 == 1 || b2 == 2 || b2 == 5 || b2 == 6 || b2 == 7 || b2 == 14 || b2 == 17;
    }

    public static final byte Wja3o2vx62(char c) {
        return rtypes[c];
    }

    public final int HISPj7KHQ7(int i, int i2, byte[] bArr) {
        int i3 = i - 1;
        while (true) {
            i3++;
            if (i3 >= i2) {
                return i2;
            }
            byte b2 = this.resultTypes[i3];
            int i4 = 0;
            while (true) {
                if (i4 >= bArr.length) {
                    return i3;
                }
                if (b2 != bArr[i4]) {
                    i4++;
                }
            }
        }
    }

    public final byte[] eyd3OXAZgV() {
        int i = this.textLength;
        int[] iArr = {i};
        int i2 = 0;
        int i3 = 0;
        while (i2 < 1) {
            int i4 = iArr[i2];
            if (i4 > i3) {
                i2++;
                i3 = i4;
            } else {
                throw new IllegalArgumentException(C6665HISPj7KHQ7.Wja3o2vx62("bad.linebreak.1.at.index.2", String.valueOf(i4), String.valueOf(i2)));
            }
        }
        if (i3 == i) {
            byte[] bArr = (byte[]) this.resultLevels.clone();
            for (int i5 = 0; i5 < bArr.length; i5++) {
                byte b2 = this.initialTypes[i5];
                if (b2 == 15 || b2 == 16) {
                    bArr[i5] = this.paragraphEmbeddingLevel;
                    int i6 = i5 - 1;
                    while (i6 >= 0 && DxDJysLV5r(this.initialTypes[i6])) {
                        bArr[i6] = this.paragraphEmbeddingLevel;
                        i6--;
                    }
                }
            }
            int i7 = iArr[0] - 1;
            while (i7 >= 0 && DxDJysLV5r(this.initialTypes[i7])) {
                bArr[i7] = this.paragraphEmbeddingLevel;
                i7--;
            }
            return bArr;
        }
        throw new IllegalArgumentException(C6665HISPj7KHQ7.HISPj7KHQ7(i, "last.linebreak.must.be.at.1"));
    }
}
