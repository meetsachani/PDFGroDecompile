package oOOO0O0O.oO000oo0;

import android.content.Context;
import com.facebook.appevents.UserDataStore;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.OyIbF7L6XB;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.utils.app_language.AppLanguageModel;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.collections.EmptyList;
import oOOO0O0O.oO0oO0.C8179OooO0oO;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oO0.OooOO0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;

public final class OooO00o implements SJowARcXwM {
    public static String DxDJysLV5r(Context context) {
        try {
            InputStream open = context.getAssets().open("app_language_data.json");
            C8255OooO0o0.OooOO0o(open, "open(...)");
            byte[] bArr = new byte[open.available()];
            open.read(bArr);
            open.close();
            Charset charset = StandardCharsets.UTF_8;
            C8255OooO0o0.OooOO0o(charset, "UTF_8");
            return new String(bArr, charset);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static void HISPj7KHQ7(Context context, ArrayList arrayList) {
        String[] stringArray = context.getResources().getStringArray(R.array.all_app_languages);
        C8255OooO0o0.OooOO0o(stringArray, "getStringArray(...)");
        for (String str : OooOO0.o0000o0o(C8179OooO0oO.o000000(stringArray), new OyIbF7L6XB(21))) {
            C8255OooO0o0.OooOO0(str);
            List o0000OO = oOOO0O0O.oO0oOo00.OooOO0.o0000OO(str, new String[]{"_"}, 0, 6);
            if (!arrayList.isEmpty()) {
                Iterator it2 = arrayList.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (C8255OooO0o0.OooO0o(((AppLanguageModel) it2.next()).getLanguageCode(), o0000OO.get(2))) {
                            break;
                        }
                    } else {
                        break;
                    }
                }
            }
            arrayList.add(new AppLanguageModel(0, (String) null, (String) o0000OO.get(0), (String) o0000OO.get(1), (String) o0000OO.get(2), (List) null, 35, (C8263OyIbF7L6XB) null));
        }
    }

    public static List eyd3OXAZgV(String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        C8255OooO0o0.OooOO0o(lowerCase, "toLowerCase(...)");
        int hashCode = lowerCase.hashCode();
        if (hashCode != 3152) {
            if (hashCode != 3201) {
                if (hashCode != 3276) {
                    if (hashCode != 3365) {
                        if (hashCode != 3431) {
                            if (hashCode != 3499) {
                                if (hashCode != 3576) {
                                    if (hashCode != 3742) {
                                        if (hashCode == 3879 && lowerCase.equals("za")) {
                                            return C8368OooOo0o.Oooo0o0("en");
                                        }
                                    } else if (lowerCase.equals("us")) {
                                        return OooOO0O.o00Ooo("es", "en", "ko");
                                    }
                                } else if (lowerCase.equals(UserDataStore.PHONE)) {
                                    return C8368OooOo0o.Oooo0o0("en");
                                }
                            } else if (lowerCase.equals("mx")) {
                                return OooOO0O.o00Ooo("es", "en");
                            }
                        } else if (lowerCase.equals("kr")) {
                            return C8368OooOo0o.Oooo0o0("ko");
                        }
                    } else if (lowerCase.equals("in")) {
                        return OooOO0O.o00Ooo("en", "hi", "gu", "mr");
                    }
                } else if (lowerCase.equals("fr")) {
                    return OooOO0O.o00Ooo("fr", "en", "ru", "es", "pt");
                }
            } else if (lowerCase.equals(DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_ERROR)) {
                return OooOO0O.o00Ooo(DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_ERROR, "en", "ru", "tr", "es");
            }
        } else if (lowerCase.equals(TtmlNode.TAG_BR)) {
            return C8368OooOo0o.Oooo0o0("pt");
        }
        return EmptyList.INSTANCE;
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(2:8|9) */
    /* JADX WARNING: Can't wrap try/catch for region: R(3:21|22|26) */
    /* JADX WARNING: Code restructure failed: missing block: B:22:?, code lost:
        r6 = new java.util.ArrayList();
        HISPj7KHQ7(r5, r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:?, code lost:
        return new java.util.ArrayList();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:?, code lost:
        return r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:?, code lost:
        r0 = kotlin.collections.EmptyList.INSTANCE;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:21:0x0096 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:8:0x002b */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.ArrayList Wja3o2vx62(android.content.Context r5, java.lang.String r6) {
        /*
            r4 = this;
            java.lang.String r0 = DxDJysLV5r(r5)     // Catch:{ Exception -> 0x0096 }
            boolean r1 = oOOO0O0O.o0O000oo.C3595DxDJysLV5r.OooOOO0(r0)     // Catch:{ Exception -> 0x0096 }
            if (r1 == 0) goto L_0x008d
            boolean r1 = oOOO0O0O.o0O000oo.C3595DxDJysLV5r.OooOOO0(r0)     // Catch:{ Exception -> 0x002b }
            if (r1 == 0) goto L_0x0028
            com.google.gson.Gson r1 = new com.google.gson.Gson     // Catch:{ Exception -> 0x002b }
            r1.<init>()     // Catch:{ Exception -> 0x002b }
            com.pdf.read.view.pdfreader.pdfviewer.editor.utils.app_language.AppLanguageRepositoryImpl$getCountryWiseLanguages$$inlined$convertToList$1 r2 = new com.pdf.read.view.pdfreader.pdfviewer.editor.utils.app_language.AppLanguageRepositoryImpl$getCountryWiseLanguages$$inlined$convertToList$1     // Catch:{ Exception -> 0x002b }
            r2.<init>()     // Catch:{ Exception -> 0x002b }
            java.lang.reflect.Type r2 = r2.getType()     // Catch:{ Exception -> 0x002b }
            java.lang.Object r0 = r1.fromJson((java.lang.String) r0, (java.lang.reflect.Type) r2)     // Catch:{ Exception -> 0x002b }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r0)     // Catch:{ Exception -> 0x002b }
            java.util.List r0 = (java.util.List) r0     // Catch:{ Exception -> 0x002b }
            goto L_0x002d
        L_0x0028:
            kotlin.collections.EmptyList r0 = kotlin.collections.EmptyList.INSTANCE     // Catch:{ Exception -> 0x002b }
            goto L_0x002d
        L_0x002b:
            kotlin.collections.EmptyList r0 = kotlin.collections.EmptyList.INSTANCE     // Catch:{ Exception -> 0x0096 }
        L_0x002d:
            boolean r1 = oOOO0O0O.o0O000oo.C3595DxDJysLV5r.OooOOO0(r6)     // Catch:{ Exception -> 0x0096 }
            if (r1 == 0) goto L_0x0073
            java.util.Locale r1 = java.util.Locale.ROOT     // Catch:{ Exception -> 0x0096 }
            java.lang.String r1 = r6.toLowerCase(r1)     // Catch:{ Exception -> 0x0096 }
            java.lang.String r2 = "toLowerCase(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r2)     // Catch:{ Exception -> 0x0096 }
            java.util.List r1 = eyd3OXAZgV(r1)     // Catch:{ Exception -> 0x0096 }
            r2 = r1
            java.util.Collection r2 = (java.util.Collection) r2     // Catch:{ Exception -> 0x0096 }
            boolean r2 = r2.isEmpty()     // Catch:{ Exception -> 0x0096 }
            r2 = r2 ^ 1
            if (r2 == 0) goto L_0x0060
            java.lang.Iterable r0 = (java.lang.Iterable) r0     // Catch:{ Exception -> 0x0096 }
            oOOO0O0O.o0OoO0oO.eyd3OXAZgV r6 = new oOOO0O0O.o0OoO0oO.eyd3OXAZgV     // Catch:{ Exception -> 0x0096 }
            r2 = 1
            r6.<init>(r1, r2)     // Catch:{ Exception -> 0x0096 }
            oOOO0O0O.oO000oo0.OyIbF7L6XB r1 = new oOOO0O0O.oO000oo0.OyIbF7L6XB     // Catch:{ Exception -> 0x0096 }
            r2 = 0
            r1.<init>(r6, r2)     // Catch:{ Exception -> 0x0096 }
            java.util.List r6 = oOOO0O0O.oO0oO0.OooOO0.o0000o0o(r0, r1)     // Catch:{ Exception -> 0x0096 }
            goto L_0x0080
        L_0x0060:
            java.lang.Iterable r0 = (java.lang.Iterable) r0     // Catch:{ Exception -> 0x0096 }
            oOOO0O0O.oO000oo0.DxDJysLV5r r1 = new oOOO0O0O.oO000oo0.DxDJysLV5r     // Catch:{ Exception -> 0x0096 }
            r2 = 1
            r1.<init>(r6, r2)     // Catch:{ Exception -> 0x0096 }
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.HISPj7KHQ7 r2 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.HISPj7KHQ7     // Catch:{ Exception -> 0x0096 }
            r3 = 1
            r2.<init>(r3, r1, r6)     // Catch:{ Exception -> 0x0096 }
            java.util.List r6 = oOOO0O0O.oO0oO0.OooOO0.o0000o0o(r0, r2)     // Catch:{ Exception -> 0x0096 }
            goto L_0x0080
        L_0x0073:
            java.lang.Iterable r0 = (java.lang.Iterable) r0     // Catch:{ Exception -> 0x0096 }
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.OyIbF7L6XB r6 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.OyIbF7L6XB     // Catch:{ Exception -> 0x0096 }
            r1 = 22
            r6.<init>(r1)     // Catch:{ Exception -> 0x0096 }
            java.util.List r6 = oOOO0O0O.oO0oO0.OooOO0.o0000o0o(r0, r6)     // Catch:{ Exception -> 0x0096 }
        L_0x0080:
            java.util.Collection r6 = (java.util.Collection) r6     // Catch:{ Exception -> 0x0096 }
            java.lang.String r0 = "<this>"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r6, r0)     // Catch:{ Exception -> 0x0096 }
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch:{ Exception -> 0x0096 }
            r0.<init>(r6)     // Catch:{ Exception -> 0x0096 }
            return r0
        L_0x008d:
            java.util.ArrayList r6 = new java.util.ArrayList     // Catch:{ Exception -> 0x0096 }
            r6.<init>()     // Catch:{ Exception -> 0x0096 }
            HISPj7KHQ7(r5, r6)     // Catch:{ Exception -> 0x0096 }
            return r6
        L_0x0096:
            java.util.ArrayList r6 = new java.util.ArrayList     // Catch:{ Exception -> 0x009f }
            r6.<init>()     // Catch:{ Exception -> 0x009f }
            HISPj7KHQ7(r5, r6)     // Catch:{ Exception -> 0x009f }
            goto L_0x00a4
        L_0x009f:
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
        L_0x00a4:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO000oo0.OooO00o.Wja3o2vx62(android.content.Context, java.lang.String):java.util.ArrayList");
    }
}
