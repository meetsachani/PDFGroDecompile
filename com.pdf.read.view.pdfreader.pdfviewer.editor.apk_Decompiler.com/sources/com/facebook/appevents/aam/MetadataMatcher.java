package com.facebook.appevents.aam;

import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import com.facebook.appevents.codeless.internal.ViewHierarchy;
import com.facebook.internal.instrument.crashshield.CrashShieldHandler;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import java.util.ArrayList;
import java.util.List;
import kotlin.text.Regex;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.OooOO0;
import org.jetbrains.annotations.NotNull;

public final class MetadataMatcher {
    @NotNull
    public static final MetadataMatcher INSTANCE = new Object();
    private static final int MAX_INDICATOR_LENGTH = 100;

    @NotNull
    public static final List<String> getAroundViewIndicators(@NotNull View view) {
        Class<MetadataMatcher> cls = MetadataMatcher.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return null;
        }
        try {
            C8255OooO0o0.OooOOO0(view, "view");
            ArrayList arrayList = new ArrayList();
            ViewGroup parentOfView = ViewHierarchy.getParentOfView(view);
            if (parentOfView != null) {
                for (View next : ViewHierarchy.getChildrenOfView(parentOfView)) {
                    if (view != next) {
                        arrayList.addAll(INSTANCE.HISPj7KHQ7(next));
                    }
                }
            }
            return arrayList;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return null;
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(13:4|5|(1:7)|10|(1:12)|13|14|(2:16|(1:18))|19|20|(4:23|(2:27|35)|31|21)|32|28) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x0071 */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0080 A[Catch:{ all -> 0x0029 }] */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.util.List<java.lang.String> getCurrentViewIndicators(@org.jetbrains.annotations.NotNull android.view.View r6) {
        /*
            java.lang.Class<com.facebook.appevents.aam.MetadataMatcher> r0 = com.facebook.appevents.aam.MetadataMatcher.class
            boolean r1 = com.facebook.internal.instrument.crashshield.CrashShieldHandler.isObjectCrashing(r0)
            r2 = 0
            if (r1 == 0) goto L_0x000a
            return r2
        L_0x000a:
            java.lang.String r1 = "view"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r6, r1)     // Catch:{ all -> 0x0029 }
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch:{ all -> 0x0029 }
            r1.<init>()     // Catch:{ all -> 0x0029 }
            java.lang.String r3 = com.facebook.appevents.codeless.internal.ViewHierarchy.getHintOfView(r6)     // Catch:{ all -> 0x0029 }
            r1.add(r3)     // Catch:{ all -> 0x0029 }
            java.lang.Object r3 = r6.getTag()     // Catch:{ all -> 0x0029 }
            if (r3 == 0) goto L_0x002c
            java.lang.String r3 = r3.toString()     // Catch:{ all -> 0x0029 }
            r1.add(r3)     // Catch:{ all -> 0x0029 }
            goto L_0x002c
        L_0x0029:
            r6 = move-exception
            goto L_0x00a2
        L_0x002c:
            java.lang.CharSequence r3 = r6.getContentDescription()     // Catch:{ all -> 0x0029 }
            if (r3 == 0) goto L_0x0039
            java.lang.String r3 = r3.toString()     // Catch:{ all -> 0x0029 }
            r1.add(r3)     // Catch:{ all -> 0x0029 }
        L_0x0039:
            int r3 = r6.getId()     // Catch:{ NotFoundException -> 0x0071 }
            r4 = -1
            if (r3 == r4) goto L_0x0071
            android.content.res.Resources r3 = r6.getResources()     // Catch:{ NotFoundException -> 0x0071 }
            int r6 = r6.getId()     // Catch:{ NotFoundException -> 0x0071 }
            java.lang.String r6 = r3.getResourceName(r6)     // Catch:{ NotFoundException -> 0x0071 }
            java.lang.String r3 = "resourceName"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r6, r3)     // Catch:{ NotFoundException -> 0x0071 }
            kotlin.text.Regex r3 = new kotlin.text.Regex     // Catch:{ NotFoundException -> 0x0071 }
            java.lang.String r4 = "/"
            r3.<init>((java.lang.String) r4)     // Catch:{ NotFoundException -> 0x0071 }
            r4 = 0
            java.util.List r6 = r3.split(r6, r4)     // Catch:{ NotFoundException -> 0x0071 }
            java.util.Collection r6 = (java.util.Collection) r6     // Catch:{ NotFoundException -> 0x0071 }
            java.lang.String[] r3 = new java.lang.String[r4]     // Catch:{ NotFoundException -> 0x0071 }
            java.lang.Object[] r6 = r6.toArray(r3)     // Catch:{ NotFoundException -> 0x0071 }
            java.lang.String[] r6 = (java.lang.String[]) r6     // Catch:{ NotFoundException -> 0x0071 }
            int r3 = r6.length     // Catch:{ NotFoundException -> 0x0071 }
            r4 = 2
            if (r3 != r4) goto L_0x0071
            r3 = 1
            r6 = r6[r3]     // Catch:{ NotFoundException -> 0x0071 }
            r1.add(r6)     // Catch:{ NotFoundException -> 0x0071 }
        L_0x0071:
            java.util.ArrayList r6 = new java.util.ArrayList     // Catch:{ all -> 0x0029 }
            r6.<init>()     // Catch:{ all -> 0x0029 }
            java.util.Iterator r1 = r1.iterator()     // Catch:{ all -> 0x0029 }
        L_0x007a:
            boolean r3 = r1.hasNext()     // Catch:{ all -> 0x0029 }
            if (r3 == 0) goto L_0x00a1
            java.lang.Object r3 = r1.next()     // Catch:{ all -> 0x0029 }
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ all -> 0x0029 }
            int r4 = r3.length()     // Catch:{ all -> 0x0029 }
            if (r4 <= 0) goto L_0x007a
            int r4 = r3.length()     // Catch:{ all -> 0x0029 }
            r5 = 100
            if (r4 > r5) goto L_0x007a
            java.lang.String r3 = r3.toLowerCase()     // Catch:{ all -> 0x0029 }
            java.lang.String r4 = "this as java.lang.String).toLowerCase()"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r3, r4)     // Catch:{ all -> 0x0029 }
            r6.add(r3)     // Catch:{ all -> 0x0029 }
            goto L_0x007a
        L_0x00a1:
            return r6
        L_0x00a2:
            com.facebook.internal.instrument.crashshield.CrashShieldHandler.handleThrowable(r6, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.appevents.aam.MetadataMatcher.getCurrentViewIndicators(android.view.View):java.util.List");
    }

    public static final boolean matchIndicator(@NotNull List<String> list, @NotNull List<String> list2) {
        MetadataMatcher metadataMatcher;
        Class<MetadataMatcher> cls = MetadataMatcher.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return false;
        }
        try {
            C8255OooO0o0.OooOOO0(list, "indicators");
            C8255OooO0o0.OooOOO0(list2, UserMetadata.KEYDATA_FILENAME);
            for (String next : list) {
                metadataMatcher = INSTANCE;
                metadataMatcher.getClass();
                if (!CrashShieldHandler.isObjectCrashing(metadataMatcher)) {
                    for (String o0Oo0oo : list2) {
                        if (OooOO0.o0Oo0oo(next, o0Oo0oo, false)) {
                            return true;
                        }
                    }
                    continue;
                }
            }
            return false;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return false;
        }
    }

    public static final boolean matchValue(@NotNull String str, @NotNull String str2) {
        Class<MetadataMatcher> cls = MetadataMatcher.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return false;
        }
        try {
            C8255OooO0o0.OooOOO0(str, "text");
            C8255OooO0o0.OooOOO0(str2, "rule");
            return new Regex(str2).matches(str);
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return false;
        }
    }

    public final ArrayList HISPj7KHQ7(View view) {
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            if (view instanceof EditText) {
                return arrayList;
            }
            if (view instanceof TextView) {
                String obj = ((TextView) view).getText().toString();
                if (obj.length() > 0 && obj.length() < 100) {
                    String lowerCase = obj.toLowerCase();
                    C8255OooO0o0.OooOO0o(lowerCase, "this as java.lang.String).toLowerCase()");
                    arrayList.add(lowerCase);
                }
                return arrayList;
            }
            for (View HISPj7KHQ7 : ViewHierarchy.getChildrenOfView(view)) {
                arrayList.addAll(HISPj7KHQ7(HISPj7KHQ7));
            }
            return arrayList;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, this);
            return null;
        }
    }
}
