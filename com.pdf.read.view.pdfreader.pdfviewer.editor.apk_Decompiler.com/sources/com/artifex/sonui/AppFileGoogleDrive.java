package com.artifex.sonui;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.os.AsyncTask;
import android.preference.PreferenceManager;
import android.webkit.MimeTypeMap;
import com.artifex.sonui.AppFile;
import com.artifex.sonui.editor.BaseActivity;
import com.artifex.sonui.editor.Utilities;
import com.ping.abis.client.googleapis.extensions.android.gms.auth.GoogleAuthIOException;
import com.ping.abis.client.googleapis.extensions.android.gms.auth.UserRecoverableAuthIOException;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO00O.C7263OooO0Oo;
import oOOO0O0O.oO00O0oO.Wja3o2vx62;
import oOOO0O0O.oO00OO0O.HISPj7KHQ7;

class AppFileGoogleDrive extends AppFile {
    /* access modifiers changed from: private */
    public static Activity o;
    /* access modifiers changed from: private */
    public static final Map<String, String> q;
    private static Object r = null;
    private static String s = null;
    private static HISPj7KHQ7 t;
    /* access modifiers changed from: private */
    public static boolean u;
    private static a v = null;
    /* access modifiers changed from: private */
    public String k;
    /* access modifiers changed from: private */
    public String l;
    /* access modifiers changed from: private */
    public String m;
    /* access modifiers changed from: private */
    public String n;
    /* access modifiers changed from: private */
    public AsyncTask p;

    /* renamed from: com.artifex.sonui.AppFileGoogleDrive$3  reason: invalid class name */
    public static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] a;

        /* renamed from: b  reason: collision with root package name */
        static final /* synthetic */ int[] f3715b;

        /* JADX WARNING: Can't wrap try/catch for region: R(7:0|1|2|3|4|5|(3:7|8|10)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        static {
            /*
                com.ping.abis.client.googleapis.media.MediaHttpUploader$UploadState[] r0 = com.ping.abis.client.googleapis.media.MediaHttpUploader$UploadState.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f3715b = r0
                r1 = 1
                com.ping.abis.client.googleapis.media.MediaHttpUploader$UploadState r2 = com.ping.abis.client.googleapis.media.MediaHttpUploader$UploadState.MEDIA_IN_PROGRESS     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f3715b     // Catch:{ NoSuchFieldError -> 0x001d }
                com.ping.abis.client.googleapis.media.MediaHttpUploader$UploadState r2 = com.ping.abis.client.googleapis.media.MediaHttpUploader$UploadState.MEDIA_COMPLETE     // Catch:{ NoSuchFieldError -> 0x001d }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r3 = 2
                r0[r2] = r3     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                com.ping.abis.client.googleapis.media.MediaHttpDownloader$DownloadState[] r0 = com.ping.abis.client.googleapis.media.MediaHttpDownloader$DownloadState.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                a = r0
                com.ping.abis.client.googleapis.media.MediaHttpDownloader$DownloadState r2 = com.ping.abis.client.googleapis.media.MediaHttpDownloader$DownloadState.MEDIA_COMPLETE     // Catch:{ NoSuchFieldError -> 0x002e }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x002e }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x002e }
            L_0x002e:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.artifex.sonui.AppFileGoogleDrive.AnonymousClass3.<clinit>():void");
        }
    }

    public interface a {
        void a();

        void a(Exception exc);
    }

    static {
        HashMap hashMap = new HashMap();
        q = hashMap;
        hashMap.put("application/vnd.google-apps.document", "docx");
        hashMap.put("application/vnd.google-apps.spreadsheet", "xlsx");
        hashMap.put("application/vnd.google-apps.presentation", "pptx");
        hashMap.put("application/vnd.ms-word.document.macroenabled.12", "docm");
        hashMap.put("application/vnd.openxmlformats-officedocument.wordprocessingml.template", "dotx");
        hashMap.put("application/vnd.ms-word.template.macroenabled.12", "dotm");
        hashMap.put("application/vnd.ms-excel.sheet.macroenabled.12", "xlsm");
        hashMap.put("application/vnd.openxmlformats-officedocument.spreadsheetml.template", "xltx");
        hashMap.put("application/vnd.ms-excel.template.macroenabled.12", "xltm");
        hashMap.put("application/vnd.ms-powerpoint", "pps");
        hashMap.put("application/vnd.ms-powerpoint.presentation.macroenabled.12", "pptm");
        hashMap.put("application/vnd.openxmlformats-officedocument.presentationml.template", "potx");
        hashMap.put("application/vnd.ms-powerpoint.presentation.macroenabled.12", "potm");
        hashMap.put("application/vnd.openxmlformats-officedocument.presentationml.slideshow", "ppsx");
        hashMap.put("application/vnd.ms-powerpoint.slideshow.macroenabled.12", "ppsm");
    }

    public AppFileGoogleDrive() {
        this.a = 2;
    }

    public static String getMimeType(String str) {
        String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(str);
        if (fileExtensionFromUrl != null) {
            return MimeTypeMap.getSingleton().getMimeTypeFromExtension(fileExtensionFromUrl);
        }
        return null;
    }

    private void i(String str) {
        this.a = 2;
        this.f3684b = null;
        this.d = false;
        this.c = null;
        this.g = null;
        this.e = 0;
        this.f = 0;
        this.k = str;
        this.l = null;
        this.m = null;
        this.n = null;
    }

    /* access modifiers changed from: private */
    public String k(String str) {
        return str.equalsIgnoreCase("application/vnd.google-apps.document") ? "application/vnd.openxmlformats-officedocument.wordprocessingml.document" : str.equalsIgnoreCase("application/vnd.google-apps.spreadsheet") ? "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet" : str.equalsIgnoreCase("application/vnd.google-apps.presentation") ? "application/vnd.openxmlformats-officedocument.presentationml.presentation" : str;
    }

    /* access modifiers changed from: private */
    public static void l(String str) {
        Object obj = r;
        s = str;
        Utilities.setStringPreference(obj, "account_name", str);
    }

    public static /* synthetic */ HISPj7KHQ7 o() {
        return null;
    }

    private static String t() {
        String str = s;
        if (str != null) {
            return str;
        }
        String stringPreference = Utilities.getStringPreference(r, "account_name", (String) null);
        s = stringPreference;
        return stringPreference;
    }

    /* access modifiers changed from: private */
    public static boolean u() {
        return false;
    }

    private static void v() {
        u();
        t();
    }

    /* access modifiers changed from: private */
    public static void w() {
        AppFile.f("CONNECTED TO: " + t());
        v.a();
    }

    public void Logout(AppFile.LogoutListener logoutListener) {
        BaseActivity currentActivity = BaseActivity.getCurrentActivity();
        o = currentActivity;
        Context applicationContext = currentActivity.getApplicationContext();
        r = Utilities.getPreferencesObject(applicationContext, PreferenceManager.getDefaultSharedPreferencesName(applicationContext));
        l((String) null);
        logoutListener.a();
    }

    public int c(Context context) {
        String str = this.n;
        return str == null ? Utilities.colorForDocType(context, b()) : Utilities.colorForDocExt(context, str);
    }

    public AppFile child(String str) {
        if (!this.d) {
            return null;
        }
        AppFileGoogleDrive appFileGoogleDrive = new AppFileGoogleDrive();
        appFileGoogleDrive.f3684b = str;
        appFileGoogleDrive.l = this.k;
        appFileGoogleDrive.g = null;
        appFileGoogleDrive.c = null;
        return appFileGoogleDrive;
    }

    public void copyFromRemote(final Context context, final AppFile.AppFileListener appFileListener) {
        a((AppFile.b) new AppFile.b() {
            public void a(int i) {
                if (i == 0) {
                    AppFileGoogleDrive appFileGoogleDrive = AppFileGoogleDrive.this;
                    Context context = context;
                    appFileGoogleDrive.a(context, context.getString(C6676OooO0o.o00Ooo("sodk_editor_downloading")), new AppFile.c() {
                        public void a() {
                            AppFileGoogleDrive.this.p.cancel(true);
                        }
                    }, 1, true);
                    AsyncTask unused = AppFileGoogleDrive.this.p = new AsyncTask<Void, Integer, Void>() {
                        boolean a = false;

                        /* renamed from: a */
                        public Void doInBackground(Void... voidArr) {
                            try {
                                File file = new File(AppFileGoogleDrive.this.a((Context) AppFileGoogleDrive.o, AppFileGoogleDrive.this.f3684b));
                                file.getParentFile().mkdirs();
                                new AppFile.d(AppFileGoogleDrive.this.e, new FileOutputStream(file), new AppFile.d.a() {
                                    public void a(long j, long j2) {
                                        ProgressDialog progressDialog = AppFileGoogleDrive.this.j;
                                        if (progressDialog != null) {
                                            progressDialog.setMax((int) j2);
                                            AppFileGoogleDrive.this.j.setProgress((int) j);
                                        }
                                    }
                                });
                                if (AppFileGoogleDrive.this.m.contains("vnd.google-apps")) {
                                    AppFileGoogleDrive.o();
                                    throw null;
                                }
                                AppFileGoogleDrive.o();
                                throw null;
                            } catch (IOException e) {
                                e.printStackTrace();
                                return null;
                            }
                        }

                        public void onCancelled() {
                            appFileListener.a(AppFile.a.Cancel);
                        }

                        /* renamed from: a */
                        public void onPostExecute(Void voidR) {
                            AppFile.AppFileListener appFileListener;
                            AppFile.a aVar;
                            super.onPostExecute(voidR);
                            AppFileGoogleDrive.this.k();
                            if (this.a) {
                                appFileListener = appFileListener;
                                aVar = AppFile.a.Success;
                            } else {
                                appFileListener = appFileListener;
                                aVar = AppFile.a.Fail;
                            }
                            appFileListener.a(aVar);
                        }

                        /* renamed from: a */
                        public void onProgressUpdate(Integer... numArr) {
                            super.onProgressUpdate(numArr);
                        }
                    }.execute(new Void[0]);
                    return;
                }
                AppFile.f(String.format("AppFileGoogleDrive copyFromRemote connection failed %d", new Object[]{Integer.valueOf(i)}));
                appFileListener.a(AppFile.a.Fail);
            }
        });
    }

    public void copyToRemote(final Context context, final AppFile.AppFileListener appFileListener) {
        a((AppFile.b) new AppFile.b() {
            public void a(int i) {
                if (i == 0) {
                    AppFileGoogleDrive appFileGoogleDrive = AppFileGoogleDrive.this;
                    Context context = context;
                    appFileGoogleDrive.a(context, context.getString(C6676OooO0o.o00Ooo("sodk_editor_uploading")), new AppFile.c() {
                        public void a() {
                            AppFileGoogleDrive.this.p.cancel(true);
                        }
                    }, 1, false);
                    AsyncTask unused = AppFileGoogleDrive.this.p = new AsyncTask<Void, Integer, Void>() {
                        boolean a = false;

                        /* JADX WARNING: type inference failed for: r4v0, types: [oOOO0O0O.oO00OO.BsUTWEAMAI, oOOO0O0O.oO00O.OooO0Oo] */
                        /* renamed from: a */
                        public Void doInBackground(Void... voidArr) {
                            try {
                                File file = new File(AppFileGoogleDrive.this.c);
                                if (file.exists()) {
                                    ArrayList a2 = AppFileGoogleDrive.b(AppFileGoogleDrive.this.l, AppFileGoogleDrive.this.f3684b);
                                    String mimeType = AppFileGoogleDrive.getMimeType(AppFileGoogleDrive.this.c);
                                    String asString = (a2 == null || a2.size() <= 0) ? mimeType : ((ContentValues) a2.get(0)).getAsString("mime");
                                    String d = AppFileGoogleDrive.this.l;
                                    ? oooO0Oo = new C7263OooO0Oo();
                                    oooO0Oo.R7N8DF4OVS(AppFileGoogleDrive.this.f3684b);
                                    oooO0Oo.cWbN6pumKk(Collections.singletonList(d));
                                    oooO0Oo.BsUTWEAMAI(asString);
                                    new Wja3o2vx62(file, mimeType);
                                    AppFileGoogleDrive.o();
                                    throw null;
                                }
                                throw new IOException();
                            } catch (IOException e) {
                                e.printStackTrace();
                                return null;
                            }
                        }

                        public void onCancelled() {
                            appFileListener.a(AppFile.a.Cancel);
                        }

                        /* renamed from: a */
                        public void onPostExecute(Void voidR) {
                            AppFile.AppFileListener appFileListener;
                            AppFile.a aVar;
                            super.onPostExecute(voidR);
                            AppFileGoogleDrive.this.k();
                            if (this.a) {
                                appFileListener = appFileListener;
                                aVar = AppFile.a.Success;
                            } else {
                                appFileListener = appFileListener;
                                aVar = AppFile.a.Fail;
                            }
                            appFileListener.a(aVar);
                        }

                        /* renamed from: a */
                        public void onProgressUpdate(Integer... numArr) {
                            super.onProgressUpdate(numArr);
                        }
                    }.execute(new Void[0]);
                    return;
                }
                AppFile.f(String.format("AppFileGoogleDrive copyToRemote connection failed %d", new Object[]{Integer.valueOf(i)}));
                appFileListener.a(AppFile.a.Fail);
            }
        });
    }

    public void deleteFile(final Context context, final AppFile.AppFileListener appFileListener) {
        a((AppFile.b) new AppFile.b() {
            public void a(int i) {
                if (i == 0) {
                    AppFileGoogleDrive appFileGoogleDrive = AppFileGoogleDrive.this;
                    Context context = context;
                    appFileGoogleDrive.a(context, context.getString(C6676OooO0o.o00Ooo("sodk_editor_deleting")), (AppFile.c) new AppFile.c() {
                        public void a() {
                            AppFileGoogleDrive.this.p.cancel(true);
                        }
                    });
                    AsyncTask unused = AppFileGoogleDrive.this.p = new AsyncTask<Void, Integer, Void>() {
                        boolean a = false;

                        /* renamed from: a */
                        public Void doInBackground(Void... voidArr) {
                            try {
                                AppFileGoogleDrive.o();
                                throw null;
                            } catch (IOException e) {
                                e.printStackTrace();
                                return null;
                            }
                        }

                        public void onCancelled() {
                            appFileListener.a(AppFile.a.Cancel);
                        }

                        /* renamed from: a */
                        public void onPostExecute(Void voidR) {
                            AppFile.AppFileListener appFileListener;
                            AppFile.a aVar;
                            super.onPostExecute(voidR);
                            AppFileGoogleDrive.this.k();
                            if (this.a) {
                                appFileListener = appFileListener;
                                aVar = AppFile.a.Success;
                            } else {
                                appFileListener = appFileListener;
                                aVar = AppFile.a.Fail;
                            }
                            appFileListener.a(aVar);
                        }

                        /* renamed from: a */
                        public void onProgressUpdate(Integer... numArr) {
                            AppFileGoogleDrive.this.j.setProgress(numArr[0].intValue());
                            super.onProgressUpdate(numArr);
                        }
                    }.execute(new Void[0]);
                    return;
                }
                AppFile.f(String.format("AppFileGoogleDrive deleteFile connection failed %d", new Object[]{Integer.valueOf(i)}));
                appFileListener.a(AppFile.a.Fail);
            }
        });
    }

    public AppFile duplicate() {
        AppFileGoogleDrive appFileGoogleDrive = (AppFileGoogleDrive) AppFile.b((AppFile) this);
        appFileGoogleDrive.k = this.k;
        appFileGoogleDrive.l = this.l;
        appFileGoogleDrive.m = this.m;
        appFileGoogleDrive.n = this.n;
        return appFileGoogleDrive;
    }

    public AppFile enumerateDir(AppFile.EnumerateListener enumerateListener) {
        AppFile.i = enumerateListener;
        a((AppFile.b) new AppFile.b() {
            public void a(int i) {
                if (i == 0) {
                    final ArrayList arrayList = new ArrayList();
                    new AsyncTask<Void, String, Void>() {
                        /* renamed from: a */
                        public Void doInBackground(Void... voidArr) {
                            Iterator it2 = AppFileGoogleDrive.j(AppFileGoogleDrive.this.k).iterator();
                            while (it2.hasNext()) {
                                ContentValues contentValues = (ContentValues) it2.next();
                                String asString = contentValues.getAsString("gdid");
                                String asString2 = contentValues.getAsString("name");
                                String asString3 = contentValues.getAsString("mime");
                                String asString4 = contentValues.getAsString("prnt");
                                long j = 0;
                                long longValue = contentValues.getAsLong("size") != null ? contentValues.getAsLong("size").longValue() : 0;
                                boolean a2 = AppFileGoogleDrive.b(contentValues);
                                if (contentValues.getAsLong("date") != null) {
                                    j = contentValues.getAsLong("date").longValue();
                                }
                                AppFileGoogleDrive appFileGoogleDrive = new AppFileGoogleDrive();
                                appFileGoogleDrive.f3684b = asString2;
                                appFileGoogleDrive.d = a2;
                                String unused = appFileGoogleDrive.k = asString;
                                appFileGoogleDrive.e = longValue;
                                appFileGoogleDrive.f = j;
                                String unused2 = appFileGoogleDrive.m = asString3;
                                String unused3 = appFileGoogleDrive.l = asString4;
                                String unused4 = appFileGoogleDrive.n = (String) AppFileGoogleDrive.q.get(asString3);
                                appFileGoogleDrive.g = appFileGoogleDrive.g();
                                arrayList.add(appFileGoogleDrive);
                            }
                            return null;
                        }

                        /* renamed from: a */
                        public void onPostExecute(Void voidR) {
                            super.onPostExecute(voidR);
                            AppFile.EnumerateListener enumerateListener = AppFile.i;
                            if (enumerateListener != null) {
                                enumerateListener.a(arrayList);
                            }
                        }

                        /* renamed from: a */
                        public void onProgressUpdate(String... strArr) {
                            super.onProgressUpdate(strArr);
                        }
                    }.execute(new Void[0]);
                    return;
                }
                AppFile.f(String.format("AppFileGoogleDrive enumerateDir connection failed %d", new Object[]{Integer.valueOf(i)}));
                AppFile.EnumerateListener enumerateListener = AppFile.i;
                if (enumerateListener != null) {
                    enumerateListener.a((ArrayList<AppFile>) null);
                }
            }
        });
        return this;
    }

    public void exists(final AppFile.ExistsListener existsListener) {
        a((AppFile.b) new AppFile.b() {
            public void a(int i) {
                if (i == 0) {
                    new AsyncTask<Void, String, Void>() {
                        boolean a = false;

                        /* renamed from: a */
                        public Void doInBackground(Void... voidArr) {
                            if (AppFileGoogleDrive.b(AppFileGoogleDrive.this.l, AppFileGoogleDrive.this.f3684b).size() <= 0) {
                                return null;
                            }
                            this.a = true;
                            return null;
                        }

                        /* renamed from: a */
                        public void onPostExecute(Void voidR) {
                            super.onPostExecute(voidR);
                            existsListener.a(this.a);
                        }

                        /* renamed from: a */
                        public void onProgressUpdate(String... strArr) {
                            super.onProgressUpdate(strArr);
                        }
                    }.execute(new Void[0]);
                    return;
                }
                AppFile.f(String.format("AppFileGoogleDrive exists connection failed %d", new Object[]{Integer.valueOf(i)}));
                existsListener.a(false);
            }
        });
    }

    public AppFile fromString(String str) {
        AppFileGoogleDrive appFileGoogleDrive = (AppFileGoogleDrive) AppFile.d(str);
        String[] split = str.split("\\|");
        appFileGoogleDrive.k = AppFile.c(split[7]);
        appFileGoogleDrive.l = AppFile.c(split[8]);
        appFileGoogleDrive.m = AppFile.c(split[9]);
        appFileGoogleDrive.n = AppFile.c(split[10]);
        return appFileGoogleDrive;
    }

    public String g() {
        StringBuilder sb;
        StringBuilder sb2;
        StringBuilder sb3;
        String str = "Google Drive/" + this.f3684b;
        if (this.k == null) {
            sb = C2371HISPj7KHQ7.OooOO0o(str, "|null");
        } else {
            sb = C2371HISPj7KHQ7.OooOO0o(str, "|");
            sb.append(this.k);
        }
        String sb4 = sb.toString();
        if (this.l == null) {
            sb2 = C2371HISPj7KHQ7.OooOO0o(sb4, "|null");
        } else {
            sb2 = C2371HISPj7KHQ7.OooOO0o(sb4, "|");
            sb2.append(this.l);
        }
        String sb5 = sb2.toString();
        if (this.f3684b == null) {
            sb3 = C2371HISPj7KHQ7.OooOO0o(sb5, "|null");
        } else {
            sb3 = C2371HISPj7KHQ7.OooOO0o(sb5, "|");
            sb3.append(this.f3684b);
        }
        return sb3.toString();
    }

    public String getDisplayPath() {
        String[] split = this.g.split("\\|");
        return split.length >= 1 ? split[0] : this.f3684b;
    }

    public int getFolderResourceId() {
        return C6676OooO0o.o0OoOo0(this.k.equalsIgnoreCase("root") ? "sodk_icon_cloud_googledrive" : "sodk_editor_icon_folder");
    }

    public boolean isCloud() {
        return true;
    }

    public boolean isSameAs(AppFile appFile) {
        return appFile != null && a() == appFile.a() && this.k.compareTo(((AppFileGoogleDrive) appFile).k) == 0;
    }

    public int j() {
        String str = this.n;
        return str == null ? Utilities.iconForDocType(b()) : Utilities.iconForDocExt(str);
    }

    public void rename(final String str, final Context context, final AppFile.AppFileListener appFileListener) {
        String g = com.artifex.solib.a.g(b());
        String g2 = com.artifex.solib.a.g(str);
        if (g2 == null || g2.isEmpty()) {
            str = C0810OooO0o.OooO0oo(str, ".", g);
            g2 = g;
        }
        if (!g2.equalsIgnoreCase(g)) {
            Utilities.showMessage((Activity) context, context.getString(C6676OooO0o.o00Ooo("sodk_editor_error")), String.format(context.getString(C6676OooO0o.o00Ooo("sodk_editor_cant_change_extension")), new Object[]{g, g2}));
            if (appFileListener != null) {
                appFileListener.a(AppFile.a.Fail);
                return;
            }
            return;
        }
        a((AppFile.b) new AppFile.b() {
            public void a(int i) {
                if (i == 0) {
                    AppFileGoogleDrive appFileGoogleDrive = AppFileGoogleDrive.this;
                    Context context = context;
                    appFileGoogleDrive.a(context, context.getString(C6676OooO0o.o00Ooo("sodk_editor_renaming")), (AppFile.c) new AppFile.c() {
                        public void a() {
                            AppFileGoogleDrive.this.p.cancel(true);
                        }
                    });
                    AsyncTask unused = AppFileGoogleDrive.this.p = new AsyncTask<Void, Integer, Void>() {
                        boolean a = false;

                        /* JADX WARNING: type inference failed for: r0v1, types: [oOOO0O0O.oO00OO.BsUTWEAMAI, oOOO0O0O.oO00O.OooO0Oo] */
                        /* renamed from: a */
                        public Void doInBackground(Void... voidArr) {
                            try {
                                new C7263OooO0Oo().R7N8DF4OVS(str);
                                AppFileGoogleDrive.o();
                                throw null;
                            } catch (IOException e) {
                                e.printStackTrace();
                                return null;
                            }
                        }

                        public void onCancelled() {
                            appFileListener.a(AppFile.a.Cancel);
                        }

                        /* renamed from: a */
                        public void onPostExecute(Void voidR) {
                            AppFile.AppFileListener appFileListener;
                            AppFile.a aVar;
                            super.onPostExecute(voidR);
                            AppFileGoogleDrive.this.k();
                            if (this.a) {
                                appFileListener = appFileListener;
                                aVar = AppFile.a.Success;
                            } else {
                                appFileListener = appFileListener;
                                aVar = AppFile.a.Fail;
                            }
                            appFileListener.a(aVar);
                        }

                        /* renamed from: a */
                        public void onProgressUpdate(Integer... numArr) {
                            AppFileGoogleDrive.this.j.setProgress(numArr[0].intValue());
                            super.onProgressUpdate(numArr);
                        }
                    }.execute(new Void[0]);
                    return;
                }
                AppFile.f(String.format("AppFileGoogleDrive rename connection failed %d", new Object[]{Integer.valueOf(i)}));
                appFileListener.a(AppFile.a.Fail);
            }
        });
    }

    public boolean serviceAvailable() {
        return true;
    }

    public String toString() {
        return C2371HISPj7KHQ7.OooO0oO(C2371HISPj7KHQ7.OooOO0O(C2371HISPj7KHQ7.OooO0oO(C2371HISPj7KHQ7.OooOO0O(C2371HISPj7KHQ7.OooO0oO(C2371HISPj7KHQ7.OooOO0O(C2371HISPj7KHQ7.OooO0oO(C2371HISPj7KHQ7.OooOO0O(AppFile.a((AppFile) this)), AppFile.b(this.k), "|")), AppFile.b(this.l), "|")), AppFile.b(this.m), "|")), AppFile.b(this.n), "|");
    }

    public AppFileGoogleDrive(String str, String str2, boolean z, boolean z2) {
        i(str);
        this.f3684b = str2;
        this.d = z;
        this.h = z2;
    }

    /* access modifiers changed from: private */
    public static ArrayList<ContentValues> j(String str) {
        return b(str, (String) null);
    }

    public String a(Context context, String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(AppFile.a(context));
        String str2 = File.separator;
        sb.append(str2);
        sb.append("GoogleDrive-");
        sb.append(this.l);
        sb.append("-");
        String OooOO0O = C0810OooO0o.OooOO0O(sb, this.k, str2, str);
        if (this.n == null) {
            return OooOO0O;
        }
        StringBuilder OooOO0o = C2371HISPj7KHQ7.OooOO0o(OooOO0O, ".");
        OooOO0o.append(this.n);
        return OooOO0o.toString();
    }

    /* access modifiers changed from: private */
    public static ArrayList<ContentValues> b(String str, String str2) {
        return new ArrayList<>();
    }

    /* access modifiers changed from: private */
    public static void b(Exception exc) {
        if (exc == null) {
            AppFile.f("connFail - UNSPECD 1");
            v.a(exc);
        } else if (exc instanceof UserRecoverableAuthIOException) {
            AppFile.f("connFail - has res");
            o.startActivityForResult(((UserRecoverableAuthIOException) exc).getIntent(), 1002);
        } else {
            if (exc instanceof GoogleAuthIOException) {
                AppFile.f("connFail - SHA1?");
                exc.getMessage();
            } else {
                AppFile.f("connFail - UNSPECD 2");
            }
            v.a(exc);
        }
    }

    /* access modifiers changed from: private */
    public static boolean b(ContentValues contentValues) {
        String asString = contentValues.getAsString("mime");
        return asString != null && asString.equalsIgnoreCase("application/vnd.google-apps.folder");
    }

    public boolean b(Context context) {
        String str;
        if (this.n == null) {
            str = b();
        } else {
            str = b() + "." + this.n;
        }
        return Utilities.isDocTypeSupported(context, str);
    }

    public static void a(int i, int i2, Intent intent) {
        String str;
        if (i == 1001) {
            if (intent != null) {
                if (intent.getStringExtra("authAccount") != null) {
                    l(intent.getStringExtra("authAccount"));
                }
                if (!u()) {
                    str = "act result - NO ACCOUNT";
                } else {
                    u = true;
                    v.a();
                    return;
                }
            } else {
                str = "connFail - UNSPECD 1";
            }
            AppFile.f(str);
            v.a((Exception) null);
        } else if (i == 1002) {
            if (i2 == -1) {
                a((a) new a() {
                    public void a() {
                    }

                    public void a(Exception exc) {
                    }
                });
            } else {
                AppFile.f("act result - NO AUTH");
            }
        }
    }

    private void a(final AppFile.b bVar) {
        o = BaseActivity.getCurrentActivity();
        BaseActivity.setResultHandler(new BaseActivity.ResultHandler() {
            public boolean handle(int i, int i2, Intent intent) {
                if (i != 1001 && i != 1002) {
                    return false;
                }
                AppFileGoogleDrive.a(i, i2, intent);
                return true;
            }
        });
        a((a) new a() {
            public void a() {
                BaseActivity.setResultHandler((BaseActivity.ResultHandler) null);
                bVar.a(0);
            }

            public void a(Exception exc) {
                BaseActivity.setResultHandler((BaseActivity.ResultHandler) null);
                bVar.a(1);
            }
        });
    }

    private static void a(a aVar) {
        v = aVar;
        v();
    }
}
