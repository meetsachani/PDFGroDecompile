package oOOO0O0O.oOooo0o;

import android.content.Context;
import android.util.TypedValue;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.oOooo0o.OooOO0O  reason: case insensitive filesystem */
public final class C3496OooOO0O {
    private static final String TAG_ACTION = "action";
    private static final String TAG_ARGUMENT = "argument";
    private static final String TAG_DEEP_LINK = "deepLink";
    private static final String TAG_INCLUDE = "include";
    private static final ThreadLocal<TypedValue> sTmpValue = new ThreadLocal<>();
    private final Context context;
    private final C3509OooOoO navigatorProvider;

    public C3496OooOO0O(Context context2, C3509OooOoO oooOoO) {
        C8255OooO0o0.OooOOO0(context2, "context");
        C8255OooO0o0.OooOOO0(oooOoO, "navigatorProvider");
        this.context = context2;
        this.navigatorProvider = oooOoO;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v0, resolved type: oOOO0O0O.oOooo0o.OooOo0O} */
    /* JADX WARNING: type inference failed for: r1v0, types: [java.lang.Object, oOOO0O0O.oOooo0o.BsUTWEAMAI] */
    /* JADX WARNING: Can't wrap try/catch for region: R(5:146|147|148|149|150) */
    /* JADX WARNING: Code restructure failed: missing block: B:147:?, code lost:
        r8.BsUTWEAMAI(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:149:?, code lost:
        r11.BsUTWEAMAI(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:150:0x02b5, code lost:
        r8 = r11;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:152:?, code lost:
        r10.BsUTWEAMAI(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:153:0x02ba, code lost:
        r8 = r10;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:154:0x02bc, code lost:
        r8 = r9;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:146:0x02ae */
    /* JADX WARNING: Missing exception handler attribute for start block: B:148:0x02b2 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:151:0x02b7 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:161:0x02ca  */
    /* JADX WARNING: Removed duplicated region for block: B:163:0x02cf  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static oOOO0O0O.oOooo0o.C3515R7N8DF4OVS eyd3OXAZgV(android.content.res.TypedArray r20, android.content.res.Resources r21, int r22) {
        /*
            r0 = r20
            oOOO0O0O.oOooo0o.BsUTWEAMAI r1 = new oOOO0O0O.oOooo0o.BsUTWEAMAI
            r1.<init>()
            r2 = 3
            r3 = 0
            boolean r4 = r0.getBoolean(r2, r3)
            r1.eyd3OXAZgV(r4)
            java.lang.ThreadLocal<android.util.TypedValue> r4 = sTmpValue
            java.lang.Object r5 = r4.get()
            android.util.TypedValue r5 = (android.util.TypedValue) r5
            if (r5 != 0) goto L_0x0022
            android.util.TypedValue r5 = new android.util.TypedValue
            r5.<init>()
            r4.set(r5)
        L_0x0022:
            r4 = 2
            java.lang.String r6 = r0.getString(r4)
            oOOO0O0O.oOooo0o.OooOOOo r7 = oOOO0O0O.oOooo0o.C3507OooOo0O.Wja3o2vx62
            oOOO0O0O.oOooo0o.OooOOOo r8 = oOOO0O0O.oOooo0o.C3507OooOo0O.BsUTWEAMAI
            oOOO0O0O.oOooo0o.OooOOOo r9 = oOOO0O0O.oOooo0o.C3507OooOo0O.OooO0o0
            oOOO0O0O.oOooo0o.OooOOOo r10 = oOOO0O0O.oOooo0o.C3507OooOo0O.OooO0O0
            oOOO0O0O.oOooo0o.OooOOOo r11 = oOOO0O0O.oOooo0o.C3507OooOo0O.SJowARcXwM
            oOOO0O0O.oOooo0o.OooOOOo r12 = oOOO0O0O.oOooo0o.C3507OooOo0O.HISPj7KHQ7
            java.lang.String r13 = "boolean"
            java.lang.String r14 = "integer"
            java.lang.String r15 = "float"
            r16 = 0
            if (r6 == 0) goto L_0x019b
            java.lang.String r2 = r21.getResourcePackageName(r22)
            boolean r17 = r14.equals(r6)
            if (r17 == 0) goto L_0x004c
            r19 = r1
            r2 = r12
            goto L_0x019f
        L_0x004c:
            java.lang.String r4 = "integer[]"
            boolean r4 = r4.equals(r6)
            if (r4 == 0) goto L_0x005a
            oOOO0O0O.oOooo0o.OooOOOO r2 = oOOO0O0O.oOooo0o.C3507OooOo0O.eyd3OXAZgV
        L_0x0056:
            r19 = r1
            goto L_0x019f
        L_0x005a:
            java.lang.String r4 = "List<Int>"
            boolean r4 = r4.equals(r6)
            if (r4 == 0) goto L_0x0065
            oOOO0O0O.oOooo0o.OooOOOO r2 = oOOO0O0O.oOooo0o.C3507OooOo0O.DxDJysLV5r
            goto L_0x0056
        L_0x0065:
            java.lang.String r4 = "long"
            boolean r4 = r4.equals(r6)
            if (r4 == 0) goto L_0x0072
            r19 = r1
            r2 = r8
            goto L_0x019f
        L_0x0072:
            java.lang.String r4 = "long[]"
            boolean r4 = r4.equals(r6)
            if (r4 == 0) goto L_0x007d
            oOOO0O0O.oOooo0o.OooOOOO r2 = oOOO0O0O.oOooo0o.C3507OooOo0O.R7N8DF4OVS
            goto L_0x0056
        L_0x007d:
            java.lang.String r4 = "List<Long>"
            boolean r4 = r4.equals(r6)
            if (r4 == 0) goto L_0x0088
            oOOO0O0O.oOooo0o.OooOOOO r2 = oOOO0O0O.oOooo0o.C3507OooOo0O.cWbN6pumKk
            goto L_0x0056
        L_0x0088:
            boolean r4 = r13.equals(r6)
            if (r4 == 0) goto L_0x0093
            r19 = r1
            r2 = r10
            goto L_0x019f
        L_0x0093:
            java.lang.String r4 = "boolean[]"
            boolean r4 = r4.equals(r6)
            if (r4 == 0) goto L_0x009e
            oOOO0O0O.oOooo0o.OooOOOO r2 = oOOO0O0O.oOooo0o.C3507OooOo0O.OooO0OO
            goto L_0x0056
        L_0x009e:
            java.lang.String r4 = "List<Boolean>"
            boolean r4 = r4.equals(r6)
            if (r4 == 0) goto L_0x00a9
            oOOO0O0O.oOooo0o.OooOOOO r2 = oOOO0O0O.oOooo0o.C3507OooOo0O.OooO0Oo
            goto L_0x0056
        L_0x00a9:
            java.lang.String r4 = "string"
            boolean r4 = r4.equals(r6)
            if (r4 == 0) goto L_0x00b6
        L_0x00b1:
            r19 = r1
            r2 = r9
            goto L_0x019f
        L_0x00b6:
            java.lang.String r4 = "string[]"
            boolean r4 = r4.equals(r6)
            if (r4 == 0) goto L_0x00c1
            oOOO0O0O.oOooo0o.OooOOOO r2 = oOOO0O0O.oOooo0o.C3507OooOo0O.OooO0o
            goto L_0x0056
        L_0x00c1:
            java.lang.String r4 = "List<String>"
            boolean r4 = r4.equals(r6)
            if (r4 == 0) goto L_0x00cc
            oOOO0O0O.oOooo0o.OooOOOO r2 = oOOO0O0O.oOooo0o.C3507OooOo0O.OooO0oO
            goto L_0x0056
        L_0x00cc:
            boolean r4 = r15.equals(r6)
            if (r4 == 0) goto L_0x00d7
            r19 = r1
            r2 = r11
            goto L_0x019f
        L_0x00d7:
            java.lang.String r4 = "float[]"
            boolean r4 = r4.equals(r6)
            if (r4 == 0) goto L_0x00e3
            oOOO0O0O.oOooo0o.OooOOOO r2 = oOOO0O0O.oOooo0o.C3507OooOo0O.OyIbF7L6XB
            goto L_0x0056
        L_0x00e3:
            java.lang.String r4 = "List<Float>"
            boolean r4 = r4.equals(r6)
            if (r4 == 0) goto L_0x00ef
            oOOO0O0O.oOooo0o.OooOOOO r2 = oOOO0O0O.oOooo0o.C3507OooOo0O.OooO00o
            goto L_0x0056
        L_0x00ef:
            java.lang.String r4 = "reference"
            boolean r4 = r4.equals(r6)
            if (r4 == 0) goto L_0x00fc
            r19 = r1
            r2 = r7
            goto L_0x019f
        L_0x00fc:
            int r4 = r6.length()
            if (r4 != 0) goto L_0x0103
            goto L_0x00b1
        L_0x0103:
            java.lang.String r4 = "."
            boolean r4 = oOOO0O0O.oO0oOo00.C8337OooOOo0.o0ooOOo(r6, r4, r3)     // Catch:{ ClassNotFoundException -> 0x0112 }
            if (r4 == 0) goto L_0x0115
            if (r2 == 0) goto L_0x0115
            java.lang.String r2 = r2.concat(r6)     // Catch:{ ClassNotFoundException -> 0x0112 }
            goto L_0x0116
        L_0x0112:
            r0 = move-exception
            goto L_0x0195
        L_0x0115:
            r2 = r6
        L_0x0116:
            java.lang.String r4 = "[]"
            boolean r4 = oOOO0O0O.oO0oOo00.C8337OooOOo0.o00O0O(r6, r4, r3)     // Catch:{ ClassNotFoundException -> 0x0112 }
            if (r4 == 0) goto L_0x0132
            int r18 = r2.length()     // Catch:{ ClassNotFoundException -> 0x0112 }
            r19 = r1
            r17 = 2
            int r1 = r18 + -2
            java.lang.String r2 = r2.substring(r3, r1)     // Catch:{ ClassNotFoundException -> 0x0112 }
            java.lang.String r1 = "substring(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r2, r1)     // Catch:{ ClassNotFoundException -> 0x0112 }
            goto L_0x0134
        L_0x0132:
            r19 = r1
        L_0x0134:
            java.lang.Class r1 = java.lang.Class.forName(r2)     // Catch:{ ClassNotFoundException -> 0x0112 }
            java.lang.Class<android.os.Parcelable> r3 = android.os.Parcelable.class
            boolean r3 = r3.isAssignableFrom(r1)     // Catch:{ ClassNotFoundException -> 0x0112 }
            if (r3 == 0) goto L_0x014e
            if (r4 == 0) goto L_0x0148
            oOOO0O0O.oOooo0o.OooOOo r3 = new oOOO0O0O.oOooo0o.OooOOo     // Catch:{ ClassNotFoundException -> 0x0112 }
            r3.<init>(r1)     // Catch:{ ClassNotFoundException -> 0x0112 }
            goto L_0x0176
        L_0x0148:
            oOOO0O0O.oOooo0o.OooOOoo r3 = new oOOO0O0O.oOooo0o.OooOOoo     // Catch:{ ClassNotFoundException -> 0x0112 }
            r3.<init>(r1)     // Catch:{ ClassNotFoundException -> 0x0112 }
            goto L_0x0176
        L_0x014e:
            java.lang.Class<java.lang.Enum> r3 = java.lang.Enum.class
            boolean r3 = r3.isAssignableFrom(r1)     // Catch:{ ClassNotFoundException -> 0x0112 }
            if (r3 == 0) goto L_0x015e
            if (r4 != 0) goto L_0x015e
            oOOO0O0O.oOooo0o.OooOOo0 r3 = new oOOO0O0O.oOooo0o.OooOOo0     // Catch:{ ClassNotFoundException -> 0x0112 }
            r3.<init>(r1)     // Catch:{ ClassNotFoundException -> 0x0112 }
            goto L_0x0176
        L_0x015e:
            java.lang.Class<java.io.Serializable> r3 = java.io.Serializable.class
            boolean r3 = r3.isAssignableFrom(r1)     // Catch:{ ClassNotFoundException -> 0x0112 }
            if (r3 == 0) goto L_0x0174
            if (r4 == 0) goto L_0x016e
            oOOO0O0O.oOooo0o.OooOo00 r3 = new oOOO0O0O.oOooo0o.OooOo00     // Catch:{ ClassNotFoundException -> 0x0112 }
            r3.<init>(r1)     // Catch:{ ClassNotFoundException -> 0x0112 }
            goto L_0x0176
        L_0x016e:
            oOOO0O0O.oOooo0o.OooOo0 r3 = new oOOO0O0O.oOooo0o.OooOo0     // Catch:{ ClassNotFoundException -> 0x0112 }
            r3.<init>(r1)     // Catch:{ ClassNotFoundException -> 0x0112 }
            goto L_0x0176
        L_0x0174:
            r3 = r16
        L_0x0176:
            if (r3 == 0) goto L_0x017a
            r2 = r3
            goto L_0x019f
        L_0x017a:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ ClassNotFoundException -> 0x0112 }
            r0.<init>()     // Catch:{ ClassNotFoundException -> 0x0112 }
            r0.append(r2)     // Catch:{ ClassNotFoundException -> 0x0112 }
            java.lang.String r1 = " is not Serializable or Parcelable."
            r0.append(r1)     // Catch:{ ClassNotFoundException -> 0x0112 }
            java.lang.String r0 = r0.toString()     // Catch:{ ClassNotFoundException -> 0x0112 }
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException     // Catch:{ ClassNotFoundException -> 0x0112 }
            java.lang.String r0 = r0.toString()     // Catch:{ ClassNotFoundException -> 0x0112 }
            r1.<init>(r0)     // Catch:{ ClassNotFoundException -> 0x0112 }
            throw r1     // Catch:{ ClassNotFoundException -> 0x0112 }
        L_0x0195:
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            r1.<init>(r0)
            throw r1
        L_0x019b:
            r19 = r1
            r2 = r16
        L_0x019f:
            r1 = 1
            boolean r3 = r0.getValue(r1, r5)
            if (r3 == 0) goto L_0x01c1
            java.lang.String r3 = "' for "
            java.lang.String r4 = "unsupported value '"
            r1 = 16
            if (r2 != r7) goto L_0x01e9
            int r0 = r5.resourceId
            if (r0 == 0) goto L_0x01b4
            r3 = r0
            goto L_0x01bd
        L_0x01b4:
            int r0 = r5.type
            if (r0 != r1) goto L_0x01c6
            int r0 = r5.data
            if (r0 != 0) goto L_0x01c6
            r3 = 0
        L_0x01bd:
            java.lang.Integer r16 = java.lang.Integer.valueOf(r3)
        L_0x01c1:
            r7 = r2
        L_0x01c2:
            r0 = r16
            goto L_0x02c6
        L_0x01c6:
            org.xmlpull.v1.XmlPullParserException r0 = new org.xmlpull.v1.XmlPullParserException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r4)
            java.lang.CharSequence r4 = r5.string
            r1.append(r4)
            r1.append(r3)
            java.lang.String r2 = r2.Wja3o2vx62()
            r1.append(r2)
            java.lang.String r2 = ". Must be a reference to a resource."
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x01e9:
            int r1 = r5.resourceId
            if (r1 == 0) goto L_0x0217
            if (r2 != 0) goto L_0x01f4
            java.lang.Integer r16 = java.lang.Integer.valueOf(r1)
            goto L_0x01c2
        L_0x01f4:
            org.xmlpull.v1.XmlPullParserException r0 = new org.xmlpull.v1.XmlPullParserException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r4)
            java.lang.CharSequence r4 = r5.string
            r1.append(r4)
            r1.append(r3)
            java.lang.String r2 = r2.Wja3o2vx62()
            r1.append(r2)
            java.lang.String r2 = ". You must use a \"reference\" type to reference other resources."
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x0217:
            if (r2 != r9) goto L_0x021f
            r1 = 1
            java.lang.String r16 = r0.getString(r1)
            goto L_0x01c1
        L_0x021f:
            r1 = 1
            int r0 = r5.type
            r3 = 3
            if (r0 == r3) goto L_0x029c
            r3 = 4
            if (r0 == r3) goto L_0x028e
            r3 = 5
            if (r0 == r3) goto L_0x0279
            r3 = 18
            if (r0 == r3) goto L_0x0268
            r3 = 16
            if (r0 < r3) goto L_0x0252
            r1 = 31
            if (r0 > r1) goto L_0x0252
            if (r2 != r11) goto L_0x0246
            oOOO0O0O.oOooo0o.OooOo0O r7 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooOO0O(r5, r2, r11, r6, r15)
            int r0 = r5.data
            float r0 = (float) r0
            java.lang.Float r16 = java.lang.Float.valueOf(r0)
            goto L_0x01c2
        L_0x0246:
            oOOO0O0O.oOooo0o.OooOo0O r7 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooOO0O(r5, r2, r12, r6, r14)
            int r0 = r5.data
            java.lang.Integer r16 = java.lang.Integer.valueOf(r0)
            goto L_0x01c2
        L_0x0252:
            org.xmlpull.v1.XmlPullParserException r0 = new org.xmlpull.v1.XmlPullParserException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "unsupported argument type "
            r1.<init>(r2)
            int r2 = r5.type
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x0268:
            oOOO0O0O.oOooo0o.OooOo0O r7 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooOO0O(r5, r2, r10, r6, r13)
            int r0 = r5.data
            if (r0 == 0) goto L_0x0272
            r3 = r1
            goto L_0x0273
        L_0x0272:
            r3 = 0
        L_0x0273:
            java.lang.Boolean r16 = java.lang.Boolean.valueOf(r3)
            goto L_0x01c2
        L_0x0279:
            java.lang.String r0 = "dimension"
            oOOO0O0O.oOooo0o.OooOo0O r7 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooOO0O(r5, r2, r12, r6, r0)
            android.util.DisplayMetrics r0 = r21.getDisplayMetrics()
            float r0 = r5.getDimension(r0)
            int r0 = (int) r0
            java.lang.Integer r16 = java.lang.Integer.valueOf(r0)
            goto L_0x01c2
        L_0x028e:
            oOOO0O0O.oOooo0o.OooOo0O r7 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooOO0O(r5, r2, r11, r6, r15)
            float r0 = r5.getFloat()
            java.lang.Float r16 = java.lang.Float.valueOf(r0)
            goto L_0x01c2
        L_0x029c:
            java.lang.CharSequence r0 = r5.string
            java.lang.String r0 = r0.toString()
            if (r2 != 0) goto L_0x02bf
            java.lang.String r1 = "value"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r0, r1)
            r12.BsUTWEAMAI(r0)     // Catch:{ IllegalArgumentException -> 0x02ae }
            r8 = r12
            goto L_0x02bd
        L_0x02ae:
            r8.BsUTWEAMAI(r0)     // Catch:{ IllegalArgumentException -> 0x02b2 }
            goto L_0x02bd
        L_0x02b2:
            r11.BsUTWEAMAI(r0)     // Catch:{ IllegalArgumentException -> 0x02b7 }
            r8 = r11
            goto L_0x02bd
        L_0x02b7:
            r10.BsUTWEAMAI(r0)     // Catch:{ IllegalArgumentException -> 0x02bc }
            r8 = r10
            goto L_0x02bd
        L_0x02bc:
            r8 = r9
        L_0x02bd:
            r7 = r8
            goto L_0x02c0
        L_0x02bf:
            r7 = r2
        L_0x02c0:
            java.lang.Object r16 = r7.BsUTWEAMAI(r0)
            goto L_0x01c2
        L_0x02c6:
            r1 = r19
            if (r0 == 0) goto L_0x02cd
            r1.Wja3o2vx62(r0)
        L_0x02cd:
            if (r7 == 0) goto L_0x02d2
            r1.DxDJysLV5r(r7)
        L_0x02d2:
            oOOO0O0O.oOooo0o.R7N8DF4OVS r0 = r1.HISPj7KHQ7()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oOooo0o.C3496OooOO0O.eyd3OXAZgV(android.content.res.TypedArray, android.content.res.Resources, int):oOOO0O0O.oOooo0o.R7N8DF4OVS");
    }

    /* JADX WARNING: type inference failed for: r11v7, types: [oOOO0O0O.oOooo0o.OooO00o, java.lang.Object] */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x0105, code lost:
        throw new org.xmlpull.v1.XmlPullParserException("Every <deepLink> must include at least one of app:uri, app:action, or app:mimeType");
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final androidx.navigation.cWbN6pumKk HISPj7KHQ7(android.content.res.Resources r19, android.content.res.XmlResourceParser r20, android.util.AttributeSet r21, int r22) {
        /*
            r18 = this;
            r0 = r18
            r1 = r19
            r2 = r21
            r3 = r22
            oOOO0O0O.oOooo0o.OooOoO r4 = r0.navigatorProvider
            java.lang.String r5 = r20.getName()
            java.lang.String r6 = "parser.name"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r5, r6)
            androidx.navigation.OooO00o r4 = r4.eyd3OXAZgV(r5)
            androidx.navigation.cWbN6pumKk r4 = r4.HISPj7KHQ7()
            android.content.Context r5 = r0.context
            r4.OooO(r5, r2)
            int r5 = r20.getDepth()
            r6 = 1
            int r5 = r5 + r6
        L_0x0026:
            int r7 = r20.next()
            if (r7 == r6) goto L_0x0036
            int r8 = r20.getDepth()
            r9 = 3
            if (r8 >= r5) goto L_0x0039
            if (r7 == r9) goto L_0x0036
            goto L_0x0039
        L_0x0036:
            r7 = r0
            goto L_0x0228
        L_0x0039:
            r10 = 2
            if (r7 == r10) goto L_0x003d
            goto L_0x0026
        L_0x003d:
            if (r8 <= r5) goto L_0x0040
            goto L_0x0026
        L_0x0040:
            java.lang.String r7 = r20.getName()
            java.lang.String r8 = "argument"
            boolean r11 = r8.equals(r7)
            int[] r12 = oOOO0O0O.o00OOOo0.C2324HISPj7KHQ7.Wja3o2vx62
            r13 = 0
            java.lang.String r14 = "Arguments must have a name"
            java.lang.String r15 = "res.obtainAttributes(att… R.styleable.NavArgument)"
            if (r11 == 0) goto L_0x0073
            android.content.res.TypedArray r7 = r1.obtainAttributes(r2, r12)
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r7, r15)
            java.lang.String r8 = r7.getString(r13)
            if (r8 == 0) goto L_0x006d
            oOOO0O0O.oOooo0o.R7N8DF4OVS r9 = eyd3OXAZgV(r7, r1, r3)
            r4.DxDJysLV5r(r8, r9)
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            r7.recycle()
            goto L_0x0026
        L_0x006d:
            org.xmlpull.v1.XmlPullParserException r1 = new org.xmlpull.v1.XmlPullParserException
            r1.<init>(r14)
            throw r1
        L_0x0073:
            java.lang.String r11 = "deepLink"
            boolean r11 = r11.equals(r7)
            if (r11 == 0) goto L_0x0106
            int[] r7 = oOOO0O0O.o00OOOo0.C2324HISPj7KHQ7.eyd3OXAZgV
            android.content.res.TypedArray r7 = r1.obtainAttributes(r2, r7)
            java.lang.String r8 = "res.obtainAttributes(att… R.styleable.NavDeepLink)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r7, r8)
            java.lang.String r8 = r7.getString(r9)
            java.lang.String r9 = r7.getString(r6)
            java.lang.String r10 = r7.getString(r10)
            if (r8 == 0) goto L_0x009a
            int r11 = r8.length()
            if (r11 != 0) goto L_0x00aa
        L_0x009a:
            if (r9 == 0) goto L_0x00a2
            int r11 = r9.length()
            if (r11 != 0) goto L_0x00aa
        L_0x00a2:
            if (r10 == 0) goto L_0x00fe
            int r11 = r10.length()
            if (r11 == 0) goto L_0x00fe
        L_0x00aa:
            oOOO0O0O.oOooo0o.OooO00o r11 = new oOOO0O0O.oOooo0o.OooO00o
            r11.<init>()
            java.lang.String r12 = "${applicationId}"
            java.lang.String r14 = "context.packageName"
            if (r8 == 0) goto L_0x00c5
            android.content.Context r15 = r0.context
            java.lang.String r15 = r15.getPackageName()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r15, r14)
            java.lang.String r8 = oOOO0O0O.oO0oOo00.C8337OooOOo0.o00oO0o(r8, r12, r15, r13)
            r11.DxDJysLV5r(r8)
        L_0x00c5:
            if (r9 == 0) goto L_0x00de
            int r8 = r9.length()
            if (r8 != 0) goto L_0x00ce
            goto L_0x00de
        L_0x00ce:
            android.content.Context r8 = r0.context
            java.lang.String r8 = r8.getPackageName()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r8, r14)
            java.lang.String r8 = oOOO0O0O.oO0oOo00.C8337OooOOo0.o00oO0o(r9, r12, r8, r13)
            r11.Wja3o2vx62(r8)
        L_0x00de:
            if (r10 == 0) goto L_0x00f0
            android.content.Context r8 = r0.context
            java.lang.String r8 = r8.getPackageName()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r8, r14)
            java.lang.String r8 = oOOO0O0O.oO0oOo00.C8337OooOOo0.o00oO0o(r10, r12, r8, r13)
            r11.eyd3OXAZgV(r8)
        L_0x00f0:
            androidx.navigation.R7N8DF4OVS r8 = r11.HISPj7KHQ7()
            r4.BsUTWEAMAI(r8)
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            r7.recycle()
            goto L_0x0026
        L_0x00fe:
            org.xmlpull.v1.XmlPullParserException r1 = new org.xmlpull.v1.XmlPullParserException
            java.lang.String r2 = "Every <deepLink> must include at least one of app:uri, app:action, or app:mimeType"
            r1.<init>(r2)
            throw r1
        L_0x0106:
            java.lang.String r11 = "action"
            boolean r11 = r11.equals(r7)
            if (r11 == 0) goto L_0x01e2
            android.content.Context r7 = r0.context
            int[] r11 = oOOO0O0O.o00OOOo0.C2324HISPj7KHQ7.HISPj7KHQ7
            android.content.res.TypedArray r7 = r7.obtainStyledAttributes(r2, r11, r13, r13)
            int r11 = r7.getResourceId(r13, r13)
            int r9 = r7.getResourceId(r6, r13)
            oOOO0O0O.oOooo0o.DxDJysLV5r r6 = new oOOO0O0O.oOooo0o.DxDJysLV5r
            r6.<init>(r9)
            oOOO0O0O.oOooo0o.OooOO0o r9 = new oOOO0O0O.oOooo0o.OooOO0o
            r9.<init>()
            r10 = 4
            boolean r10 = r7.getBoolean(r10, r13)
            r9.DxDJysLV5r(r10)
            r10 = 10
            boolean r10 = r7.getBoolean(r10, r13)
            r9.OooO0O0(r10)
            r10 = 7
            r13 = -1
            int r10 = r7.getResourceId(r10, r13)
            r13 = 8
            r17 = r5
            r5 = 0
            boolean r13 = r7.getBoolean(r13, r5)
            r0 = 9
            boolean r0 = r7.getBoolean(r0, r5)
            r9.cWbN6pumKk(r10, r13, r0)
            r0 = 2
            r5 = -1
            int r10 = r7.getResourceId(r0, r5)
            r9.Wja3o2vx62(r10)
            r0 = 3
            int r10 = r7.getResourceId(r0, r5)
            r9.eyd3OXAZgV(r10)
            r0 = 5
            int r0 = r7.getResourceId(r0, r5)
            r9.BsUTWEAMAI(r0)
            r0 = 6
            int r0 = r7.getResourceId(r0, r5)
            r9.R7N8DF4OVS(r0)
            oOOO0O0O.oOooo0o.OooOOO0 r0 = r9.HISPj7KHQ7()
            r6.BsUTWEAMAI(r0)
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            int r5 = r20.getDepth()
            r9 = 1
            int r5 = r5 + r9
        L_0x0184:
            int r10 = r20.next()
            if (r10 == r9) goto L_0x01cc
            int r13 = r20.getDepth()
            if (r13 >= r5) goto L_0x0193
            r9 = 3
            if (r10 == r9) goto L_0x01cc
        L_0x0193:
            r9 = 2
            if (r10 == r9) goto L_0x0198
        L_0x0196:
            r9 = 1
            goto L_0x0184
        L_0x0198:
            if (r13 <= r5) goto L_0x019b
            goto L_0x0196
        L_0x019b:
            java.lang.String r10 = r20.getName()
            boolean r10 = r8.equals(r10)
            if (r10 == 0) goto L_0x0196
            android.content.res.TypedArray r10 = r1.obtainAttributes(r2, r12)
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r10, r15)
            r13 = 0
            java.lang.String r9 = r10.getString(r13)
            if (r9 == 0) goto L_0x01c6
            oOOO0O0O.oOooo0o.R7N8DF4OVS r13 = eyd3OXAZgV(r10, r1, r3)
            boolean r16 = r13.Wja3o2vx62()
            if (r16 == 0) goto L_0x01c0
            r13.BsUTWEAMAI(r0, r9)
        L_0x01c0:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            r10.recycle()
            goto L_0x0196
        L_0x01c6:
            org.xmlpull.v1.XmlPullParserException r0 = new org.xmlpull.v1.XmlPullParserException
            r0.<init>(r14)
            throw r0
        L_0x01cc:
            boolean r5 = r0.isEmpty()
            if (r5 != 0) goto L_0x01d5
            r6.DxDJysLV5r(r0)
        L_0x01d5:
            r4.OooOO0(r11, r6)
            r7.recycle()
            r6 = 1
            r0 = r18
            r5 = r17
            goto L_0x0026
        L_0x01e2:
            r17 = r5
            java.lang.String r0 = "include"
            boolean r0 = r0.equals(r7)
            if (r0 == 0) goto L_0x0217
            boolean r0 = r4 instanceof oOOO0O0O.oOooo0o.C3486OooO
            if (r0 == 0) goto L_0x0217
            int[] r0 = oOOO0O0O.oOooo0o.C3512OooOoo.eyd3OXAZgV
            android.content.res.TypedArray r0 = r1.obtainAttributes(r2, r0)
            java.lang.String r5 = "res.obtainAttributes(att…n.R.styleable.NavInclude)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r5)
            r5 = 0
            int r5 = r0.getResourceId(r5, r5)
            r6 = r4
            oOOO0O0O.oOooo0o.OooO r6 = (oOOO0O0O.oOooo0o.C3486OooO) r6
            r7 = r18
            oOOO0O0O.oOooo0o.OooO r5 = r7.Wja3o2vx62(r5)
            r6.OooOO0o(r5)
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            r0.recycle()
        L_0x0211:
            r0 = r7
            r5 = r17
            r6 = 1
            goto L_0x0026
        L_0x0217:
            r7 = r18
            boolean r0 = r4 instanceof oOOO0O0O.oOooo0o.C3486OooO
            if (r0 == 0) goto L_0x0211
            r0 = r4
            oOOO0O0O.oOooo0o.OooO r0 = (oOOO0O0O.oOooo0o.C3486OooO) r0
            androidx.navigation.cWbN6pumKk r5 = r18.HISPj7KHQ7(r19, r20, r21, r22)
            r0.OooOO0o(r5)
            goto L_0x0211
        L_0x0228:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oOooo0o.C3496OooOO0O.HISPj7KHQ7(android.content.res.Resources, android.content.res.XmlResourceParser, android.util.AttributeSet, int):androidx.navigation.cWbN6pumKk");
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x005a A[Catch:{ Exception -> 0x0038, all -> 0x0036 }] */
    /* JADX WARNING: Removed duplicated region for block: B:7:0x001f A[Catch:{ Exception -> 0x0038, all -> 0x0036 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.oOooo0o.C3486OooO Wja3o2vx62(int r7) {
        /*
            r6 = this;
            android.content.Context r0 = r6.context
            android.content.res.Resources r0 = r0.getResources()
            android.content.res.XmlResourceParser r1 = r0.getXml(r7)
            java.lang.String r2 = "res.getXml(graphResId)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r2)
            android.util.AttributeSet r2 = android.util.Xml.asAttributeSet(r1)
        L_0x0013:
            int r3 = r1.next()     // Catch:{ Exception -> 0x0038 }
            r4 = 2
            if (r3 == r4) goto L_0x001d
            r5 = 1
            if (r3 != r5) goto L_0x0013
        L_0x001d:
            if (r3 != r4) goto L_0x005a
            java.lang.String r3 = r1.getName()     // Catch:{ Exception -> 0x0038 }
            java.lang.String r4 = "attrs"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r2, r4)     // Catch:{ Exception -> 0x0038 }
            androidx.navigation.cWbN6pumKk r2 = r6.HISPj7KHQ7(r0, r1, r2, r7)     // Catch:{ Exception -> 0x0038 }
            boolean r4 = r2 instanceof oOOO0O0O.oOooo0o.C3486OooO     // Catch:{ Exception -> 0x0038 }
            if (r4 == 0) goto L_0x003a
            oOOO0O0O.oOooo0o.OooO r2 = (oOOO0O0O.oOooo0o.C3486OooO) r2     // Catch:{ Exception -> 0x0038 }
            r1.close()
            return r2
        L_0x0036:
            r7 = move-exception
            goto L_0x0089
        L_0x0038:
            r2 = move-exception
            goto L_0x0062
        L_0x003a:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0038 }
            r2.<init>()     // Catch:{ Exception -> 0x0038 }
            java.lang.String r4 = "Root element <"
            r2.append(r4)     // Catch:{ Exception -> 0x0038 }
            r2.append(r3)     // Catch:{ Exception -> 0x0038 }
            java.lang.String r3 = "> did not inflate into a NavGraph"
            r2.append(r3)     // Catch:{ Exception -> 0x0038 }
            java.lang.String r2 = r2.toString()     // Catch:{ Exception -> 0x0038 }
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException     // Catch:{ Exception -> 0x0038 }
            java.lang.String r2 = r2.toString()     // Catch:{ Exception -> 0x0038 }
            r3.<init>(r2)     // Catch:{ Exception -> 0x0038 }
            throw r3     // Catch:{ Exception -> 0x0038 }
        L_0x005a:
            org.xmlpull.v1.XmlPullParserException r2 = new org.xmlpull.v1.XmlPullParserException     // Catch:{ Exception -> 0x0038 }
            java.lang.String r3 = "No start tag found"
            r2.<init>(r3)     // Catch:{ Exception -> 0x0038 }
            throw r2     // Catch:{ Exception -> 0x0038 }
        L_0x0062:
            java.lang.RuntimeException r3 = new java.lang.RuntimeException     // Catch:{ all -> 0x0036 }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x0036 }
            r4.<init>()     // Catch:{ all -> 0x0036 }
            java.lang.String r5 = "Exception inflating "
            r4.append(r5)     // Catch:{ all -> 0x0036 }
            java.lang.String r7 = r0.getResourceName(r7)     // Catch:{ all -> 0x0036 }
            r4.append(r7)     // Catch:{ all -> 0x0036 }
            java.lang.String r7 = " line "
            r4.append(r7)     // Catch:{ all -> 0x0036 }
            int r7 = r1.getLineNumber()     // Catch:{ all -> 0x0036 }
            r4.append(r7)     // Catch:{ all -> 0x0036 }
            java.lang.String r7 = r4.toString()     // Catch:{ all -> 0x0036 }
            r3.<init>(r7, r2)     // Catch:{ all -> 0x0036 }
            throw r3     // Catch:{ all -> 0x0036 }
        L_0x0089:
            r1.close()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oOooo0o.C3496OooOO0O.Wja3o2vx62(int):oOOO0O0O.oOooo0o.OooO");
    }
}
