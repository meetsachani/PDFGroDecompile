package com.grow.pdfpro.ui.activities;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.util.Log;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.FileProvider;
import androidx.lifecycle.LifecycleOwner;
import com.airbnb.lottie.LottieAnimationView;
import com.artifex.mupdfdemo.MuPDFCore;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.activity.ParentBaseActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.extantion.AdsLocalExtKt;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.EventKeys;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.preferences.PreferenceHolder;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.HISPj7KHQ7;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlinx.coroutines.CoroutineStart;
import oOOO0O0O.OooO.C0385OooOo0O;
import oOOO0O0O.Oooo0.DxDJysLV5r;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o.eyd3OXAZgV;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00OoOo.C2516DxDJysLV5r;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0OO.BsUTWEAMAI;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.o0oOoO.C6368HISPj7KHQ7;
import oOOO0O0O.o0oOoOOo.C6378HISPj7KHQ7;
import oOOO0O0O.o0oOoOOo.C6384eyd3OXAZgV;
import oOOO0O0O.o0oOoOoO.C6394HISPj7KHQ7;
import oOOO0O0O.o0oOoOoO.C6400OooO0o0;
import oOOO0O0O.o0oo00o.C6467Wja3o2vx62;
import oOOO0O0O.o0oo00o.C6468eyd3OXAZgV;
import oOOO0O0O.o0ooooo0.C7144HISPj7KHQ7;
import oOOO0O0O.o0oooooO.C7146HISPj7KHQ7;
import oOOO0O0O.oO0000oO.cWbN6pumKk;
import oOOO0O0O.oO000O0O.C7203OooOO0o;
import oOOO0O0O.oO000O0O.OooOO0;
import oOOO0O0O.oO0Ooooo.C8064SJowARcXwM;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8374OooOooO;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ExecutingSuccessActivity extends ParentBaseActivity {
    public static final /* synthetic */ int o0000OOO = 0;
    @Nullable
    private MasterDocsEntity FileHolderModelFinal;
    @NotNull
    private final C8218SJowARcXwM binding$delegate = HISPj7KHQ7.HISPj7KHQ7(LazyThreadSafetyMode.NONE, new C6468eyd3OXAZgV(this, 0));
    @NotNull
    private String filepath = "";
    @Nullable
    private C6384eyd3OXAZgV myAppInstant;
    @Nullable
    private OooOO0 noInternetDialog;
    @Nullable
    private cWbN6pumKk permissionManager;

    public static Unit OooO(ExecutingSuccessActivity executingSuccessActivity) {
        C7144HISPj7KHQ7 executingSuccessCallback;
        C6384eyd3OXAZgV eyd3oxazgv = executingSuccessActivity.myAppInstant;
        if (!(eyd3oxazgv == null || (executingSuccessCallback = eyd3oxazgv.getExecutingSuccessCallback()) == null)) {
            executingSuccessCallback.onHomeScreenClick();
        }
        executingSuccessActivity.finish();
        return Unit.INSTANCE;
    }

    public static Unit OooO0o(ExecutingSuccessActivity executingSuccessActivity, View view) {
        C8255OooO0o0.OooOOO0(view, "it");
        String str = null;
        com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.OooO0o((Bundle) null, "congrats_share");
        if (executingSuccessActivity.OooOOO0() != C6378HISPj7KHQ7.OooO()) {
            MasterDocsEntity masterDocsEntity = executingSuccessActivity.FileHolderModelFinal;
            if ((masterDocsEntity != null ? masterDocsEntity.getFilePath() : null) != null) {
                MasterDocsEntity masterDocsEntity2 = executingSuccessActivity.FileHolderModelFinal;
                if (masterDocsEntity2 != null) {
                    str = masterDocsEntity2.getFilePath();
                }
                C5505OooOOO0.o0000oO(executingSuccessActivity, new File(String.valueOf(str)));
            } else {
                C4651Wja3o2vx62.OoooOOO(R.string.file_not_found_or_invalid, executingSuccessActivity);
            }
        }
        return Unit.INSTANCE;
    }

    public static Unit OooO0o0(ExecutingSuccessActivity executingSuccessActivity, View view) {
        ArrayList<C7146HISPj7KHQ7> arraylistPdfToImage;
        Throwable th;
        ExecutingSuccessActivity executingSuccessActivity2 = executingSuccessActivity;
        C8255OooO0o0.OooOOO0(view, "it");
        String str = null;
        com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.OooO0o((Bundle) null, "congrats_whatsapp");
        if (executingSuccessActivity2.FileHolderModelFinal != null) {
            try {
                String str2 = executingSuccessActivity.getApplicationContext().getPackageName() + ".provider";
                MasterDocsEntity masterDocsEntity = executingSuccessActivity2.FileHolderModelFinal;
                if (masterDocsEntity != null) {
                    str = masterDocsEntity.getFilePath();
                }
                C8255OooO0o0.OooOO0(str);
                Uri uriForFile = FileProvider.getUriForFile(executingSuccessActivity2, str2, new File(str));
                Intent intent = new Intent("android.intent.action.SEND");
                intent.setType("application/pdf");
                intent.putExtra("android.intent.extra.STREAM", uriForFile);
                intent.addFlags(1);
                intent.setPackage("com.whatsapp");
                executingSuccessActivity2.startActivity(intent);
            } catch (ActivityNotFoundException unused) {
                Toast.makeText(executingSuccessActivity2, "WhatsApp is not installed on your device", 0).show();
            } catch (Exception e) {
                Toast.makeText(executingSuccessActivity2, "Error sharing file: " + e.getMessage(), 0).show();
            }
        } else {
            C6384eyd3OXAZgV eyd3oxazgv = executingSuccessActivity2.myAppInstant;
            if (!(eyd3oxazgv == null || (arraylistPdfToImage = eyd3oxazgv.getArraylistPdfToImage()) == null)) {
                int i = C6378HISPj7KHQ7.HISPj7KHQ7;
                ArrayList arrayList = new ArrayList();
                for (T next : arraylistPdfToImage) {
                    if (((C7146HISPj7KHQ7) next).eyd3OXAZgV) {
                        arrayList.add(next);
                    }
                }
                if (arrayList.isEmpty()) {
                    Toast.makeText(executingSuccessActivity2, "Please select at least one page to share", 0).show();
                } else {
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        C7146HISPj7KHQ7 hISPj7KHQ7 = (C7146HISPj7KHQ7) it2.next();
                        Uri uri = hISPj7KHQ7.Wja3o2vx62;
                        int i2 = hISPj7KHQ7.HISPj7KHQ7;
                        if (uri != null) {
                            try {
                                File file = new File(executingSuccessActivity.getCacheDir(), "share_temp_" + System.currentTimeMillis() + "_page_" + i2 + ".jpg");
                                InputStream openInputStream = executingSuccessActivity.getContentResolver().openInputStream(uri);
                                if (openInputStream != null) {
                                    try {
                                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                                        try {
                                            C8253OooO0Oo.OooOOOo(openInputStream, fileOutputStream, 8192);
                                            C8255OooO0o0.OooOOo0(fileOutputStream, (Throwable) null);
                                            C8255OooO0o0.OooOOo0(openInputStream, (Throwable) null);
                                        } catch (Throwable th2) {
                                            Throwable th3 = th2;
                                            C8255OooO0o0.OooOOo0(fileOutputStream, th);
                                            throw th3;
                                        }
                                    } catch (Throwable th4) {
                                        C8255OooO0o0.OooOOo0(openInputStream, th);
                                        throw th;
                                    } finally {
                                        th = th4;
                                    }
                                }
                                arrayList3.add(file);
                                arrayList2.add(FileProvider.getUriForFile(executingSuccessActivity2, executingSuccessActivity.getPackageName() + ".provider", file));
                            } catch (Exception e2) {
                                Log.e("PDFSharing", "Error preparing page " + i2, e2);
                            }
                        }
                    }
                    if (arrayList2.isEmpty()) {
                        Toast.makeText(executingSuccessActivity2, "Failed to prepare images for sharing", 0).show();
                        Iterator it3 = arrayList3.iterator();
                        while (it3.hasNext()) {
                            ((File) it3.next()).delete();
                        }
                    } else {
                        String OyIbF7L6XB = C2371HISPj7KHQ7.OyIbF7L6XB(executingSuccessActivity2.getString(R.string.sharecontent), C0810OooO0o.OooO0o("https://play.google.com/store/apps/details?id=", executingSuccessActivity.getPackageName()));
                        Intent intent2 = new Intent();
                        intent2.setAction("android.intent.action.SEND_MULTIPLE");
                        intent2.putParcelableArrayListExtra("android.intent.extra.STREAM", arrayList2);
                        intent2.putExtra("android.intent.extra.TEXT", OyIbF7L6XB);
                        intent2.setType("image/*");
                        intent2.addFlags(1);
                        try {
                            executingSuccessActivity2.startActivity(Intent.createChooser(intent2, "Share PDF pages via"));
                        } catch (Exception e3) {
                            Toast.makeText(executingSuccessActivity2, "Unable to share images: " + e3.getMessage(), 0).show();
                            Log.e("PDFSharing", "Error sharing", e3);
                            Iterator it4 = arrayList3.iterator();
                            while (it4.hasNext()) {
                                ((File) it4.next()).delete();
                            }
                        }
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static Unit OooO0oO(ExecutingSuccessActivity executingSuccessActivity, C6394HISPj7KHQ7 hISPj7KHQ7, View view) {
        C8255OooO0o0.OooOOO0(view, "it");
        String str = null;
        com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.OooO0o((Bundle) null, "congrats_rename");
        if (executingSuccessActivity.FileHolderModelFinal != null) {
            MasterDocsEntity masterDocsEntity = executingSuccessActivity.FileHolderModelFinal;
            if (masterDocsEntity != null) {
                str = masterDocsEntity.getName();
            }
            C8255OooO0o0.OooOO0(str);
            C7203OooOO0o oooOO0o = new C7203OooOO0o(executingSuccessActivity, C5505OooOOO0.o0000(str), new HISPj7KHQ7(executingSuccessActivity, hISPj7KHQ7));
            Window window = oooOO0o.getWindow();
            if (window != null) {
                Window window2 = oooOO0o.getWindow();
                if (window2 != null) {
                    C3038OoooO.OooOO0o(window2, 0);
                }
                window.setLayout(-1, -2);
                oooOO0o.show();
            } else {
                throw new IllegalStateException("Required value was null.".toString());
            }
        }
        return Unit.INSTANCE;
    }

    public static Unit OooO0oo(ExecutingSuccessActivity executingSuccessActivity, View view) {
        C7144HISPj7KHQ7 executingSuccessCallback;
        C7144HISPj7KHQ7 executingSuccessCallback2;
        C7144HISPj7KHQ7 executingSuccessCallback3;
        C7144HISPj7KHQ7 executingSuccessCallback4;
        C7144HISPj7KHQ7 executingSuccessCallback5;
        C7144HISPj7KHQ7 executingSuccessCallback6;
        C7144HISPj7KHQ7 executingSuccessCallback7;
        C8255OooO0o0.OooOOO0(view, "it");
        com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.OooO0o((Bundle) null, "congrats_new_cret");
        if (executingSuccessActivity.getIntent() != null) {
            int OooOOO0 = executingSuccessActivity.OooOOO0();
            if (OooOOO0 == C6378HISPj7KHQ7.OooOO0()) {
                C6384eyd3OXAZgV eyd3oxazgv = executingSuccessActivity.myAppInstant;
                if (!(eyd3oxazgv == null || (executingSuccessCallback7 = eyd3oxazgv.getExecutingSuccessCallback()) == null)) {
                    executingSuccessCallback7.onImageToPdfClick();
                }
                executingSuccessActivity.finish();
            } else if (OooOOO0 == C6378HISPj7KHQ7.OooOOO0()) {
                C6384eyd3OXAZgV eyd3oxazgv2 = executingSuccessActivity.myAppInstant;
                if (!(eyd3oxazgv2 == null || (executingSuccessCallback6 = eyd3oxazgv2.getExecutingSuccessCallback()) == null)) {
                    executingSuccessCallback6.onSplitPdfClick();
                }
                executingSuccessActivity.finish();
            } else if (OooOOO0 == C6378HISPj7KHQ7.OooO()) {
                C6384eyd3OXAZgV eyd3oxazgv3 = executingSuccessActivity.myAppInstant;
                if (!(eyd3oxazgv3 == null || (executingSuccessCallback5 = eyd3oxazgv3.getExecutingSuccessCallback()) == null)) {
                    executingSuccessCallback5.onPdfToImageClick();
                }
                executingSuccessActivity.finish();
            } else if (OooOOO0 == C6378HISPj7KHQ7.OooO0o0()) {
                C6384eyd3OXAZgV eyd3oxazgv4 = executingSuccessActivity.myAppInstant;
                if (!(eyd3oxazgv4 == null || (executingSuccessCallback4 = eyd3oxazgv4.getExecutingSuccessCallback()) == null)) {
                    executingSuccessCallback4.onCompressPdfClick();
                }
                executingSuccessActivity.finish();
            } else if (OooOOO0 == C6378HISPj7KHQ7.OooO0oO()) {
                C6384eyd3OXAZgV eyd3oxazgv5 = executingSuccessActivity.myAppInstant;
                if (!(eyd3oxazgv5 == null || (executingSuccessCallback3 = eyd3oxazgv5.getExecutingSuccessCallback()) == null)) {
                    executingSuccessCallback3.onMergePdfClick();
                }
                executingSuccessActivity.finish();
            } else if (OooOOO0 == C6378HISPj7KHQ7.OooO0o()) {
                C6384eyd3OXAZgV eyd3oxazgv6 = executingSuccessActivity.myAppInstant;
                if (!(eyd3oxazgv6 == null || (executingSuccessCallback2 = eyd3oxazgv6.getExecutingSuccessCallback()) == null)) {
                    executingSuccessCallback2.onLockPdfClick();
                }
                executingSuccessActivity.finish();
            } else if (OooOOO0 == C6378HISPj7KHQ7.OooOOOO()) {
                C6384eyd3OXAZgV eyd3oxazgv7 = executingSuccessActivity.myAppInstant;
                if (!(eyd3oxazgv7 == null || (executingSuccessCallback = eyd3oxazgv7.getExecutingSuccessCallback()) == null)) {
                    executingSuccessCallback.onUnlockPdfClick();
                }
                executingSuccessActivity.finish();
            }
        }
        return Unit.INSTANCE;
    }

    public static Unit OooOO0(ExecutingSuccessActivity executingSuccessActivity, View view) {
        boolean z;
        C8255OooO0o0.OooOOO0(view, "it");
        com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.OooO0o((Bundle) null, "congrats_open");
        if (executingSuccessActivity.OooOOO0() != C6378HISPj7KHQ7.OooO()) {
            MasterDocsEntity masterDocsEntity = executingSuccessActivity.FileHolderModelFinal;
            if (masterDocsEntity != null) {
                long id = masterDocsEntity.getId();
                String filePath = masterDocsEntity.getFilePath();
                File file = new File(filePath);
                try {
                    MuPDFCore muPDFCore = new MuPDFCore(executingSuccessActivity, filePath);
                    z = muPDFCore.needsPassword();
                    muPDFCore.stopAlerts();
                    muPDFCore.onDestroy();
                } catch (Exception unused) {
                    z = true;
                }
                if (z) {
                    C5505OooOOO0.o0000O0(0, executingSuccessActivity, masterDocsEntity, new BsUTWEAMAI(executingSuccessActivity, filePath, file, id));
                } else {
                    C5505OooOOO0.o00000O0(executingSuccessActivity, file, "", id, (DxDJysLV5r) null);
                }
            }
            kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helpers.HISPj7KHQ7.BsUTWEAMAI(), (C9869SJowARcXwM) null, (CoroutineStart) null, new ExecutingSuccessActivity$setupClickListeners$2$1$1(executingSuccessActivity, (C9872eyd3OXAZgV<? super ExecutingSuccessActivity$setupClickListeners$2$1$1>) null), 3);
        } else {
            String absolutePath = Environment.getExternalStorageDirectory().getAbsolutePath();
            String str = executingSuccessActivity.filepath;
            oOOO0O0O.oO0oOo00.OooOO0.o0000oO(str, absolutePath + RemoteSettings.FORWARD_SLASH_STRING);
            C4651Wja3o2vx62.OoooOOo(executingSuccessActivity, "Saved Successfully ");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0020, code lost:
        r1 = r1.getArraylistPdfToImage();
     */
    /* JADX WARNING: Removed duplicated region for block: B:117:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x009c  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x0150  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void OooOO0O(com.grow.pdfpro.ui.activities.ExecutingSuccessActivity r14) {
        /*
            oOOO0O0O.o0oOoOoO.HISPj7KHQ7 r0 = r14.OooOO0o()
            int r1 = r14.OooOOO0()
            int r2 = oOOO0O0O.o0oOoOOo.C6378HISPj7KHQ7.OooO()
            java.lang.String r3 = ","
            java.lang.String r4 = "."
            r5 = 0
            java.lang.String r6 = " - "
            java.lang.String r7 = "dd/mm/yyyy"
            java.lang.String r8 = "formatShortFileSize(...)"
            r9 = 0
            java.lang.String r10 = ""
            if (r1 != r2) goto L_0x0097
            oOOO0O0O.o0oOoOOo.eyd3OXAZgV r1 = r14.myAppInstant
            if (r1 == 0) goto L_0x002d
            java.util.ArrayList r1 = r1.getArraylistPdfToImage()
            if (r1 == 0) goto L_0x002d
            java.lang.Object r1 = r1.get(r5)
            oOOO0O0O.o0oooooO.HISPj7KHQ7 r1 = (oOOO0O0O.o0oooooO.C7146HISPj7KHQ7) r1
            goto L_0x002e
        L_0x002d:
            r1 = r9
        L_0x002e:
            if (r1 == 0) goto L_0x0033
            android.net.Uri r2 = r1.Wja3o2vx62
            goto L_0x0034
        L_0x0033:
            r2 = r9
        L_0x0034:
            java.lang.String r2 = java.lang.String.valueOf(r2)
            boolean r2 = oOOO0O0O.o0O000oo.C3595DxDJysLV5r.OooOOO0(r2)
            if (r2 == 0) goto L_0x0097
            java.io.File r2 = new java.io.File
            if (r1 == 0) goto L_0x0045
            android.net.Uri r1 = r1.Wja3o2vx62
            goto L_0x0046
        L_0x0045:
            r1 = r9
        L_0x0046:
            java.lang.String r1 = java.lang.String.valueOf(r1)
            r2.<init>(r1)
            androidx.appcompat.widget.AppCompatTextView r1 = r0.OooO0Oo
            java.lang.String r11 = r2.getName()
            java.lang.String r11 = r11.toString()
            r1.setText(r11)
            long r1 = r2.length()
            java.lang.String r1 = android.text.format.Formatter.formatShortFileSize(r14, r1)
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r8)
            java.lang.String r1 = oOOO0O0O.oO0oOo00.C8337OooOOo0.o00oO0o(r1, r3, r4, r5)
            java.text.SimpleDateFormat r2 = new java.text.SimpleDateFormat
            java.util.Locale r11 = java.util.Locale.getDefault()
            r2.<init>(r7, r11)
            java.util.Date r11 = new java.util.Date
            long r12 = java.lang.System.currentTimeMillis()
            r11.<init>(r12)
            java.lang.String r2 = r2.format(r11)
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            r11.append(r2)
            r11.append(r6)
            r11.append(r1)
            java.lang.String r2 = r11.toString()
            androidx.appcompat.widget.AppCompatTextView r11 = r0.OooO0o
            r11.setText(r2)
            goto L_0x0098
        L_0x0097:
            r1 = r10
        L_0x0098:
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity r2 = r14.FileHolderModelFinal
            if (r2 == 0) goto L_0x014a
            int r1 = r14.OooOOO0()
            int r2 = oOOO0O0O.o0oOoOOo.C6378HISPj7KHQ7.OooO()
            if (r1 != r2) goto L_0x00e5
            oOOO0O0O.o0oOoOOo.eyd3OXAZgV r1 = r14.myAppInstant
            if (r1 == 0) goto L_0x00b7
            java.util.ArrayList r1 = r1.getArraylistPdfToImage()
            if (r1 == 0) goto L_0x00b7
            java.lang.Object r1 = r1.get(r5)
            oOOO0O0O.o0oooooO.HISPj7KHQ7 r1 = (oOOO0O0O.o0oooooO.C7146HISPj7KHQ7) r1
            goto L_0x00b8
        L_0x00b7:
            r1 = r9
        L_0x00b8:
            if (r1 == 0) goto L_0x00bd
            android.net.Uri r2 = r1.Wja3o2vx62
            goto L_0x00be
        L_0x00bd:
            r2 = r9
        L_0x00be:
            java.lang.String r2 = java.lang.String.valueOf(r2)
            boolean r2 = oOOO0O0O.o0O000oo.C3595DxDJysLV5r.OooOOO0(r2)
            if (r2 == 0) goto L_0x0102
            java.io.File r2 = new java.io.File
            if (r1 == 0) goto L_0x00cf
            android.net.Uri r1 = r1.Wja3o2vx62
            goto L_0x00d0
        L_0x00cf:
            r1 = r9
        L_0x00d0:
            java.lang.String r1 = java.lang.String.valueOf(r1)
            r2.<init>(r1)
            androidx.appcompat.widget.AppCompatTextView r1 = r0.OooO0Oo
            java.lang.String r2 = r2.getName()
            java.lang.String r2 = r2.toString()
            r1.setText(r2)
            goto L_0x0102
        L_0x00e5:
            androidx.cardview.widget.CardView r1 = r0.R7N8DF4OVS
            r2 = 2131101308(0x7f06067c, float:1.7815022E38)
            int r2 = r14.getColor(r2)
            r1.setBackgroundColor(r2)
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity r1 = r14.FileHolderModelFinal
            if (r1 == 0) goto L_0x00fc
            java.lang.String r1 = r1.getName()
            if (r1 == 0) goto L_0x00fc
            goto L_0x00fd
        L_0x00fc:
            r1 = r10
        L_0x00fd:
            androidx.appcompat.widget.AppCompatTextView r2 = r0.OooO0Oo
            r2.setText(r1)
        L_0x0102:
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity r1 = r14.FileHolderModelFinal
            r11 = 0
            if (r1 == 0) goto L_0x010d
            long r1 = r1.getLength()
            goto L_0x010e
        L_0x010d:
            r1 = r11
        L_0x010e:
            java.lang.String r1 = android.text.format.Formatter.formatShortFileSize(r14, r1)
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r8)
            java.lang.String r1 = oOOO0O0O.oO0oOo00.C8337OooOOo0.o00oO0o(r1, r3, r4, r5)
            java.text.SimpleDateFormat r2 = new java.text.SimpleDateFormat
            java.util.Locale r3 = java.util.Locale.getDefault()
            r2.<init>(r7, r3)
            java.util.Date r3 = new java.util.Date
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity r4 = r14.FileHolderModelFinal
            if (r4 == 0) goto L_0x012c
            long r11 = r4.getLastModified()
        L_0x012c:
            r3.<init>(r11)
            java.lang.String r2 = r2.format(r3)
            androidx.appcompat.widget.AppCompatTextView r3 = r0.OooO0o
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r2)
            r4.append(r6)
            r4.append(r1)
            java.lang.String r2 = r4.toString()
            r3.setText(r2)
        L_0x014a:
            android.content.Intent r2 = r14.getIntent()
            if (r2 == 0) goto L_0x0409
            int r2 = r14.OooOOO0()
            int r3 = oOOO0O0O.o0oOoOOo.C6378HISPj7KHQ7.OooOO0()
            r4 = 2131231472(0x7f0802f0, float:1.8079026E38)
            r6 = 2131952896(0x7f130500, float:1.9542248E38)
            java.lang.String r7 = "tvShare"
            java.lang.String r8 = "conRename"
            if (r2 != r3) goto L_0x0194
            androidx.appcompat.widget.AppCompatImageView r1 = r0.cWbN6pumKk
            r1.setImageResource(r4)
            androidx.constraintlayout.widget.ConstraintLayout r1 = r0.eyd3OXAZgV
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r8)
            com.grow.commondata.utils.HISPj7KHQ7.DxDJysLV5r(r1)
            androidx.appcompat.widget.AppCompatTextView r1 = r0.OooO0o0
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r7)
            com.grow.commondata.utils.HISPj7KHQ7.DxDJysLV5r(r1)
            java.lang.String r1 = oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooOo0o(r6, r14)
            androidx.appcompat.widget.AppCompatTextView r0 = r0.OooO0OO
            r0.setText(r1)
            oOOO0O0O.o0oOoOoO.HISPj7KHQ7 r0 = r14.OooOO0o()
            androidx.appcompat.widget.AppCompatTextView r0 = r0.OooO0O0
            r1 = 2131953964(0x7f13092c, float:1.9544414E38)
            java.lang.String r14 = oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooOo0o(r1, r14)
            r0.setText(r14)
            goto L_0x0409
        L_0x0194:
            int r3 = oOOO0O0O.o0oOoOOo.C6378HISPj7KHQ7.OooO()
            if (r2 != r3) goto L_0x01f9
            androidx.appcompat.widget.AppCompatImageView r1 = r0.cWbN6pumKk
            oOOO0O0O.o0oOoOOo.eyd3OXAZgV r2 = r14.myAppInstant
            if (r2 == 0) goto L_0x01b1
            java.util.ArrayList r2 = r2.getArraylistPdfToImage()
            if (r2 == 0) goto L_0x01b1
            java.lang.Object r2 = r2.get(r5)
            oOOO0O0O.o0oooooO.HISPj7KHQ7 r2 = (oOOO0O0O.o0oooooO.C7146HISPj7KHQ7) r2
            if (r2 == 0) goto L_0x01b1
            android.net.Uri r2 = r2.Wja3o2vx62
            goto L_0x01b2
        L_0x01b1:
            r2 = r9
        L_0x01b2:
            r1.setImageURI(r2)
            androidx.constraintlayout.widget.ConstraintLayout r1 = r0.eyd3OXAZgV
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r8)
            com.grow.commondata.utils.HISPj7KHQ7.HISPj7KHQ7(r1)
            androidx.appcompat.widget.AppCompatTextView r1 = r0.OooO0o0
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r7)
            com.grow.commondata.utils.HISPj7KHQ7.HISPj7KHQ7(r1)
            r1 = 2131953125(0x7f1305e5, float:1.9542712E38)
            java.lang.String r1 = oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooOo0o(r1, r14)
            androidx.appcompat.widget.AppCompatTextView r2 = r0.OooO0OO
            r2.setText(r1)
            oOOO0O0O.o0oOoOOo.eyd3OXAZgV r1 = r14.myAppInstant
            if (r1 == 0) goto L_0x01e3
            java.util.ArrayList r1 = r1.getArraylistPdfToImage()
            if (r1 == 0) goto L_0x01e3
            int r1 = r1.size()
            java.lang.Integer r9 = java.lang.Integer.valueOf(r1)
        L_0x01e3:
            java.lang.String r1 = java.lang.String.valueOf(r9)
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            r2 = 2131953952(0x7f130920, float:1.954439E38)
            java.lang.String r14 = r14.getString(r2, r1)
            androidx.appcompat.widget.AppCompatTextView r0 = r0.OooO0O0
            r0.setText(r14)
            goto L_0x0409
        L_0x01f9:
            int r3 = oOOO0O0O.o0oOoOOo.C6378HISPj7KHQ7.OooO0o0()
            if (r2 != r3) goto L_0x0332
            androidx.appcompat.widget.AppCompatImageView r2 = r0.cWbN6pumKk
            android.graphics.drawable.Drawable r3 = r14.getDrawable(r4)
            r2.setImageDrawable(r3)
            androidx.constraintlayout.widget.ConstraintLayout r2 = r0.eyd3OXAZgV
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r2, r8)
            com.grow.commondata.utils.HISPj7KHQ7.DxDJysLV5r(r2)
            androidx.appcompat.widget.AppCompatTextView r2 = r0.OooO0o0
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r2, r7)
            com.grow.commondata.utils.HISPj7KHQ7.DxDJysLV5r(r2)
            java.lang.String r2 = oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooOo0o(r6, r14)
            androidx.appcompat.widget.AppCompatTextView r3 = r0.OooO0OO
            r3.setText(r2)
            oOOO0O0O.o0oOoOOo.eyd3OXAZgV r2 = r14.myAppInstant
            if (r2 == 0) goto L_0x0229
            kotlin.Pair r9 = r2.getCompressData()
        L_0x0229:
            r2 = 2131952014(0x7f13018e, float:1.9540459E38)
            androidx.appcompat.widget.AppCompatTextView r0 = r0.OooO0O0
            if (r9 == 0) goto L_0x0326
            oOOO0O0O.o0oOoOOo.eyd3OXAZgV r3 = r14.myAppInstant
            if (r3 == 0) goto L_0x0244
            kotlin.Pair r3 = r3.getCompressData()
            if (r3 == 0) goto L_0x0244
            java.lang.Object r3 = r3.getFirst()
            java.lang.String r3 = (java.lang.String) r3
            if (r3 != 0) goto L_0x0243
            goto L_0x0244
        L_0x0243:
            r10 = r3
        L_0x0244:
            oOOO0O0O.o0oOoOOo.eyd3OXAZgV r3 = r14.myAppInstant
            java.lang.String r4 = "0%"
            if (r3 == 0) goto L_0x0258
            kotlin.Pair r3 = r3.getCompressData()
            if (r3 == 0) goto L_0x0258
            java.lang.Object r3 = r3.getSecond()
            java.lang.String r3 = (java.lang.String) r3
            if (r3 != 0) goto L_0x0259
        L_0x0258:
            r3 = r4
        L_0x0259:
            boolean r6 = r3.equals(r4)
            java.lang.String r7 = " "
            java.lang.String r8 = ")"
            java.lang.String r9 = " → "
            java.lang.String r11 = " ("
            r12 = 2131953056(0x7f1305a0, float:1.9542572E38)
            if (r6 == 0) goto L_0x028a
            java.lang.String r6 = oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooOo0o(r12, r14)
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            r13.append(r6)
            r13.append(r11)
            r13.append(r10)
            r13.append(r9)
            r13.append(r1)
            r13.append(r8)
            java.lang.String r6 = r13.toString()
            goto L_0x02a6
        L_0x028a:
            java.lang.String r6 = oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooOo0o(r12, r14)
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            r13.append(r6)
            r13.append(r7)
            r13.append(r3)
            r13.append(r11)
            r13.append(r10)
            java.lang.String r6 = oOOO0O0O.OoooOoo.C0810OooO0o.OooOO0O(r13, r9, r1, r8)
        L_0x02a6:
            android.text.SpannableString r8 = new android.text.SpannableString
            r8.<init>(r6)
            r6 = 2131099722(0x7f06004a, float:1.7811805E38)
            int r6 = oOOO0O0O.o000OOo0.Wja3o2vx62.getColor(r14, r6)
            java.lang.String r9 = "#00BA00"
            int r9 = android.graphics.Color.parseColor(r9)
            r11 = 2131099924(0x7f060114, float:1.7812215E38)
            int r11 = oOOO0O0O.o000OOo0.Wja3o2vx62.getColor(r14, r11)
            r13 = 2131099706(0x7f06003a, float:1.7811773E38)
            int r13 = oOOO0O0O.o000OOo0.Wja3o2vx62.getColor(r14, r13)
            java.lang.String r12 = oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooOo0o(r12, r14)
            java.lang.String r7 = r12.concat(r7)
            int r7 = r7.length()
            android.text.style.ForegroundColorSpan r12 = new android.text.style.ForegroundColorSpan
            r12.<init>(r6)
            r6 = 33
            r8.setSpan(r12, r5, r7, r6)
            boolean r4 = r3.equals(r4)
            if (r4 != 0) goto L_0x031a
            int r14 = r3.length()
            int r14 = r14 + r7
            int r2 = r14 + 2
            int r3 = r10.length()
            int r3 = r3 + r2
            int r4 = r3 + 3
            int r1 = r1.length()
            int r1 = r1 + r4
            android.text.style.ForegroundColorSpan r5 = new android.text.style.ForegroundColorSpan
            r5.<init>(r9)
            r8.setSpan(r5, r7, r14, r6)
            android.text.style.ForegroundColorSpan r14 = new android.text.style.ForegroundColorSpan
            r14.<init>(r11)
            r8.setSpan(r14, r2, r3, r6)
            android.text.style.ForegroundColorSpan r14 = new android.text.style.ForegroundColorSpan
            r14.<init>(r11)
            r8.setSpan(r14, r3, r4, r6)
            android.text.style.ForegroundColorSpan r14 = new android.text.style.ForegroundColorSpan
            r14.<init>(r13)
            r8.setSpan(r14, r4, r1, r6)
            r0.setText(r8)
            goto L_0x0409
        L_0x031a:
            java.lang.String r14 = r14.getString(r2)
            r0.setText(r14)
            r0.setBackgroundResource(r5)
            goto L_0x0409
        L_0x0326:
            java.lang.String r14 = r14.getString(r2)
            r0.setText(r14)
            r0.setBackgroundResource(r5)
            goto L_0x0409
        L_0x0332:
            int r1 = oOOO0O0O.o0oOoOOo.C6378HISPj7KHQ7.OooO0oO()
            if (r2 != r1) goto L_0x0368
            androidx.appcompat.widget.AppCompatImageView r1 = r0.cWbN6pumKk
            android.graphics.drawable.Drawable r2 = r14.getDrawable(r4)
            r1.setImageDrawable(r2)
            androidx.constraintlayout.widget.ConstraintLayout r1 = r0.eyd3OXAZgV
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r8)
            com.grow.commondata.utils.HISPj7KHQ7.DxDJysLV5r(r1)
            androidx.appcompat.widget.AppCompatTextView r1 = r0.OooO0o0
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r7)
            com.grow.commondata.utils.HISPj7KHQ7.DxDJysLV5r(r1)
            java.lang.String r1 = oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooOo0o(r6, r14)
            androidx.appcompat.widget.AppCompatTextView r2 = r0.OooO0OO
            r2.setText(r1)
            r1 = 2131953966(0x7f13092e, float:1.9544418E38)
            java.lang.String r14 = oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooOo0o(r1, r14)
            androidx.appcompat.widget.AppCompatTextView r0 = r0.OooO0O0
            r0.setText(r14)
            goto L_0x0409
        L_0x0368:
            int r1 = oOOO0O0O.o0oOoOOo.C6378HISPj7KHQ7.OooOOO0()
            if (r2 != r1) goto L_0x039d
            androidx.appcompat.widget.AppCompatImageView r1 = r0.cWbN6pumKk
            android.graphics.drawable.Drawable r2 = r14.getDrawable(r4)
            r1.setImageDrawable(r2)
            androidx.constraintlayout.widget.ConstraintLayout r1 = r0.eyd3OXAZgV
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r8)
            com.grow.commondata.utils.HISPj7KHQ7.DxDJysLV5r(r1)
            androidx.appcompat.widget.AppCompatTextView r1 = r0.OooO0o0
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r7)
            com.grow.commondata.utils.HISPj7KHQ7.DxDJysLV5r(r1)
            java.lang.String r1 = oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooOo0o(r6, r14)
            androidx.appcompat.widget.AppCompatTextView r2 = r0.OooO0OO
            r2.setText(r1)
            r1 = 2131953967(0x7f13092f, float:1.954442E38)
            java.lang.String r14 = oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooOo0o(r1, r14)
            androidx.appcompat.widget.AppCompatTextView r0 = r0.OooO0O0
            r0.setText(r14)
            goto L_0x0409
        L_0x039d:
            int r1 = oOOO0O0O.o0oOoOOo.C6378HISPj7KHQ7.OooO0o()
            if (r2 != r1) goto L_0x03d5
            androidx.appcompat.widget.AppCompatImageView r1 = r0.cWbN6pumKk
            r2 = 2131231749(0x7f080405, float:1.8079588E38)
            android.graphics.drawable.Drawable r2 = r14.getDrawable(r2)
            r1.setImageDrawable(r2)
            androidx.constraintlayout.widget.ConstraintLayout r1 = r0.eyd3OXAZgV
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r8)
            com.grow.commondata.utils.HISPj7KHQ7.DxDJysLV5r(r1)
            androidx.appcompat.widget.AppCompatTextView r1 = r0.OooO0o0
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r7)
            com.grow.commondata.utils.HISPj7KHQ7.DxDJysLV5r(r1)
            java.lang.String r1 = oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooOo0o(r6, r14)
            androidx.appcompat.widget.AppCompatTextView r2 = r0.OooO0OO
            r2.setText(r1)
            r1 = 2131953965(0x7f13092d, float:1.9544416E38)
            java.lang.String r14 = oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooOo0o(r1, r14)
            androidx.appcompat.widget.AppCompatTextView r0 = r0.OooO0O0
            r0.setText(r14)
            goto L_0x0409
        L_0x03d5:
            int r1 = oOOO0O0O.o0oOoOOo.C6378HISPj7KHQ7.OooOOOO()
            if (r2 != r1) goto L_0x0409
            androidx.appcompat.widget.AppCompatImageView r1 = r0.cWbN6pumKk
            android.graphics.drawable.Drawable r2 = r14.getDrawable(r4)
            r1.setImageDrawable(r2)
            androidx.constraintlayout.widget.ConstraintLayout r1 = r0.eyd3OXAZgV
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r8)
            com.grow.commondata.utils.HISPj7KHQ7.DxDJysLV5r(r1)
            androidx.appcompat.widget.AppCompatTextView r1 = r0.OooO0o0
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r7)
            com.grow.commondata.utils.HISPj7KHQ7.DxDJysLV5r(r1)
            java.lang.String r1 = oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooOo0o(r6, r14)
            androidx.appcompat.widget.AppCompatTextView r2 = r0.OooO0OO
            r2.setText(r1)
            r1 = 2131953968(0x7f130930, float:1.9544422E38)
            java.lang.String r14 = oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooOo0o(r1, r14)
            androidx.appcompat.widget.AppCompatTextView r0 = r0.OooO0O0
            r0.setText(r14)
        L_0x0409:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.grow.pdfpro.ui.activities.ExecutingSuccessActivity.OooOO0O(com.grow.pdfpro.ui.activities.ExecutingSuccessActivity):void");
    }

    public final C6394HISPj7KHQ7 OooOO0o() {
        return (C6394HISPj7KHQ7) this.binding$delegate.getValue();
    }

    public final MasterDocsEntity OooOOO() {
        return this.FileHolderModelFinal;
    }

    public final int OooOOO0() {
        Intent intent = getIntent();
        if (intent != null) {
            return intent.getIntExtra("TOOL_TYPE", 0);
        }
        return 0;
    }

    public final void OooOOOO(MasterDocsEntity masterDocsEntity) {
        this.FileHolderModelFinal = masterDocsEntity;
    }

    public final void onBackPressedCallback(boolean z) {
    }

    /* JADX WARNING: type inference failed for: r14v4, types: [oOOO0O0O.oO0000oO.cWbN6pumKk, java.lang.Object] */
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView((View) OooOO0o().HISPj7KHQ7());
        com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.OooO0Oo(R.string.screen_executing_success, this);
        ? obj = new Object();
        this.permissionManager = obj;
        obj.cWbN6pumKk(this);
        if (C8255OooO0o0.OooO0oO(this)) {
            OooOO0 oooOO0 = new OooOO0(this, this.permissionManager, false, new C6368HISPj7KHQ7(4), 4);
            oooOO0.show();
            this.noInternetDialog = oooOO0;
        }
        C6378HISPj7KHQ7.OooOo0o(2);
        StatusbarColorUpdate(getColor(R.color.success_screen));
        this.myAppInstant = C6384eyd3OXAZgV.getInstance();
        this.filepath = String.valueOf(getIntent().getStringExtra("FilePath"));
        C6394HISPj7KHQ7 OooOO0o = OooOO0o();
        LottieAnimationView lottieAnimationView = OooOO0o.OyIbF7L6XB;
        C8255OooO0o0.OooOO0o(lottieAnimationView, "loadingViewFile");
        com.grow.commondata.utils.HISPj7KHQ7.DxDJysLV5r(lottieAnimationView);
        LottieAnimationView lottieAnimationView2 = OooOO0o.OyIbF7L6XB;
        C8064SJowARcXwM.Wja3o2vx62(lottieAnimationView2, this, "pdf_execute_loader", R.drawable.img_executing_success, false);
        lottieAnimationView2.SJowARcXwM(new C0385OooOo0O(this, 11));
        LottieAnimationView lottieAnimationView3 = OooOO0o.SJowARcXwM;
        C8255OooO0o0.OooOO0o(lottieAnimationView3, "koffitlotti");
        com.grow.commondata.utils.HISPj7KHQ7.DxDJysLV5r(lottieAnimationView3);
        C8064SJowARcXwM.Wja3o2vx62(lottieAnimationView3, this, "koffiet_anim", 0, false);
        C9591OooOO0o.SJowARcXwM(getOnBackPressedDispatcher(), (LifecycleOwner) null, new C6467Wja3o2vx62(this, 0), 3);
        C6394HISPj7KHQ7 OooOO0o2 = OooOO0o();
        AppCompatTextView appCompatTextView = OooOO0o2.OooO0OO;
        C8255OooO0o0.OooOO0o(appCompatTextView, "tvOpen");
        com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(appCompatTextView, new C6467Wja3o2vx62(this, 1));
        AppCompatTextView appCompatTextView2 = OooOO0o2.OooO0o0;
        C8255OooO0o0.OooOO0o(appCompatTextView2, "tvShare");
        com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(appCompatTextView2, new C6467Wja3o2vx62(this, 2));
        C6400OooO0o0 oooO0o0 = OooOO0o2.OooO00o;
        ImageView imageView = oooO0o0.HISPj7KHQ7;
        C8255OooO0o0.OooOO0o(imageView, "btnBack");
        com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(imageView, new C6467Wja3o2vx62(this, 3));
        AppCompatImageView appCompatImageView = oooO0o0.Wja3o2vx62;
        C8255OooO0o0.OooOO0o(appCompatImageView, "btnHome");
        com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(appCompatImageView, new C6467Wja3o2vx62(this, 4));
        ConstraintLayout constraintLayout = OooOO0o2.eyd3OXAZgV;
        C8255OooO0o0.OooOO0o(constraintLayout, "conRename");
        com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(constraintLayout, new C2516DxDJysLV5r(16, this, OooOO0o2));
        ConstraintLayout constraintLayout2 = OooOO0o2.Wja3o2vx62;
        C8255OooO0o0.OooOO0o(constraintLayout2, "conNewCreate");
        com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(constraintLayout2, new C6467Wja3o2vx62(this, 5));
        ConstraintLayout constraintLayout3 = OooOO0o2.DxDJysLV5r;
        C8255OooO0o0.OooOO0o(constraintLayout3, "conWhatsapp");
        com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(constraintLayout3, new C6467Wja3o2vx62(this, 6));
        ConstraintLayout constraintLayout4 = OooOO0o2.HISPj7KHQ7;
        C8255OooO0o0.OooOO0o(constraintLayout4, "conMore");
        com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(constraintLayout4, new C6467Wja3o2vx62(this, 7));
        AdsControlModel HISPj7KHQ7 = eyd3OXAZgV.HISPj7KHQ7();
        com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV.OooO(this, C3607eyd3OXAZgV.OooOo0o(R.string.screen_cong, this), HISPj7KHQ7.getType().getSmallType(), HISPj7KHQ7.getControl().getCongratulationScreen().getNativeBannerEnabled(), AdsLocalExtKt.Wja3o2vx62(this, HISPj7KHQ7.getType().getSmallType(), EventKeys.success_result, 4), OooOO0o().BsUTWEAMAI, false, new C6368HISPj7KHQ7(6), new C6368HISPj7KHQ7(7), 1808);
        kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(C6887OooO0oo.HISPj7KHQ7(C8374OooOooO.Wja3o2vx62()), (C9869SJowARcXwM) null, (CoroutineStart) null, new ExecutingSuccessActivity$onCreate$$inlined$callInCoroutine$1((C9872eyd3OXAZgV) null, this, this), 3);
    }

    public final void onResume() {
        super.onResume();
        if (PreferenceHolder.INSTANCE.isSubscribed(this)) {
            FrameLayout frameLayout = OooOO0o().BsUTWEAMAI;
            C8255OooO0o0.OooOO0o(frameLayout, "flNative");
            if (frameLayout.getVisibility() == 0) {
                FrameLayout frameLayout2 = OooOO0o().BsUTWEAMAI;
                C8255OooO0o0.OooOO0o(frameLayout2, "flNative");
                com.grow.commondata.utils.HISPj7KHQ7.HISPj7KHQ7(frameLayout2);
            }
        }
    }
}
