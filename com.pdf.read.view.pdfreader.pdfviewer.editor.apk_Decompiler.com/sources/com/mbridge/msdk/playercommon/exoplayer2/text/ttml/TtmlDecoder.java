package com.mbridge.msdk.playercommon.exoplayer2.text.ttml;

import android.util.Log;
import com.facebook.appevents.UserDataStore;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.text.SimpleSubtitleDecoder;
import com.mbridge.msdk.playercommon.exoplayer2.text.SubtitleDecoderException;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import com.mbridge.msdk.playercommon.exoplayer2.util.XmlPullParserUtil;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

public final class TtmlDecoder extends SimpleSubtitleDecoder {
    private static final String ATTR_BEGIN = "begin";
    private static final String ATTR_DURATION = "dur";
    private static final String ATTR_END = "end";
    private static final String ATTR_REGION = "region";
    private static final String ATTR_STYLE = "style";
    private static final Pattern CELL_RESOLUTION = Pattern.compile("^(\\d+) (\\d+)$");
    private static final Pattern CLOCK_TIME = Pattern.compile("^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$");
    private static final CellResolution DEFAULT_CELL_RESOLUTION = new CellResolution(32, 15);
    private static final FrameAndTickRate DEFAULT_FRAME_AND_TICK_RATE = new FrameAndTickRate(30.0f, 1, 1);
    private static final int DEFAULT_FRAME_RATE = 30;
    private static final Pattern FONT_SIZE = Pattern.compile("^(([0-9]*.)?[0-9]+)(px|em|%)$");
    private static final Pattern OFFSET_TIME = Pattern.compile("^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$");
    private static final Pattern PERCENTAGE_COORDINATES = Pattern.compile("^(\\d+\\.?\\d*?)% (\\d+\\.?\\d*?)%$");
    private static final String TAG = "TtmlDecoder";
    private static final String TTP = "http://www.w3.org/ns/ttml#parameter";
    private final XmlPullParserFactory xmlParserFactory;

    public static final class CellResolution {
        final int columns;
        final int rows;

        public CellResolution(int i, int i2) {
            this.columns = i;
            this.rows = i2;
        }
    }

    public static final class FrameAndTickRate {
        final float effectiveFrameRate;
        final int subFrameRate;
        final int tickRate;

        public FrameAndTickRate(float f, int i, int i2) {
            this.effectiveFrameRate = f;
            this.subFrameRate = i;
            this.tickRate = i2;
        }
    }

    public TtmlDecoder() {
        super(TAG);
        try {
            XmlPullParserFactory newInstance = XmlPullParserFactory.newInstance();
            this.xmlParserFactory = newInstance;
            newInstance.setNamespaceAware(true);
        } catch (XmlPullParserException e) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e);
        }
    }

    private TtmlStyle createIfNull(TtmlStyle ttmlStyle) {
        return ttmlStyle == null ? new TtmlStyle() : ttmlStyle;
    }

    private static boolean isSupportedTag(String str) {
        return str.equals(TtmlNode.TAG_TT) || str.equals(TtmlNode.TAG_HEAD) || str.equals("body") || str.equals(TtmlNode.TAG_DIV) || str.equals(TtmlNode.TAG_P) || str.equals(TtmlNode.TAG_SPAN) || str.equals(TtmlNode.TAG_BR) || str.equals("style") || str.equals(TtmlNode.TAG_STYLING) || str.equals(TtmlNode.TAG_LAYOUT) || str.equals("region") || str.equals(TtmlNode.TAG_METADATA) || str.equals(TtmlNode.TAG_SMPTE_IMAGE) || str.equals(TtmlNode.TAG_SMPTE_DATA) || str.equals(TtmlNode.TAG_SMPTE_INFORMATION);
    }

    private CellResolution parseCellResolution(XmlPullParser xmlPullParser, CellResolution cellResolution) throws SubtitleDecoderException {
        String attributeValue = xmlPullParser.getAttributeValue(TTP, "cellResolution");
        if (attributeValue == null) {
            return cellResolution;
        }
        Matcher matcher = CELL_RESOLUTION.matcher(attributeValue);
        if (!matcher.matches()) {
            Log.w(TAG, "Ignoring malformed cell resolution: ".concat(attributeValue));
            return cellResolution;
        }
        try {
            int parseInt = Integer.parseInt(matcher.group(1));
            int parseInt2 = Integer.parseInt(matcher.group(2));
            if (parseInt != 0 && parseInt2 != 0) {
                return new CellResolution(parseInt, parseInt2);
            }
            throw new SubtitleDecoderException("Invalid cell resolution " + parseInt + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + parseInt2);
        } catch (NumberFormatException unused) {
            Log.w(TAG, "Ignoring malformed cell resolution: ".concat(attributeValue));
            return cellResolution;
        }
    }

    private static void parseFontSize(String str, TtmlStyle ttmlStyle) throws SubtitleDecoderException {
        Matcher matcher;
        String[] split = Util.split(str, "\\s+");
        if (split.length == 1) {
            matcher = FONT_SIZE.matcher(str);
        } else if (split.length == 2) {
            matcher = FONT_SIZE.matcher(split[1]);
            Log.w(TAG, "Multiple values in fontSize attribute. Picking the second value for vertical font size and ignoring the first.");
        } else {
            throw new SubtitleDecoderException(C2371HISPj7KHQ7.OooO0o0(new StringBuilder("Invalid number of entries for fontSize: "), split.length, "."));
        }
        if (matcher.matches()) {
            String group = matcher.group(3);
            group.getClass();
            char c = 65535;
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
                    ttmlStyle.setFontSizeUnit(3);
                    break;
                case 1:
                    ttmlStyle.setFontSizeUnit(2);
                    break;
                case 2:
                    ttmlStyle.setFontSizeUnit(1);
                    break;
                default:
                    throw new SubtitleDecoderException(OooOOO0.OooO00o("Invalid unit for fontSize: '", group, "'."));
            }
            ttmlStyle.setFontSize(Float.valueOf(matcher.group(1)).floatValue());
            return;
        }
        throw new SubtitleDecoderException(OooOOO0.OooO00o("Invalid expression for fontSize: '", str, "'."));
    }

    private FrameAndTickRate parseFrameAndTickRates(XmlPullParser xmlPullParser) throws SubtitleDecoderException {
        float f;
        String attributeValue = xmlPullParser.getAttributeValue(TTP, "frameRate");
        int parseInt = attributeValue != null ? Integer.parseInt(attributeValue) : 30;
        String attributeValue2 = xmlPullParser.getAttributeValue(TTP, "frameRateMultiplier");
        if (attributeValue2 != null) {
            String[] split = Util.split(attributeValue2, MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            if (split.length == 2) {
                f = ((float) Integer.parseInt(split[0])) / ((float) Integer.parseInt(split[1]));
            } else {
                throw new SubtitleDecoderException("frameRateMultiplier doesn't have 2 parts");
            }
        } else {
            f = 1.0f;
        }
        FrameAndTickRate frameAndTickRate = DEFAULT_FRAME_AND_TICK_RATE;
        int i = frameAndTickRate.subFrameRate;
        String attributeValue3 = xmlPullParser.getAttributeValue(TTP, "subFrameRate");
        if (attributeValue3 != null) {
            i = Integer.parseInt(attributeValue3);
        }
        int i2 = frameAndTickRate.tickRate;
        String attributeValue4 = xmlPullParser.getAttributeValue(TTP, "tickRate");
        if (attributeValue4 != null) {
            i2 = Integer.parseInt(attributeValue4);
        }
        return new FrameAndTickRate(((float) parseInt) * f, i, i2);
    }

    private Map<String, TtmlStyle> parseHeader(XmlPullParser xmlPullParser, Map<String, TtmlStyle> map, Map<String, TtmlRegion> map2, CellResolution cellResolution) throws IOException, XmlPullParserException {
        TtmlRegion parseRegionAttributes;
        do {
            xmlPullParser.next();
            if (XmlPullParserUtil.isStartTag(xmlPullParser, "style")) {
                String attributeValue = XmlPullParserUtil.getAttributeValue(xmlPullParser, "style");
                TtmlStyle parseStyleAttributes = parseStyleAttributes(xmlPullParser, new TtmlStyle());
                if (attributeValue != null) {
                    for (String str : parseStyleIds(attributeValue)) {
                        parseStyleAttributes.chain(map.get(str));
                    }
                }
                if (parseStyleAttributes.getId() != null) {
                    map.put(parseStyleAttributes.getId(), parseStyleAttributes);
                }
            } else if (XmlPullParserUtil.isStartTag(xmlPullParser, "region") && (parseRegionAttributes = parseRegionAttributes(xmlPullParser, cellResolution)) != null) {
                map2.put(parseRegionAttributes.id, parseRegionAttributes);
            }
        } while (!XmlPullParserUtil.isEndTag(xmlPullParser, TtmlNode.TAG_HEAD));
        return map;
    }

    private TtmlNode parseNode(XmlPullParser xmlPullParser, TtmlNode ttmlNode, Map<String, TtmlRegion> map, FrameAndTickRate frameAndTickRate) throws SubtitleDecoderException {
        long j;
        XmlPullParser xmlPullParser2 = xmlPullParser;
        TtmlNode ttmlNode2 = ttmlNode;
        FrameAndTickRate frameAndTickRate2 = frameAndTickRate;
        int attributeCount = xmlPullParser.getAttributeCount();
        TtmlStyle parseStyleAttributes = parseStyleAttributes(xmlPullParser2, (TtmlStyle) null);
        String[] strArr = null;
        long j2 = -9223372036854775807L;
        long j3 = -9223372036854775807L;
        long j4 = -9223372036854775807L;
        String str = "";
        for (int i = 0; i < attributeCount; i++) {
            String attributeName = xmlPullParser2.getAttributeName(i);
            String attributeValue = xmlPullParser2.getAttributeValue(i);
            attributeName.getClass();
            char c = 65535;
            switch (attributeName.hashCode()) {
                case -934795532:
                    if (attributeName.equals("region")) {
                        c = 0;
                        break;
                    }
                    break;
                case 99841:
                    if (attributeName.equals(ATTR_DURATION)) {
                        c = 1;
                        break;
                    }
                    break;
                case 100571:
                    if (attributeName.equals("end")) {
                        c = 2;
                        break;
                    }
                    break;
                case 93616297:
                    if (attributeName.equals(ATTR_BEGIN)) {
                        c = 3;
                        break;
                    }
                    break;
                case 109780401:
                    if (attributeName.equals("style")) {
                        c = 4;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    if (!map.containsKey(attributeValue)) {
                        break;
                    } else {
                        str = attributeValue;
                        continue;
                    }
                case 1:
                    j4 = parseTimeExpression(attributeValue, frameAndTickRate2);
                    break;
                case 2:
                    j3 = parseTimeExpression(attributeValue, frameAndTickRate2);
                    break;
                case 3:
                    j2 = parseTimeExpression(attributeValue, frameAndTickRate2);
                    break;
                case 4:
                    String[] parseStyleIds = parseStyleIds(attributeValue);
                    if (parseStyleIds.length > 0) {
                        strArr = parseStyleIds;
                        break;
                    }
                    break;
            }
            Map<String, TtmlRegion> map2 = map;
        }
        if (ttmlNode2 != null) {
            long j5 = ttmlNode2.startTimeUs;
            if (j5 != C.TIME_UNSET) {
                if (j2 != C.TIME_UNSET) {
                    j2 += j5;
                }
                if (j3 != C.TIME_UNSET) {
                    j3 += j5;
                }
            }
        }
        if (j3 == C.TIME_UNSET) {
            if (j4 != C.TIME_UNSET) {
                j = j2 + j4;
            } else if (ttmlNode2 != null) {
                long j6 = ttmlNode2.endTimeUs;
                if (j6 != C.TIME_UNSET) {
                    j = j6;
                }
            }
            return TtmlNode.buildNode(xmlPullParser.getName(), j2, j, parseStyleAttributes, strArr, str);
        }
        j = j3;
        return TtmlNode.buildNode(xmlPullParser.getName(), j2, j, parseStyleAttributes, strArr, str);
    }

    private TtmlRegion parseRegionAttributes(XmlPullParser xmlPullParser, CellResolution cellResolution) {
        float f;
        String attributeValue = XmlPullParserUtil.getAttributeValue(xmlPullParser, "id");
        if (attributeValue == null) {
            return null;
        }
        String attributeValue2 = XmlPullParserUtil.getAttributeValue(xmlPullParser, "origin");
        if (attributeValue2 != null) {
            Pattern pattern = PERCENTAGE_COORDINATES;
            Matcher matcher = pattern.matcher(attributeValue2);
            if (matcher.matches()) {
                int i = 1;
                try {
                    float parseFloat = Float.parseFloat(matcher.group(1)) / 100.0f;
                    float parseFloat2 = Float.parseFloat(matcher.group(2)) / 100.0f;
                    String attributeValue3 = XmlPullParserUtil.getAttributeValue(xmlPullParser, TtmlNode.ATTR_TTS_EXTENT);
                    if (attributeValue3 != null) {
                        Matcher matcher2 = pattern.matcher(attributeValue3);
                        if (matcher2.matches()) {
                            try {
                                float parseFloat3 = Float.parseFloat(matcher2.group(1)) / 100.0f;
                                float parseFloat4 = Float.parseFloat(matcher2.group(2)) / 100.0f;
                                String attributeValue4 = XmlPullParserUtil.getAttributeValue(xmlPullParser, TtmlNode.ATTR_TTS_DISPLAY_ALIGN);
                                if (attributeValue4 != null) {
                                    String lowerInvariant = Util.toLowerInvariant(attributeValue4);
                                    lowerInvariant.getClass();
                                    if (lowerInvariant.equals(TtmlNode.CENTER)) {
                                        f = (parseFloat4 / 2.0f) + parseFloat2;
                                    } else if (lowerInvariant.equals("after")) {
                                        f = parseFloat2 + parseFloat4;
                                        i = 2;
                                    }
                                    return new TtmlRegion(attributeValue, parseFloat, f, 0, i, parseFloat3, 1, 1.0f / ((float) cellResolution.rows));
                                }
                                i = 0;
                                f = parseFloat2;
                                return new TtmlRegion(attributeValue, parseFloat, f, 0, i, parseFloat3, 1, 1.0f / ((float) cellResolution.rows));
                            } catch (NumberFormatException unused) {
                                Log.w(TAG, "Ignoring region with malformed extent: ".concat(attributeValue2));
                                return null;
                            }
                        } else {
                            Log.w(TAG, "Ignoring region with unsupported extent: ".concat(attributeValue2));
                            return null;
                        }
                    } else {
                        Log.w(TAG, "Ignoring region without an extent");
                        return null;
                    }
                } catch (NumberFormatException unused2) {
                    Log.w(TAG, "Ignoring region with malformed origin: ".concat(attributeValue2));
                    return null;
                }
            } else {
                Log.w(TAG, "Ignoring region with unsupported origin: ".concat(attributeValue2));
                return null;
            }
        } else {
            Log.w(TAG, "Ignoring region without an origin");
            return null;
        }
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlStyle parseStyleAttributes(org.xmlpull.v1.XmlPullParser r13, com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlStyle r14) {
        /*
            r12 = this;
            r0 = 4
            r1 = 3
            r2 = 2
            r3 = -1
            r4 = 1
            int r5 = r13.getAttributeCount()
            r6 = 0
            r7 = r6
        L_0x000b:
            if (r7 >= r5) goto L_0x0212
            java.lang.String r8 = r13.getAttributeValue(r7)
            java.lang.String r9 = r13.getAttributeName(r7)
            r9.getClass()
            java.lang.String r10 = "TtmlDecoder"
            int r11 = r9.hashCode()
            switch(r11) {
                case -1550943582: goto L_0x007e;
                case -1224696685: goto L_0x0073;
                case -1065511464: goto L_0x0068;
                case -879295043: goto L_0x005d;
                case -734428249: goto L_0x0052;
                case 3355: goto L_0x0047;
                case 94842723: goto L_0x003c;
                case 365601008: goto L_0x0031;
                case 1287124693: goto L_0x0024;
                default: goto L_0x0021;
            }
        L_0x0021:
            r9 = r3
            goto L_0x0088
        L_0x0024:
            java.lang.String r11 = "backgroundColor"
            boolean r9 = r9.equals(r11)
            if (r9 != 0) goto L_0x002d
            goto L_0x0021
        L_0x002d:
            r9 = 8
            goto L_0x0088
        L_0x0031:
            java.lang.String r11 = "fontSize"
            boolean r9 = r9.equals(r11)
            if (r9 != 0) goto L_0x003a
            goto L_0x0021
        L_0x003a:
            r9 = 7
            goto L_0x0088
        L_0x003c:
            java.lang.String r11 = "color"
            boolean r9 = r9.equals(r11)
            if (r9 != 0) goto L_0x0045
            goto L_0x0021
        L_0x0045:
            r9 = 6
            goto L_0x0088
        L_0x0047:
            java.lang.String r11 = "id"
            boolean r9 = r9.equals(r11)
            if (r9 != 0) goto L_0x0050
            goto L_0x0021
        L_0x0050:
            r9 = 5
            goto L_0x0088
        L_0x0052:
            java.lang.String r11 = "fontWeight"
            boolean r9 = r9.equals(r11)
            if (r9 != 0) goto L_0x005b
            goto L_0x0021
        L_0x005b:
            r9 = r0
            goto L_0x0088
        L_0x005d:
            java.lang.String r11 = "textDecoration"
            boolean r9 = r9.equals(r11)
            if (r9 != 0) goto L_0x0066
            goto L_0x0021
        L_0x0066:
            r9 = r1
            goto L_0x0088
        L_0x0068:
            java.lang.String r11 = "textAlign"
            boolean r9 = r9.equals(r11)
            if (r9 != 0) goto L_0x0071
            goto L_0x0021
        L_0x0071:
            r9 = r2
            goto L_0x0088
        L_0x0073:
            java.lang.String r11 = "fontFamily"
            boolean r9 = r9.equals(r11)
            if (r9 != 0) goto L_0x007c
            goto L_0x0021
        L_0x007c:
            r9 = r4
            goto L_0x0088
        L_0x007e:
            java.lang.String r11 = "fontStyle"
            boolean r9 = r9.equals(r11)
            if (r9 != 0) goto L_0x0087
            goto L_0x0021
        L_0x0087:
            r9 = r6
        L_0x0088:
            switch(r9) {
                case 0: goto L_0x0201;
                case 1: goto L_0x01f8;
                case 2: goto L_0x0177;
                case 3: goto L_0x010f;
                case 4: goto L_0x00ff;
                case 5: goto L_0x00e9;
                case 6: goto L_0x00c9;
                case 7: goto L_0x00ad;
                case 8: goto L_0x008d;
                default: goto L_0x008b;
            }
        L_0x008b:
            goto L_0x020f
        L_0x008d:
            com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlStyle r14 = r12.createIfNull(r14)
            int r9 = com.mbridge.msdk.playercommon.exoplayer2.util.ColorParser.parseTtmlColor(r8)     // Catch:{ IllegalArgumentException -> 0x009a }
            r14.setBackgroundColor(r9)     // Catch:{ IllegalArgumentException -> 0x009a }
            goto L_0x020f
        L_0x009a:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r11 = "Failed parsing background value: "
            r9.<init>(r11)
            r9.append(r8)
            java.lang.String r8 = r9.toString()
            android.util.Log.w(r10, r8)
            goto L_0x020f
        L_0x00ad:
            com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlStyle r14 = r12.createIfNull(r14)     // Catch:{ SubtitleDecoderException -> 0x00b6 }
            parseFontSize(r8, r14)     // Catch:{ SubtitleDecoderException -> 0x00b6 }
            goto L_0x020f
        L_0x00b6:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r11 = "Failed parsing fontSize value: "
            r9.<init>(r11)
            r9.append(r8)
            java.lang.String r8 = r9.toString()
            android.util.Log.w(r10, r8)
            goto L_0x020f
        L_0x00c9:
            com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlStyle r14 = r12.createIfNull(r14)
            int r9 = com.mbridge.msdk.playercommon.exoplayer2.util.ColorParser.parseTtmlColor(r8)     // Catch:{ IllegalArgumentException -> 0x00d6 }
            r14.setFontColor(r9)     // Catch:{ IllegalArgumentException -> 0x00d6 }
            goto L_0x020f
        L_0x00d6:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r11 = "Failed parsing color value: "
            r9.<init>(r11)
            r9.append(r8)
            java.lang.String r8 = r9.toString()
            android.util.Log.w(r10, r8)
            goto L_0x020f
        L_0x00e9:
            java.lang.String r9 = r13.getName()
            java.lang.String r10 = "style"
            boolean r9 = r10.equals(r9)
            if (r9 == 0) goto L_0x020f
            com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlStyle r14 = r12.createIfNull(r14)
            com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlStyle r14 = r14.setId(r8)
            goto L_0x020f
        L_0x00ff:
            com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlStyle r14 = r12.createIfNull(r14)
            java.lang.String r9 = "bold"
            boolean r8 = r9.equalsIgnoreCase(r8)
            com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlStyle r14 = r14.setBold(r8)
            goto L_0x020f
        L_0x010f:
            java.lang.String r8 = com.mbridge.msdk.playercommon.exoplayer2.util.Util.toLowerInvariant(r8)
            r8.getClass()
            int r9 = r8.hashCode()
            switch(r9) {
                case -1461280213: goto L_0x0140;
                case -1026963764: goto L_0x0135;
                case 913457136: goto L_0x012a;
                case 1679736913: goto L_0x011f;
                default: goto L_0x011d;
            }
        L_0x011d:
            r8 = r3
            goto L_0x014a
        L_0x011f:
            java.lang.String r9 = "linethrough"
            boolean r8 = r8.equals(r9)
            if (r8 != 0) goto L_0x0128
            goto L_0x011d
        L_0x0128:
            r8 = r1
            goto L_0x014a
        L_0x012a:
            java.lang.String r9 = "nolinethrough"
            boolean r8 = r8.equals(r9)
            if (r8 != 0) goto L_0x0133
            goto L_0x011d
        L_0x0133:
            r8 = r2
            goto L_0x014a
        L_0x0135:
            java.lang.String r9 = "underline"
            boolean r8 = r8.equals(r9)
            if (r8 != 0) goto L_0x013e
            goto L_0x011d
        L_0x013e:
            r8 = r4
            goto L_0x014a
        L_0x0140:
            java.lang.String r9 = "nounderline"
            boolean r8 = r8.equals(r9)
            if (r8 != 0) goto L_0x0149
            goto L_0x011d
        L_0x0149:
            r8 = r6
        L_0x014a:
            switch(r8) {
                case 0: goto L_0x016d;
                case 1: goto L_0x0163;
                case 2: goto L_0x0159;
                case 3: goto L_0x014f;
                default: goto L_0x014d;
            }
        L_0x014d:
            goto L_0x020f
        L_0x014f:
            com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlStyle r14 = r12.createIfNull(r14)
            com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlStyle r14 = r14.setLinethrough(r4)
            goto L_0x020f
        L_0x0159:
            com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlStyle r14 = r12.createIfNull(r14)
            com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlStyle r14 = r14.setLinethrough(r6)
            goto L_0x020f
        L_0x0163:
            com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlStyle r14 = r12.createIfNull(r14)
            com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlStyle r14 = r14.setUnderline(r4)
            goto L_0x020f
        L_0x016d:
            com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlStyle r14 = r12.createIfNull(r14)
            com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlStyle r14 = r14.setUnderline(r6)
            goto L_0x020f
        L_0x0177:
            java.lang.String r8 = com.mbridge.msdk.playercommon.exoplayer2.util.Util.toLowerInvariant(r8)
            r8.getClass()
            int r9 = r8.hashCode()
            switch(r9) {
                case -1364013995: goto L_0x01b3;
                case 100571: goto L_0x01a8;
                case 3317767: goto L_0x019d;
                case 108511772: goto L_0x0192;
                case 109757538: goto L_0x0187;
                default: goto L_0x0185;
            }
        L_0x0185:
            r8 = r3
            goto L_0x01bd
        L_0x0187:
            java.lang.String r9 = "start"
            boolean r8 = r8.equals(r9)
            if (r8 != 0) goto L_0x0190
            goto L_0x0185
        L_0x0190:
            r8 = r0
            goto L_0x01bd
        L_0x0192:
            java.lang.String r9 = "right"
            boolean r8 = r8.equals(r9)
            if (r8 != 0) goto L_0x019b
            goto L_0x0185
        L_0x019b:
            r8 = r1
            goto L_0x01bd
        L_0x019d:
            java.lang.String r9 = "left"
            boolean r8 = r8.equals(r9)
            if (r8 != 0) goto L_0x01a6
            goto L_0x0185
        L_0x01a6:
            r8 = r2
            goto L_0x01bd
        L_0x01a8:
            java.lang.String r9 = "end"
            boolean r8 = r8.equals(r9)
            if (r8 != 0) goto L_0x01b1
            goto L_0x0185
        L_0x01b1:
            r8 = r4
            goto L_0x01bd
        L_0x01b3:
            java.lang.String r9 = "center"
            boolean r8 = r8.equals(r9)
            if (r8 != 0) goto L_0x01bc
            goto L_0x0185
        L_0x01bc:
            r8 = r6
        L_0x01bd:
            switch(r8) {
                case 0: goto L_0x01ed;
                case 1: goto L_0x01e2;
                case 2: goto L_0x01d7;
                case 3: goto L_0x01cc;
                case 4: goto L_0x01c1;
                default: goto L_0x01c0;
            }
        L_0x01c0:
            goto L_0x020f
        L_0x01c1:
            com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlStyle r14 = r12.createIfNull(r14)
            android.text.Layout$Alignment r8 = android.text.Layout.Alignment.ALIGN_NORMAL
            com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlStyle r14 = r14.setTextAlign(r8)
            goto L_0x020f
        L_0x01cc:
            com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlStyle r14 = r12.createIfNull(r14)
            android.text.Layout$Alignment r8 = android.text.Layout.Alignment.ALIGN_OPPOSITE
            com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlStyle r14 = r14.setTextAlign(r8)
            goto L_0x020f
        L_0x01d7:
            com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlStyle r14 = r12.createIfNull(r14)
            android.text.Layout$Alignment r8 = android.text.Layout.Alignment.ALIGN_NORMAL
            com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlStyle r14 = r14.setTextAlign(r8)
            goto L_0x020f
        L_0x01e2:
            com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlStyle r14 = r12.createIfNull(r14)
            android.text.Layout$Alignment r8 = android.text.Layout.Alignment.ALIGN_OPPOSITE
            com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlStyle r14 = r14.setTextAlign(r8)
            goto L_0x020f
        L_0x01ed:
            com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlStyle r14 = r12.createIfNull(r14)
            android.text.Layout$Alignment r8 = android.text.Layout.Alignment.ALIGN_CENTER
            com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlStyle r14 = r14.setTextAlign(r8)
            goto L_0x020f
        L_0x01f8:
            com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlStyle r14 = r12.createIfNull(r14)
            com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlStyle r14 = r14.setFontFamily(r8)
            goto L_0x020f
        L_0x0201:
            com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlStyle r14 = r12.createIfNull(r14)
            java.lang.String r9 = "italic"
            boolean r8 = r9.equalsIgnoreCase(r8)
            com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlStyle r14 = r14.setItalic(r8)
        L_0x020f:
            int r7 = r7 + r4
            goto L_0x000b
        L_0x0212:
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlDecoder.parseStyleAttributes(org.xmlpull.v1.XmlPullParser, com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlStyle):com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlStyle");
    }

    private String[] parseStyleIds(String str) {
        String trim = str.trim();
        return trim.isEmpty() ? new String[0] : Util.split(trim, "\\s+");
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x009d, code lost:
        if (r13.equals("ms") == false) goto L_0x0095;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x00d4, code lost:
        r8 = r8 / r13;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x00dc, code lost:
        r8 = r8 * r13;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static long parseTimeExpression(java.lang.String r13, com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlDecoder.FrameAndTickRate r14) throws com.mbridge.msdk.playercommon.exoplayer2.text.SubtitleDecoderException {
        /*
            r0 = 4
            r1 = 3
            java.util.regex.Pattern r2 = CLOCK_TIME
            java.util.regex.Matcher r2 = r2.matcher(r13)
            boolean r3 = r2.matches()
            r4 = 4696837146684686336(0x412e848000000000, double:1000000.0)
            r6 = 2
            r7 = 1
            if (r3 == 0) goto L_0x0072
            java.lang.String r13 = r2.group(r7)
            long r7 = java.lang.Long.parseLong(r13)
            r9 = 3600(0xe10, double:1.7786E-320)
            long r7 = r7 * r9
            double r7 = (double) r7
            java.lang.String r13 = r2.group(r6)
            long r9 = java.lang.Long.parseLong(r13)
            r11 = 60
            long r9 = r9 * r11
            double r9 = (double) r9
            double r7 = r7 + r9
            java.lang.String r13 = r2.group(r1)
            long r9 = java.lang.Long.parseLong(r13)
            double r9 = (double) r9
            double r7 = r7 + r9
            java.lang.String r13 = r2.group(r0)
            r0 = 0
            if (r13 == 0) goto L_0x0045
            double r9 = java.lang.Double.parseDouble(r13)
            goto L_0x0046
        L_0x0045:
            r9 = r0
        L_0x0046:
            double r7 = r7 + r9
            r13 = 5
            java.lang.String r13 = r2.group(r13)
            if (r13 == 0) goto L_0x0058
            long r9 = java.lang.Long.parseLong(r13)
            float r13 = (float) r9
            float r3 = r14.effectiveFrameRate
            float r13 = r13 / r3
            double r9 = (double) r13
            goto L_0x0059
        L_0x0058:
            r9 = r0
        L_0x0059:
            double r7 = r7 + r9
            r13 = 6
            java.lang.String r13 = r2.group(r13)
            if (r13 == 0) goto L_0x006e
            long r0 = java.lang.Long.parseLong(r13)
            double r0 = (double) r0
            int r13 = r14.subFrameRate
            double r2 = (double) r13
            double r0 = r0 / r2
            float r13 = r14.effectiveFrameRate
            double r13 = (double) r13
            double r0 = r0 / r13
        L_0x006e:
            double r7 = r7 + r0
            double r7 = r7 * r4
            long r13 = (long) r7
            return r13
        L_0x0072:
            java.util.regex.Pattern r2 = OFFSET_TIME
            java.util.regex.Matcher r2 = r2.matcher(r13)
            boolean r3 = r2.matches()
            if (r3 == 0) goto L_0x00eb
            java.lang.String r13 = r2.group(r7)
            double r8 = java.lang.Double.parseDouble(r13)
            java.lang.String r13 = r2.group(r6)
            r13.getClass()
            r2 = -1
            int r3 = r13.hashCode()
            switch(r3) {
                case 102: goto L_0x00c1;
                case 104: goto L_0x00b6;
                case 109: goto L_0x00ab;
                case 116: goto L_0x00a0;
                case 3494: goto L_0x0097;
                default: goto L_0x0095;
            }
        L_0x0095:
            r0 = r2
            goto L_0x00cb
        L_0x0097:
            java.lang.String r1 = "ms"
            boolean r13 = r13.equals(r1)
            if (r13 != 0) goto L_0x00cb
            goto L_0x0095
        L_0x00a0:
            java.lang.String r0 = "t"
            boolean r13 = r13.equals(r0)
            if (r13 != 0) goto L_0x00a9
            goto L_0x0095
        L_0x00a9:
            r0 = r1
            goto L_0x00cb
        L_0x00ab:
            java.lang.String r0 = "m"
            boolean r13 = r13.equals(r0)
            if (r13 != 0) goto L_0x00b4
            goto L_0x0095
        L_0x00b4:
            r0 = r6
            goto L_0x00cb
        L_0x00b6:
            java.lang.String r0 = "h"
            boolean r13 = r13.equals(r0)
            if (r13 != 0) goto L_0x00bf
            goto L_0x0095
        L_0x00bf:
            r0 = r7
            goto L_0x00cb
        L_0x00c1:
            java.lang.String r0 = "f"
            boolean r13 = r13.equals(r0)
            if (r13 != 0) goto L_0x00ca
            goto L_0x0095
        L_0x00ca:
            r0 = 0
        L_0x00cb:
            switch(r0) {
                case 0: goto L_0x00e4;
                case 1: goto L_0x00de;
                case 2: goto L_0x00da;
                case 3: goto L_0x00d6;
                case 4: goto L_0x00cf;
                default: goto L_0x00ce;
            }
        L_0x00ce:
            goto L_0x00e8
        L_0x00cf:
            r13 = 4652007308841189376(0x408f400000000000, double:1000.0)
        L_0x00d4:
            double r8 = r8 / r13
            goto L_0x00e8
        L_0x00d6:
            int r13 = r14.tickRate
            double r13 = (double) r13
            goto L_0x00d4
        L_0x00da:
            r13 = 4633641066610819072(0x404e000000000000, double:60.0)
        L_0x00dc:
            double r8 = r8 * r13
            goto L_0x00e8
        L_0x00de:
            r13 = 4660134898793709568(0x40ac200000000000, double:3600.0)
            goto L_0x00dc
        L_0x00e4:
            float r13 = r14.effectiveFrameRate
            double r13 = (double) r13
            goto L_0x00d4
        L_0x00e8:
            double r8 = r8 * r4
            long r13 = (long) r8
            return r13
        L_0x00eb:
            com.mbridge.msdk.playercommon.exoplayer2.text.SubtitleDecoderException r14 = new com.mbridge.msdk.playercommon.exoplayer2.text.SubtitleDecoderException
            java.lang.String r0 = "Malformed time expression: "
            java.lang.String r13 = oOOO0O0O.OoooOoo.C0810OooO0o.OooO0o(r0, r13)
            r14.<init>(r13)
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlDecoder.parseTimeExpression(java.lang.String, com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlDecoder$FrameAndTickRate):long");
    }

    public TtmlSubtitle decode(byte[] bArr, int i, boolean z) throws SubtitleDecoderException {
        try {
            XmlPullParser newPullParser = this.xmlParserFactory.newPullParser();
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            TtmlSubtitle ttmlSubtitle = null;
            hashMap2.put("", new TtmlRegion((String) null));
            int i2 = 0;
            newPullParser.setInput(new ByteArrayInputStream(bArr, 0, i), (String) null);
            ArrayDeque arrayDeque = new ArrayDeque();
            FrameAndTickRate frameAndTickRate = DEFAULT_FRAME_AND_TICK_RATE;
            CellResolution cellResolution = DEFAULT_CELL_RESOLUTION;
            for (int eventType = newPullParser.getEventType(); eventType != 1; eventType = newPullParser.getEventType()) {
                TtmlNode ttmlNode = (TtmlNode) arrayDeque.peek();
                if (i2 == 0) {
                    String name = newPullParser.getName();
                    if (eventType == 2) {
                        if (TtmlNode.TAG_TT.equals(name)) {
                            frameAndTickRate = parseFrameAndTickRates(newPullParser);
                            cellResolution = parseCellResolution(newPullParser, DEFAULT_CELL_RESOLUTION);
                        }
                        if (!isSupportedTag(name)) {
                            Log.i(TAG, "Ignoring unsupported tag: " + newPullParser.getName());
                        } else if (TtmlNode.TAG_HEAD.equals(name)) {
                            parseHeader(newPullParser, hashMap, hashMap2, cellResolution);
                        } else {
                            try {
                                TtmlNode parseNode = parseNode(newPullParser, ttmlNode, hashMap2, frameAndTickRate);
                                arrayDeque.push(parseNode);
                                if (ttmlNode != null) {
                                    ttmlNode.addChild(parseNode);
                                }
                            } catch (SubtitleDecoderException e) {
                                Log.w(TAG, "Suppressing parser error", e);
                            }
                        }
                    } else if (eventType == 4) {
                        ttmlNode.addChild(TtmlNode.buildTextNode(newPullParser.getText()));
                    } else if (eventType == 3) {
                        if (newPullParser.getName().equals(TtmlNode.TAG_TT)) {
                            ttmlSubtitle = new TtmlSubtitle((TtmlNode) arrayDeque.peek(), hashMap, hashMap2);
                        }
                        arrayDeque.pop();
                    }
                    newPullParser.next();
                } else if (eventType != 2) {
                    if (eventType == 3) {
                        i2--;
                    }
                    newPullParser.next();
                }
                i2++;
                newPullParser.next();
            }
            return ttmlSubtitle;
        } catch (XmlPullParserException e2) {
            throw new SubtitleDecoderException("Unable to decode source", e2);
        } catch (IOException e3) {
            throw new IllegalStateException("Unexpected error when reading input.", e3);
        }
    }
}
