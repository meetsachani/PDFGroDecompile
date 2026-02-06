package oOOO0O0O.o000Oo00;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.fonts.FontStyle;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.IOException;
import java.util.List;
import oOOO0O0O.o000OoOo.C1469OooO0O0;

public final class OooO0OO extends C1450OooO0Oo {
    private static final String TAG = "TypefaceCompatApi29Impl";

    public static Font R7N8DF4OVS(FontFamily fontFamily, int i) {
        FontStyle fontStyle = new FontStyle((i & 1) != 0 ? 700 : 400, (i & 2) != 0 ? 1 : 0);
        Font font = fontFamily.getFont(0);
        int SJowARcXwM = SJowARcXwM(fontStyle, font.getStyle());
        for (int i2 = 1; i2 < fontFamily.getSize(); i2++) {
            Font font2 = fontFamily.getFont(i2);
            int SJowARcXwM2 = SJowARcXwM(fontStyle, font2.getStyle());
            if (SJowARcXwM2 < SJowARcXwM) {
                font = font2;
                SJowARcXwM = SJowARcXwM2;
            }
        }
        return font;
    }

    public static int SJowARcXwM(FontStyle fontStyle, FontStyle fontStyle2) {
        return (Math.abs(fontStyle.getWeight() - fontStyle2.getWeight()) / 100) + (fontStyle.getSlant() == fontStyle2.getSlant() ? 0 : 2);
    }

    public static FontFamily cWbN6pumKk(C1469OooO0O0[] oooO0O0Arr, ContentResolver contentResolver) {
        ParcelFileDescriptor openFileDescriptor;
        FontFamily.Builder builder = null;
        for (C1469OooO0O0 oooO0O0 : oooO0O0Arr) {
            try {
                openFileDescriptor = contentResolver.openFileDescriptor(oooO0O0.eyd3OXAZgV(), CampaignEx.JSON_KEY_AD_R, (CancellationSignal) null);
                if (openFileDescriptor != null) {
                    Font build = new Font.Builder(openFileDescriptor).setWeight(oooO0O0.DxDJysLV5r()).setSlant(oooO0O0.BsUTWEAMAI() ? 1 : 0).setTtcIndex(oooO0O0.Wja3o2vx62()).build();
                    if (builder == null) {
                        builder = new FontFamily.Builder(build);
                    } else {
                        builder.addFont(build);
                    }
                } else if (openFileDescriptor == null) {
                }
                openFileDescriptor.close();
            } catch (IOException e) {
                Log.w(TAG, "Font load failed", e);
            } catch (Throwable th) {
                th.addSuppressed(th);
            }
        }
        if (builder == null) {
            return null;
        }
        return builder.build();
        throw th;
    }

    public final C1469OooO0O0 BsUTWEAMAI(C1469OooO0O0[] oooO0O0Arr, int i) {
        throw new RuntimeException("Do not use this function in API 29 or later.");
    }

    public final Typeface DxDJysLV5r(Context context, Resources resources, int i, String str, int i2) {
        try {
            Font build = new Font.Builder(resources, i).build();
            return new Typeface.CustomFallbackBuilder(new FontFamily.Builder(build).build()).setStyle(build.getStyle()).build();
        } catch (Exception e) {
            Log.w(TAG, "Font load failed", e);
            return null;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v1, resolved type: oOOO0O0O.o000OOoO.R7N8DF4OVS} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v2, resolved type: oOOO0O0O.o000OOoO.R7N8DF4OVS} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v4, resolved type: java.lang.Object[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v0, resolved type: oOOO0O0O.o000OOoO.cWbN6pumKk} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v10, resolved type: oOOO0O0O.o000OOoO.R7N8DF4OVS} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v11, resolved type: oOOO0O0O.o000OOoO.R7N8DF4OVS} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v12, resolved type: java.lang.Object[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v13, resolved type: oOOO0O0O.o000OOoO.R7N8DF4OVS} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v14, resolved type: oOOO0O0O.o000OOoO.R7N8DF4OVS} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v15, resolved type: oOOO0O0O.o000OOoO.R7N8DF4OVS} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v16, resolved type: oOOO0O0O.o000OOoO.cWbN6pumKk[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x004c A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x004d A[SYNTHETIC, Splitter:B:16:0x004d] */
    /* JADX WARNING: Removed duplicated region for block: B:4:0x000a A[Catch:{ Exception -> 0x0042 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.graphics.Typeface HISPj7KHQ7(android.content.Context r7, oOOO0O0O.o000OOoO.R7N8DF4OVS r8, android.content.res.Resources r9, int r10) {
        /*
            r6 = this;
            r7 = 0
            oOOO0O0O.o000OOoO.cWbN6pumKk[] r8 = r8.HISPj7KHQ7()     // Catch:{ Exception -> 0x0042 }
            int r0 = r8.length     // Catch:{ Exception -> 0x0042 }
            r1 = 0
            r2 = r7
        L_0x0008:
            if (r1 >= r0) goto L_0x004a
            r3 = r8[r1]     // Catch:{ Exception -> 0x0042 }
            android.graphics.fonts.Font$Builder r4 = new android.graphics.fonts.Font$Builder     // Catch:{ IOException -> 0x0047 }
            int r5 = r3.Wja3o2vx62()     // Catch:{ IOException -> 0x0047 }
            r4.<init>(r9, r5)     // Catch:{ IOException -> 0x0047 }
            int r5 = r3.BsUTWEAMAI()     // Catch:{ IOException -> 0x0047 }
            android.graphics.fonts.Font$Builder r4 = r4.setWeight(r5)     // Catch:{ IOException -> 0x0047 }
            boolean r5 = r3.R7N8DF4OVS()     // Catch:{ IOException -> 0x0047 }
            android.graphics.fonts.Font$Builder r4 = r4.setSlant(r5)     // Catch:{ IOException -> 0x0047 }
            int r5 = r3.eyd3OXAZgV()     // Catch:{ IOException -> 0x0047 }
            android.graphics.fonts.Font$Builder r4 = r4.setTtcIndex(r5)     // Catch:{ IOException -> 0x0047 }
            java.lang.String r3 = r3.DxDJysLV5r()     // Catch:{ IOException -> 0x0047 }
            android.graphics.fonts.Font$Builder r3 = r4.setFontVariationSettings(r3)     // Catch:{ IOException -> 0x0047 }
            android.graphics.fonts.Font r3 = r3.build()     // Catch:{ IOException -> 0x0047 }
            if (r2 != 0) goto L_0x0044
            android.graphics.fonts.FontFamily$Builder r4 = new android.graphics.fonts.FontFamily$Builder     // Catch:{ IOException -> 0x0047 }
            r4.<init>(r3)     // Catch:{ IOException -> 0x0047 }
            r2 = r4
            goto L_0x0047
        L_0x0042:
            r8 = move-exception
            goto L_0x0067
        L_0x0044:
            r2.addFont(r3)     // Catch:{ IOException -> 0x0047 }
        L_0x0047:
            int r1 = r1 + 1
            goto L_0x0008
        L_0x004a:
            if (r2 != 0) goto L_0x004d
            return r7
        L_0x004d:
            android.graphics.fonts.FontFamily r8 = r2.build()     // Catch:{ Exception -> 0x0042 }
            android.graphics.Typeface$CustomFallbackBuilder r9 = new android.graphics.Typeface$CustomFallbackBuilder     // Catch:{ Exception -> 0x0042 }
            r9.<init>(r8)     // Catch:{ Exception -> 0x0042 }
            android.graphics.fonts.Font r8 = R7N8DF4OVS(r8, r10)     // Catch:{ Exception -> 0x0042 }
            android.graphics.fonts.FontStyle r8 = r8.getStyle()     // Catch:{ Exception -> 0x0042 }
            android.graphics.Typeface$CustomFallbackBuilder r8 = r9.setStyle(r8)     // Catch:{ Exception -> 0x0042 }
            android.graphics.Typeface r7 = r8.build()     // Catch:{ Exception -> 0x0042 }
            return r7
        L_0x0067:
            java.lang.String r9 = "TypefaceCompatApi29Impl"
            java.lang.String r10 = "Font load failed"
            android.util.Log.w(r9, r10, r8)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o000Oo00.OooO0OO.HISPj7KHQ7(android.content.Context, oOOO0O0O.o000OOoO.R7N8DF4OVS, android.content.res.Resources, int):android.graphics.Typeface");
    }

    public final Typeface Wja3o2vx62(Context context, C1469OooO0O0[] oooO0O0Arr, int i) {
        try {
            FontFamily cWbN6pumKk = cWbN6pumKk(oooO0O0Arr, context.getContentResolver());
            if (cWbN6pumKk == null) {
                return null;
            }
            return new Typeface.CustomFallbackBuilder(cWbN6pumKk).setStyle(R7N8DF4OVS(cWbN6pumKk, i).getStyle()).build();
        } catch (Exception e) {
            Log.w(TAG, "Font load failed", e);
            return null;
        }
    }

    public final Typeface eyd3OXAZgV(Context context, List list, int i) {
        ContentResolver contentResolver = context.getContentResolver();
        try {
            FontFamily cWbN6pumKk = cWbN6pumKk((C1469OooO0O0[]) list.get(0), contentResolver);
            if (cWbN6pumKk == null) {
                return null;
            }
            Typeface.CustomFallbackBuilder customFallbackBuilder = new Typeface.CustomFallbackBuilder(cWbN6pumKk);
            for (int i2 = 1; i2 < list.size(); i2++) {
                FontFamily cWbN6pumKk2 = cWbN6pumKk((C1469OooO0O0[]) list.get(i2), contentResolver);
                if (cWbN6pumKk2 != null) {
                    customFallbackBuilder.addCustomFallback(cWbN6pumKk2);
                }
            }
            return customFallbackBuilder.setStyle(R7N8DF4OVS(cWbN6pumKk, i).getStyle()).build();
        } catch (Exception e) {
            Log.w(TAG, "Font load failed", e);
            return null;
        }
    }
}
