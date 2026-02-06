package oOOO0O0O.o0Oo0Oo;

import android.graphics.Color;
import android.text.TextUtils;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.ironsource.d9;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0Ooo0oO.C5362HISPj7KHQ7;

public abstract class BsUTWEAMAI {
    private static final Map<String, Integer> COLOR_MAP;
    private static final String RGB = "rgb";
    private static final String RGBA = "rgba";
    private static final Pattern RGBA_PATTERN_FLOAT_ALPHA = Pattern.compile("^rgba\\((\\d{1,3}),(\\d{1,3}),(\\d{1,3}),(\\d*\\.?\\d*?)\\)$");
    private static final Pattern RGBA_PATTERN_INT_ALPHA = Pattern.compile("^rgba\\((\\d{1,3}),(\\d{1,3}),(\\d{1,3}),(\\d{1,3})\\)$");
    private static final Pattern RGB_PATTERN = Pattern.compile("^rgb\\((\\d{1,3}),(\\d{1,3}),(\\d{1,3})\\)$");

    static {
        HashMap hashMap = new HashMap();
        COLOR_MAP = hashMap;
        OooOOO0.OooOO0O(-984833, hashMap, "aliceblue", -332841, "antiquewhite");
        OooOOO0.OooOOoo(hashMap, "aqua", -16711681, -8388652, "aquamarine");
        OooOOO0.OooOO0O(-983041, hashMap, "azure", -657956, "beige");
        OooOOO0.OooOO0O(-6972, hashMap, "bisque", -16777216, "black");
        OooOOO0.OooOO0O(-5171, hashMap, "blanchedalmond", -16776961, "blue");
        OooOOO0.OooOO0O(-7722014, hashMap, "blueviolet", -5952982, "brown");
        OooOOO0.OooOO0O(-2180985, hashMap, "burlywood", -10510688, "cadetblue");
        OooOOO0.OooOO0O(-8388864, hashMap, "chartreuse", -2987746, "chocolate");
        OooOOO0.OooOO0O(-32944, hashMap, "coral", -10185235, "cornflowerblue");
        OooOOO0.OooOO0O(-1828, hashMap, "cornsilk", -2354116, "crimson");
        OooOOO0.OooOOoo(hashMap, "cyan", -16711681, -16777077, "darkblue");
        OooOOO0.OooOO0O(-16741493, hashMap, "darkcyan", -4684277, "darkgoldenrod");
        OooOOO0.OooOOoo(hashMap, "darkgray", -5658199, -16751616, "darkgreen");
        OooOOO0.OooOOoo(hashMap, "darkgrey", -5658199, -4343957, "darkkhaki");
        OooOOO0.OooOO0O(-7667573, hashMap, "darkmagenta", -11179217, "darkolivegreen");
        OooOOO0.OooOO0O(-29696, hashMap, "darkorange", -6737204, "darkorchid");
        OooOOO0.OooOO0O(-7667712, hashMap, "darkred", -1468806, "darksalmon");
        OooOOO0.OooOO0O(-7357297, hashMap, "darkseagreen", -12042869, "darkslateblue");
        hashMap.put("darkslategray", -13676721);
        hashMap.put("darkslategrey", -13676721);
        OooOOO0.OooOOoo(hashMap, "darkturquoise", -16724271, -7077677, "darkviolet");
        OooOOO0.OooOO0O(-60269, hashMap, "deeppink", -16728065, "deepskyblue");
        hashMap.put("dimgray", -9868951);
        hashMap.put("dimgrey", -9868951);
        OooOOO0.OooOOoo(hashMap, "dodgerblue", -14774017, -5103070, "firebrick");
        OooOOO0.OooOO0O(-1296, hashMap, "floralwhite", -14513374, "forestgreen");
        OooOOO0.OooOOoo(hashMap, "fuchsia", -65281, -2302756, "gainsboro");
        OooOOO0.OooOO0O(-460545, hashMap, "ghostwhite", -10496, "gold");
        hashMap.put("goldenrod", -2448096);
        hashMap.put("gray", -8355712);
        OooOOO0.OooOO0O(-16744448, hashMap, "green", -5374161, "greenyellow");
        OooOOO0.OooOOoo(hashMap, "grey", -8355712, -983056, "honeydew");
        OooOOO0.OooOO0O(-38476, hashMap, "hotpink", -3318692, "indianred");
        OooOOO0.OooOO0O(-11861886, hashMap, "indigo", -16, "ivory");
        OooOOO0.OooOO0O(-989556, hashMap, "khaki", -1644806, "lavender");
        OooOOO0.OooOO0O(-3851, hashMap, "lavenderblush", -8586240, "lawngreen");
        OooOOO0.OooOO0O(-1331, hashMap, "lemonchiffon", -5383962, "lightblue");
        OooOOO0.OooOO0O(-1015680, hashMap, "lightcoral", -2031617, "lightcyan");
        hashMap.put("lightgoldenrodyellow", -329006);
        hashMap.put("lightgray", -2894893);
        hashMap.put("lightgreen", -7278960);
        hashMap.put("lightgrey", -2894893);
        OooOOO0.OooOO0O(-18751, hashMap, "lightpink", -24454, "lightsalmon");
        OooOOO0.OooOO0O(-14634326, hashMap, "lightseagreen", -7876870, "lightskyblue");
        hashMap.put("lightslategray", -8943463);
        hashMap.put("lightslategrey", -8943463);
        OooOOO0.OooOOoo(hashMap, "lightsteelblue", -5192482, -32, "lightyellow");
        OooOOO0.OooOO0O(-16711936, hashMap, "lime", -13447886, "limegreen");
        hashMap.put("linen", -331546);
        hashMap.put("magenta", -65281);
        OooOOO0.OooOO0O(-8388608, hashMap, "maroon", -10039894, "mediumaquamarine");
        OooOOO0.OooOO0O(-16777011, hashMap, "mediumblue", -4565549, "mediumorchid");
        OooOOO0.OooOO0O(-7114533, hashMap, "mediumpurple", -12799119, "mediumseagreen");
        OooOOO0.OooOO0O(-8689426, hashMap, "mediumslateblue", -16713062, "mediumspringgreen");
        OooOOO0.OooOO0O(-12004916, hashMap, "mediumturquoise", -3730043, "mediumvioletred");
        OooOOO0.OooOO0O(-15132304, hashMap, "midnightblue", -655366, "mintcream");
        OooOOO0.OooOO0O(-6943, hashMap, "mistyrose", -6987, "moccasin");
        OooOOO0.OooOO0O(-8531, hashMap, "navajowhite", -16777088, "navy");
        OooOOO0.OooOO0O(-133658, hashMap, "oldlace", -8355840, "olive");
        OooOOO0.OooOO0O(-9728477, hashMap, "olivedrab", -23296, "orange");
        OooOOO0.OooOO0O(-47872, hashMap, "orangered", -2461482, "orchid");
        OooOOO0.OooOO0O(-1120086, hashMap, "palegoldenrod", -6751336, "palegreen");
        OooOOO0.OooOO0O(-5247250, hashMap, "paleturquoise", -2396013, "palevioletred");
        OooOOO0.OooOO0O(-4139, hashMap, "papayawhip", -9543, "peachpuff");
        OooOOO0.OooOO0O(-3308225, hashMap, "peru", -16181, "pink");
        OooOOO0.OooOO0O(-2252579, hashMap, "plum", -5185306, "powderblue");
        OooOOO0.OooOO0O(-8388480, hashMap, "purple", -10079335, "rebeccapurple");
        OooOOO0.OooOO0O(-65536, hashMap, "red", -4419697, "rosybrown");
        OooOOO0.OooOO0O(-12490271, hashMap, "royalblue", -7650029, "saddlebrown");
        OooOOO0.OooOO0O(-360334, hashMap, "salmon", -744352, "sandybrown");
        OooOOO0.OooOO0O(-13726889, hashMap, "seagreen", -2578, "seashell");
        OooOOO0.OooOO0O(-6270419, hashMap, "sienna", -4144960, "silver");
        OooOOO0.OooOO0O(-7876885, hashMap, "skyblue", -9807155, "slateblue");
        hashMap.put("slategray", -9404272);
        hashMap.put("slategrey", -9404272);
        OooOOO0.OooOOoo(hashMap, "snow", -1286, -16711809, "springgreen");
        OooOOO0.OooOO0O(-12156236, hashMap, "steelblue", -2968436, "tan");
        OooOOO0.OooOO0O(-16744320, hashMap, "teal", -2572328, "thistle");
        OooOOO0.OooOO0O(-40121, hashMap, "tomato", 0, d9.h.T);
        OooOOO0.OooOO0O(-12525360, hashMap, "turquoise", -1146130, "violet");
        OooOOO0.OooOO0O(-663885, hashMap, "wheat", -1, "white");
        OooOOO0.OooOO0O(-657931, hashMap, "whitesmoke", -256, "yellow");
        hashMap.put("yellowgreen", -6632142);
    }

    public static int HISPj7KHQ7(String str, boolean z) {
        int i;
        C3607eyd3OXAZgV.OooO00o(!TextUtils.isEmpty(str));
        String replace = str.replace(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR, "");
        if (replace.charAt(0) == '#') {
            int parseLong = (int) Long.parseLong(replace.substring(1), 16);
            if (replace.length() == 7) {
                return -16777216 | parseLong;
            }
            if (replace.length() == 9) {
                return ((parseLong & 255) << 24) | (parseLong >>> 8);
            }
            throw new IllegalArgumentException();
        }
        if (replace.startsWith(RGBA)) {
            Matcher matcher = (z ? RGBA_PATTERN_FLOAT_ALPHA : RGBA_PATTERN_INT_ALPHA).matcher(replace);
            if (matcher.matches()) {
                if (z) {
                    String group = matcher.group(4);
                    group.getClass();
                    i = (int) (Float.parseFloat(group) * 255.0f);
                } else {
                    String group2 = matcher.group(4);
                    group2.getClass();
                    i = Integer.parseInt(group2, 10);
                }
                String group3 = matcher.group(1);
                group3.getClass();
                int parseInt = Integer.parseInt(group3, 10);
                String group4 = matcher.group(2);
                group4.getClass();
                int parseInt2 = Integer.parseInt(group4, 10);
                String group5 = matcher.group(3);
                group5.getClass();
                return Color.argb(i, parseInt, parseInt2, Integer.parseInt(group5, 10));
            }
        } else if (replace.startsWith(RGB)) {
            Matcher matcher2 = RGB_PATTERN.matcher(replace);
            if (matcher2.matches()) {
                String group6 = matcher2.group(1);
                group6.getClass();
                int parseInt3 = Integer.parseInt(group6, 10);
                String group7 = matcher2.group(2);
                group7.getClass();
                int parseInt4 = Integer.parseInt(group7, 10);
                String group8 = matcher2.group(3);
                group8.getClass();
                return Color.rgb(parseInt3, parseInt4, Integer.parseInt(group8, 10));
            }
        } else {
            Integer num = COLOR_MAP.get(C5362HISPj7KHQ7.eyd3OXAZgV(replace));
            if (num != null) {
                return num.intValue();
            }
        }
        throw new IllegalArgumentException();
    }
}
