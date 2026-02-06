package com.artifex.sonui;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.os.AsyncTask;
import com.artifex.sonui.AppFile;
import com.artifex.sonui.editor.BaseActivity;
import com.artifex.sonui.editor.Utilities;
import com.dropbox.core.android.AuthActivity;
import com.dropbox.core.e.g.ad;
import com.dropbox.core.e.g.j;
import com.dropbox.core.h;
import com.google.firebase.sessions.settings.RemoteSettings;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0O0o0O.C3828R7N8DF4OVS;
import oOOO0O0O.o0O0o0O.C3829SJowARcXwM;
import oOOO0O0O.o0O0o0O.C3831cWbN6pumKk;
import oOOO0O0O.o0O0o0O.C3832eyd3OXAZgV;
import oOOO0O0O.o0O0o0oO.C3860HISPj7KHQ7;
import oOOO0O0O.o0O0o0oO.C3862Wja3o2vx62;
import oOOO0O0O.o0O0o0oO.C3864eyd3OXAZgV;
import oOOO0O0O.o0O0oO.C3895OooOoo0;
import oOOO0O0O.o0O0oO.C3909OoooO0O;
import oOOO0O0O.o0ooO00o.C6676OooO0o;

class AppFileDropbox extends AppFile {
    /* access modifiers changed from: private */
    public static Activity k;
    private static AppFile.b p;
    /* access modifiers changed from: private */
    public static C3862Wja3o2vx62 q;
    private static boolean r;
    /* access modifiers changed from: private */
    public static boolean s;
    /* access modifiers changed from: private */
    public String l;
    /* access modifiers changed from: private */
    public String m;
    private String n;
    /* access modifiers changed from: private */
    public AsyncTask o;

    public interface a {
        void a(long j, long j2);
    }

    public AppFileDropbox() {
        this.a = 4;
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [oOOO0O0O.o0O0o0oO.Wja3o2vx62, oOOO0O0O.o0O0o0oO.eyd3OXAZgV] */
    private static void h(String str) {
        if (q == null) {
            C3829SJowARcXwM HISPj7KHQ7 = new C3831cWbN6pumKk().HISPj7KHQ7();
            C3828R7N8DF4OVS r7n8df4ovs = C3828R7N8DF4OVS.HISPj7KHQ7;
            q = new C3864eyd3OXAZgV(new C3860HISPj7KHQ7(HISPj7KHQ7, str));
        }
    }

    private static void i(String str) {
        Utilities.setStringPreference(Utilities.getPreferencesObject(k, "com.artifex.sonui.dropboxintegration"), "access-token", str);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0037, code lost:
        if (r0.equals("") == false) goto L_0x0039;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void q() {
        /*
            boolean r0 = r
            r1 = 2
            r2 = 0
            r3 = 0
            if (r0 == 0) goto L_0x005a
            android.content.Intent r0 = com.dropbox.core.android.AuthActivity.o0000OO0
            if (r0 != 0) goto L_0x000d
        L_0x000b:
            r5 = r3
            goto L_0x0039
        L_0x000d:
            java.lang.String r4 = "ACCESS_TOKEN"
            java.lang.String r4 = r0.getStringExtra(r4)
            java.lang.String r5 = "ACCESS_SECRET"
            java.lang.String r5 = r0.getStringExtra(r5)
            java.lang.String r6 = "UID"
            java.lang.String r0 = r0.getStringExtra(r6)
            if (r4 == 0) goto L_0x000b
            java.lang.String r6 = ""
            boolean r4 = r4.equals(r6)
            if (r4 != 0) goto L_0x000b
            if (r5 == 0) goto L_0x000b
            boolean r4 = r5.equals(r6)
            if (r4 != 0) goto L_0x000b
            if (r0 == 0) goto L_0x000b
            boolean r0 = r0.equals(r6)
            if (r0 != 0) goto L_0x000b
        L_0x0039:
            if (r5 == 0) goto L_0x004d
            boolean r0 = r5.isEmpty()
            if (r0 != 0) goto L_0x004d
            i(r5)
            h(r5)
            com.artifex.sonui.AppFile$b r0 = p
            r0.a(r2)
            goto L_0x0052
        L_0x004d:
            com.artifex.sonui.AppFile$b r0 = p
            r0.a(r1)
        L_0x0052:
            r = r2
            com.artifex.sonui.editor.BaseActivity.setResumeHandler(r3)
            p = r3
            goto L_0x0066
        L_0x005a:
            com.artifex.sonui.editor.BaseActivity.setResumeHandler(r3)
            com.artifex.sonui.AppFile$b r0 = p
            r0.a(r1)
            p = r3
            r = r2
        L_0x0066:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.artifex.sonui.AppFileDropbox.q():void");
    }

    private static String r() {
        return Utilities.getStringPreference(Utilities.getPreferencesObject(k, "com.artifex.sonui.dropboxintegration"), "access-token", (String) null);
    }

    public void Logout(AppFile.LogoutListener logoutListener) {
        k = BaseActivity.getCurrentActivity();
        i((String) null);
        logoutListener.a();
    }

    public AppFile child(String str) {
        if (!this.d) {
            return null;
        }
        AppFileDropbox appFileDropbox = new AppFileDropbox();
        appFileDropbox.f3684b = str;
        appFileDropbox.m = this.l;
        appFileDropbox.g = null;
        appFileDropbox.c = null;
        return appFileDropbox;
    }

    public void copyFromRemote(final Context context, final AppFile.AppFileListener appFileListener) {
        a((AppFile.b) new AppFile.b() {
            public void a(int i) {
                if (i == 0) {
                    AppFileDropbox appFileDropbox = AppFileDropbox.this;
                    Context context = context;
                    appFileDropbox.a(context, context.getString(C6676OooO0o.o00Ooo("sodk_editor_downloading")), new AppFile.c() {
                        public void a() {
                            AppFileDropbox.this.o.cancel(true);
                        }
                    }, 1, true);
                    AsyncTask unused = AppFileDropbox.this.o = new AsyncTask<Void, String, Void>() {
                        boolean a = false;

                        /* renamed from: a */
                        public Void doInBackground(Void... voidArr) {
                            try {
                                String a2 = AppFileDropbox.this.a((Context) AppFileDropbox.k, AppFileDropbox.this.f3684b);
                                File file = new File(a2);
                                file.getParentFile().mkdirs();
                                if (!file.exists()) {
                                    if (!file.createNewFile()) {
                                        throw new IOException("copyFromRemote: can't create file");
                                    }
                                }
                                C3832eyd3OXAZgV R7N8DF4OVS = AppFileDropbox.q.HISPj7KHQ7().R7N8DF4OVS(AppFileDropbox.this.l);
                                R7N8DF4OVS.eyd3OXAZgV(new AppFile.d(((C3895OooOoo0) R7N8DF4OVS.Wja3o2vx62()).OyIbF7L6XB, new FileOutputStream(new File(a2)), new AppFile.d.a() {
                                    public void a(long j, long j2) {
                                        ProgressDialog progressDialog = AppFileDropbox.this.j;
                                        if (progressDialog != null) {
                                            progressDialog.setMax((int) j2);
                                            AppFileDropbox.this.j.setProgress((int) j);
                                        }
                                    }
                                }));
                                AppFileDropbox.this.c = a2;
                                this.a = true;
                                return null;
                            } catch (IOException e) {
                                e = e;
                                e.printStackTrace();
                                return null;
                            } catch (j e2) {
                                e = e2;
                                e.printStackTrace();
                                return null;
                            } catch (h e3) {
                                e = e3;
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
                            AppFileDropbox.this.k();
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
                        public void onProgressUpdate(String... strArr) {
                            super.onProgressUpdate(strArr);
                        }
                    }.execute(new Void[0]);
                    return;
                }
                AppFile.f(C2371HISPj7KHQ7.cWbN6pumKk(i, "copyFromRemote error, code = "));
                AppFileDropbox.this.k();
                appFileListener.a(AppFile.a.Fail);
            }
        });
    }

    public void copyToRemote(final Context context, final AppFile.AppFileListener appFileListener) {
        a((AppFile.b) new AppFile.b() {
            public void a(int i) {
                if (i == 0) {
                    AppFileDropbox appFileDropbox = AppFileDropbox.this;
                    Context context = context;
                    appFileDropbox.a(context, context.getString(C6676OooO0o.o00Ooo("sodk_editor_uploading")), new AppFile.c() {
                        public void a() {
                            AppFileDropbox.this.o.cancel(true);
                        }
                    }, 1, false);
                    AsyncTask unused = AppFileDropbox.this.o = new AsyncTask<Void, Integer, Void>() {
                        boolean a = false;

                        /* renamed from: a */
                        public Void doInBackground(Void... voidArr) {
                            try {
                                if (new File(AppFileDropbox.this.c).exists()) {
                                    ArrayList arrayList = new ArrayList();
                                    AppFileDropbox appFileDropbox = AppFileDropbox.this;
                                    appFileDropbox.a(appFileDropbox.m, AppFileDropbox.this.f3684b, arrayList);
                                    AppFileDropbox.b(AppFileDropbox.q, new File(AppFileDropbox.this.c), AppFileDropbox.this.m + AppFileDropbox.this.f3684b, new a() {
                                        public void a(long j, long j2) {
                                            ProgressDialog progressDialog = AppFileDropbox.this.j;
                                            if (progressDialog != null) {
                                                progressDialog.setMax((int) j2);
                                                AppFileDropbox.this.j.setProgress((int) j);
                                            }
                                        }
                                    });
                                    this.a = true;
                                    return null;
                                }
                                throw new IOException();
                            } catch (IOException e) {
                                e.printStackTrace();
                                return null;
                            }
                        }

                        public void onCancelled() {
                            boolean unused = AppFileDropbox.s = true;
                            appFileListener.a(AppFile.a.Cancel);
                        }

                        /* renamed from: a */
                        public void onPostExecute(Void voidR) {
                            AppFile.AppFileListener appFileListener;
                            AppFile.a aVar;
                            super.onPostExecute(voidR);
                            AppFileDropbox.this.k();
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
                            AppFileDropbox.this.j.setProgress(numArr[0].intValue());
                            super.onProgressUpdate(numArr);
                        }
                    }.execute(new Void[0]);
                    return;
                }
                AppFile.f(String.format("AppFileDropbox copyToRemote connection failed %d", new Object[]{Integer.valueOf(i)}));
                appFileListener.a(AppFile.a.Fail);
            }
        });
    }

    public void deleteFile(final Context context, final AppFile.AppFileListener appFileListener) {
        a((AppFile.b) new AppFile.b() {
            public void a(int i) {
                if (i == 0) {
                    AppFileDropbox appFileDropbox = AppFileDropbox.this;
                    Context context = context;
                    appFileDropbox.a(context, context.getString(C6676OooO0o.o00Ooo("sodk_editor_deleting")), (AppFile.c) new AppFile.c() {
                        public void a() {
                            AppFileDropbox.this.o.cancel(true);
                        }
                    });
                    AsyncTask unused = AppFileDropbox.this.o = new AsyncTask<Void, String, Void>() {
                        boolean a = false;

                        /* renamed from: a */
                        public Void doInBackground(Void... voidArr) {
                            try {
                                AppFileDropbox.q.HISPj7KHQ7().DxDJysLV5r(AppFileDropbox.this.l);
                                this.a = true;
                                return null;
                            } catch (h e) {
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
                            AppFileDropbox.this.k();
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
                        public void onProgressUpdate(String... strArr) {
                            super.onProgressUpdate(strArr);
                        }
                    }.execute(new Void[0]);
                    return;
                }
                AppFile.f(C2371HISPj7KHQ7.cWbN6pumKk(i, "deleteFile error, code = "));
                AppFileDropbox.this.k();
                appFileListener.a(AppFile.a.Fail);
            }
        });
    }

    public AppFile duplicate() {
        AppFileDropbox appFileDropbox = (AppFileDropbox) AppFile.b((AppFile) this);
        appFileDropbox.l = this.l;
        appFileDropbox.m = this.m;
        appFileDropbox.n = this.n;
        return appFileDropbox;
    }

    public AppFile enumerateDir(AppFile.EnumerateListener enumerateListener) {
        AppFile.i = enumerateListener;
        a((AppFile.b) new AppFile.b() {
            public void a(int i) {
                final ArrayList arrayList = new ArrayList();
                if (i == 0) {
                    new AsyncTask<Void, String, Void>() {
                        boolean a = false;

                        /* renamed from: a */
                        public Void doInBackground(Void... voidArr) {
                            AppFileDropbox appFileDropbox = AppFileDropbox.this;
                            appFileDropbox.a(appFileDropbox.l, (String) null, arrayList);
                            this.a = true;
                            return null;
                        }

                        /* renamed from: a */
                        public void onPostExecute(Void voidR) {
                            AppFile.EnumerateListener enumerateListener;
                            ArrayList arrayList;
                            super.onPostExecute(voidR);
                            if (!this.a) {
                                enumerateListener = AppFile.i;
                                if (enumerateListener != null) {
                                    arrayList = null;
                                } else {
                                    return;
                                }
                            } else {
                                enumerateListener = AppFile.i;
                                if (enumerateListener != null) {
                                    arrayList = arrayList;
                                } else {
                                    return;
                                }
                            }
                            enumerateListener.a(arrayList);
                        }

                        /* renamed from: a */
                        public void onProgressUpdate(String... strArr) {
                            super.onProgressUpdate(strArr);
                        }
                    }.execute(new Void[0]);
                    return;
                }
                AppFile.f(C2371HISPj7KHQ7.cWbN6pumKk(i, "enumerateDir error, code = "));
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
                            try {
                                if (AppFileDropbox.q.HISPj7KHQ7().cWbN6pumKk(AppFileDropbox.this.m + AppFileDropbox.this.f3684b) == null) {
                                    return null;
                                }
                                this.a = true;
                                return null;
                            } catch (h e) {
                                e.printStackTrace();
                                return null;
                            }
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
                AppFile.f(C2371HISPj7KHQ7.cWbN6pumKk(i, "exists error, code = "));
                existsListener.a(false);
            }
        });
    }

    public AppFile fromString(String str) {
        AppFileDropbox appFileDropbox = (AppFileDropbox) AppFile.d(str);
        String[] split = str.split("\\|");
        appFileDropbox.l = AppFile.c(split[7]);
        appFileDropbox.m = AppFile.c(split[8]);
        appFileDropbox.n = AppFile.c(split[9]);
        return appFileDropbox;
    }

    public String g() {
        StringBuilder sb;
        StringBuilder sb2;
        StringBuilder sb3;
        String str = "Dropbox/" + this.f3684b;
        if (this.l == null) {
            sb = C2371HISPj7KHQ7.OooOO0o(str, "|null");
        } else {
            sb = C2371HISPj7KHQ7.OooOO0o(str, "|");
            sb.append(this.l);
        }
        String sb4 = sb.toString();
        if (this.m == null) {
            sb2 = C2371HISPj7KHQ7.OooOO0o(sb4, "|null");
        } else {
            sb2 = C2371HISPj7KHQ7.OooOO0o(sb4, "|");
            sb2.append(this.m);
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
        return C6676OooO0o.o0OoOo0(this.l.equalsIgnoreCase(RemoteSettings.FORWARD_SLASH_STRING) ? "sodk_icon_cloud_dropbox" : "sodk_editor_icon_folder");
    }

    public boolean isCloud() {
        return true;
    }

    public boolean isSameAs(AppFile appFile) {
        return appFile != null && a() == appFile.a() && this.l.compareTo(((AppFileDropbox) appFile).l) == 0;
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
                    AppFileDropbox appFileDropbox = AppFileDropbox.this;
                    Context context = context;
                    appFileDropbox.a(context, context.getString(C6676OooO0o.o00Ooo("sodk_editor_renaming")), (AppFile.c) new AppFile.c() {
                        public void a() {
                            AppFileDropbox.this.o.cancel(true);
                        }
                    });
                    AsyncTask unused = AppFileDropbox.this.o = new AsyncTask<Void, String, Void>() {
                        boolean a = false;

                        /* renamed from: a */
                        public Void doInBackground(Void... voidArr) {
                            try {
                                AppFileDropbox.q.HISPj7KHQ7().BsUTWEAMAI(AppFileDropbox.this.l, AppFileDropbox.this.m + str);
                                this.a = true;
                                return null;
                            } catch (ad | h e) {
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
                            AppFileDropbox.this.k();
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
                        public void onProgressUpdate(String... strArr) {
                            super.onProgressUpdate(strArr);
                        }
                    }.execute(new Void[0]);
                    return;
                }
                AppFile.f(C2371HISPj7KHQ7.cWbN6pumKk(i, "rename error, code = "));
                AppFileDropbox.this.k();
                appFileListener.a(AppFile.a.Fail);
            }
        });
    }

    public boolean serviceAvailable() {
        return true;
    }

    public String toString() {
        return C2371HISPj7KHQ7.OooO0oO(C2371HISPj7KHQ7.OooOO0O(C2371HISPj7KHQ7.OooO0oO(C2371HISPj7KHQ7.OooOO0O(C2371HISPj7KHQ7.OooO0oO(C2371HISPj7KHQ7.OooOO0O(AppFile.a((AppFile) this)), AppFile.b(this.l), "|")), AppFile.b(this.m), "|")), AppFile.b(this.n), "|");
    }

    public AppFileDropbox(String str, String str2, boolean z, boolean z2) {
        this.a = 4;
        g(str);
        this.f3684b = str2;
        this.d = z;
        this.h = z2;
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:100:0x015b, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:101:0x015d, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:102:0x015e, code lost:
        r2 = r29;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:103:0x0161, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:104:0x0162, code lost:
        r18 = r6;
        r2 = r7;
        r19 = r8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:105:0x0167, code lost:
        r6 = r18;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:106:0x016b, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:107:0x016c, code lost:
        r18 = r6;
        r2 = r7;
        r19 = r8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:108:0x0171, code lost:
        r4 = r16;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:110:0x0176, code lost:
        r18 = r6;
        r2 = r7;
        r19 = r8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:113:0x0182, code lost:
        throw new java.lang.IllegalArgumentException("String 'path' does not match pattern");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:114:0x0183, code lost:
        r18 = r6;
        r2 = r7;
        r19 = r8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:115:0x018f, code lost:
        throw new java.lang.IllegalArgumentException("Required value for 'path' is null");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:116:0x0190, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:124:0x01a3, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:125:0x01a4, code lost:
        r4 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:127:?, code lost:
        r2.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:128:0x01a9, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:131:?, code lost:
        r3.addSuppressed(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:133:0x01af, code lost:
        r0 = move-exception;
        r0 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:134:0x01b1, code lost:
        r0 = move-exception;
        r0 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:135:0x01b4, code lost:
        r0 = move-exception;
        r0 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:136:0x01b6, code lost:
        r0 = move-exception;
        r0 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:142:0x01cb, code lost:
        java.lang.System.err.println("Error reading from file \"" + r1 + "\": " + r0.getMessage());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:143:0x01ea, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:144:0x01eb, code lost:
        java.lang.System.err.println("Error uploading to Dropbox: " + r0.getMessage());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:145:0x0200, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:151:0x0216, code lost:
        r2 = r0.a.SJowARcXwM();
        r0 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:152:0x021d, code lost:
        java.lang.System.err.println("Error uploading to Dropbox: " + r0.getMessage());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:153:0x0232, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:157:0x023c, code lost:
        r2 = r0.a;
        r0 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:158:0x023e, code lost:
        r4 = r2.BsUTWEAMAI().HISPj7KHQ7;
        r3 = r6;
        r0 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:160:0x0248, code lost:
        java.lang.System.err.println("Error uploading to Dropbox: " + r0.getMessage());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:161:0x025d, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0072, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0075, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0078, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0079, code lost:
        r3 = r6;
        r0 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x007e, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x007f, code lost:
        r3 = r6;
        r0 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x0084, code lost:
        r0 = move-exception;
        r0 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x0085, code lost:
        r3 = r6;
        r0 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x008a, code lost:
        r0 = move-exception;
        r0 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x00c2, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x00c3, code lost:
        r4 = r3;
        r0 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x00c5, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x00c6, code lost:
        r4 = r3;
        r0 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:0x00dd, code lost:
        if (r10 == null) goto L_0x0183;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:0x00e5, code lost:
        if (java.util.regex.Pattern.matches("(/(.|[\\r\\n])*)|(ns:[0-9]+(/.*)?)|(id:.*)", r10) == false) goto L_0x0176;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:75:0x00e7, code lost:
        r2 = oOOO0O0O.o0O0oO.C3885OooOOo.Wja3o2vx62;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:76:0x00e9, code lost:
        if (r2 == null) goto L_0x00ee;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:0x00eb, code lost:
        r18 = r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:0x00ee, code lost:
        r2 = oOOO0O0O.o0O0oO.C3885OooOOo.HISPj7KHQ7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:83:0x0102, code lost:
        r2 = r2;
        r26 = r4;
        r4 = r18;
        r28 = r2;
        r18 = r6;
        r29 = r7;
        r19 = r8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:85:?, code lost:
        r2 = new oOOO0O0O.o0O0oO.C3913Wja3o2vx62(r32, r4, false, oOOO0O0O.o00O0O.SJowARcXwM.cWbN6pumKk(new java.util.Date(r31.lastModified())), false, (java.util.List) null, false);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:86:0x0130, code lost:
        r2 = r29;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:88:?, code lost:
        java.lang.System.out.println(((oOOO0O0O.o0O0oO.C3895OooOoo0) r30.HISPj7KHQ7().eyd3OXAZgV(r0, r28).DxDJysLV5r(r2, r26)).Wja3o2vx62());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:90:?, code lost:
        r2.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:91:0x0146, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:92:0x0147, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:93:0x0148, code lost:
        r6 = r18;
        r0 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:94:0x014c, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:95:0x014d, code lost:
        r6 = r18;
        r0 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:96:0x0151, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:97:0x0152, code lost:
        r6 = r18;
        r0 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:98:0x0156, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:99:0x0157, code lost:
        r6 = r18;
        r0 = r0;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Removed duplicated region for block: B:151:0x0216  */
    /* JADX WARNING: Removed duplicated region for block: B:152:0x021d  */
    /* JADX WARNING: Removed duplicated region for block: B:157:0x023c  */
    /* JADX WARNING: Removed duplicated region for block: B:174:0x0248 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0072 A[ExcHandler: IOException (r0v24 'e' java.io.IOException A[CUSTOM_DECLARE]), Splitter:B:10:0x0040] */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0075 A[ExcHandler: h (r0v21 'e' com.dropbox.core.h A[CUSTOM_DECLARE]), Splitter:B:10:0x0040] */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0078 A[ExcHandler: an (r0v70 'e' com.dropbox.core.e.g.an A[CUSTOM_DECLARE]), Splitter:B:25:0x006e] */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x007e A[ExcHandler: aq (r0v69 'e' com.dropbox.core.e.g.aq A[CUSTOM_DECLARE]), Splitter:B:25:0x006e] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void b(oOOO0O0O.o0O0o0oO.C3862Wja3o2vx62 r30, java.io.File r31, java.lang.String r32, com.artifex.sonui.AppFileDropbox.a r33) {
        /*
            r1 = r31
            r10 = r32
            r11 = r33
            java.lang.String r12 = "Error uploading to Dropbox: "
            r0 = 0
            s = r0
            long r13 = r31.length()
            r2 = 5242880(0x500000, double:2.590327E-317)
            int r2 = (r13 > r2 ? 1 : (r13 == r2 ? 0 : -1))
            if (r2 >= 0) goto L_0x001c
            r2 = 5
            long r2 = r13 / r2
        L_0x001a:
            r8 = r2
            goto L_0x0020
        L_0x001c:
            r2 = 1048576(0x100000, double:5.180654E-318)
            goto L_0x001a
        L_0x0020:
            r2 = 0
            r3 = 0
            r15 = r0
            r4 = r3
            r3 = r2
        L_0x0026:
            r0 = 5
            if (r15 >= r0) goto L_0x0270
            if (r15 <= 0) goto L_0x0040
            java.io.PrintStream r2 = java.lang.System.out
            int r6 = r15 + 1
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object[] r0 = new java.lang.Object[]{r6, r0}
            java.lang.String r6 = "Retrying chunked upload (%d / %d attempts)\n"
            r2.printf(r6, r0)
        L_0x0040:
            java.io.FileInputStream r7 = new java.io.FileInputStream     // Catch:{ u -> 0x01c8, q -> 0x01c5, aq -> 0x01c2, an -> 0x01bf, h -> 0x0075, IOException -> 0x0072 }
            r7.<init>(r1)     // Catch:{ u -> 0x01c8, q -> 0x01c5, aq -> 0x01c2, an -> 0x01bf, h -> 0x0075, IOException -> 0x0072 }
            r7.skip(r4)     // Catch:{ all -> 0x0199 }
            if (r3 != 0) goto L_0x005e
            oOOO0O0O.o0O0oO.OooOOoo r0 = r30.HISPj7KHQ7()     // Catch:{ all -> 0x0060 }
            oOOO0O0O.o0O0oO.OooO0OO r0 = r0.HISPj7KHQ7()     // Catch:{ all -> 0x0060 }
            java.lang.Object r0 = r0.DxDJysLV5r(r7, r8)     // Catch:{ all -> 0x0060 }
            oOOO0O0O.o0O0oO.OooOO0o r0 = (oOOO0O0O.o0O0oO.C3883OooOO0o) r0     // Catch:{ all -> 0x0060 }
            java.lang.String r3 = r0.HISPj7KHQ7     // Catch:{ all -> 0x0060 }
            long r4 = r4 + r8
            r11.a(r4, r13)     // Catch:{ all -> 0x0060 }
        L_0x005e:
            r6 = r3
            goto L_0x0063
        L_0x0060:
            r0 = move-exception
            goto L_0x00d4
        L_0x0063:
            boolean r0 = s     // Catch:{ all -> 0x0192 }
            java.lang.String r2 = "uploading to Dropbox was cancelled."
            if (r0 == 0) goto L_0x0093
            java.io.PrintStream r0 = java.lang.System.err     // Catch:{ all -> 0x0090 }
            r0.println(r2)     // Catch:{ all -> 0x0090 }
            r7.close()     // Catch:{ u -> 0x008a, q -> 0x0084, aq -> 0x007e, an -> 0x0078, h -> 0x0075, IOException -> 0x0072 }
            return
        L_0x0072:
            r0 = move-exception
            goto L_0x01cb
        L_0x0075:
            r0 = move-exception
            goto L_0x01eb
        L_0x0078:
            r0 = move-exception
            r3 = r6
        L_0x007a:
            r19 = r8
            goto L_0x0201
        L_0x007e:
            r0 = move-exception
            r3 = r6
        L_0x0080:
            r19 = r8
            goto L_0x0233
        L_0x0084:
            r0 = move-exception
        L_0x0085:
            r3 = r6
        L_0x0086:
            r19 = r8
            goto L_0x0246
        L_0x008a:
            r0 = move-exception
        L_0x008b:
            r3 = r6
        L_0x008c:
            r19 = r8
            goto L_0x025e
        L_0x0090:
            r0 = move-exception
        L_0x0091:
            r3 = r6
            goto L_0x00d4
        L_0x0093:
            oOOO0O0O.o0O0oO.OooO0Oo r0 = new oOOO0O0O.o0O0oO.OooO0Oo     // Catch:{ all -> 0x0192 }
            r0.<init>(r6, r4)     // Catch:{ all -> 0x0192 }
            r16 = r4
        L_0x009a:
            long r4 = r13 - r16
            int r3 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
            if (r3 <= 0) goto L_0x00dd
            oOOO0O0O.o0O0oO.OooOOoo r3 = r30.HISPj7KHQ7()     // Catch:{ all -> 0x00d2 }
            oOOO0O0O.o0O0oO.OooO0OO r0 = r3.Wja3o2vx62(r0)     // Catch:{ all -> 0x00d2 }
            r0.DxDJysLV5r(r7, r8)     // Catch:{ all -> 0x00d2 }
            long r3 = r16 + r8
            r11.a(r3, r13)     // Catch:{ all -> 0x00c8 }
            oOOO0O0O.o0O0oO.OooO0Oo r0 = new oOOO0O0O.o0O0oO.OooO0Oo     // Catch:{ all -> 0x00c8 }
            r0.<init>(r6, r3)     // Catch:{ all -> 0x00c8 }
            boolean r5 = s     // Catch:{ all -> 0x00c8 }
            if (r5 == 0) goto L_0x00cb
            java.io.PrintStream r0 = java.lang.System.err     // Catch:{ all -> 0x00c8 }
            r0.println(r2)     // Catch:{ all -> 0x00c8 }
            r7.close()     // Catch:{ u -> 0x00c5, q -> 0x00c2, aq -> 0x007e, an -> 0x0078, h -> 0x0075, IOException -> 0x0072 }
            return
        L_0x00c2:
            r0 = move-exception
            r4 = r3
            goto L_0x0085
        L_0x00c5:
            r0 = move-exception
            r4 = r3
            goto L_0x008b
        L_0x00c8:
            r0 = move-exception
            r4 = r3
            goto L_0x0091
        L_0x00cb:
            r16 = r3
            goto L_0x009a
        L_0x00ce:
            r3 = r6
            r4 = r16
            goto L_0x00d4
        L_0x00d2:
            r0 = move-exception
            goto L_0x00ce
        L_0x00d4:
            r6 = r3
            r16 = r4
            r2 = r7
            r19 = r8
        L_0x00da:
            r3 = r0
            goto L_0x01a2
        L_0x00dd:
            if (r10 == 0) goto L_0x0183
            java.lang.String r2 = "(/(.|[\\r\\n])*)|(ns:[0-9]+(/.*)?)|(id:.*)"
            boolean r2 = java.util.regex.Pattern.matches(r2, r10)     // Catch:{ all -> 0x016b }
            if (r2 == 0) goto L_0x0176
            oOOO0O0O.o0O0oO.OooOOo r2 = oOOO0O0O.o0O0oO.C3885OooOOo.Wja3o2vx62     // Catch:{ all -> 0x016b }
            if (r2 == 0) goto L_0x00ee
        L_0x00eb:
            r18 = r2
            goto L_0x00f1
        L_0x00ee:
            oOOO0O0O.o0O0oO.OooOOo r2 = oOOO0O0O.o0O0oO.C3885OooOOo.HISPj7KHQ7     // Catch:{ all -> 0x016b }
            goto L_0x00eb
        L_0x00f1:
            java.util.Date r2 = new java.util.Date     // Catch:{ all -> 0x016b }
            r19 = r4
            long r3 = r31.lastModified()     // Catch:{ all -> 0x0161 }
            r2.<init>(r3)     // Catch:{ all -> 0x0161 }
            java.util.Date r21 = oOOO0O0O.o00O0O.SJowARcXwM.cWbN6pumKk(r2)     // Catch:{ all -> 0x0161 }
            oOOO0O0O.o0O0oO.Wja3o2vx62 r5 = new oOOO0O0O.o0O0oO.Wja3o2vx62     // Catch:{ all -> 0x0161 }
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r2 = r5
            r3 = r32
            r26 = r19
            r4 = r18
            r28 = r5
            r5 = r24
            r18 = r6
            r6 = r21
            r29 = r7
            r7 = r25
            r19 = r8
            r8 = r22
            r9 = r23
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)     // Catch:{ all -> 0x015d }
            oOOO0O0O.o0O0oO.OooOOoo r2 = r30.HISPj7KHQ7()     // Catch:{ all -> 0x015d }
            r3 = r28
            oOOO0O0O.o0O0oO.OooO0OO r0 = r2.eyd3OXAZgV(r0, r3)     // Catch:{ all -> 0x015d }
            r3 = r26
            r2 = r29
            java.lang.Object r0 = r0.DxDJysLV5r(r2, r3)     // Catch:{ all -> 0x015b }
            oOOO0O0O.o0O0oO.OooOoo0 r0 = (oOOO0O0O.o0O0oO.C3895OooOoo0) r0     // Catch:{ all -> 0x015b }
            java.io.PrintStream r3 = java.lang.System.out     // Catch:{ all -> 0x015b }
            java.lang.String r0 = r0.Wja3o2vx62()     // Catch:{ all -> 0x015b }
            r3.println(r0)     // Catch:{ all -> 0x015b }
            r2.close()     // Catch:{ u -> 0x0156, q -> 0x0151, aq -> 0x014c, an -> 0x0147, h -> 0x0075, IOException -> 0x0072 }
            return
        L_0x0147:
            r0 = move-exception
            r6 = r18
            goto L_0x0202
        L_0x014c:
            r0 = move-exception
            r6 = r18
            goto L_0x0234
        L_0x0151:
            r0 = move-exception
            r6 = r18
            goto L_0x01b9
        L_0x0156:
            r0 = move-exception
            r6 = r18
            goto L_0x0261
        L_0x015b:
            r0 = move-exception
            goto L_0x0167
        L_0x015d:
            r0 = move-exception
            r2 = r29
            goto L_0x0167
        L_0x0161:
            r0 = move-exception
            r18 = r6
            r2 = r7
            r19 = r8
        L_0x0167:
            r6 = r18
            goto L_0x00da
        L_0x016b:
            r0 = move-exception
            r18 = r6
            r2 = r7
            r19 = r8
        L_0x0171:
            r4 = r16
        L_0x0173:
            r3 = r18
            goto L_0x019d
        L_0x0176:
            r18 = r6
            r2 = r7
            r19 = r8
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException     // Catch:{ all -> 0x0190 }
            java.lang.String r3 = "String 'path' does not match pattern"
            r0.<init>(r3)     // Catch:{ all -> 0x0190 }
            throw r0     // Catch:{ all -> 0x0190 }
        L_0x0183:
            r18 = r6
            r2 = r7
            r19 = r8
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException     // Catch:{ all -> 0x0190 }
            java.lang.String r3 = "Required value for 'path' is null"
            r0.<init>(r3)     // Catch:{ all -> 0x0190 }
            throw r0     // Catch:{ all -> 0x0190 }
        L_0x0190:
            r0 = move-exception
            goto L_0x0171
        L_0x0192:
            r0 = move-exception
            r18 = r6
            r2 = r7
            r19 = r8
            goto L_0x0173
        L_0x0199:
            r0 = move-exception
            r2 = r7
            r19 = r8
        L_0x019d:
            r6 = r3
            r16 = r4
            goto L_0x00da
        L_0x01a2:
            throw r3     // Catch:{ all -> 0x01a3 }
        L_0x01a3:
            r0 = move-exception
            r4 = r0
            r2.close()     // Catch:{ all -> 0x01a9 }
            goto L_0x01ae
        L_0x01a9:
            r0 = move-exception
            r2 = r0
            r3.addSuppressed(r2)     // Catch:{ u -> 0x01b6, q -> 0x01b4, aq -> 0x01b1, an -> 0x01af, h -> 0x0075, IOException -> 0x0072 }
        L_0x01ae:
            throw r4     // Catch:{ u -> 0x01b6, q -> 0x01b4, aq -> 0x01b1, an -> 0x01af, h -> 0x0075, IOException -> 0x0072 }
        L_0x01af:
            r0 = move-exception
            goto L_0x0202
        L_0x01b1:
            r0 = move-exception
            goto L_0x0234
        L_0x01b4:
            r0 = move-exception
            goto L_0x01b9
        L_0x01b6:
            r0 = move-exception
            goto L_0x0261
        L_0x01b9:
            r2 = r0
            r3 = r6
            r4 = r16
            goto L_0x026a
        L_0x01bf:
            r0 = move-exception
            goto L_0x007a
        L_0x01c2:
            r0 = move-exception
            goto L_0x0080
        L_0x01c5:
            r0 = move-exception
            goto L_0x0086
        L_0x01c8:
            r0 = move-exception
            goto L_0x008c
        L_0x01cb:
            java.io.PrintStream r2 = java.lang.System.err
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Error reading from file \""
            r3.<init>(r4)
            r3.append(r1)
            java.lang.String r1 = "\": "
            r3.append(r1)
            java.lang.String r0 = r0.getMessage()
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            r2.println(r0)
            return
        L_0x01eb:
            java.io.PrintStream r1 = java.lang.System.err
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r12)
            java.lang.String r0 = r0.getMessage()
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.println(r0)
            return
        L_0x0201:
            r6 = r3
        L_0x0202:
            oOOO0O0O.o0O0oO.OooO0oO r2 = r0.a
            boolean r2 = r2.cWbN6pumKk()
            if (r2 == 0) goto L_0x021d
            oOOO0O0O.o0O0oO.OooO0oO r2 = r0.a
            oOOO0O0O.o0O0oO.OooO r2 = r2.SJowARcXwM()
            boolean r2 = r2.DxDJysLV5r()
            if (r2 == 0) goto L_0x021d
            oOOO0O0O.o0O0oO.OooO0oO r2 = r0.a
            oOOO0O0O.o0O0oO.OooO r2 = r2.SJowARcXwM()
            goto L_0x023e
        L_0x021d:
            java.io.PrintStream r1 = java.lang.System.err
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r12)
            java.lang.String r0 = r0.getMessage()
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.println(r0)
            return
        L_0x0233:
            r6 = r3
        L_0x0234:
            oOOO0O0O.o0O0oO.OooO r2 = r0.a
            boolean r2 = r2.DxDJysLV5r()
            if (r2 == 0) goto L_0x0248
            oOOO0O0O.o0O0oO.OooO r2 = r0.a
        L_0x023e:
            oOOO0O0O.o0O0oO.OooOO0 r2 = r2.BsUTWEAMAI()
            long r2 = r2.HISPj7KHQ7
            r4 = r2
            r3 = r6
        L_0x0246:
            r2 = r0
            goto L_0x026a
        L_0x0248:
            java.io.PrintStream r1 = java.lang.System.err
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r12)
            java.lang.String r0 = r0.getMessage()
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.println(r0)
            return
        L_0x025e:
            r6 = r3
            r16 = r4
        L_0x0261:
            long r2 = r0.a()
            a((long) r2)
            goto L_0x01b9
        L_0x026a:
            int r15 = r15 + 1
            r8 = r19
            goto L_0x0026
        L_0x0270:
            java.io.PrintStream r0 = java.lang.System.err
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "Maxed out upload attempts to Dropbox. Most recent error: "
            r1.<init>(r3)
            java.lang.String r2 = r2.getMessage()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.println(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.artifex.sonui.AppFileDropbox.b(oOOO0O0O.o0O0o0oO.Wja3o2vx62, java.io.File, java.lang.String, com.artifex.sonui.AppFileDropbox$a):void");
    }

    public String a(Context context, String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(AppFile.a(context));
        String str2 = File.separator;
        sb.append(str2);
        sb.append("Dropbox-");
        sb.append(this.m);
        sb.append("-");
        return C0810OooO0o.OooOO0O(sb, this.l, str2, str);
    }

    private static void a(long j) {
        try {
            Thread.sleep(j);
        } catch (InterruptedException unused) {
            System.err.println("Error uploading to Dropbox: interrupted during backoff.");
            System.exit(1);
        }
    }

    private void a(AppFile.b bVar) {
        k = BaseActivity.getCurrentActivity();
        BaseActivity.setResumeHandler(new BaseActivity.ResumeHandler() {
            public void handle() {
                AppFileDropbox.q();
            }
        });
        String r2 = r();
        if (r2 == null) {
            Activity activity = k;
            if (AuthActivity.eyd3OXAZgV(activity)) {
                AuthActivity.Wja3o2vx62("snfmf1s4hxosn5w", "www.dropbox.com", "1");
                activity.startActivity(new Intent(activity, AuthActivity.class));
            }
            p = bVar;
            r = true;
            return;
        }
        h(r2);
        BaseActivity.setResumeHandler((BaseActivity.ResumeHandler) null);
        bVar.a(0);
    }

    private void g(String str) {
        this.f3684b = null;
        this.d = false;
        this.c = null;
        this.g = null;
        this.e = 0;
        this.f = 0;
        this.l = str;
        this.m = null;
        this.n = null;
    }

    /* access modifiers changed from: private */
    public void a(String str, String str2, ArrayList<AppFile> arrayList) {
        String OyIbF7L6XB = str2 != null ? C2371HISPj7KHQ7.OyIbF7L6XB(str, str2) : str;
        if (OyIbF7L6XB.equals(RemoteSettings.FORWARD_SLASH_STRING)) {
            OyIbF7L6XB = "";
        }
        try {
            for (C3909OoooO0O ooooO0O : q.HISPj7KHQ7().SJowARcXwM(OyIbF7L6XB).HISPj7KHQ7) {
                AppFileDropbox appFileDropbox = new AppFileDropbox();
                appFileDropbox.f3684b = ooooO0O.HISPj7KHQ7();
                appFileDropbox.l = str + ooooO0O.HISPj7KHQ7();
                appFileDropbox.m = this.l;
                appFileDropbox.g = appFileDropbox.g();
                appFileDropbox.n = "";
                appFileDropbox.e = 0;
                appFileDropbox.f = 0;
                if (ooooO0O instanceof C3895OooOoo0) {
                    C3895OooOoo0 oooOoo0 = (C3895OooOoo0) ooooO0O;
                    appFileDropbox.e = oooOoo0.OyIbF7L6XB;
                    appFileDropbox.f = oooOoo0.cWbN6pumKk.getTime();
                    appFileDropbox.d = false;
                } else {
                    appFileDropbox.d = true;
                    appFileDropbox.l += RemoteSettings.FORWARD_SLASH_STRING;
                }
                arrayList.add(appFileDropbox);
            }
        } catch (h e) {
            e.printStackTrace();
        }
    }
}
