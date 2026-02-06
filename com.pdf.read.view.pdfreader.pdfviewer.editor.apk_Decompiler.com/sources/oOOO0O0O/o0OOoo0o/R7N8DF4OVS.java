package oOOO0O0O.o0OOoO0o;

import com.google.common.collect.ImmutableList;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.o0Ooo.o00O0O;
import org.xmlpull.v1.XmlPullParser;

public abstract class R7N8DF4OVS {
    private static final String[] DESCRIPTION_MICRO_VIDEO_OFFSET_ATTRIBUTE_NAMES = {"Camera:MicroVideoOffset", "GCamera:MicroVideoOffset"};
    private static final String[] DESCRIPTION_MOTION_PHOTO_PRESENTATION_TIMESTAMP_ATTRIBUTE_NAMES = {"Camera:MotionPhotoPresentationTimestampUs", "GCamera:MotionPhotoPresentationTimestampUs", "Camera:MicroVideoPresentationTimestampUs", "GCamera:MicroVideoPresentationTimestampUs"};
    private static final String[] MOTION_PHOTO_ATTRIBUTE_NAMES = {"Camera:MotionPhoto", "GCamera:MotionPhoto", "Camera:MicroVideo", "GCamera:MicroVideo"};
    private static final String TAG = "MotionPhotoXmpParser";

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x005f, code lost:
        if (r8 == -1) goto L_0x0065;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static oOOO0O0O.o00O0oO.DxDJysLV5r HISPj7KHQ7(java.lang.String r21) {
        /*
            org.xmlpull.v1.XmlPullParserFactory r0 = org.xmlpull.v1.XmlPullParserFactory.newInstance()
            org.xmlpull.v1.XmlPullParser r0 = r0.newPullParser()
            java.io.StringReader r1 = new java.io.StringReader
            r2 = r21
            r1.<init>(r2)
            r0.setInput(r1)
            r0.next()
            java.lang.String r1 = "x:xmpmeta"
            boolean r2 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.Oooo00o(r0, r1)
            r3 = 0
            if (r2 == 0) goto L_0x00d3
            com.google.common.collect.ImmutableList r2 = com.google.common.collect.ImmutableList.of()
            r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r6 = r4
        L_0x0028:
            r0.next()
            java.lang.String r8 = "rdf:Description"
            boolean r8 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.Oooo00o(r0, r8)
            if (r8 == 0) goto L_0x009f
            java.lang.String[] r2 = MOTION_PHOTO_ATTRIBUTE_NAMES
            int r6 = r2.length
            r7 = 0
            r8 = r7
        L_0x0038:
            if (r8 >= r6) goto L_0x009e
            r9 = r2[r8]
            java.lang.String r9 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooOoO(r0, r9)
            if (r9 == 0) goto L_0x009b
            int r2 = java.lang.Integer.parseInt(r9)
            r6 = 1
            if (r2 != r6) goto L_0x009e
            java.lang.String[] r2 = DESCRIPTION_MOTION_PHOTO_PRESENTATION_TIMESTAMP_ATTRIBUTE_NAMES
            int r6 = r2.length
            r8 = r7
        L_0x004d:
            if (r8 >= r6) goto L_0x0065
            r9 = r2[r8]
            java.lang.String r9 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooOoO(r0, r9)
            if (r9 == 0) goto L_0x0062
            long r8 = java.lang.Long.parseLong(r9)
            r10 = -1
            int r2 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r2 != 0) goto L_0x0066
            goto L_0x0065
        L_0x0062:
            int r8 = r8 + 1
            goto L_0x004d
        L_0x0065:
            r8 = r4
        L_0x0066:
            java.lang.String[] r2 = DESCRIPTION_MICRO_VIDEO_OFFSET_ATTRIBUTE_NAMES
            int r6 = r2.length
        L_0x0069:
            if (r7 >= r6) goto L_0x0095
            r10 = r2[r7]
            java.lang.String r10 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooOoO(r0, r10)
            if (r10 == 0) goto L_0x0092
            long r13 = java.lang.Long.parseLong(r10)
            oOOO0O0O.o0OOoO0o.Wja3o2vx62 r2 = new oOOO0O0O.o0OOoO0o.Wja3o2vx62
            r17 = 0
            r19 = 0
            java.lang.String r16 = "image/jpeg"
            r15 = r2
            r15.<init>(r16, r17, r19)
            oOOO0O0O.o0OOoO0o.Wja3o2vx62 r6 = new oOOO0O0O.o0OOoO0o.Wja3o2vx62
            r15 = 0
            java.lang.String r12 = "video/mp4"
            r11 = r6
            r11.<init>(r12, r13, r15)
            com.google.common.collect.ImmutableList r2 = com.google.common.collect.ImmutableList.of(r2, r6)
            goto L_0x0099
        L_0x0092:
            int r7 = r7 + 1
            goto L_0x0069
        L_0x0095:
            com.google.common.collect.ImmutableList r2 = com.google.common.collect.ImmutableList.of()
        L_0x0099:
            r6 = r8
            goto L_0x00c0
        L_0x009b:
            int r8 = r8 + 1
            goto L_0x0038
        L_0x009e:
            return r3
        L_0x009f:
            java.lang.String r8 = "Container:Directory"
            boolean r8 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.Oooo00o(r0, r8)
            if (r8 == 0) goto L_0x00b0
            java.lang.String r2 = "Container"
            java.lang.String r8 = "Item"
            com.google.common.collect.ImmutableList r2 = Wja3o2vx62(r0, r2, r8)
            goto L_0x00c0
        L_0x00b0:
            java.lang.String r8 = "GContainer:Directory"
            boolean r8 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.Oooo00o(r0, r8)
            if (r8 == 0) goto L_0x00c0
            java.lang.String r2 = "GContainer"
            java.lang.String r8 = "GContainerItem"
            com.google.common.collect.ImmutableList r2 = Wja3o2vx62(r0, r2, r8)
        L_0x00c0:
            boolean r8 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooOooo(r0, r1)
            if (r8 == 0) goto L_0x0028
            boolean r0 = r2.isEmpty()
            if (r0 == 0) goto L_0x00cd
            return r3
        L_0x00cd:
            oOOO0O0O.o00O0oO.DxDJysLV5r r0 = new oOOO0O0O.o00O0oO.DxDJysLV5r
            r0.<init>(r6, r2)
            return r0
        L_0x00d3:
            java.lang.String r0 = "Couldn't find xmp metadata"
            com.google.android.exoplayer2.ParserException r0 = com.google.android.exoplayer2.ParserException.createForMalformedContainer(r0, r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OOoO0o.R7N8DF4OVS.HISPj7KHQ7(java.lang.String):oOOO0O0O.o00O0oO.DxDJysLV5r");
    }

    public static ImmutableList Wja3o2vx62(XmlPullParser xmlPullParser, String str, String str2) {
        o00O0O builder = ImmutableList.builder();
        String concat = str.concat(":Item");
        String concat2 = str.concat(":Directory");
        do {
            xmlPullParser.next();
            if (C4651Wja3o2vx62.Oooo00o(xmlPullParser, concat)) {
                String concat3 = str2.concat(":Mime");
                String concat4 = str2.concat(":Semantic");
                String concat5 = str2.concat(":Length");
                String concat6 = str2.concat(":Padding");
                String OooOoO = C4651Wja3o2vx62.OooOoO(xmlPullParser, concat3);
                String OooOoO2 = C4651Wja3o2vx62.OooOoO(xmlPullParser, concat4);
                String OooOoO3 = C4651Wja3o2vx62.OooOoO(xmlPullParser, concat5);
                String OooOoO4 = C4651Wja3o2vx62.OooOoO(xmlPullParser, concat6);
                if (OooOoO == null || OooOoO2 == null) {
                    return ImmutableList.of();
                }
                builder.Ooooo0o(new C4373Wja3o2vx62(OooOoO, OooOoO3 != null ? Long.parseLong(OooOoO3) : 0, OooOoO4 != null ? Long.parseLong(OooOoO4) : 0));
            }
        } while (!C4651Wja3o2vx62.OooOooo(xmlPullParser, concat2));
        return builder.OoooooO();
    }
}
