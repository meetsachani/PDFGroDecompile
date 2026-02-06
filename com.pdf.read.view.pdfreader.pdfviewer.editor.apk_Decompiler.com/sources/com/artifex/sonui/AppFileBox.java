package com.artifex.sonui;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.os.AsyncTask;
import com.artifex.solib.a;
import com.artifex.sonui.AppFile;
import com.artifex.sonui.editor.BaseActivity;
import com.artifex.sonui.editor.Utilities;
import com.box.androidsdk.content.BoxException;
import com.box.androidsdk.content.auth.BoxAuthentication$BoxAuthenticationInfo;
import com.box.androidsdk.content.models.BoxDownload;
import com.box.androidsdk.content.models.BoxFolder;
import com.box.androidsdk.content.models.BoxItem;
import com.box.androidsdk.content.models.BoxIteratorItems;
import com.box.androidsdk.content.models.BoxSession;
import com.box.androidsdk.content.requests.BoxRequestsFile$DeleteFile;
import com.box.androidsdk.content.requests.BoxRequestsFile$DownloadFile;
import com.box.androidsdk.content.requests.BoxRequestsFile$UpdateFile;
import com.box.androidsdk.content.requests.BoxRequestsFile$UploadFile;
import com.box.androidsdk.content.requests.BoxRequestsFile$UploadNewVersion;
import com.box.androidsdk.content.requests.BoxRequestsFolder$GetFolderItems;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0O000O.DxDJysLV5r;
import oOOO0O0O.o0O000O.HISPj7KHQ7;
import oOOO0O0O.o0O000O.Wja3o2vx62;
import oOOO0O0O.o0O000O.cWbN6pumKk;
import oOOO0O0O.o0O000O.eyd3OXAZgV;
import oOOO0O0O.o0O000Oo.BsUTWEAMAI;
import oOOO0O0O.o0OoOoOo.C4749Wja3o2vx62;
import oOOO0O0O.o0ooO00o.C6676OooO0o;

class AppFileBox extends AppFile {
    /* access modifiers changed from: private */
    public static Activity k;
    /* access modifiers changed from: private */
    public String l;
    /* access modifiers changed from: private */
    public String m;
    private String n;
    /* access modifiers changed from: private */
    public AsyncTask o;
    /* access modifiers changed from: private */
    public BoxSession p = null;
    /* access modifiers changed from: private */
    public eyd3OXAZgV q;
    /* access modifiers changed from: private */
    public Wja3o2vx62 r;
    /* access modifiers changed from: private */
    public DxDJysLV5r s;

    public AppFileBox() {
        this.a = 3;
    }

    public void Logout(AppFile.LogoutListener logoutListener) {
        BoxSession boxSession = this.p;
        if (boxSession != null) {
            boxSession.n();
        }
        logoutListener.a();
    }

    public AppFile child(String str) {
        if (!this.d) {
            return null;
        }
        AppFileBox appFileBox = new AppFileBox();
        appFileBox.f3684b = str;
        appFileBox.m = this.l;
        appFileBox.g = null;
        appFileBox.c = null;
        return appFileBox;
    }

    public void copyFromRemote(final Context context, final AppFile.AppFileListener appFileListener) {
        a((AppFile.b) new AppFile.b() {
            public void a(int i) {
                if (i == 0) {
                    AppFileBox appFileBox = AppFileBox.this;
                    Context context = context;
                    appFileBox.a(context, context.getString(C6676OooO0o.o00Ooo("sodk_editor_downloading")), new AppFile.c() {
                        public void a() {
                            AppFileBox.this.o.cancel(true);
                        }
                    }, 1, true);
                    AsyncTask unused = AppFileBox.this.o = new AsyncTask<Void, String, Void>() {
                        boolean a = false;

                        /* renamed from: a */
                        public Void doInBackground(Void... voidArr) {
                            try {
                                String a2 = AppFileBox.this.a((Context) AppFileBox.k, AppFileBox.this.f3684b);
                                File file = new File(a2);
                                file.getParentFile().mkdirs();
                                if (!file.exists()) {
                                    if (!file.createNewFile()) {
                                        throw new IOException("copyFromRemote: can't create file");
                                    }
                                }
                                BoxDownload boxDownload = (BoxDownload) ((BoxRequestsFile$DownloadFile) AppFileBox.this.r.R7N8DF4OVS(file, AppFileBox.this.l).a((C4749Wja3o2vx62) new C4749Wja3o2vx62() {
                                    public void a(long j, long j2) {
                                        ProgressDialog progressDialog = AppFileBox.this.j;
                                        if (progressDialog != null) {
                                            progressDialog.setMax((int) j2);
                                            AppFileBox.this.j.setProgress((int) j);
                                        }
                                    }
                                })).f();
                                AppFileBox.this.c = a2;
                                this.a = true;
                                return null;
                            } catch (IOException e) {
                                e = e;
                                e.printStackTrace();
                                return null;
                            } catch (BoxException e2) {
                                e = e2;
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
                            AppFileBox.this.k();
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
                AppFileBox.this.k();
                appFileListener.a(AppFile.a.Fail);
            }
        });
    }

    public void copyToRemote(final Context context, final AppFile.AppFileListener appFileListener) {
        a((AppFile.b) new AppFile.b() {
            public void a(int i) {
                if (i == 0) {
                    AppFileBox appFileBox = AppFileBox.this;
                    Context context = context;
                    appFileBox.a(context, context.getString(C6676OooO0o.o00Ooo("sodk_editor_uploading")), new AppFile.c() {
                        public void a() {
                            AppFileBox.this.o.cancel(true);
                        }
                    }, 1, false);
                    AsyncTask unused = AppFileBox.this.o = new AsyncTask<Void, Integer, Void>() {
                        boolean a = false;

                        /* renamed from: a */
                        public Void doInBackground(Void... voidArr) {
                            try {
                                File file = new File(AppFileBox.this.c);
                                if (file.exists()) {
                                    ArrayList arrayList = new ArrayList();
                                    AppFileBox appFileBox = AppFileBox.this;
                                    appFileBox.a(appFileBox.m, AppFileBox.this.f3684b, arrayList);
                                    (arrayList.size() > 0 ? (BoxRequestsFile$UploadNewVersion) AppFileBox.this.r.BsUTWEAMAI(file, ((AppFileBox) arrayList.get(0)).l).a((C4749Wja3o2vx62) new C4749Wja3o2vx62() {
                                        public void a(long j, long j2) {
                                            ProgressDialog progressDialog = AppFileBox.this.j;
                                            if (progressDialog != null) {
                                                progressDialog.setMax((int) j2);
                                                AppFileBox.this.j.setProgress((int) j);
                                            }
                                        }
                                    }) : (BoxRequestsFile$UploadFile) AppFileBox.this.r.eyd3OXAZgV(file, AppFileBox.this.m).a(AppFileBox.this.f3684b).a((C4749Wja3o2vx62) new C4749Wja3o2vx62() {
                                        public void a(long j, long j2) {
                                            ProgressDialog progressDialog = AppFileBox.this.j;
                                            if (progressDialog != null) {
                                                progressDialog.setMax((int) j2);
                                                AppFileBox.this.j.setProgress((int) j);
                                            }
                                        }
                                    })).f();
                                    this.a = true;
                                    return null;
                                }
                                throw new IOException();
                            } catch (IOException e) {
                                e = e;
                                e.printStackTrace();
                                return null;
                            } catch (BoxException e2) {
                                e = e2;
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
                            AppFileBox.this.k();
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
                            AppFileBox.this.j.setProgress(numArr[0].intValue());
                            super.onProgressUpdate(numArr);
                        }
                    }.execute(new Void[0]);
                    return;
                }
                AppFile.f(String.format("AppFileBox copyToRemote connection failed %d", new Object[]{Integer.valueOf(i)}));
                appFileListener.a(AppFile.a.Fail);
            }
        });
    }

    public void deleteFile(final Context context, final AppFile.AppFileListener appFileListener) {
        a((AppFile.b) new AppFile.b() {
            public void a(int i) {
                if (i == 0) {
                    AppFileBox appFileBox = AppFileBox.this;
                    Context context = context;
                    appFileBox.a(context, context.getString(C6676OooO0o.o00Ooo("sodk_editor_deleting")), (AppFile.c) new AppFile.c() {
                        public void a() {
                            AppFileBox.this.o.cancel(true);
                        }
                    });
                    AsyncTask unused = AppFileBox.this.o = new AsyncTask<Void, String, Void>() {
                        boolean a = false;

                        /* renamed from: a */
                        public Void doInBackground(Void... voidArr) {
                            try {
                                Wja3o2vx62 c = AppFileBox.this.r;
                                String a2 = AppFileBox.this.l;
                                new BoxRequestsFile$DeleteFile(a2, c.DxDJysLV5r(a2), c.HISPj7KHQ7).f();
                                this.a = true;
                                return null;
                            } catch (BoxException e) {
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
                            AppFileBox.this.k();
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
                AppFileBox.this.k();
                appFileListener.a(AppFile.a.Fail);
            }
        });
    }

    public AppFile duplicate() {
        AppFileBox appFileBox = (AppFileBox) AppFile.b((AppFile) this);
        appFileBox.l = this.l;
        appFileBox.m = this.m;
        appFileBox.n = this.n;
        return appFileBox;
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
                            AppFileBox appFileBox = AppFileBox.this;
                            appFileBox.a(appFileBox.l, (String) null, arrayList);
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
                            ArrayList arrayList = new ArrayList();
                            AppFileBox appFileBox = AppFileBox.this;
                            appFileBox.a(appFileBox.m, AppFileBox.this.f3684b, arrayList);
                            if (arrayList.size() <= 0) {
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
                AppFile.f(C2371HISPj7KHQ7.cWbN6pumKk(i, "exists error, code = "));
                existsListener.a(false);
            }
        });
    }

    public AppFile fromString(String str) {
        AppFileBox appFileBox = (AppFileBox) AppFile.d(str);
        String[] split = str.split("\\|");
        appFileBox.l = AppFile.c(split[7]);
        appFileBox.m = AppFile.c(split[8]);
        appFileBox.n = AppFile.c(split[9]);
        return appFileBox;
    }

    public String g() {
        StringBuilder sb;
        StringBuilder sb2;
        StringBuilder sb3;
        String str = "Box/" + this.f3684b;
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
        return C6676OooO0o.o0OoOo0(this.l.equalsIgnoreCase("0") ? "sodk_icon_cloud_box" : "sodk_editor_icon_folder");
    }

    public boolean isCloud() {
        return true;
    }

    public boolean isSameAs(AppFile appFile) {
        return appFile != null && a() == appFile.a() && this.l.compareTo(((AppFileBox) appFile).l) == 0;
    }

    public void rename(final String str, final Context context, final AppFile.AppFileListener appFileListener) {
        String g = a.g(b());
        String g2 = a.g(str);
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
                    AppFileBox appFileBox = AppFileBox.this;
                    Context context = context;
                    appFileBox.a(context, context.getString(C6676OooO0o.o00Ooo("sodk_editor_renaming")), (AppFile.c) new AppFile.c() {
                        public void a() {
                            AppFileBox.this.o.cancel(true);
                        }
                    });
                    AsyncTask unused = AppFileBox.this.o = new AsyncTask<Void, String, Void>() {
                        boolean a = false;

                        /* renamed from: a */
                        public Void doInBackground(Void... voidArr) {
                            try {
                                Wja3o2vx62 c = AppFileBox.this.r;
                                String a2 = AppFileBox.this.l;
                                String str = str;
                                BoxRequestsFile$UpdateFile boxRequestsFile$UpdateFile = new BoxRequestsFile$UpdateFile(a2, c.DxDJysLV5r(a2), c.HISPj7KHQ7);
                                boxRequestsFile$UpdateFile.a(str);
                                boxRequestsFile$UpdateFile.f();
                                this.a = true;
                                return null;
                            } catch (BoxException e) {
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
                            AppFileBox.this.k();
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
                AppFileBox.this.k();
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

    public AppFileBox(String str, String str2, boolean z, boolean z2) {
        this.a = 3;
        g(str);
        this.f3684b = str2;
        this.d = z;
        this.h = z2;
    }

    public String a(Context context, String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(AppFile.a(context));
        String str2 = File.separator;
        sb.append(str2);
        sb.append("Box-");
        sb.append(this.m);
        sb.append("-");
        return C0810OooO0o.OooOO0O(sb, this.l, str2, str);
    }

    private void a(final AppFile.b bVar) {
        cWbN6pumKk.HISPj7KHQ7 = "tnbrpsb37qu0olkh8ig77t6c8vrgfszs";
        cWbN6pumKk.Wja3o2vx62 = "GEhDHAGPlnPIm6s5Q62kBcLZi4yK4Gcq";
        k = BaseActivity.getCurrentActivity();
        BoxSession boxSession = new BoxSession(k);
        this.p = boxSession;
        boxSession.a((BsUTWEAMAI) new BsUTWEAMAI() {
            public void a(BoxAuthentication$BoxAuthenticationInfo boxAuthentication$BoxAuthenticationInfo) {
                AppFile.f("auth listener: onRefreshed");
                AppFile.a(AppFileBox.k, bVar, 1);
            }

            /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.o0O000O.eyd3OXAZgV, oOOO0O0O.o0O000O.HISPj7KHQ7] */
            /* JADX WARNING: type inference failed for: r0v1, types: [oOOO0O0O.o0O000O.HISPj7KHQ7, oOOO0O0O.o0O000O.Wja3o2vx62] */
            /* JADX WARNING: type inference failed for: r0v2, types: [oOOO0O0O.o0O000O.HISPj7KHQ7, oOOO0O0O.o0O000O.DxDJysLV5r] */
            public void b(BoxAuthentication$BoxAuthenticationInfo boxAuthentication$BoxAuthenticationInfo) {
                AppFile.f("auth listener: onAuthCreated");
                AppFileBox appFileBox = AppFileBox.this;
                eyd3OXAZgV unused = appFileBox.q = new HISPj7KHQ7(appFileBox.p);
                AppFileBox appFileBox2 = AppFileBox.this;
                Wja3o2vx62 unused2 = appFileBox2.r = new HISPj7KHQ7(appFileBox2.p);
                AppFileBox appFileBox3 = AppFileBox.this;
                DxDJysLV5r unused3 = appFileBox3.s = new HISPj7KHQ7(appFileBox3.p);
                AppFile.a(AppFileBox.k, bVar, 0);
            }

            public void a(BoxAuthentication$BoxAuthenticationInfo boxAuthentication$BoxAuthenticationInfo, Exception exc) {
                AppFile.f("auth listener: onAuthFailure");
                AppFile.a(AppFileBox.k, bVar, 2);
            }

            public void b(BoxAuthentication$BoxAuthenticationInfo boxAuthentication$BoxAuthenticationInfo, Exception exc) {
                AppFile.f("auth listener: onLoggedOut");
                AppFile.a(AppFileBox.k, bVar, 3);
            }
        });
        this.p.b((Context) k);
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
        try {
            BoxRequestsFolder$GetFolderItems eyd3OXAZgV = this.q.eyd3OXAZgV(str);
            eyd3OXAZgV.a("name", "modified_at", "id", "size");
            Iterator it2 = ((BoxIteratorItems) eyd3OXAZgV.f()).iterator();
            while (it2.hasNext()) {
                BoxItem boxItem = (BoxItem) it2.next();
                if (str2 == null || str2.equalsIgnoreCase(boxItem.d())) {
                    AppFileBox appFileBox = new AppFileBox();
                    appFileBox.f3684b = boxItem.d();
                    appFileBox.d = boxItem instanceof BoxFolder;
                    appFileBox.l = boxItem.b();
                    appFileBox.n = "";
                    appFileBox.m = this.l;
                    appFileBox.g = appFileBox.g();
                    appFileBox.e = boxItem.a().longValue();
                    appFileBox.f = boxItem.e().getTime();
                    arrayList.add(appFileBox);
                }
            }
        } catch (BoxException e) {
            e.printStackTrace();
        }
    }
}
