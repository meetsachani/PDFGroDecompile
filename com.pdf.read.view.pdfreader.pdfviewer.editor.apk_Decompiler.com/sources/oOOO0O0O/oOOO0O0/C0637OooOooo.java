package oOOO0O0O.Oooo0o0;

import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.Deque;
import org.xmlpull.v1.XmlPullParser;

/* renamed from: oOOO0O0O.Oooo0o0.OooOooo  reason: case insensitive filesystem */
public final class C0637OooOooo {
    private final Deque<WeakReference<XmlPullParser>> mXmlParserStack = new ArrayDeque();

    /* JADX WARNING: Removed duplicated region for block: B:27:0x0059 A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean HISPj7KHQ7(android.util.AttributeSet r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof org.xmlpull.v1.XmlPullParser
            r1 = 0
            if (r0 == 0) goto L_0x005a
            org.xmlpull.v1.XmlPullParser r7 = (org.xmlpull.v1.XmlPullParser) r7
            int r0 = r7.getDepth()
            r2 = 1
            if (r0 != r2) goto L_0x005a
            java.util.Deque<java.lang.ref.WeakReference<org.xmlpull.v1.XmlPullParser>> r0 = r6.mXmlParserStack
        L_0x0010:
            boolean r3 = r0.isEmpty()
            if (r3 != 0) goto L_0x0035
            java.lang.Object r3 = r0.peek()
            java.lang.ref.WeakReference r3 = (java.lang.ref.WeakReference) r3
            java.lang.Object r3 = r3.get()
            org.xmlpull.v1.XmlPullParser r3 = (org.xmlpull.v1.XmlPullParser) r3
            if (r3 == 0) goto L_0x0031
            int r4 = r3.getEventType()     // Catch:{ XmlPullParserException -> 0x0031 }
            r5 = 3
            if (r4 == r5) goto L_0x0031
            int r4 = r3.getEventType()     // Catch:{ XmlPullParserException -> 0x0031 }
            if (r4 != r2) goto L_0x0036
        L_0x0031:
            r0.pop()
            goto L_0x0010
        L_0x0035:
            r3 = 0
        L_0x0036:
            java.util.Deque<java.lang.ref.WeakReference<org.xmlpull.v1.XmlPullParser>> r0 = r6.mXmlParserStack
            java.lang.ref.WeakReference r4 = new java.lang.ref.WeakReference
            r4.<init>(r7)
            r0.push(r4)
            if (r3 == 0) goto L_0x0056
            if (r7 == r3) goto L_0x0056
            int r7 = r3.getEventType()     // Catch:{ XmlPullParserException -> 0x0056 }
            r0 = 2
            if (r7 != r0) goto L_0x0056
            java.lang.String r7 = "include"
            java.lang.String r0 = r3.getName()     // Catch:{ XmlPullParserException -> 0x0056 }
            boolean r7 = r7.equals(r0)     // Catch:{ XmlPullParserException -> 0x0056 }
            goto L_0x0057
        L_0x0056:
            r7 = r1
        L_0x0057:
            if (r7 == 0) goto L_0x005a
            return r2
        L_0x005a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.Oooo0o0.C0637OooOooo.HISPj7KHQ7(android.util.AttributeSet):boolean");
    }
}
