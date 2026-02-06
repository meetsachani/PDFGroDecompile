package com.pdf.read.view.pdfreader.pdfviewer.editor.service;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.ContentResolver;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Environment;
import android.os.FileObserver;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.provider.MediaStore;
import android.util.Log;
import android.widget.RemoteViews;
import com.ironsource.a4;
import com.itextpdf.text.xml.xmp.PdfSchema;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.DefaultRedirectionActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.preferences.PreferenceHolder;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.HISPj7KHQ7;
import kotlin.Unit;
import oOOO0O0O.o000OOO.C1427OooOO0o;
import oOOO0O0O.o00OoOO0.Oooo000;
import oOOO0O0O.oO0Ooo0o.C8010HISPj7KHQ7;
import oOOO0O0O.oO0oO.OyIbF7L6XB;
import oOOO0O0O.oO0oO0.C8179OooO0oO;
import oOOO0O0O.oO0oO0.OooOO0O;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import oOOO0O0O.oO0oOo00.OooOO0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoO0.C8374OooOooO;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class AppMonitorService extends Service {
    @NotNull
    private static final String FILE_MONITOR_CHANNEL_ID = "file_monitor_channel";
    @NotNull
    private static final String FILE_MONITOR_TAG = "AppMonitorService_FileMonitor";
    @NotNull
    private static final List<File> MONITORED_DIRECTORIES = OooOO0O.o00Ooo(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS), Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS));
    @NotNull
    private static final Set<String> MONITORED_EXTENSIONS = C8179OooO0oO.o00000O0(new String[]{PdfSchema.DEFAULT_XPATH_ID, "doc", "docx", "txt", "xlsx", "xls", "ppt", "pptx"});
    public static final /* synthetic */ int o0000OO0 = 0;
    @Nullable
    private AppInstallReceiver appInstallReceiver;
    /* access modifiers changed from: private */
    @NotNull
    public final C8365OooOo0 fileMonitorScope = C6887OooO0oo.HISPj7KHQ7(C8374OooOooO.Wja3o2vx62());
    @NotNull
    private final C8218SJowARcXwM fileNotificationManager$delegate = HISPj7KHQ7.Wja3o2vx62(new Oooo000(this, 19));
    @NotNull
    private final List<FileObserver> fileObservers = new ArrayList();
    /* access modifiers changed from: private */
    @NotNull
    public final Handler mainHandler = new Handler(Looper.getMainLooper());
    @Nullable
    private ContentObserver mediaStoreObserver;
    /* access modifiers changed from: private */
    @NotNull
    public final ConcurrentHashMap<String, Long> recentFiles = new ConcurrentHashMap<>();

    public static final boolean BsUTWEAMAI(AppMonitorService appMonitorService, File file) {
        appMonitorService.getClass();
        if (!file.exists() || file.isDirectory()) {
            return false;
        }
        String lowerCase = OyIbF7L6XB.Oooo0(file).toLowerCase(Locale.ROOT);
        C8255OooO0o0.OooOO0o(lowerCase, "toLowerCase(...)");
        return MONITORED_EXTENSIONS.contains(lowerCase);
    }

    public static final void DxDJysLV5r(AppMonitorService appMonitorService, String str) {
        AppMonitorService appMonitorService2 = appMonitorService;
        String str2 = str;
        appMonitorService.getClass();
        Log.d(FILE_MONITOR_TAG, "New file detected: " + str2);
        if (PreferenceHolder.INSTANCE.isSubscribed(appMonitorService2)) {
            Log.d(FILE_MONITOR_TAG, "User is subscribed, skipping notification");
            return;
        }
        File file = new File(str2);
        if (!file.exists()) {
            Log.w(FILE_MONITOR_TAG, "File no longer exists: " + str2);
            return;
        }
        Class<AppMonitorService> cls = AppMonitorService.class;
        String name = file.getName();
        C8255OooO0o0.OooOO0o(name, "getName(...)");
        if (!C8337OooOOo0.o0ooOOo(name, ".", false)) {
            String absolutePath = file.getAbsolutePath();
            C8255OooO0o0.OooOO0o(absolutePath, "getAbsolutePath(...)");
            if (!OooOO0.o0Oo0oo(absolutePath, "/.", false)) {
                try {
                    Intent intent = new Intent(appMonitorService2, DefaultRedirectionActivity.class);
                    intent.setAction("android.intent.action.CREATE_SHORTCUT");
                    intent.putExtra("KEY_SELECTED_FILE_URI", file.getAbsolutePath());
                    intent.putExtra("KEY_SELECTED_FILE_NAME", file.getName());
                    intent.putExtra("notification_id", file.getAbsolutePath().hashCode());
                    intent.putExtra("is_from_notification", true);
                    intent.setFlags(335544320);
                    PendingIntent activity = PendingIntent.getActivity(appMonitorService2, file.getAbsolutePath().hashCode(), intent, 201326592);
                    RemoteViews remoteViews = new RemoteViews(appMonitorService.getPackageName(), R.layout.notification_pdf_download_big);
                    RemoteViews remoteViews2 = new RemoteViews(appMonitorService.getPackageName(), R.layout.notification_pdf_download_small);
                    remoteViews2.setViewVisibility(R.id.tv_desc, 8);
                    long currentTimeMillis = System.currentTimeMillis() - file.lastModified();
                    long j = currentTimeMillis / ((long) 60000);
                    long j2 = currentTimeMillis / ((long) 3600000);
                    long j3 = currentTimeMillis / ((long) 86400000);
                    String name2 = file.getName();
                    C8255OooO0o0.OooOO0o(name2, "getName(...)");
                    C8255OooO0o0.OooOO0(activity);
                    remoteViews.setTextViewText(R.id.tv_title, name2);
                    remoteViews.setTextViewText(R.id.tv_desc, appMonitorService2.getString(R.string.notisubtext));
                    remoteViews.setOnClickPendingIntent(R.id.notification_pdf_download, activity);
                    String name3 = file.getName();
                    C8255OooO0o0.OooOO0o(name3, "getName(...)");
                    remoteViews2.setTextViewText(R.id.tv_title, name3);
                    remoteViews2.setTextViewText(R.id.tv_desc, appMonitorService2.getString(R.string.notisubtext));
                    remoteViews2.setOnClickPendingIntent(R.id.notification_pdf_download, activity);
                    C1427OooOO0o oooOO0o = new C1427OooOO0o(appMonitorService2, FILE_MONITOR_CHANNEL_ID);
                    Notification notification = oooOO0o.OooOOO0;
                    notification.icon = R.drawable.ic_app_icon;
                    oooOO0o.OooO = remoteViews2;
                    oooOO0o.OooOO0 = remoteViews;
                    oooOO0o.cWbN6pumKk = activity;
                    oooOO0o.DxDJysLV5r(16, true);
                    String absolutePath2 = file.getAbsolutePath();
                    C8255OooO0o0.OooOO0o(absolutePath2, "getAbsolutePath(...)");
                    Intent intent2 = new Intent(appMonitorService2, cls);
                    intent2.setAction("DISMISS_FILE");
                    intent2.putExtra("file_path", absolutePath2);
                    PendingIntent service = PendingIntent.getService(appMonitorService2, absolutePath2.hashCode() + 2, intent2, 201326592);
                    C8255OooO0o0.OooOO0o(service, "getService(...)");
                    notification.deleteIntent = service;
                    oooOO0o.OooO00o = 0;
                    oooOO0o.OooO0o0 = "status";
                    oooOO0o.OooO0oo = 1;
                    oooOO0o.OooO0O0 = false;
                    oooOO0o.HISPj7KHQ7(R.drawable.ic_open, appMonitorService2.getString(R.string.file_monitor_action_open), activity);
                    String string = appMonitorService2.getString(R.string.file_monitor_action_dismiss);
                    Intent intent3 = new Intent(appMonitorService2, cls);
                    intent3.setAction("DISMISS_FILE");
                    intent3.putExtra("file_path", file.getAbsolutePath());
                    Unit unit = Unit.INSTANCE;
                    oooOO0o.HISPj7KHQ7(R.drawable.ic_close, string, PendingIntent.getService(appMonitorService2, file.getAbsolutePath().hashCode() + 1, intent3, 201326592));
                    Notification Wja3o2vx62 = oooOO0o.Wja3o2vx62();
                    C8255OooO0o0.OooOO0o(Wja3o2vx62, "build(...)");
                    ((NotificationManager) appMonitorService2.fileNotificationManager$delegate.getValue()).notify(file.getAbsolutePath().hashCode(), Wja3o2vx62);
                    String name4 = file.getName();
                    Log.d(FILE_MONITOR_TAG, "Custom notification shown for: " + name4);
                } catch (Exception e) {
                    String name5 = file.getName();
                    Log.e(FILE_MONITOR_TAG, "Failed to show custom notification for " + name5, e);
                }
            }
        }
    }

    public final /* bridge */ /* synthetic */ IBinder onBind(Intent intent) {
        return null;
    }

    public final void onCreate() {
        super.onCreate();
        this.appInstallReceiver = new AppInstallReceiver();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
        intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
        intentFilter.addAction("android.intent.action.PACKAGE_CHANGED");
        intentFilter.addAction("android.intent.action.PACKAGE_REPLACED");
        intentFilter.addDataScheme("package");
        registerReceiver(this.appInstallReceiver, intentFilter);
        Log.d(FILE_MONITOR_TAG, "Initializing file monitoring");
        NotificationChannel notificationChannel = new NotificationChannel(FILE_MONITOR_CHANNEL_ID, getString(R.string.file_monitor_service_channel_name), 3);
        notificationChannel.setDescription(getString(R.string.file_monitor_service_channel_description));
        notificationChannel.enableVibration(true);
        notificationChannel.enableLights(true);
        notificationChannel.setShowBadge(true);
        notificationChannel.setLockscreenVisibility(1);
        ((NotificationManager) this.fileNotificationManager$delegate.getValue()).createNotificationChannel(notificationChannel);
        try {
            this.mediaStoreObserver = new HISPj7KHQ7(this, new Handler(Looper.getMainLooper()));
            ContentResolver contentResolver = getContentResolver();
            Uri uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
            ContentObserver contentObserver = this.mediaStoreObserver;
            C8255OooO0o0.OooOO0(contentObserver);
            contentResolver.registerContentObserver(uri, true, contentObserver);
            ContentResolver contentResolver2 = getContentResolver();
            Uri uri2 = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
            ContentObserver contentObserver2 = this.mediaStoreObserver;
            C8255OooO0o0.OooOO0(contentObserver2);
            contentResolver2.registerContentObserver(uri2, true, contentObserver2);
            ContentResolver contentResolver3 = getContentResolver();
            Uri uri3 = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
            ContentObserver contentObserver3 = this.mediaStoreObserver;
            C8255OooO0o0.OooOO0(contentObserver3);
            contentResolver3.registerContentObserver(uri3, true, contentObserver3);
            ContentResolver contentResolver4 = getContentResolver();
            Uri contentUri = MediaStore.Files.getContentUri(a4.e);
            ContentObserver contentObserver4 = this.mediaStoreObserver;
            C8255OooO0o0.OooOO0(contentObserver4);
            contentResolver4.registerContentObserver(contentUri, true, contentObserver4);
            Log.d(FILE_MONITOR_TAG, "MediaStore observer started");
        } catch (Exception e) {
            Log.e(FILE_MONITOR_TAG, "Failed to start MediaStore observer", e);
        }
        for (File file : MONITORED_DIRECTORIES) {
            if (file.exists() && file.isDirectory()) {
                try {
                    C8010HISPj7KHQ7 hISPj7KHQ7 = new C8010HISPj7KHQ7(file, this, file.getAbsolutePath());
                    hISPj7KHQ7.startWatching();
                    this.fileObservers.add(hISPj7KHQ7);
                    String absolutePath = file.getAbsolutePath();
                    Log.d(FILE_MONITOR_TAG, "FileObserver started for: " + absolutePath);
                } catch (Exception e2) {
                    String absolutePath2 = file.getAbsolutePath();
                    Log.e(FILE_MONITOR_TAG, "Failed to start FileObserver for " + absolutePath2, e2);
                }
            }
        }
    }

    public final void onDestroy() {
        super.onDestroy();
        try {
            unregisterReceiver(this.appInstallReceiver);
        } catch (Exception unused) {
        }
        Log.d(FILE_MONITOR_TAG, "Cleaning up file monitoring");
        ContentObserver contentObserver = this.mediaStoreObserver;
        if (contentObserver != null) {
            try {
                getContentResolver().unregisterContentObserver(contentObserver);
                Unit unit = Unit.INSTANCE;
            } catch (Exception e) {
                Log.e(FILE_MONITOR_TAG, "Error unregistering MediaStore observer", e);
            }
        }
        for (FileObserver stopWatching : this.fileObservers) {
            try {
                stopWatching.stopWatching();
            } catch (Exception e2) {
                Log.e(FILE_MONITOR_TAG, "Error stopping FileObserver", e2);
            }
        }
        this.fileObservers.clear();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:?, code lost:
        oOOO0O0O.o000OOO.C1436OooOoO0.HISPj7KHQ7(r2, oOOO0O0O.oO000oO.C7239HISPj7KHQ7.Wja3o2vx62(r2), 0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x005a, code lost:
        stopSelf();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:?, code lost:
        return 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:?, code lost:
        return 1;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:18:0x0052 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int onStartCommand(android.content.Intent r3, int r4, int r5) {
        /*
            r2 = this;
            if (r3 == 0) goto L_0x0007
            java.lang.String r4 = r3.getAction()
            goto L_0x0008
        L_0x0007:
            r4 = 0
        L_0x0008:
            java.lang.String r5 = "DISMISS_FILE"
            boolean r4 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r4, r5)
            if (r4 == 0) goto L_0x003d
            java.lang.String r4 = "file_path"
            java.lang.String r3 = r3.getStringExtra(r4)
            if (r3 == 0) goto L_0x003d
            java.lang.String r4 = "AppMonitorService_FileMonitor"
            java.lang.String r5 = "Notification dismissed for: "
            oOOO0O0O.oO0oO00o.SJowARcXwM r0 = r2.fileNotificationManager$delegate     // Catch:{ Exception -> 0x0033 }
            java.lang.Object r0 = r0.getValue()     // Catch:{ Exception -> 0x0033 }
            android.app.NotificationManager r0 = (android.app.NotificationManager) r0     // Catch:{ Exception -> 0x0033 }
            int r1 = r3.hashCode()     // Catch:{ Exception -> 0x0033 }
            r0.cancel(r1)     // Catch:{ Exception -> 0x0033 }
            java.lang.String r5 = r5.concat(r3)     // Catch:{ Exception -> 0x0033 }
            android.util.Log.d(r4, r5)     // Catch:{ Exception -> 0x0033 }
            goto L_0x003d
        L_0x0033:
            r5 = move-exception
            java.lang.String r0 = "Failed to dismiss notification for: "
            java.lang.String r3 = r0.concat(r3)
            android.util.Log.e(r4, r3, r5)
        L_0x003d:
            r3 = 0
            android.app.Notification r4 = oOOO0O0O.oO000oO.C7239HISPj7KHQ7.HISPj7KHQ7(r2)     // Catch:{ Exception -> 0x0052 }
            int r5 = android.os.Build.VERSION.SDK_INT     // Catch:{ Exception -> 0x0052 }
            r0 = 34
            if (r5 < r0) goto L_0x004e
            r5 = 1073741824(0x40000000, float:2.0)
            oOOO0O0O.o000OOO.C1436OooOoO0.HISPj7KHQ7(r2, r4, r5)     // Catch:{ Exception -> 0x0052 }
            goto L_0x005d
        L_0x004e:
            oOOO0O0O.o000OOO.C1436OooOoO0.HISPj7KHQ7(r2, r4, r3)     // Catch:{ Exception -> 0x0052 }
            goto L_0x005d
        L_0x0052:
            android.app.Notification r4 = oOOO0O0O.oO000oO.C7239HISPj7KHQ7.Wja3o2vx62(r2)     // Catch:{ Exception -> 0x005a }
            oOOO0O0O.o000OOO.C1436OooOoO0.HISPj7KHQ7(r2, r4, r3)     // Catch:{ Exception -> 0x005a }
            goto L_0x005d
        L_0x005a:
            r2.stopSelf()
        L_0x005d:
            r3 = 1
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pdf.read.view.pdfreader.pdfviewer.editor.service.AppMonitorService.onStartCommand(android.content.Intent, int, int):int");
    }

    public final void onTaskRemoved(Intent intent) {
    }
}
