package oOOO0O0O.o0ooOoo;

import java.util.HashMap;
import oOOO0O0O.o0ooO0OO.C6691BsUTWEAMAI;

/* renamed from: oOOO0O0O.o0ooOoo.Wja3o2vx62  reason: case insensitive filesystem */
public abstract class C6804Wja3o2vx62 {
    private static final char ALEF = 'ا';
    private static final char ALEFHAMZA = 'أ';
    private static final char ALEFHAMZABELOW = 'إ';
    private static final char ALEFMADDA = 'آ';
    private static final char ALEFMAKSURA = 'ى';
    private static final char DAMMA = 'ُ';
    private static final int DIGITS_RESERVED = 160;
    private static final char FARSIYEH = 'ی';
    private static final char FATHA = 'َ';
    private static final char HAMZA = 'ء';
    private static final char HAMZAABOVE = 'ٔ';
    private static final char HAMZABELOW = 'ٕ';
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private static final char KASRA = 'ِ';
    private static final char LAM = 'ل';
    private static final char LAM_ALEF = 'ﻻ';
    private static final char LAM_ALEFHAMZA = 'ﻷ';
    private static final char LAM_ALEFHAMZABELOW = 'ﻹ';
    private static final char LAM_ALEFMADDA = 'ﻵ';
    private static final char MADDA = 'ٓ';
    private static final char SHADDA = 'ّ';
    private static final char TATWEEL = 'ـ';
    private static final char WAW = 'و';
    private static final char WAWHAMZA = 'ؤ';
    private static final char YEH = 'ي';
    private static final char YEHHAMZA = 'ئ';
    private static final char ZWJ = '‍';
    private static final char[][] chartable;
    private static final HashMap<Character, char[]> maptable = new HashMap<>();
    private static final HashMap<Character, Character> reverseLigatureMapTable = new HashMap<>();

    static {
        char c;
        int i;
        char[] cArr = new char[2];
        char[] cArr2 = cArr;
        // fill-array-data instruction
        cArr[0] = 1569;
        cArr[1] = -384;
        char[] cArr3 = new char[3];
        char[] cArr4 = cArr3;
        // fill-array-data instruction
        cArr3[0] = 1570;
        cArr3[1] = -383;
        cArr3[2] = -382;
        char[] cArr5 = new char[3];
        char[] cArr6 = cArr5;
        // fill-array-data instruction
        cArr5[0] = 1571;
        cArr5[1] = -381;
        cArr5[2] = -380;
        char[] cArr7 = new char[3];
        char[] cArr8 = cArr7;
        // fill-array-data instruction
        cArr7[0] = 1572;
        cArr7[1] = -379;
        cArr7[2] = -378;
        char[] cArr9 = new char[3];
        char[] cArr10 = cArr9;
        // fill-array-data instruction
        cArr9[0] = 1573;
        cArr9[1] = -377;
        cArr9[2] = -376;
        char[] cArr11 = new char[5];
        char[] cArr12 = cArr11;
        // fill-array-data instruction
        cArr11[0] = 1574;
        cArr11[1] = -375;
        cArr11[2] = -374;
        cArr11[3] = -373;
        cArr11[4] = -372;
        char[] cArr13 = new char[3];
        char[] cArr14 = cArr13;
        // fill-array-data instruction
        cArr13[0] = 1575;
        cArr13[1] = -371;
        cArr13[2] = -370;
        char[] cArr15 = new char[5];
        char[] cArr16 = cArr15;
        // fill-array-data instruction
        cArr15[0] = 1576;
        cArr15[1] = -369;
        cArr15[2] = -368;
        cArr15[3] = -367;
        cArr15[4] = -366;
        char[] cArr17 = new char[3];
        char[] cArr18 = cArr17;
        // fill-array-data instruction
        cArr17[0] = 1577;
        cArr17[1] = -365;
        cArr17[2] = -364;
        char[] cArr19 = new char[5];
        char[] cArr20 = cArr19;
        // fill-array-data instruction
        cArr19[0] = 1578;
        cArr19[1] = -363;
        cArr19[2] = -362;
        cArr19[3] = -361;
        cArr19[4] = -360;
        char[] cArr21 = new char[5];
        char[] cArr22 = cArr21;
        // fill-array-data instruction
        cArr21[0] = 1579;
        cArr21[1] = -359;
        cArr21[2] = -358;
        cArr21[3] = -357;
        cArr21[4] = -356;
        char[] cArr23 = new char[5];
        // fill-array-data instruction
        cArr23[0] = 1580;
        cArr23[1] = -355;
        cArr23[2] = -354;
        cArr23[3] = -353;
        cArr23[4] = -352;
        char[] cArr24 = new char[5];
        char[] cArr25 = cArr24;
        // fill-array-data instruction
        cArr24[0] = 1581;
        cArr24[1] = -351;
        cArr24[2] = -350;
        cArr24[3] = -349;
        cArr24[4] = -348;
        char[] cArr26 = new char[5];
        // fill-array-data instruction
        cArr26[0] = 1582;
        cArr26[1] = -347;
        cArr26[2] = -346;
        cArr26[3] = -345;
        cArr26[4] = -344;
        char[] cArr27 = new char[3];
        char[] cArr28 = cArr27;
        // fill-array-data instruction
        cArr27[0] = 1583;
        cArr27[1] = -343;
        cArr27[2] = -342;
        char[] cArr29 = new char[3];
        char[] cArr30 = cArr29;
        // fill-array-data instruction
        cArr29[0] = 1584;
        cArr29[1] = -341;
        cArr29[2] = -340;
        char[] cArr31 = new char[3];
        char[] cArr32 = cArr31;
        // fill-array-data instruction
        cArr31[0] = 1585;
        cArr31[1] = -339;
        cArr31[2] = -338;
        char[] cArr33 = new char[3];
        // fill-array-data instruction
        cArr33[0] = 1586;
        cArr33[1] = -337;
        cArr33[2] = -336;
        char[] cArr34 = new char[5];
        char[] cArr35 = cArr34;
        // fill-array-data instruction
        cArr34[0] = 1587;
        cArr34[1] = -335;
        cArr34[2] = -334;
        cArr34[3] = -333;
        cArr34[4] = -332;
        char[] cArr36 = new char[5];
        char[] cArr37 = cArr36;
        // fill-array-data instruction
        cArr36[0] = 1588;
        cArr36[1] = -331;
        cArr36[2] = -330;
        cArr36[3] = -329;
        cArr36[4] = -328;
        char[] cArr38 = new char[5];
        char[] cArr39 = cArr38;
        // fill-array-data instruction
        cArr38[0] = 1589;
        cArr38[1] = -327;
        cArr38[2] = -326;
        cArr38[3] = -325;
        cArr38[4] = -324;
        char[] cArr40 = new char[5];
        char[] cArr41 = cArr40;
        // fill-array-data instruction
        cArr40[0] = 1590;
        cArr40[1] = -323;
        cArr40[2] = -322;
        cArr40[3] = -321;
        cArr40[4] = -320;
        char[] cArr42 = new char[5];
        char[] cArr43 = cArr42;
        // fill-array-data instruction
        cArr42[0] = 1591;
        cArr42[1] = -319;
        cArr42[2] = -318;
        cArr42[3] = -317;
        cArr42[4] = -316;
        char[] cArr44 = new char[5];
        char[] cArr45 = cArr44;
        // fill-array-data instruction
        cArr44[0] = 1592;
        cArr44[1] = -315;
        cArr44[2] = -314;
        cArr44[3] = -313;
        cArr44[4] = -312;
        char[] cArr46 = new char[5];
        char[] cArr47 = cArr46;
        // fill-array-data instruction
        cArr46[0] = 1593;
        cArr46[1] = -311;
        cArr46[2] = -310;
        cArr46[3] = -309;
        cArr46[4] = -308;
        char[] cArr48 = new char[5];
        char[] cArr49 = cArr48;
        // fill-array-data instruction
        cArr48[0] = 1594;
        cArr48[1] = -307;
        cArr48[2] = -306;
        cArr48[3] = -305;
        cArr48[4] = -304;
        char[] cArr50 = new char[5];
        char[] cArr51 = cArr50;
        // fill-array-data instruction
        cArr50[0] = 1600;
        cArr50[1] = 1600;
        cArr50[2] = 1600;
        cArr50[3] = 1600;
        cArr50[4] = 1600;
        char[] cArr52 = new char[5];
        char[] cArr53 = cArr52;
        // fill-array-data instruction
        cArr52[0] = 1601;
        cArr52[1] = -303;
        cArr52[2] = -302;
        cArr52[3] = -301;
        cArr52[4] = -300;
        char[] cArr54 = new char[5];
        char[] cArr55 = cArr54;
        // fill-array-data instruction
        cArr54[0] = 1602;
        cArr54[1] = -299;
        cArr54[2] = -298;
        cArr54[3] = -297;
        cArr54[4] = -296;
        char[] cArr56 = new char[5];
        char[] cArr57 = cArr56;
        // fill-array-data instruction
        cArr56[0] = 1603;
        cArr56[1] = -295;
        cArr56[2] = -294;
        cArr56[3] = -293;
        cArr56[4] = -292;
        char[] cArr58 = new char[5];
        char[] cArr59 = cArr58;
        // fill-array-data instruction
        cArr58[0] = 1604;
        cArr58[1] = -291;
        cArr58[2] = -290;
        cArr58[3] = -289;
        cArr58[4] = -288;
        char[] cArr60 = new char[5];
        char[] cArr61 = cArr60;
        // fill-array-data instruction
        cArr60[0] = 1605;
        cArr60[1] = -287;
        cArr60[2] = -286;
        cArr60[3] = -285;
        cArr60[4] = -284;
        char[] cArr62 = new char[5];
        char[] cArr63 = cArr62;
        // fill-array-data instruction
        cArr62[0] = 1606;
        cArr62[1] = -283;
        cArr62[2] = -282;
        cArr62[3] = -281;
        cArr62[4] = -280;
        char[] cArr64 = new char[5];
        // fill-array-data instruction
        cArr64[0] = 1607;
        cArr64[1] = -279;
        cArr64[2] = -278;
        cArr64[3] = -277;
        cArr64[4] = -276;
        char[] cArr65 = new char[3];
        // fill-array-data instruction
        cArr65[0] = 1608;
        cArr65[1] = -275;
        cArr65[2] = -274;
        char[] cArr66 = new char[5];
        char[] cArr67 = cArr66;
        // fill-array-data instruction
        cArr66[0] = 1609;
        cArr66[1] = -273;
        cArr66[2] = -272;
        cArr66[3] = -1048;
        cArr66[4] = -1047;
        char[] cArr68 = new char[5];
        // fill-array-data instruction
        cArr68[0] = 1610;
        cArr68[1] = -271;
        cArr68[2] = -270;
        cArr68[3] = -269;
        cArr68[4] = -268;
        char[] cArr69 = new char[3];
        // fill-array-data instruction
        cArr69[0] = 1649;
        cArr69[1] = -1200;
        cArr69[2] = -1199;
        char[] cArr70 = new char[5];
        char[] cArr71 = cArr70;
        // fill-array-data instruction
        cArr70[0] = 1657;
        cArr70[1] = -1178;
        cArr70[2] = -1177;
        cArr70[3] = -1176;
        cArr70[4] = -1175;
        char[] cArr72 = new char[5];
        char[] cArr73 = cArr72;
        // fill-array-data instruction
        cArr72[0] = 1658;
        cArr72[1] = -1186;
        cArr72[2] = -1185;
        cArr72[3] = -1184;
        cArr72[4] = -1183;
        char[] cArr74 = new char[5];
        char[] cArr75 = cArr74;
        // fill-array-data instruction
        cArr74[0] = 1659;
        cArr74[1] = -1198;
        cArr74[2] = -1197;
        cArr74[3] = -1196;
        cArr74[4] = -1195;
        char[] cArr76 = new char[5];
        char[] cArr77 = cArr76;
        // fill-array-data instruction
        cArr76[0] = 1662;
        cArr76[1] = -1194;
        cArr76[2] = -1193;
        cArr76[3] = -1192;
        cArr76[4] = -1191;
        char[] cArr78 = new char[5];
        char[] cArr79 = cArr78;
        // fill-array-data instruction
        cArr78[0] = 1663;
        cArr78[1] = -1182;
        cArr78[2] = -1181;
        cArr78[3] = -1180;
        cArr78[4] = -1179;
        char[] cArr80 = new char[5];
        char[] cArr81 = cArr80;
        // fill-array-data instruction
        cArr80[0] = 1664;
        cArr80[1] = -1190;
        cArr80[2] = -1189;
        cArr80[3] = -1188;
        cArr80[4] = -1187;
        char[] cArr82 = new char[5];
        char[] cArr83 = cArr82;
        // fill-array-data instruction
        cArr82[0] = 1667;
        cArr82[1] = -1162;
        cArr82[2] = -1161;
        cArr82[3] = -1160;
        cArr82[4] = -1159;
        char[] cArr84 = new char[5];
        char[] cArr85 = cArr84;
        // fill-array-data instruction
        cArr84[0] = 1668;
        cArr84[1] = -1166;
        cArr84[2] = -1165;
        cArr84[3] = -1164;
        cArr84[4] = -1163;
        char[] cArr86 = new char[5];
        char[] cArr87 = cArr86;
        // fill-array-data instruction
        cArr86[0] = 1670;
        cArr86[1] = -1158;
        cArr86[2] = -1157;
        cArr86[3] = -1156;
        cArr86[4] = -1155;
        char[] cArr88 = new char[5];
        char[] cArr89 = cArr88;
        // fill-array-data instruction
        cArr88[0] = 1671;
        cArr88[1] = -1154;
        cArr88[2] = -1153;
        cArr88[3] = -1152;
        cArr88[4] = -1151;
        char[] cArr90 = new char[3];
        char[] cArr91 = cArr90;
        // fill-array-data instruction
        cArr90[0] = 1672;
        cArr90[1] = -1144;
        cArr90[2] = -1143;
        char[] cArr92 = new char[3];
        char[] cArr93 = cArr92;
        // fill-array-data instruction
        cArr92[0] = 1676;
        cArr92[1] = -1148;
        cArr92[2] = -1147;
        char[] cArr94 = new char[3];
        char[] cArr95 = cArr94;
        // fill-array-data instruction
        cArr94[0] = 1677;
        cArr94[1] = -1150;
        cArr94[2] = -1149;
        char[] cArr96 = new char[3];
        char[] cArr97 = cArr96;
        // fill-array-data instruction
        cArr96[0] = 1678;
        cArr96[1] = -1146;
        cArr96[2] = -1145;
        char[] cArr98 = new char[3];
        char[] cArr99 = cArr98;
        // fill-array-data instruction
        cArr98[0] = 1681;
        cArr98[1] = -1140;
        cArr98[2] = -1139;
        char[] cArr100 = new char[3];
        char[] cArr101 = cArr100;
        // fill-array-data instruction
        cArr100[0] = 1688;
        cArr100[1] = -1142;
        cArr100[2] = -1141;
        char[] cArr102 = new char[5];
        char[] cArr103 = cArr102;
        // fill-array-data instruction
        cArr102[0] = 1700;
        cArr102[1] = -1174;
        cArr102[2] = -1173;
        cArr102[3] = -1172;
        cArr102[4] = -1171;
        char[] cArr104 = new char[5];
        char[] cArr105 = cArr104;
        // fill-array-data instruction
        cArr104[0] = 1702;
        cArr104[1] = -1170;
        cArr104[2] = -1169;
        cArr104[3] = -1168;
        cArr104[4] = -1167;
        char[] cArr106 = new char[5];
        char[] cArr107 = cArr106;
        // fill-array-data instruction
        cArr106[0] = 1705;
        cArr106[1] = -1138;
        cArr106[2] = -1137;
        cArr106[3] = -1136;
        cArr106[4] = -1135;
        char[] cArr108 = new char[5];
        char[] cArr109 = cArr108;
        // fill-array-data instruction
        cArr108[0] = 1709;
        cArr108[1] = -1069;
        cArr108[2] = -1068;
        cArr108[3] = -1067;
        cArr108[4] = -1066;
        char[] cArr110 = new char[5];
        char[] cArr111 = cArr110;
        // fill-array-data instruction
        cArr110[0] = 1711;
        cArr110[1] = -1134;
        cArr110[2] = -1133;
        cArr110[3] = -1132;
        cArr110[4] = -1131;
        char[] cArr112 = new char[5];
        char[] cArr113 = cArr112;
        // fill-array-data instruction
        cArr112[0] = 1713;
        cArr112[1] = -1126;
        cArr112[2] = -1125;
        cArr112[3] = -1124;
        cArr112[4] = -1123;
        char[] cArr114 = new char[5];
        // fill-array-data instruction
        cArr114[0] = 1715;
        cArr114[1] = -1130;
        cArr114[2] = -1129;
        cArr114[3] = -1128;
        cArr114[4] = -1127;
        char[] cArr115 = new char[3];
        // fill-array-data instruction
        cArr115[0] = 1722;
        cArr115[1] = -1122;
        cArr115[2] = -1121;
        char[] cArr116 = new char[5];
        char[] cArr117 = cArr116;
        // fill-array-data instruction
        cArr116[0] = 1723;
        cArr116[1] = -1120;
        cArr116[2] = -1119;
        cArr116[3] = -1118;
        cArr116[4] = -1117;
        char[] cArr118 = new char[5];
        // fill-array-data instruction
        cArr118[0] = 1726;
        cArr118[1] = -1110;
        cArr118[2] = -1109;
        cArr118[3] = -1108;
        cArr118[4] = -1107;
        char[] cArr119 = new char[3];
        // fill-array-data instruction
        cArr119[0] = 1728;
        cArr119[1] = -1116;
        cArr119[2] = -1115;
        char[] cArr120 = new char[5];
        char[] cArr121 = cArr120;
        // fill-array-data instruction
        cArr120[0] = 1729;
        cArr120[1] = -1114;
        cArr120[2] = -1113;
        cArr120[3] = -1112;
        cArr120[4] = -1111;
        char[] cArr122 = new char[3];
        char[] cArr123 = cArr122;
        // fill-array-data instruction
        cArr122[0] = 1733;
        cArr122[1] = -1056;
        cArr122[2] = -1055;
        char[] cArr124 = new char[3];
        char[] cArr125 = cArr124;
        // fill-array-data instruction
        cArr124[0] = 1734;
        cArr124[1] = -1063;
        cArr124[2] = -1062;
        char[] cArr126 = new char[3];
        char[] cArr127 = cArr126;
        // fill-array-data instruction
        cArr126[0] = 1735;
        cArr126[1] = -1065;
        cArr126[2] = -1064;
        char[] cArr128 = new char[3];
        char[] cArr129 = cArr128;
        // fill-array-data instruction
        cArr128[0] = 1736;
        cArr128[1] = -1061;
        cArr128[2] = -1060;
        char[] cArr130 = new char[3];
        char[] cArr131 = cArr130;
        // fill-array-data instruction
        cArr130[0] = 1737;
        cArr130[1] = -1054;
        cArr130[2] = -1053;
        char[] cArr132 = new char[3];
        // fill-array-data instruction
        cArr132[0] = 1739;
        cArr132[1] = -1058;
        cArr132[2] = -1057;
        char[] cArr133 = new char[5];
        char[] cArr134 = cArr133;
        // fill-array-data instruction
        cArr133[0] = 1740;
        cArr133[1] = -1028;
        cArr133[2] = -1027;
        cArr133[3] = -1026;
        cArr133[4] = -1025;
        char[] cArr135 = new char[5];
        // fill-array-data instruction
        cArr135[0] = 1744;
        cArr135[1] = -1052;
        cArr135[2] = -1051;
        cArr135[3] = -1050;
        cArr135[4] = -1049;
        char[] cArr136 = new char[3];
        char[] cArr137 = cArr136;
        // fill-array-data instruction
        cArr136[0] = 1746;
        cArr136[1] = -1106;
        cArr136[2] = -1105;
        char[] cArr138 = new char[3];
        // fill-array-data instruction
        cArr138[0] = 1747;
        cArr138[1] = -1104;
        cArr138[2] = -1103;
        char[][] cArr139 = {cArr2, cArr4, cArr6, cArr8, cArr10, cArr12, cArr14, cArr16, cArr18, cArr20, cArr22, cArr23, cArr25, cArr26, cArr28, cArr30, cArr32, cArr33, cArr35, cArr37, cArr39, cArr41, cArr43, cArr45, cArr47, cArr49, cArr51, cArr53, cArr55, cArr57, cArr59, cArr61, cArr63, cArr64, cArr65, cArr67, cArr68, cArr69, cArr71, cArr73, cArr75, cArr77, cArr79, cArr81, cArr83, cArr85, cArr87, cArr89, cArr91, cArr93, cArr95, cArr97, cArr99, cArr101, cArr103, cArr105, cArr107, cArr109, cArr111, cArr113, cArr114, cArr115, cArr117, cArr118, cArr119, cArr121, cArr123, cArr125, cArr127, cArr129, cArr131, cArr132, cArr134, cArr135, cArr137, cArr138};
        chartable = cArr139;
        int length = cArr139.length;
        int i2 = 0;
        while (i2 < length) {
            char[] cArr140 = cArr139[i2];
            maptable.put(Character.valueOf(cArr140[0]), cArr140);
            int length2 = cArr140.length;
            if (length2 != 3) {
                if (length2 != 5) {
                    c = cArr140[0];
                    if (c != 1591 || c == 1592) {
                        HashMap<Character, Character> hashMap = reverseLigatureMapTable;
                        i = 1;
                        hashMap.put(Character.valueOf(cArr140[4]), Character.valueOf(cArr140[1]));
                        hashMap.put(Character.valueOf(cArr140[3]), Character.valueOf(cArr140[1]));
                    } else {
                        i = 1;
                    }
                    i2 += i;
                } else {
                    reverseLigatureMapTable.put(Character.valueOf(cArr140[4]), Character.valueOf(cArr140[3]));
                }
            }
            HashMap<Character, Character> hashMap2 = reverseLigatureMapTable;
            hashMap2.put(Character.valueOf(cArr140[2]), Character.valueOf(cArr140[1]));
            hashMap2.put(Character.valueOf(cArr140[1]), Character.valueOf(cArr140[0]));
            c = cArr140[0];
            if (c != 1591) {
            }
            HashMap<Character, Character> hashMap3 = reverseLigatureMapTable;
            i = 1;
            hashMap3.put(Character.valueOf(cArr140[4]), Character.valueOf(cArr140[1]));
            hashMap3.put(Character.valueOf(cArr140[3]), Character.valueOf(cArr140[1]));
            i2 += i;
        }
    }

    public static int BsUTWEAMAI(char c) {
        if (c >= 1569 && c <= 1747 && ((c < 1611 || c > 1621) && c != 1648)) {
            char[] cArr = maptable.get(Character.valueOf(c));
            if (cArr != null) {
                return cArr.length - 1;
            }
        } else if (c == 8205) {
            return 4;
        }
        return 1;
    }

    public static void DxDJysLV5r(char[] cArr, int i, char c, boolean z) {
        char c2 = (char) (c - '0');
        for (int i2 = 0; i2 < i; i2++) {
            char c3 = cArr[i2];
            byte Wja3o2vx62 = C6691BsUTWEAMAI.Wja3o2vx62(c3);
            if (Wja3o2vx62 != 0) {
                if (Wja3o2vx62 != 8) {
                    if (Wja3o2vx62 != 3) {
                        if (Wja3o2vx62 == 4) {
                            z = true;
                        }
                    }
                } else if (z && c3 <= '9') {
                    cArr[i2] = (char) (c3 + c2);
                }
            }
            z = false;
        }
    }

    public static char HISPj7KHQ7(char c, int i) {
        if (c < 1569 || c > 1747) {
            return (c < 65269 || c > 65275) ? c : (char) (c + i);
        }
        char[] cArr = maptable.get(Character.valueOf(c));
        return cArr != null ? cArr[i + 1] : c;
    }

    public static void Wja3o2vx62(StringBuffer stringBuffer, C6803HISPj7KHQ7 hISPj7KHQ7, int i) {
        char c = hISPj7KHQ7.HISPj7KHQ7;
        if (c != 0) {
            stringBuffer.append(c);
            char c2 = hISPj7KHQ7.Wja3o2vx62;
            if (c2 != 0 && (i & 1) == 0) {
                stringBuffer.append(c2);
            }
            char c3 = hISPj7KHQ7.eyd3OXAZgV;
            if (c3 != 0 && (i & 1) == 0) {
                stringBuffer.append(c3);
            }
        }
    }

    public static Character eyd3OXAZgV(char c) {
        return reverseLigatureMapTable.get(Character.valueOf(c));
    }
}
