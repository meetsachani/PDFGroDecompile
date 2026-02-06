package oOOO0O0O.o0oOo000;

import com.facebook.appevents.UserDataStore;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00O00o.C1947OooOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0Oo0O0.OooO00o;
import oOOO0O0O.o0Oo0O0.OyIbF7L6XB;
import oOOO0O0O.o0Oo0Oo.C4632OooOOOo;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* renamed from: oOOO0O0O.o0oOo000.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C4821BsUTWEAMAI extends OyIbF7L6XB {
    private static final String ATTR_BEGIN = "begin";
    private static final String ATTR_DURATION = "dur";
    private static final String ATTR_END = "end";
    private static final String ATTR_IMAGE = "backgroundImage";
    private static final String ATTR_REGION = "region";
    private static final String ATTR_STYLE = "style";
    private static final Pattern CELL_RESOLUTION = Pattern.compile("^(\\d+) (\\d+)$");
    private static final Pattern CLOCK_TIME = Pattern.compile("^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$");
    private static final C4825eyd3OXAZgV DEFAULT_CELL_RESOLUTION = new C4825eyd3OXAZgV(15);
    private static final C4822DxDJysLV5r DEFAULT_FRAME_AND_TICK_RATE = new C4822DxDJysLV5r(30.0f, 1, 1);
    private static final int DEFAULT_FRAME_RATE = 30;
    private static final Pattern FONT_SIZE = Pattern.compile("^(([0-9]*.)?[0-9]+)(px|em|%)$");
    public static final Pattern HISPj7KHQ7 = Pattern.compile("^([-+]?\\d+\\.?\\d*?)%$");
    private static final Pattern OFFSET_TIME = Pattern.compile("^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$");
    private static final Pattern PIXEL_COORDINATES = Pattern.compile("^(\\d+\\.?\\d*?)px (\\d+\\.?\\d*?)px$");
    private static final String TAG = "TtmlDecoder";
    private static final String TTP = "http://www.w3.org/ns/ttml#parameter";
    public static final Pattern Wja3o2vx62 = Pattern.compile("^(\\d+\\.?\\d*?)% (\\d+\\.?\\d*?)%$");
    private final XmlPullParserFactory xmlParserFactory;

    public C4821BsUTWEAMAI() {
        super(TAG);
        try {
            XmlPullParserFactory newInstance = XmlPullParserFactory.newInstance();
            this.xmlParserFactory = newInstance;
            newInstance.setNamespaceAware(true);
        } catch (XmlPullParserException e) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e);
        }
    }

    public static void OooO00o(String str, OyIbF7L6XB oyIbF7L6XB) {
        Matcher matcher;
        char c = 65535;
        int i = C4650Oooo0o0.HISPj7KHQ7;
        String[] split = str.split("\\s+", -1);
        if (split.length == 1) {
            matcher = FONT_SIZE.matcher(str);
        } else if (split.length == 2) {
            matcher = FONT_SIZE.matcher(split[1]);
            C4632OooOOOo.R7N8DF4OVS(TAG, "Multiple values in fontSize attribute. Picking the second value for vertical font size and ignoring the first.");
        } else {
            throw new SubtitleDecoderException(C2371HISPj7KHQ7.OooO0o0(new StringBuilder("Invalid number of entries for fontSize: "), split.length, "."));
        }
        if (matcher.matches()) {
            String group = matcher.group(3);
            group.getClass();
            switch (group.hashCode()) {
                case 37:
                    if (group.equals("%")) {
                        c = 0;
                        break;
                    }
                    break;
                case 3240:
                    if (group.equals(UserDataStore.EMAIL)) {
                        c = 1;
                        break;
                    }
                    break;
                case 3592:
                    if (group.equals("px")) {
                        c = 2;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    oyIbF7L6XB.OooOOOo(3);
                    break;
                case 1:
                    oyIbF7L6XB.OooOOOo(2);
                    break;
                case 2:
                    oyIbF7L6XB.OooOOOo(1);
                    break;
                default:
                    throw new SubtitleDecoderException(OooOOO0.OooO00o("Invalid unit for fontSize: '", group, "'."));
            }
            String group2 = matcher.group(1);
            group2.getClass();
            oyIbF7L6XB.OooOOOO(Float.parseFloat(group2));
            return;
        }
        throw new SubtitleDecoderException(OooOOO0.OooO00o("Invalid expression for fontSize: '", str, "'."));
    }

    public static C4822DxDJysLV5r OooO0O0(XmlPullParser xmlPullParser) {
        float f;
        String attributeValue = xmlPullParser.getAttributeValue(TTP, "frameRate");
        int parseInt = attributeValue != null ? Integer.parseInt(attributeValue) : 30;
        String attributeValue2 = xmlPullParser.getAttributeValue(TTP, "frameRateMultiplier");
        if (attributeValue2 != null) {
            int i = C4650Oooo0o0.HISPj7KHQ7;
            String[] split = attributeValue2.split(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR, -1);
            if (split.length == 2) {
                f = ((float) Integer.parseInt(split[0])) / ((float) Integer.parseInt(split[1]));
            } else {
                throw new SubtitleDecoderException("frameRateMultiplier doesn't have 2 parts");
            }
        } else {
            f = 1.0f;
        }
        C4822DxDJysLV5r dxDJysLV5r = DEFAULT_FRAME_AND_TICK_RATE;
        int i2 = dxDJysLV5r.Wja3o2vx62;
        String attributeValue3 = xmlPullParser.getAttributeValue(TTP, "subFrameRate");
        if (attributeValue3 != null) {
            i2 = Integer.parseInt(attributeValue3);
        }
        String attributeValue4 = xmlPullParser.getAttributeValue(TTP, "tickRate");
        return new C4822DxDJysLV5r(((float) parseInt) * f, i2, attributeValue4 != null ? Integer.parseInt(attributeValue4) : dxDJysLV5r.eyd3OXAZgV);
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Removed duplicated region for block: B:106:0x0264 A[LOOP:0: B:1:0x000a->B:106:0x0264, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:107:0x0263 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x019c  */
    /* JADX WARNING: Removed duplicated region for block: B:92:0x0223  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void OooO0OO(org.xmlpull.v1.XmlPullParser r20, java.util.HashMap r21, oOOO0O0O.o0oOo000.C4825eyd3OXAZgV r22, oOOO0O0O.o00O00o.C1947OooOO0 r23, java.util.HashMap r24, java.util.HashMap r25) {
        /*
            r0 = r20
            r1 = r21
            r2 = r23
            r3 = 2
            r4 = -1
            r5 = 0
            r6 = 1
        L_0x000a:
            r20.next()
            java.lang.String r7 = "style"
            boolean r8 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.Oooo00o(r0, r7)
            if (r8 == 0) goto L_0x005b
            java.lang.String r7 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooOoO(r0, r7)
            oOOO0O0O.o0oOo000.OyIbF7L6XB r8 = new oOOO0O0O.o0oOo000.OyIbF7L6XB
            r8.<init>()
            oOOO0O0O.o0oOo000.OyIbF7L6XB r8 = OooO0o0(r0, r8)
            if (r7 == 0) goto L_0x004a
            java.lang.String r7 = r7.trim()
            boolean r9 = r7.isEmpty()
            if (r9 == 0) goto L_0x0031
            java.lang.String[] r7 = new java.lang.String[r5]
            goto L_0x0039
        L_0x0031:
            int r9 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.HISPj7KHQ7
            java.lang.String r9 = "\\s+"
            java.lang.String[] r7 = r7.split(r9, r4)
        L_0x0039:
            int r9 = r7.length
            r10 = r5
        L_0x003b:
            if (r10 >= r9) goto L_0x004a
            r11 = r7[r10]
            java.lang.Object r11 = r1.get(r11)
            oOOO0O0O.o0oOo000.OyIbF7L6XB r11 = (oOOO0O0O.o0oOo000.OyIbF7L6XB) r11
            r8.HISPj7KHQ7(r11)
            int r10 = r10 + r6
            goto L_0x003b
        L_0x004a:
            java.lang.String r7 = r8.cWbN6pumKk()
            if (r7 == 0) goto L_0x0053
            r1.put(r7, r8)
        L_0x0053:
            r4 = r22
        L_0x0055:
            r9 = r24
        L_0x0057:
            r11 = r25
            goto L_0x025b
        L_0x005b:
            java.lang.String r7 = "region"
            boolean r7 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.Oooo00o(r0, r7)
            java.lang.String r8 = "id"
            if (r7 == 0) goto L_0x022c
            java.lang.String r10 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooOoO(r0, r8)
            r7 = 0
            if (r10 != 0) goto L_0x0070
        L_0x006c:
            r4 = r22
            goto L_0x0221
        L_0x0070:
            java.lang.String r8 = "origin"
            java.lang.String r8 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooOoO(r0, r8)
            java.lang.String r9 = "TtmlDecoder"
            if (r8 == 0) goto L_0x021a
            java.util.regex.Pattern r11 = Wja3o2vx62
            java.util.regex.Matcher r12 = r11.matcher(r8)
            java.util.regex.Pattern r13 = PIXEL_COORDINATES
            java.util.regex.Matcher r14 = r13.matcher(r8)
            boolean r15 = r12.matches()
            java.lang.String r4 = "Ignoring region with missing tts:extent: "
            java.lang.String r5 = "Ignoring region with malformed origin: "
            r16 = 1120403456(0x42c80000, float:100.0)
            if (r15 == 0) goto L_0x00b6
            java.lang.String r14 = r12.group(r6)     // Catch:{ NumberFormatException -> 0x00ae }
            r14.getClass()     // Catch:{ NumberFormatException -> 0x00ae }
            float r14 = java.lang.Float.parseFloat(r14)     // Catch:{ NumberFormatException -> 0x00ae }
            float r14 = r14 / r16
            java.lang.String r12 = r12.group(r3)     // Catch:{ NumberFormatException -> 0x00ae }
            r12.getClass()     // Catch:{ NumberFormatException -> 0x00ae }
            float r5 = java.lang.Float.parseFloat(r12)     // Catch:{ NumberFormatException -> 0x00ae }
            float r5 = r5 / r16
            r12 = r14
            goto L_0x00e7
        L_0x00ae:
            java.lang.String r4 = r5.concat(r8)
            oOOO0O0O.o0Oo0Oo.C4632OooOOOo.R7N8DF4OVS(r9, r4)
            goto L_0x006c
        L_0x00b6:
            boolean r12 = r14.matches()
            if (r12 == 0) goto L_0x020e
            if (r2 != 0) goto L_0x00c6
            java.lang.String r4 = r4.concat(r8)
            oOOO0O0O.o0Oo0Oo.C4632OooOOOo.R7N8DF4OVS(r9, r4)
            goto L_0x006c
        L_0x00c6:
            java.lang.String r12 = r14.group(r6)     // Catch:{ NumberFormatException -> 0x0204 }
            r12.getClass()     // Catch:{ NumberFormatException -> 0x0204 }
            int r12 = java.lang.Integer.parseInt(r12)     // Catch:{ NumberFormatException -> 0x0204 }
            java.lang.String r14 = r14.group(r3)     // Catch:{ NumberFormatException -> 0x0204 }
            r14.getClass()     // Catch:{ NumberFormatException -> 0x0204 }
            int r14 = java.lang.Integer.parseInt(r14)     // Catch:{ NumberFormatException -> 0x0204 }
            float r12 = (float) r12     // Catch:{ NumberFormatException -> 0x0204 }
            int r15 = r2.HISPj7KHQ7     // Catch:{ NumberFormatException -> 0x0204 }
            float r15 = (float) r15     // Catch:{ NumberFormatException -> 0x0204 }
            float r12 = r12 / r15
            float r14 = (float) r14     // Catch:{ NumberFormatException -> 0x0204 }
            int r5 = r2.Wja3o2vx62     // Catch:{ NumberFormatException -> 0x0204 }
            float r5 = (float) r5
            float r5 = r14 / r5
        L_0x00e7:
            java.lang.String r14 = "extent"
            java.lang.String r14 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooOoO(r0, r14)
            if (r14 == 0) goto L_0x01fc
            java.util.regex.Matcher r11 = r11.matcher(r14)
            java.util.regex.Matcher r13 = r13.matcher(r14)
            boolean r14 = r11.matches()
            java.lang.String r15 = "Ignoring region with malformed extent: "
            if (r14 == 0) goto L_0x0126
            java.lang.String r4 = r11.group(r6)     // Catch:{ NumberFormatException -> 0x011d }
            r4.getClass()     // Catch:{ NumberFormatException -> 0x011d }
            float r4 = java.lang.Float.parseFloat(r4)     // Catch:{ NumberFormatException -> 0x011d }
            float r4 = r4 / r16
            java.lang.String r11 = r11.group(r3)     // Catch:{ NumberFormatException -> 0x011d }
            r11.getClass()     // Catch:{ NumberFormatException -> 0x011d }
            float r7 = java.lang.Float.parseFloat(r11)     // Catch:{ NumberFormatException -> 0x011d }
            float r7 = r7 / r16
            r15 = r4
            r16 = r7
            goto L_0x015a
        L_0x011d:
            java.lang.String r4 = r15.concat(r8)
            oOOO0O0O.o0Oo0Oo.C4632OooOOOo.R7N8DF4OVS(r9, r4)
            goto L_0x006c
        L_0x0126:
            boolean r11 = r13.matches()
            if (r11 == 0) goto L_0x01f0
            if (r2 != 0) goto L_0x0137
            java.lang.String r4 = r4.concat(r8)
            oOOO0O0O.o0Oo0Oo.C4632OooOOOo.R7N8DF4OVS(r9, r4)
            goto L_0x006c
        L_0x0137:
            java.lang.String r4 = r13.group(r6)     // Catch:{ NumberFormatException -> 0x01e6 }
            r4.getClass()     // Catch:{ NumberFormatException -> 0x01e6 }
            int r4 = java.lang.Integer.parseInt(r4)     // Catch:{ NumberFormatException -> 0x01e6 }
            java.lang.String r11 = r13.group(r3)     // Catch:{ NumberFormatException -> 0x01e6 }
            r11.getClass()     // Catch:{ NumberFormatException -> 0x01e6 }
            int r11 = java.lang.Integer.parseInt(r11)     // Catch:{ NumberFormatException -> 0x01e6 }
            float r4 = (float) r4     // Catch:{ NumberFormatException -> 0x01e6 }
            int r13 = r2.HISPj7KHQ7     // Catch:{ NumberFormatException -> 0x01e6 }
            float r13 = (float) r13     // Catch:{ NumberFormatException -> 0x01e6 }
            float r4 = r4 / r13
            float r11 = (float) r11     // Catch:{ NumberFormatException -> 0x01e6 }
            int r7 = r2.Wja3o2vx62     // Catch:{ NumberFormatException -> 0x01e6 }
            float r7 = (float) r7
            float r11 = r11 / r7
            r15 = r4
            r16 = r11
        L_0x015a:
            java.lang.String r4 = "displayAlign"
            java.lang.String r4 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooOoO(r0, r4)
            if (r4 == 0) goto L_0x018a
            java.lang.String r4 = oOOO0O0O.o0Ooo0oO.C5362HISPj7KHQ7.eyd3OXAZgV(r4)
            r4.getClass()
            java.lang.String r7 = "center"
            boolean r7 = r4.equals(r7)
            if (r7 != 0) goto L_0x0180
            java.lang.String r7 = "after"
            boolean r4 = r4.equals(r7)
            if (r4 != 0) goto L_0x017a
            goto L_0x018a
        L_0x017a:
            float r5 = r5 + r16
            r4 = r22
            r14 = r3
            goto L_0x018d
        L_0x0180:
            r4 = 1073741824(0x40000000, float:2.0)
            float r4 = r16 / r4
            float r4 = r4 + r5
            r5 = r4
            r14 = r6
            r4 = r22
            goto L_0x018d
        L_0x018a:
            r4 = r22
            r14 = 0
        L_0x018d:
            int r7 = r4.HISPj7KHQ7
            float r7 = (float) r7
            r8 = 1065353216(0x3f800000, float:1.0)
            float r18 = r8 / r7
            java.lang.String r7 = "writingMode"
            java.lang.String r7 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooOoO(r0, r7)
            if (r7 == 0) goto L_0x01d6
            java.lang.String r7 = oOOO0O0O.o0Ooo0oO.C5362HISPj7KHQ7.eyd3OXAZgV(r7)
            r7.getClass()
            int r8 = r7.hashCode()
            switch(r8) {
                case 3694: goto L_0x01c2;
                case 3553396: goto L_0x01b7;
                case 3553576: goto L_0x01ac;
                default: goto L_0x01aa;
            }
        L_0x01aa:
            r7 = -1
            goto L_0x01cc
        L_0x01ac:
            java.lang.String r8 = "tbrl"
            boolean r7 = r7.equals(r8)
            if (r7 != 0) goto L_0x01b5
            goto L_0x01aa
        L_0x01b5:
            r7 = r3
            goto L_0x01cc
        L_0x01b7:
            java.lang.String r8 = "tblr"
            boolean r7 = r7.equals(r8)
            if (r7 != 0) goto L_0x01c0
            goto L_0x01aa
        L_0x01c0:
            r7 = r6
            goto L_0x01cc
        L_0x01c2:
            java.lang.String r8 = "tb"
            boolean r7 = r7.equals(r8)
            if (r7 != 0) goto L_0x01cb
            goto L_0x01aa
        L_0x01cb:
            r7 = 0
        L_0x01cc:
            switch(r7) {
                case 0: goto L_0x01d3;
                case 1: goto L_0x01d3;
                case 2: goto L_0x01d0;
                default: goto L_0x01cf;
            }
        L_0x01cf:
            goto L_0x01d6
        L_0x01d0:
            r19 = r6
            goto L_0x01da
        L_0x01d3:
            r19 = r3
            goto L_0x01da
        L_0x01d6:
            r7 = -2147483648(0xffffffff80000000, float:-0.0)
            r19 = r7
        L_0x01da:
            oOOO0O0O.o0oOo000.cWbN6pumKk r7 = new oOOO0O0O.o0oOo000.cWbN6pumKk
            r13 = 0
            r17 = 1
            r9 = r7
            r11 = r12
            r12 = r5
            r9.<init>(r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            goto L_0x0221
        L_0x01e6:
            r4 = r22
            java.lang.String r5 = r15.concat(r8)
            oOOO0O0O.o0Oo0Oo.C4632OooOOOo.R7N8DF4OVS(r9, r5)
            goto L_0x0221
        L_0x01f0:
            r4 = r22
            java.lang.String r5 = "Ignoring region with unsupported extent: "
            java.lang.String r5 = r5.concat(r8)
            oOOO0O0O.o0Oo0Oo.C4632OooOOOo.R7N8DF4OVS(r9, r5)
            goto L_0x0221
        L_0x01fc:
            r4 = r22
            java.lang.String r5 = "Ignoring region without an extent"
            oOOO0O0O.o0Oo0Oo.C4632OooOOOo.R7N8DF4OVS(r9, r5)
            goto L_0x0221
        L_0x0204:
            r4 = r22
            java.lang.String r5 = r5.concat(r8)
            oOOO0O0O.o0Oo0Oo.C4632OooOOOo.R7N8DF4OVS(r9, r5)
            goto L_0x0221
        L_0x020e:
            r4 = r22
            java.lang.String r5 = "Ignoring region with unsupported origin: "
            java.lang.String r5 = r5.concat(r8)
            oOOO0O0O.o0Oo0Oo.C4632OooOOOo.R7N8DF4OVS(r9, r5)
            goto L_0x0221
        L_0x021a:
            r4 = r22
            java.lang.String r5 = "Ignoring region without an origin"
            oOOO0O0O.o0Oo0Oo.C4632OooOOOo.R7N8DF4OVS(r9, r5)
        L_0x0221:
            if (r7 == 0) goto L_0x0055
            java.lang.String r5 = r7.HISPj7KHQ7
            r9 = r24
            r9.put(r5, r7)
            goto L_0x0057
        L_0x022c:
            r4 = r22
            r9 = r24
            java.lang.String r5 = "metadata"
            boolean r7 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.Oooo00o(r0, r5)
            if (r7 == 0) goto L_0x0057
        L_0x0238:
            r20.next()
            java.lang.String r7 = "image"
            boolean r7 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.Oooo00o(r0, r7)
            if (r7 == 0) goto L_0x0253
            java.lang.String r7 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooOoO(r0, r8)
            if (r7 == 0) goto L_0x0253
            java.lang.String r10 = r20.nextText()
            r11 = r25
            r11.put(r7, r10)
            goto L_0x0255
        L_0x0253:
            r11 = r25
        L_0x0255:
            boolean r7 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooOooo(r0, r5)
            if (r7 == 0) goto L_0x0238
        L_0x025b:
            java.lang.String r5 = "head"
            boolean r5 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooOooo(r0, r5)
            if (r5 == 0) goto L_0x0264
            return
        L_0x0264:
            r4 = -1
            r5 = 0
            goto L_0x000a
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0oOo000.C4821BsUTWEAMAI.OooO0OO(org.xmlpull.v1.XmlPullParser, java.util.HashMap, oOOO0O0O.o0oOo000.eyd3OXAZgV, oOOO0O0O.o00O00o.OooOO0, java.util.HashMap, java.util.HashMap):void");
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static oOOO0O0O.o0oOo000.R7N8DF4OVS OooO0Oo(org.xmlpull.v1.XmlPullParser r21, oOOO0O0O.o0oOo000.R7N8DF4OVS r22, java.util.HashMap r23, oOOO0O0O.o0oOo000.C4822DxDJysLV5r r24) {
        /*
            r0 = r21
            r11 = r22
            r1 = r24
            r2 = -1
            r3 = 1
            int r4 = r21.getAttributeCount()
            r5 = 0
            oOOO0O0O.o0oOo000.OyIbF7L6XB r7 = OooO0o0(r0, r5)
            java.lang.String r6 = ""
            r10 = 0
            r12 = r5
            r14 = r12
            r13 = r6
            r5 = r10
            r15 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r17 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r19 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
        L_0x0027:
            if (r5 >= r4) goto L_0x00c6
            java.lang.String r6 = r0.getAttributeName(r5)
            java.lang.String r8 = r0.getAttributeValue(r5)
            r6.getClass()
            int r9 = r6.hashCode()
            switch(r9) {
                case -934795532: goto L_0x0074;
                case 99841: goto L_0x0069;
                case 100571: goto L_0x005e;
                case 93616297: goto L_0x0053;
                case 109780401: goto L_0x0048;
                case 1292595405: goto L_0x003d;
                default: goto L_0x003b;
            }
        L_0x003b:
            r6 = r2
            goto L_0x007e
        L_0x003d:
            java.lang.String r9 = "backgroundImage"
            boolean r6 = r6.equals(r9)
            if (r6 != 0) goto L_0x0046
            goto L_0x003b
        L_0x0046:
            r6 = 5
            goto L_0x007e
        L_0x0048:
            java.lang.String r9 = "style"
            boolean r6 = r6.equals(r9)
            if (r6 != 0) goto L_0x0051
            goto L_0x003b
        L_0x0051:
            r6 = 4
            goto L_0x007e
        L_0x0053:
            java.lang.String r9 = "begin"
            boolean r6 = r6.equals(r9)
            if (r6 != 0) goto L_0x005c
            goto L_0x003b
        L_0x005c:
            r6 = 3
            goto L_0x007e
        L_0x005e:
            java.lang.String r9 = "end"
            boolean r6 = r6.equals(r9)
            if (r6 != 0) goto L_0x0067
            goto L_0x003b
        L_0x0067:
            r6 = 2
            goto L_0x007e
        L_0x0069:
            java.lang.String r9 = "dur"
            boolean r6 = r6.equals(r9)
            if (r6 != 0) goto L_0x0072
            goto L_0x003b
        L_0x0072:
            r6 = r3
            goto L_0x007e
        L_0x0074:
            java.lang.String r9 = "region"
            boolean r6 = r6.equals(r9)
            if (r6 != 0) goto L_0x007d
            goto L_0x003b
        L_0x007d:
            r6 = r10
        L_0x007e:
            switch(r6) {
                case 0: goto L_0x00ba;
                case 1: goto L_0x00b5;
                case 2: goto L_0x00b0;
                case 3: goto L_0x00ab;
                case 4: goto L_0x0091;
                case 5: goto L_0x0082;
                default: goto L_0x0081;
            }
        L_0x0081:
            goto L_0x008e
        L_0x0082:
            java.lang.String r6 = "#"
            boolean r6 = r8.startsWith(r6)
            if (r6 == 0) goto L_0x008e
            java.lang.String r14 = r8.substring(r3)
        L_0x008e:
            r6 = r23
            goto L_0x00c3
        L_0x0091:
            java.lang.String r6 = r8.trim()
            boolean r8 = r6.isEmpty()
            if (r8 == 0) goto L_0x009e
            java.lang.String[] r6 = new java.lang.String[r10]
            goto L_0x00a6
        L_0x009e:
            int r8 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.HISPj7KHQ7
            java.lang.String r8 = "\\s+"
            java.lang.String[] r6 = r6.split(r8, r2)
        L_0x00a6:
            int r8 = r6.length
            if (r8 <= 0) goto L_0x008e
            r12 = r6
            goto L_0x008e
        L_0x00ab:
            long r15 = OooO0o(r8, r1)
            goto L_0x008e
        L_0x00b0:
            long r17 = OooO0o(r8, r1)
            goto L_0x008e
        L_0x00b5:
            long r19 = OooO0o(r8, r1)
            goto L_0x008e
        L_0x00ba:
            r6 = r23
            boolean r9 = r6.containsKey(r8)
            if (r9 == 0) goto L_0x00c3
            r13 = r8
        L_0x00c3:
            int r5 = r5 + r3
            goto L_0x0027
        L_0x00c6:
            if (r11 == 0) goto L_0x00df
            long r1 = r11.DxDJysLV5r
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 == 0) goto L_0x00e4
            int r5 = (r15 > r3 ? 1 : (r15 == r3 ? 0 : -1))
            if (r5 == 0) goto L_0x00d8
            long r15 = r15 + r1
        L_0x00d8:
            int r5 = (r17 > r3 ? 1 : (r17 == r3 ? 0 : -1))
            if (r5 == 0) goto L_0x00e4
            long r17 = r17 + r1
            goto L_0x00e4
        L_0x00df:
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
        L_0x00e4:
            int r1 = (r17 > r3 ? 1 : (r17 == r3 ? 0 : -1))
            if (r1 != 0) goto L_0x00fb
            int r1 = (r19 > r3 ? 1 : (r19 == r3 ? 0 : -1))
            if (r1 == 0) goto L_0x00f1
            long r19 = r15 + r19
            r5 = r19
            goto L_0x00fd
        L_0x00f1:
            if (r11 == 0) goto L_0x00fb
            long r1 = r11.BsUTWEAMAI
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 == 0) goto L_0x00fb
            r5 = r1
            goto L_0x00fd
        L_0x00fb:
            r5 = r17
        L_0x00fd:
            java.lang.String r1 = r21.getName()
            oOOO0O0O.o0oOo000.R7N8DF4OVS r17 = new oOOO0O0O.o0oOo000.R7N8DF4OVS
            r2 = 0
            r0 = r17
            r3 = r15
            r8 = r12
            r9 = r13
            r10 = r14
            r11 = r22
            r0.<init>(r1, r2, r3, r5, r7, r8, r9, r10, r11)
            return r17
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0oOo000.C4821BsUTWEAMAI.OooO0Oo(org.xmlpull.v1.XmlPullParser, oOOO0O0O.o0oOo000.R7N8DF4OVS, java.util.HashMap, oOOO0O0O.o0oOo000.DxDJysLV5r):oOOO0O0O.o0oOo000.R7N8DF4OVS");
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x00a9, code lost:
        if (r13.equals("ms") == false) goto L_0x00a1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x00e0, code lost:
        r8 = r8 / r13;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x00e8, code lost:
        r8 = r8 * r13;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static long OooO0o(java.lang.String r13, oOOO0O0O.o0oOo000.C4822DxDJysLV5r r14) {
        /*
            r0 = 4
            r1 = 3
            java.util.regex.Pattern r2 = CLOCK_TIME
            java.util.regex.Matcher r2 = r2.matcher(r13)
            boolean r3 = r2.matches()
            r4 = 4696837146684686336(0x412e848000000000, double:1000000.0)
            r6 = 2
            r7 = 1
            if (r3 == 0) goto L_0x007b
            java.lang.String r13 = r2.group(r7)
            r13.getClass()
            long r7 = java.lang.Long.parseLong(r13)
            r9 = 3600(0xe10, double:1.7786E-320)
            long r7 = r7 * r9
            double r7 = (double) r7
            java.lang.String r13 = r2.group(r6)
            r13.getClass()
            long r9 = java.lang.Long.parseLong(r13)
            r11 = 60
            long r9 = r9 * r11
            double r9 = (double) r9
            double r7 = r7 + r9
            java.lang.String r13 = r2.group(r1)
            r13.getClass()
            long r9 = java.lang.Long.parseLong(r13)
            double r9 = (double) r9
            double r7 = r7 + r9
            java.lang.String r13 = r2.group(r0)
            r0 = 0
            if (r13 == 0) goto L_0x004e
            double r9 = java.lang.Double.parseDouble(r13)
            goto L_0x004f
        L_0x004e:
            r9 = r0
        L_0x004f:
            double r7 = r7 + r9
            r13 = 5
            java.lang.String r13 = r2.group(r13)
            if (r13 == 0) goto L_0x0061
            long r9 = java.lang.Long.parseLong(r13)
            float r13 = (float) r9
            float r3 = r14.HISPj7KHQ7
            float r13 = r13 / r3
            double r9 = (double) r13
            goto L_0x0062
        L_0x0061:
            r9 = r0
        L_0x0062:
            double r7 = r7 + r9
            r13 = 6
            java.lang.String r13 = r2.group(r13)
            if (r13 == 0) goto L_0x0077
            long r0 = java.lang.Long.parseLong(r13)
            double r0 = (double) r0
            int r13 = r14.Wja3o2vx62
            double r2 = (double) r13
            double r0 = r0 / r2
            float r13 = r14.HISPj7KHQ7
            double r13 = (double) r13
            double r0 = r0 / r13
        L_0x0077:
            double r7 = r7 + r0
            double r7 = r7 * r4
            long r13 = (long) r7
            return r13
        L_0x007b:
            java.util.regex.Pattern r2 = OFFSET_TIME
            java.util.regex.Matcher r2 = r2.matcher(r13)
            boolean r3 = r2.matches()
            if (r3 == 0) goto L_0x00f7
            java.lang.String r13 = r2.group(r7)
            r13.getClass()
            double r8 = java.lang.Double.parseDouble(r13)
            java.lang.String r13 = r2.group(r6)
            r13.getClass()
            r2 = -1
            int r3 = r13.hashCode()
            switch(r3) {
                case 102: goto L_0x00cd;
                case 104: goto L_0x00c2;
                case 109: goto L_0x00b7;
                case 116: goto L_0x00ac;
                case 3494: goto L_0x00a3;
                default: goto L_0x00a1;
            }
        L_0x00a1:
            r0 = r2
            goto L_0x00d7
        L_0x00a3:
            java.lang.String r1 = "ms"
            boolean r13 = r13.equals(r1)
            if (r13 != 0) goto L_0x00d7
            goto L_0x00a1
        L_0x00ac:
            java.lang.String r0 = "t"
            boolean r13 = r13.equals(r0)
            if (r13 != 0) goto L_0x00b5
            goto L_0x00a1
        L_0x00b5:
            r0 = r1
            goto L_0x00d7
        L_0x00b7:
            java.lang.String r0 = "m"
            boolean r13 = r13.equals(r0)
            if (r13 != 0) goto L_0x00c0
            goto L_0x00a1
        L_0x00c0:
            r0 = r6
            goto L_0x00d7
        L_0x00c2:
            java.lang.String r0 = "h"
            boolean r13 = r13.equals(r0)
            if (r13 != 0) goto L_0x00cb
            goto L_0x00a1
        L_0x00cb:
            r0 = r7
            goto L_0x00d7
        L_0x00cd:
            java.lang.String r0 = "f"
            boolean r13 = r13.equals(r0)
            if (r13 != 0) goto L_0x00d6
            goto L_0x00a1
        L_0x00d6:
            r0 = 0
        L_0x00d7:
            switch(r0) {
                case 0: goto L_0x00f0;
                case 1: goto L_0x00ea;
                case 2: goto L_0x00e6;
                case 3: goto L_0x00e2;
                case 4: goto L_0x00db;
                default: goto L_0x00da;
            }
        L_0x00da:
            goto L_0x00f4
        L_0x00db:
            r13 = 4652007308841189376(0x408f400000000000, double:1000.0)
        L_0x00e0:
            double r8 = r8 / r13
            goto L_0x00f4
        L_0x00e2:
            int r13 = r14.eyd3OXAZgV
            double r13 = (double) r13
            goto L_0x00e0
        L_0x00e6:
            r13 = 4633641066610819072(0x404e000000000000, double:60.0)
        L_0x00e8:
            double r8 = r8 * r13
            goto L_0x00f4
        L_0x00ea:
            r13 = 4660134898793709568(0x40ac200000000000, double:3600.0)
            goto L_0x00e8
        L_0x00f0:
            float r13 = r14.HISPj7KHQ7
            double r13 = (double) r13
            goto L_0x00e0
        L_0x00f4:
            double r8 = r8 * r4
            long r13 = (long) r8
            return r13
        L_0x00f7:
            com.google.android.exoplayer2.text.SubtitleDecoderException r14 = new com.google.android.exoplayer2.text.SubtitleDecoderException
            java.lang.String r0 = "Malformed time expression: "
            java.lang.String r13 = oOOO0O0O.OoooOoo.C0810OooO0o.OooO0o(r0, r13)
            r14.<init>((java.lang.String) r13)
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0oOo000.C4821BsUTWEAMAI.OooO0o(java.lang.String, oOOO0O0O.o0oOo000.DxDJysLV5r):long");
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static oOOO0O0O.o0oOo000.OyIbF7L6XB OooO0o0(org.xmlpull.v1.XmlPullParser r18, oOOO0O0O.o0oOo000.OyIbF7L6XB r19) {
        /*
            r1 = r18
            java.lang.String r2 = "start"
            java.lang.String r3 = "right"
            java.lang.String r4 = "left"
            java.lang.String r5 = "end"
            java.lang.String r6 = "center"
            r11 = 2
            r12 = 1
            int r13 = r18.getAttributeCount()
            r14 = 0
            r0 = r19
            r15 = r14
        L_0x0016:
            if (r15 >= r13) goto L_0x039f
            java.lang.String r7 = r1.getAttributeValue(r15)
            java.lang.String r9 = r1.getAttributeName(r15)
            r9.getClass()
            r16 = 0
            java.lang.String r8 = "TtmlDecoder"
            int r17 = r9.hashCode()
            switch(r17) {
                case -1550943582: goto L_0x00dd;
                case -1224696685: goto L_0x00d1;
                case -1065511464: goto L_0x00c5;
                case -879295043: goto L_0x00b9;
                case -734428249: goto L_0x00ad;
                case 3355: goto L_0x00a2;
                case 3511770: goto L_0x0097;
                case 94842723: goto L_0x008c;
                case 109403361: goto L_0x007f;
                case 110138194: goto L_0x0072;
                case 365601008: goto L_0x0065;
                case 921125321: goto L_0x0058;
                case 1115953443: goto L_0x004b;
                case 1287124693: goto L_0x003e;
                case 1754920356: goto L_0x0031;
                default: goto L_0x002e;
            }
        L_0x002e:
            r9 = -1
            goto L_0x00e8
        L_0x0031:
            java.lang.String r10 = "multiRowAlign"
            boolean r9 = r9.equals(r10)
            if (r9 != 0) goto L_0x003a
            goto L_0x002e
        L_0x003a:
            r9 = 14
            goto L_0x00e8
        L_0x003e:
            java.lang.String r10 = "backgroundColor"
            boolean r9 = r9.equals(r10)
            if (r9 != 0) goto L_0x0047
            goto L_0x002e
        L_0x0047:
            r9 = 13
            goto L_0x00e8
        L_0x004b:
            java.lang.String r10 = "rubyPosition"
            boolean r9 = r9.equals(r10)
            if (r9 != 0) goto L_0x0054
            goto L_0x002e
        L_0x0054:
            r9 = 12
            goto L_0x00e8
        L_0x0058:
            java.lang.String r10 = "textEmphasis"
            boolean r9 = r9.equals(r10)
            if (r9 != 0) goto L_0x0061
            goto L_0x002e
        L_0x0061:
            r9 = 11
            goto L_0x00e8
        L_0x0065:
            java.lang.String r10 = "fontSize"
            boolean r9 = r9.equals(r10)
            if (r9 != 0) goto L_0x006e
            goto L_0x002e
        L_0x006e:
            r9 = 10
            goto L_0x00e8
        L_0x0072:
            java.lang.String r10 = "textCombine"
            boolean r9 = r9.equals(r10)
            if (r9 != 0) goto L_0x007b
            goto L_0x002e
        L_0x007b:
            r9 = 9
            goto L_0x00e8
        L_0x007f:
            java.lang.String r10 = "shear"
            boolean r9 = r9.equals(r10)
            if (r9 != 0) goto L_0x0088
            goto L_0x002e
        L_0x0088:
            r9 = 8
            goto L_0x00e8
        L_0x008c:
            java.lang.String r10 = "color"
            boolean r9 = r9.equals(r10)
            if (r9 != 0) goto L_0x0095
            goto L_0x002e
        L_0x0095:
            r9 = 7
            goto L_0x00e8
        L_0x0097:
            java.lang.String r10 = "ruby"
            boolean r9 = r9.equals(r10)
            if (r9 != 0) goto L_0x00a0
            goto L_0x002e
        L_0x00a0:
            r9 = 6
            goto L_0x00e8
        L_0x00a2:
            java.lang.String r10 = "id"
            boolean r9 = r9.equals(r10)
            if (r9 != 0) goto L_0x00ab
            goto L_0x002e
        L_0x00ab:
            r9 = 5
            goto L_0x00e8
        L_0x00ad:
            java.lang.String r10 = "fontWeight"
            boolean r9 = r9.equals(r10)
            if (r9 != 0) goto L_0x00b7
            goto L_0x002e
        L_0x00b7:
            r9 = 4
            goto L_0x00e8
        L_0x00b9:
            java.lang.String r10 = "textDecoration"
            boolean r9 = r9.equals(r10)
            if (r9 != 0) goto L_0x00c3
            goto L_0x002e
        L_0x00c3:
            r9 = 3
            goto L_0x00e8
        L_0x00c5:
            java.lang.String r10 = "textAlign"
            boolean r9 = r9.equals(r10)
            if (r9 != 0) goto L_0x00cf
            goto L_0x002e
        L_0x00cf:
            r9 = r11
            goto L_0x00e8
        L_0x00d1:
            java.lang.String r10 = "fontFamily"
            boolean r9 = r9.equals(r10)
            if (r9 != 0) goto L_0x00db
            goto L_0x002e
        L_0x00db:
            r9 = r12
            goto L_0x00e8
        L_0x00dd:
            java.lang.String r10 = "fontStyle"
            boolean r9 = r9.equals(r10)
            if (r9 != 0) goto L_0x00e7
            goto L_0x002e
        L_0x00e7:
            r9 = r14
        L_0x00e8:
            switch(r9) {
                case 0: goto L_0x038c;
                case 1: goto L_0x0382;
                case 2: goto L_0x032d;
                case 3: goto L_0x02c7;
                case 4: goto L_0x02b6;
                case 5: goto L_0x029e;
                case 6: goto L_0x021e;
                case 7: goto L_0x020c;
                case 8: goto L_0x01be;
                case 9: goto L_0x0196;
                case 10: goto L_0x0188;
                case 11: goto L_0x017c;
                case 12: goto L_0x0154;
                case 13: goto L_0x0142;
                case 14: goto L_0x00ec;
                default: goto L_0x00eb;
            }
        L_0x00eb:
            goto L_0x013e
        L_0x00ec:
            oOOO0O0O.o0oOo000.OyIbF7L6XB r0 = cWbN6pumKk(r0)
            java.lang.String r7 = oOOO0O0O.o0Ooo0oO.C5362HISPj7KHQ7.eyd3OXAZgV(r7)
            r7.getClass()
            int r8 = r7.hashCode()
            switch(r8) {
                case -1364013995: goto L_0x0124;
                case 100571: goto L_0x011b;
                case 3317767: goto L_0x0112;
                case 108511772: goto L_0x0109;
                case 109757538: goto L_0x0100;
                default: goto L_0x00fe;
            }
        L_0x00fe:
            r7 = -1
            goto L_0x012c
        L_0x0100:
            boolean r7 = r7.equals(r2)
            if (r7 != 0) goto L_0x0107
            goto L_0x00fe
        L_0x0107:
            r7 = 4
            goto L_0x012c
        L_0x0109:
            boolean r7 = r7.equals(r3)
            if (r7 != 0) goto L_0x0110
            goto L_0x00fe
        L_0x0110:
            r7 = 3
            goto L_0x012c
        L_0x0112:
            boolean r7 = r7.equals(r4)
            if (r7 != 0) goto L_0x0119
            goto L_0x00fe
        L_0x0119:
            r7 = r11
            goto L_0x012c
        L_0x011b:
            boolean r7 = r7.equals(r5)
            if (r7 != 0) goto L_0x0122
            goto L_0x00fe
        L_0x0122:
            r7 = r12
            goto L_0x012c
        L_0x0124:
            boolean r7 = r7.equals(r6)
            if (r7 != 0) goto L_0x012b
            goto L_0x00fe
        L_0x012b:
            r7 = r14
        L_0x012c:
            switch(r7) {
                case 0: goto L_0x0138;
                case 1: goto L_0x0135;
                case 2: goto L_0x0132;
                case 3: goto L_0x0135;
                case 4: goto L_0x0132;
                default: goto L_0x012f;
            }
        L_0x012f:
            r7 = r16
            goto L_0x013b
        L_0x0132:
            android.text.Layout$Alignment r16 = android.text.Layout.Alignment.ALIGN_NORMAL
            goto L_0x012f
        L_0x0135:
            android.text.Layout$Alignment r16 = android.text.Layout.Alignment.ALIGN_OPPOSITE
            goto L_0x012f
        L_0x0138:
            android.text.Layout$Alignment r16 = android.text.Layout.Alignment.ALIGN_CENTER
            goto L_0x012f
        L_0x013b:
            r0.OooOo00(r7)
        L_0x013e:
            r10 = r11
            r9 = 4
            goto L_0x039b
        L_0x0142:
            oOOO0O0O.o0oOo000.OyIbF7L6XB r0 = cWbN6pumKk(r0)
            int r9 = oOOO0O0O.o0Oo0Oo.BsUTWEAMAI.HISPj7KHQ7(r7, r14)     // Catch:{ IllegalArgumentException -> 0x014e }
            r0.OooOO0O(r9)     // Catch:{ IllegalArgumentException -> 0x014e }
            goto L_0x013e
        L_0x014e:
            java.lang.String r9 = "Failed parsing background value: "
            oOOO0O0O.o00oO0o.C3038OoooO.OooOOO(r9, r7, r8)
            goto L_0x013e
        L_0x0154:
            java.lang.String r7 = oOOO0O0O.o0Ooo0oO.C5362HISPj7KHQ7.eyd3OXAZgV(r7)
            r7.getClass()
            java.lang.String r8 = "before"
            boolean r8 = r7.equals(r8)
            if (r8 != 0) goto L_0x0174
            java.lang.String r8 = "after"
            boolean r7 = r7.equals(r8)
            if (r7 != 0) goto L_0x016c
            goto L_0x013e
        L_0x016c:
            oOOO0O0O.o0oOo000.OyIbF7L6XB r0 = cWbN6pumKk(r0)
            r0.OooOo0(r11)
            goto L_0x013e
        L_0x0174:
            oOOO0O0O.o0oOo000.OyIbF7L6XB r0 = cWbN6pumKk(r0)
            r0.OooOo0(r12)
            goto L_0x013e
        L_0x017c:
            oOOO0O0O.o0oOo000.OyIbF7L6XB r0 = cWbN6pumKk(r0)
            oOOO0O0O.o0oOo000.Wja3o2vx62 r7 = oOOO0O0O.o0oOo000.C4824Wja3o2vx62.HISPj7KHQ7(r7)
            r0.OooOoO(r7)
            goto L_0x013e
        L_0x0188:
            oOOO0O0O.o0oOo000.OyIbF7L6XB r0 = cWbN6pumKk(r0)     // Catch:{ SubtitleDecoderException -> 0x0190 }
            OooO00o(r7, r0)     // Catch:{ SubtitleDecoderException -> 0x0190 }
            goto L_0x013e
        L_0x0190:
            java.lang.String r9 = "Failed parsing fontSize value: "
            oOOO0O0O.o00oO0o.C3038OoooO.OooOOO(r9, r7, r8)
            goto L_0x013e
        L_0x0196:
            java.lang.String r7 = oOOO0O0O.o0Ooo0oO.C5362HISPj7KHQ7.eyd3OXAZgV(r7)
            r7.getClass()
            java.lang.String r8 = "all"
            boolean r8 = r7.equals(r8)
            if (r8 != 0) goto L_0x01b6
            java.lang.String r8 = "none"
            boolean r7 = r7.equals(r8)
            if (r7 != 0) goto L_0x01ae
            goto L_0x013e
        L_0x01ae:
            oOOO0O0O.o0oOo000.OyIbF7L6XB r0 = cWbN6pumKk(r0)
            r0.OooOoO0(r14)
            goto L_0x013e
        L_0x01b6:
            oOOO0O0O.o0oOo000.OyIbF7L6XB r0 = cWbN6pumKk(r0)
            r0.OooOoO0(r12)
            goto L_0x013e
        L_0x01be:
            oOOO0O0O.o0oOo000.OyIbF7L6XB r9 = cWbN6pumKk(r0)
            java.util.regex.Pattern r0 = HISPj7KHQ7
            java.util.regex.Matcher r0 = r0.matcher(r7)
            boolean r10 = r0.matches()
            r16 = 2139095039(0x7f7fffff, float:3.4028235E38)
            if (r10 != 0) goto L_0x01d9
            java.lang.String r0 = "Invalid value for shear: "
            oOOO0O0O.o00oO0o.C3038OoooO.OooOOO(r0, r7, r8)
        L_0x01d6:
            r0 = r16
            goto L_0x0204
        L_0x01d9:
            java.lang.String r0 = r0.group(r12)     // Catch:{ NumberFormatException -> 0x01f1 }
            r0.getClass()     // Catch:{ NumberFormatException -> 0x01f1 }
            float r0 = java.lang.Float.parseFloat(r0)     // Catch:{ NumberFormatException -> 0x01f1 }
            r10 = -1027080192(0xffffffffc2c80000, float:-100.0)
            float r0 = java.lang.Math.max(r10, r0)     // Catch:{ NumberFormatException -> 0x01f1 }
            r10 = 1120403456(0x42c80000, float:100.0)
            float r16 = java.lang.Math.min(r10, r0)     // Catch:{ NumberFormatException -> 0x01f1 }
            goto L_0x01d6
        L_0x01f1:
            r0 = move-exception
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r11 = "Failed to parse shear: "
            r10.<init>(r11)
            r10.append(r7)
            java.lang.String r7 = r10.toString()
            oOOO0O0O.o0Oo0Oo.C4632OooOOOo.cWbN6pumKk(r8, r7, r0)
            goto L_0x01d6
        L_0x0204:
            r9.OooOo0o(r0)
            r0 = r9
        L_0x0208:
            r9 = 4
        L_0x0209:
            r10 = 2
            goto L_0x039b
        L_0x020c:
            oOOO0O0O.o0oOo000.OyIbF7L6XB r0 = cWbN6pumKk(r0)
            int r9 = oOOO0O0O.o0Oo0Oo.BsUTWEAMAI.HISPj7KHQ7(r7, r14)     // Catch:{ IllegalArgumentException -> 0x0218 }
            r0.OooOOO0(r9)     // Catch:{ IllegalArgumentException -> 0x0218 }
            goto L_0x0208
        L_0x0218:
            java.lang.String r9 = "Failed parsing color value: "
            oOOO0O0O.o00oO0o.C3038OoooO.OooOOO(r9, r7, r8)
            goto L_0x0208
        L_0x021e:
            java.lang.String r7 = oOOO0O0O.o0Ooo0oO.C5362HISPj7KHQ7.eyd3OXAZgV(r7)
            r7.getClass()
            int r8 = r7.hashCode()
            switch(r8) {
                case -618561360: goto L_0x0265;
                case -410956671: goto L_0x025a;
                case -250518009: goto L_0x024f;
                case -136074796: goto L_0x0244;
                case 3016401: goto L_0x0239;
                case 3556653: goto L_0x022e;
                default: goto L_0x022c;
            }
        L_0x022c:
            r7 = -1
            goto L_0x026f
        L_0x022e:
            java.lang.String r8 = "text"
            boolean r7 = r7.equals(r8)
            if (r7 != 0) goto L_0x0237
            goto L_0x022c
        L_0x0237:
            r7 = 5
            goto L_0x026f
        L_0x0239:
            java.lang.String r8 = "base"
            boolean r7 = r7.equals(r8)
            if (r7 != 0) goto L_0x0242
            goto L_0x022c
        L_0x0242:
            r7 = 4
            goto L_0x026f
        L_0x0244:
            java.lang.String r8 = "textContainer"
            boolean r7 = r7.equals(r8)
            if (r7 != 0) goto L_0x024d
            goto L_0x022c
        L_0x024d:
            r7 = 3
            goto L_0x026f
        L_0x024f:
            java.lang.String r8 = "delimiter"
            boolean r7 = r7.equals(r8)
            if (r7 != 0) goto L_0x0258
            goto L_0x022c
        L_0x0258:
            r7 = 2
            goto L_0x026f
        L_0x025a:
            java.lang.String r8 = "container"
            boolean r7 = r7.equals(r8)
            if (r7 != 0) goto L_0x0263
            goto L_0x022c
        L_0x0263:
            r7 = r12
            goto L_0x026f
        L_0x0265:
            java.lang.String r8 = "baseContainer"
            boolean r7 = r7.equals(r8)
            if (r7 != 0) goto L_0x026e
            goto L_0x022c
        L_0x026e:
            r7 = r14
        L_0x026f:
            switch(r7) {
                case 0: goto L_0x0292;
                case 1: goto L_0x0287;
                case 2: goto L_0x027d;
                case 3: goto L_0x0274;
                case 4: goto L_0x0292;
                case 5: goto L_0x0274;
                default: goto L_0x0272;
            }
        L_0x0272:
            r8 = 3
            goto L_0x0208
        L_0x0274:
            oOOO0O0O.o0oOo000.OyIbF7L6XB r0 = cWbN6pumKk(r0)
            r8 = 3
            r0.OooOo0O(r8)
            goto L_0x0208
        L_0x027d:
            r8 = 3
            oOOO0O0O.o0oOo000.OyIbF7L6XB r0 = cWbN6pumKk(r0)
            r9 = 4
            r0.OooOo0O(r9)
            goto L_0x0209
        L_0x0287:
            r8 = 3
            r9 = 4
            oOOO0O0O.o0oOo000.OyIbF7L6XB r0 = cWbN6pumKk(r0)
            r0.OooOo0O(r12)
            goto L_0x0209
        L_0x0292:
            r8 = 3
            r9 = 4
            oOOO0O0O.o0oOo000.OyIbF7L6XB r0 = cWbN6pumKk(r0)
            r10 = 2
            r0.OooOo0O(r10)
            goto L_0x039b
        L_0x029e:
            r10 = r11
            r8 = 3
            r9 = 4
            java.lang.String r11 = "style"
            java.lang.String r8 = r18.getName()
            boolean r8 = r11.equals(r8)
            if (r8 == 0) goto L_0x039b
            oOOO0O0O.o0oOo000.OyIbF7L6XB r0 = cWbN6pumKk(r0)
            r0.OooOOo0(r7)
            goto L_0x039b
        L_0x02b6:
            r10 = r11
            r9 = 4
            oOOO0O0O.o0oOo000.OyIbF7L6XB r0 = cWbN6pumKk(r0)
            java.lang.String r8 = "bold"
            boolean r7 = r8.equalsIgnoreCase(r7)
            r0.OooOO0o(r7)
            goto L_0x039b
        L_0x02c7:
            r10 = r11
            r9 = 4
            java.lang.String r7 = oOOO0O0O.o0Ooo0oO.C5362HISPj7KHQ7.eyd3OXAZgV(r7)
            r7.getClass()
            int r8 = r7.hashCode()
            switch(r8) {
                case -1461280213: goto L_0x02fa;
                case -1026963764: goto L_0x02ef;
                case 913457136: goto L_0x02e4;
                case 1679736913: goto L_0x02d9;
                default: goto L_0x02d7;
            }
        L_0x02d7:
            r7 = -1
            goto L_0x0304
        L_0x02d9:
            java.lang.String r8 = "linethrough"
            boolean r7 = r7.equals(r8)
            if (r7 != 0) goto L_0x02e2
            goto L_0x02d7
        L_0x02e2:
            r7 = 3
            goto L_0x0304
        L_0x02e4:
            java.lang.String r8 = "nolinethrough"
            boolean r7 = r7.equals(r8)
            if (r7 != 0) goto L_0x02ed
            goto L_0x02d7
        L_0x02ed:
            r7 = r10
            goto L_0x0304
        L_0x02ef:
            java.lang.String r8 = "underline"
            boolean r7 = r7.equals(r8)
            if (r7 != 0) goto L_0x02f8
            goto L_0x02d7
        L_0x02f8:
            r7 = r12
            goto L_0x0304
        L_0x02fa:
            java.lang.String r8 = "nounderline"
            boolean r7 = r7.equals(r8)
            if (r7 != 0) goto L_0x0303
            goto L_0x02d7
        L_0x0303:
            r7 = r14
        L_0x0304:
            switch(r7) {
                case 0: goto L_0x0324;
                case 1: goto L_0x031b;
                case 2: goto L_0x0312;
                case 3: goto L_0x0309;
                default: goto L_0x0307;
            }
        L_0x0307:
            goto L_0x039b
        L_0x0309:
            oOOO0O0O.o0oOo000.OyIbF7L6XB r0 = cWbN6pumKk(r0)
            r0.OooOOoo(r12)
            goto L_0x039b
        L_0x0312:
            oOOO0O0O.o0oOo000.OyIbF7L6XB r0 = cWbN6pumKk(r0)
            r0.OooOOoo(r14)
            goto L_0x039b
        L_0x031b:
            oOOO0O0O.o0oOo000.OyIbF7L6XB r0 = cWbN6pumKk(r0)
            r0.OooOoOO(r12)
            goto L_0x039b
        L_0x0324:
            oOOO0O0O.o0oOo000.OyIbF7L6XB r0 = cWbN6pumKk(r0)
            r0.OooOoOO(r14)
            goto L_0x039b
        L_0x032d:
            r10 = r11
            r9 = 4
            oOOO0O0O.o0oOo000.OyIbF7L6XB r0 = cWbN6pumKk(r0)
            java.lang.String r7 = oOOO0O0O.o0Ooo0oO.C5362HISPj7KHQ7.eyd3OXAZgV(r7)
            r7.getClass()
            int r8 = r7.hashCode()
            switch(r8) {
                case -1364013995: goto L_0x0367;
                case 100571: goto L_0x035e;
                case 3317767: goto L_0x0355;
                case 108511772: goto L_0x034c;
                case 109757538: goto L_0x0343;
                default: goto L_0x0341;
            }
        L_0x0341:
            r7 = -1
            goto L_0x036f
        L_0x0343:
            boolean r7 = r7.equals(r2)
            if (r7 != 0) goto L_0x034a
            goto L_0x0341
        L_0x034a:
            r7 = r9
            goto L_0x036f
        L_0x034c:
            boolean r7 = r7.equals(r3)
            if (r7 != 0) goto L_0x0353
            goto L_0x0341
        L_0x0353:
            r7 = 3
            goto L_0x036f
        L_0x0355:
            boolean r7 = r7.equals(r4)
            if (r7 != 0) goto L_0x035c
            goto L_0x0341
        L_0x035c:
            r7 = r10
            goto L_0x036f
        L_0x035e:
            boolean r7 = r7.equals(r5)
            if (r7 != 0) goto L_0x0365
            goto L_0x0341
        L_0x0365:
            r7 = r12
            goto L_0x036f
        L_0x0367:
            boolean r7 = r7.equals(r6)
            if (r7 != 0) goto L_0x036e
            goto L_0x0341
        L_0x036e:
            r7 = r14
        L_0x036f:
            switch(r7) {
                case 0: goto L_0x037b;
                case 1: goto L_0x0378;
                case 2: goto L_0x0375;
                case 3: goto L_0x0378;
                case 4: goto L_0x0375;
                default: goto L_0x0372;
            }
        L_0x0372:
            r7 = r16
            goto L_0x037e
        L_0x0375:
            android.text.Layout$Alignment r16 = android.text.Layout.Alignment.ALIGN_NORMAL
            goto L_0x0372
        L_0x0378:
            android.text.Layout$Alignment r16 = android.text.Layout.Alignment.ALIGN_OPPOSITE
            goto L_0x0372
        L_0x037b:
            android.text.Layout$Alignment r16 = android.text.Layout.Alignment.ALIGN_CENTER
            goto L_0x0372
        L_0x037e:
            r0.OooOo(r7)
            goto L_0x039b
        L_0x0382:
            r10 = r11
            r9 = 4
            oOOO0O0O.o0oOo000.OyIbF7L6XB r0 = cWbN6pumKk(r0)
            r0.OooOOO(r7)
            goto L_0x039b
        L_0x038c:
            r10 = r11
            r9 = 4
            oOOO0O0O.o0oOo000.OyIbF7L6XB r0 = cWbN6pumKk(r0)
            java.lang.String r8 = "italic"
            boolean r7 = r8.equalsIgnoreCase(r7)
            r0.OooOOo(r7)
        L_0x039b:
            int r15 = r15 + r12
            r11 = r10
            goto L_0x0016
        L_0x039f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0oOo000.C4821BsUTWEAMAI.OooO0o0(org.xmlpull.v1.XmlPullParser, oOOO0O0O.o0oOo000.OyIbF7L6XB):oOOO0O0O.o0oOo000.OyIbF7L6XB");
    }

    public static C1947OooOO0 OooO0oO(XmlPullParser xmlPullParser) {
        String OooOoO = C4651Wja3o2vx62.OooOoO(xmlPullParser, TtmlNode.ATTR_TTS_EXTENT);
        if (OooOoO == null) {
            return null;
        }
        Matcher matcher = PIXEL_COORDINATES.matcher(OooOoO);
        if (!matcher.matches()) {
            C4632OooOOOo.R7N8DF4OVS(TAG, "Ignoring non-pixel tts extent: ".concat(OooOoO));
            return null;
        }
        try {
            String group = matcher.group(1);
            group.getClass();
            int parseInt = Integer.parseInt(group);
            String group2 = matcher.group(2);
            group2.getClass();
            return new C1947OooOO0(parseInt, Integer.parseInt(group2));
        } catch (NumberFormatException unused) {
            C4632OooOOOo.R7N8DF4OVS(TAG, "Ignoring malformed tts extent: ".concat(OooOoO));
            return null;
        }
    }

    public static C4825eyd3OXAZgV OyIbF7L6XB(XmlPullParser xmlPullParser, C4825eyd3OXAZgV eyd3oxazgv) {
        String attributeValue = xmlPullParser.getAttributeValue(TTP, "cellResolution");
        if (attributeValue == null) {
            return eyd3oxazgv;
        }
        Matcher matcher = CELL_RESOLUTION.matcher(attributeValue);
        if (!matcher.matches()) {
            C4632OooOOOo.R7N8DF4OVS(TAG, "Ignoring malformed cell resolution: ".concat(attributeValue));
            return eyd3oxazgv;
        }
        try {
            String group = matcher.group(1);
            group.getClass();
            int parseInt = Integer.parseInt(group);
            String group2 = matcher.group(2);
            group2.getClass();
            int parseInt2 = Integer.parseInt(group2);
            if (parseInt != 0 && parseInt2 != 0) {
                return new C4825eyd3OXAZgV(parseInt2);
            }
            throw new SubtitleDecoderException("Invalid cell resolution " + parseInt + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + parseInt2);
        } catch (NumberFormatException unused) {
            C4632OooOOOo.R7N8DF4OVS(TAG, "Ignoring malformed cell resolution: ".concat(attributeValue));
            return eyd3oxazgv;
        }
    }

    public static boolean SJowARcXwM(String str) {
        return str.equals(TtmlNode.TAG_TT) || str.equals(TtmlNode.TAG_HEAD) || str.equals("body") || str.equals(TtmlNode.TAG_DIV) || str.equals(TtmlNode.TAG_P) || str.equals(TtmlNode.TAG_SPAN) || str.equals(TtmlNode.TAG_BR) || str.equals("style") || str.equals(TtmlNode.TAG_STYLING) || str.equals(TtmlNode.TAG_LAYOUT) || str.equals("region") || str.equals(TtmlNode.TAG_METADATA) || str.equals("image") || str.equals("data") || str.equals("information");
    }

    public static OyIbF7L6XB cWbN6pumKk(OyIbF7L6XB oyIbF7L6XB) {
        return oyIbF7L6XB == null ? new OyIbF7L6XB() : oyIbF7L6XB;
    }

    public final OooO00o R7N8DF4OVS(byte[] bArr, int i, boolean z) {
        C4822DxDJysLV5r dxDJysLV5r;
        try {
            XmlPullParser newPullParser = this.xmlParserFactory.newPullParser();
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            HashMap hashMap3 = new HashMap();
            hashMap2.put("", new cWbN6pumKk("", -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE));
            C1947OooOO0 oooOO0 = null;
            newPullParser.setInput(new ByteArrayInputStream(bArr, 0, i), (String) null);
            ArrayDeque arrayDeque = new ArrayDeque();
            C4822DxDJysLV5r dxDJysLV5r2 = DEFAULT_FRAME_AND_TICK_RATE;
            C4825eyd3OXAZgV eyd3oxazgv = DEFAULT_CELL_RESOLUTION;
            int i2 = 0;
            OooO00o oooO00o = null;
            for (int eventType = newPullParser.getEventType(); eventType != 1; eventType = newPullParser.getEventType()) {
                R7N8DF4OVS r7n8df4ovs = (R7N8DF4OVS) arrayDeque.peek();
                if (i2 == 0) {
                    String name = newPullParser.getName();
                    if (eventType == 2) {
                        if (TtmlNode.TAG_TT.equals(name)) {
                            dxDJysLV5r2 = OooO0O0(newPullParser);
                            eyd3oxazgv = OyIbF7L6XB(newPullParser, DEFAULT_CELL_RESOLUTION);
                            oooOO0 = OooO0oO(newPullParser);
                        }
                        C1947OooOO0 oooOO02 = oooOO0;
                        C4822DxDJysLV5r dxDJysLV5r3 = dxDJysLV5r2;
                        C4825eyd3OXAZgV eyd3oxazgv2 = eyd3oxazgv;
                        if (!SJowARcXwM(name)) {
                            C4632OooOOOo.BsUTWEAMAI(TAG, "Ignoring unsupported tag: " + newPullParser.getName());
                            i2++;
                            dxDJysLV5r2 = dxDJysLV5r3;
                        } else {
                            if (TtmlNode.TAG_HEAD.equals(name)) {
                                dxDJysLV5r = dxDJysLV5r3;
                                OooO0OO(newPullParser, hashMap, eyd3oxazgv2, oooOO02, hashMap2, hashMap3);
                            } else {
                                dxDJysLV5r = dxDJysLV5r3;
                                try {
                                    R7N8DF4OVS OooO0Oo = OooO0Oo(newPullParser, r7n8df4ovs, hashMap2, dxDJysLV5r);
                                    arrayDeque.push(OooO0Oo);
                                    if (r7n8df4ovs != null) {
                                        r7n8df4ovs.HISPj7KHQ7(OooO0Oo);
                                    }
                                } catch (SubtitleDecoderException e) {
                                    C4632OooOOOo.cWbN6pumKk(TAG, "Suppressing parser error", e);
                                    i2++;
                                }
                            }
                            dxDJysLV5r2 = dxDJysLV5r;
                        }
                        oooOO0 = oooOO02;
                        eyd3oxazgv = eyd3oxazgv2;
                    } else if (eventType == 4) {
                        r7n8df4ovs.getClass();
                        r7n8df4ovs.HISPj7KHQ7(R7N8DF4OVS.Wja3o2vx62(newPullParser.getText()));
                    } else if (eventType == 3) {
                        if (newPullParser.getName().equals(TtmlNode.TAG_TT)) {
                            R7N8DF4OVS r7n8df4ovs2 = (R7N8DF4OVS) arrayDeque.peek();
                            r7n8df4ovs2.getClass();
                            oooO00o = new OooO00o(r7n8df4ovs2, hashMap, hashMap2, hashMap3);
                        }
                        arrayDeque.pop();
                    }
                } else if (eventType == 2) {
                    i2++;
                } else if (eventType == 3) {
                    i2--;
                }
                newPullParser.next();
            }
            if (oooO00o != null) {
                return oooO00o;
            }
            throw new SubtitleDecoderException("No TTML subtitles found");
        } catch (XmlPullParserException e2) {
            throw new SubtitleDecoderException("Unable to decode source", e2);
        } catch (IOException e3) {
            throw new IllegalStateException("Unexpected error when reading input.", e3);
        }
    }
}
