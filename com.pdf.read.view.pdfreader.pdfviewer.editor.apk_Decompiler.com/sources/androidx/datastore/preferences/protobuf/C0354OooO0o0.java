package androidx.datastore.preferences.protobuf;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;

/* renamed from: androidx.datastore.preferences.protobuf.OooO0o0  reason: case insensitive filesystem */
public abstract class C0354OooO0o0 {
    private static final String BUILDER_LIST_SUFFIX = "OrBuilderList";
    private static final String BYTES_SUFFIX = "Bytes";
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private static final char[] INDENT_BUFFER;
    private static final String LIST_SUFFIX = "List";
    private static final String MAP_SUFFIX = "Map";

    static {
        char[] cArr = new char[80];
        INDENT_BUFFER = cArr;
        Arrays.fill(cArr, ' ');
    }

    public static void HISPj7KHQ7(int i, StringBuilder sb) {
        while (i > 0) {
            char[] cArr = INDENT_BUFFER;
            int length = i > cArr.length ? cArr.length : i;
            sb.append(cArr, 0, length);
            i -= length;
        }
    }

    public static void Wja3o2vx62(StringBuilder sb, int i, String str, Object obj) {
        if (obj instanceof List) {
            for (Object Wja3o2vx62 : (List) obj) {
                Wja3o2vx62(sb, i, str, Wja3o2vx62);
            }
        } else if (obj instanceof Map) {
            for (Map.Entry Wja3o2vx622 : ((Map) obj).entrySet()) {
                Wja3o2vx62(sb, i, str, Wja3o2vx622);
            }
        } else {
            sb.append(10);
            HISPj7KHQ7(i, sb);
            if (!str.isEmpty()) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(Character.toLowerCase(str.charAt(0)));
                for (int i2 = 1; i2 < str.length(); i2++) {
                    char charAt = str.charAt(i2);
                    if (Character.isUpperCase(charAt)) {
                        sb2.append("_");
                    }
                    sb2.append(Character.toLowerCase(charAt));
                }
                str = sb2.toString();
            }
            sb.append(str);
            if (obj instanceof String) {
                sb.append(": \"");
                sb.append(C3607eyd3OXAZgV.OooOo00(ByteString.copyFromUtf8((String) obj)));
                sb.append('\"');
            } else if (obj instanceof ByteString) {
                sb.append(": \"");
                sb.append(C3607eyd3OXAZgV.OooOo00((ByteString) obj));
                sb.append('\"');
            } else if (obj instanceof C0353OooO0Oo) {
                sb.append(" {");
                eyd3OXAZgV((C0353OooO0Oo) obj, sb, i + 2);
                sb.append("\n");
                HISPj7KHQ7(i, sb);
                sb.append("}");
            } else if (obj instanceof Map.Entry) {
                sb.append(" {");
                Map.Entry entry = (Map.Entry) obj;
                int i3 = i + 2;
                Wja3o2vx62(sb, i3, "key", entry.getKey());
                Wja3o2vx62(sb, i3, "value", entry.getValue());
                sb.append("\n");
                HISPj7KHQ7(i, sb);
                sb.append("}");
            } else {
                sb.append(": ");
                sb.append(obj);
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:55:0x0157, code lost:
        if (r5.containsKey("get" + r9.substring(0, r9.length() - 5)) != false) goto L_0x0126;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x018e, code lost:
        if (((java.lang.Integer) r7).intValue() == 0) goto L_0x0190;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:0x01a1, code lost:
        if (java.lang.Float.floatToRawIntBits(((java.lang.Float) r7).floatValue()) == 0) goto L_0x0190;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:75:0x01b7, code lost:
        if (java.lang.Double.doubleToRawLongBits(((java.lang.Double) r7).doubleValue()) == 0) goto L_0x0190;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:85:0x01e4, code lost:
        if (r7 == ((androidx.datastore.preferences.protobuf.C0353OooO0Oo) r13.DxDJysLV5r(androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke.GET_DEFAULT_INSTANCE))) goto L_0x0190;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:89:0x01f2, code lost:
        if (((java.lang.Enum) r7).ordinal() == 0) goto L_0x0190;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void eyd3OXAZgV(oOOO0O0O.o000oOoo.C1740o000oOoO r20, java.lang.StringBuilder r21, int r22) {
        /*
            r0 = r20
            r1 = r21
            r2 = r22
            java.util.HashSet r3 = new java.util.HashSet
            r3.<init>()
            java.util.HashMap r4 = new java.util.HashMap
            r4.<init>()
            java.util.TreeMap r5 = new java.util.TreeMap
            r5.<init>()
            java.lang.Class r6 = r20.getClass()
            java.lang.reflect.Method[] r6 = r6.getDeclaredMethods()
            int r7 = r6.length
            r8 = 0
            r9 = r8
        L_0x0020:
            java.lang.String r10 = "get"
            java.lang.String r11 = "has"
            java.lang.String r12 = "set"
            r13 = 3
            if (r9 >= r7) goto L_0x008c
            r14 = r6[r9]
            int r15 = r14.getModifiers()
            boolean r15 = java.lang.reflect.Modifier.isStatic(r15)
            if (r15 == 0) goto L_0x0036
            goto L_0x0089
        L_0x0036:
            java.lang.String r15 = r14.getName()
            int r15 = r15.length()
            if (r15 >= r13) goto L_0x0041
            goto L_0x0089
        L_0x0041:
            java.lang.String r13 = r14.getName()
            boolean r12 = r13.startsWith(r12)
            if (r12 == 0) goto L_0x0053
            java.lang.String r10 = r14.getName()
            r3.add(r10)
            goto L_0x0089
        L_0x0053:
            int r12 = r14.getModifiers()
            boolean r12 = java.lang.reflect.Modifier.isPublic(r12)
            if (r12 != 0) goto L_0x005e
            goto L_0x0089
        L_0x005e:
            java.lang.Class[] r12 = r14.getParameterTypes()
            int r12 = r12.length
            if (r12 == 0) goto L_0x0066
            goto L_0x0089
        L_0x0066:
            java.lang.String r12 = r14.getName()
            boolean r11 = r12.startsWith(r11)
            if (r11 == 0) goto L_0x0078
            java.lang.String r10 = r14.getName()
            r4.put(r10, r14)
            goto L_0x0089
        L_0x0078:
            java.lang.String r11 = r14.getName()
            boolean r10 = r11.startsWith(r10)
            if (r10 == 0) goto L_0x0089
            java.lang.String r10 = r14.getName()
            r5.put(r10, r14)
        L_0x0089:
            int r9 = r9 + 1
            goto L_0x0020
        L_0x008c:
            java.util.Set r6 = r5.entrySet()
            java.util.Iterator r6 = r6.iterator()
        L_0x0094:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L_0x020e
            java.lang.Object r7 = r6.next()
            java.util.Map$Entry r7 = (java.util.Map.Entry) r7
            java.lang.Object r9 = r7.getKey()
            java.lang.String r9 = (java.lang.String) r9
            java.lang.String r9 = r9.substring(r13)
            java.lang.String r14 = "List"
            boolean r15 = r9.endsWith(r14)
            if (r15 == 0) goto L_0x00e4
            java.lang.String r15 = "OrBuilderList"
            boolean r15 = r9.endsWith(r15)
            if (r15 != 0) goto L_0x00e4
            boolean r14 = r9.equals(r14)
            if (r14 != 0) goto L_0x00e4
            java.lang.Object r14 = r7.getValue()
            java.lang.reflect.Method r14 = (java.lang.reflect.Method) r14
            if (r14 == 0) goto L_0x00e4
            java.lang.Class r15 = r14.getReturnType()
            java.lang.Class<java.util.List> r13 = java.util.List.class
            boolean r13 = r15.equals(r13)
            if (r13 == 0) goto L_0x00e4
            r7 = 4
            java.lang.String r7 = oOOO0O0O.OoooOoo.C0810OooO0o.SJowARcXwM(r7, r8, r9)
            java.lang.Object[] r9 = new java.lang.Object[r8]
            java.lang.Object r9 = androidx.datastore.preferences.protobuf.C0353OooO0Oo.cWbN6pumKk(r14, r0, r9)
            Wja3o2vx62(r1, r2, r7, r9)
        L_0x00e2:
            r13 = 3
            goto L_0x0094
        L_0x00e4:
            java.lang.String r13 = "Map"
            boolean r14 = r9.endsWith(r13)
            if (r14 == 0) goto L_0x0129
            boolean r13 = r9.equals(r13)
            if (r13 != 0) goto L_0x0129
            java.lang.Object r13 = r7.getValue()
            java.lang.reflect.Method r13 = (java.lang.reflect.Method) r13
            if (r13 == 0) goto L_0x0129
            java.lang.Class r14 = r13.getReturnType()
            java.lang.Class<java.util.Map> r15 = java.util.Map.class
            boolean r14 = r14.equals(r15)
            if (r14 == 0) goto L_0x0129
            java.lang.Class<java.lang.Deprecated> r14 = java.lang.Deprecated.class
            boolean r14 = r13.isAnnotationPresent(r14)
            if (r14 != 0) goto L_0x0129
            int r14 = r13.getModifiers()
            boolean r14 = java.lang.reflect.Modifier.isPublic(r14)
            if (r14 == 0) goto L_0x0129
            r14 = 3
            java.lang.String r7 = oOOO0O0O.OoooOoo.C0810OooO0o.SJowARcXwM(r14, r8, r9)
            java.lang.Object[] r9 = new java.lang.Object[r8]
            java.lang.Object r9 = androidx.datastore.preferences.protobuf.C0353OooO0Oo.cWbN6pumKk(r13, r0, r9)
            Wja3o2vx62(r1, r2, r7, r9)
        L_0x0126:
            r13 = r14
            goto L_0x0094
        L_0x0129:
            r14 = 3
            java.lang.String r13 = r12.concat(r9)
            boolean r13 = r3.contains(r13)
            if (r13 != 0) goto L_0x0135
        L_0x0134:
            goto L_0x0126
        L_0x0135:
            java.lang.String r13 = "Bytes"
            boolean r13 = r9.endsWith(r13)
            if (r13 == 0) goto L_0x015a
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>(r10)
            int r15 = r9.length()
            int r15 = r15 + -5
            java.lang.String r15 = r9.substring(r8, r15)
            r13.append(r15)
            java.lang.String r13 = r13.toString()
            boolean r13 = r5.containsKey(r13)
            if (r13 == 0) goto L_0x015a
            goto L_0x0134
        L_0x015a:
            java.lang.Object r7 = r7.getValue()
            java.lang.reflect.Method r7 = (java.lang.reflect.Method) r7
            java.lang.String r13 = r11.concat(r9)
            java.lang.Object r13 = r4.get(r13)
            java.lang.reflect.Method r13 = (java.lang.reflect.Method) r13
            if (r7 == 0) goto L_0x0126
            java.lang.Object[] r15 = new java.lang.Object[r8]
            java.lang.Object r7 = androidx.datastore.preferences.protobuf.C0353OooO0Oo.cWbN6pumKk(r7, r0, r15)
            if (r13 != 0) goto L_0x01fb
            boolean r13 = r7 instanceof java.lang.Boolean
            r15 = 1
            if (r13 == 0) goto L_0x0183
            r13 = r7
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r13 = r13.booleanValue()
            r13 = r13 ^ r15
            goto L_0x01f6
        L_0x0183:
            boolean r13 = r7 instanceof java.lang.Integer
            if (r13 == 0) goto L_0x0192
            r13 = r7
            java.lang.Integer r13 = (java.lang.Integer) r13
            int r13 = r13.intValue()
            if (r13 != 0) goto L_0x01f5
        L_0x0190:
            r13 = r15
            goto L_0x01f6
        L_0x0192:
            boolean r13 = r7 instanceof java.lang.Float
            if (r13 == 0) goto L_0x01a4
            r13 = r7
            java.lang.Float r13 = (java.lang.Float) r13
            float r13 = r13.floatValue()
            int r13 = java.lang.Float.floatToRawIntBits(r13)
            if (r13 != 0) goto L_0x01f5
            goto L_0x0190
        L_0x01a4:
            boolean r13 = r7 instanceof java.lang.Double
            if (r13 == 0) goto L_0x01ba
            r13 = r7
            java.lang.Double r13 = (java.lang.Double) r13
            double r16 = r13.doubleValue()
            long r16 = java.lang.Double.doubleToRawLongBits(r16)
            r18 = 0
            int r13 = (r16 > r18 ? 1 : (r16 == r18 ? 0 : -1))
            if (r13 != 0) goto L_0x01f5
            goto L_0x0190
        L_0x01ba:
            boolean r13 = r7 instanceof java.lang.String
            if (r13 == 0) goto L_0x01c5
            java.lang.String r13 = ""
            boolean r13 = r7.equals(r13)
            goto L_0x01f6
        L_0x01c5:
            boolean r13 = r7 instanceof androidx.datastore.preferences.protobuf.ByteString
            if (r13 == 0) goto L_0x01d0
            androidx.datastore.preferences.protobuf.ByteString r13 = androidx.datastore.preferences.protobuf.ByteString.EMPTY
            boolean r13 = r7.equals(r13)
            goto L_0x01f6
        L_0x01d0:
            boolean r13 = r7 instanceof oOOO0O0O.o000oOoo.C1740o000oOoO
            if (r13 == 0) goto L_0x01e7
            r13 = r7
            oOOO0O0O.o000oOoo.o000oOoO r13 = (oOOO0O0O.o000oOoo.C1740o000oOoO) r13
            androidx.datastore.preferences.protobuf.OooO0Oo r13 = (androidx.datastore.preferences.protobuf.C0353OooO0Oo) r13
            r13.getClass()
            androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke r14 = androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke.GET_DEFAULT_INSTANCE
            java.lang.Object r13 = r13.DxDJysLV5r(r14)
            androidx.datastore.preferences.protobuf.OooO0Oo r13 = (androidx.datastore.preferences.protobuf.C0353OooO0Oo) r13
            if (r7 != r13) goto L_0x01f5
            goto L_0x0190
        L_0x01e7:
            boolean r13 = r7 instanceof java.lang.Enum
            if (r13 == 0) goto L_0x01f5
            r13 = r7
            java.lang.Enum r13 = (java.lang.Enum) r13
            int r13 = r13.ordinal()
            if (r13 != 0) goto L_0x01f5
            goto L_0x0190
        L_0x01f5:
            r13 = r8
        L_0x01f6:
            if (r13 != 0) goto L_0x01f9
            goto L_0x0207
        L_0x01f9:
            r15 = r8
            goto L_0x0207
        L_0x01fb:
            java.lang.Object[] r14 = new java.lang.Object[r8]
            java.lang.Object r13 = androidx.datastore.preferences.protobuf.C0353OooO0Oo.cWbN6pumKk(r13, r0, r14)
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r15 = r13.booleanValue()
        L_0x0207:
            if (r15 == 0) goto L_0x00e2
            Wja3o2vx62(r1, r2, r9, r7)
            goto L_0x00e2
        L_0x020e:
            androidx.datastore.preferences.protobuf.OooO0Oo r0 = (androidx.datastore.preferences.protobuf.C0353OooO0Oo) r0
            androidx.datastore.preferences.protobuf.OooOOO r0 = r0.unknownFields
            if (r0 == 0) goto L_0x0217
            r0.OyIbF7L6XB(r1, r2)
        L_0x0217:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.C0354OooO0o0.eyd3OXAZgV(oOOO0O0O.o000oOoo.o000oOoO, java.lang.StringBuilder, int):void");
    }
}
