package oOOO0O0O.o000OOO;

import android.app.Notification;
import android.content.Context;
import android.os.Bundle;
import android.widget.RemoteViews;
import androidx.core.app.NotificationCompat;
import java.util.List;
import oOOO0O0O.OooOooO.C0501eyd3OXAZgV;

public final class OooOOO0 {
    private final List<Bundle> mActionExtrasList;
    private RemoteViews mBigContentView;
    private final Notification.Builder mBuilder;
    private final C1427OooOO0o mBuilderCompat;
    private RemoteViews mContentView;
    private final Context mContext;
    private final Bundle mExtras;
    private int mGroupAlertBehavior;
    private RemoteViews mHeadsUpContentView;

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v1, resolved type: android.content.Context} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v2, resolved type: android.content.Context} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v3, resolved type: android.graphics.drawable.Icon} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v10, resolved type: android.content.Context} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v2, resolved type: java.lang.Object[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v7, resolved type: android.app.RemoteInput} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v5, resolved type: java.lang.Object[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v8, resolved type: android.graphics.drawable.Icon} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v6, resolved type: android.app.RemoteInput[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v10, resolved type: android.graphics.drawable.Icon} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public OooOOO0(oOOO0O0O.o000OOO.C1427OooOO0o r21) {
        /*
            r20 = this;
            r0 = r20
            r1 = r21
            r20.<init>()
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r0.mActionExtrasList = r2
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>()
            r0.mExtras = r2
            r0.mBuilderCompat = r1
            android.content.Context r2 = r1.HISPj7KHQ7
            r0.mContext = r2
            java.lang.String r3 = r1.OooOO0O
            android.app.Notification$Builder r4 = new android.app.Notification$Builder
            r4.<init>(r2, r3)
            r0.mBuilder = r4
            android.app.Notification r3 = r1.OooOOO0
            long r5 = r3.when
            android.app.Notification$Builder r5 = r4.setWhen(r5)
            int r6 = r3.icon
            int r7 = r3.iconLevel
            android.app.Notification$Builder r5 = r5.setSmallIcon(r6, r7)
            android.widget.RemoteViews r6 = r3.contentView
            android.app.Notification$Builder r5 = r5.setContent(r6)
            java.lang.CharSequence r6 = r3.tickerText
            r7 = 0
            android.app.Notification$Builder r5 = r5.setTicker(r6, r7)
            long[] r6 = r3.vibrate
            android.app.Notification$Builder r5 = r5.setVibrate(r6)
            int r6 = r3.ledARGB
            int r8 = r3.ledOnMS
            int r9 = r3.ledOffMS
            android.app.Notification$Builder r5 = r5.setLights(r6, r8, r9)
            int r6 = r3.flags
            r6 = r6 & 2
            r8 = 0
            r9 = 1
            if (r6 == 0) goto L_0x005b
            r6 = r9
            goto L_0x005c
        L_0x005b:
            r6 = r8
        L_0x005c:
            android.app.Notification$Builder r5 = r5.setOngoing(r6)
            int r6 = r3.flags
            r6 = r6 & 8
            if (r6 == 0) goto L_0x0068
            r6 = r9
            goto L_0x0069
        L_0x0068:
            r6 = r8
        L_0x0069:
            android.app.Notification$Builder r5 = r5.setOnlyAlertOnce(r6)
            int r6 = r3.flags
            r6 = r6 & 16
            if (r6 == 0) goto L_0x0075
            r6 = r9
            goto L_0x0076
        L_0x0075:
            r6 = r8
        L_0x0076:
            android.app.Notification$Builder r5 = r5.setAutoCancel(r6)
            int r6 = r3.defaults
            android.app.Notification$Builder r5 = r5.setDefaults(r6)
            java.lang.CharSequence r6 = r1.BsUTWEAMAI
            android.app.Notification$Builder r5 = r5.setContentTitle(r6)
            java.lang.CharSequence r6 = r1.R7N8DF4OVS
            android.app.Notification$Builder r5 = r5.setContentText(r6)
            android.app.Notification$Builder r5 = r5.setContentInfo(r7)
            android.app.PendingIntent r6 = r1.cWbN6pumKk
            android.app.Notification$Builder r5 = r5.setContentIntent(r6)
            android.app.PendingIntent r6 = r3.deleteIntent
            android.app.Notification$Builder r5 = r5.setDeleteIntent(r6)
            int r6 = r3.flags
            r6 = r6 & 128(0x80, float:1.794E-43)
            if (r6 == 0) goto L_0x00a4
            r6 = r9
            goto L_0x00a5
        L_0x00a4:
            r6 = r8
        L_0x00a5:
            android.app.Notification$Builder r5 = r5.setFullScreenIntent(r7, r6)
            int r6 = r1.OyIbF7L6XB
            android.app.Notification$Builder r5 = r5.setNumber(r6)
            r5.setProgress(r8, r8, r8)
            androidx.core.graphics.drawable.IconCompat r5 = r1.SJowARcXwM
            if (r5 != 0) goto L_0x00b8
            r2 = r7
            goto L_0x00bc
        L_0x00b8:
            android.graphics.drawable.Icon r2 = r5.DxDJysLV5r(r2)
        L_0x00bc:
            r4.setLargeIcon(r2)
            android.app.Notification$Builder r2 = r4.setSubText(r7)
            android.app.Notification$Builder r2 = r2.setUsesChronometer(r8)
            int r4 = r1.OooO00o
            r2.setPriority(r4)
            java.util.ArrayList r2 = r1.Wja3o2vx62
            java.util.Iterator r2 = r2.iterator()
        L_0x00d2:
            boolean r4 = r2.hasNext()
            java.lang.String r5 = "android.support.allowGeneratedReplies"
            r6 = 29
            if (r4 == 0) goto L_0x01d0
            java.lang.Object r4 = r2.next()
            oOOO0O0O.o000OOO.OooO00o r4 = (oOOO0O0O.o000OOO.OooO00o) r4
            androidx.core.graphics.drawable.IconCompat r10 = r4.Wja3o2vx62()
            if (r10 == 0) goto L_0x00ed
            android.graphics.drawable.Icon r10 = r10.DxDJysLV5r(r7)
            goto L_0x00ee
        L_0x00ed:
            r10 = r7
        L_0x00ee:
            android.app.Notification$Action$Builder r11 = new android.app.Notification$Action$Builder
            java.lang.CharSequence r12 = r4.DxDJysLV5r
            android.app.PendingIntent r13 = r4.BsUTWEAMAI
            r11.<init>(r10, r12, r13)
            oOOO0O0O.o000OOO.OooOo[] r10 = r4.eyd3OXAZgV()
            if (r10 == 0) goto L_0x0176
            oOOO0O0O.o000OOO.OooOo[] r10 = r4.eyd3OXAZgV()
            if (r10 != 0) goto L_0x0105
            r12 = r7
            goto L_0x016a
        L_0x0105:
            int r12 = r10.length
            android.app.RemoteInput[] r12 = new android.app.RemoteInput[r12]
            r13 = r8
        L_0x0109:
            int r14 = r10.length
            if (r13 >= r14) goto L_0x016a
            r14 = r10[r13]
            android.app.RemoteInput$Builder r15 = new android.app.RemoteInput$Builder
            java.lang.String r8 = r14.cWbN6pumKk()
            r15.<init>(r8)
            java.lang.CharSequence r8 = r14.R7N8DF4OVS()
            android.app.RemoteInput$Builder r8 = r15.setLabel(r8)
            java.lang.CharSequence[] r15 = r14.eyd3OXAZgV()
            android.app.RemoteInput$Builder r8 = r8.setChoices(r15)
            boolean r15 = r14.HISPj7KHQ7()
            android.app.RemoteInput$Builder r8 = r8.setAllowFreeFormInput(r15)
            android.os.Bundle r15 = r14.BsUTWEAMAI()
            android.app.RemoteInput$Builder r8 = r8.addExtras(r15)
            java.util.Set r15 = r14.Wja3o2vx62()
            if (r15 == 0) goto L_0x0154
            java.util.Iterator r15 = r15.iterator()
        L_0x0141:
            boolean r16 = r15.hasNext()
            if (r16 == 0) goto L_0x0154
            java.lang.Object r16 = r15.next()
            r7 = r16
            java.lang.String r7 = (java.lang.String) r7
            r8.setAllowDataType(r7, r9)
            r7 = 0
            goto L_0x0141
        L_0x0154:
            int r7 = android.os.Build.VERSION.SDK_INT
            if (r7 < r6) goto L_0x015f
            int r7 = r14.DxDJysLV5r()
            oOOO0O0O.o000OOO.R7N8DF4OVS.OooO0o(r8, r7)
        L_0x015f:
            android.app.RemoteInput r7 = r8.build()
            r12[r13] = r7
            int r13 = r13 + 1
            r7 = 0
            r8 = 0
            goto L_0x0109
        L_0x016a:
            int r7 = r12.length
            r8 = 0
        L_0x016c:
            if (r8 >= r7) goto L_0x0176
            r10 = r12[r8]
            r11.addRemoteInput(r10)
            int r8 = r8 + 1
            goto L_0x016c
        L_0x0176:
            android.os.Bundle r7 = r4.HISPj7KHQ7
            if (r7 == 0) goto L_0x0180
            android.os.Bundle r8 = new android.os.Bundle
            r8.<init>(r7)
            goto L_0x0185
        L_0x0180:
            android.os.Bundle r8 = new android.os.Bundle
            r8.<init>()
        L_0x0185:
            boolean r7 = r4.HISPj7KHQ7()
            r8.putBoolean(r5, r7)
            int r5 = android.os.Build.VERSION.SDK_INT
            boolean r7 = r4.HISPj7KHQ7()
            r11.setAllowGeneratedReplies(r7)
            java.lang.String r7 = "android.support.action.semanticAction"
            int r10 = r4.DxDJysLV5r()
            r8.putInt(r7, r10)
            int r7 = r4.DxDJysLV5r()
            r11.setSemanticAction(r7)
            if (r5 < r6) goto L_0x01ae
            boolean r6 = r4.R7N8DF4OVS()
            oOOO0O0O.o000OOO.R7N8DF4OVS.OooO0o0(r11, r6)
        L_0x01ae:
            r6 = 31
            if (r5 < r6) goto L_0x01b9
            boolean r5 = r4.BsUTWEAMAI()
            oOOO0O0O.o000OOO.OooO0O0.Wja3o2vx62(r11, r5)
        L_0x01b9:
            java.lang.String r5 = "android.support.action.showsUserInterface"
            boolean r4 = r4.Wja3o2vx62
            r8.putBoolean(r5, r4)
            r11.addExtras(r8)
            android.app.Notification$Builder r4 = r0.mBuilder
            android.app.Notification$Action r5 = r11.build()
            r4.addAction(r5)
            r7 = 0
            r8 = 0
            goto L_0x00d2
        L_0x01d0:
            android.os.Bundle r2 = r1.OooO0o
            if (r2 == 0) goto L_0x01d9
            android.os.Bundle r4 = r0.mExtras
            r4.putAll(r2)
        L_0x01d9:
            android.widget.RemoteViews r2 = r1.OooO
            r0.mContentView = r2
            android.widget.RemoteViews r2 = r1.OooOO0
            r0.mBigContentView = r2
            android.app.Notification$Builder r2 = r0.mBuilder
            boolean r4 = r1.OooO0O0
            r2.setShowWhen(r4)
            android.app.Notification$Builder r2 = r0.mBuilder
            boolean r4 = r1.OooO0Oo
            r2.setLocalOnly(r4)
            android.app.Notification$Builder r2 = r0.mBuilder
            r4 = 0
            r2.setGroup(r4)
            android.app.Notification$Builder r2 = r0.mBuilder
            r2.setSortKey(r4)
            android.app.Notification$Builder r2 = r0.mBuilder
            r4 = 0
            r2.setGroupSummary(r4)
            r0.mGroupAlertBehavior = r4
            android.app.Notification$Builder r2 = r0.mBuilder
            java.lang.String r4 = r1.OooO0o0
            r2.setCategory(r4)
            android.app.Notification$Builder r2 = r0.mBuilder
            int r4 = r1.OooO0oO
            r2.setColor(r4)
            android.app.Notification$Builder r2 = r0.mBuilder
            int r4 = r1.OooO0oo
            r2.setVisibility(r4)
            android.app.Notification$Builder r2 = r0.mBuilder
            r4 = 0
            r2.setPublicVersion(r4)
            android.app.Notification$Builder r2 = r0.mBuilder
            android.net.Uri r4 = r3.sound
            android.media.AudioAttributes r3 = r3.audioAttributes
            r2.setSound(r4, r3)
            java.util.ArrayList r2 = r1.OooOOO
            if (r2 == 0) goto L_0x0246
            boolean r3 = r2.isEmpty()
            if (r3 != 0) goto L_0x0246
            java.util.Iterator r2 = r2.iterator()
        L_0x0234:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x0246
            java.lang.Object r3 = r2.next()
            java.lang.String r3 = (java.lang.String) r3
            android.app.Notification$Builder r4 = r0.mBuilder
            r4.addPerson(r3)
            goto L_0x0234
        L_0x0246:
            r2 = 0
            r0.mHeadsUpContentView = r2
            java.util.ArrayList r2 = r1.DxDJysLV5r
            int r3 = r2.size()
            if (r3 <= 0) goto L_0x038f
            android.os.Bundle r3 = r1.OooO0o
            if (r3 != 0) goto L_0x025c
            android.os.Bundle r3 = new android.os.Bundle
            r3.<init>()
            r1.OooO0o = r3
        L_0x025c:
            android.os.Bundle r3 = r1.OooO0o
            java.lang.String r4 = "android.car.EXTENSIONS"
            android.os.Bundle r3 = r3.getBundle(r4)
            if (r3 != 0) goto L_0x026b
            android.os.Bundle r3 = new android.os.Bundle
            r3.<init>()
        L_0x026b:
            android.os.Bundle r7 = new android.os.Bundle
            r7.<init>(r3)
            android.os.Bundle r8 = new android.os.Bundle
            r8.<init>()
            r9 = 0
        L_0x0276:
            int r10 = r2.size()
            if (r9 >= r10) goto L_0x0370
            java.lang.String r10 = java.lang.Integer.toString(r9)
            java.lang.Object r11 = r2.get(r9)
            oOOO0O0O.o000OOO.OooO00o r11 = (oOOO0O0O.o000OOO.OooO00o) r11
            android.os.Bundle r12 = new android.os.Bundle
            r12.<init>()
            androidx.core.graphics.drawable.IconCompat r13 = r11.Wja3o2vx62()
            if (r13 == 0) goto L_0x0296
            int r13 = r13.Wja3o2vx62()
            goto L_0x0297
        L_0x0296:
            r13 = 0
        L_0x0297:
            java.lang.String r14 = "icon"
            r12.putInt(r14, r13)
            java.lang.String r13 = "title"
            java.lang.CharSequence r14 = r11.DxDJysLV5r
            r12.putCharSequence(r13, r14)
            java.lang.String r13 = "actionIntent"
            android.app.PendingIntent r14 = r11.BsUTWEAMAI
            r12.putParcelable(r13, r14)
            android.os.Bundle r13 = r11.HISPj7KHQ7
            if (r13 == 0) goto L_0x02b4
            android.os.Bundle r14 = new android.os.Bundle
            r14.<init>(r13)
            goto L_0x02b9
        L_0x02b4:
            android.os.Bundle r14 = new android.os.Bundle
            r14.<init>()
        L_0x02b9:
            boolean r13 = r11.HISPj7KHQ7()
            r14.putBoolean(r5, r13)
            java.lang.String r13 = "extras"
            r12.putBundle(r13, r14)
            oOOO0O0O.o000OOO.OooOo[] r14 = r11.eyd3OXAZgV()
            if (r14 != 0) goto L_0x02d2
            r17 = r2
            r18 = r5
            r15 = 0
            goto L_0x034c
        L_0x02d2:
            int r15 = r14.length
            android.os.Bundle[] r15 = new android.os.Bundle[r15]
            r17 = r2
            r6 = 0
        L_0x02d8:
            int r2 = r14.length
            if (r6 >= r2) goto L_0x034a
            r2 = r14[r6]
            r18 = r5
            android.os.Bundle r5 = new android.os.Bundle
            r5.<init>()
            r19 = r14
            java.lang.String r14 = r2.cWbN6pumKk()
            java.lang.String r0 = "resultKey"
            r5.putString(r0, r14)
            java.lang.String r0 = "label"
            java.lang.CharSequence r14 = r2.R7N8DF4OVS()
            r5.putCharSequence(r0, r14)
            java.lang.String r0 = "choices"
            java.lang.CharSequence[] r14 = r2.eyd3OXAZgV()
            r5.putCharSequenceArray(r0, r14)
            java.lang.String r0 = "allowFreeFormInput"
            boolean r14 = r2.HISPj7KHQ7()
            r5.putBoolean(r0, r14)
            android.os.Bundle r0 = r2.BsUTWEAMAI()
            r5.putBundle(r13, r0)
            java.util.Set r0 = r2.Wja3o2vx62()
            if (r0 == 0) goto L_0x033f
            boolean r2 = r0.isEmpty()
            if (r2 != 0) goto L_0x033f
            java.util.ArrayList r2 = new java.util.ArrayList
            int r14 = r0.size()
            r2.<init>(r14)
            java.util.Iterator r0 = r0.iterator()
        L_0x032a:
            boolean r14 = r0.hasNext()
            if (r14 == 0) goto L_0x033a
            java.lang.Object r14 = r0.next()
            java.lang.String r14 = (java.lang.String) r14
            r2.add(r14)
            goto L_0x032a
        L_0x033a:
            java.lang.String r0 = "allowedDataTypes"
            r5.putStringArrayList(r0, r2)
        L_0x033f:
            r15[r6] = r5
            int r6 = r6 + 1
            r0 = r20
            r5 = r18
            r14 = r19
            goto L_0x02d8
        L_0x034a:
            r18 = r5
        L_0x034c:
            java.lang.String r0 = "remoteInputs"
            r12.putParcelableArray(r0, r15)
            java.lang.String r0 = "showsUserInterface"
            boolean r2 = r11.Wja3o2vx62
            r12.putBoolean(r0, r2)
            java.lang.String r0 = "semanticAction"
            int r2 = r11.DxDJysLV5r()
            r12.putInt(r0, r2)
            r8.putBundle(r10, r12)
            int r9 = r9 + 1
            r6 = 29
            r0 = r20
            r2 = r17
            r5 = r18
            goto L_0x0276
        L_0x0370:
            java.lang.String r0 = "invisible_actions"
            r3.putBundle(r0, r8)
            r7.putBundle(r0, r8)
            android.os.Bundle r0 = r1.OooO0o
            if (r0 != 0) goto L_0x0383
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            r1.OooO0o = r0
        L_0x0383:
            android.os.Bundle r0 = r1.OooO0o
            r0.putBundle(r4, r3)
            r0 = r20
            android.os.Bundle r2 = r0.mExtras
            r2.putBundle(r4, r7)
        L_0x038f:
            android.app.Notification$Builder r2 = r0.mBuilder
            android.os.Bundle r3 = r1.OooO0o
            r2.setExtras(r3)
            android.app.Notification$Builder r2 = r0.mBuilder
            r3 = 0
            r2.setRemoteInputHistory(r3)
            android.widget.RemoteViews r2 = r1.OooO
            if (r2 == 0) goto L_0x03a5
            android.app.Notification$Builder r3 = r0.mBuilder
            r3.setCustomContentView(r2)
        L_0x03a5:
            android.widget.RemoteViews r2 = r1.OooOO0
            if (r2 == 0) goto L_0x03ae
            android.app.Notification$Builder r3 = r0.mBuilder
            r3.setCustomBigContentView(r2)
        L_0x03ae:
            android.app.Notification$Builder r2 = r0.mBuilder
            r3 = 0
            r2.setBadgeIconType(r3)
            android.app.Notification$Builder r2 = r0.mBuilder
            r3 = 0
            r2.setSettingsText(r3)
            android.app.Notification$Builder r2 = r0.mBuilder
            r2.setShortcutId(r3)
            android.app.Notification$Builder r2 = r0.mBuilder
            r3 = 0
            r2.setTimeoutAfter(r3)
            android.app.Notification$Builder r2 = r0.mBuilder
            r3 = 0
            r2.setGroupAlertBehavior(r3)
            java.lang.String r2 = r1.OooOO0O
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            if (r2 != 0) goto L_0x03e6
            android.app.Notification$Builder r2 = r0.mBuilder
            r4 = 0
            android.app.Notification$Builder r2 = r2.setSound(r4)
            android.app.Notification$Builder r2 = r2.setDefaults(r3)
            android.app.Notification$Builder r2 = r2.setLights(r3, r3, r3)
            r2.setVibrate(r4)
        L_0x03e6:
            java.util.ArrayList r2 = r1.eyd3OXAZgV
            java.util.Iterator r2 = r2.iterator()
        L_0x03ec:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x0437
            java.lang.Object r3 = r2.next()
            oOOO0O0O.o000OOO.OooOo0O r3 = (oOOO0O0O.o000OOO.C1433OooOo0O) r3
            android.app.Notification$Builder r4 = r0.mBuilder
            r3.getClass()
            android.app.Person$Builder r5 = new android.app.Person$Builder
            r5.<init>()
            java.lang.CharSequence r6 = r3.HISPj7KHQ7
            android.app.Person$Builder r5 = r5.setName(r6)
            androidx.core.graphics.drawable.IconCompat r6 = r3.Wja3o2vx62
            r7 = 0
            if (r6 == 0) goto L_0x0412
            android.graphics.drawable.Icon r6 = r6.DxDJysLV5r(r7)
            goto L_0x0413
        L_0x0412:
            r6 = r7
        L_0x0413:
            android.app.Person$Builder r5 = r5.setIcon(r6)
            java.lang.String r6 = r3.eyd3OXAZgV
            android.app.Person$Builder r5 = r5.setUri(r6)
            java.lang.String r6 = r3.DxDJysLV5r
            android.app.Person$Builder r5 = r5.setKey(r6)
            boolean r6 = r3.BsUTWEAMAI
            android.app.Person$Builder r5 = r5.setBot(r6)
            boolean r3 = r3.R7N8DF4OVS
            android.app.Person$Builder r3 = r5.setImportant(r3)
            android.app.Person r3 = r3.build()
            r4.addPerson(r3)
            goto L_0x03ec
        L_0x0437:
            int r2 = android.os.Build.VERSION.SDK_INT
            r3 = 29
            if (r2 < r3) goto L_0x0449
            android.app.Notification$Builder r2 = r0.mBuilder
            boolean r1 = r1.OooOO0o
            oOOO0O0O.o000OOO.R7N8DF4OVS.OooO0O0(r2, r1)
            android.app.Notification$Builder r1 = r0.mBuilder
            oOOO0O0O.o000OOO.R7N8DF4OVS.OooO0Oo(r1)
        L_0x0449:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o000OOO.OooOOO0.<init>(oOOO0O0O.o000OOO.OooOO0o):void");
    }

    public final Notification HISPj7KHQ7() {
        Bundle extras;
        C0501eyd3OXAZgV eyd3oxazgv = this.mBuilderCompat.OooO0OO;
        if (eyd3oxazgv != null) {
            eyd3oxazgv.cWbN6pumKk(this);
        }
        Notification build = this.mBuilder.build();
        C1427OooOO0o oooOO0o = this.mBuilderCompat;
        RemoteViews remoteViews = oooOO0o.OooO;
        if (remoteViews != null) {
            build.contentView = remoteViews;
        }
        if (eyd3oxazgv != null) {
            oooOO0o.OooO0OO.getClass();
        }
        if (!(eyd3oxazgv == null || (extras = NotificationCompat.getExtras(build)) == null)) {
            eyd3oxazgv.R7N8DF4OVS(extras);
        }
        return build;
    }

    public final Notification.Builder Wja3o2vx62() {
        return this.mBuilder;
    }

    public final Context eyd3OXAZgV() {
        return this.mContext;
    }
}
