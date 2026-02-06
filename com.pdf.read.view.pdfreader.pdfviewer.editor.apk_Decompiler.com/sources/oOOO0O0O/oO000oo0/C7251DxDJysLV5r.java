package oOOO0O0O.oO000oo0;

import com.pdf.read.view.pdfreader.pdfviewer.editor.utils.app_language.AppLanguageModel;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.oO000oo0.DxDJysLV5r  reason: case insensitive filesystem */
public final class C7251DxDJysLV5r implements Comparator {
    public final /* synthetic */ String o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C7251DxDJysLV5r(String str, int i) {
        this.o0000OO0 = i;
        this.o0000OO = str;
    }

    public final int compare(Object obj, Object obj2) {
        String str;
        switch (this.o0000OO0) {
            case 0:
                String languageCode = ((AppLanguageModel) obj2).getLanguageCode();
                String str2 = null;
                if (languageCode != null) {
                    str = languageCode.toLowerCase(Locale.ROOT);
                    C8255OooO0o0.OooOO0o(str, "toLowerCase(...)");
                } else {
                    str = null;
                }
                Locale locale = Locale.ROOT;
                String str3 = this.o0000OO;
                String lowerCase = str3.toLowerCase(locale);
                C8255OooO0o0.OooOO0o(lowerCase, "toLowerCase(...)");
                Boolean valueOf = Boolean.valueOf(C8255OooO0o0.OooO0o(str, lowerCase));
                String languageCode2 = ((AppLanguageModel) obj).getLanguageCode();
                if (languageCode2 != null) {
                    str2 = languageCode2.toLowerCase(locale);
                    C8255OooO0o0.OooOO0o(str2, "toLowerCase(...)");
                }
                String lowerCase2 = str3.toLowerCase(locale);
                C8255OooO0o0.OooOO0o(lowerCase2, "toLowerCase(...)");
                return eyd3OXAZgV.OooO0o0(valueOf, Boolean.valueOf(C8255OooO0o0.OooO0o(str2, lowerCase2)));
            default:
                List<String> supportedCountry = ((AppLanguageModel) obj2).getSupportedCountry();
                Locale locale2 = Locale.ROOT;
                String str4 = this.o0000OO;
                String lowerCase3 = str4.toLowerCase(locale2);
                C8255OooO0o0.OooOO0o(lowerCase3, "toLowerCase(...)");
                Boolean valueOf2 = Boolean.valueOf(supportedCountry.contains(lowerCase3));
                List<String> supportedCountry2 = ((AppLanguageModel) obj).getSupportedCountry();
                String lowerCase4 = str4.toLowerCase(locale2);
                C8255OooO0o0.OooOO0o(lowerCase4, "toLowerCase(...)");
                return eyd3OXAZgV.OooO0o0(valueOf2, Boolean.valueOf(supportedCountry2.contains(lowerCase4)));
        }
    }
}
