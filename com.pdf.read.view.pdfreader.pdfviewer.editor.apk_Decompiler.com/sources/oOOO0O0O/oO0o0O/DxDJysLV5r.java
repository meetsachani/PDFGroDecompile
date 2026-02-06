package oOOO0O0O.oO0O0O;

import java.util.List;
import java.util.Locale;
import kotlin.collections.EmptyList;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Marker;

public final class DxDJysLV5r extends C7699OooO0Oo {
    /* access modifiers changed from: private */
    @NotNull
    public static final DxDJysLV5r Any = new DxDJysLV5r(Marker.ANY_MARKER, Marker.ANY_MARKER);
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    @NotNull
    private final String contentSubtype;
    @NotNull
    private final String contentType;

    public DxDJysLV5r(String str, String str2, String str3, List list) {
        super(str3, list);
        this.contentType = str;
        this.contentSubtype = str2;
    }

    public final String BsUTWEAMAI() {
        return this.contentType;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0065, code lost:
        if (oOOO0O0O.oO0oOo00.C8337OooOOo0.o00Oo0(r0.Wja3o2vx62(), r8, true) != false) goto L_0x0067;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.oO0O0O.DxDJysLV5r R7N8DF4OVS(java.lang.String r8) {
        /*
            r7 = this;
            java.util.List r0 = r7.Wja3o2vx62()
            int r0 = r0.size()
            java.lang.String r1 = "charset"
            if (r0 == 0) goto L_0x0068
            r2 = 1
            if (r0 == r2) goto L_0x0048
            java.util.List r0 = r7.Wja3o2vx62()
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            boolean r3 = r0 instanceof java.util.Collection
            if (r3 == 0) goto L_0x0023
            r3 = r0
            java.util.Collection r3 = (java.util.Collection) r3
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L_0x0023
            goto L_0x0068
        L_0x0023:
            java.util.Iterator r0 = r0.iterator()
        L_0x0027:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L_0x0068
            java.lang.Object r3 = r0.next()
            oOOO0O0O.oO0O0O.OooO0OO r3 = (oOOO0O0O.oO0O0O.OooO0OO) r3
            java.lang.String r4 = r3.HISPj7KHQ7()
            boolean r4 = oOOO0O0O.oO0oOo00.C8337OooOOo0.o00Oo0(r4, r1, r2)
            if (r4 == 0) goto L_0x0027
            java.lang.String r3 = r3.Wja3o2vx62()
            boolean r3 = oOOO0O0O.oO0oOo00.C8337OooOOo0.o00Oo0(r3, r8, r2)
            if (r3 == 0) goto L_0x0027
            goto L_0x0067
        L_0x0048:
            java.util.List r0 = r7.Wja3o2vx62()
            r3 = 0
            java.lang.Object r0 = r0.get(r3)
            oOOO0O0O.oO0O0O.OooO0OO r0 = (oOOO0O0O.oO0O0O.OooO0OO) r0
            java.lang.String r3 = r0.HISPj7KHQ7()
            boolean r3 = oOOO0O0O.oO0oOo00.C8337OooOOo0.o00Oo0(r3, r1, r2)
            if (r3 == 0) goto L_0x0068
            java.lang.String r0 = r0.Wja3o2vx62()
            boolean r0 = oOOO0O0O.oO0oOo00.C8337OooOOo0.o00Oo0(r0, r8, r2)
            if (r0 == 0) goto L_0x0068
        L_0x0067:
            return r7
        L_0x0068:
            oOOO0O0O.oO0O0O.DxDJysLV5r r0 = new oOOO0O0O.oO0O0O.DxDJysLV5r
            java.lang.String r2 = r7.contentType
            java.lang.String r3 = r7.contentSubtype
            java.lang.String r4 = r7.HISPj7KHQ7()
            java.util.List r5 = r7.Wja3o2vx62()
            java.util.Collection r5 = (java.util.Collection) r5
            oOOO0O0O.oO0O0O.OooO0OO r6 = new oOOO0O0O.oO0O0O.OooO0OO
            r6.<init>(r1, r8)
            java.util.ArrayList r8 = oOOO0O0O.oO0oO0.OooOO0.o0000Oo0(r6, r5)
            r0.<init>(r2, r3, r4, r8)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO0O0O.DxDJysLV5r.R7N8DF4OVS(java.lang.String):oOOO0O0O.oO0O0O.DxDJysLV5r");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof DxDJysLV5r) {
            DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) obj;
            return C8337OooOOo0.o00Oo0(this.contentType, dxDJysLV5r.contentType, true) && C8337OooOOo0.o00Oo0(this.contentSubtype, dxDJysLV5r.contentSubtype, true) && C8255OooO0o0.OooO0o(Wja3o2vx62(), dxDJysLV5r.Wja3o2vx62());
        }
    }

    public final int hashCode() {
        String str = this.contentType;
        Locale locale = Locale.ROOT;
        String lowerCase = str.toLowerCase(locale);
        C8255OooO0o0.OooOO0o(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        int hashCode = lowerCase.hashCode();
        String lowerCase2 = this.contentSubtype.toLowerCase(locale);
        C8255OooO0o0.OooOO0o(lowerCase2, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        return (Wja3o2vx62().hashCode() * 31) + lowerCase2.hashCode() + (hashCode * 31) + hashCode;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public DxDJysLV5r(String str, String str2, List list) {
        this(str, str2, str + '/' + str2, list);
        C8255OooO0o0.OooOOO0(str, "contentType");
        C8255OooO0o0.OooOOO0(str2, "contentSubtype");
        C8255OooO0o0.OooOOO0(list, "parameters");
    }

    public DxDJysLV5r(String str, String str2) {
        this(str, str2, EmptyList.INSTANCE);
    }
}
