package oOOO0O0O.Oooo;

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
import oOOO0O0O.OoooO00.C0744OooO0Oo;
import oOOO0O0O.o000Oo0o.C1453HISPj7KHQ7;
import oOOO0O0O.o000Oooo.C1507BsUTWEAMAI;
import org.xmlpull.v1.XmlPullParserException;

/* renamed from: oOOO0O0O.Oooo.OooO00o  reason: case insensitive filesystem */
public final class C0574OooO00o extends MenuInflater {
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
        DxDJysLV5r = clsArr;
        BsUTWEAMAI = clsArr;
    }

    public C0574OooO00o(Context context) {
        super(context);
        this.eyd3OXAZgV = context;
        Object[] objArr = {context};
        this.HISPj7KHQ7 = objArr;
        this.Wja3o2vx62 = objArr;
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
        C0580OyIbF7L6XB oyIbF7L6XB = new C0580OyIbF7L6XB(this, menu);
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
        boolean z = false;
        boolean z2 = false;
        String str = null;
        while (!z) {
            if (eventType != 1) {
                if (eventType != 2) {
                    if (eventType == 3) {
                        String name2 = xmlResourceParser.getName();
                        if (z2 && name2.equals(str)) {
                            z2 = false;
                            str = null;
                        } else if (name2.equals("group")) {
                            oyIbF7L6XB.cWbN6pumKk();
                        } else if (name2.equals(XML_ITEM)) {
                            if (!oyIbF7L6XB.eyd3OXAZgV()) {
                                C1507BsUTWEAMAI bsUTWEAMAI = oyIbF7L6XB.HISPj7KHQ7;
                                if (bsUTWEAMAI == null || !bsUTWEAMAI.HISPj7KHQ7()) {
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
        if (!(menu instanceof C1453HISPj7KHQ7)) {
            super.inflate(i, menu);
            return;
        }
        XmlResourceParser xmlResourceParser = null;
        boolean z = false;
        try {
            XmlResourceParser layout = this.eyd3OXAZgV.getResources().getLayout(i);
            AttributeSet asAttributeSet = Xml.asAttributeSet(layout);
            if (menu instanceof C0744OooO0Oo) {
                C0744OooO0Oo oooO0Oo = (C0744OooO0Oo) menu;
                if (oooO0Oo.OooOO0O()) {
                    oooO0Oo.OooOooO();
                    z = true;
                }
            }
            eyd3OXAZgV(layout, asAttributeSet, menu);
            if (z) {
                ((C0744OooO0Oo) menu).OooOoo();
            }
            layout.close();
        } catch (XmlPullParserException e) {
            throw new InflateException("Error inflating menu XML", e);
        } catch (IOException e2) {
            throw new InflateException("Error inflating menu XML", e2);
        } catch (Throwable th) {
            if (0 != 0) {
                ((C0744OooO0Oo) menu).OooOoo();
            }
            if (xmlResourceParser != null) {
                xmlResourceParser.close();
            }
            throw th;
        }
    }
}
