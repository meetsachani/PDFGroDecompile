package oOOO0O0O.oO0OooOO;

import android.util.Log;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: oOOO0O0O.oO0OooOO.OyIbF7L6XB  reason: case insensitive filesystem */
public class C8026OyIbF7L6XB {
    public static final String BsUTWEAMAI = "Div";
    public static final String DxDJysLV5r = "Sect";
    public static final String HISPj7KHQ7 = "Document";
    public static final String OooO = "H4";
    public static final String OooO00o = "Index";
    public static final String OooO0O0 = "NonStruct";
    public static final String OooO0OO = "Private";
    public static final String OooO0Oo = "P";
    public static final String OooO0o = "H1";
    public static final String OooO0o0 = "H";
    public static final String OooO0oO = "H2";
    public static final String OooO0oo = "H3";
    public static final String OooOO0 = "H5";
    public static final String OooOO0O = "H6";
    public static final String OooOO0o = "L";
    public static final String OooOOO = "Lbl";
    public static final String OooOOO0 = "LI";
    public static final String OooOOOO = "LBody";
    public static final String OooOOOo = "Table";
    public static final String OooOOo = "TH";
    public static final String OooOOo0 = "TR";
    public static final String OooOOoo = "TD";
    public static final String OooOo = "Quote";
    public static final String OooOo0 = "TBody";
    public static final String OooOo00 = "THead";
    public static final String OooOo0O = "TFoot";
    public static final String OooOo0o = "Span";
    public static final String OooOoO = "Reference";
    public static final String OooOoO0 = "Note";
    public static final String OooOoOO = "BibEntry";
    public static final String OooOoo = "Link";
    public static final String OooOoo0 = "Code";
    public static final String OooOooO = "Annot";
    public static final String OooOooo = "Ruby";
    public static final String Oooo0 = "Warichu";
    public static final String Oooo000 = "RB";
    public static final String Oooo00O = "RT";
    public static final String Oooo00o = "RP";
    public static final String Oooo0O0 = "WT";
    public static final String Oooo0OO = "WP";
    public static final String Oooo0o = "Formula";
    public static final String Oooo0o0 = "Figure";
    public static final String Oooo0oO = "Form";
    public static List<String> Oooo0oo = new ArrayList();
    public static final String OyIbF7L6XB = "TOCI";
    public static final String R7N8DF4OVS = "BlockQuote";
    public static final String SJowARcXwM = "TOC";
    public static final String Wja3o2vx62 = "Part";
    public static final String cWbN6pumKk = "Caption";
    public static final String eyd3OXAZgV = "Art";

    static {
        for (Field field : C8026OyIbF7L6XB.class.getFields()) {
            if (Modifier.isFinal(field.getModifiers())) {
                try {
                    Oooo0oo.add(field.get((Object) null).toString());
                } catch (IllegalArgumentException e) {
                    Log.e("PdfBox-Android", e.getMessage(), e);
                } catch (IllegalAccessException e2) {
                    Log.e("PdfBox-Android", e2.getMessage(), e2);
                }
            }
        }
        Collections.sort(Oooo0oo);
    }

    private C8026OyIbF7L6XB() {
    }
}
