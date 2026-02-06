package oOOO0O0O.OooOoo;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import java.io.IOException;
import oOOO0O0O.OooOo0O.C0458eyd3OXAZgV;
import oOOO0O0O.OooOooO.C0493OooO0o0;
import oOOO0O0O.OooOooO.C0500cWbN6pumKk;
import org.xmlpull.v1.XmlPullParserException;

public final class OooO00o extends MenuInflater {
    public static final Class[] BsUTWEAMAI;
    public static final Class[] DxDJysLV5r;
    private static final String XML_GROUP = "group";
    private static final String XML_ITEM = "item";
    private static final String XML_MENU = "menu";
    public final Object[] HISPj7KHQ7;
    public final Object[] Wja3o2vx62;
    public final Context eyd3OXAZgV;
    private Object mRealOwner;

    static {
        Class[] clsArr = {Context.class};
        BsUTWEAMAI = clsArr;
        DxDJysLV5r = clsArr;
    }

    public OooO00o(Context context) {
        super(context);
        this.eyd3OXAZgV = context;
        Object[] objArr = {context};
        this.Wja3o2vx62 = objArr;
        this.HISPj7KHQ7 = objArr;
    }

    public static Object HISPj7KHQ7(Object obj) {
        return (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) ? HISPj7KHQ7(((ContextWrapper) obj).getBaseContext()) : obj;
    }

    public final Object Wja3o2vx62() {
        if (this.mRealOwner == null) {
            this.mRealOwner = HISPj7KHQ7(this.eyd3OXAZgV);
        }
        return this.mRealOwner;
    }

    public final void eyd3OXAZgV(XmlResourceParser xmlResourceParser, AttributeSet attributeSet, Menu menu) {
        OyIbF7L6XB oyIbF7L6XB = new OyIbF7L6XB(this, menu);
        int eventType = xmlResourceParser.getEventType();
        while (true) {
            if (eventType != 2) {
                eventType = xmlResourceParser.next();
                if (eventType == 1) {
                    break;
                }
            } else {
                String name = xmlResourceParser.getName();
                if (name.equals(XML_MENU)) {
                    eventType = xmlResourceParser.next();
                } else {
                    throw new RuntimeException("Expecting menu, got ".concat(name));
                }
            }
        }
        String str = null;
        boolean z = false;
        boolean z2 = false;
        while (!z) {
            if (eventType != 1) {
                if (eventType != 2) {
                    if (eventType == 3) {
                        String name2 = xmlResourceParser.getName();
                        if (z2 && name2.equals(str)) {
                            str = null;
                            z2 = false;
                        } else if (name2.equals("group")) {
                            oyIbF7L6XB.cWbN6pumKk();
                        } else if (name2.equals(XML_ITEM)) {
                            if (!oyIbF7L6XB.eyd3OXAZgV()) {
                                C0458eyd3OXAZgV eyd3oxazgv = oyIbF7L6XB.HISPj7KHQ7;
                                if (eyd3oxazgv == null || !((C0493OooO0o0) eyd3oxazgv).HISPj7KHQ7.hasSubMenu()) {
                                    oyIbF7L6XB.HISPj7KHQ7();
                                } else {
                                    oyIbF7L6XB.Wja3o2vx62();
                                }
                            }
                        } else if (name2.equals(XML_MENU)) {
                            z = true;
                        }
                    }
                } else if (!z2) {
                    String name3 = xmlResourceParser.getName();
                    if (name3.equals("group")) {
                        oyIbF7L6XB.BsUTWEAMAI(attributeSet);
                    } else if (name3.equals(XML_ITEM)) {
                        oyIbF7L6XB.R7N8DF4OVS(attributeSet);
                    } else if (name3.equals(XML_MENU)) {
                        eyd3OXAZgV(xmlResourceParser, attributeSet, oyIbF7L6XB.Wja3o2vx62());
                    } else {
                        str = name3;
                        z2 = true;
                    }
                }
                eventType = xmlResourceParser.next();
            } else {
                throw new RuntimeException("Unexpected end of document");
            }
        }
    }

    public final void inflate(int i, Menu menu) {
        if (!(menu instanceof C0500cWbN6pumKk)) {
            super.inflate(i, menu);
            return;
        }
        XmlResourceParser xmlResourceParser = null;
        try {
            xmlResourceParser = this.eyd3OXAZgV.getResources().getLayout(i);
            eyd3OXAZgV(xmlResourceParser, Xml.asAttributeSet(xmlResourceParser), menu);
            xmlResourceParser.close();
        } catch (XmlPullParserException e) {
            throw new InflateException("Error inflating menu XML", e);
        } catch (IOException e2) {
            throw new InflateException("Error inflating menu XML", e2);
        } catch (Throwable th) {
            if (xmlResourceParser != null) {
                xmlResourceParser.close();
            }
            throw th;
        }
    }
}
