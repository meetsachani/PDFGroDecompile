package oOOO0O0O.oOOOOo0o;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.LinkedHashSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import okhttp3.Headers;
import okhttp3.MediaType;

/* renamed from: oOOO0O0O.oOOOOo0o.Oooo0o0  reason: case insensitive filesystem */
public final class C9289Oooo0o0 {
    private static final String PARAM = "[a-zA-Z][a-zA-Z0-9_-]*";
    private static final Pattern PARAM_NAME_REGEX = Pattern.compile(PARAM);
    private static final Pattern PARAM_URL_REGEX = Pattern.compile("\\{([a-zA-Z][a-zA-Z0-9_-]*)\\}");
    public final Type[] BsUTWEAMAI;
    public final Annotation[][] DxDJysLV5r;
    public final C9294OoooO00 HISPj7KHQ7;
    public String OooO;
    public boolean OooO00o;
    public boolean OooO0O0;
    public boolean OooO0OO;
    public boolean OooO0Oo;
    public boolean OooO0o;
    public String OooO0o0;
    public boolean OooO0oO;
    public boolean OooO0oo;
    public Headers OooOO0;
    public MediaType OooOO0O;
    public LinkedHashSet OooOO0o;
    public boolean OooOOO;
    public Oooo000[] OooOOO0;
    public boolean OyIbF7L6XB;
    public boolean R7N8DF4OVS;
    public boolean SJowARcXwM;
    public final Method Wja3o2vx62;
    public boolean cWbN6pumKk;
    public final Annotation[] eyd3OXAZgV;

    public C9289Oooo0o0(C9294OoooO00 ooooO00, Method method) {
        this.HISPj7KHQ7 = ooooO00;
        this.Wja3o2vx62 = method;
        this.eyd3OXAZgV = method.getAnnotations();
        this.BsUTWEAMAI = method.getGenericParameterTypes();
        this.DxDJysLV5r = method.getParameterAnnotations();
    }

    public static Class HISPj7KHQ7(Class cls) {
        return Boolean.TYPE == cls ? Boolean.class : Byte.TYPE == cls ? Byte.class : Character.TYPE == cls ? Character.class : Double.TYPE == cls ? Double.class : Float.TYPE == cls ? Float.class : Integer.TYPE == cls ? Integer.class : Long.TYPE == cls ? Long.class : Short.TYPE == cls ? Short.class : cls;
    }

    public final void DxDJysLV5r(int i, Type type) {
        if (C9298OoooOOo.cWbN6pumKk(type)) {
            throw C9298OoooOOo.OooO00o(this.Wja3o2vx62, i, "Parameter type must not include a type variable or wildcard: %s", type);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:381:0x08b2  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.oOOOOo0o.C9288Oooo0o Wja3o2vx62() {
        /*
            r25 = this;
            r1 = r25
            r0 = -1
            r2 = 1
            java.lang.annotation.Annotation[] r3 = r1.eyd3OXAZgV
            int r4 = r3.length
            r5 = 0
            r6 = r5
        L_0x0009:
            java.lang.reflect.Method r7 = r1.Wja3o2vx62
            r8 = 0
            if (r6 >= r4) goto L_0x0138
            r9 = r3[r6]
            boolean r10 = r9 instanceof oOOO0O0O.oOOOOoO0.Wja3o2vx62
            if (r10 == 0) goto L_0x0021
            oOOO0O0O.oOOOOoO0.Wja3o2vx62 r9 = (oOOO0O0O.oOOOOoO0.Wja3o2vx62) r9
            java.lang.String r7 = r9.value()
            java.lang.String r8 = "DELETE"
            r1.eyd3OXAZgV(r8, r7, r5)
            goto L_0x0135
        L_0x0021:
            boolean r10 = r9 instanceof oOOO0O0O.oOOOOoO0.R7N8DF4OVS
            if (r10 == 0) goto L_0x0032
            oOOO0O0O.oOOOOoO0.R7N8DF4OVS r9 = (oOOO0O0O.oOOOOoO0.R7N8DF4OVS) r9
            java.lang.String r7 = r9.value()
            java.lang.String r8 = "GET"
            r1.eyd3OXAZgV(r8, r7, r5)
            goto L_0x0135
        L_0x0032:
            boolean r10 = r9 instanceof oOOO0O0O.oOOOOoO0.cWbN6pumKk
            if (r10 == 0) goto L_0x0043
            oOOO0O0O.oOOOOoO0.cWbN6pumKk r9 = (oOOO0O0O.oOOOOoO0.cWbN6pumKk) r9
            java.lang.String r7 = r9.value()
            java.lang.String r8 = "HEAD"
            r1.eyd3OXAZgV(r8, r7, r5)
            goto L_0x0135
        L_0x0043:
            boolean r10 = r9 instanceof oOOO0O0O.oOOOOoO0.C9303OooO0o0
            if (r10 == 0) goto L_0x0054
            oOOO0O0O.oOOOOoO0.OooO0o0 r9 = (oOOO0O0O.oOOOOoO0.C9303OooO0o0) r9
            java.lang.String r7 = r9.value()
            java.lang.String r8 = "PATCH"
            r1.eyd3OXAZgV(r8, r7, r2)
            goto L_0x0135
        L_0x0054:
            boolean r10 = r9 instanceof oOOO0O0O.oOOOOoO0.OooO0o
            if (r10 == 0) goto L_0x0065
            oOOO0O0O.oOOOOoO0.OooO0o r9 = (oOOO0O0O.oOOOOoO0.OooO0o) r9
            java.lang.String r7 = r9.value()
            java.lang.String r8 = "POST"
            r1.eyd3OXAZgV(r8, r7, r2)
            goto L_0x0135
        L_0x0065:
            boolean r10 = r9 instanceof oOOO0O0O.oOOOOoO0.C9304OooO0oO
            if (r10 == 0) goto L_0x0076
            oOOO0O0O.oOOOOoO0.OooO0oO r9 = (oOOO0O0O.oOOOOoO0.C9304OooO0oO) r9
            java.lang.String r7 = r9.value()
            java.lang.String r8 = "PUT"
            r1.eyd3OXAZgV(r8, r7, r2)
            goto L_0x0135
        L_0x0076:
            boolean r10 = r9 instanceof oOOO0O0O.oOOOOoO0.C9302OooO0Oo
            if (r10 == 0) goto L_0x0087
            oOOO0O0O.oOOOOoO0.OooO0Oo r9 = (oOOO0O0O.oOOOOoO0.C9302OooO0Oo) r9
            java.lang.String r7 = r9.value()
            java.lang.String r8 = "OPTIONS"
            r1.eyd3OXAZgV(r8, r7, r5)
            goto L_0x0135
        L_0x0087:
            boolean r10 = r9 instanceof oOOO0O0O.oOOOOoO0.SJowARcXwM
            if (r10 == 0) goto L_0x009e
            oOOO0O0O.oOOOOoO0.SJowARcXwM r9 = (oOOO0O0O.oOOOOoO0.SJowARcXwM) r9
            java.lang.String r7 = r9.method()
            java.lang.String r8 = r9.path()
            boolean r9 = r9.hasBody()
            r1.eyd3OXAZgV(r7, r8, r9)
            goto L_0x0135
        L_0x009e:
            boolean r10 = r9 instanceof oOOO0O0O.oOOOOoO0.OooO0O0
            if (r10 == 0) goto L_0x010f
            oOOO0O0O.oOOOOoO0.OooO0O0 r9 = (oOOO0O0O.oOOOOoO0.OooO0O0) r9
            java.lang.String[] r9 = r9.value()
            int r10 = r9.length
            if (r10 == 0) goto L_0x0106
            okhttp3.Headers$Builder r10 = new okhttp3.Headers$Builder
            r10.<init>()
            int r11 = r9.length
            r12 = r5
        L_0x00b2:
            if (r12 >= r11) goto L_0x00ff
            r13 = r9[r12]
            r14 = 58
            int r14 = r13.indexOf(r14)
            if (r14 == r0) goto L_0x00f4
            if (r14 == 0) goto L_0x00f4
            int r15 = r13.length()
            int r15 = r15 - r2
            if (r14 == r15) goto L_0x00f4
            java.lang.String r15 = r13.substring(r5, r14)
            int r14 = r14 + r2
            java.lang.String r13 = r13.substring(r14)
            java.lang.String r13 = r13.trim()
            java.lang.String r14 = "Content-Type"
            boolean r14 = r14.equalsIgnoreCase(r15)
            if (r14 == 0) goto L_0x00ef
            okhttp3.MediaType r14 = okhttp3.MediaType.get(r13)     // Catch:{ IllegalArgumentException -> 0x00e3 }
            r1.OooOO0O = r14     // Catch:{ IllegalArgumentException -> 0x00e3 }
            goto L_0x00f2
        L_0x00e3:
            r0 = move-exception
            java.lang.String r2 = "Malformed content type: %s"
            java.lang.Object[] r3 = new java.lang.Object[]{r13}
            java.lang.IllegalArgumentException r0 = oOOO0O0O.oOOOOo0o.C9298OoooOOo.OyIbF7L6XB(r7, r0, r2, r3)
            throw r0
        L_0x00ef:
            r10.add((java.lang.String) r15, (java.lang.String) r13)
        L_0x00f2:
            int r12 = r12 + r2
            goto L_0x00b2
        L_0x00f4:
            java.lang.Object[] r0 = new java.lang.Object[]{r13}
            java.lang.String r2 = "@Headers value must be in the form \"Name: Value\". Found: \"%s\""
            java.lang.IllegalArgumentException r0 = oOOO0O0O.oOOOOo0o.C9298OoooOOo.OyIbF7L6XB(r7, r8, r2, r0)
            throw r0
        L_0x00ff:
            okhttp3.Headers r7 = r10.build()
            r1.OooOO0 = r7
            goto L_0x0135
        L_0x0106:
            java.lang.Object[] r0 = new java.lang.Object[r5]
            java.lang.String r2 = "@Headers annotation is empty."
            java.lang.IllegalArgumentException r0 = oOOO0O0O.oOOOOo0o.C9298OoooOOo.OyIbF7L6XB(r7, r8, r2, r0)
            throw r0
        L_0x010f:
            boolean r10 = r9 instanceof oOOO0O0O.oOOOOoO0.OooO0OO
            java.lang.String r11 = "Only one encoding annotation is allowed."
            if (r10 == 0) goto L_0x0123
            boolean r9 = r1.OooO0oO
            if (r9 != 0) goto L_0x011c
            r1.OooO0oo = r2
            goto L_0x0135
        L_0x011c:
            java.lang.Object[] r0 = new java.lang.Object[r5]
            java.lang.IllegalArgumentException r0 = oOOO0O0O.oOOOOo0o.C9298OoooOOo.OyIbF7L6XB(r7, r8, r11, r0)
            throw r0
        L_0x0123:
            boolean r9 = r9 instanceof oOOO0O0O.oOOOOoO0.BsUTWEAMAI
            if (r9 == 0) goto L_0x0135
            boolean r9 = r1.OooO0oo
            if (r9 != 0) goto L_0x012e
            r1.OooO0oO = r2
            goto L_0x0135
        L_0x012e:
            java.lang.Object[] r0 = new java.lang.Object[r5]
            java.lang.IllegalArgumentException r0 = oOOO0O0O.oOOOOo0o.C9298OoooOOo.OyIbF7L6XB(r7, r8, r11, r0)
            throw r0
        L_0x0135:
            int r6 = r6 + r2
            goto L_0x0009
        L_0x0138:
            java.lang.String r4 = r1.OooO0o0
            if (r4 == 0) goto L_0x097e
            boolean r4 = r1.OooO0o
            if (r4 != 0) goto L_0x015b
            boolean r4 = r1.OooO0oo
            if (r4 != 0) goto L_0x0152
            boolean r4 = r1.OooO0oO
            if (r4 != 0) goto L_0x0149
            goto L_0x015b
        L_0x0149:
            java.lang.Object[] r0 = new java.lang.Object[r5]
            java.lang.String r2 = "FormUrlEncoded can only be specified on HTTP methods with request body (e.g., @POST)."
            java.lang.IllegalArgumentException r0 = oOOO0O0O.oOOOOo0o.C9298OoooOOo.OyIbF7L6XB(r7, r8, r2, r0)
            throw r0
        L_0x0152:
            java.lang.Object[] r0 = new java.lang.Object[r5]
            java.lang.String r2 = "Multipart can only be specified on HTTP methods with request body (e.g., @POST)."
            java.lang.IllegalArgumentException r0 = oOOO0O0O.oOOOOo0o.C9298OoooOOo.OyIbF7L6XB(r7, r8, r2, r0)
            throw r0
        L_0x015b:
            java.lang.annotation.Annotation[][] r4 = r1.DxDJysLV5r
            int r6 = r4.length
            oOOO0O0O.oOOOOo0o.Oooo000[] r9 = new oOOO0O0O.oOOOOo0o.Oooo000[r6]
            r1.OooOOO0 = r9
            int r9 = r6 + -1
            r10 = r5
        L_0x0165:
            if (r10 >= r6) goto L_0x091f
            oOOO0O0O.oOOOOo0o.Oooo000[] r11 = r1.OooOOO0
            java.lang.reflect.Type[] r12 = r1.BsUTWEAMAI
            r12 = r12[r10]
            r13 = r4[r10]
            if (r10 != r9) goto L_0x0173
            r14 = r2
            goto L_0x0174
        L_0x0173:
            r14 = r5
        L_0x0174:
            if (r13 == 0) goto L_0x08e3
            int r15 = r13.length
            r16 = r8
            r8 = r5
        L_0x017a:
            if (r8 >= r15) goto L_0x08d7
            r0 = r13[r8]
            boolean r5 = r0 instanceof oOOO0O0O.oOOOOoO0.C9307OooOOOo
            java.lang.String r2 = "@Path parameters may not be used with @Url."
            r17 = r4
            java.lang.Class<java.lang.String> r4 = java.lang.String.class
            if (r5 == 0) goto L_0x021f
            r1.DxDJysLV5r(r10, r12)
            boolean r0 = r1.OooO0Oo
            if (r0 != 0) goto L_0x0215
            boolean r0 = r1.OyIbF7L6XB
            if (r0 != 0) goto L_0x020d
            boolean r0 = r1.OooO00o
            if (r0 != 0) goto L_0x0203
            boolean r0 = r1.OooO0O0
            if (r0 != 0) goto L_0x01f9
            boolean r0 = r1.OooO0OO
            if (r0 != 0) goto L_0x01ef
            java.lang.String r0 = r1.OooO
            if (r0 != 0) goto L_0x01e2
            r0 = 1
            r1.OooO0Oo = r0
            java.lang.Class<okhttp3.HttpUrl> r0 = okhttp3.HttpUrl.class
            if (r12 == r0) goto L_0x01ce
            if (r12 == r4) goto L_0x01ce
            java.lang.Class<java.net.URI> r0 = java.net.URI.class
            if (r12 == r0) goto L_0x01ce
            boolean r0 = r12 instanceof java.lang.Class
            if (r0 == 0) goto L_0x01c4
            r0 = r12
            java.lang.Class r0 = (java.lang.Class) r0
            java.lang.String r0 = r0.getName()
            java.lang.String r2 = "android.net.Uri"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L_0x01c4
            goto L_0x01ce
        L_0x01c4:
            java.lang.String r0 = "@Url must be okhttp3.HttpUrl, String, java.net.URI, or android.net.Uri type."
            r2 = 0
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.IllegalArgumentException r0 = oOOO0O0O.oOOOOo0o.C9298OoooOOo.OooO00o(r7, r10, r0, r2)
            throw r0
        L_0x01ce:
            oOOO0O0O.oOOOOo0o.OooOooO r0 = new oOOO0O0O.oOOOOo0o.OooOooO
            r0.<init>(r7, r10)
            r18 = r6
        L_0x01d5:
            r23 = r8
            r19 = r9
            r21 = r11
            r22 = r14
            r20 = r15
        L_0x01df:
            r2 = -1
            goto L_0x08ae
        L_0x01e2:
            java.lang.String r0 = r1.OooO0o0
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r2 = "@Url cannot be used with @%s URL"
            java.lang.IllegalArgumentException r0 = oOOO0O0O.oOOOOo0o.C9298OoooOOo.OooO00o(r7, r10, r2, r0)
            throw r0
        L_0x01ef:
            java.lang.String r0 = "A @Url parameter must not come after a @QueryMap."
            r3 = 0
            java.lang.Object[] r2 = new java.lang.Object[r3]
            java.lang.IllegalArgumentException r0 = oOOO0O0O.oOOOOo0o.C9298OoooOOo.OooO00o(r7, r10, r0, r2)
            throw r0
        L_0x01f9:
            r3 = 0
            java.lang.String r0 = "A @Url parameter must not come after a @QueryName."
            java.lang.Object[] r2 = new java.lang.Object[r3]
            java.lang.IllegalArgumentException r0 = oOOO0O0O.oOOOOo0o.C9298OoooOOo.OooO00o(r7, r10, r0, r2)
            throw r0
        L_0x0203:
            r3 = 0
            java.lang.String r0 = "A @Url parameter must not come after a @Query."
            java.lang.Object[] r2 = new java.lang.Object[r3]
            java.lang.IllegalArgumentException r0 = oOOO0O0O.oOOOOo0o.C9298OoooOOo.OooO00o(r7, r10, r0, r2)
            throw r0
        L_0x020d:
            r3 = 0
            java.lang.Object[] r0 = new java.lang.Object[r3]
            java.lang.IllegalArgumentException r0 = oOOO0O0O.oOOOOo0o.C9298OoooOOo.OooO00o(r7, r10, r2, r0)
            throw r0
        L_0x0215:
            r3 = 0
            java.lang.String r0 = "Multiple @Url method annotations found."
            java.lang.Object[] r2 = new java.lang.Object[r3]
            java.lang.IllegalArgumentException r0 = oOOO0O0O.oOOOOo0o.C9298OoooOOo.OooO00o(r7, r10, r0, r2)
            throw r0
        L_0x021f:
            boolean r5 = r0 instanceof oOOO0O0O.oOOOOoO0.OooOO0
            r18 = r6
            oOOO0O0O.oOOOOo0o.OoooO00 r6 = r1.HISPj7KHQ7
            if (r5 == 0) goto L_0x02bb
            r1.DxDJysLV5r(r10, r12)
            boolean r4 = r1.OooO00o
            if (r4 != 0) goto L_0x02b1
            boolean r4 = r1.OooO0O0
            if (r4 != 0) goto L_0x02a7
            boolean r4 = r1.OooO0OO
            if (r4 != 0) goto L_0x029d
            boolean r4 = r1.OooO0Oo
            if (r4 != 0) goto L_0x0295
            java.lang.String r2 = r1.OooO
            if (r2 == 0) goto L_0x0288
            r2 = 1
            r1.OyIbF7L6XB = r2
            oOOO0O0O.oOOOOoO0.OooOO0 r0 = (oOOO0O0O.oOOOOoO0.OooOO0) r0
            java.lang.String r2 = r0.value()
            java.util.regex.Pattern r4 = PARAM_NAME_REGEX
            java.util.regex.Matcher r4 = r4.matcher(r2)
            boolean r4 = r4.matches()
            if (r4 == 0) goto L_0x0277
            java.util.LinkedHashSet r4 = r1.OooOO0o
            boolean r4 = r4.contains(r2)
            if (r4 == 0) goto L_0x026a
            r6.R7N8DF4OVS(r12, r13)
            oOOO0O0O.oOOOOo0o.OooOoO0 r4 = new oOOO0O0O.oOOOOo0o.OooOoO0
            boolean r0 = r0.encoded()
            r4.<init>(r7, r10, r2, r0)
            r0 = r4
            goto L_0x01d5
        L_0x026a:
            java.lang.String r0 = r1.OooO
            java.lang.Object[] r0 = new java.lang.Object[]{r0, r2}
            java.lang.String r2 = "URL \"%s\" does not contain \"{%s}\"."
            java.lang.IllegalArgumentException r0 = oOOO0O0O.oOOOOo0o.C9298OoooOOo.OooO00o(r7, r10, r2, r0)
            throw r0
        L_0x0277:
            java.util.regex.Pattern r0 = PARAM_URL_REGEX
            java.lang.String r0 = r0.pattern()
            java.lang.Object[] r0 = new java.lang.Object[]{r0, r2}
            java.lang.String r2 = "@Path parameter name must match %s. Found: %s"
            java.lang.IllegalArgumentException r0 = oOOO0O0O.oOOOOo0o.C9298OoooOOo.OooO00o(r7, r10, r2, r0)
            throw r0
        L_0x0288:
            java.lang.String r0 = r1.OooO0o0
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r2 = "@Path can only be used with relative url on @%s"
            java.lang.IllegalArgumentException r0 = oOOO0O0O.oOOOOo0o.C9298OoooOOo.OooO00o(r7, r10, r2, r0)
            throw r0
        L_0x0295:
            r0 = 0
            java.lang.Object[] r0 = new java.lang.Object[r0]
            java.lang.IllegalArgumentException r0 = oOOO0O0O.oOOOOo0o.C9298OoooOOo.OooO00o(r7, r10, r2, r0)
            throw r0
        L_0x029d:
            r0 = 0
            java.lang.String r2 = "A @Path parameter must not come after a @QueryMap."
            java.lang.Object[] r0 = new java.lang.Object[r0]
            java.lang.IllegalArgumentException r0 = oOOO0O0O.oOOOOo0o.C9298OoooOOo.OooO00o(r7, r10, r2, r0)
            throw r0
        L_0x02a7:
            r0 = 0
            java.lang.String r2 = "A @Path parameter must not come after a @QueryName."
            java.lang.Object[] r0 = new java.lang.Object[r0]
            java.lang.IllegalArgumentException r0 = oOOO0O0O.oOOOOo0o.C9298OoooOOo.OooO00o(r7, r10, r2, r0)
            throw r0
        L_0x02b1:
            r0 = 0
            java.lang.String r2 = "A @Path parameter must not come after a @Query."
            java.lang.Object[] r0 = new java.lang.Object[r0]
            java.lang.IllegalArgumentException r0 = oOOO0O0O.oOOOOo0o.C9298OoooOOo.OooO00o(r7, r10, r2, r0)
            throw r0
        L_0x02bb:
            boolean r2 = r0 instanceof oOOO0O0O.oOOOOoO0.OooOO0O
            java.lang.String r5 = "<String>)"
            r19 = r9
            java.lang.String r9 = " must include generic type (e.g., "
            r20 = r15
            java.lang.Class<java.lang.Iterable> r15 = java.lang.Iterable.class
            if (r2 == 0) goto L_0x0350
            r1.DxDJysLV5r(r10, r12)
            oOOO0O0O.oOOOOoO0.OooOO0O r0 = (oOOO0O0O.oOOOOoO0.OooOO0O) r0
            java.lang.String r2 = r0.value()
            boolean r0 = r0.encoded()
            java.lang.Class r4 = oOOO0O0O.oOOOOo0o.C9298OoooOOo.BsUTWEAMAI(r12)
            r21 = r11
            r11 = 1
            r1.OooO00o = r11
            boolean r11 = r15.isAssignableFrom(r4)
            if (r11 == 0) goto L_0x0329
            boolean r11 = r12 instanceof java.lang.reflect.ParameterizedType
            if (r11 == 0) goto L_0x0304
            r4 = r12
            java.lang.reflect.ParameterizedType r4 = (java.lang.reflect.ParameterizedType) r4
            r5 = 0
            java.lang.reflect.Type r4 = oOOO0O0O.oOOOOo0o.C9298OoooOOo.DxDJysLV5r(r5, r4)
            r6.R7N8DF4OVS(r4, r13)
            oOOO0O0O.oOOOOo0o.OooOoO r4 = new oOOO0O0O.oOOOOo0o.OooOoO
            r4.<init>(r2, r0)
            oOOO0O0O.oOOOOo0o.OooOOOo r0 = new oOOO0O0O.oOOOOo0o.OooOOOo
            r0.<init>(r4, r5)
        L_0x02fe:
            r23 = r8
            r22 = r14
            goto L_0x01df
        L_0x0304:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r2 = r4.getSimpleName()
            r0.append(r2)
            r0.append(r9)
            java.lang.String r2 = r4.getSimpleName()
            r0.append(r2)
            r0.append(r5)
            java.lang.String r0 = r0.toString()
            r2 = 0
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.IllegalArgumentException r0 = oOOO0O0O.oOOOOo0o.C9298OoooOOo.OooO00o(r7, r10, r0, r2)
            throw r0
        L_0x0329:
            boolean r5 = r4.isArray()
            if (r5 == 0) goto L_0x0346
            java.lang.Class r4 = r4.getComponentType()
            java.lang.Class r4 = HISPj7KHQ7(r4)
            r6.R7N8DF4OVS(r4, r13)
            oOOO0O0O.oOOOOo0o.OooOoO r4 = new oOOO0O0O.oOOOOo0o.OooOoO
            r4.<init>(r2, r0)
            oOOO0O0O.oOOOOo0o.OooOOOo r0 = new oOOO0O0O.oOOOOo0o.OooOOOo
            r2 = 1
            r0.<init>(r4, r2)
            goto L_0x02fe
        L_0x0346:
            r6.R7N8DF4OVS(r12, r13)
            oOOO0O0O.oOOOOo0o.OooOoO r4 = new oOOO0O0O.oOOOOo0o.OooOoO
            r4.<init>(r2, r0)
            r0 = r4
            goto L_0x02fe
        L_0x0350:
            r21 = r11
            boolean r2 = r0 instanceof oOOO0O0O.oOOOOoO0.OooOOO0
            if (r2 == 0) goto L_0x03d5
            r1.DxDJysLV5r(r10, r12)
            oOOO0O0O.oOOOOoO0.OooOOO0 r0 = (oOOO0O0O.oOOOOoO0.OooOOO0) r0
            boolean r0 = r0.encoded()
            java.lang.Class r2 = oOOO0O0O.oOOOOo0o.C9298OoooOOo.BsUTWEAMAI(r12)
            r4 = 1
            r1.OooO0O0 = r4
            boolean r4 = r15.isAssignableFrom(r2)
            if (r4 == 0) goto L_0x03ac
            boolean r4 = r12 instanceof java.lang.reflect.ParameterizedType
            if (r4 == 0) goto L_0x0387
            r2 = r12
            java.lang.reflect.ParameterizedType r2 = (java.lang.reflect.ParameterizedType) r2
            r4 = 0
            java.lang.reflect.Type r2 = oOOO0O0O.oOOOOo0o.C9298OoooOOo.DxDJysLV5r(r4, r2)
            r6.R7N8DF4OVS(r2, r13)
            oOOO0O0O.oOOOOo0o.OooOoo0 r2 = new oOOO0O0O.oOOOOo0o.OooOoo0
            r2.<init>(r0)
            oOOO0O0O.oOOOOo0o.OooOOOo r0 = new oOOO0O0O.oOOOOo0o.OooOOOo
            r0.<init>(r2, r4)
            goto L_0x02fe
        L_0x0387:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r3 = r2.getSimpleName()
            r0.append(r3)
            r0.append(r9)
            java.lang.String r2 = r2.getSimpleName()
            r0.append(r2)
            r0.append(r5)
            java.lang.String r0 = r0.toString()
            r2 = 0
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.IllegalArgumentException r0 = oOOO0O0O.oOOOOo0o.C9298OoooOOo.OooO00o(r7, r10, r0, r2)
            throw r0
        L_0x03ac:
            boolean r4 = r2.isArray()
            if (r4 == 0) goto L_0x03ca
            java.lang.Class r2 = r2.getComponentType()
            java.lang.Class r2 = HISPj7KHQ7(r2)
            r6.R7N8DF4OVS(r2, r13)
            oOOO0O0O.oOOOOo0o.OooOoo0 r2 = new oOOO0O0O.oOOOOo0o.OooOoo0
            r2.<init>(r0)
            oOOO0O0O.oOOOOo0o.OooOOOo r0 = new oOOO0O0O.oOOOOo0o.OooOOOo
            r4 = 1
            r0.<init>(r2, r4)
            goto L_0x02fe
        L_0x03ca:
            r6.R7N8DF4OVS(r12, r13)
            oOOO0O0O.oOOOOo0o.OooOoo0 r2 = new oOOO0O0O.oOOOOo0o.OooOoo0
            r2.<init>(r0)
            r0 = r2
            goto L_0x02fe
        L_0x03d5:
            boolean r2 = r0 instanceof oOOO0O0O.oOOOOoO0.C9306OooOO0o
            java.lang.String r11 = "Map must include generic types (e.g., Map<String, String>)"
            r22 = r14
            java.lang.Class<java.util.Map> r14 = java.util.Map.class
            if (r2 == 0) goto L_0x043f
            r1.DxDJysLV5r(r10, r12)
            java.lang.Class r2 = oOOO0O0O.oOOOOo0o.C9298OoooOOo.BsUTWEAMAI(r12)
            r5 = 1
            r1.OooO0OO = r5
            boolean r9 = r14.isAssignableFrom(r2)
            if (r9 == 0) goto L_0x0435
            java.lang.reflect.Type r2 = oOOO0O0O.oOOOOo0o.C9298OoooOOo.R7N8DF4OVS(r12, r2)
            boolean r9 = r2 instanceof java.lang.reflect.ParameterizedType
            if (r9 == 0) goto L_0x042d
            java.lang.reflect.ParameterizedType r2 = (java.lang.reflect.ParameterizedType) r2
            r9 = 0
            java.lang.reflect.Type r11 = oOOO0O0O.oOOOOo0o.C9298OoooOOo.DxDJysLV5r(r9, r2)
            if (r4 != r11) goto L_0x0417
            java.lang.reflect.Type r2 = oOOO0O0O.oOOOOo0o.C9298OoooOOo.DxDJysLV5r(r5, r2)
            r6.R7N8DF4OVS(r2, r13)
            oOOO0O0O.oOOOOo0o.OooOoOO r2 = new oOOO0O0O.oOOOOo0o.OooOoOO
            oOOO0O0O.oOOOOoO0.OooOO0o r0 = (oOOO0O0O.oOOOOoO0.C9306OooOO0o) r0
            boolean r0 = r0.encoded()
            r2.<init>(r7, r10, r0)
        L_0x0412:
            r0 = r2
        L_0x0413:
            r23 = r8
            goto L_0x01df
        L_0x0417:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "@QueryMap keys must be of type String: "
            r0.<init>(r2)
            r0.append(r11)
            java.lang.String r0 = r0.toString()
            r2 = 0
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.IllegalArgumentException r0 = oOOO0O0O.oOOOOo0o.C9298OoooOOo.OooO00o(r7, r10, r0, r2)
            throw r0
        L_0x042d:
            r2 = 0
            java.lang.Object[] r0 = new java.lang.Object[r2]
            java.lang.IllegalArgumentException r0 = oOOO0O0O.oOOOOo0o.C9298OoooOOo.OooO00o(r7, r10, r11, r0)
            throw r0
        L_0x0435:
            r2 = 0
            java.lang.String r0 = "@QueryMap parameter type must be Map."
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.IllegalArgumentException r0 = oOOO0O0O.oOOOOo0o.C9298OoooOOo.OooO00o(r7, r10, r0, r2)
            throw r0
        L_0x043f:
            boolean r2 = r0 instanceof oOOO0O0O.oOOOOoO0.OyIbF7L6XB
            if (r2 == 0) goto L_0x04bd
            r1.DxDJysLV5r(r10, r12)
            oOOO0O0O.oOOOOoO0.OyIbF7L6XB r0 = (oOOO0O0O.oOOOOoO0.OyIbF7L6XB) r0
            java.lang.String r0 = r0.value()
            java.lang.Class r2 = oOOO0O0O.oOOOOo0o.C9298OoooOOo.BsUTWEAMAI(r12)
            boolean r4 = r15.isAssignableFrom(r2)
            if (r4 == 0) goto L_0x0495
            boolean r4 = r12 instanceof java.lang.reflect.ParameterizedType
            if (r4 == 0) goto L_0x0470
            r2 = r12
            java.lang.reflect.ParameterizedType r2 = (java.lang.reflect.ParameterizedType) r2
            r4 = 0
            java.lang.reflect.Type r2 = oOOO0O0O.oOOOOo0o.C9298OoooOOo.DxDJysLV5r(r4, r2)
            r6.R7N8DF4OVS(r2, r13)
            oOOO0O0O.oOOOOo0o.OooOo00 r2 = new oOOO0O0O.oOOOOo0o.OooOo00
            r2.<init>(r0)
            oOOO0O0O.oOOOOo0o.OooOOOo r0 = new oOOO0O0O.oOOOOo0o.OooOOOo
            r0.<init>(r2, r4)
            goto L_0x0413
        L_0x0470:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r3 = r2.getSimpleName()
            r0.append(r3)
            r0.append(r9)
            java.lang.String r2 = r2.getSimpleName()
            r0.append(r2)
            r0.append(r5)
            java.lang.String r0 = r0.toString()
            r2 = 0
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.IllegalArgumentException r0 = oOOO0O0O.oOOOOo0o.C9298OoooOOo.OooO00o(r7, r10, r0, r2)
            throw r0
        L_0x0495:
            boolean r4 = r2.isArray()
            if (r4 == 0) goto L_0x04b3
            java.lang.Class r2 = r2.getComponentType()
            java.lang.Class r2 = HISPj7KHQ7(r2)
            r6.R7N8DF4OVS(r2, r13)
            oOOO0O0O.oOOOOo0o.OooOo00 r2 = new oOOO0O0O.oOOOOo0o.OooOo00
            r2.<init>(r0)
            oOOO0O0O.oOOOOo0o.OooOOOo r0 = new oOOO0O0O.oOOOOo0o.OooOOOo
            r4 = 1
            r0.<init>(r2, r4)
            goto L_0x0413
        L_0x04b3:
            r6.R7N8DF4OVS(r12, r13)
            oOOO0O0O.oOOOOo0o.OooOo00 r2 = new oOOO0O0O.oOOOOo0o.OooOo00
            r2.<init>(r0)
            goto L_0x0412
        L_0x04bd:
            boolean r2 = r0 instanceof oOOO0O0O.oOOOOoO0.OooO00o
            if (r2 == 0) goto L_0x0521
            java.lang.Class<okhttp3.Headers> r0 = okhttp3.Headers.class
            if (r12 != r0) goto L_0x04cc
            oOOO0O0O.oOOOOo0o.OooOo0O r0 = new oOOO0O0O.oOOOOo0o.OooOo0O
            r0.<init>(r7, r10)
            goto L_0x0413
        L_0x04cc:
            r1.DxDJysLV5r(r10, r12)
            java.lang.Class r0 = oOOO0O0O.oOOOOo0o.C9298OoooOOo.BsUTWEAMAI(r12)
            boolean r2 = r14.isAssignableFrom(r0)
            if (r2 == 0) goto L_0x0517
            java.lang.reflect.Type r0 = oOOO0O0O.oOOOOo0o.C9298OoooOOo.R7N8DF4OVS(r12, r0)
            boolean r2 = r0 instanceof java.lang.reflect.ParameterizedType
            if (r2 == 0) goto L_0x050f
            java.lang.reflect.ParameterizedType r0 = (java.lang.reflect.ParameterizedType) r0
            r2 = 0
            java.lang.reflect.Type r5 = oOOO0O0O.oOOOOo0o.C9298OoooOOo.DxDJysLV5r(r2, r0)
            if (r4 != r5) goto L_0x04f9
            r2 = 1
            java.lang.reflect.Type r0 = oOOO0O0O.oOOOOo0o.C9298OoooOOo.DxDJysLV5r(r2, r0)
            r6.R7N8DF4OVS(r0, r13)
            oOOO0O0O.oOOOOo0o.OooOo0 r0 = new oOOO0O0O.oOOOOo0o.OooOo0
            r0.<init>(r7, r10)
            goto L_0x0413
        L_0x04f9:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "@HeaderMap keys must be of type String: "
            r0.<init>(r2)
            r0.append(r5)
            java.lang.String r0 = r0.toString()
            r2 = 0
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.IllegalArgumentException r0 = oOOO0O0O.oOOOOo0o.C9298OoooOOo.OooO00o(r7, r10, r0, r2)
            throw r0
        L_0x050f:
            r2 = 0
            java.lang.Object[] r0 = new java.lang.Object[r2]
            java.lang.IllegalArgumentException r0 = oOOO0O0O.oOOOOo0o.C9298OoooOOo.OooO00o(r7, r10, r11, r0)
            throw r0
        L_0x0517:
            r2 = 0
            java.lang.String r0 = "@HeaderMap parameter type must be Map."
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.IllegalArgumentException r0 = oOOO0O0O.oOOOOo0o.C9298OoooOOo.OooO00o(r7, r10, r0, r2)
            throw r0
        L_0x0521:
            boolean r2 = r0 instanceof oOOO0O0O.oOOOOoO0.eyd3OXAZgV
            if (r2 == 0) goto L_0x05b6
            r1.DxDJysLV5r(r10, r12)
            boolean r2 = r1.OooO0oO
            if (r2 == 0) goto L_0x05ac
            oOOO0O0O.oOOOOoO0.eyd3OXAZgV r0 = (oOOO0O0O.oOOOOoO0.eyd3OXAZgV) r0
            java.lang.String r2 = r0.value()
            boolean r0 = r0.encoded()
            r4 = 1
            r1.R7N8DF4OVS = r4
            java.lang.Class r4 = oOOO0O0O.oOOOOo0o.C9298OoooOOo.BsUTWEAMAI(r12)
            boolean r11 = r15.isAssignableFrom(r4)
            if (r11 == 0) goto L_0x0583
            boolean r11 = r12 instanceof java.lang.reflect.ParameterizedType
            if (r11 == 0) goto L_0x055e
            r4 = r12
            java.lang.reflect.ParameterizedType r4 = (java.lang.reflect.ParameterizedType) r4
            r5 = 0
            java.lang.reflect.Type r4 = oOOO0O0O.oOOOOo0o.C9298OoooOOo.DxDJysLV5r(r5, r4)
            r6.R7N8DF4OVS(r4, r13)
            oOOO0O0O.oOOOOo0o.OooOOo r4 = new oOOO0O0O.oOOOOo0o.OooOOo
            r4.<init>(r2, r0)
            oOOO0O0O.oOOOOo0o.OooOOOo r0 = new oOOO0O0O.oOOOOo0o.OooOOOo
            r0.<init>(r4, r5)
            goto L_0x0413
        L_0x055e:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r2 = r4.getSimpleName()
            r0.append(r2)
            r0.append(r9)
            java.lang.String r2 = r4.getSimpleName()
            r0.append(r2)
            r0.append(r5)
            java.lang.String r0 = r0.toString()
            r2 = 0
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.IllegalArgumentException r0 = oOOO0O0O.oOOOOo0o.C9298OoooOOo.OooO00o(r7, r10, r0, r2)
            throw r0
        L_0x0583:
            boolean r5 = r4.isArray()
            if (r5 == 0) goto L_0x05a1
            java.lang.Class r4 = r4.getComponentType()
            java.lang.Class r4 = HISPj7KHQ7(r4)
            r6.R7N8DF4OVS(r4, r13)
            oOOO0O0O.oOOOOo0o.OooOOo r4 = new oOOO0O0O.oOOOOo0o.OooOOo
            r4.<init>(r2, r0)
            oOOO0O0O.oOOOOo0o.OooOOOo r0 = new oOOO0O0O.oOOOOo0o.OooOOOo
            r2 = 1
            r0.<init>(r4, r2)
            goto L_0x0413
        L_0x05a1:
            r6.R7N8DF4OVS(r12, r13)
            oOOO0O0O.oOOOOo0o.OooOOo r4 = new oOOO0O0O.oOOOOo0o.OooOOo
            r4.<init>(r2, r0)
            r0 = r4
            goto L_0x0413
        L_0x05ac:
            java.lang.String r0 = "@Field parameters can only be used with form encoding."
            r2 = 0
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.IllegalArgumentException r0 = oOOO0O0O.oOOOOo0o.C9298OoooOOo.OooO00o(r7, r10, r0, r2)
            throw r0
        L_0x05b6:
            boolean r2 = r0 instanceof oOOO0O0O.oOOOOoO0.DxDJysLV5r
            if (r2 == 0) goto L_0x0625
            r1.DxDJysLV5r(r10, r12)
            boolean r2 = r1.OooO0oO
            if (r2 == 0) goto L_0x061b
            java.lang.Class r2 = oOOO0O0O.oOOOOo0o.C9298OoooOOo.BsUTWEAMAI(r12)
            boolean r5 = r14.isAssignableFrom(r2)
            if (r5 == 0) goto L_0x0611
            java.lang.reflect.Type r2 = oOOO0O0O.oOOOOo0o.C9298OoooOOo.R7N8DF4OVS(r12, r2)
            boolean r5 = r2 instanceof java.lang.reflect.ParameterizedType
            if (r5 == 0) goto L_0x0609
            java.lang.reflect.ParameterizedType r2 = (java.lang.reflect.ParameterizedType) r2
            r5 = 0
            java.lang.reflect.Type r9 = oOOO0O0O.oOOOOo0o.C9298OoooOOo.DxDJysLV5r(r5, r2)
            if (r4 != r9) goto L_0x05f3
            r4 = 1
            java.lang.reflect.Type r2 = oOOO0O0O.oOOOOo0o.C9298OoooOOo.DxDJysLV5r(r4, r2)
            r6.R7N8DF4OVS(r2, r13)
            r1.R7N8DF4OVS = r4
            oOOO0O0O.oOOOOo0o.OooOOoo r2 = new oOOO0O0O.oOOOOo0o.OooOOoo
            oOOO0O0O.oOOOOoO0.DxDJysLV5r r0 = (oOOO0O0O.oOOOOoO0.DxDJysLV5r) r0
            boolean r0 = r0.encoded()
            r2.<init>(r7, r10, r0)
            goto L_0x0412
        L_0x05f3:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "@FieldMap keys must be of type String: "
            r0.<init>(r2)
            r0.append(r9)
            java.lang.String r0 = r0.toString()
            r2 = 0
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.IllegalArgumentException r0 = oOOO0O0O.oOOOOo0o.C9298OoooOOo.OooO00o(r7, r10, r0, r2)
            throw r0
        L_0x0609:
            r2 = 0
            java.lang.Object[] r0 = new java.lang.Object[r2]
            java.lang.IllegalArgumentException r0 = oOOO0O0O.oOOOOo0o.C9298OoooOOo.OooO00o(r7, r10, r11, r0)
            throw r0
        L_0x0611:
            r2 = 0
            java.lang.String r0 = "@FieldMap parameter type must be Map."
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.IllegalArgumentException r0 = oOOO0O0O.oOOOOo0o.C9298OoooOOo.OooO00o(r7, r10, r0, r2)
            throw r0
        L_0x061b:
            r2 = 0
            java.lang.String r0 = "@FieldMap parameters can only be used with form encoding."
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.IllegalArgumentException r0 = oOOO0O0O.oOOOOo0o.C9298OoooOOo.OooO00o(r7, r10, r0, r2)
            throw r0
        L_0x0625:
            boolean r2 = r0 instanceof oOOO0O0O.oOOOOoO0.C9305OooO0oo
            r23 = r8
            java.lang.Class<okhttp3.MultipartBody$Part> r8 = okhttp3.MultipartBody.Part.class
            if (r2 == 0) goto L_0x078e
            r1.DxDJysLV5r(r10, r12)
            boolean r2 = r1.OooO0oo
            if (r2 == 0) goto L_0x0784
            oOOO0O0O.oOOOOoO0.OooO0oo r0 = (oOOO0O0O.oOOOOoO0.C9305OooO0oo) r0
            r2 = 1
            r1.cWbN6pumKk = r2
            java.lang.String r2 = r0.value()
            java.lang.Class r4 = oOOO0O0O.oOOOOo0o.C9298OoooOOo.BsUTWEAMAI(r12)
            boolean r11 = r2.isEmpty()
            if (r11 == 0) goto L_0x06cb
            boolean r0 = r15.isAssignableFrom(r4)
            oOOO0O0O.oOOOOo0o.OooOoo r2 = oOOO0O0O.oOOOOo0o.C9279OooOoo.HISPj7KHQ7
            java.lang.String r6 = "@Part annotation must supply a name or use MultipartBody.Part parameter type."
            if (r0 == 0) goto L_0x069a
            boolean r0 = r12 instanceof java.lang.reflect.ParameterizedType
            if (r0 == 0) goto L_0x0675
            r0 = r12
            java.lang.reflect.ParameterizedType r0 = (java.lang.reflect.ParameterizedType) r0
            r4 = 0
            java.lang.reflect.Type r0 = oOOO0O0O.oOOOOo0o.C9298OoooOOo.DxDJysLV5r(r4, r0)
            java.lang.Class r0 = oOOO0O0O.oOOOOo0o.C9298OoooOOo.BsUTWEAMAI(r0)
            boolean r0 = r8.isAssignableFrom(r0)
            if (r0 == 0) goto L_0x066e
            oOOO0O0O.oOOOOo0o.OooOOOo r0 = new oOOO0O0O.oOOOOo0o.OooOOOo
            r0.<init>(r2, r4)
            goto L_0x01df
        L_0x066e:
            java.lang.Object[] r0 = new java.lang.Object[r4]
            java.lang.IllegalArgumentException r0 = oOOO0O0O.oOOOOo0o.C9298OoooOOo.OooO00o(r7, r10, r6, r0)
            throw r0
        L_0x0675:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r2 = r4.getSimpleName()
            r0.append(r2)
            r0.append(r9)
            java.lang.String r2 = r4.getSimpleName()
            r0.append(r2)
            r0.append(r5)
            java.lang.String r0 = r0.toString()
            r2 = 0
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.IllegalArgumentException r0 = oOOO0O0O.oOOOOo0o.C9298OoooOOo.OooO00o(r7, r10, r0, r2)
            throw r0
        L_0x069a:
            boolean r0 = r4.isArray()
            if (r0 == 0) goto L_0x06ba
            java.lang.Class r0 = r4.getComponentType()
            boolean r0 = r8.isAssignableFrom(r0)
            if (r0 == 0) goto L_0x06b2
            oOOO0O0O.oOOOOo0o.OooOOOo r0 = new oOOO0O0O.oOOOOo0o.OooOOOo
            r4 = 1
            r0.<init>(r2, r4)
            goto L_0x01df
        L_0x06b2:
            r0 = 0
            java.lang.Object[] r0 = new java.lang.Object[r0]
            java.lang.IllegalArgumentException r0 = oOOO0O0O.oOOOOo0o.C9298OoooOOo.OooO00o(r7, r10, r6, r0)
            throw r0
        L_0x06ba:
            r0 = 0
            boolean r4 = r8.isAssignableFrom(r4)
            if (r4 == 0) goto L_0x06c4
        L_0x06c1:
            r0 = r2
            goto L_0x01df
        L_0x06c4:
            java.lang.Object[] r0 = new java.lang.Object[r0]
            java.lang.IllegalArgumentException r0 = oOOO0O0O.oOOOOo0o.C9298OoooOOo.OooO00o(r7, r10, r6, r0)
            throw r0
        L_0x06cb:
            java.lang.String r11 = "form-data; name=\""
            java.lang.String r14 = "\""
            java.lang.String r2 = oOOO0O0O.o000ooo0.OooOOO0.OooO00o(r11, r2, r14)
            java.lang.String r0 = r0.encoding()
            java.lang.String r11 = "Content-Disposition"
            java.lang.String r14 = "Content-Transfer-Encoding"
            java.lang.String[] r0 = new java.lang.String[]{r11, r2, r14, r0}
            okhttp3.Headers r0 = okhttp3.Headers.of((java.lang.String[]) r0)
            boolean r2 = r15.isAssignableFrom(r4)
            java.lang.String r11 = "@Part parameters using the MultipartBody.Part must not include a part name in the annotation."
            if (r2 == 0) goto L_0x073d
            boolean r2 = r12 instanceof java.lang.reflect.ParameterizedType
            if (r2 == 0) goto L_0x0718
            r2 = r12
            java.lang.reflect.ParameterizedType r2 = (java.lang.reflect.ParameterizedType) r2
            r4 = 0
            java.lang.reflect.Type r2 = oOOO0O0O.oOOOOo0o.C9298OoooOOo.DxDJysLV5r(r4, r2)
            java.lang.Class r5 = oOOO0O0O.oOOOOo0o.C9298OoooOOo.BsUTWEAMAI(r2)
            boolean r5 = r8.isAssignableFrom(r5)
            if (r5 != 0) goto L_0x0711
            oOOO0O0O.oOOOOo0o.OooO0o0 r2 = r6.DxDJysLV5r(r2, r13, r3)
            oOOO0O0O.oOOOOo0o.OooOo0o r5 = new oOOO0O0O.oOOOOo0o.OooOo0o
            r5.<init>(r7, r10, r0, r2)
            oOOO0O0O.oOOOOo0o.OooOOOo r0 = new oOOO0O0O.oOOOOo0o.OooOOOo
            r0.<init>(r5, r4)
            goto L_0x01df
        L_0x0711:
            java.lang.Object[] r0 = new java.lang.Object[r4]
            java.lang.IllegalArgumentException r0 = oOOO0O0O.oOOOOo0o.C9298OoooOOo.OooO00o(r7, r10, r11, r0)
            throw r0
        L_0x0718:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r2 = r4.getSimpleName()
            r0.append(r2)
            r0.append(r9)
            java.lang.String r2 = r4.getSimpleName()
            r0.append(r2)
            r0.append(r5)
            java.lang.String r0 = r0.toString()
            r2 = 0
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.IllegalArgumentException r0 = oOOO0O0O.oOOOOo0o.C9298OoooOOo.OooO00o(r7, r10, r0, r2)
            throw r0
        L_0x073d:
            boolean r2 = r4.isArray()
            if (r2 == 0) goto L_0x076a
            java.lang.Class r2 = r4.getComponentType()
            java.lang.Class r2 = HISPj7KHQ7(r2)
            boolean r4 = r8.isAssignableFrom(r2)
            if (r4 != 0) goto L_0x0762
            oOOO0O0O.oOOOOo0o.OooO0o0 r2 = r6.DxDJysLV5r(r2, r13, r3)
            oOOO0O0O.oOOOOo0o.OooOo0o r4 = new oOOO0O0O.oOOOOo0o.OooOo0o
            r4.<init>(r7, r10, r0, r2)
            oOOO0O0O.oOOOOo0o.OooOOOo r0 = new oOOO0O0O.oOOOOo0o.OooOOOo
            r2 = 1
            r0.<init>(r4, r2)
            goto L_0x01df
        L_0x0762:
            r2 = 0
            java.lang.Object[] r0 = new java.lang.Object[r2]
            java.lang.IllegalArgumentException r0 = oOOO0O0O.oOOOOo0o.C9298OoooOOo.OooO00o(r7, r10, r11, r0)
            throw r0
        L_0x076a:
            r2 = 0
            boolean r4 = r8.isAssignableFrom(r4)
            if (r4 != 0) goto L_0x077d
            oOOO0O0O.oOOOOo0o.OooO0o0 r4 = r6.DxDJysLV5r(r12, r13, r3)
            oOOO0O0O.oOOOOo0o.OooOo0o r5 = new oOOO0O0O.oOOOOo0o.OooOo0o
            r5.<init>(r7, r10, r0, r4)
            r0 = r5
            goto L_0x01df
        L_0x077d:
            java.lang.Object[] r0 = new java.lang.Object[r2]
            java.lang.IllegalArgumentException r0 = oOOO0O0O.oOOOOo0o.C9298OoooOOo.OooO00o(r7, r10, r11, r0)
            throw r0
        L_0x0784:
            r2 = 0
            java.lang.String r0 = "@Part parameters can only be used with multipart encoding."
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.IllegalArgumentException r0 = oOOO0O0O.oOOOOo0o.C9298OoooOOo.OooO00o(r7, r10, r0, r2)
            throw r0
        L_0x078e:
            boolean r2 = r0 instanceof oOOO0O0O.oOOOOoO0.OooO
            if (r2 == 0) goto L_0x0813
            r1.DxDJysLV5r(r10, r12)
            boolean r2 = r1.OooO0oo
            if (r2 == 0) goto L_0x0809
            r2 = 1
            r1.cWbN6pumKk = r2
            java.lang.Class r5 = oOOO0O0O.oOOOOo0o.C9298OoooOOo.BsUTWEAMAI(r12)
            boolean r9 = r14.isAssignableFrom(r5)
            if (r9 == 0) goto L_0x07ff
            java.lang.reflect.Type r5 = oOOO0O0O.oOOOOo0o.C9298OoooOOo.R7N8DF4OVS(r12, r5)
            boolean r9 = r5 instanceof java.lang.reflect.ParameterizedType
            if (r9 == 0) goto L_0x07f7
            java.lang.reflect.ParameterizedType r5 = (java.lang.reflect.ParameterizedType) r5
            r9 = 0
            java.lang.reflect.Type r11 = oOOO0O0O.oOOOOo0o.C9298OoooOOo.DxDJysLV5r(r9, r5)
            if (r4 != r11) goto L_0x07e1
            java.lang.reflect.Type r4 = oOOO0O0O.oOOOOo0o.C9298OoooOOo.DxDJysLV5r(r2, r5)
            java.lang.Class r2 = oOOO0O0O.oOOOOo0o.C9298OoooOOo.BsUTWEAMAI(r4)
            boolean r2 = r8.isAssignableFrom(r2)
            if (r2 != 0) goto L_0x07d7
            oOOO0O0O.oOOOOo0o.OooO0o0 r2 = r6.DxDJysLV5r(r4, r13, r3)
            oOOO0O0O.oOOOOoO0.OooO r0 = (oOOO0O0O.oOOOOoO0.OooO) r0
            oOOO0O0O.oOOOOo0o.OooOo r4 = new oOOO0O0O.oOOOOo0o.OooOo
            java.lang.String r0 = r0.encoding()
            r4.<init>(r7, r10, r2, r0)
            r0 = r4
            goto L_0x01df
        L_0x07d7:
            java.lang.String r0 = "@PartMap values cannot be MultipartBody.Part. Use @Part List<Part> or a different value type instead."
            r2 = 0
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.IllegalArgumentException r0 = oOOO0O0O.oOOOOo0o.C9298OoooOOo.OooO00o(r7, r10, r0, r2)
            throw r0
        L_0x07e1:
            r2 = 0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r3 = "@PartMap keys must be of type String: "
            r0.<init>(r3)
            r0.append(r11)
            java.lang.String r0 = r0.toString()
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.IllegalArgumentException r0 = oOOO0O0O.oOOOOo0o.C9298OoooOOo.OooO00o(r7, r10, r0, r2)
            throw r0
        L_0x07f7:
            r2 = 0
            java.lang.Object[] r0 = new java.lang.Object[r2]
            java.lang.IllegalArgumentException r0 = oOOO0O0O.oOOOOo0o.C9298OoooOOo.OooO00o(r7, r10, r11, r0)
            throw r0
        L_0x07ff:
            r2 = 0
            java.lang.String r0 = "@PartMap parameter type must be Map."
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.IllegalArgumentException r0 = oOOO0O0O.oOOOOo0o.C9298OoooOOo.OooO00o(r7, r10, r0, r2)
            throw r0
        L_0x0809:
            r2 = 0
            java.lang.String r0 = "@PartMap parameters can only be used with multipart encoding."
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.IllegalArgumentException r0 = oOOO0O0O.oOOOOo0o.C9298OoooOOo.OooO00o(r7, r10, r0, r2)
            throw r0
        L_0x0813:
            boolean r2 = r0 instanceof oOOO0O0O.oOOOOoO0.HISPj7KHQ7
            if (r2 == 0) goto L_0x0855
            r1.DxDJysLV5r(r10, r12)
            boolean r0 = r1.OooO0oO
            if (r0 != 0) goto L_0x084b
            boolean r0 = r1.OooO0oo
            if (r0 != 0) goto L_0x084b
            boolean r0 = r1.SJowARcXwM
            if (r0 != 0) goto L_0x0841
            oOOO0O0O.oOOOOo0o.OooO0o0 r0 = r6.DxDJysLV5r(r12, r13, r3)     // Catch:{ RuntimeException -> 0x0834 }
            r2 = 1
            r1.SJowARcXwM = r2
            oOOO0O0O.oOOOOo0o.OooOOo0 r2 = new oOOO0O0O.oOOOOo0o.OooOOo0
            r2.<init>(r7, r10, r0)
            goto L_0x06c1
        L_0x0834:
            r0 = move-exception
            r2 = r0
            java.lang.String r0 = "Unable to create @Body converter for %s"
            java.lang.Object[] r3 = new java.lang.Object[]{r12}
            java.lang.IllegalArgumentException r0 = oOOO0O0O.oOOOOo0o.C9298OoooOOo.OooO0O0(r7, r2, r10, r0, r3)
            throw r0
        L_0x0841:
            java.lang.String r0 = "Multiple @Body method annotations found."
            r2 = 0
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.IllegalArgumentException r0 = oOOO0O0O.oOOOOo0o.C9298OoooOOo.OooO00o(r7, r10, r0, r2)
            throw r0
        L_0x084b:
            r2 = 0
            java.lang.String r0 = "@Body parameters cannot be used with form or multi-part encoding."
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.IllegalArgumentException r0 = oOOO0O0O.oOOOOo0o.C9298OoooOOo.OooO00o(r7, r10, r0, r2)
            throw r0
        L_0x0855:
            boolean r0 = r0 instanceof oOOO0O0O.oOOOOoO0.OooOOOO
            if (r0 == 0) goto L_0x08ac
            r1.DxDJysLV5r(r10, r12)
            java.lang.Class r0 = oOOO0O0O.oOOOOo0o.C9298OoooOOo.BsUTWEAMAI(r12)
            r2 = 1
            int r4 = r10 + -1
        L_0x0863:
            if (r4 < 0) goto L_0x08a4
            oOOO0O0O.oOOOOo0o.Oooo000[] r2 = r1.OooOOO0
            r2 = r2[r4]
            boolean r5 = r2 instanceof oOOO0O0O.oOOOOo0o.C9282OooOooo
            if (r5 == 0) goto L_0x0877
            oOOO0O0O.oOOOOo0o.OooOooo r2 = (oOOO0O0O.oOOOOo0o.C9282OooOooo) r2
            java.lang.Class r2 = r2.HISPj7KHQ7
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L_0x0879
        L_0x0877:
            r2 = -1
            goto L_0x08a2
        L_0x0879:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "@Tag type "
            r2.<init>(r3)
            java.lang.String r0 = r0.getName()
            r2.append(r0)
            java.lang.String r0 = " is duplicate of parameter #"
            r2.append(r0)
            r0 = 1
            int r4 = r4 + r0
            r2.append(r4)
            java.lang.String r0 = " and would always overwrite its value."
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r2 = 0
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.IllegalArgumentException r0 = oOOO0O0O.oOOOOo0o.C9298OoooOOo.OooO00o(r7, r10, r0, r2)
            throw r0
        L_0x08a2:
            int r4 = r4 + r2
            goto L_0x0863
        L_0x08a4:
            r2 = -1
            oOOO0O0O.oOOOOo0o.OooOooo r4 = new oOOO0O0O.oOOOOo0o.OooOooo
            r4.<init>(r0)
            r0 = r4
            goto L_0x08ae
        L_0x08ac:
            r2 = -1
            r0 = 0
        L_0x08ae:
            if (r0 != 0) goto L_0x08b2
        L_0x08b0:
            r0 = 1
            goto L_0x08b7
        L_0x08b2:
            if (r16 != 0) goto L_0x08cd
            r16 = r0
            goto L_0x08b0
        L_0x08b7:
            int r8 = r23 + 1
            r4 = r17
            r6 = r18
            r9 = r19
            r15 = r20
            r11 = r21
            r14 = r22
            r5 = 0
            r24 = r2
            r2 = r0
            r0 = r24
            goto L_0x017a
        L_0x08cd:
            java.lang.String r0 = "Multiple Retrofit annotations found, only one allowed."
            r2 = 0
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.IllegalArgumentException r0 = oOOO0O0O.oOOOOo0o.C9298OoooOOo.OooO00o(r7, r10, r0, r2)
            throw r0
        L_0x08d7:
            r2 = r0
            r17 = r4
            r18 = r6
            r19 = r9
            r21 = r11
            r22 = r14
            goto L_0x08f0
        L_0x08e3:
            r2 = r0
            r17 = r4
            r18 = r6
            r19 = r9
            r21 = r11
            r22 = r14
            r16 = 0
        L_0x08f0:
            if (r16 != 0) goto L_0x090c
            if (r22 == 0) goto L_0x0902
            java.lang.Class r0 = oOOO0O0O.oOOOOo0o.C9298OoooOOo.BsUTWEAMAI(r12)     // Catch:{ NoClassDefFoundError -> 0x0902 }
            java.lang.Class<oOOO0O0O.oOo00OoO.eyd3OXAZgV> r4 = oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV.class
            if (r0 != r4) goto L_0x0902
            r0 = 1
            r1.OooOOO = r0     // Catch:{ NoClassDefFoundError -> 0x0902 }
            r16 = 0
            goto L_0x090c
        L_0x0902:
            java.lang.String r0 = "No Retrofit annotation found."
            r2 = 0
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.IllegalArgumentException r0 = oOOO0O0O.oOOOOo0o.C9298OoooOOo.OooO00o(r7, r10, r0, r2)
            throw r0
        L_0x090c:
            r21[r10] = r16
            r0 = 1
            int r10 = r10 + r0
            r4 = r17
            r6 = r18
            r9 = r19
            r5 = 0
            r8 = 0
            r24 = r2
            r2 = r0
            r0 = r24
            goto L_0x0165
        L_0x091f:
            java.lang.String r0 = r1.OooO
            if (r0 != 0) goto L_0x0936
            boolean r0 = r1.OooO0Oo
            if (r0 == 0) goto L_0x0928
            goto L_0x0936
        L_0x0928:
            java.lang.String r0 = r1.OooO0o0
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r2 = "Missing either @%s URL or @Url parameter."
            r3 = 0
            java.lang.IllegalArgumentException r0 = oOOO0O0O.oOOOOo0o.C9298OoooOOo.OyIbF7L6XB(r7, r3, r2, r0)
            throw r0
        L_0x0936:
            boolean r0 = r1.OooO0oO
            if (r0 != 0) goto L_0x0952
            boolean r2 = r1.OooO0oo
            if (r2 != 0) goto L_0x0952
            boolean r2 = r1.OooO0o
            if (r2 != 0) goto L_0x0952
            boolean r2 = r1.SJowARcXwM
            if (r2 != 0) goto L_0x0947
            goto L_0x0952
        L_0x0947:
            r2 = 0
            java.lang.Object[] r0 = new java.lang.Object[r2]
            java.lang.String r2 = "Non-body HTTP method cannot contain @Body."
            r3 = 0
            java.lang.IllegalArgumentException r0 = oOOO0O0O.oOOOOo0o.C9298OoooOOo.OyIbF7L6XB(r7, r3, r2, r0)
            throw r0
        L_0x0952:
            if (r0 == 0) goto L_0x0964
            boolean r0 = r1.R7N8DF4OVS
            if (r0 == 0) goto L_0x0959
            goto L_0x0964
        L_0x0959:
            r0 = 0
            java.lang.Object[] r0 = new java.lang.Object[r0]
            java.lang.String r2 = "Form-encoded method must contain at least one @Field."
            r3 = 0
            java.lang.IllegalArgumentException r0 = oOOO0O0O.oOOOOo0o.C9298OoooOOo.OyIbF7L6XB(r7, r3, r2, r0)
            throw r0
        L_0x0964:
            boolean r0 = r1.OooO0oo
            if (r0 == 0) goto L_0x0978
            boolean r0 = r1.cWbN6pumKk
            if (r0 == 0) goto L_0x096d
            goto L_0x0978
        L_0x096d:
            r0 = 0
            java.lang.Object[] r0 = new java.lang.Object[r0]
            java.lang.String r2 = "Multipart method must contain at least one @Part."
            r3 = 0
            java.lang.IllegalArgumentException r0 = oOOO0O0O.oOOOOo0o.C9298OoooOOo.OyIbF7L6XB(r7, r3, r2, r0)
            throw r0
        L_0x0978:
            oOOO0O0O.oOOOOo0o.Oooo0o r0 = new oOOO0O0O.oOOOOo0o.Oooo0o
            r0.<init>(r1)
            return r0
        L_0x097e:
            r0 = r5
            r3 = r8
            java.lang.Object[] r0 = new java.lang.Object[r0]
            java.lang.String r2 = "HTTP method annotation is required (e.g., @GET, @POST, etc.)."
            java.lang.IllegalArgumentException r0 = oOOO0O0O.oOOOOo0o.C9298OoooOOo.OyIbF7L6XB(r7, r3, r2, r0)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oOOOOo0o.C9289Oooo0o0.Wja3o2vx62():oOOO0O0O.oOOOOo0o.Oooo0o");
    }

    public final void eyd3OXAZgV(String str, String str2, boolean z) {
        String str3 = this.OooO0o0;
        Method method = this.Wja3o2vx62;
        if (str3 == null) {
            this.OooO0o0 = str;
            this.OooO0o = z;
            if (!str2.isEmpty()) {
                int indexOf = str2.indexOf(63);
                if (indexOf != -1 && indexOf < str2.length() - 1) {
                    String substring = str2.substring(indexOf + 1);
                    if (PARAM_URL_REGEX.matcher(substring).find()) {
                        throw C9298OoooOOo.OyIbF7L6XB(method, (Exception) null, "URL query string \"%s\" must not have replace block. For dynamic query parameters use @Query.", substring);
                    }
                }
                this.OooO = str2;
                Matcher matcher = PARAM_URL_REGEX.matcher(str2);
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                while (matcher.find()) {
                    linkedHashSet.add(matcher.group(1));
                }
                this.OooOO0o = linkedHashSet;
                return;
            }
            return;
        }
        throw C9298OoooOOo.OyIbF7L6XB(method, (Exception) null, "Only one HTTP method is allowed. Found: %s and %s.", str3, str);
    }
}
