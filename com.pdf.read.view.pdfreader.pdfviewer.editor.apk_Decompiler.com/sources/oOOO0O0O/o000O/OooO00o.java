package oOOO0O0O.o000O;

import android.content.Context;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.SparseArray;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.firebase.sessions.settings.RemoteSettings;

public final class OooO00o {
    private static final boolean DEBUG = false;
    private final ConstraintLayout mConstraintLayout;
    private SparseArray<C1403OooO0oo> mConstraintSetMap = new SparseArray<>();
    private OooO mConstraintsChangedListener;
    private SparseArray<SJowARcXwM> mStateList = new SparseArray<>();

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public OooO00o(android.content.Context r10, androidx.constraintlayout.widget.ConstraintLayout r11, int r12) {
        /*
            r9 = this;
            r9.<init>()
            android.util.SparseArray r0 = new android.util.SparseArray
            r0.<init>()
            r9.mStateList = r0
            android.util.SparseArray r0 = new android.util.SparseArray
            r0.<init>()
            r9.mConstraintSetMap = r0
            r9.mConstraintLayout = r11
            java.lang.String r11 = "Error parsing resource: "
            java.lang.String r0 = "ConstraintLayoutStates"
            android.content.res.Resources r1 = r10.getResources()
            android.content.res.XmlResourceParser r1 = r1.getXml(r12)
            int r2 = r1.getEventType()     // Catch:{ XmlPullParserException -> 0x0046, IOException -> 0x0044 }
            r3 = 0
        L_0x0024:
            r4 = 1
            if (r2 == r4) goto L_0x00bc
            r5 = 2
            if (r2 == r5) goto L_0x002c
            goto L_0x0098
        L_0x002c:
            java.lang.String r2 = r1.getName()     // Catch:{ XmlPullParserException -> 0x0046, IOException -> 0x0044 }
            int r6 = r2.hashCode()     // Catch:{ XmlPullParserException -> 0x0046, IOException -> 0x0044 }
            r7 = 4
            r8 = 3
            switch(r6) {
                case -1349929691: goto L_0x0066;
                case 80204913: goto L_0x005c;
                case 1382829617: goto L_0x0053;
                case 1657696882: goto L_0x0049;
                case 1901439077: goto L_0x003a;
                default: goto L_0x0039;
            }     // Catch:{ XmlPullParserException -> 0x0046, IOException -> 0x0044 }
        L_0x0039:
            goto L_0x0070
        L_0x003a:
            java.lang.String r4 = "Variant"
            boolean r2 = r2.equals(r4)     // Catch:{ XmlPullParserException -> 0x0046, IOException -> 0x0044 }
            if (r2 == 0) goto L_0x0070
            r4 = r8
            goto L_0x0071
        L_0x0044:
            r10 = move-exception
            goto L_0x009d
        L_0x0046:
            r10 = move-exception
            goto L_0x00ad
        L_0x0049:
            java.lang.String r4 = "layoutDescription"
            boolean r2 = r2.equals(r4)     // Catch:{ XmlPullParserException -> 0x0046, IOException -> 0x0044 }
            if (r2 == 0) goto L_0x0070
            r4 = 0
            goto L_0x0071
        L_0x0053:
            java.lang.String r6 = "StateSet"
            boolean r2 = r2.equals(r6)     // Catch:{ XmlPullParserException -> 0x0046, IOException -> 0x0044 }
            if (r2 == 0) goto L_0x0070
            goto L_0x0071
        L_0x005c:
            java.lang.String r4 = "State"
            boolean r2 = r2.equals(r4)     // Catch:{ XmlPullParserException -> 0x0046, IOException -> 0x0044 }
            if (r2 == 0) goto L_0x0070
            r4 = r5
            goto L_0x0071
        L_0x0066:
            java.lang.String r4 = "ConstraintSet"
            boolean r2 = r2.equals(r4)     // Catch:{ XmlPullParserException -> 0x0046, IOException -> 0x0044 }
            if (r2 == 0) goto L_0x0070
            r4 = r7
            goto L_0x0071
        L_0x0070:
            r4 = -1
        L_0x0071:
            if (r4 == r5) goto L_0x008b
            if (r4 == r8) goto L_0x007c
            if (r4 == r7) goto L_0x0078
            goto L_0x0098
        L_0x0078:
            r9.HISPj7KHQ7(r10, r1)     // Catch:{ XmlPullParserException -> 0x0046, IOException -> 0x0044 }
            goto L_0x0098
        L_0x007c:
            oOOO0O0O.o000O.OyIbF7L6XB r2 = new oOOO0O0O.o000O.OyIbF7L6XB     // Catch:{ XmlPullParserException -> 0x0046, IOException -> 0x0044 }
            r2.<init>(r10, r1)     // Catch:{ XmlPullParserException -> 0x0046, IOException -> 0x0044 }
            if (r3 == 0) goto L_0x0098
            java.lang.Object r4 = r3.o0000OOO     // Catch:{ XmlPullParserException -> 0x0046, IOException -> 0x0044 }
            java.util.ArrayList r4 = (java.util.ArrayList) r4     // Catch:{ XmlPullParserException -> 0x0046, IOException -> 0x0044 }
            r4.add(r2)     // Catch:{ XmlPullParserException -> 0x0046, IOException -> 0x0044 }
            goto L_0x0098
        L_0x008b:
            oOOO0O0O.o000O.SJowARcXwM r2 = new oOOO0O0O.o000O.SJowARcXwM     // Catch:{ XmlPullParserException -> 0x0046, IOException -> 0x0044 }
            r2.<init>(r10, r1)     // Catch:{ XmlPullParserException -> 0x0046, IOException -> 0x0044 }
            android.util.SparseArray<oOOO0O0O.o000O.SJowARcXwM> r3 = r9.mStateList     // Catch:{ XmlPullParserException -> 0x0046, IOException -> 0x0044 }
            int r4 = r2.o0000OO0     // Catch:{ XmlPullParserException -> 0x0046, IOException -> 0x0044 }
            r3.put(r4, r2)     // Catch:{ XmlPullParserException -> 0x0046, IOException -> 0x0044 }
            r3 = r2
        L_0x0098:
            int r2 = r1.next()     // Catch:{ XmlPullParserException -> 0x0046, IOException -> 0x0044 }
            goto L_0x0024
        L_0x009d:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r11)
            r1.append(r12)
            java.lang.String r11 = r1.toString()
            android.util.Log.e(r0, r11, r10)
            goto L_0x00bc
        L_0x00ad:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r11)
            r1.append(r12)
            java.lang.String r11 = r1.toString()
            android.util.Log.e(r0, r11, r10)
        L_0x00bc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o000O.OooO00o.<init>(android.content.Context, androidx.constraintlayout.widget.ConstraintLayout, int):void");
    }

    public final void HISPj7KHQ7(Context context, XmlResourceParser xmlResourceParser) {
        int i;
        C1403OooO0oo oooO0oo = new C1403OooO0oo();
        int attributeCount = xmlResourceParser.getAttributeCount();
        int i2 = 0;
        while (i2 < attributeCount) {
            String attributeName = xmlResourceParser.getAttributeName(i2);
            String attributeValue = xmlResourceParser.getAttributeValue(i2);
            if (attributeName == null || attributeValue == null || !"id".equals(attributeName)) {
                i2++;
            } else {
                if (attributeValue.contains(RemoteSettings.FORWARD_SLASH_STRING)) {
                    i = context.getResources().getIdentifier(attributeValue.substring(attributeValue.indexOf(47) + 1), "id", context.getPackageName());
                } else {
                    i = -1;
                }
                if (i == -1) {
                    if (attributeValue.length() > 1) {
                        i = Integer.parseInt(attributeValue.substring(1));
                    } else {
                        Log.e("ConstraintLayoutStates", "error in parsing id");
                    }
                }
                oooO0oo.SJowARcXwM(context, xmlResourceParser);
                this.mConstraintSetMap.put(i, oooO0oo);
                return;
            }
        }
    }
}
