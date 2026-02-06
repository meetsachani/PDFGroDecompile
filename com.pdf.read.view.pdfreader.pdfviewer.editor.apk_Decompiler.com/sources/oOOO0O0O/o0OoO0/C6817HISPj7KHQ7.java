package oOOO0O0O.o0ooo0;

import com.facebook.AuthenticationTokenClaims;
import com.facebook.appevents.UserDataStore;
import com.ironsource.dc;
import com.ironsource.ne;
import java.util.HashMap;
import java.util.Map;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0ooo0.HISPj7KHQ7  reason: case insensitive filesystem */
public abstract class C6817HISPj7KHQ7 {
    private static final Map<String, Character> MAP;

    static {
        HashMap hashMap = new HashMap();
        MAP = hashMap;
        C5436HISPj7KHQ7.OooO0OO(160, hashMap, "nbsp", 161, "iexcl");
        C5436HISPj7KHQ7.OooO0OO(162, hashMap, "cent", 163, "pound");
        C5436HISPj7KHQ7.OooO0OO(164, hashMap, "curren", 165, "yen");
        C5436HISPj7KHQ7.OooO0OO(166, hashMap, "brvbar", 167, "sect");
        C5436HISPj7KHQ7.OooO0OO(168, hashMap, "uml", 169, "copy");
        C5436HISPj7KHQ7.OooO0OO(170, hashMap, "ordf", 171, "laquo");
        C5436HISPj7KHQ7.OooO0OO(172, hashMap, "not", 173, "shy");
        C5436HISPj7KHQ7.OooO0OO(174, hashMap, "reg", 175, "macr");
        C5436HISPj7KHQ7.OooO0OO(176, hashMap, "deg", 177, "plusmn");
        C5436HISPj7KHQ7.OooO0OO(178, hashMap, "sup2", 179, "sup3");
        C5436HISPj7KHQ7.OooO0OO(180, hashMap, "acute", 181, "micro");
        C5436HISPj7KHQ7.OooO0OO(182, hashMap, "para", 183, "middot");
        C5436HISPj7KHQ7.OooO0OO(184, hashMap, "cedil", 185, "sup1");
        C5436HISPj7KHQ7.OooO0OO(186, hashMap, "ordm", 187, "raquo");
        C5436HISPj7KHQ7.OooO0OO(188, hashMap, "frac14", 189, "frac12");
        C5436HISPj7KHQ7.OooO0OO(190, hashMap, "frac34", 191, "iquest");
        C5436HISPj7KHQ7.OooO0OO(192, hashMap, "Agrave", 193, "Aacute");
        C5436HISPj7KHQ7.OooO0OO(194, hashMap, "Acirc", 195, "Atilde");
        C5436HISPj7KHQ7.OooO0OO(196, hashMap, "Auml", 197, "Aring");
        C5436HISPj7KHQ7.OooO0OO(198, hashMap, "AElig", 199, "Ccedil");
        C5436HISPj7KHQ7.OooO0OO(200, hashMap, "Egrave", 201, "Eacute");
        C5436HISPj7KHQ7.OooO0OO(202, hashMap, "Ecirc", 203, "Euml");
        C5436HISPj7KHQ7.OooO0OO(204, hashMap, "Igrave", 205, "Iacute");
        C5436HISPj7KHQ7.OooO0OO(206, hashMap, "Icirc", 207, "Iuml");
        C5436HISPj7KHQ7.OooO0OO(208, hashMap, "ETH", 209, "Ntilde");
        C5436HISPj7KHQ7.OooO0OO(210, hashMap, "Ograve", 211, "Oacute");
        C5436HISPj7KHQ7.OooO0OO(212, hashMap, "Ocirc", 213, "Otilde");
        C5436HISPj7KHQ7.OooO0OO(214, hashMap, "Ouml", 215, "times");
        C5436HISPj7KHQ7.OooO0OO(216, hashMap, "Oslash", 217, "Ugrave");
        C5436HISPj7KHQ7.OooO0OO(218, hashMap, "Uacute", 219, "Ucirc");
        C5436HISPj7KHQ7.OooO0OO(220, hashMap, "Uuml", 221, "Yacute");
        C5436HISPj7KHQ7.OooO0OO(222, hashMap, "THORN", 223, "szlig");
        C5436HISPj7KHQ7.OooO0OO(224, hashMap, "agrave", 225, "aacute");
        C5436HISPj7KHQ7.OooO0OO(226, hashMap, "acirc", 227, "atilde");
        C5436HISPj7KHQ7.OooO0OO(228, hashMap, "auml", 229, "aring");
        C5436HISPj7KHQ7.OooO0OO(230, hashMap, "aelig", 231, "ccedil");
        C5436HISPj7KHQ7.OooO0OO(232, hashMap, "egrave", 233, "eacute");
        C5436HISPj7KHQ7.OooO0OO(234, hashMap, "ecirc", 235, "euml");
        C5436HISPj7KHQ7.OooO0OO(236, hashMap, "igrave", 237, "iacute");
        C5436HISPj7KHQ7.OooO0OO(238, hashMap, "icirc", 239, "iuml");
        C5436HISPj7KHQ7.OooO0OO(240, hashMap, "eth", 241, "ntilde");
        C5436HISPj7KHQ7.OooO0OO(242, hashMap, "ograve", 243, "oacute");
        C5436HISPj7KHQ7.OooO0OO(244, hashMap, "ocirc", 245, "otilde");
        C5436HISPj7KHQ7.OooO0OO(246, hashMap, "ouml", 247, "divide");
        C5436HISPj7KHQ7.OooO0OO(248, hashMap, "oslash", 249, "ugrave");
        C5436HISPj7KHQ7.OooO0OO(250, hashMap, "uacute", 251, "ucirc");
        C5436HISPj7KHQ7.OooO0OO(252, hashMap, "uuml", 253, "yacute");
        C5436HISPj7KHQ7.OooO0OO(254, hashMap, "thorn", 255, "yuml");
        C5436HISPj7KHQ7.OooO0OO(402, hashMap, "fnof", 913, "Alpha");
        C5436HISPj7KHQ7.OooO0OO(914, hashMap, "Beta", 915, "Gamma");
        C5436HISPj7KHQ7.OooO0OO(916, hashMap, "Delta", 917, "Epsilon");
        C5436HISPj7KHQ7.OooO0OO(918, hashMap, "Zeta", 919, "Eta");
        C5436HISPj7KHQ7.OooO0OO(920, hashMap, "Theta", 921, "Iota");
        C5436HISPj7KHQ7.OooO0OO(922, hashMap, "Kappa", 923, "Lambda");
        C5436HISPj7KHQ7.OooO0OO(924, hashMap, "Mu", 925, "Nu");
        C5436HISPj7KHQ7.OooO0OO(926, hashMap, "Xi", 927, "Omicron");
        C5436HISPj7KHQ7.OooO0OO(928, hashMap, "Pi", 929, "Rho");
        C5436HISPj7KHQ7.OooO0OO(931, hashMap, "Sigma", 932, "Tau");
        C5436HISPj7KHQ7.OooO0OO(933, hashMap, "Upsilon", 934, "Phi");
        C5436HISPj7KHQ7.OooO0OO(935, hashMap, "Chi", 936, "Psi");
        C5436HISPj7KHQ7.OooO0OO(937, hashMap, "Omega", 945, "alpha");
        C5436HISPj7KHQ7.OooO0OO(946, hashMap, "beta", 947, "gamma");
        C5436HISPj7KHQ7.OooO0OO(948, hashMap, "delta", 949, "epsilon");
        C5436HISPj7KHQ7.OooO0OO(950, hashMap, "zeta", 951, "eta");
        C5436HISPj7KHQ7.OooO0OO(952, hashMap, "theta", 953, "iota");
        C5436HISPj7KHQ7.OooO0OO(954, hashMap, "kappa", 955, "lambda");
        C5436HISPj7KHQ7.OooO0OO(956, hashMap, "mu", 957, "nu");
        C5436HISPj7KHQ7.OooO0OO(958, hashMap, "xi", 959, "omicron");
        C5436HISPj7KHQ7.OooO0OO(960, hashMap, "pi", 961, "rho");
        C5436HISPj7KHQ7.OooO0OO(962, hashMap, "sigmaf", 963, "sigma");
        C5436HISPj7KHQ7.OooO0OO(964, hashMap, "tau", 965, "upsilon");
        C5436HISPj7KHQ7.OooO0OO(966, hashMap, "phi", 967, "chi");
        C5436HISPj7KHQ7.OooO0OO(968, hashMap, "psi", 969, "omega");
        C5436HISPj7KHQ7.OooO0OO(977, hashMap, "thetasym", 978, "upsih");
        C5436HISPj7KHQ7.OooO0OO(982, hashMap, "piv", 8226, "bull");
        C5436HISPj7KHQ7.OooO0OO(8230, hashMap, "hellip", 8242, "prime");
        C5436HISPj7KHQ7.OooO0OO(8243, hashMap, "Prime", 8254, "oline");
        C5436HISPj7KHQ7.OooO0OO(8260, hashMap, "frasl", 8472, "weierp");
        C5436HISPj7KHQ7.OooO0OO(8465, hashMap, "image", 8476, "real");
        C5436HISPj7KHQ7.OooO0OO(8482, hashMap, "trade", 8501, "alefsym");
        C5436HISPj7KHQ7.OooO0OO(8592, hashMap, "larr", 8593, "uarr");
        C5436HISPj7KHQ7.OooO0OO(8594, hashMap, "rarr", 8595, "darr");
        C5436HISPj7KHQ7.OooO0OO(8596, hashMap, "harr", 8629, "crarr");
        C5436HISPj7KHQ7.OooO0OO(8656, hashMap, "lArr", 8657, "uArr");
        C5436HISPj7KHQ7.OooO0OO(8658, hashMap, "rArr", 8659, "dArr");
        C5436HISPj7KHQ7.OooO0OO(8660, hashMap, "hArr", 8704, "forall");
        C5436HISPj7KHQ7.OooO0OO(8706, hashMap, "part", 8707, "exist");
        C5436HISPj7KHQ7.OooO0OO(8709, hashMap, "empty", 8711, "nabla");
        C5436HISPj7KHQ7.OooO0OO(8712, hashMap, "isin", 8713, "notin");
        C5436HISPj7KHQ7.OooO0OO(8715, hashMap, "ni", 8719, dc.t);
        C5436HISPj7KHQ7.OooO0OO(8721, hashMap, "sum", 8722, "minus");
        C5436HISPj7KHQ7.OooO0OO(8727, hashMap, "lowast", 8730, "radic");
        C5436HISPj7KHQ7.OooO0OO(8733, hashMap, "prop", 8734, "infin");
        C5436HISPj7KHQ7.OooO0OO(8736, hashMap, "ang", 8743, "and");
        C5436HISPj7KHQ7.OooO0OO(8744, hashMap, "or", 8745, "cap");
        C5436HISPj7KHQ7.OooO0OO(8746, hashMap, "cup", 8747, "int");
        C5436HISPj7KHQ7.OooO0OO(8756, hashMap, "there4", 8764, "sim");
        C5436HISPj7KHQ7.OooO0OO(8773, hashMap, "cong", 8776, "asymp");
        C5436HISPj7KHQ7.OooO0OO(8800, hashMap, "ne", 8801, "equiv");
        C5436HISPj7KHQ7.OooO0OO(8804, hashMap, "le", 8805, UserDataStore.GENDER);
        C5436HISPj7KHQ7.OooO0OO(8834, hashMap, AuthenticationTokenClaims.JSON_KEY_SUB, 8835, "sup");
        C5436HISPj7KHQ7.OooO0OO(8836, hashMap, "nsub", 8838, "sube");
        C5436HISPj7KHQ7.OooO0OO(8839, hashMap, "supe", 8853, "oplus");
        C5436HISPj7KHQ7.OooO0OO(8855, hashMap, "otimes", 8869, "perp");
        C5436HISPj7KHQ7.OooO0OO(8901, hashMap, "sdot", 8968, "lceil");
        C5436HISPj7KHQ7.OooO0OO(8969, hashMap, "rceil", 8970, "lfloor");
        C5436HISPj7KHQ7.OooO0OO(8971, hashMap, "rfloor", 9001, ne.q);
        C5436HISPj7KHQ7.OooO0OO(9002, hashMap, "rang", 9674, "loz");
        C5436HISPj7KHQ7.OooO0OO(9824, hashMap, "spades", 9827, "clubs");
        C5436HISPj7KHQ7.OooO0OO(9829, hashMap, "hearts", 9830, "diams");
        C5436HISPj7KHQ7.OooO0OO('\"', hashMap, "quot", '&', "amp");
        C5436HISPj7KHQ7.OooO0OO('\'', hashMap, "apos", '<', "lt");
        C5436HISPj7KHQ7.OooO0OO('>', hashMap, "gt", 338, "OElig");
        C5436HISPj7KHQ7.OooO0OO(339, hashMap, "oelig", 352, "Scaron");
        C5436HISPj7KHQ7.OooO0OO(353, hashMap, "scaron", 376, "Yuml");
        C5436HISPj7KHQ7.OooO0OO(710, hashMap, "circ", 732, "tilde");
        C5436HISPj7KHQ7.OooO0OO(8194, hashMap, "ensp", 8195, "emsp");
        C5436HISPj7KHQ7.OooO0OO(8201, hashMap, "thinsp", 8204, "zwnj");
        C5436HISPj7KHQ7.OooO0OO(8205, hashMap, "zwj", 8206, "lrm");
        C5436HISPj7KHQ7.OooO0OO(8207, hashMap, "rlm", 8211, "ndash");
        C5436HISPj7KHQ7.OooO0OO(8212, hashMap, "mdash", 8216, "lsquo");
        C5436HISPj7KHQ7.OooO0OO(8217, hashMap, "rsquo", 8218, "sbquo");
        C5436HISPj7KHQ7.OooO0OO(8220, hashMap, "ldquo", 8221, "rdquo");
        C5436HISPj7KHQ7.OooO0OO(8222, hashMap, "bdquo", 8224, "dagger");
        C5436HISPj7KHQ7.OooO0OO(8225, hashMap, "Dagger", 8240, "permil");
        C5436HISPj7KHQ7.OooO0OO(8249, hashMap, "lsaquo", 8250, "rsaquo");
        hashMap.put("euro", 8364);
    }

    public static char HISPj7KHQ7(String str) {
        if (str.startsWith("#x")) {
            try {
                return (char) Integer.parseInt(str.substring(2), 16);
            } catch (NumberFormatException unused) {
                return 0;
            }
        } else if (str.startsWith("#")) {
            try {
                return (char) Integer.parseInt(str.substring(1));
            } catch (NumberFormatException unused2) {
                return 0;
            }
        } else {
            Character ch = MAP.get(str);
            if (ch == null) {
                return 0;
            }
            return ch.charValue();
        }
    }
}
