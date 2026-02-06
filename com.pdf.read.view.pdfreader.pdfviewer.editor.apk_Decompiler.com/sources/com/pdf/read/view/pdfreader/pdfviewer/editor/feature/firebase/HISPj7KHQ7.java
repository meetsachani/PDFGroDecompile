package com.pdf.read.view.pdfreader.pdfviewer.editor.feature.firebase;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Log;
import com.google.firebase.messaging.RemoteMessage;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.SplashActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.DeviceExtKt;
import kotlin.Pair;
import oOOO0O0O.OooOooO.C0501eyd3OXAZgV;
import oOOO0O0O.o000OOO.C1427OooOO0o;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class HISPj7KHQ7 {
    /* access modifiers changed from: private */
    @NotNull
    public final Context mContext;
    /* access modifiers changed from: private */
    @NotNull
    public final RemoteMessage remoteMessage;

    public HISPj7KHQ7(Context context, RemoteMessage remoteMessage2) {
        C8255OooO0o0.OooOOO0(context, "mContext");
        C8255OooO0o0.OooOOO0(remoteMessage2, "remoteMessage");
        this.mContext = context;
        this.remoteMessage = remoteMessage2;
    }

    public static int DxDJysLV5r(BitmapFactory.Options options, int i, int i2) {
        Pair pair = new Pair(Integer.valueOf(options.outHeight), Integer.valueOf(options.outWidth));
        int intValue = ((Number) pair.component1()).intValue();
        int intValue2 = ((Number) pair.component2()).intValue();
        int i3 = 1;
        if (intValue > i2 || intValue2 > i) {
            int i4 = intValue / 2;
            int i5 = intValue2 / 2;
            while (i4 / i3 >= i2 && i5 / i3 >= i) {
                i3 *= 2;
            }
        }
        return i3;
    }

    public static void R7N8DF4OVS(String str) {
        Log.e("FirebaseNotification", "printLocalData: " + str);
    }

    /* JADX WARNING: type inference failed for: r1v5, types: [oOOO0O0O.OooOooO.eyd3OXAZgV, oOOO0O0O.o000OOO.OooO0o0] */
    public static final void eyd3OXAZgV(HISPj7KHQ7 hISPj7KHQ7, Bitmap bitmap, String str, String str2, String str3, String str4, String str5) {
        Object obj;
        Context context = hISPj7KHQ7.mContext;
        C1427OooOO0o oooOO0o = new C1427OooOO0o(context, C3607eyd3OXAZgV.OooOo0o(R.string.default_notification_channel_id, context));
        oooOO0o.BsUTWEAMAI = C1427OooOO0o.eyd3OXAZgV(str);
        oooOO0o.R7N8DF4OVS = C1427OooOO0o.eyd3OXAZgV(str2);
        oooOO0o.OooOOO0.tickerText = C1427OooOO0o.eyd3OXAZgV(C3607eyd3OXAZgV.OooOo0o(R.string.app_name, hISPj7KHQ7.mContext));
        oooOO0o.DxDJysLV5r(16, true);
        oooOO0o.OooOO0O = C3607eyd3OXAZgV.OooOo0o(R.string.default_notification_channel_id, hISPj7KHQ7.mContext);
        oooOO0o.OooO00o = 0;
        oooOO0o.OooOOO0.icon = 2131231505;
        if (bitmap != null) {
            ? eyd3oxazgv = new C0501eyd3OXAZgV(1, false);
            eyd3oxazgv.OooOo00(bitmap);
            eyd3oxazgv.OooOOoo(bitmap);
            oooOO0o.R7N8DF4OVS(eyd3oxazgv);
        }
        Integer num = null;
        if (DeviceExtKt.SJowARcXwM()) {
            NotificationChannel notificationChannel = new NotificationChannel(C3607eyd3OXAZgV.OooOo0o(R.string.default_notification_channel_id, hISPj7KHQ7.mContext), "1", 4);
            NotificationManager notificationManager = (NotificationManager) hISPj7KHQ7.mContext.getSystemService(NotificationManager.class);
            if (notificationManager != null) {
                notificationManager.createNotificationChannel(notificationChannel);
                obj = notificationManager;
            } else {
                obj = null;
            }
        } else {
            obj = hISPj7KHQ7.mContext.getSystemService("notification");
        }
        NotificationManager notificationManager2 = (NotificationManager) obj;
        Intent intent = new Intent(hISPj7KHQ7.mContext, SplashActivity.class);
        intent.setFlags(603979776);
        if (C3595DxDJysLV5r.OooOOO0(str3) && C3595DxDJysLV5r.OooOOO0(str4)) {
            intent.putExtra(hISPj7KHQ7.mContext.getString(R.string.key_is_from), hISPj7KHQ7.mContext.getString(R.string.key_open_from_notification));
            intent.putExtra(hISPj7KHQ7.mContext.getString(R.string.key_internal_redirection), str3);
            intent.putExtra(hISPj7KHQ7.mContext.getString(R.string.key_internal_external_value), str4);
            intent.putExtra(hISPj7KHQ7.mContext.getString(R.string.key_id), str5);
        }
        intent.putExtra("utm_source", hISPj7KHQ7.remoteMessage.getData().get("utm_source"));
        intent.putExtra("utm_medium", hISPj7KHQ7.remoteMessage.getData().get("utm_medium"));
        intent.putExtra("utm_campaign", hISPj7KHQ7.remoteMessage.getData().get("utm_campaign"));
        Context context2 = hISPj7KHQ7.mContext;
        if (DeviceExtKt.R7N8DF4OVS()) {
            num = 167772160;
        }
        PendingIntent activity = PendingIntent.getActivity(context2, 0, intent, num != null ? num.intValue() : 134217728);
        C8255OooO0o0.OooOO0o(activity, "getActivity(...)");
        oooOO0o.cWbN6pumKk = activity;
        Notification notification = oooOO0o.OooOOO0;
        notification.defaults = -1;
        notification.flags |= 1;
        if (notificationManager2 != null) {
            notificationManager2.notify(4, oooOO0o.Wja3o2vx62());
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x004f  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x007b A[Catch:{ Exception -> 0x004b }] */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0080 A[Catch:{ Exception -> 0x004b }] */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x008a A[Catch:{ Exception -> 0x004b }] */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x008f A[Catch:{ Exception -> 0x004b }] */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00cf A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00d0  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x00dc A[Catch:{ Exception -> 0x0034 }] */
    /* JADX WARNING: Removed duplicated region for block: B:55:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object BsUTWEAMAI(java.lang.String r10, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r11) {
        /*
            r9 = this;
            boolean r0 = r11 instanceof com.pdf.read.view.pdfreader.pdfviewer.editor.feature.firebase.GeneratePictureStyleNotification$makeBitmapFromUrl$1
            if (r0 == 0) goto L_0x0013
            r0 = r11
            com.pdf.read.view.pdfreader.pdfviewer.editor.feature.firebase.GeneratePictureStyleNotification$makeBitmapFromUrl$1 r0 = (com.pdf.read.view.pdfreader.pdfviewer.editor.feature.firebase.GeneratePictureStyleNotification$makeBitmapFromUrl$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.pdf.read.view.pdfreader.pdfviewer.editor.feature.firebase.GeneratePictureStyleNotification$makeBitmapFromUrl$1 r0 = new com.pdf.read.view.pdfreader.pdfviewer.editor.feature.firebase.GeneratePictureStyleNotification$makeBitmapFromUrl$1
            r0.<init>(r9, r11)
        L_0x0018:
            java.lang.Object r11 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L_0x004f
            if (r2 == r5) goto L_0x003f
            if (r2 != r4) goto L_0x0037
            java.lang.Object r10 = r0.L$1
            android.graphics.BitmapFactory$Options r10 = (android.graphics.BitmapFactory.Options) r10
            java.lang.Object r0 = r0.L$0
            com.pdf.read.view.pdfreader.pdfviewer.editor.feature.firebase.HISPj7KHQ7 r0 = (com.pdf.read.view.pdfreader.pdfviewer.editor.feature.firebase.HISPj7KHQ7) r0
            kotlin.Wja3o2vx62.Wja3o2vx62(r11)     // Catch:{ Exception -> 0x0034 }
            goto L_0x00d2
        L_0x0034:
            r10 = move-exception
            goto L_0x00e5
        L_0x0037:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L_0x003f:
            java.lang.Object r10 = r0.L$1
            java.net.URL r10 = (java.net.URL) r10
            java.lang.Object r2 = r0.L$0
            com.pdf.read.view.pdfreader.pdfviewer.editor.feature.firebase.HISPj7KHQ7 r2 = (com.pdf.read.view.pdfreader.pdfviewer.editor.feature.firebase.HISPj7KHQ7) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r11)     // Catch:{ Exception -> 0x004b }
            goto L_0x0077
        L_0x004b:
            r10 = move-exception
            r0 = r2
            goto L_0x00e5
        L_0x004f:
            kotlin.Wja3o2vx62.Wja3o2vx62(r11)
            boolean r11 = oOOO0O0O.o0O000oo.C3595DxDJysLV5r.OooOOO0(r10)     // Catch:{ Exception -> 0x00e3 }
            if (r11 == 0) goto L_0x00fd
            java.net.URL r11 = new java.net.URL     // Catch:{ Exception -> 0x00e3 }
            r11.<init>(r10)     // Catch:{ Exception -> 0x00e3 }
            r0.L$0 = r9     // Catch:{ Exception -> 0x00e3 }
            r0.L$1 = r11     // Catch:{ Exception -> 0x00e3 }
            r0.label = r5     // Catch:{ Exception -> 0x00e3 }
            kotlinx.coroutines.eyd3OXAZgV r10 = oOOO0O0O.oO0oOoO0.C8374OooOooO.Wja3o2vx62()     // Catch:{ Exception -> 0x00e3 }
            com.pdf.read.view.pdfreader.pdfviewer.editor.feature.firebase.GeneratePictureStyleNotification$makeConnectionWith$2 r2 = new com.pdf.read.view.pdfreader.pdfviewer.editor.feature.firebase.GeneratePictureStyleNotification$makeConnectionWith$2     // Catch:{ Exception -> 0x00e3 }
            r2.<init>(r11, r3)     // Catch:{ Exception -> 0x00e3 }
            java.lang.Object r10 = kotlinx.coroutines.HISPj7KHQ7.OooO0Oo(r10, r2, r0)     // Catch:{ Exception -> 0x00e3 }
            if (r10 != r1) goto L_0x0073
            return r1
        L_0x0073:
            r2 = r9
            r8 = r11
            r11 = r10
            r10 = r8
        L_0x0077:
            java.net.HttpURLConnection r11 = (java.net.HttpURLConnection) r11     // Catch:{ Exception -> 0x004b }
            if (r11 == 0) goto L_0x0080
            java.io.InputStream r6 = r11.getInputStream()     // Catch:{ Exception -> 0x004b }
            goto L_0x0081
        L_0x0080:
            r6 = r3
        L_0x0081:
            android.graphics.BitmapFactory$Options r7 = new android.graphics.BitmapFactory$Options     // Catch:{ Exception -> 0x004b }
            r7.<init>()     // Catch:{ Exception -> 0x004b }
            r7.inJustDecodeBounds = r5     // Catch:{ Exception -> 0x004b }
            if (r6 == 0) goto L_0x008d
            android.graphics.BitmapFactory.decodeStream(r6, r3, r7)     // Catch:{ Exception -> 0x004b }
        L_0x008d:
            if (r11 == 0) goto L_0x0092
            r11.disconnect()     // Catch:{ Exception -> 0x004b }
        L_0x0092:
            android.content.Context r11 = r2.mContext     // Catch:{ Exception -> 0x004b }
            android.content.res.Resources r11 = r11.getResources()     // Catch:{ Exception -> 0x004b }
            android.util.DisplayMetrics r11 = r11.getDisplayMetrics()     // Catch:{ Exception -> 0x004b }
            int r5 = r11.widthPixels     // Catch:{ Exception -> 0x004b }
            int r11 = r11.heightPixels     // Catch:{ Exception -> 0x004b }
            float r5 = (float) r5     // Catch:{ Exception -> 0x004b }
            r6 = 1056964608(0x3f000000, float:0.5)
            float r5 = r5 * r6
            int r5 = (int) r5     // Catch:{ Exception -> 0x004b }
            float r11 = (float) r11     // Catch:{ Exception -> 0x004b }
            float r11 = r11 * r6
            int r11 = (int) r11     // Catch:{ Exception -> 0x004b }
            android.graphics.Point r6 = new android.graphics.Point     // Catch:{ Exception -> 0x004b }
            r6.<init>(r5, r11)     // Catch:{ Exception -> 0x004b }
            int r11 = r6.x     // Catch:{ Exception -> 0x004b }
            int r5 = r6.y     // Catch:{ Exception -> 0x004b }
            int r11 = DxDJysLV5r(r7, r11, r5)     // Catch:{ Exception -> 0x004b }
            r7.inSampleSize = r11     // Catch:{ Exception -> 0x004b }
            r11 = 0
            r7.inJustDecodeBounds = r11     // Catch:{ Exception -> 0x004b }
            r0.L$0 = r2     // Catch:{ Exception -> 0x004b }
            r0.L$1 = r7     // Catch:{ Exception -> 0x004b }
            r0.label = r4     // Catch:{ Exception -> 0x004b }
            kotlinx.coroutines.eyd3OXAZgV r11 = oOOO0O0O.oO0oOoO0.C8374OooOooO.Wja3o2vx62()     // Catch:{ Exception -> 0x004b }
            com.pdf.read.view.pdfreader.pdfviewer.editor.feature.firebase.GeneratePictureStyleNotification$makeConnectionWith$2 r4 = new com.pdf.read.view.pdfreader.pdfviewer.editor.feature.firebase.GeneratePictureStyleNotification$makeConnectionWith$2     // Catch:{ Exception -> 0x004b }
            r4.<init>(r10, r3)     // Catch:{ Exception -> 0x004b }
            java.lang.Object r11 = kotlinx.coroutines.HISPj7KHQ7.OooO0Oo(r11, r4, r0)     // Catch:{ Exception -> 0x004b }
            if (r11 != r1) goto L_0x00d0
            return r1
        L_0x00d0:
            r0 = r2
            r10 = r7
        L_0x00d2:
            java.net.HttpURLConnection r11 = (java.net.HttpURLConnection) r11     // Catch:{ Exception -> 0x0034 }
            if (r11 == 0) goto L_0x00fd
            java.io.InputStream r11 = r11.getInputStream()     // Catch:{ Exception -> 0x0034 }
            if (r11 == 0) goto L_0x00fd
            android.graphics.Bitmap r3 = android.graphics.BitmapFactory.decodeStream(r11, r3, r10)     // Catch:{ Exception -> 0x0034 }
            goto L_0x00fd
        L_0x00e1:
            r0 = r9
            goto L_0x00e5
        L_0x00e3:
            r10 = move-exception
            goto L_0x00e1
        L_0x00e5:
            java.lang.String r10 = r10.getMessage()
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r1 = "makeBitmapFromUrl: exception => "
            r11.<init>(r1)
            r11.append(r10)
            java.lang.String r10 = r11.toString()
            r0.getClass()
            R7N8DF4OVS(r10)
        L_0x00fd:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pdf.read.view.pdfreader.pdfviewer.editor.feature.firebase.HISPj7KHQ7.BsUTWEAMAI(java.lang.String, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }
}
