package com.artifex.sonui;

import android.app.Activity;
import android.content.Context;
import com.artifex.solib.a;
import com.artifex.sonui.AppFile;
import com.artifex.sonui.editor.Utilities;
import java.io.File;
import java.io.FileFilter;
import java.util.ArrayList;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0ooO00o.C6676OooO0o;

class b extends AppFile {
    public b() {
        this.a = 1;
    }

    private void a(File file) {
        this.a = 1;
        this.f3684b = file.getName();
        this.d = file.isDirectory();
        this.c = file.getAbsolutePath();
        this.g = file.getAbsolutePath();
        this.e = file.length();
        this.f = file.lastModified();
        if (this.d) {
            String str = this.c;
            String str2 = File.separator;
            if (!str.endsWith(str2)) {
                this.c = C2371HISPj7KHQ7.OooO0oO(new StringBuilder(), this.c, str2);
            }
            if (!this.g.endsWith(str2)) {
                this.g = C2371HISPj7KHQ7.OooO0oO(new StringBuilder(), this.g, str2);
            }
        }
    }

    public void Logout(AppFile.LogoutListener logoutListener) {
        logoutListener.a();
    }

    public AppFile child(String str) {
        if (!this.d) {
            return null;
        }
        AppFile duplicate = duplicate();
        duplicate.g = C2371HISPj7KHQ7.OooO0oO(new StringBuilder(), duplicate.g, str);
        duplicate.c = C2371HISPj7KHQ7.OooO0oO(new StringBuilder(), duplicate.c, str);
        duplicate.f3684b = str;
        return duplicate;
    }

    public void copyFromRemote(Context context, AppFile.AppFileListener appFileListener) {
        if (appFileListener != null) {
            appFileListener.a(AppFile.a.Success);
        }
    }

    public void copyToRemote(Context context, AppFile.AppFileListener appFileListener) {
        boolean z = true;
        if (!this.c.equalsIgnoreCase(this.g)) {
            z = a.a(this.c, this.g, true);
        }
        if (appFileListener != null) {
            appFileListener.a(z ? AppFile.a.Success : AppFile.a.Fail);
        }
    }

    public void deleteFile(Context context, AppFile.AppFileListener appFileListener) {
        a.e(this.c);
        if (appFileListener != null) {
            appFileListener.a(AppFile.a.Success);
        }
    }

    public AppFile duplicate() {
        return AppFile.b((AppFile) this);
    }

    public AppFile enumerateDir(AppFile.EnumerateListener enumerateListener) {
        AppFile.i = enumerateListener;
        File[] listFiles = new File(this.c).listFiles(new FileFilter() {
            public boolean accept(File file) {
                return !file.getName().startsWith(".");
            }
        });
        ArrayList arrayList = new ArrayList();
        if (listFiles != null) {
            for (File bVar : listFiles) {
                arrayList.add(new b(bVar));
            }
        }
        AppFile.EnumerateListener enumerateListener2 = AppFile.i;
        if (enumerateListener2 != null) {
            enumerateListener2.a(arrayList);
        }
        return this;
    }

    public void exists(AppFile.ExistsListener existsListener) {
        existsListener.a(new File(g()).exists());
    }

    public AppFile fromString(String str) {
        return AppFile.d(str);
    }

    public String getDisplayPath() {
        return this.g;
    }

    public int getFolderResourceId() {
        return C6676OooO0o.o0OoOo0("sodk_editor_icon_folder");
    }

    public boolean isCloud() {
        return false;
    }

    public boolean isSameAs(AppFile appFile) {
        String c = c();
        String c2 = appFile.c();
        return (c == null || c2 == null || c.compareToIgnoreCase(c2) != 0) ? false : true;
    }

    public void rename(String str, Context context, AppFile.AppFileListener appFileListener) {
        AppFile.a aVar;
        String g = a.g(b());
        String g2 = a.g(str);
        if (g2 == null || g2.isEmpty()) {
            str = C0810OooO0o.OooO0oo(str, ".", g);
            g2 = g;
        }
        boolean equalsIgnoreCase = g2.equalsIgnoreCase(g);
        int o00Ooo = C6676OooO0o.o00Ooo("sodk_editor_error");
        if (!equalsIgnoreCase) {
            Utilities.showMessage((Activity) context, context.getString(o00Ooo), String.format(context.getString(C6676OooO0o.o00Ooo("sodk_editor_cant_change_extension")), new Object[]{g, g2}));
            if (appFileListener != null) {
                appFileListener.a(AppFile.a.Fail);
                return;
            }
            return;
        }
        File file = new File(g());
        File file2 = new File(file.getParentFile(), str);
        if (file2.exists()) {
            Utilities.showMessage((Activity) context, context.getString(o00Ooo), String.format(context.getString(C6676OooO0o.o00Ooo("sodk_editor_file_already_exists2")), new Object[]{str}));
            if (appFileListener != null) {
                appFileListener.a(AppFile.a.Fail);
                return;
            }
            return;
        }
        if (file.renameTo(file2)) {
            this.g = file2.getAbsolutePath();
            this.f3684b = file2.getName();
            this.c = this.g;
            if (appFileListener != null) {
                aVar = AppFile.a.Success;
            } else {
                return;
            }
        } else {
            Utilities.showMessage((Activity) context, context.getString(o00Ooo), context.getString(C6676OooO0o.o00Ooo("sodk_editor_error_renaming_file")));
            if (appFileListener != null) {
                aVar = AppFile.a.Fail;
            } else {
                return;
            }
        }
        appFileListener.a(aVar);
    }

    public boolean serviceAvailable() {
        return true;
    }

    public String toString() {
        return AppFile.a((AppFile) this);
    }

    private b(File file) {
        a(file);
    }

    public b(String str, String str2) {
        a(new File(str));
        this.f3684b = str2;
    }
}
