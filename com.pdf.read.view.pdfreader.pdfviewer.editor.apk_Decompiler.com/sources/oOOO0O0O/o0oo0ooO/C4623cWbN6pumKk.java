package oOOO0O0O.o0Oo0OOo;

import android.content.res.Resources;
import android.text.TextUtils;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import oOOO0O0O.o0OOo0O.Oooo000;
import oOOO0O0O.o0Oo0Oo.OooOo00;

/* renamed from: oOOO0O0O.o0Oo0OOo.cWbN6pumKk  reason: case insensitive filesystem */
public final class C4623cWbN6pumKk implements C4613OooOoo {
    private final Resources resources;

    public C4623cWbN6pumKk(Resources resources2) {
        resources2.getClass();
        this.resources = resources2;
    }

    public final String DxDJysLV5r(String... strArr) {
        String str = "";
        for (String str2 : strArr) {
            if (str2.length() > 0) {
                str = TextUtils.isEmpty(str) ? str2 : this.resources.getString(R.string.exo_item_list, new Object[]{str, str2});
            }
        }
        return str;
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x0072  */
    /* JADX WARNING: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String HISPj7KHQ7(oOOO0O0O.o0OOo0O.Oooo000 r7) {
        /*
            r6 = this;
            java.lang.String r0 = r7.o0000OOO
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            java.lang.String r2 = ""
            if (r1 != 0) goto L_0x003d
            java.lang.String r1 = "und"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L_0x0013
            goto L_0x003d
        L_0x0013:
            int r1 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.HISPj7KHQ7
            r3 = 21
            if (r1 < r3) goto L_0x001e
            java.util.Locale r0 = java.util.Locale.forLanguageTag(r0)
            goto L_0x0024
        L_0x001e:
            java.util.Locale r3 = new java.util.Locale
            r3.<init>(r0)
            r0 = r3
        L_0x0024:
            r3 = 24
            if (r1 < r3) goto L_0x002f
            java.util.Locale$Category r1 = java.util.Locale.Category.DISPLAY
            java.util.Locale r1 = java.util.Locale.getDefault(r1)
            goto L_0x0033
        L_0x002f:
            java.util.Locale r1 = java.util.Locale.getDefault()
        L_0x0033:
            java.lang.String r0 = r0.getDisplayName(r1)
            boolean r3 = android.text.TextUtils.isEmpty(r0)
            if (r3 == 0) goto L_0x003f
        L_0x003d:
            r0 = r2
            goto L_0x0060
        L_0x003f:
            r3 = 1
            r4 = 0
            int r3 = r0.offsetByCodePoints(r4, r3)     // Catch:{ IndexOutOfBoundsException -> 0x0060 }
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ IndexOutOfBoundsException -> 0x0060 }
            r5.<init>()     // Catch:{ IndexOutOfBoundsException -> 0x0060 }
            java.lang.String r4 = r0.substring(r4, r3)     // Catch:{ IndexOutOfBoundsException -> 0x0060 }
            java.lang.String r1 = r4.toUpperCase(r1)     // Catch:{ IndexOutOfBoundsException -> 0x0060 }
            r5.append(r1)     // Catch:{ IndexOutOfBoundsException -> 0x0060 }
            java.lang.String r1 = r0.substring(r3)     // Catch:{ IndexOutOfBoundsException -> 0x0060 }
            r5.append(r1)     // Catch:{ IndexOutOfBoundsException -> 0x0060 }
            java.lang.String r0 = r5.toString()     // Catch:{ IndexOutOfBoundsException -> 0x0060 }
        L_0x0060:
            java.lang.String r1 = r6.Wja3o2vx62(r7)
            java.lang.String[] r0 = new java.lang.String[]{r0, r1}
            java.lang.String r0 = r6.DxDJysLV5r(r0)
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 == 0) goto L_0x007d
            java.lang.String r7 = r7.o0000OO
            boolean r0 = android.text.TextUtils.isEmpty(r7)
            if (r0 == 0) goto L_0x007b
            goto L_0x007c
        L_0x007b:
            r2 = r7
        L_0x007c:
            r0 = r2
        L_0x007d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0Oo0OOo.C4623cWbN6pumKk.HISPj7KHQ7(oOOO0O0O.o0OOo0O.Oooo000):java.lang.String");
    }

    public final String Wja3o2vx62(Oooo000 oooo000) {
        String string = (oooo000.o0000Oo0 & 2) != 0 ? this.resources.getString(R.string.exo_track_role_alternate) : "";
        int i = oooo000.o0000Oo0;
        if ((i & 4) != 0) {
            string = DxDJysLV5r(string, this.resources.getString(R.string.exo_track_role_supplementary));
        }
        if ((i & 8) != 0) {
            string = DxDJysLV5r(string, this.resources.getString(R.string.exo_track_role_commentary));
        }
        return (i & 1088) != 0 ? DxDJysLV5r(string, this.resources.getString(R.string.exo_track_role_closed_captions)) : string;
    }

    public final String eyd3OXAZgV(Oooo000 oooo000) {
        String str;
        String str2;
        Oooo000 oooo0002 = oooo000;
        int R7N8DF4OVS = OooOo00.R7N8DF4OVS(oooo0002.o0000oO0);
        int i = oooo0002.o000O00O;
        int i2 = oooo0002.o000O000;
        int i3 = oooo0002.o000;
        if (R7N8DF4OVS == -1) {
            int i4 = 0;
            String str3 = null;
            String str4 = oooo0002.o0000o0O;
            if (str4 != null) {
                String[] split = TextUtils.isEmpty(str4) ? new String[0] : str4.trim().split("(\\s*,\\s*)", -1);
                int length = split.length;
                int i5 = 0;
                while (true) {
                    if (i5 < length) {
                        str2 = OooOo00.Wja3o2vx62(split[i5]);
                        if (str2 != null && OooOo00.OyIbF7L6XB(str2)) {
                            break;
                        }
                        i5++;
                    } else {
                        break;
                    }
                }
            }
            str2 = null;
            if (str2 == null) {
                if (str4 != null) {
                    String[] split2 = TextUtils.isEmpty(str4) ? new String[0] : str4.trim().split("(\\s*,\\s*)", -1);
                    int length2 = split2.length;
                    while (true) {
                        if (i4 < length2) {
                            String Wja3o2vx62 = OooOo00.Wja3o2vx62(split2[i4]);
                            if (Wja3o2vx62 != null && OooOo00.cWbN6pumKk(Wja3o2vx62)) {
                                str3 = Wja3o2vx62;
                                break;
                            }
                            i4++;
                        } else {
                            break;
                        }
                    }
                }
                if (str3 == null) {
                    if (i3 == -1 && i2 == -1) {
                        if (i == -1 && oooo0002.o000O0 == -1) {
                            R7N8DF4OVS = -1;
                        }
                    }
                }
                R7N8DF4OVS = 1;
            }
            R7N8DF4OVS = 2;
        }
        String str5 = "";
        int i6 = oooo0002.o0000o0;
        if (R7N8DF4OVS == 2) {
            String Wja3o2vx622 = Wja3o2vx62(oooo000);
            String string = (i3 == -1 || i2 == -1) ? str5 : this.resources.getString(R.string.exo_track_resolution, new Object[]{Integer.valueOf(i3), Integer.valueOf(i2)});
            if (i6 != -1) {
                str5 = this.resources.getString(R.string.exo_track_bitrate, new Object[]{Float.valueOf(((float) i6) / 1000000.0f)});
            }
            str = DxDJysLV5r(Wja3o2vx622, string, str5);
        } else if (R7N8DF4OVS == 1) {
            String HISPj7KHQ7 = HISPj7KHQ7(oooo000);
            String string2 = (i == -1 || i < 1) ? str5 : i != 1 ? i != 2 ? (i == 6 || i == 7) ? this.resources.getString(R.string.exo_track_surround_5_point_1) : i != 8 ? this.resources.getString(R.string.exo_track_surround) : this.resources.getString(R.string.exo_track_surround_7_point_1) : this.resources.getString(R.string.exo_track_stereo) : this.resources.getString(R.string.exo_track_mono);
            if (i6 != -1) {
                str5 = this.resources.getString(R.string.exo_track_bitrate, new Object[]{Float.valueOf(((float) i6) / 1000000.0f)});
            }
            str = DxDJysLV5r(HISPj7KHQ7, string2, str5);
        } else {
            str = HISPj7KHQ7(oooo000);
        }
        return str.length() == 0 ? this.resources.getString(R.string.exo_track_unknown) : str;
    }
}
