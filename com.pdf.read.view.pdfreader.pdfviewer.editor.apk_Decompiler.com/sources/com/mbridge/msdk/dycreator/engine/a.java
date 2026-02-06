package com.mbridge.msdk.dycreator.engine;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Xml;
import android.view.InflateException;
import android.view.View;
import android.view.ViewGroup;
import com.ironsource.dc;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.lang.reflect.Constructor;
import java.util.HashMap;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

public class a {
    private static final Class[] e = {Context.class, AttributeSet.class};
    private static final HashMap<String, Constructor> f = new HashMap<>();
    private static String g = "com.mbridge.msdk.dycreator.baseview.MB";
    private final boolean a = true;

    /* renamed from: b  reason: collision with root package name */
    protected final Context f5505b;
    private final Object[] c = new Object[2];
    private long d;

    public a(Context context) {
        this.f5505b = context;
    }

    public Context a() {
        return this.f5505b;
    }

    public View b(String str, AttributeSet attributeSet) throws ClassNotFoundException {
        if (str.equals("MBStarLevelLayoutView") || str.equals("LuckPan")) {
            return a(str, "", attributeSet);
        }
        return a(str, g, attributeSet);
    }

    public View a(String str, ViewGroup viewGroup) {
        return a(str, viewGroup, viewGroup != null);
    }

    public View a(String str, ViewGroup viewGroup, boolean z) {
        this.d = System.currentTimeMillis();
        PrintStream printStream = System.out;
        printStream.println("INFLATING from resource: " + str);
        return a(a(str), viewGroup, z);
    }

    private void b(XmlPullParser xmlPullParser, View view, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        int depth = xmlPullParser.getDepth();
        while (true) {
            int next = xmlPullParser.next();
            if ((next == 3 && xmlPullParser.getDepth() <= depth) || next == 1) {
                return;
            }
            if (next == 2) {
                String name = xmlPullParser.getName();
                if ("requestFocus".equals(name)) {
                    a(xmlPullParser, view);
                } else if ("include".equals(name)) {
                    if (xmlPullParser.getDepth() != 0) {
                        a(xmlPullParser, view, attributeSet);
                    } else {
                        throw new InflateException("<include /> cannot be the root element");
                    }
                } else if (!"merge".equals(name)) {
                    View a2 = a(name, attributeSet);
                    ViewGroup viewGroup = (ViewGroup) view;
                    ViewGroup.LayoutParams generateLayoutParams = viewGroup.generateLayoutParams(attributeSet);
                    b(xmlPullParser, a2, attributeSet);
                    viewGroup.addView(a2, generateLayoutParams);
                } else {
                    throw new InflateException("<merge /> must be the root element");
                }
            }
        }
    }

    public XmlPullParser a(String str) {
        XmlPullParser newPullParser = Xml.newPullParser();
        try {
            newPullParser.setInput(new FileInputStream(str), dc.N);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return newPullParser;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v4, resolved type: android.view.ViewGroup} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v3, resolved type: android.view.View} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v5, resolved type: android.view.ViewGroup} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x001b A[Catch:{ XmlPullParserException -> 0x0054, IOException -> 0x0052, all -> 0x004f }] */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x009f A[SYNTHETIC, Splitter:B:40:0x009f] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public android.view.View a(org.xmlpull.v1.XmlPullParser r7, android.view.ViewGroup r8, boolean r9) {
        /*
            r6 = this;
            java.lang.Object[] r0 = r6.c
            monitor-enter(r0)
            android.util.AttributeSet r1 = android.util.Xml.asAttributeSet(r7)     // Catch:{ all -> 0x004f }
            java.lang.Object[] r2 = r6.c     // Catch:{ all -> 0x004f }
            android.content.Context r3 = r6.f5505b     // Catch:{ all -> 0x004f }
            r4 = 0
            r2[r4] = r3     // Catch:{ all -> 0x004f }
        L_0x000e:
            int r2 = r7.next()     // Catch:{ XmlPullParserException -> 0x0054, IOException -> 0x0052 }
            r3 = 2
            if (r2 == r3) goto L_0x0019
            r4 = 1
            if (r2 == r4) goto L_0x0019
            goto L_0x000e
        L_0x0019:
            if (r2 != r3) goto L_0x009f
            java.lang.String r2 = r7.getName()     // Catch:{ XmlPullParserException -> 0x0054, IOException -> 0x0052 }
            java.io.PrintStream r3 = java.lang.System.out     // Catch:{ XmlPullParserException -> 0x0054, IOException -> 0x0052 }
            java.lang.String r4 = "**************************"
            r3.println(r4)     // Catch:{ XmlPullParserException -> 0x0054, IOException -> 0x0052 }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ XmlPullParserException -> 0x0054, IOException -> 0x0052 }
            r4.<init>()     // Catch:{ XmlPullParserException -> 0x0054, IOException -> 0x0052 }
            java.lang.String r5 = "Creating root view: "
            r4.append(r5)     // Catch:{ XmlPullParserException -> 0x0054, IOException -> 0x0052 }
            r4.append(r2)     // Catch:{ XmlPullParserException -> 0x0054, IOException -> 0x0052 }
            java.lang.String r4 = r4.toString()     // Catch:{ XmlPullParserException -> 0x0054, IOException -> 0x0052 }
            r3.println(r4)     // Catch:{ XmlPullParserException -> 0x0054, IOException -> 0x0052 }
            java.lang.String r4 = "**************************"
            r3.println(r4)     // Catch:{ XmlPullParserException -> 0x0054, IOException -> 0x0052 }
            java.lang.String r4 = "merge"
            boolean r4 = r4.equals(r2)     // Catch:{ XmlPullParserException -> 0x0054, IOException -> 0x0052 }
            if (r4 == 0) goto L_0x005f
            if (r8 == 0) goto L_0x0057
            if (r9 == 0) goto L_0x0057
            r6.b(r7, r8, r1)     // Catch:{ XmlPullParserException -> 0x0054, IOException -> 0x0052 }
            goto L_0x009d
        L_0x004f:
            r7 = move-exception
            goto L_0x00ec
        L_0x0052:
            r8 = move-exception
            goto L_0x00ba
        L_0x0054:
            r7 = move-exception
            goto L_0x00df
        L_0x0057:
            android.view.InflateException r8 = new android.view.InflateException     // Catch:{ XmlPullParserException -> 0x0054, IOException -> 0x0052 }
            java.lang.String r9 = "<merge /> can be used only with a valid ViewGroup root and attachToRoot=true"
            r8.<init>(r9)     // Catch:{ XmlPullParserException -> 0x0054, IOException -> 0x0052 }
            throw r8     // Catch:{ XmlPullParserException -> 0x0054, IOException -> 0x0052 }
        L_0x005f:
            android.view.View r2 = r6.a((java.lang.String) r2, (android.util.AttributeSet) r1)     // Catch:{ XmlPullParserException -> 0x0054, IOException -> 0x0052 }
            if (r8 == 0) goto L_0x0083
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ XmlPullParserException -> 0x0054, IOException -> 0x0052 }
            r4.<init>()     // Catch:{ XmlPullParserException -> 0x0054, IOException -> 0x0052 }
            java.lang.String r5 = "Creating params from root: "
            r4.append(r5)     // Catch:{ XmlPullParserException -> 0x0054, IOException -> 0x0052 }
            r4.append(r8)     // Catch:{ XmlPullParserException -> 0x0054, IOException -> 0x0052 }
            java.lang.String r4 = r4.toString()     // Catch:{ XmlPullParserException -> 0x0054, IOException -> 0x0052 }
            r3.println(r4)     // Catch:{ XmlPullParserException -> 0x0054, IOException -> 0x0052 }
            android.view.ViewGroup$LayoutParams r4 = r8.generateLayoutParams(r1)     // Catch:{ XmlPullParserException -> 0x0054, IOException -> 0x0052 }
            if (r9 != 0) goto L_0x0084
            r2.setLayoutParams(r4)     // Catch:{ XmlPullParserException -> 0x0054, IOException -> 0x0052 }
            goto L_0x0084
        L_0x0083:
            r4 = 0
        L_0x0084:
            java.lang.String r5 = "-----> start inflating children"
            r3.println(r5)     // Catch:{ XmlPullParserException -> 0x0054, IOException -> 0x0052 }
            r6.b(r7, r2, r1)     // Catch:{ XmlPullParserException -> 0x0054, IOException -> 0x0052 }
            java.lang.String r1 = "-----> done inflating children"
            r3.println(r1)     // Catch:{ XmlPullParserException -> 0x0054, IOException -> 0x0052 }
            if (r8 == 0) goto L_0x0098
            if (r9 == 0) goto L_0x0098
            r8.addView(r2, r4)     // Catch:{ XmlPullParserException -> 0x0054, IOException -> 0x0052 }
        L_0x0098:
            if (r8 == 0) goto L_0x009c
            if (r9 != 0) goto L_0x009d
        L_0x009c:
            r8 = r2
        L_0x009d:
            monitor-exit(r0)     // Catch:{ all -> 0x004f }
            return r8
        L_0x009f:
            android.view.InflateException r8 = new android.view.InflateException     // Catch:{ XmlPullParserException -> 0x0054, IOException -> 0x0052 }
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch:{ XmlPullParserException -> 0x0054, IOException -> 0x0052 }
            r9.<init>()     // Catch:{ XmlPullParserException -> 0x0054, IOException -> 0x0052 }
            java.lang.String r1 = r7.getPositionDescription()     // Catch:{ XmlPullParserException -> 0x0054, IOException -> 0x0052 }
            r9.append(r1)     // Catch:{ XmlPullParserException -> 0x0054, IOException -> 0x0052 }
            java.lang.String r1 = ": No start tag found!"
            r9.append(r1)     // Catch:{ XmlPullParserException -> 0x0054, IOException -> 0x0052 }
            java.lang.String r9 = r9.toString()     // Catch:{ XmlPullParserException -> 0x0054, IOException -> 0x0052 }
            r8.<init>(r9)     // Catch:{ XmlPullParserException -> 0x0054, IOException -> 0x0052 }
            throw r8     // Catch:{ XmlPullParserException -> 0x0054, IOException -> 0x0052 }
        L_0x00ba:
            android.view.InflateException r9 = new android.view.InflateException     // Catch:{ all -> 0x004f }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x004f }
            r1.<init>()     // Catch:{ all -> 0x004f }
            java.lang.String r7 = r7.getPositionDescription()     // Catch:{ all -> 0x004f }
            r1.append(r7)     // Catch:{ all -> 0x004f }
            java.lang.String r7 = ": "
            r1.append(r7)     // Catch:{ all -> 0x004f }
            java.lang.String r7 = r8.getMessage()     // Catch:{ all -> 0x004f }
            r1.append(r7)     // Catch:{ all -> 0x004f }
            java.lang.String r7 = r1.toString()     // Catch:{ all -> 0x004f }
            r9.<init>(r7)     // Catch:{ all -> 0x004f }
            r9.initCause(r8)     // Catch:{ all -> 0x004f }
            throw r9     // Catch:{ all -> 0x004f }
        L_0x00df:
            android.view.InflateException r8 = new android.view.InflateException     // Catch:{ all -> 0x004f }
            java.lang.String r9 = r7.getMessage()     // Catch:{ all -> 0x004f }
            r8.<init>(r9)     // Catch:{ all -> 0x004f }
            r8.initCause(r7)     // Catch:{ all -> 0x004f }
            throw r8     // Catch:{ all -> 0x004f }
        L_0x00ec:
            monitor-exit(r0)     // Catch:{ all -> 0x004f }
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.dycreator.engine.a.a(org.xmlpull.v1.XmlPullParser, android.view.ViewGroup, boolean):android.view.View");
    }

    public final View a(String str, String str2, AttributeSet attributeSet) throws ClassNotFoundException, InflateException {
        String str3;
        HashMap<String, Constructor> hashMap = f;
        Constructor<?> constructor = hashMap.get(str);
        Class cls = null;
        if (constructor == null) {
            try {
                ClassLoader classLoader = this.f5505b.getClassLoader();
                if (str2 != null) {
                    str3 = str2 + str;
                } else {
                    str3 = str;
                }
                constructor = classLoader.loadClass(str3).getConstructor(e);
                hashMap.put(str, constructor);
            } catch (NoSuchMethodException e2) {
                StringBuilder sb = new StringBuilder();
                sb.append(attributeSet.getPositionDescription());
                sb.append(": Error inflating class ");
                if (str2 != null) {
                    str = C2371HISPj7KHQ7.OyIbF7L6XB(str2, str);
                }
                sb.append(str);
                InflateException inflateException = new InflateException(sb.toString());
                inflateException.initCause(e2);
                throw inflateException;
            } catch (ClassNotFoundException e3) {
                throw e3;
            } catch (Exception e4) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(attributeSet.getPositionDescription());
                sb2.append(": Error inflating class ");
                sb2.append(cls == null ? "<unknown>" : cls.getName());
                InflateException inflateException2 = new InflateException(sb2.toString());
                inflateException2.initCause(e4);
                throw inflateException2;
            }
        }
        Object[] objArr = this.c;
        objArr[1] = attributeSet;
        return (View) constructor.newInstance(objArr);
    }

    public View a(String str, AttributeSet attributeSet) {
        View view;
        if (str.equals("view")) {
            str = attributeSet.getAttributeValue((String) null, "class");
        }
        PrintStream printStream = System.out;
        printStream.println("******** Creating view: " + str);
        try {
            if (-1 == str.indexOf(46)) {
                view = b(str, attributeSet);
            } else {
                view = a(str, (String) null, attributeSet);
            }
            printStream.println("Created view is: " + view);
            return view;
        } catch (InflateException e2) {
            throw e2;
        } catch (ClassNotFoundException e3) {
            InflateException inflateException = new InflateException(attributeSet.getPositionDescription() + ": Error inflating class " + str);
            inflateException.initCause(e3);
            throw inflateException;
        } catch (Exception e4) {
            InflateException inflateException2 = new InflateException(attributeSet.getPositionDescription() + ": Error inflating class " + str);
            inflateException2.initCause(e4);
            throw inflateException2;
        }
    }

    private void a(XmlPullParser xmlPullParser, View view) throws XmlPullParserException, IOException {
        int next;
        view.requestFocus();
        int depth = xmlPullParser.getDepth();
        do {
            next = xmlPullParser.next();
            if ((next == 3 && xmlPullParser.getDepth() <= depth) || next == 1) {
            }
            next = xmlPullParser.next();
            return;
        } while (next == 1);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0063, code lost:
        if (r8 != null) goto L_0x006e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:?, code lost:
        r8 = r7.generateLayoutParams(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x006c, code lost:
        if (r8 == null) goto L_0x0071;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:?, code lost:
        r2.setLayoutParams(r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x0071, code lost:
        b(r0, r2, r1);
        r7.addView(r2);
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:28:0x0068 */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0047 A[Catch:{ all -> 0x0057 }] */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x0090 A[Catch:{ all -> 0x0057 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void a(org.xmlpull.v1.XmlPullParser r6, android.view.View r7, android.util.AttributeSet r8) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            r5 = this;
            boolean r0 = r7 instanceof android.view.ViewGroup
            if (r0 == 0) goto L_0x00af
            r0 = 0
            r1 = 0
            java.lang.String r2 = "layout"
            int r0 = r8.getAttributeResourceValue(r1, r2, r0)
            if (r0 != 0) goto L_0x002a
            java.lang.String r6 = r8.getAttributeValue(r1, r2)
            if (r6 != 0) goto L_0x001c
            android.view.InflateException r6 = new android.view.InflateException
            java.lang.String r7 = "You must specifiy a layout in the include tag: <include layout=\"@layout/layoutID\" />"
            r6.<init>(r7)
            throw r6
        L_0x001c:
            android.view.InflateException r7 = new android.view.InflateException
            java.lang.String r8 = "You must specifiy a valid layout reference. The layout ID "
            java.lang.String r0 = " is not valid."
            java.lang.String r6 = oOOO0O0O.o000ooo0.OooOOO0.OooO00o(r8, r6, r0)
            r7.<init>(r6)
            throw r7
        L_0x002a:
            android.content.Context r1 = r5.a()
            android.content.res.Resources r1 = r1.getResources()
            android.content.res.XmlResourceParser r0 = r1.getLayout(r0)
            android.util.AttributeSet r1 = android.util.Xml.asAttributeSet(r0)     // Catch:{ all -> 0x0057 }
        L_0x003a:
            int r2 = r0.next()     // Catch:{ all -> 0x0057 }
            r3 = 1
            r4 = 2
            if (r2 == r4) goto L_0x0045
            if (r2 == r3) goto L_0x0045
            goto L_0x003a
        L_0x0045:
            if (r2 != r4) goto L_0x0090
            java.lang.String r2 = r0.getName()     // Catch:{ all -> 0x0057 }
            java.lang.String r4 = "merge"
            boolean r4 = r4.equals(r2)     // Catch:{ all -> 0x0057 }
            if (r4 == 0) goto L_0x0059
            r5.b(r0, r7, r1)     // Catch:{ all -> 0x0057 }
            goto L_0x0077
        L_0x0057:
            r6 = move-exception
            goto L_0x00ab
        L_0x0059:
            android.view.View r2 = r5.a((java.lang.String) r2, (android.util.AttributeSet) r1)     // Catch:{ all -> 0x0057 }
            android.view.ViewGroup r7 = (android.view.ViewGroup) r7     // Catch:{ all -> 0x0057 }
            android.view.ViewGroup$LayoutParams r8 = r7.generateLayoutParams(r8)     // Catch:{ RuntimeException -> 0x0068 }
            if (r8 == 0) goto L_0x0071
            goto L_0x006e
        L_0x0066:
            r6 = move-exception
            goto L_0x008f
        L_0x0068:
            android.view.ViewGroup$LayoutParams r8 = r7.generateLayoutParams(r1)     // Catch:{ all -> 0x0066 }
            if (r8 == 0) goto L_0x0071
        L_0x006e:
            r2.setLayoutParams(r8)     // Catch:{ all -> 0x0057 }
        L_0x0071:
            r5.b(r0, r2, r1)     // Catch:{ all -> 0x0057 }
            r7.addView(r2)     // Catch:{ all -> 0x0057 }
        L_0x0077:
            r0.close()
            int r7 = r6.getDepth()
        L_0x007e:
            int r8 = r6.next()
            r0 = 3
            if (r8 != r0) goto L_0x008b
            int r0 = r6.getDepth()
            if (r0 <= r7) goto L_0x008e
        L_0x008b:
            if (r8 == r3) goto L_0x008e
            goto L_0x007e
        L_0x008e:
            return
        L_0x008f:
            throw r6     // Catch:{ all -> 0x0057 }
        L_0x0090:
            android.view.InflateException r6 = new android.view.InflateException     // Catch:{ all -> 0x0057 }
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ all -> 0x0057 }
            r7.<init>()     // Catch:{ all -> 0x0057 }
            java.lang.String r8 = r0.getPositionDescription()     // Catch:{ all -> 0x0057 }
            r7.append(r8)     // Catch:{ all -> 0x0057 }
            java.lang.String r8 = ": No start tag found!"
            r7.append(r8)     // Catch:{ all -> 0x0057 }
            java.lang.String r7 = r7.toString()     // Catch:{ all -> 0x0057 }
            r6.<init>(r7)     // Catch:{ all -> 0x0057 }
            throw r6     // Catch:{ all -> 0x0057 }
        L_0x00ab:
            r0.close()
            throw r6
        L_0x00af:
            android.view.InflateException r6 = new android.view.InflateException
            java.lang.String r7 = "<include /> can only be used inside of a ViewGroup"
            r6.<init>(r7)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.dycreator.engine.a.a(org.xmlpull.v1.XmlPullParser, android.view.View, android.util.AttributeSet):void");
    }
}
