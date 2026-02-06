package com.artifex.sonui;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.ClipData;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.Handler;
import android.os.Parcelable;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import android.util.Log;
import android.webkit.MimeTypeMap;
import com.artifex.solib.ConfigOptions;
import com.artifex.solib.SODoc;
import com.artifex.solib.SODocSaveListener;
import com.artifex.solib.SOSecureFS;
import com.artifex.solib.a;
import com.artifex.solib.k;
import com.artifex.sonui.AppFile;
import com.artifex.sonui.ChoosePathActivity;
import com.artifex.sonui.editor.BaseActivity;
import com.artifex.sonui.editor.NUIActivity;
import com.artifex.sonui.editor.NUIDocView;
import com.artifex.sonui.editor.PrintHelperPdf;
import com.artifex.sonui.editor.SOCustomSaveComplete;
import com.artifex.sonui.editor.SODataLeakHandlers;
import com.artifex.sonui.editor.SODocSession;
import com.artifex.sonui.editor.SOFileDatabase;
import com.artifex.sonui.editor.SOFileState;
import com.artifex.sonui.editor.SOSaveAsComplete;
import com.artifex.sonui.editor.Utilities;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import oOOO0O0O.OooOO0O.eyd3OXAZgV;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0ooO00o.C6676OooO0o;

public class g implements SODataLeakHandlers {
    protected Activity a;

    /* renamed from: b  reason: collision with root package name */
    protected ConfigOptions f3952b;
    protected SOSecureFS c;
    protected String d;
    protected String e;
    protected String f;
    protected ProgressDialog g;
    private final String h = "DataLeakHandlers";
    private ArrayList<String> i = null;
    private NUIDocView j;
    private String k;
    private String l;
    /* access modifiers changed from: private */
    public boolean m = false;
    /* access modifiers changed from: private */
    public boolean n = false;

    private Intent a(Uri uri, int i2) {
        Intent intent;
        Intent intent2;
        String mimeType = Utilities.getMimeType(uri.toString());
        if (i2 == 1) {
            intent2 = new Intent();
            intent2.setAction("android.intent.action.SEND");
            intent2.putExtra("android.intent.extra.STREAM", uri);
            intent2.setType(mimeType);
        } else if (i2 == 2 || i2 == 3) {
            intent2 = new Intent();
            intent2.setAction("android.intent.action.VIEW");
            intent2.setDataAndType(uri, mimeType);
        } else {
            intent = null;
            intent.addFlags(1);
            return intent;
        }
        intent = intent2;
        intent.addFlags(1);
        return intent;
    }

    public void customSaveHandler(String str, SODoc sODoc, String str2, SOCustomSaveComplete sOCustomSaveComplete) throws UnsupportedOperationException, IOException {
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r1 = r4.j;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void doInsert() {
        /*
            r4 = this;
            java.lang.String r0 = r4.k
            if (r0 == 0) goto L_0x001c
            com.artifex.sonui.editor.NUIDocView r1 = r4.j
            if (r1 == 0) goto L_0x001c
            r2 = 0
            r4.j = r2
            r4.k = r2
            android.os.Handler r2 = new android.os.Handler
            r2.<init>()
            com.artifex.sonui.g$4 r3 = new com.artifex.sonui.g$4
            r3.<init>(r1, r0)
            r0 = 50
            r2.postDelayed(r3, r0)
        L_0x001c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.artifex.sonui.g.doInsert():void");
    }

    public void finaliseDataLeakHandlers() {
        if (this.i != null) {
            for (int i2 = 0; i2 < this.i.size(); i2++) {
                a.e(this.i.get(i2));
            }
            this.i.clear();
        }
    }

    public void initDataLeakHandlers(Activity activity) throws IOException {
        String str;
        this.f3952b = ConfigOptions.a();
        this.a = activity;
        this.j = null;
        this.k = null;
        try {
            SOSecureFS a2 = k.a();
            this.c = a2;
            if (a2 != null) {
                this.d = a2.getSecurePath();
                this.e = this.c.getSecurePrefix();
                StringBuilder sb = new StringBuilder();
                sb.append(a.c((Context) this.a));
                String str2 = File.separator;
                String OooOO0O = C0810OooO0o.OooOO0O(sb, str2, "dataleak", str2);
                this.f = OooOO0O;
                if (a.b(OooOO0O) || a.c(this.f)) {
                    this.l = this.a.getExternalCacheDir() + str2 + "dataleak" + str2;
                    File file = new File(this.l);
                    if (file.exists() || file.mkdirs()) {
                        this.i = new ArrayList<>();
                        return;
                    }
                    throw new IOException();
                }
                throw new IOException();
            }
            throw new ClassNotFoundException();
        } catch (ExceptionInInitializerError unused) {
            str = "DataLeakHandlers experienced unexpected exception [ExceptionInInitializerError]";
            Log.e("DataLeakHandlers", str);
        } catch (LinkageError unused2) {
            str = "DataLeakHandlers experienced unexpected exception [LinkageError]";
            Log.e("DataLeakHandlers", str);
        } catch (SecurityException unused3) {
            str = "DataLeakHandlers experienced unexpected exception [SecurityException]";
            Log.e("DataLeakHandlers", str);
        } catch (ClassNotFoundException unused4) {
            Log.i("DataLeakHandlers", "SecureFS implementation unavailable");
        }
    }

    public void insertImageHandler(NUIDocView nUIDocView) throws UnsupportedOperationException {
        if (this.f3952b.k()) {
            this.j = nUIDocView;
            Intent intent = new Intent("android.intent.action.PICK", MediaStore.Images.Media.INTERNAL_CONTENT_URI);
            intent.setType("image/*");
            this.a.startActivityForResult(Intent.createChooser(intent, "Select Image"), 10);
            return;
        }
        throw new UnsupportedOperationException();
    }

    public void insertPhotoHandler(NUIDocView nUIDocView) throws UnsupportedOperationException {
        if (this.f3952b.l()) {
            this.j = nUIDocView;
            String str = this.l + UUID.randomUUID() + ".jpg";
            this.k = str;
            a(str);
            Uri HISPj7KHQ7 = eyd3OXAZgV.HISPj7KHQ7(this.a, this.a.getApplicationContext().getPackageName() + ".provider", new File(this.k));
            Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
            intent.addFlags(1);
            intent.addFlags(2);
            intent.setClipData(ClipData.newRawUri((CharSequence) null, HISPj7KHQ7));
            intent.putExtra("output", HISPj7KHQ7);
            this.a.startActivityForResult(intent, 11);
            return;
        }
        throw new UnsupportedOperationException();
    }

    public void launchUrlHandler(String str) throws UnsupportedOperationException {
        if (this.f3952b.o()) {
            this.a.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
            return;
        }
        throw new UnsupportedOperationException();
    }

    public void onActivityResult(int i2, int i3, Intent intent) {
        int o00Ooo = C6676OooO0o.o00Ooo("sodk_editor_please_wait");
        if (i2 == 10) {
            if (i3 != -1) {
                this.j = null;
                this.k = null;
                return;
            }
            a(this.a.getString(o00Ooo), "", true);
            this.k = a(intent.getData());
        } else if (i2 != 11) {
        } else {
            if (i3 != -1) {
                this.j = null;
                this.k = null;
                return;
            }
            a(this.a.getString(o00Ooo), "", true);
        }
    }

    public void openInHandler(String str, SODoc sODoc) throws UnsupportedOperationException {
        if (!this.f3952b.f()) {
            throw new UnsupportedOperationException();
        } else if (!this.n) {
            this.n = true;
            SODocSession session = NUIDocView.currentNUIDocView().getSession();
            final SOFileState fileState = session.getFileState();
            final boolean hasBeenModified = session.getDoc().getHasBeenModified();
            final String a2 = a((fileState.getUserPath() != null ? new File(fileState.getUserPath()) : new File(fileState.getOpenedPath())).getName(), (String) null);
            new File(a2).mkdirs();
            session.getDoc().a(fileState.getInternalPath(), (SODocSaveListener) new SODocSaveListener() {
                public void onComplete(int i, int i2) {
                    if (i == 0) {
                        new File(a2).mkdirs();
                        a.a(fileState.getInternalPath(), a2, true);
                        g.this.a(a2);
                        fileState.setHasChanges(hasBeenModified);
                        g gVar = g.this;
                        gVar.a(a2, 2, gVar.a.getString(C6676OooO0o.o00Ooo("sodk_editor_open_in")));
                        new Handler().postDelayed(new Runnable() {
                            public void run() {
                                boolean unused = g.this.n = false;
                            }
                        }, 1000);
                        return;
                    }
                    String format = String.format(g.this.a.getString(C6676OooO0o.o00Ooo("sodk_editor_error_saving_document_code")), new Object[]{Integer.valueOf(i2)});
                    Activity activity = g.this.a;
                    Utilities.showMessage(activity, activity.getString(C6676OooO0o.o00Ooo("sodk_editor_error")), format);
                    boolean unused = g.this.n = false;
                }
            });
        }
    }

    public void openPdfInHandler(String str, SODoc sODoc) throws UnsupportedOperationException {
        if (!this.f3952b.g()) {
            throw new UnsupportedOperationException();
        } else if (!this.n) {
            this.n = true;
            SODocSession session = NUIDocView.currentNUIDocView().getSession();
            SOFileState fileState = session.getFileState();
            final String a2 = a((fileState.getUserPath() != null ? new File(fileState.getUserPath()) : new File(fileState.getOpenedPath())).getName(), ".pdf");
            new File(a2).mkdirs();
            a(a2);
            session.getDoc().b(a2, false, new SODocSaveListener() {
                public void onComplete(int i, int i2) {
                    if (i == 0) {
                        g gVar = g.this;
                        gVar.a(a2, 3, gVar.a.getString(C6676OooO0o.o00Ooo("sodk_editor_open_pdf_in")));
                        new Handler().postDelayed(new Runnable() {
                            public void run() {
                                boolean unused = g.this.n = false;
                            }
                        }, 1000);
                        return;
                    }
                    String format = String.format(g.this.a.getString(C6676OooO0o.o00Ooo("sodk_editor_error_saving_document_code")), new Object[]{Integer.valueOf(i2)});
                    Activity activity = g.this.a;
                    Utilities.showMessage(activity, activity.getString(C6676OooO0o.o00Ooo("sodk_editor_error")), format);
                    boolean unused = g.this.n = false;
                }
            });
        }
    }

    public void pauseHandler(SODoc sODoc, boolean z) {
        Activity activity = this.a;
        if ((!(activity instanceof NUIActivity) || ((NUIActivity) activity).childIntent() == null) && sODoc.r() != 0 && !SOFileState.mDontAutoOpen && this.f3952b.s() && sODoc.i()) {
            final SOFileState fileState = NUIDocView.currentNUIDocView().getSession().getFileState();
            final boolean hasBeenModified = sODoc.getHasBeenModified();
            final boolean hasChanges = fileState.hasChanges();
            final SODoc sODoc2 = sODoc;
            sODoc.a(fileState.getInternalPath(), (SODocSaveListener) new SODocSaveListener() {
                public void onComplete(int i, int i2) {
                    if (i == 0) {
                        boolean z = false;
                        fileState.setHasChanges(hasBeenModified || hasChanges);
                        SOFileState sOFileState = new SOFileState(fileState);
                        sOFileState.updateAccess();
                        if (hasBeenModified || hasChanges) {
                            z = true;
                        }
                        sOFileState.setHasChanges(z);
                        SOFileState.setAutoOpen(g.this.a.getApplicationContext(), sOFileState);
                        SOFileState sOFileState2 = fileState;
                        sOFileState2.setOpenedPath(sOFileState2.getInternalPath());
                        sODoc2.a(fileState.getInternalPath());
                        NUIDocView.currentNUIDocView().forceReload();
                        return;
                    }
                    String format = String.format(g.this.a.getString(C6676OooO0o.o00Ooo("sodk_editor_error_saving_document_code")), new Object[]{Integer.valueOf(i2)});
                    Activity activity = g.this.a;
                    Utilities.showMessage(activity, activity.getString(C6676OooO0o.o00Ooo("sodk_editor_error")), format);
                }
            });
        }
    }

    public void postSaveHandler(final SOSaveAsComplete sOSaveAsComplete) {
        SOFileState fileState;
        SODocSession session = NUIDocView.currentNUIDocView().getSession();
        if (session != null && (fileState = session.getFileState()) != null) {
            session.createThumbnail(fileState);
            String foreignData = fileState.getForeignData();
            if (foreignData != null) {
                AppFile e2 = AppFile.e(foreignData);
                e2.a(fileState.getInternalPath());
                e2.copyToRemote(BaseActivity.getCurrentActivity(), new AppFile.AppFileListener() {
                    public void a(AppFile.a aVar) {
                        sOSaveAsComplete.onComplete(0, (String) null);
                        if (aVar == AppFile.a.Fail) {
                            Utilities.showMessage(BaseActivity.getCurrentActivity(), "Upload failed", "Upload failed");
                        }
                    }
                });
            }
        }
    }

    public void printHandler(SODoc sODoc) throws UnsupportedOperationException {
        if (this.f3952b.m()) {
            new PrintHelperPdf().print(this.a, sODoc);
            return;
        }
        throw new UnsupportedOperationException();
    }

    public void saveAsHandler(String str, SODoc sODoc, SOSaveAsComplete sOSaveAsComplete) throws UnsupportedOperationException {
        if (this.f3952b.d()) {
            a(1, str, sOSaveAsComplete);
            return;
        }
        throw new UnsupportedOperationException();
    }

    public void saveAsPdfHandler(String str, SODoc sODoc) throws UnsupportedOperationException {
        if (this.f3952b.e()) {
            a(2, str, (SOSaveAsComplete) null);
            return;
        }
        throw new UnsupportedOperationException();
    }

    public void shareHandler(String str, SODoc sODoc) throws UnsupportedOperationException {
        if (!this.f3952b.h()) {
            throw new UnsupportedOperationException();
        } else if (!this.n) {
            this.n = true;
            SODocSession session = NUIDocView.currentNUIDocView().getSession();
            final SOFileState fileState = session.getFileState();
            final boolean hasBeenModified = session.getDoc().getHasBeenModified();
            final String a2 = a((fileState.getUserPath() != null ? new File(fileState.getUserPath()) : new File(fileState.getOpenedPath())).getName(), (String) null);
            new File(a2).mkdirs();
            session.getDoc().a(fileState.getInternalPath(), (SODocSaveListener) new SODocSaveListener() {
                public void onComplete(int i, int i2) {
                    if (i == 0) {
                        a.a(fileState.getInternalPath(), a2, true);
                        g.this.a(a2);
                        fileState.setHasChanges(hasBeenModified);
                        g gVar = g.this;
                        gVar.a(a2, 1, gVar.a.getString(C6676OooO0o.o00Ooo("sodk_editor_share_with")));
                        new Handler().postDelayed(new Runnable() {
                            public void run() {
                                boolean unused = g.this.n = false;
                            }
                        }, 1000);
                        return;
                    }
                    String format = String.format(g.this.a.getString(C6676OooO0o.o00Ooo("sodk_editor_error_saving_document_code")), new Object[]{Integer.valueOf(i2)});
                    Activity activity = g.this.a;
                    Utilities.showMessage(activity, activity.getString(C6676OooO0o.o00Ooo("sodk_editor_error")), format);
                    boolean unused = g.this.n = false;
                }
            });
        }
    }

    private String a(Context context, File file) {
        boolean exists = new File(a.c(context), file.getName()).exists();
        String name = file.getName();
        if (exists) {
            int i2 = 0;
            int i3 = 0;
            while (true) {
                k[] kVarArr = ExplorerActivity.a;
                if (i3 >= kVarArr.length) {
                    while (true) {
                        k[] kVarArr2 = ExplorerActivity.f3738b;
                        if (i2 >= kVarArr2.length) {
                            break;
                        }
                        k kVar = kVarArr2[i2];
                        if (name.equalsIgnoreCase(kVar.a)) {
                            return kVar.g;
                        }
                        i2++;
                    }
                } else {
                    k kVar2 = kVarArr[i3];
                    if (name.equalsIgnoreCase(kVar2.a)) {
                        return kVar2.g;
                    }
                    i3++;
                }
            }
        }
        return file.getName();
    }

    private String a(Uri uri) {
        String string;
        if (DocumentsContract.isDocumentUri(this.a, uri)) {
            String extensionFromMimeType = MimeTypeMap.getSingleton().getExtensionFromMimeType(this.a.getContentResolver().getType(uri));
            StringBuilder OooOO0O = C2371HISPj7KHQ7.OooOO0O(this.c != null ? this.f.replace(this.e, this.d) : this.l);
            OooOO0O.append(UUID.randomUUID());
            OooOO0O.append(".");
            OooOO0O.append(extensionFromMimeType);
            String sb = OooOO0O.toString();
            try {
                byte[] bArr = new byte[4096];
                InputStream openInputStream = this.a.getContentResolver().openInputStream(uri);
                FileOutputStream fileOutputStream = new FileOutputStream(sb);
                while (openInputStream.available() > 0) {
                    openInputStream.read(bArr);
                    fileOutputStream.write(bArr);
                }
                openInputStream.close();
                fileOutputStream.flush();
                fileOutputStream.close();
                if (this.c != null) {
                    sb = sb.replace(this.d, this.e);
                }
                a(sb);
                return sb;
            } catch (Exception unused) {
                Log.e("DataLeakHandlers", "getRealPathFromURI(): Failed to copy image for insertion.");
                return null;
            }
        } else {
            String scheme = uri.getScheme();
            if (scheme != null && scheme.equalsIgnoreCase("content")) {
                Cursor query = this.a.getContentResolver().query(uri, (String[]) null, (String) null, (String[]) null, (String) null);
                if (!query.moveToFirst() || (string = query.getString(query.getColumnIndexOrThrow("_data"))) == null) {
                    return null;
                }
                return Uri.parse(string).getPath();
            } else if (scheme == null || !scheme.equalsIgnoreCase("file")) {
                return null;
            } else {
                return uri.getPath();
            }
        }
    }

    public String a(String str, String str2) {
        StringBuilder sb;
        if (str2 == null) {
            sb = new StringBuilder();
        } else {
            String OooO0o = C0810OooO0o.OooO0o("", str);
            int lastIndexOf = OooO0o.lastIndexOf(".");
            if (lastIndexOf >= 0) {
                OooO0o = OooO0o.substring(0, lastIndexOf);
            }
            str = C2371HISPj7KHQ7.OyIbF7L6XB(OooO0o, str2);
            sb = new StringBuilder();
        }
        sb.append(this.l);
        sb.append(UUID.randomUUID());
        return C2371HISPj7KHQ7.OooO0oO(sb, File.separator, str);
    }

    private void a(final int i2, String str, final SOSaveAsComplete sOSaveAsComplete) {
        if (!this.m) {
            this.m = true;
            boolean z = NUIDocView.currentNUIDocView().getSession().getFileState().getUserPath() == null;
            final String g2 = a.g(str);
            String a2 = a(this.a.getApplicationContext(), new File(str));
            SOFileState.mDontAutoOpen = true;
            ChoosePathActivity.a(this.a, i2, z, new ChoosePathActivity.a() {
                public void a() {
                    SOFileState.mDontAutoOpen = false;
                    boolean unused = g.this.m = false;
                }

                public void a(FileBrowser fileBrowser) {
                    String str;
                    StringBuilder sb;
                    SOFileState.mDontAutoOpen = false;
                    String fileName = fileBrowser.getFileName();
                    if (!Utilities.isValidFilename(fileName)) {
                        Activity activity = g.this.a;
                        Utilities.showMessage(activity, "", activity.getString(C6676OooO0o.o00Ooo("sodk_editor_invalid_file_name")));
                        boolean unused = g.this.m = false;
                        return;
                    }
                    if (i2 == 2) {
                        sb = C2371HISPj7KHQ7.OooOO0O(fileName);
                        str = ".pdf";
                    } else {
                        sb = C2371HISPj7KHQ7.OooOO0o(fileName, ".");
                        str = g2;
                    }
                    sb.append(str);
                    final AppFile child = fileBrowser.getFolderAppFile().child(sb.toString());
                    child.exists(new AppFile.ExistsListener() {
                        public void a(boolean z) {
                            if (z) {
                                Activity activity = g.this.a;
                                Utilities.yesNoMessage(activity, activity.getString(C6676OooO0o.o00Ooo("sodk_editor_replace_file_title")), g.this.a.getString(C6676OooO0o.o00Ooo("sodk_editor_replace_file_body")), g.this.a.getString(C6676OooO0o.o00Ooo("sodk_editor_yes")), g.this.a.getString(C6676OooO0o.o00Ooo("sodk_editor_no")), new Runnable() {
                                    public void run() {
                                        AnonymousClass1 r0 = AnonymousClass1.this;
                                        AnonymousClass1 r1 = AnonymousClass1.this;
                                        if (i2 == 2) {
                                            g.this.a(child);
                                        } else {
                                            g.this.a(child, sOSaveAsComplete);
                                        }
                                    }
                                }, new Runnable() {
                                    public void run() {
                                        boolean unused = g.this.m = false;
                                    }
                                });
                                return;
                            }
                            AnonymousClass1 r8 = AnonymousClass1.this;
                            if (i2 == 2) {
                                g.this.a(child);
                            } else {
                                g.this.a(child, sOSaveAsComplete);
                            }
                        }
                    });
                }
            }, a2);
        }
    }

    /* access modifiers changed from: private */
    public void a(final AppFile appFile) {
        final SODocSession session = NUIDocView.currentNUIDocView().getSession();
        session.getFileState();
        final String str = this.f + UUID.randomUUID() + File.separator + appFile.b();
        a.c(str);
        a(str);
        a(this.a.getString(C6676OooO0o.o00Ooo("sodk_editor_please_wait")), "", false);
        session.getDoc().b(str, false, new SODocSaveListener() {
            public void onComplete(int i, int i2) {
                if (i == 0) {
                    g.this.g.dismiss();
                    appFile.a(str);
                    appFile.copyToRemote(BaseActivity.getCurrentActivity(), new AppFile.AppFileListener() {
                        public void a(AppFile.a aVar) {
                            boolean unused = g.this.m = false;
                            Activity activity = g.this.a;
                            int o00Ooo = C6676OooO0o.o00Ooo("sodk_editor_saved_body");
                            Utilities.showMessage(activity, activity.getString(o00Ooo), g.this.a.getString(o00Ooo));
                            SOFileState stateForPath = SOFileDatabase.getDatabase().stateForPath(appFile.g(), false, true);
                            session.createThumbnail(stateForPath);
                            AppFile appFile = appFile;
                            appFile.a(appFile.g());
                            stateForPath.setForeignData(appFile.toString());
                        }
                    });
                    return;
                }
                g.this.g.dismiss();
                boolean unused = g.this.m = false;
                String format = String.format(g.this.a.getString(C6676OooO0o.o00Ooo("sodk_editor_error_saving_document_code")), new Object[]{Integer.valueOf(i2)});
                Activity activity = g.this.a;
                Utilities.showMessage(activity, activity.getString(C6676OooO0o.o00Ooo("sodk_editor_error")), format);
            }
        });
    }

    /* access modifiers changed from: private */
    public void a(AppFile appFile, SOSaveAsComplete sOSaveAsComplete) {
        final SODocSession session = NUIDocView.currentNUIDocView().getSession();
        final SOFileState fileState = session.getFileState();
        a(this.a.getString(C6676OooO0o.o00Ooo("sodk_editor_please_wait")), "", false);
        final AppFile appFile2 = appFile;
        final SOSaveAsComplete sOSaveAsComplete2 = sOSaveAsComplete;
        session.getDoc().a(fileState.getInternalPath(), (SODocSaveListener) new SODocSaveListener() {
            public void onComplete(int i, int i2) {
                g.this.g.dismiss();
                if (i == 0) {
                    appFile2.a(fileState.getInternalPath());
                    appFile2.copyToRemote(BaseActivity.getCurrentActivity(), new AppFile.AppFileListener() {
                        public void a(AppFile.a aVar) {
                            Activity activity;
                            Runnable runnable;
                            String str;
                            String str2;
                            if (aVar == AppFile.a.Success) {
                                AnonymousClass3 r4 = AnonymousClass3.this;
                                fileState.setUserPath(appFile2.g());
                                AnonymousClass3 r42 = AnonymousClass3.this;
                                session.createThumbnail(fileState);
                                AppFile appFile = appFile2;
                                appFile.a(appFile.g());
                                AnonymousClass3 r43 = AnonymousClass3.this;
                                fileState.setForeignData(appFile2.toString());
                                activity = g.this.a;
                                int o00Ooo = C6676OooO0o.o00Ooo("sodk_editor_saved_body");
                                str = activity.getString(o00Ooo);
                                str2 = g.this.a.getString(o00Ooo);
                                runnable = new Runnable() {
                                    public void run() {
                                        boolean unused = g.this.m = false;
                                        AnonymousClass3 r0 = AnonymousClass3.this;
                                        sOSaveAsComplete2.onComplete(0, appFile2.g());
                                    }
                                };
                            } else {
                                activity = g.this.a;
                                int o00Ooo2 = C6676OooO0o.o00Ooo("sodk_editor_error_saving_document");
                                str = activity.getString(o00Ooo2);
                                str2 = g.this.a.getString(o00Ooo2);
                                runnable = new Runnable() {
                                    public void run() {
                                        boolean unused = g.this.m = false;
                                        AnonymousClass3 r0 = AnonymousClass3.this;
                                        sOSaveAsComplete2.onComplete(1, appFile2.g());
                                    }
                                };
                            }
                            Utilities.showMessageAndWait(activity, str, str2, runnable);
                        }
                    });
                    return;
                }
                fileState.setUserPath((String) null);
                String format = String.format(g.this.a.getString(C6676OooO0o.o00Ooo("sodk_editor_error_saving_document_code")), new Object[]{Integer.valueOf(i2)});
                Activity activity = g.this.a;
                Utilities.showMessage(activity, activity.getString(C6676OooO0o.o00Ooo("sodk_editor_error")), format);
                boolean unused = g.this.m = false;
                sOSaveAsComplete2.onComplete(1, appFile2.g());
            }
        });
    }

    public void a(String str) {
        this.i.add(str);
    }

    /* access modifiers changed from: private */
    public void a(String str, int i2, String str2) {
        File file = new File(str);
        try {
            Activity activity = this.a;
            Uri HISPj7KHQ7 = eyd3OXAZgV.HISPj7KHQ7(activity, this.a.getPackageName() + ".provider", file);
            ArrayList arrayList = new ArrayList();
            List<ResolveInfo> queryIntentActivities = this.a.getPackageManager().queryIntentActivities(a(HISPj7KHQ7, i2), 0);
            if (!queryIntentActivities.isEmpty()) {
                for (ResolveInfo next : queryIntentActivities) {
                    String packageName = this.a.getApplicationContext().getPackageName();
                    String str3 = next.activityInfo.packageName;
                    if (str3.compareToIgnoreCase(packageName) != 0) {
                        Intent a2 = a(HISPj7KHQ7, i2);
                        a2.setComponent(new ComponentName(str3, next.activityInfo.name));
                        a2.setPackage(str3);
                        arrayList.add(a2);
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                Intent createChooser = Intent.createChooser((Intent) arrayList.remove(0), str2);
                createChooser.putExtra("android.intent.extra.INITIAL_INTENTS", (Parcelable[]) arrayList.toArray(new Parcelable[0]));
                this.a.startActivity(createChooser);
                return;
            }
            Activity activity2 = this.a;
            Utilities.showMessage(activity2, str2, activity2.getString(C6676OooO0o.o00Ooo("sodk_editor_no_apps_can_perform")));
        } catch (Exception unused) {
            Activity activity3 = this.a;
            Utilities.showMessage(activity3, activity3.getString(C6676OooO0o.o00Ooo("sodk_editor_share_error_title")), this.a.getString(C6676OooO0o.o00Ooo("sodk_editor_no_documents_found")));
        }
    }

    public void a(String str, String str2, boolean z) {
        ProgressDialog progressDialog = new ProgressDialog(this.a, C6676OooO0o.o00o0O("sodk_editor_alert_dialog_style"));
        this.g = progressDialog;
        progressDialog.setIndeterminate(true);
        this.g.setCancelable(z);
        this.g.setTitle(str);
        this.g.setMessage(str2);
        this.g.show();
    }
}
