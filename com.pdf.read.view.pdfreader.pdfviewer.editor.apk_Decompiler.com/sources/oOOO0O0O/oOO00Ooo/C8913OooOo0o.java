package oOOO0O0O.oOO00OOO;

import com.artifex.sonui.editor.R;
import com.facebook.appevents.UserDataStore;
import com.google.android.gms.ads.RequestConfiguration;
import com.inmobi.commons.core.configs.AdConfig;
import com.ironsource.dc;
import com.itextpdf.text.xml.xmp.DublinCoreSchema;
import com.mbridge.msdk.foundation.controller.a;
import java.io.IOException;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;
import oOOO0O0O.oO0OooOO.C8026OyIbF7L6XB;
import oOOO0O0O.oO0oooOo.C8812OooO;
import oOOO0O0O.oO0oooOo.C8817OooO0o;
import oOOO0O0O.oO0oooOo.C8825OooOOO0;
import oOOO0O0O.oO0oooOo.C8827OooOOOo;
import oOOO0O0O.oO0oooOo.C8829OooOOo0;
import oOOO0O0O.oO0oooOo.C8830OooOOoo;
import oOOO0O0O.oO0oooOo.C8834OooOo0O;
import oOOO0O0O.oO0oooOo.C8862OoooOoO;
import oOOO0O0O.oO0oooOo.C8863OoooOoo;
import oOOO0O0O.oO0oooOo.C8875SJowARcXwM;
import oOOO0O0O.oO0oooOo.C8877cWbN6pumKk;
import oOOO0O0O.oOO000oo.DxDJysLV5r;
import oOOO0O0O.oOO00OO0.eyd3OXAZgV;
import oOOO0O0O.oOOO00oO.OooO00o;
import oOOO0O0O.oOOO00oo.C9200eyd3OXAZgV;

/* renamed from: oOOO0O0O.oOO00OOO.OooOo0o  reason: case insensitive filesystem */
public class C8913OooOo0o extends C8817OooO0o {
    private static final Boolean FALSE = new Boolean(false);
    private static final Boolean TRUE = new Boolean(true);
    public static final Hashtable o0000OO0;
    private Vector added = new Vector();
    private OooOo converter;
    private int hashCodeValue;
    private boolean isHashCodeCalculated;
    private Vector ordering = new Vector();
    private C8827OooOOOo seq;
    private Vector values = new Vector();

    static {
        C8812OooO oooO = new C8812OooO("2.5.4.6");
        C8812OooO oooO2 = new C8812OooO("2.5.4.10");
        C8812OooO oooO3 = new C8812OooO("2.5.4.11");
        C8812OooO oooO4 = new C8812OooO("2.5.4.12");
        C8812OooO oooO5 = new C8812OooO("2.5.4.3");
        C8812OooO oooO6 = new C8812OooO("2.5.4.5");
        C8812OooO oooO7 = new C8812OooO("2.5.4.9");
        C8812OooO oooO8 = new C8812OooO("2.5.4.7");
        C8812OooO oooO9 = new C8812OooO("2.5.4.8");
        C8812OooO oooO10 = new C8812OooO("2.5.4.4");
        C8812OooO oooO11 = new C8812OooO("2.5.4.42");
        C8812OooO oooO12 = new C8812OooO("2.5.4.43");
        C8812OooO oooO13 = new C8812OooO("2.5.4.44");
        C8812OooO oooO14 = new C8812OooO("2.5.4.45");
        C8812OooO oooO15 = new C8812OooO("2.5.4.15");
        C8812OooO oooO16 = new C8812OooO("2.5.4.17");
        C8812OooO oooO17 = new C8812OooO("2.5.4.46");
        C8812OooO oooO18 = new C8812OooO("2.5.4.65");
        C8812OooO oooO19 = new C8812OooO("1.3.6.1.5.5.7.9.1");
        C8812OooO oooO20 = new C8812OooO("1.3.6.1.5.5.7.9.2");
        C8812OooO oooO21 = new C8812OooO("1.3.6.1.5.5.7.9.3");
        C8812OooO oooO22 = new C8812OooO("1.3.6.1.5.5.7.9.4");
        C8812OooO oooO23 = new C8812OooO("1.3.6.1.5.5.7.9.5");
        C8812OooO oooO24 = new C8812OooO("1.3.36.8.3.14");
        C8812OooO oooO25 = new C8812OooO("2.5.4.16");
        new C8812OooO("2.5.4.54");
        C8812OooO oooO26 = C8914OooOoO0.HISPj7KHQ7;
        C8812OooO oooO27 = C8914OooOoO0.Wja3o2vx62;
        C8812OooO oooO28 = DxDJysLV5r.OoooOO0;
        C8812OooO oooO29 = oooO26;
        C8812OooO oooO30 = oooO14;
        C8812OooO oooO31 = DxDJysLV5r.o000oOoO;
        C8812OooO oooO32 = DxDJysLV5r.OoooOOO;
        C8812OooO oooO33 = new C8812OooO("0.9.2342.19200300.100.1.25");
        C8812OooO oooO34 = oooO13;
        C8812OooO oooO35 = new C8812OooO("0.9.2342.19200300.100.1.1");
        Hashtable hashtable = new Hashtable();
        o0000OO0 = hashtable;
        C8812OooO oooO36 = oooO12;
        Hashtable hashtable2 = new Hashtable();
        Hashtable hashtable3 = new Hashtable();
        Hashtable hashtable4 = new Hashtable();
        C8812OooO oooO37 = oooO11;
        hashtable.put(oooO, "C");
        hashtable.put(oooO2, "O");
        hashtable.put(oooO4, RequestConfiguration.MAX_AD_CONTENT_RATING_T);
        hashtable.put(oooO3, "OU");
        C8812OooO oooO38 = oooO4;
        hashtable.put(oooO5, "CN");
        hashtable.put(oooO8, C8026OyIbF7L6XB.OooOO0o);
        Object obj = C8026OyIbF7L6XB.OooOO0o;
        hashtable.put(oooO9, "ST");
        hashtable.put(oooO6, "SERIALNUMBER");
        hashtable.put(oooO28, "E");
        hashtable.put(oooO33, "DC");
        hashtable.put(oooO35, "UID");
        C8812OooO oooO39 = oooO6;
        hashtable.put(oooO7, "STREET");
        C8812OooO oooO40 = oooO35;
        hashtable.put(oooO10, "SURNAME");
        C8812OooO oooO41 = oooO10;
        hashtable.put(oooO37, "GIVENNAME");
        hashtable.put(oooO36, "INITIALS");
        hashtable.put(oooO34, "GENERATION");
        hashtable.put(oooO32, "unstructuredAddress");
        hashtable.put(oooO31, "unstructuredName");
        hashtable.put(oooO30, "UniqueIdentifier");
        hashtable.put(oooO17, "DN");
        hashtable.put(oooO18, "Pseudonym");
        hashtable.put(oooO25, "PostalAddress");
        hashtable.put(oooO24, "NameAtBirth");
        hashtable.put(oooO22, "CountryOfCitizenship");
        hashtable.put(oooO23, "CountryOfResidence");
        hashtable.put(oooO21, "Gender");
        hashtable.put(oooO20, "PlaceOfBirth");
        hashtable.put(oooO19, "DateOfBirth");
        hashtable.put(oooO16, "PostalCode");
        hashtable.put(oooO15, "BusinessCategory");
        hashtable.put(oooO29, "TelephoneNumber");
        hashtable.put(oooO27, "Name");
        Hashtable hashtable5 = hashtable2;
        hashtable5.put(oooO, "C");
        C8812OooO oooO42 = oooO2;
        hashtable5.put(oooO42, "O");
        hashtable5.put(oooO3, "OU");
        Object obj2 = "CN";
        hashtable5.put(oooO5, obj2);
        C8812OooO oooO43 = oooO5;
        hashtable5.put(oooO8, obj);
        Object obj3 = "ST";
        hashtable5.put(oooO9, obj3);
        hashtable5.put(oooO7, "STREET");
        hashtable5.put(oooO33, "DC");
        C8812OooO oooO44 = oooO40;
        hashtable5.put(oooO44, "UID");
        Hashtable hashtable6 = hashtable3;
        hashtable6.put(oooO, "C");
        hashtable6.put(oooO42, "O");
        hashtable6.put(oooO3, "OU");
        C8812OooO oooO45 = oooO43;
        hashtable6.put(oooO45, obj2);
        hashtable6.put(oooO8, obj);
        hashtable6.put(oooO9, obj3);
        hashtable6.put(oooO7, "STREET");
        Hashtable hashtable7 = hashtable4;
        hashtable7.put(a.q, oooO);
        hashtable7.put("o", oooO42);
        hashtable7.put("t", oooO38);
        hashtable7.put("ou", oooO3);
        hashtable7.put("cn", oooO45);
        hashtable7.put("l", oooO8);
        hashtable7.put(UserDataStore.STATE, oooO9);
        C8812OooO oooO46 = oooO39;
        hashtable7.put("sn", oooO46);
        hashtable7.put("serialnumber", oooO46);
        hashtable7.put("street", oooO7);
        C8812OooO oooO47 = oooO28;
        hashtable7.put("emailaddress", oooO47);
        hashtable7.put(DublinCoreSchema.DEFAULT_XPATH_ID, oooO33);
        hashtable7.put("e", oooO47);
        hashtable7.put("uid", oooO44);
        hashtable7.put("surname", oooO41);
        hashtable7.put("givenname", oooO37);
        hashtable7.put("initials", oooO36);
        hashtable7.put("generation", oooO34);
        hashtable7.put("unstructuredaddress", oooO32);
        hashtable7.put("unstructuredname", oooO31);
        hashtable7.put("uniqueidentifier", oooO30);
        hashtable7.put("dn", oooO17);
        hashtable7.put("pseudonym", oooO18);
        hashtable7.put("postaladdress", oooO25);
        hashtable7.put("nameofbirth", oooO24);
        hashtable7.put("countryofcitizenship", oooO22);
        hashtable7.put("countryofresidence", oooO23);
        hashtable7.put("gender", oooO21);
        hashtable7.put("placeofbirth", oooO20);
        hashtable7.put("dateofbirth", oooO19);
        hashtable7.put("postalcode", oooO16);
        hashtable7.put("businesscategory", oooO15);
        hashtable7.put("telephonenumber", oooO29);
        hashtable7.put("name", oooO27);
    }

    public C8913OooOo0o(C8827OooOOOo oooOOOo) {
        Vector vector;
        this.seq = oooOOOo;
        Enumeration OooOOOo = oooOOOo.OooOOOo();
        while (OooOOOo.hasMoreElements()) {
            C8829OooOOo0 OooOO0o = C8829OooOOo0.OooOO0o(((C8877cWbN6pumKk) OooOOOo.nextElement()).BsUTWEAMAI());
            int i = 0;
            while (true) {
                C8877cWbN6pumKk[] cwbn6pumkkArr = OooOO0o.o0000OO0;
                if (i < cwbn6pumkkArr.length) {
                    C8827OooOOOo OooOOO0 = C8827OooOOOo.OooOOO0(cwbn6pumkkArr[i].BsUTWEAMAI());
                    if (OooOOO0.size() == 2) {
                        this.ordering.addElement(C8812OooO.OooOOOO(OooOOO0.OooOOOO(0)));
                        C8877cWbN6pumKk OooOOOO = OooOOO0.OooOOOO(1);
                        if (!(OooOOOO instanceof C8830OooOOoo) || (OooOOOO instanceof C8834OooOo0O)) {
                            try {
                                Vector vector2 = this.values;
                                StringBuilder sb = new StringBuilder();
                                sb.append("#");
                                byte[] SJowARcXwM = OooOOOO.BsUTWEAMAI().SJowARcXwM();
                                int i2 = C9200eyd3OXAZgV.HISPj7KHQ7;
                                byte[] DxDJysLV5r = C9200eyd3OXAZgV.DxDJysLV5r(0, SJowARcXwM.length, SJowARcXwM);
                                int length = DxDJysLV5r.length;
                                char[] cArr = new char[length];
                                for (int i3 = 0; i3 != length; i3++) {
                                    cArr[i3] = (char) (DxDJysLV5r[i3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
                                }
                                sb.append(new String(cArr));
                                vector2.addElement(sb.toString());
                            } catch (IOException unused) {
                                throw new IllegalArgumentException("cannot encode value");
                            }
                        } else {
                            String R7N8DF4OVS = ((C8830OooOOoo) OooOOOO).R7N8DF4OVS();
                            if (R7N8DF4OVS.length() <= 0 || R7N8DF4OVS.charAt(0) != '#') {
                                vector = this.values;
                            } else {
                                vector = this.values;
                                R7N8DF4OVS = "\\".concat(R7N8DF4OVS);
                            }
                            vector.addElement(R7N8DF4OVS);
                        }
                        this.added.addElement(i != 0 ? TRUE : FALSE);
                        i++;
                    } else {
                        throw new IllegalArgumentException("badly sized pair");
                    }
                }
            }
        }
    }

    public static void OooO00o(StringBuffer stringBuffer, Hashtable hashtable, C8812OooO oooO, String str) {
        int i;
        String str2 = (String) hashtable.get(oooO);
        if (str2 == null) {
            str2 = oooO.OooOOO();
        }
        stringBuffer.append(str2);
        stringBuffer.append(dc.T);
        int length = stringBuffer.length();
        stringBuffer.append(str);
        int length2 = stringBuffer.length();
        if (str.length() >= 2 && str.charAt(0) == '\\' && str.charAt(1) == '#') {
            length += 2;
        }
        while (i < length2 && stringBuffer.charAt(i) == ' ') {
            stringBuffer.insert(i, "\\");
            length = i + 2;
            length2++;
        }
        while (true) {
            length2--;
            if (length2 > i && stringBuffer.charAt(length2) == ' ') {
                stringBuffer.insert(length2, '\\');
            }
        }
        while (i <= length2) {
            char charAt = stringBuffer.charAt(i);
            if (!(charAt == '\"' || charAt == '\\' || charAt == '+' || charAt == ',')) {
                switch (charAt) {
                    case R.styleable.AppCompatTheme_dialogCornerRadius:
                    case '<':
                    case R.styleable.AppCompatTheme_dialogTheme:
                    case '>':
                        break;
                    default:
                        i++;
                        continue;
                }
            }
            stringBuffer.insert(i, "\\");
            i += 2;
            length2++;
        }
    }

    public static String OooO0O0(String str) {
        String DxDJysLV5r = OooO00o.DxDJysLV5r(str.trim());
        if (DxDJysLV5r.length() <= 0 || DxDJysLV5r.charAt(0) != '#') {
            return DxDJysLV5r;
        }
        try {
            C8825OooOOO0 OooO0oo = C8825OooOOO0.OooO0oo(C9200eyd3OXAZgV.Wja3o2vx62(DxDJysLV5r.length() - 1, DxDJysLV5r));
            return OooO0oo instanceof C8830OooOOoo ? OooO00o.DxDJysLV5r(((C8830OooOOoo) OooO0oo).R7N8DF4OVS().trim()) : DxDJysLV5r;
        } catch (IOException e) {
            throw new IllegalStateException("unknown encoding in name: " + e);
        }
    }

    public static String OooO0OO(String str) {
        StringBuffer stringBuffer = new StringBuffer();
        if (str.length() != 0) {
            char charAt = str.charAt(0);
            stringBuffer.append(charAt);
            int i = 1;
            while (i < str.length()) {
                char charAt2 = str.charAt(i);
                if (charAt != ' ' || charAt2 != ' ') {
                    stringBuffer.append(charAt2);
                }
                i++;
                charAt = charAt2;
            }
        }
        return stringBuffer.toString();
    }

    public final C8825OooOOO0 BsUTWEAMAI() {
        if (this.seq == null) {
            C8875SJowARcXwM sJowARcXwM = new C8875SJowARcXwM();
            C8875SJowARcXwM sJowARcXwM2 = new C8875SJowARcXwM();
            if (this.ordering.size() == 0) {
                sJowARcXwM.HISPj7KHQ7(new C8863OoooOoo(sJowARcXwM2));
                this.seq = new C8862OoooOoO(sJowARcXwM);
            } else {
                new C8875SJowARcXwM(2).HISPj7KHQ7((C8812OooO) this.ordering.elementAt(0));
                String str = (String) this.values.elementAt(0);
                throw null;
            }
        }
        return this.seq;
    }

    public final boolean equals(Object obj) {
        C8913OooOo0o oooOo0o;
        int i;
        int i2;
        int i3;
        C8913OooOo0o oooOo0o2;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C8913OooOo0o) && !(obj instanceof C8827OooOOOo)) {
            return false;
        }
        if (BsUTWEAMAI().OooO0oO(((C8877cWbN6pumKk) obj).BsUTWEAMAI())) {
            return true;
        }
        try {
            if (obj instanceof C8913OooOo0o) {
                oooOo0o = (C8913OooOo0o) obj;
            } else {
                if (obj instanceof eyd3OXAZgV) {
                    oooOo0o2 = new C8913OooOo0o(C8827OooOOOo.OooOOO0(((eyd3OXAZgV) obj).BsUTWEAMAI()));
                } else if (obj != null) {
                    oooOo0o2 = new C8913OooOo0o(C8827OooOOOo.OooOOO0(obj));
                } else {
                    oooOo0o = null;
                }
                oooOo0o = oooOo0o2;
            }
            int size = this.ordering.size();
            if (size != oooOo0o.ordering.size()) {
                return false;
            }
            boolean[] zArr = new boolean[size];
            if (this.ordering.elementAt(0).equals(oooOo0o.ordering.elementAt(0))) {
                i = 1;
                i2 = size;
                i3 = 0;
            } else {
                i3 = size - 1;
                i2 = -1;
                i = -1;
            }
            while (i3 != i2) {
                C8812OooO oooO = (C8812OooO) this.ordering.elementAt(i3);
                String str = (String) this.values.elementAt(i3);
                for (int i4 = 0; i4 < size; i4++) {
                    if (!zArr[i4] && oooO.OooO0oO((C8812OooO) oooOo0o.ordering.elementAt(i4))) {
                        String OooO0O0 = OooO0O0(str);
                        String OooO0O02 = OooO0O0((String) oooOo0o.values.elementAt(i4));
                        if (OooO0O0.equals(OooO0O02) || OooO0OO(OooO0O0).equals(OooO0OO(OooO0O02))) {
                            zArr[i4] = true;
                            i3 += i;
                        }
                    }
                }
                return false;
            }
            return true;
        } catch (IllegalArgumentException unused) {
            return false;
        }
    }

    public final int hashCode() {
        if (this.isHashCodeCalculated) {
            return this.hashCodeValue;
        }
        this.isHashCodeCalculated = true;
        for (int i = 0; i != this.ordering.size(); i++) {
            String OooO0OO = OooO0OO(OooO0O0((String) this.values.elementAt(i)));
            int hashCode = this.hashCodeValue ^ this.ordering.elementAt(i).hashCode();
            this.hashCodeValue = hashCode;
            this.hashCodeValue = OooO0OO.hashCode() ^ hashCode;
        }
        return this.hashCodeValue;
    }

    public final String toString() {
        Hashtable hashtable = o0000OO0;
        StringBuffer stringBuffer = new StringBuffer();
        Vector vector = new Vector();
        StringBuffer stringBuffer2 = null;
        for (int i = 0; i < this.ordering.size(); i++) {
            if (((Boolean) this.added.elementAt(i)).booleanValue()) {
                stringBuffer2.append('+');
                OooO00o(stringBuffer2, hashtable, (C8812OooO) this.ordering.elementAt(i), (String) this.values.elementAt(i));
            } else {
                stringBuffer2 = new StringBuffer();
                OooO00o(stringBuffer2, hashtable, (C8812OooO) this.ordering.elementAt(i), (String) this.values.elementAt(i));
                vector.addElement(stringBuffer2);
            }
        }
        boolean z = true;
        for (int i2 = 0; i2 < vector.size(); i2++) {
            if (z) {
                z = false;
            } else {
                stringBuffer.append(',');
            }
            stringBuffer.append(vector.elementAt(i2).toString());
        }
        return stringBuffer.toString();
    }
}
