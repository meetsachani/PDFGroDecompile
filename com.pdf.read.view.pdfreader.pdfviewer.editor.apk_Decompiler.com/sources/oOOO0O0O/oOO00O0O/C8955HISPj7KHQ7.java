package oOOO0O0O.oOO00o0O;

import com.inmobi.commons.core.configs.AdConfig;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.lang.reflect.Array;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.oOO00Ooo.C8944OyIbF7L6XB;
import oOOO0O0O.oOO00Ooo.C8949eyd3OXAZgV;
import oOOO0O0O.oOO00o00.C8954HISPj7KHQ7;
import oOOO0O0O.ooooOOo0.C10051OooOOoo;
import org.bouncycastle.crypto.CryptoServicePurpose;

/* renamed from: oOOO0O0O.oOO00o0O.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C8955HISPj7KHQ7 extends C8252OooO0OO {
    private static final int BLOCK_SIZE = 16;
    private static final byte[] S = {99, 124, 119, 123, -14, 107, 111, -59, 48, 1, 103, 43, -2, -41, -85, 118, -54, -126, -55, 125, -6, 89, 71, -16, -83, -44, -94, -81, -100, -92, 114, -64, -73, -3, -109, 38, 54, 63, -9, -52, 52, -91, -27, -15, 113, -40, 49, 21, 4, -57, 35, -61, 24, -106, 5, -102, 7, 18, Byte.MIN_VALUE, -30, -21, 39, -78, 117, 9, -125, 44, 26, 27, 110, 90, -96, 82, 59, -42, -77, 41, -29, 47, -124, 83, -47, 0, -19, 32, -4, -79, 91, 106, -53, -66, 57, 74, 76, 88, -49, -48, -17, -86, -5, 67, 77, 51, -123, 69, -7, 2, Byte.MAX_VALUE, 80, 60, -97, -88, 81, -93, 64, -113, -110, -99, 56, -11, -68, -74, -38, 33, 16, -1, -13, -46, -51, 12, 19, -20, 95, -105, 68, 23, -60, -89, 126, 61, 100, 93, 25, 115, 96, -127, 79, -36, 34, 42, -112, -120, 70, -18, -72, 20, -34, 94, 11, -37, -32, 50, 58, 10, 73, 6, 36, 92, -62, -45, -84, 98, -111, -107, -28, 121, -25, -56, 55, 109, -115, -43, 78, -87, 108, 86, -12, -22, 101, 122, -82, 8, -70, 120, 37, 46, 28, -90, -76, -58, -24, -35, 116, 31, 75, -67, -117, -118, 112, 62, -75, 102, 72, 3, -10, 14, 97, 53, 87, -71, -122, -63, 29, -98, -31, -8, -104, 17, 105, -39, -114, -108, -101, 30, -121, -23, -50, 85, 40, -33, -116, -95, -119, 13, -65, -26, 66, 104, 65, -103, 45, 15, -80, 84, -69, 22};
    private static final byte[] Si = {82, 9, 106, -43, 48, 54, -91, 56, -65, 64, -93, -98, -127, -13, -41, -5, 124, -29, 57, -126, -101, 47, -1, -121, 52, -114, 67, 68, -60, -34, -23, -53, 84, 123, -108, 50, -90, -62, 35, 61, -18, 76, -107, 11, 66, -6, -61, 78, 8, 46, -95, 102, 40, -39, 36, -78, 118, 91, -94, 73, 109, -117, -47, 37, 114, -8, -10, 100, -122, 104, -104, 22, -44, -92, 92, -52, 93, 101, -74, -110, 108, 112, 72, 80, -3, -19, -71, -38, 94, 21, 70, 87, -89, -115, -99, -124, -112, -40, -85, 0, -116, -68, -45, 10, -9, -28, 88, 5, -72, -77, 69, 6, -48, 44, 30, -113, -54, 63, 15, 2, -63, -81, -67, 3, 1, 19, -118, 107, 58, -111, 17, 65, 79, 103, -36, -22, -105, -14, -49, -50, -16, -76, -26, 115, -106, -84, 116, 34, -25, -83, 53, -123, -30, -7, 55, -24, 28, 117, -33, 110, 71, -15, 26, 113, 29, 41, -59, -119, 111, -73, 98, 14, -86, 24, -66, 27, -4, 86, 62, 75, -58, -46, 121, 32, -102, -37, -64, -2, 120, -51, 90, -12, 31, -35, -88, 51, -120, 7, -57, 49, -79, 18, 16, 89, 39, Byte.MIN_VALUE, -20, 95, 96, 81, Byte.MAX_VALUE, -87, 25, -75, 74, 13, 45, -27, 122, -97, -109, -55, -100, -17, -96, -32, 59, 77, -82, 42, -11, -80, -56, -21, -69, 60, -125, 83, -103, 97, 23, 43, 4, 126, -70, 119, -42, 38, -31, 105, 20, 99, 85, 33, 12, 125};
    private static final int[] T0 = {-1520213050, -2072216328, -1720223762, -1921287178, 234025727, -1117033514, -1318096930, 1422247313, 1345335392, 50397442, -1452841010, 2099981142, 436141799, 1658312629, -424957107, -1703512340, 1170918031, -1652391393, 1086966153, -2021818886, 368769775, -346465870, -918075506, 200339707, -324162239, 1742001331, -39673249, -357585083, -1080255453, -140204973, -1770884380, 1539358875, -1028147339, 486407649, -1366060227, 1780885068, 1513502316, 1094664062, 49805301, 1338821763, 1546925160, -190470831, 887481809, 150073849, -1821281822, 1943591083, 1395732834, 1058346282, 201589768, 1388824469, 1696801606, 1589887901, 672667696, -1583966665, 251987210, -1248159185, 151455502, 907153956, -1686077413, 1038279391, 652995533, 1764173646, -843926913, -1619692054, 453576978, -1635548387, 1949051992, 773462580, 756751158, -1301385508, -296068428, -73359269, -162377052, 1295727478, 1641469623, -827083907, 2066295122, 1055122397, 1898917726, -1752923117, -179088474, 1758581177, 0, 753790401, 1612718144, 536673507, -927878791, -312779850, -1100322092, 1187761037, -641810841, 1262041458, -565556588, -733197160, -396863312, 1255133061, 1808847035, 720367557, -441800113, 385612781, -985447546, -682799718, 1429418854, -1803188975, -817543798, 284817897, 100794884, -2122350594, -263171936, 1144798328, -1163944155, -475486133, -212774494, -22830243, -1069531008, -1970303227, -1382903233, -1130521311, 1211644016, 83228145, -541279133, -1044990345, 1977277103, 1663115586, 806359072, 452984805, 250868733, 1842533055, 1288555905, 336333848, 890442534, 804056259, -513843266, -1567123659, -867941240, 957814574, 1472513171, -223893675, -2105639172, 1195195770, -1402706744, -413311558, 723065138, -1787595802, -1604296512, -1736343271, -783331426, 2145180835, 1713513028, 2116692564, -1416589253, -2088204277, -901364084, 703524551, -742868885, 1007948840, 2044649127, -497131844, 487262998, 1994120109, 1004593371, 1446130276, 1312438900, 503974420, -615954030, 168166924, 1814307912, -463709000, 1573044895, 1859376061, -273896381, -1503501628, -1466855111, -1533700815, 937747667, -1954973198, 854058965, 1137232011, 1496790894, -1217565222, -1936880383, 1691735473, -766620004, -525751991, -1267962664, -95005012, 133494003, 636152527, -1352309302, -1904575756, -374428089, 403179536, -709182865, -2005370640, 1864705354, 1915629148, 605822008, -240736681, -944458637, 1371981463, 602466507, 2094914977, -1670089496, 555687742, -582268010, -591544991, -2037675251, -2054518257, -1871679264, 1111375484, -994724495, -1436129588, -666351472, 84083462, 32962295, 302911004, -1553899070, 1597322602, -111716434, -793134743, -1853454825, 1489093017, 656219450, -1180787161, 954327513, 335083755, -1281845205, 856756514, -1150719534, 1893325225, -1987146233, -1483434957, -1231316179, 572399164, -1836611819, 552200649, 1238290055, -11184726, 2015897680, 2061492133, -1886614525, -123625127, -2138470135, 386731290, -624967835, 837215959, -968736124, -1201116976, -1019133566, -1332111063, 1999449434, 286199582, -877612933, -61582168, -692339859, 974525996};
    private static final int[] Tinv0 = {1353184337, 1399144830, -1012656358, -1772214470, -882136261, -247096033, -1420232020, -1828461749, 1442459680, -160598355, -1854485368, 625738485, -52959921, -674551099, -2143013594, -1885117771, 1230680542, 1729870373, -1743852987, -507445667, 41234371, 317738113, -1550367091, -956705941, -413167869, -1784901099, -344298049, -631680363, 763608788, -752782248, 694804553, 1154009486, 1787413109, 2021232372, 1799248025, -579749593, -1236278850, 397248752, 1722556617, -1271214467, 407560035, -2110711067, 1613975959, 1165972322, -529046351, -2068943941, 480281086, -1809118983, 1483229296, 436028815, -2022908268, -1208452270, 601060267, -503166094, 1468997603, 715871590, 120122290, 63092015, -1703164538, -1526188077, -226023376, -1297760477, -1167457534, 1552029421, 723308426, -1833666137, -252573709, -1578997426, -839591323, -708967162, 526529745, -1963022652, -1655493068, -1604979806, 853641733, 1978398372, 971801355, -1427152832, 111112542, 1360031421, -108388034, 1023860118, -1375387939, 1186850381, -1249028975, 90031217, 1876166148, -15380384, 620468249, -1746289194, -868007799, 2006899047, -1119688528, -2004121337, 945494503, -605108103, 1191869601, -384875908, -920746760, 0, -2088337399, 1223502642, -1401941730, 1316117100, -67170563, 1446544655, 517320253, 658058550, 1691946762, 564550760, -783000677, 976107044, -1318647284, 266819475, -761860428, -1634624741, 1338359936, -1574904735, 1766553434, 370807324, 179999714, -450191168, 1138762300, 488053522, 185403662, -1379431438, -1180125651, -928440812, -2061897385, 1275557295, -1143105042, -44007517, -1624899081, -1124765092, -985962940, 880737115, 1982415755, -590994485, 1761406390, 1676797112, -891538985, 277177154, 1076008723, 538035844, 2099530373, -130171950, 288553390, 1839278535, 1261411869, -214912292, -330136051, -790380169, 1813426987, -1715900247, -95906799, 577038663, -997393240, 440397984, -668172970, -275762398, -951170681, -1043253031, -22885748, 906744984, -813566554, 685669029, 646887386, -1530942145, -459458004, 227702864, -1681105046, 1648787028, -1038905866, -390539120, 1593260334, -173030526, -1098883681, 2090061929, -1456614033, -1290656305, 999926984, -1484974064, 1852021992, 2075868123, 158869197, -199730834, 28809964, -1466282109, 1701746150, 2129067946, 147831841, -420997649, -644094022, -835293366, -737566742, -696471511, -1347247055, 824393514, 815048134, -1067015627, 935087732, -1496677636, -1328508704, 366520115, 1251476721, -136647615, 240176511, 804688151, -1915335306, 1303441219, 1414376140, -553347356, -474623586, 461924940, -1205916479, 2136040774, 82468509, 1563790337, 1937016826, 776014843, 1511876531, 1389550482, 861278441, 323475053, -1939744870, 2047648055, -1911228327, -1992551445, -299390514, 902390199, -303751967, 1018251130, 1507840668, 1064563285, 2043548696, -1086863501, -355600557, 1537932639, 342834655, -2032450440, -2114736182, 1053059257, 741614648, 1598071746, 1925389590, 203809468, -1958134744, 1100287487, 1895934009, -558691320, -1662733096, -1866377628, 1636092795, 1890988757, 1952214088, 1113045200};
    private static final int m1 = -2139062144;
    private static final int m2 = 2139062143;
    private static final int m3 = 27;
    private static final int m4 = -1061109568;
    private static final int m5 = 1061109567;
    private static final int[] rcon = {1, 2, 4, 8, 16, 32, 64, 128, 27, 54, 108, Sdk$SDKError.Reason.AD_RESPONSE_INVALID_TEMPLATE_TYPE_VALUE, 171, 77, 154, 47, 94, 188, 99, 198, 151, 53, 106, Sdk$SDKError.Reason.PLACEMENT_SLEEP_VALUE, 179, Sdk$SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE, 250, 239, 197, 145};
    private int ROUNDS;
    private int[][] WorkingKey = null;
    private boolean forEncryption;
    private byte[] s;

    public C8955HISPj7KHQ7() {
        new C8954HISPj7KHQ7();
        C8944OyIbF7L6XB.HISPj7KHQ7();
    }

    public static int OooOoo(int i) {
        byte[] bArr = S;
        return (bArr[(i >> 24) & 255] << 24) | (bArr[i & 255] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((bArr[(i >> 8) & 255] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | ((bArr[(i >> 16) & 255] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16);
    }

    public static int OooOoo0(int i, int i2) {
        return (i << (-i2)) | (i >>> i2);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v0, resolved type: int[][]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v1, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v2, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v1, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v2, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v4, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v4, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v7, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v3, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v5, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v7, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v11, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v15, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v17, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v18, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v20, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v8, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v12, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v16, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v18, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v19, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v21, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v7, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v11, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v15, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v17, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v18, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v8, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v7, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v7, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v10, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v8, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v9, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v1, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v25, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v22, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v38, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v17, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v13, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v32, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v36, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v40, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v42, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v43, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v45, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v36, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v40, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v44, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v46, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v47, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v49, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v45, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v49, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v53, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v55, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v56, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v22, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v35, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v14, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v22, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v17, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v18, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v20, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v41, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v45, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v49, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v51, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v52, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v54, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v64, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v68, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v72, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v74, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v75, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v77, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v16, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v20, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v24, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v26, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v27, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v28, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v56, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v52, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v30, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v25, resolved type: java.lang.Object[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v26, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v23, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v0, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v1, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v2, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v24, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v27, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v61, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v36, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v40, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v44, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v46, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v47, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v49, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v29, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v33, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v37, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v39, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v40, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v42, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v61, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v65, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v69, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v71, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v72, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v37, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v33, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v66, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v38, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v27, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v28, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v2, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v42, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v93, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v104, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v33, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v101, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v74, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v63, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v67, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v71, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v73, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v74, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v76, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v108, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v112, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v116, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v118, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v119, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v121, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v82, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v124, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v128, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v86, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v87, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v51, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v46, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v50, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v54, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v90, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v91, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v93, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v134, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v138, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v142, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v144, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v145, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v147, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v41, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v45, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v49, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v51, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v52, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v152, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v13, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v17, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v156, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v158, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v159, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v57, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v81, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v83, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v48, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v57, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v58, resolved type: int} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int HISPj7KHQ7(byte[] r20, int r21, int r22, byte[] r23) {
        /*
            r19 = this;
            r0 = r19
            r1 = r20
            r2 = r21
            r3 = r22
            r4 = r23
            int[][] r5 = r0.WorkingKey
            if (r5 == 0) goto L_0x06bf
            int r6 = r1.length
            r7 = 16
            int r6 = r6 - r7
            if (r2 > r6) goto L_0x06b7
            int r6 = r4.length
            int r6 = r6 - r7
            if (r3 > r6) goto L_0x06af
            boolean r6 = r0.forEncryption
            r8 = 2
            r9 = 1
            r10 = 24
            r11 = 8
            r12 = 3
            r13 = 0
            if (r6 == 0) goto L_0x0365
            int r6 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.Oooo0(r2, r1)
            int r14 = r2 + 4
            int r14 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.Oooo0(r14, r1)
            int r15 = r2 + 8
            int r15 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.Oooo0(r15, r1)
            int r2 = r2 + 12
            int r1 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.Oooo0(r2, r1)
            r2 = r5[r13]
            r16 = r2[r13]
            r6 = r6 ^ r16
            r16 = r2[r9]
            r14 = r14 ^ r16
            r16 = r2[r8]
            r15 = r15 ^ r16
            r2 = r2[r12]
            r1 = r1 ^ r2
            r2 = r9
        L_0x004c:
            int r12 = r0.ROUNDS
            int r12 = r12 - r9
            if (r2 >= r12) goto L_0x01d4
            int[] r12 = T0
            r8 = r6 & 255(0xff, float:3.57E-43)
            r8 = r12[r8]
            int r9 = r14 >> 8
            r9 = r9 & 255(0xff, float:3.57E-43)
            r9 = r12[r9]
            int r9 = OooOoo0(r9, r10)
            r8 = r8 ^ r9
            int r9 = r15 >> 16
            r9 = r9 & 255(0xff, float:3.57E-43)
            r9 = r12[r9]
            int r9 = OooOoo0(r9, r7)
            r8 = r8 ^ r9
            int r9 = r1 >> 24
            r9 = r9 & 255(0xff, float:3.57E-43)
            r9 = r12[r9]
            int r9 = OooOoo0(r9, r11)
            r8 = r8 ^ r9
            r9 = r5[r2]
            r9 = r9[r13]
            r8 = r8 ^ r9
            r9 = r14 & 255(0xff, float:3.57E-43)
            r9 = r12[r9]
            int r13 = r15 >> 8
            r13 = r13 & 255(0xff, float:3.57E-43)
            r13 = r12[r13]
            int r13 = OooOoo0(r13, r10)
            r9 = r9 ^ r13
            int r13 = r1 >> 16
            r13 = r13 & 255(0xff, float:3.57E-43)
            r13 = r12[r13]
            int r13 = OooOoo0(r13, r7)
            r9 = r9 ^ r13
            int r13 = r6 >> 24
            r13 = r13 & 255(0xff, float:3.57E-43)
            r13 = r12[r13]
            int r13 = OooOoo0(r13, r11)
            r9 = r9 ^ r13
            r13 = r5[r2]
            r18 = 1
            r13 = r13[r18]
            r9 = r9 ^ r13
            r13 = r15 & 255(0xff, float:3.57E-43)
            r13 = r12[r13]
            int r11 = r1 >> 8
            r11 = r11 & 255(0xff, float:3.57E-43)
            r11 = r12[r11]
            int r11 = OooOoo0(r11, r10)
            r11 = r11 ^ r13
            int r13 = r6 >> 16
            r13 = r13 & 255(0xff, float:3.57E-43)
            r13 = r12[r13]
            int r13 = OooOoo0(r13, r7)
            r11 = r11 ^ r13
            int r13 = r14 >> 24
            r13 = r13 & 255(0xff, float:3.57E-43)
            r13 = r12[r13]
            r7 = 8
            int r13 = OooOoo0(r13, r7)
            r7 = r11 ^ r13
            r11 = r5[r2]
            r13 = 2
            r11 = r11[r13]
            r7 = r7 ^ r11
            r1 = r1 & 255(0xff, float:3.57E-43)
            r1 = r12[r1]
            int r6 = r6 >> 8
            r6 = r6 & 255(0xff, float:3.57E-43)
            r6 = r12[r6]
            int r6 = OooOoo0(r6, r10)
            r1 = r1 ^ r6
            int r6 = r14 >> 16
            r6 = r6 & 255(0xff, float:3.57E-43)
            r6 = r12[r6]
            r11 = 16
            int r6 = OooOoo0(r6, r11)
            r1 = r1 ^ r6
            int r6 = r15 >> 24
            r6 = r6 & 255(0xff, float:3.57E-43)
            r6 = r12[r6]
            r11 = 8
            int r6 = OooOoo0(r6, r11)
            r1 = r1 ^ r6
            int r6 = r2 + 1
            r11 = r5[r2]
            r13 = 3
            r11 = r11[r13]
            r1 = r1 ^ r11
            r11 = r8 & 255(0xff, float:3.57E-43)
            r11 = r12[r11]
            int r13 = r9 >> 8
            r13 = r13 & 255(0xff, float:3.57E-43)
            r13 = r12[r13]
            int r13 = OooOoo0(r13, r10)
            r11 = r11 ^ r13
            int r13 = r7 >> 16
            r13 = r13 & 255(0xff, float:3.57E-43)
            r13 = r12[r13]
            r14 = 16
            int r13 = OooOoo0(r13, r14)
            r11 = r11 ^ r13
            int r13 = r1 >> 24
            r13 = r13 & 255(0xff, float:3.57E-43)
            r13 = r12[r13]
            r14 = 8
            int r13 = OooOoo0(r13, r14)
            r11 = r11 ^ r13
            r13 = r5[r6]
            r14 = 0
            r13 = r13[r14]
            r11 = r11 ^ r13
            r13 = r9 & 255(0xff, float:3.57E-43)
            r13 = r12[r13]
            int r14 = r7 >> 8
            r14 = r14 & 255(0xff, float:3.57E-43)
            r14 = r12[r14]
            int r14 = OooOoo0(r14, r10)
            r13 = r13 ^ r14
            int r14 = r1 >> 16
            r14 = r14 & 255(0xff, float:3.57E-43)
            r14 = r12[r14]
            r15 = 16
            int r14 = OooOoo0(r14, r15)
            r13 = r13 ^ r14
            int r14 = r8 >> 24
            r14 = r14 & 255(0xff, float:3.57E-43)
            r14 = r12[r14]
            r15 = 8
            int r14 = OooOoo0(r14, r15)
            r13 = r13 ^ r14
            r14 = r5[r6]
            r15 = 1
            r14 = r14[r15]
            r14 = r14 ^ r13
            r13 = r7 & 255(0xff, float:3.57E-43)
            r13 = r12[r13]
            int r15 = r1 >> 8
            r15 = r15 & 255(0xff, float:3.57E-43)
            r15 = r12[r15]
            int r15 = OooOoo0(r15, r10)
            r13 = r13 ^ r15
            int r15 = r8 >> 16
            r15 = r15 & 255(0xff, float:3.57E-43)
            r15 = r12[r15]
            r10 = 16
            int r15 = OooOoo0(r15, r10)
            r10 = r13 ^ r15
            int r13 = r9 >> 24
            r13 = r13 & 255(0xff, float:3.57E-43)
            r13 = r12[r13]
            r15 = 8
            int r13 = OooOoo0(r13, r15)
            r10 = r10 ^ r13
            r13 = r5[r6]
            r17 = 2
            r13 = r13[r17]
            r10 = r10 ^ r13
            r1 = r1 & 255(0xff, float:3.57E-43)
            r1 = r12[r1]
            int r8 = r8 >> r15
            r8 = r8 & 255(0xff, float:3.57E-43)
            r8 = r12[r8]
            r13 = 24
            int r8 = OooOoo0(r8, r13)
            r1 = r1 ^ r8
            r8 = 16
            int r9 = r9 >> r8
            r9 = r9 & 255(0xff, float:3.57E-43)
            r9 = r12[r9]
            int r9 = OooOoo0(r9, r8)
            r1 = r1 ^ r9
            int r7 = r7 >> r13
            r7 = r7 & 255(0xff, float:3.57E-43)
            r7 = r12[r7]
            r8 = 8
            int r7 = OooOoo0(r7, r8)
            r1 = r1 ^ r7
            int r2 = r2 + 2
            r6 = r5[r6]
            r7 = 3
            r6 = r6[r7]
            r1 = r1 ^ r6
            r15 = r10
            r6 = r11
            r7 = 16
            r8 = 2
            r9 = 1
            r10 = 24
            r11 = 8
            r13 = 0
            goto L_0x004c
        L_0x01d4:
            int[] r7 = T0
            r8 = r6 & 255(0xff, float:3.57E-43)
            r8 = r7[r8]
            int r9 = r14 >> 8
            r9 = r9 & 255(0xff, float:3.57E-43)
            r9 = r7[r9]
            r10 = 24
            int r9 = OooOoo0(r9, r10)
            r8 = r8 ^ r9
            int r9 = r15 >> 16
            r9 = r9 & 255(0xff, float:3.57E-43)
            r9 = r7[r9]
            r10 = 16
            int r9 = OooOoo0(r9, r10)
            r8 = r8 ^ r9
            int r9 = r1 >> 24
            r9 = r9 & 255(0xff, float:3.57E-43)
            r9 = r7[r9]
            r10 = 8
            int r9 = OooOoo0(r9, r10)
            r8 = r8 ^ r9
            r9 = r5[r2]
            r10 = 0
            r9 = r9[r10]
            r8 = r8 ^ r9
            r9 = r14 & 255(0xff, float:3.57E-43)
            r9 = r7[r9]
            int r10 = r15 >> 8
            r10 = r10 & 255(0xff, float:3.57E-43)
            r10 = r7[r10]
            r11 = 24
            int r10 = OooOoo0(r10, r11)
            r9 = r9 ^ r10
            int r10 = r1 >> 16
            r10 = r10 & 255(0xff, float:3.57E-43)
            r10 = r7[r10]
            r11 = 16
            int r10 = OooOoo0(r10, r11)
            r9 = r9 ^ r10
            int r10 = r6 >> 24
            r10 = r10 & 255(0xff, float:3.57E-43)
            r10 = r7[r10]
            r11 = 8
            int r10 = OooOoo0(r10, r11)
            r9 = r9 ^ r10
            r10 = r5[r2]
            r11 = 1
            r10 = r10[r11]
            r9 = r9 ^ r10
            r10 = r15 & 255(0xff, float:3.57E-43)
            r10 = r7[r10]
            int r11 = r1 >> 8
            r11 = r11 & 255(0xff, float:3.57E-43)
            r11 = r7[r11]
            r12 = 24
            int r11 = OooOoo0(r11, r12)
            r10 = r10 ^ r11
            int r11 = r6 >> 16
            r11 = r11 & 255(0xff, float:3.57E-43)
            r11 = r7[r11]
            r12 = 16
            int r11 = OooOoo0(r11, r12)
            r10 = r10 ^ r11
            int r11 = r14 >> 24
            r11 = r11 & 255(0xff, float:3.57E-43)
            r11 = r7[r11]
            r12 = 8
            int r11 = OooOoo0(r11, r12)
            r10 = r10 ^ r11
            r11 = r5[r2]
            r13 = 2
            r11 = r11[r13]
            r10 = r10 ^ r11
            r1 = r1 & 255(0xff, float:3.57E-43)
            r1 = r7[r1]
            int r6 = r6 >> r12
            r6 = r6 & 255(0xff, float:3.57E-43)
            r6 = r7[r6]
            r11 = 24
            int r6 = OooOoo0(r6, r11)
            r1 = r1 ^ r6
            r6 = 16
            int r12 = r14 >> 16
            r12 = r12 & 255(0xff, float:3.57E-43)
            r12 = r7[r12]
            int r12 = OooOoo0(r12, r6)
            r1 = r1 ^ r12
            int r6 = r15 >> 24
            r6 = r6 & 255(0xff, float:3.57E-43)
            r6 = r7[r6]
            r7 = 8
            int r6 = OooOoo0(r6, r7)
            r1 = r1 ^ r6
            int r6 = r2 + 1
            r2 = r5[r2]
            r7 = 3
            r2 = r2[r7]
            r1 = r1 ^ r2
            byte[] r2 = S
            r7 = r8 & 255(0xff, float:3.57E-43)
            byte r7 = r2[r7]
            r7 = r7 & 255(0xff, float:3.57E-43)
            int r11 = r9 >> 8
            r11 = r11 & 255(0xff, float:3.57E-43)
            byte r11 = r2[r11]
            r11 = r11 & 255(0xff, float:3.57E-43)
            r12 = 8
            int r11 = r11 << r12
            r7 = r7 ^ r11
            byte[] r11 = r0.s
            int r12 = r10 >> 16
            r12 = r12 & 255(0xff, float:3.57E-43)
            byte r12 = r11[r12]
            r12 = r12 & 255(0xff, float:3.57E-43)
            r13 = 16
            int r12 = r12 << r13
            r7 = r7 ^ r12
            int r12 = r1 >> 24
            r12 = r12 & 255(0xff, float:3.57E-43)
            byte r12 = r11[r12]
            r13 = 24
            int r12 = r12 << r13
            r7 = r7 ^ r12
            r5 = r5[r6]
            r6 = 0
            r6 = r5[r6]
            r6 = r6 ^ r7
            r7 = r9 & 255(0xff, float:3.57E-43)
            byte r7 = r11[r7]
            r7 = r7 & 255(0xff, float:3.57E-43)
            int r12 = r10 >> 8
            r12 = r12 & 255(0xff, float:3.57E-43)
            byte r12 = r2[r12]
            r12 = r12 & 255(0xff, float:3.57E-43)
            r13 = 8
            int r12 = r12 << r13
            r7 = r7 ^ r12
            int r12 = r1 >> 16
            r12 = r12 & 255(0xff, float:3.57E-43)
            byte r12 = r2[r12]
            r12 = r12 & 255(0xff, float:3.57E-43)
            r13 = 16
            int r12 = r12 << r13
            r7 = r7 ^ r12
            int r12 = r8 >> 24
            r12 = r12 & 255(0xff, float:3.57E-43)
            byte r12 = r11[r12]
            r13 = 24
            int r12 = r12 << r13
            r7 = r7 ^ r12
            r12 = 1
            r12 = r5[r12]
            r7 = r7 ^ r12
            r12 = r10 & 255(0xff, float:3.57E-43)
            byte r12 = r11[r12]
            r12 = r12 & 255(0xff, float:3.57E-43)
            int r13 = r1 >> 8
            r13 = r13 & 255(0xff, float:3.57E-43)
            byte r13 = r2[r13]
            r13 = r13 & 255(0xff, float:3.57E-43)
            r14 = 8
            int r13 = r13 << r14
            r12 = r12 ^ r13
            int r13 = r8 >> 16
            r13 = r13 & 255(0xff, float:3.57E-43)
            byte r13 = r2[r13]
            r13 = r13 & 255(0xff, float:3.57E-43)
            r14 = 16
            int r13 = r13 << r14
            r12 = r12 ^ r13
            int r13 = r9 >> 24
            r13 = r13 & 255(0xff, float:3.57E-43)
            byte r13 = r2[r13]
            r14 = 24
            int r13 = r13 << r14
            r12 = r12 ^ r13
            r13 = 2
            r13 = r5[r13]
            r12 = r12 ^ r13
            r1 = r1 & 255(0xff, float:3.57E-43)
            byte r1 = r11[r1]
            r1 = r1 & 255(0xff, float:3.57E-43)
            r13 = 8
            int r8 = r8 >> r13
            r8 = r8 & 255(0xff, float:3.57E-43)
            byte r8 = r11[r8]
            r8 = r8 & 255(0xff, float:3.57E-43)
            int r8 = r8 << r13
            r1 = r1 ^ r8
            r8 = 16
            int r9 = r9 >> r8
            r9 = r9 & 255(0xff, float:3.57E-43)
            byte r9 = r11[r9]
            r9 = r9 & 255(0xff, float:3.57E-43)
            int r9 = r9 << r8
            r1 = r1 ^ r9
            r8 = 24
            int r9 = r10 >> 24
            r9 = r9 & 255(0xff, float:3.57E-43)
            byte r2 = r2[r9]
            int r2 = r2 << r8
            r1 = r1 ^ r2
            r2 = 3
            r2 = r5[r2]
            r1 = r1 ^ r2
            oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooOoo(r6, r3, r4)
            int r2 = r3 + 4
            oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooOoo(r7, r2, r4)
            int r2 = r3 + 8
            oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooOoo(r12, r2, r4)
            int r2 = r3 + 12
            oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooOoo(r1, r2, r4)
        L_0x0361:
            r1 = 16
            goto L_0x06ae
        L_0x0365:
            int r6 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.Oooo0(r2, r1)
            int r7 = r2 + 4
            int r7 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.Oooo0(r7, r1)
            int r8 = r2 + 8
            int r8 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.Oooo0(r8, r1)
            int r2 = r2 + 12
            int r1 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.Oooo0(r2, r1)
            int r2 = r0.ROUNDS
            r9 = r5[r2]
            r10 = 0
            r11 = r9[r10]
            r6 = r6 ^ r11
            r10 = 1
            r11 = r9[r10]
            r7 = r7 ^ r11
            r11 = 2
            r12 = r9[r11]
            r8 = r8 ^ r12
            int r2 = r2 - r10
            r11 = 3
            r9 = r9[r11]
            r1 = r1 ^ r9
        L_0x0390:
            int[] r9 = Tinv0
            if (r2 <= r10) goto L_0x0524
            r10 = r6 & 255(0xff, float:3.57E-43)
            r10 = r9[r10]
            int r11 = r1 >> 8
            r11 = r11 & 255(0xff, float:3.57E-43)
            r11 = r9[r11]
            r12 = 24
            int r11 = OooOoo0(r11, r12)
            r10 = r10 ^ r11
            int r11 = r8 >> 16
            r11 = r11 & 255(0xff, float:3.57E-43)
            r11 = r9[r11]
            r12 = 16
            int r11 = OooOoo0(r11, r12)
            r10 = r10 ^ r11
            int r11 = r7 >> 24
            r11 = r11 & 255(0xff, float:3.57E-43)
            r11 = r9[r11]
            r12 = 8
            int r11 = OooOoo0(r11, r12)
            r10 = r10 ^ r11
            r11 = r5[r2]
            r12 = 0
            r11 = r11[r12]
            r10 = r10 ^ r11
            r11 = r7 & 255(0xff, float:3.57E-43)
            r11 = r9[r11]
            int r12 = r6 >> 8
            r12 = r12 & 255(0xff, float:3.57E-43)
            r12 = r9[r12]
            r13 = 24
            int r12 = OooOoo0(r12, r13)
            r11 = r11 ^ r12
            int r12 = r1 >> 16
            r12 = r12 & 255(0xff, float:3.57E-43)
            r12 = r9[r12]
            r13 = 16
            int r12 = OooOoo0(r12, r13)
            r11 = r11 ^ r12
            int r12 = r8 >> 24
            r12 = r12 & 255(0xff, float:3.57E-43)
            r12 = r9[r12]
            r13 = 8
            int r12 = OooOoo0(r12, r13)
            r11 = r11 ^ r12
            r12 = r5[r2]
            r13 = 1
            r12 = r12[r13]
            r11 = r11 ^ r12
            r12 = r8 & 255(0xff, float:3.57E-43)
            r12 = r9[r12]
            int r13 = r7 >> 8
            r13 = r13 & 255(0xff, float:3.57E-43)
            r13 = r9[r13]
            r14 = 24
            int r13 = OooOoo0(r13, r14)
            r12 = r12 ^ r13
            int r13 = r6 >> 16
            r13 = r13 & 255(0xff, float:3.57E-43)
            r13 = r9[r13]
            r14 = 16
            int r13 = OooOoo0(r13, r14)
            r12 = r12 ^ r13
            int r13 = r1 >> 24
            r13 = r13 & 255(0xff, float:3.57E-43)
            r13 = r9[r13]
            r14 = 8
            int r13 = OooOoo0(r13, r14)
            r12 = r12 ^ r13
            r13 = r5[r2]
            r14 = 2
            r13 = r13[r14]
            r12 = r12 ^ r13
            r1 = r1 & 255(0xff, float:3.57E-43)
            r1 = r9[r1]
            int r8 = r8 >> 8
            r8 = r8 & 255(0xff, float:3.57E-43)
            r8 = r9[r8]
            r13 = 24
            int r8 = OooOoo0(r8, r13)
            r1 = r1 ^ r8
            int r7 = r7 >> 16
            r7 = r7 & 255(0xff, float:3.57E-43)
            r7 = r9[r7]
            r8 = 16
            int r7 = OooOoo0(r7, r8)
            r1 = r1 ^ r7
            int r6 = r6 >> 24
            r6 = r6 & 255(0xff, float:3.57E-43)
            r6 = r9[r6]
            r7 = 8
            int r6 = OooOoo0(r6, r7)
            r1 = r1 ^ r6
            int r6 = r2 + -1
            r7 = r5[r2]
            r8 = 3
            r7 = r7[r8]
            r1 = r1 ^ r7
            r7 = r10 & 255(0xff, float:3.57E-43)
            r7 = r9[r7]
            int r8 = r1 >> 8
            r8 = r8 & 255(0xff, float:3.57E-43)
            r8 = r9[r8]
            r13 = 24
            int r8 = OooOoo0(r8, r13)
            r7 = r7 ^ r8
            int r8 = r12 >> 16
            r8 = r8 & 255(0xff, float:3.57E-43)
            r8 = r9[r8]
            r13 = 16
            int r8 = OooOoo0(r8, r13)
            r7 = r7 ^ r8
            int r8 = r11 >> 24
            r8 = r8 & 255(0xff, float:3.57E-43)
            r8 = r9[r8]
            r13 = 8
            int r8 = OooOoo0(r8, r13)
            r7 = r7 ^ r8
            r8 = r5[r6]
            r13 = 0
            r8 = r8[r13]
            r7 = r7 ^ r8
            r8 = r11 & 255(0xff, float:3.57E-43)
            r8 = r9[r8]
            int r13 = r10 >> 8
            r13 = r13 & 255(0xff, float:3.57E-43)
            r13 = r9[r13]
            r14 = 24
            int r13 = OooOoo0(r13, r14)
            r8 = r8 ^ r13
            int r13 = r1 >> 16
            r13 = r13 & 255(0xff, float:3.57E-43)
            r13 = r9[r13]
            r14 = 16
            int r13 = OooOoo0(r13, r14)
            r8 = r8 ^ r13
            int r13 = r12 >> 24
            r13 = r13 & 255(0xff, float:3.57E-43)
            r13 = r9[r13]
            r14 = 8
            int r13 = OooOoo0(r13, r14)
            r8 = r8 ^ r13
            r13 = r5[r6]
            r14 = 1
            r13 = r13[r14]
            r8 = r8 ^ r13
            r13 = r12 & 255(0xff, float:3.57E-43)
            r13 = r9[r13]
            int r14 = r11 >> 8
            r14 = r14 & 255(0xff, float:3.57E-43)
            r14 = r9[r14]
            r15 = 24
            int r14 = OooOoo0(r14, r15)
            r13 = r13 ^ r14
            int r14 = r10 >> 16
            r14 = r14 & 255(0xff, float:3.57E-43)
            r14 = r9[r14]
            r15 = 16
            int r14 = OooOoo0(r14, r15)
            r13 = r13 ^ r14
            int r14 = r1 >> 24
            r14 = r14 & 255(0xff, float:3.57E-43)
            r14 = r9[r14]
            r15 = 8
            int r14 = OooOoo0(r14, r15)
            r13 = r13 ^ r14
            r14 = r5[r6]
            r17 = 2
            r14 = r14[r17]
            r13 = r13 ^ r14
            r1 = r1 & 255(0xff, float:3.57E-43)
            r1 = r9[r1]
            int r12 = r12 >> r15
            r12 = r12 & 255(0xff, float:3.57E-43)
            r12 = r9[r12]
            r14 = 24
            int r12 = OooOoo0(r12, r14)
            r1 = r1 ^ r12
            r12 = 16
            int r11 = r11 >> r12
            r11 = r11 & 255(0xff, float:3.57E-43)
            r11 = r9[r11]
            int r11 = OooOoo0(r11, r12)
            r1 = r1 ^ r11
            int r10 = r10 >> r14
            r10 = r10 & 255(0xff, float:3.57E-43)
            r9 = r9[r10]
            r10 = 8
            int r9 = OooOoo0(r9, r10)
            r1 = r1 ^ r9
            int r2 = r2 + -2
            r6 = r5[r6]
            r9 = 3
            r6 = r6[r9]
            r1 = r1 ^ r6
            r6 = r7
            r7 = r8
            r8 = r13
            r10 = 1
            goto L_0x0390
        L_0x0524:
            r10 = r6 & 255(0xff, float:3.57E-43)
            r10 = r9[r10]
            int r11 = r1 >> 8
            r11 = r11 & 255(0xff, float:3.57E-43)
            r11 = r9[r11]
            r12 = 24
            int r11 = OooOoo0(r11, r12)
            r10 = r10 ^ r11
            int r11 = r8 >> 16
            r11 = r11 & 255(0xff, float:3.57E-43)
            r11 = r9[r11]
            r12 = 16
            int r11 = OooOoo0(r11, r12)
            r10 = r10 ^ r11
            int r11 = r7 >> 24
            r11 = r11 & 255(0xff, float:3.57E-43)
            r11 = r9[r11]
            r12 = 8
            int r11 = OooOoo0(r11, r12)
            r10 = r10 ^ r11
            r11 = r5[r2]
            r12 = 0
            r11 = r11[r12]
            r10 = r10 ^ r11
            r11 = r7 & 255(0xff, float:3.57E-43)
            r11 = r9[r11]
            int r12 = r6 >> 8
            r12 = r12 & 255(0xff, float:3.57E-43)
            r12 = r9[r12]
            r13 = 24
            int r12 = OooOoo0(r12, r13)
            r11 = r11 ^ r12
            int r12 = r1 >> 16
            r12 = r12 & 255(0xff, float:3.57E-43)
            r12 = r9[r12]
            r13 = 16
            int r12 = OooOoo0(r12, r13)
            r11 = r11 ^ r12
            int r12 = r8 >> 24
            r12 = r12 & 255(0xff, float:3.57E-43)
            r12 = r9[r12]
            r13 = 8
            int r12 = OooOoo0(r12, r13)
            r11 = r11 ^ r12
            r12 = r5[r2]
            r13 = 1
            r12 = r12[r13]
            r11 = r11 ^ r12
            r12 = r8 & 255(0xff, float:3.57E-43)
            r12 = r9[r12]
            int r13 = r7 >> 8
            r13 = r13 & 255(0xff, float:3.57E-43)
            r13 = r9[r13]
            r14 = 24
            int r13 = OooOoo0(r13, r14)
            r12 = r12 ^ r13
            int r13 = r6 >> 16
            r13 = r13 & 255(0xff, float:3.57E-43)
            r13 = r9[r13]
            r14 = 16
            int r13 = OooOoo0(r13, r14)
            r12 = r12 ^ r13
            int r13 = r1 >> 24
            r13 = r13 & 255(0xff, float:3.57E-43)
            r13 = r9[r13]
            r14 = 8
            int r13 = OooOoo0(r13, r14)
            r12 = r12 ^ r13
            r13 = r5[r2]
            r15 = 2
            r13 = r13[r15]
            r12 = r12 ^ r13
            r1 = r1 & 255(0xff, float:3.57E-43)
            r1 = r9[r1]
            int r8 = r8 >> r14
            r8 = r8 & 255(0xff, float:3.57E-43)
            r8 = r9[r8]
            r13 = 24
            int r8 = OooOoo0(r8, r13)
            r1 = r1 ^ r8
            r8 = 16
            int r7 = r7 >> r8
            r7 = r7 & 255(0xff, float:3.57E-43)
            r7 = r9[r7]
            int r7 = OooOoo0(r7, r8)
            r1 = r1 ^ r7
            int r6 = r6 >> r13
            r6 = r6 & 255(0xff, float:3.57E-43)
            r6 = r9[r6]
            r7 = 8
            int r6 = OooOoo0(r6, r7)
            r1 = r1 ^ r6
            r2 = r5[r2]
            r6 = 3
            r2 = r2[r6]
            r1 = r1 ^ r2
            byte[] r2 = Si
            r6 = r10 & 255(0xff, float:3.57E-43)
            byte r6 = r2[r6]
            r6 = r6 & 255(0xff, float:3.57E-43)
            byte[] r7 = r0.s
            int r8 = r1 >> 8
            r8 = r8 & 255(0xff, float:3.57E-43)
            byte r8 = r7[r8]
            r8 = r8 & 255(0xff, float:3.57E-43)
            r9 = 8
            int r8 = r8 << r9
            r6 = r6 ^ r8
            int r8 = r12 >> 16
            r8 = r8 & 255(0xff, float:3.57E-43)
            byte r8 = r7[r8]
            r8 = r8 & 255(0xff, float:3.57E-43)
            r9 = 16
            int r8 = r8 << r9
            r6 = r6 ^ r8
            int r8 = r11 >> 24
            r8 = r8 & 255(0xff, float:3.57E-43)
            byte r8 = r2[r8]
            r9 = 24
            int r8 = r8 << r9
            r6 = r6 ^ r8
            r8 = 0
            r5 = r5[r8]
            r8 = r5[r8]
            r6 = r6 ^ r8
            r8 = r11 & 255(0xff, float:3.57E-43)
            byte r8 = r7[r8]
            r8 = r8 & 255(0xff, float:3.57E-43)
            int r9 = r10 >> 8
            r9 = r9 & 255(0xff, float:3.57E-43)
            byte r9 = r7[r9]
            r9 = r9 & 255(0xff, float:3.57E-43)
            r13 = 8
            int r9 = r9 << r13
            r8 = r8 ^ r9
            int r9 = r1 >> 16
            r9 = r9 & 255(0xff, float:3.57E-43)
            byte r9 = r2[r9]
            r9 = r9 & 255(0xff, float:3.57E-43)
            r13 = 16
            int r9 = r9 << r13
            r8 = r8 ^ r9
            int r9 = r12 >> 24
            r9 = r9 & 255(0xff, float:3.57E-43)
            byte r9 = r7[r9]
            r13 = 24
            int r9 = r9 << r13
            r8 = r8 ^ r9
            r9 = 1
            r9 = r5[r9]
            r8 = r8 ^ r9
            r9 = r12 & 255(0xff, float:3.57E-43)
            byte r9 = r7[r9]
            r9 = r9 & 255(0xff, float:3.57E-43)
            int r13 = r11 >> 8
            r13 = r13 & 255(0xff, float:3.57E-43)
            byte r13 = r2[r13]
            r13 = r13 & 255(0xff, float:3.57E-43)
            r14 = 8
            int r13 = r13 << r14
            r9 = r9 ^ r13
            int r13 = r10 >> 16
            r13 = r13 & 255(0xff, float:3.57E-43)
            byte r13 = r2[r13]
            r13 = r13 & 255(0xff, float:3.57E-43)
            r14 = 16
            int r13 = r13 << r14
            r9 = r9 ^ r13
            int r13 = r1 >> 24
            r13 = r13 & 255(0xff, float:3.57E-43)
            byte r13 = r7[r13]
            r14 = 24
            int r13 = r13 << r14
            r9 = r9 ^ r13
            r13 = 2
            r13 = r5[r13]
            r9 = r9 ^ r13
            r1 = r1 & 255(0xff, float:3.57E-43)
            byte r1 = r2[r1]
            r1 = r1 & 255(0xff, float:3.57E-43)
            r2 = 8
            int r12 = r12 >> r2
            r12 = r12 & 255(0xff, float:3.57E-43)
            byte r12 = r7[r12]
            r12 = r12 & 255(0xff, float:3.57E-43)
            int r2 = r12 << 8
            r1 = r1 ^ r2
            r2 = 16
            int r11 = r11 >> r2
            r11 = r11 & 255(0xff, float:3.57E-43)
            byte r11 = r7[r11]
            r11 = r11 & 255(0xff, float:3.57E-43)
            int r11 = r11 << r2
            r1 = r1 ^ r11
            r2 = 24
            int r10 = r10 >> r2
            r10 = r10 & 255(0xff, float:3.57E-43)
            byte r7 = r7[r10]
            int r2 = r7 << 24
            r1 = r1 ^ r2
            r2 = 3
            r2 = r5[r2]
            r1 = r1 ^ r2
            oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooOoo(r6, r3, r4)
            int r2 = r3 + 4
            oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooOoo(r8, r2, r4)
            int r2 = r3 + 8
            oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooOoo(r9, r2, r4)
            int r2 = r3 + 12
            oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooOoo(r1, r2, r4)
            goto L_0x0361
        L_0x06ae:
            return r1
        L_0x06af:
            org.bouncycastle.crypto.OutputLengthException r1 = new org.bouncycastle.crypto.OutputLengthException
            java.lang.String r2 = "output buffer too short"
            r1.<init>(r2)
            throw r1
        L_0x06b7:
            org.bouncycastle.crypto.DataLengthException r1 = new org.bouncycastle.crypto.DataLengthException
            java.lang.String r2 = "input buffer too short"
            r1.<init>(r2)
            throw r1
        L_0x06bf:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "AES engine not initialised"
            r1.<init>(r2)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oOO00o0O.C8955HISPj7KHQ7.HISPj7KHQ7(byte[], int, int, byte[]):int");
    }

    public final int Wja3o2vx62() {
        return 16;
    }

    public final void eyd3OXAZgV(boolean z, C8949eyd3OXAZgV eyd3oxazgv) {
        boolean z2 = z;
        C8949eyd3OXAZgV eyd3oxazgv2 = eyd3oxazgv;
        if (eyd3oxazgv2 instanceof C10051OooOOoo) {
            byte[] HISPj7KHQ7 = ((C10051OooOOoo) eyd3oxazgv2).HISPj7KHQ7();
            int length = HISPj7KHQ7.length;
            if (length < 16 || length > 32 || (length & 7) != 0) {
                throw new IllegalArgumentException("Key length not 128/192/256 bits.");
            }
            int i = length >>> 2;
            this.ROUNDS = i + 6;
            int[] iArr = new int[2];
            iArr[1] = 4;
            iArr[0] = i + 7;
            int[][] iArr2 = (int[][]) Array.newInstance(Integer.TYPE, iArr);
            int i2 = 8;
            char c = 3;
            if (i == 4) {
                int Oooo0 = C4651Wja3o2vx62.Oooo0(0, HISPj7KHQ7);
                iArr2[0][0] = Oooo0;
                int Oooo02 = C4651Wja3o2vx62.Oooo0(4, HISPj7KHQ7);
                iArr2[0][1] = Oooo02;
                int i3 = 8;
                int Oooo03 = C4651Wja3o2vx62.Oooo0(8, HISPj7KHQ7);
                iArr2[0][2] = Oooo03;
                int Oooo04 = C4651Wja3o2vx62.Oooo0(12, HISPj7KHQ7);
                iArr2[0][3] = Oooo04;
                int i4 = 1;
                while (i4 <= 10) {
                    Oooo0 ^= OooOoo(OooOoo0(Oooo04, i3)) ^ rcon[i4 - 1];
                    int[] iArr3 = iArr2[i4];
                    iArr3[0] = Oooo0;
                    Oooo02 ^= Oooo0;
                    iArr3[1] = Oooo02;
                    Oooo03 ^= Oooo02;
                    iArr3[2] = Oooo03;
                    Oooo04 ^= Oooo03;
                    iArr3[3] = Oooo04;
                    i4++;
                    i3 = 8;
                }
            } else if (i == 6) {
                int Oooo05 = C4651Wja3o2vx62.Oooo0(0, HISPj7KHQ7);
                iArr2[0][0] = Oooo05;
                int Oooo06 = C4651Wja3o2vx62.Oooo0(4, HISPj7KHQ7);
                iArr2[0][1] = Oooo06;
                int Oooo07 = C4651Wja3o2vx62.Oooo0(8, HISPj7KHQ7);
                iArr2[0][2] = Oooo07;
                int Oooo08 = C4651Wja3o2vx62.Oooo0(12, HISPj7KHQ7);
                iArr2[0][3] = Oooo08;
                int Oooo09 = C4651Wja3o2vx62.Oooo0(16, HISPj7KHQ7);
                int Oooo010 = C4651Wja3o2vx62.Oooo0(20, HISPj7KHQ7);
                int i5 = 1;
                int i6 = 1;
                while (true) {
                    int[] iArr4 = iArr2[i5];
                    iArr4[0] = Oooo09;
                    iArr4[1] = Oooo010;
                    int OooOoo = Oooo05 ^ (OooOoo(OooOoo0(Oooo010, 8)) ^ i6);
                    int[] iArr5 = iArr2[i5];
                    iArr5[2] = OooOoo;
                    int i7 = Oooo06 ^ OooOoo;
                    iArr5[3] = i7;
                    int i8 = Oooo07 ^ i7;
                    int[] iArr6 = iArr2[i5 + 1];
                    iArr6[0] = i8;
                    int i9 = Oooo08 ^ i8;
                    iArr6[1] = i9;
                    int i10 = Oooo09 ^ i9;
                    iArr6[2] = i10;
                    int i11 = Oooo010 ^ i10;
                    iArr6[3] = i11;
                    i6 <<= 2;
                    Oooo05 = OooOoo ^ (OooOoo(OooOoo0(i11, 8)) ^ (i6 << 1));
                    int[] iArr7 = iArr2[i5 + 2];
                    iArr7[0] = Oooo05;
                    Oooo06 = i7 ^ Oooo05;
                    iArr7[1] = Oooo06;
                    Oooo07 = i8 ^ Oooo06;
                    iArr7[2] = Oooo07;
                    Oooo08 = i9 ^ Oooo07;
                    iArr7[3] = Oooo08;
                    i5 += 3;
                    if (i5 >= 13) {
                        break;
                    }
                    Oooo09 = i10 ^ Oooo08;
                    Oooo010 = i11 ^ Oooo09;
                }
            } else if (i == 8) {
                int Oooo011 = C4651Wja3o2vx62.Oooo0(0, HISPj7KHQ7);
                iArr2[0][0] = Oooo011;
                int Oooo012 = C4651Wja3o2vx62.Oooo0(4, HISPj7KHQ7);
                iArr2[0][1] = Oooo012;
                int Oooo013 = C4651Wja3o2vx62.Oooo0(8, HISPj7KHQ7);
                iArr2[0][2] = Oooo013;
                int Oooo014 = C4651Wja3o2vx62.Oooo0(12, HISPj7KHQ7);
                iArr2[0][3] = Oooo014;
                int Oooo015 = C4651Wja3o2vx62.Oooo0(16, HISPj7KHQ7);
                iArr2[1][0] = Oooo015;
                int Oooo016 = C4651Wja3o2vx62.Oooo0(20, HISPj7KHQ7);
                iArr2[1][1] = Oooo016;
                int Oooo017 = C4651Wja3o2vx62.Oooo0(24, HISPj7KHQ7);
                iArr2[1][2] = Oooo017;
                int Oooo018 = C4651Wja3o2vx62.Oooo0(28, HISPj7KHQ7);
                iArr2[1][3] = Oooo018;
                int i12 = 2;
                int i13 = 1;
                while (true) {
                    int OooOoo2 = OooOoo(OooOoo0(Oooo018, i2)) ^ i13;
                    i13 <<= 1;
                    Oooo011 ^= OooOoo2;
                    int[] iArr8 = iArr2[i12];
                    iArr8[0] = Oooo011;
                    Oooo012 ^= Oooo011;
                    iArr8[1] = Oooo012;
                    Oooo013 ^= Oooo012;
                    iArr8[2] = Oooo013;
                    Oooo014 ^= Oooo013;
                    iArr8[c] = Oooo014;
                    int i14 = i12 + 1;
                    if (i14 >= 15) {
                        break;
                    }
                    Oooo015 ^= OooOoo(Oooo014);
                    int[] iArr9 = iArr2[i14];
                    iArr9[0] = Oooo015;
                    Oooo016 ^= Oooo015;
                    iArr9[1] = Oooo016;
                    Oooo017 ^= Oooo016;
                    iArr9[2] = Oooo017;
                    Oooo018 ^= Oooo017;
                    iArr9[3] = Oooo018;
                    i12 += 2;
                    i2 = 8;
                    c = 3;
                }
            } else {
                throw new IllegalStateException("Should never get here");
            }
            if (!z2) {
                for (int i15 = 1; i15 < this.ROUNDS; i15++) {
                    for (int i16 = 0; i16 < 4; i16++) {
                        int[] iArr10 = iArr2[i15];
                        int i17 = iArr10[i16];
                        int OooOoo0 = OooOoo0(i17, 8) ^ i17;
                        int i18 = i17 ^ (((m2 & OooOoo0) << 1) ^ (((m1 & OooOoo0) >>> 7) * 27));
                        int i19 = m4 & i18;
                        int i20 = i19 ^ (i19 >>> 1);
                        int i21 = OooOoo0 ^ ((((m5 & i18) << 2) ^ (i20 >>> 2)) ^ (i20 >>> 5));
                        iArr10[i16] = i18 ^ (i21 ^ OooOoo0(i21, 16));
                    }
                }
            }
            this.WorkingKey = iArr2;
            this.forEncryption = z2;
            if (z2) {
                this.s = C3607eyd3OXAZgV.OooO0o(S);
            } else {
                this.s = C3607eyd3OXAZgV.OooO0o(Si);
            }
            int[][] iArr11 = this.WorkingKey;
            new C8954HISPj7KHQ7(iArr11 == null ? 256 : (iArr11.length - 7) << 5, eyd3oxazgv2, z2 ? CryptoServicePurpose.ENCRYPTION : CryptoServicePurpose.DECRYPTION);
            C8944OyIbF7L6XB.HISPj7KHQ7();
            return;
        }
        throw new IllegalArgumentException("invalid parameter passed to AES init - ".concat(eyd3oxazgv.getClass().getName()));
    }

    public final void reset() {
    }
}
