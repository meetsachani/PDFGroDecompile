package com.moloco.sdk.internal.publisher;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.util.Base64;
import com.five_corp.ad.internal.soundstate.b;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.play.core.install.InstallException;
import com.grow.common.utilities.ads.NativeAdListener;
import com.grow.pdfpro.listener.OpeningDocumentListener;
import com.itextpdf.text.ExceptionConverter;
import com.itextpdf.text.pdf.PdfAcroForm;
import com.itextpdf.text.pdf.PdfAnnotation;
import com.itextpdf.text.pdf.PdfArray;
import com.itextpdf.text.pdf.PdfDate;
import com.itextpdf.text.pdf.PdfFormField;
import com.itextpdf.text.pdf.PdfName;
import com.itextpdf.text.pdf.PdfObject;
import com.itextpdf.text.pdf.PdfRectangle;
import com.itextpdf.text.pdf.SJowARcXwM;
import com.itextpdf.text.xml.xmp.LangAlt;
import com.itextpdf.text.xml.xmp.PdfSchema;
import com.itextpdf.text.xml.xmp.XmpBasicSchema;
import com.itextpdf.xmp.XMPException;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.eyd3OXAZgV;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.a;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6940OooO0oo;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.OooO;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview.Wja3o2vx62;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.ChooseFileActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.ViewOfficeActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.CoroutineStart;
import oOOO0O0O.Oooo0.DxDJysLV5r;
import oOOO0O0O.o000OOo.C1440DxDJysLV5r;
import oOOO0O0O.o000OOo.C1443Wja3o2vx62;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00O00o.C1947OooOO0;
import oOOO0O0O.o00oo000.OooO0O0;
import oOOO0O0O.o00ooOoO.C3419BsUTWEAMAI;
import oOOO0O0O.o0OOOO00.BsUTWEAMAI;
import oOOO0O0O.o0OOOO0o.HISPj7KHQ7;
import oOOO0O0O.o0OOOOo.C4030OooO0oo;
import oOOO0O0O.o0Ooo0O.C5327HISPj7KHQ7;
import oOOO0O0O.o0Ooo0O.C5345SJowARcXwM;
import oOOO0O0O.o0Ooo0O.C5346Wja3o2vx62;
import oOOO0O0O.o0Ooo0Oo.C5352DxDJysLV5r;
import oOOO0O0O.o0Ooo0Oo.C5354R7N8DF4OVS;
import oOOO0O0O.o0Ooo0Oo.C5355Wja3o2vx62;
import oOOO0O0O.o0Ooo0Oo.C5356eyd3OXAZgV;
import oOOO0O0O.o0oOoOOo.C6378HISPj7KHQ7;
import oOOO0O0O.o0oOoo.C6412SJowARcXwM;
import oOOO0O0O.o0oo0OoO.C6600OooOo00;
import oOOO0O0O.o0oo0ooo.C6650OooOOO;
import oOOO0O0O.o0ooO0OO.C6762o00000Oo;
import oOOO0O0O.o0ooo0o.C6831Wja3o2vx62;
import oOOO0O0O.o0ooo0oo.C6836OooO00o;
import oOOO0O0O.o0oooO0.C6849DxDJysLV5r;
import oOOO0O0O.o0oooO0.C6851Wja3o2vx62;
import oOOO0O0O.o0oooOoO.C7077Wja3o2vx62;
import oOOO0O0O.oO0OOO0O.C7804OooO0Oo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import oOOO0O0O.oO0oOo00.OooOO0O;
import oOOO0O0O.oO0oOooo.C8524OooO0o0;
import oOOO0O0O.oO0oOooo.C8529R7N8DF4OVS;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class R7N8DF4OVS implements eyd3OXAZgV, C1443Wja3o2vx62, OnSuccessListener, NativeAdListener, C6412SJowARcXwM, OpeningDocumentListener {
    public Object o0000OO;
    public final /* synthetic */ int o0000OO0;
    public Object o0000OOO;
    public Object o0000OOo;

    public R7N8DF4OVS() {
        this.o0000OO0 = 19;
        this.o0000OO = new int[16];
        this.o0000OOO = new int[16];
        this.o0000OOo = new int[16];
    }

    public void BsUTWEAMAI(boolean z) {
        HISPj7KHQ7 hISPj7KHQ7;
        ArrayList arrayList;
        synchronized (this.o0000OO) {
            HISPj7KHQ7 hISPj7KHQ72 = (HISPj7KHQ7) this.o0000OOO;
            hISPj7KHQ7 = new HISPj7KHQ7(hISPj7KHQ72.HISPj7KHQ7, z ? 2 : 3, hISPj7KHQ72.eyd3OXAZgV, hISPj7KHQ72.DxDJysLV5r);
            this.o0000OOO = hISPj7KHQ7;
            oOOO0O0O.o0OO0oo0.R7N8DF4OVS r7n8df4ovs = (oOOO0O0O.o0OO0oo0.R7N8DF4OVS) this.o0000OOo;
            r7n8df4ovs.getClass();
            arrayList = new ArrayList();
            r7n8df4ovs.Wja3o2vx62(arrayList);
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            com.five_corp.ad.HISPj7KHQ7 hISPj7KHQ73 = (com.five_corp.ad.HISPj7KHQ7) ((b) it2.next());
            hISPj7KHQ73.getClass();
            hISPj7KHQ73.DxDJysLV5r.post(new C3419BsUTWEAMAI(21, hISPj7KHQ73, hISPj7KHQ7));
        }
    }

    public HISPj7KHQ7 DxDJysLV5r() {
        HISPj7KHQ7 hISPj7KHQ7;
        synchronized (this.o0000OO) {
            hISPj7KHQ7 = (HISPj7KHQ7) this.o0000OOO;
        }
        return hISPj7KHQ7;
    }

    public void HISPj7KHQ7(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.HISPj7KHQ7 hISPj7KHQ7) {
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "internalError");
        SJowARcXwM sJowARcXwM = (SJowARcXwM) this.o0000OO;
        kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(sJowARcXwM.o0000o0, (C9869SJowARcXwM) null, (CoroutineStart) null, new d$d$a$b(sJowARcXwM, (C6893OooOo0) this.o0000OOO, hISPj7KHQ7, (C9872eyd3OXAZgV<? super d$d$a$b>) null), 3);
    }

    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:8:0x0041 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public javax.crypto.Cipher OooO00o() {
        /*
            r9 = this;
            java.lang.Object r0 = r9.o0000OO
            oOOO0O0O.oOO00OOO.HISPj7KHQ7 r0 = (oOOO0O0O.oOO00OOO.HISPj7KHQ7) r0
            oOOO0O0O.oO0oooOo.OooO r1 = r0.OooO00o()
            java.lang.Object r2 = r9.o0000OOo
            oOOO0O0O.ooooOoOo.eyd3OXAZgV r2 = (oOOO0O0O.ooooOoOo.C10071eyd3OXAZgV) r2
            javax.crypto.Cipher r1 = r2.eyd3OXAZgV(r1)
            oOOO0O0O.oO0oooOo.cWbN6pumKk r3 = r0.OooO0OO()
            oOOO0O0O.oO0oooOo.OooO r4 = r0.OooO00o()
            java.lang.String r4 = r4.OooOOO()
            java.lang.String r5 = "1.3.6.1.4.1.188.7.1.1.2"
            java.lang.Object r6 = r9.o0000OOO
            java.security.Key r6 = (java.security.Key) r6
            r7 = 2
            if (r3 == 0) goto L_0x009c
            boolean r8 = r3 instanceof oOOO0O0O.oO0oooOo.C8818OooO0o0
            if (r8 != 0) goto L_0x009c
            oOOO0O0O.oO0oooOo.OooO r0 = r0.OooO00o()     // Catch:{ NoSuchAlgorithmException -> 0x0051 }
            java.security.AlgorithmParameters r0 = r2.HISPj7KHQ7(r0)     // Catch:{ NoSuchAlgorithmException -> 0x0051 }
            int r2 = oOOO0O0O.ooooOoOo.C10067HISPj7KHQ7.HISPj7KHQ7     // Catch:{ NoSuchAlgorithmException -> 0x0051 }
            oOOO0O0O.oO0oooOo.OooOOO0 r2 = r3.BsUTWEAMAI()     // Catch:{ Exception -> 0x0041 }
            byte[] r2 = r2.getEncoded()     // Catch:{ Exception -> 0x0041 }
            java.lang.String r8 = "ASN.1"
            r0.init(r2, r8)     // Catch:{ Exception -> 0x0041 }
            goto L_0x004c
        L_0x0041:
            oOOO0O0O.oO0oooOo.OooOOO0 r2 = r3.BsUTWEAMAI()     // Catch:{ IOException -> 0x0053 }
            byte[] r2 = r2.getEncoded()     // Catch:{ IOException -> 0x0053 }
            r0.init(r2)     // Catch:{ IOException -> 0x0053 }
        L_0x004c:
            r1.init(r7, r6, r0)     // Catch:{ NoSuchAlgorithmException -> 0x0051 }
            goto L_0x00cf
        L_0x0051:
            r0 = move-exception
            goto L_0x005c
        L_0x0053:
            r0 = move-exception
            org.bouncycastle.cms.CMSException r2 = new org.bouncycastle.cms.CMSException     // Catch:{ NoSuchAlgorithmException -> 0x0051 }
            java.lang.String r8 = "error encoding algorithm parameters."
            r2.<init>(r8, r0)     // Catch:{ NoSuchAlgorithmException -> 0x0051 }
            throw r2     // Catch:{ NoSuchAlgorithmException -> 0x0051 }
        L_0x005c:
            oOOO0O0O.oO0oooOo.OooO r2 = oOOO0O0O.ooooO000.C10020Wja3o2vx62.HISPj7KHQ7
            java.lang.String r2 = r2.OooOOO()
            boolean r2 = r4.equals(r2)
            if (r2 != 0) goto L_0x0090
            java.lang.String r2 = oOOO0O0O.ooooO000.C10009DxDJysLV5r.HISPj7KHQ7
            boolean r2 = r4.equals(r2)
            if (r2 != 0) goto L_0x0090
            boolean r2 = r4.equals(r5)
            if (r2 != 0) goto L_0x0090
            java.lang.String r2 = oOOO0O0O.ooooO000.C10009DxDJysLV5r.Wja3o2vx62
            boolean r2 = r4.equals(r2)
            if (r2 != 0) goto L_0x0090
            java.lang.String r2 = oOOO0O0O.ooooO000.C10009DxDJysLV5r.eyd3OXAZgV
            boolean r2 = r4.equals(r2)
            if (r2 != 0) goto L_0x0090
            java.lang.String r2 = oOOO0O0O.ooooO000.C10009DxDJysLV5r.DxDJysLV5r
            boolean r2 = r4.equals(r2)
            if (r2 == 0) goto L_0x008f
            goto L_0x0090
        L_0x008f:
            throw r0
        L_0x0090:
            javax.crypto.spec.IvParameterSpec r0 = new javax.crypto.spec.IvParameterSpec
            oOOO0O0O.oO0oooOo.OooOO0 r2 = oOOO0O0O.oO0oooOo.C8821OooOO0.OooOO0O(r3)
            byte[] r2 = r2.o0000OO0
            r0.<init>(r2)
            goto L_0x00cc
        L_0x009c:
            oOOO0O0O.oO0oooOo.OooO r0 = oOOO0O0O.ooooO000.C10020Wja3o2vx62.HISPj7KHQ7
            java.lang.String r0 = r0.OooOOO()
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L_0x00c3
            java.lang.String r0 = oOOO0O0O.ooooO000.C10009DxDJysLV5r.HISPj7KHQ7
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L_0x00c3
            boolean r0 = r4.equals(r5)
            if (r0 != 0) goto L_0x00c3
            java.lang.String r0 = "1.2.840.113533.7.66.10"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L_0x00bf
            goto L_0x00c3
        L_0x00bf:
            r1.init(r7, r6)
            goto L_0x00cf
        L_0x00c3:
            javax.crypto.spec.IvParameterSpec r0 = new javax.crypto.spec.IvParameterSpec
            r2 = 8
            byte[] r2 = new byte[r2]
            r0.<init>(r2)
        L_0x00cc:
            r1.init(r7, r6, r0)
        L_0x00cf:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.internal.publisher.R7N8DF4OVS.OooO00o():javax.crypto.Cipher");
    }

    public void OooO0O0() {
        C4030OooO0oo oooO0oo = (C4030OooO0oo) this.o0000OOo;
        Objects.requireNonNull(oooO0oo);
        ((Handler) this.o0000OOO).post(new oOOO0O0O.o0OOOO00.eyd3OXAZgV(oooO0oo, 1));
    }

    public PdfArray OooO0OO(SJowARcXwM sJowARcXwM, C6650OooOOO oooOOO) {
        HashSet<C6762o00000Oo> templates;
        PdfArray pdfArray = new PdfArray();
        int eyd3OXAZgV = oooOOO.eyd3OXAZgV() % 360;
        int i = sJowARcXwM.o0000o0O;
        for (int i2 = 0; i2 < ((ArrayList) this.o0000OOO).size(); i2++) {
            PdfAnnotation pdfAnnotation = (PdfAnnotation) ((ArrayList) this.o0000OOO).get(i2);
            if (pdfAnnotation.getPlaceInPage() > i) {
                ((ArrayList) this.o0000OOo).add(pdfAnnotation);
            } else {
                if (pdfAnnotation.isForm()) {
                    boolean isUsed = pdfAnnotation.isUsed();
                    PdfAcroForm pdfAcroForm = (PdfAcroForm) this.o0000OO;
                    if (!isUsed && (templates = pdfAnnotation.getTemplates()) != null) {
                        pdfAcroForm.addFieldTemplates(templates);
                    }
                    PdfFormField pdfFormField = (PdfFormField) pdfAnnotation;
                    if (pdfFormField.getParent() == null) {
                        pdfAcroForm.addDocumentField(pdfFormField.getIndirectReference());
                    }
                }
                if (pdfAnnotation.isAnnotation()) {
                    pdfArray.add((PdfObject) pdfAnnotation.getIndirectReference());
                    if (!pdfAnnotation.isUsed()) {
                        PdfName pdfName = PdfName.RECT;
                        PdfArray asArray = pdfAnnotation.getAsArray(pdfName);
                        PdfRectangle pdfRectangle = asArray.size() == 4 ? new PdfRectangle(asArray.getAsNumber(0).floatValue(), asArray.getAsNumber(1).floatValue(), asArray.getAsNumber(2).floatValue(), asArray.getAsNumber(3).floatValue()) : new PdfRectangle(asArray.getAsNumber(0).floatValue(), asArray.getAsNumber(1).floatValue());
                        if (eyd3OXAZgV == 90) {
                            pdfAnnotation.put(pdfName, new PdfRectangle(oooOOO.o0000OOo - pdfRectangle.bottom(), pdfRectangle.left(), oooOOO.o0000OOo - pdfRectangle.top(), pdfRectangle.right()));
                        } else if (eyd3OXAZgV == 180) {
                            pdfAnnotation.put(pdfName, new PdfRectangle(oooOOO.o0000OOO - pdfRectangle.left(), oooOOO.o0000OOo - pdfRectangle.bottom(), oooOOO.o0000OOO - pdfRectangle.right(), oooOOO.o0000OOo - pdfRectangle.top()));
                        } else if (eyd3OXAZgV == 270) {
                            pdfAnnotation.put(pdfName, new PdfRectangle(pdfRectangle.bottom(), oooOOO.o0000OOO - pdfRectangle.left(), pdfRectangle.top(), oooOOO.o0000OOO - pdfRectangle.right()));
                        }
                    }
                }
                if (!pdfAnnotation.isUsed()) {
                    pdfAnnotation.setUsed();
                    try {
                        sJowARcXwM.OooOO0(pdfAnnotation, pdfAnnotation.getIndirectReference());
                    } catch (IOException e) {
                        throw new ExceptionConverter(e);
                    }
                }
            }
        }
        return pdfArray;
    }

    public void OooO0Oo() {
        C1440DxDJysLV5r dxDJysLV5r = (C1440DxDJysLV5r) this.o0000OO;
        Map BsUTWEAMAI = dxDJysLV5r.valueProviders;
        String str = (String) this.o0000OOO;
        List list = (List) BsUTWEAMAI.remove(str);
        if (list != null) {
            list.remove((Function0) this.o0000OOo);
        }
        if (list != null && (!list.isEmpty())) {
            dxDJysLV5r.valueProviders.put(str, list);
        }
    }

    public void OyIbF7L6XB(String str) {
        switch (this.o0000OO0) {
            case 16:
                int i = C6378HISPj7KHQ7.HISPj7KHQ7;
                MasterDocsEntity masterDocsEntity = (MasterDocsEntity) this.o0000OOO;
                String str2 = masterDocsEntity.getFilePath().toString();
                Activity activity = (Activity) this.o0000OO;
                boolean OooOOo = C6378HISPj7KHQ7.OooOOo(activity, str2, str);
                ChooseFileActivity chooseFileActivity = (ChooseFileActivity) this.o0000OOo;
                if (OooOOo) {
                    ChooseFileActivity.OooOOO(activity, chooseFileActivity, masterDocsEntity);
                    return;
                } else {
                    C8255OooO0o0.OooooO0(chooseFileActivity, R.string.incorrect_password, 0);
                    return;
                }
            default:
                int i2 = C6378HISPj7KHQ7.HISPj7KHQ7;
                Activity activity2 = (Activity) this.o0000OO;
                String str3 = (String) this.o0000OOO;
                boolean OooOOo2 = C6378HISPj7KHQ7.OooOOo(activity2, str3, str);
                ChooseFileActivity chooseFileActivity2 = (ChooseFileActivity) this.o0000OOo;
                if (OooOOo2) {
                    C7077Wja3o2vx62 wja3o2vx62 = new C7077Wja3o2vx62(activity2, str3, str);
                    int i3 = ChooseFileActivity.o0000OOO;
                    chooseFileActivity2.OooOOOo(false, wja3o2vx62);
                    return;
                }
                activity2.runOnUiThread(new C6600OooOo00((Object) chooseFileActivity2, 8));
                return;
        }
    }

    /* JADX WARNING: type inference failed for: r5v2, types: [oOOO0O0O.o0oooO0.eyd3OXAZgV, oOOO0O0O.o0oooO0.Wja3o2vx62] */
    /* JADX WARNING: type inference failed for: r8v10, types: [oOOO0O0O.o0oooO0.eyd3OXAZgV, oOOO0O0O.o0oooO0.Wja3o2vx62] */
    public void R7N8DF4OVS(PdfName pdfName, String str) {
        boolean equals = PdfName.TITLE.equals(pdfName);
        C6836OooO00o oooO00o = (C6836OooO00o) this.o0000OO;
        if (equals) {
            oooO00o.DxDJysLV5r("title", LangAlt.DEFAULT, str);
        } else if (PdfName.AUTHOR.equals(pdfName)) {
            oooO00o.HISPj7KHQ7("creator", str, new C6851Wja3o2vx62(1024));
        } else if (PdfName.SUBJECT.equals(pdfName)) {
            oooO00o.DxDJysLV5r("description", LangAlt.DEFAULT, str);
        } else if (PdfName.KEYWORDS.equals(pdfName)) {
            for (String str2 : str.split(",|;")) {
                if (str2.trim().length() > 0) {
                    oooO00o.HISPj7KHQ7("subject", str2.trim(), new C6851Wja3o2vx62(512));
                }
            }
            oooO00o.SJowARcXwM(PdfSchema.DEFAULT_XPATH_URI, "Keywords", str);
        } else if (PdfName.PRODUCER.equals(pdfName)) {
            oooO00o.SJowARcXwM(PdfSchema.DEFAULT_XPATH_URI, "Producer", str);
        } else if (PdfName.CREATOR.equals(pdfName)) {
            oooO00o.SJowARcXwM(XmpBasicSchema.DEFAULT_XPATH_URI, "CreatorTool", str);
        } else if (PdfName.CREATIONDATE.equals(pdfName)) {
            oooO00o.SJowARcXwM(XmpBasicSchema.DEFAULT_XPATH_URI, "CreateDate", PdfDate.getW3CDate(str));
        } else if (PdfName.MODDATE.equals(pdfName)) {
            oooO00o.SJowARcXwM(XmpBasicSchema.DEFAULT_XPATH_URI, "ModifyDate", PdfDate.getW3CDate(str));
        }
    }

    public void SJowARcXwM() {
        OutputStream outputStream = (OutputStream) this.o0000OOO;
        if (outputStream != null) {
            try {
                C6831Wja3o2vx62.eyd3OXAZgV((C6836OooO00o) this.o0000OO, outputStream, (C6849DxDJysLV5r) this.o0000OOo);
                this.o0000OOO = null;
            } catch (XMPException e) {
                throw new IOException(e.getMessage());
            }
        }
    }

    public void Wja3o2vx62(a aVar) {
        C8255OooO0o0.OooOOO0(aVar, "timeoutError");
        SJowARcXwM sJowARcXwM = (SJowARcXwM) this.o0000OO;
        kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(sJowARcXwM.o0000o0, (C9869SJowARcXwM) null, (CoroutineStart) null, new d$d$a$c(sJowARcXwM, (C6893OooOo0) this.o0000OOO, aVar, (C9872eyd3OXAZgV<? super d$d$a$c>) null), 3);
    }

    public void a() {
        SJowARcXwM sJowARcXwM = (SJowARcXwM) this.o0000OO;
        kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(sJowARcXwM.o0000o0, (C9869SJowARcXwM) null, (CoroutineStart) null, new d$d$a$a(sJowARcXwM, (C6893OooOo0) this.o0000OOO, (com.moloco.sdk.internal.ortb.model.R7N8DF4OVS) this.o0000OOo, (C9872eyd3OXAZgV<? super d$d$a$a>) null), 3);
    }

    public void cWbN6pumKk(PdfFormField pdfFormField) {
        ((ArrayList) this.o0000OOO).add(pdfFormField);
        ArrayList<PdfFormField> kids = pdfFormField.getKids();
        if (kids != null) {
            for (int i = 0; i < kids.size(); i++) {
                PdfFormField pdfFormField2 = kids.get(i);
                if (!pdfFormField2.isUsed()) {
                    cWbN6pumKk(pdfFormField2);
                }
            }
        }
    }

    public String eyd3OXAZgV(String str) {
        C8255OooO0o0.OooOOO0(str, "html");
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.eyd3OXAZgV eyd3oxazgv = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.eyd3OXAZgV) this.o0000OO;
        String Wja3o2vx62 = eyd3oxazgv.Wja3o2vx62(C7804OooO0Oo.AD_MRAID_JS_FILE_NAME);
        String Wja3o2vx622 = eyd3oxazgv.Wja3o2vx62("mraid-bridge.js");
        ((Wja3o2vx62) this.o0000OOo).getClass();
        String o00oO0o = C8337OooOOo0.o00oO0o("\n        <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0, user-scalable=no\"> \n        <style> body { margin:0; padding:0; overflow:hidden; } </style>\n        ".concat(str), "<script src=\"mraid.js\"></script>", OooOOO0.OooO00o("<script>", Wja3o2vx62, "</script>"), false);
        ((com.moloco.sdk.acm.db.HISPj7KHQ7) this.o0000OOO).getClass();
        byte[] bytes = OooOO0O.Oooooo0(o00oO0o).getBytes(oOOO0O0O.oO0oOo00.eyd3OXAZgV.HISPj7KHQ7);
        C8255OooO0o0.OooOO0o(bytes, "this as java.lang.String).getBytes(charset)");
        String encodeToString = Base64.encodeToString(bytes, 1);
        C8255OooO0o0.OooOO0o(encodeToString, "encodeToString(\n        …se64.NO_PADDING\n        )");
        return OooOO0O.Oooooo0("\n            <script>" + Wja3o2vx622 + "</script>\n            <iframe id=\"adFrame\"\n                style=\"width:100vw; height:100vh; border:none;\"\n                src=\"data:text/html;base64," + encodeToString + "\"\n                sandbox=\"allow-scripts allow-same-origin\"\n            >\n            </iframe>\n        ");
    }

    public void onAdClick() {
        NativeAdListener nativeAdListener = (NativeAdListener) this.o0000OOo;
        if (nativeAdListener != null) {
            nativeAdListener.onAdClick();
        }
    }

    public void onAdClosed() {
        NativeAdListener nativeAdListener = (NativeAdListener) this.o0000OOo;
        if (nativeAdListener != null) {
            nativeAdListener.onAdClosed();
        }
    }

    public void onAdDisable() {
        NativeAdListener nativeAdListener = (NativeAdListener) this.o0000OOo;
        if (nativeAdListener != null) {
            nativeAdListener.onAdDisable();
        }
    }

    public void onAdException() {
        NativeAdListener nativeAdListener = (NativeAdListener) this.o0000OOo;
        if (nativeAdListener != null) {
            nativeAdListener.onAdException();
        }
    }

    public void onAdFailToLoad() {
        ((Function1) this.o0000OO).invoke(((Ref$ObjectRef) this.o0000OOO).element);
    }

    public void onAdFree() {
        NativeAdListener nativeAdListener = (NativeAdListener) this.o0000OOo;
        if (nativeAdListener != null) {
            nativeAdListener.onAdFree();
        }
    }

    public void onAdImpression(Boolean bool) {
        NativeAdListener nativeAdListener = (NativeAdListener) this.o0000OOo;
        if (nativeAdListener != null) {
            nativeAdListener.onAdImpression(bool);
        }
    }

    public void onAdLoad() {
        ((Function1) this.o0000OO).invoke(((Ref$ObjectRef) this.o0000OOO).element);
    }

    public void onAdNoIDFound() {
        NativeAdListener nativeAdListener = (NativeAdListener) this.o0000OOo;
        if (nativeAdListener != null) {
            nativeAdListener.onAdNoIDFound();
        }
    }

    public void onAdNoInternet() {
        NativeAdListener nativeAdListener = (NativeAdListener) this.o0000OOo;
        if (nativeAdListener != null) {
            nativeAdListener.onAdNoInternet();
        }
    }

    public void onAdOpened() {
        NativeAdListener nativeAdListener = (NativeAdListener) this.o0000OOo;
        if (nativeAdListener != null) {
            nativeAdListener.onAdOpened();
        }
    }

    public void onException(Throwable th) {
    }

    public void onIntroduceCompleted() {
        Context context = (Context) this.o0000OOO;
        MasterDocsEntity masterDocsEntity = (MasterDocsEntity) this.o0000OO;
        try {
            Uri fromFile = Uri.fromFile(C6887OooO0oo.OoooOOO(masterDocsEntity.getFilePath()));
            Intent intent = new Intent(context, ViewOfficeActivity.class);
            intent.setAction("android.intent.action.VIEW");
            intent.setData(fromFile);
            intent.putExtra("ID", masterDocsEntity.getId());
            intent.putExtra("KEY_SELECTED_FILE_URI", masterDocsEntity.getFilePath());
            intent.putExtra("KEY_SELECTED_FILE_NAME", masterDocsEntity.getName());
            intent.putExtra("STARTED_FROM_EXPLORER", true);
            intent.putExtra("START_PAGE", 0);
            DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) this.o0000OOo;
            if (dxDJysLV5r != null) {
                dxDJysLV5r.Wja3o2vx62(intent);
            } else {
                context.startActivity(intent);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void onSuccess(Object obj) {
        C5327HISPj7KHQ7 hISPj7KHQ7 = (C5327HISPj7KHQ7) obj;
        int eyd3OXAZgV = hISPj7KHQ7.eyd3OXAZgV();
        C8524OooO0o0 oooO0o0 = (C8524OooO0o0) this.o0000OO;
        if (eyd3OXAZgV == 0) {
            ((C8529R7N8DF4OVS) oooO0o0).BsUTWEAMAI(new InstallException(-2));
        } else if (eyd3OXAZgV == 1) {
            OooO0O0.Oooo000(oooO0o0, C5354R7N8DF4OVS.HISPj7KHQ7);
            ((C8529R7N8DF4OVS) oooO0o0).BsUTWEAMAI((Throwable) null);
        } else if (eyd3OXAZgV == 2 || eyd3OXAZgV == 3) {
            int Wja3o2vx62 = hISPj7KHQ7.Wja3o2vx62();
            C5346Wja3o2vx62 wja3o2vx62 = (C5346Wja3o2vx62) this.o0000OOO;
            if (Wja3o2vx62 == 11) {
                OooO0O0.Oooo000(oooO0o0, new C5352DxDJysLV5r(wja3o2vx62));
                ((C8529R7N8DF4OVS) oooO0o0).BsUTWEAMAI((Throwable) null);
                return;
            }
            ((C5345SJowARcXwM) wja3o2vx62).eyd3OXAZgV((C5355Wja3o2vx62) this.o0000OOo);
            OooO0O0.Oooo000(oooO0o0, new C5356eyd3OXAZgV(wja3o2vx62, hISPj7KHQ7));
        }
    }

    public /* synthetic */ R7N8DF4OVS(int i) {
        this.o0000OO0 = i;
    }

    public /* synthetic */ R7N8DF4OVS(Object obj, int i, Object obj2, Object obj3) {
        this.o0000OO0 = i;
        this.o0000OO = obj;
        this.o0000OOO = obj2;
        this.o0000OOo = obj3;
    }

    public /* synthetic */ R7N8DF4OVS(Object obj, Object obj2, Object obj3, boolean z, int i) {
        this.o0000OO0 = i;
        this.o0000OOo = obj;
        this.o0000OO = obj2;
        this.o0000OOO = obj3;
    }

    public R7N8DF4OVS(oOOO0O0O.o0OO.SJowARcXwM sJowARcXwM) {
        this.o0000OO0 = 6;
        this.o0000OO = new Object();
        this.o0000OOO = new ArrayList();
        this.o0000OOo = sJowARcXwM;
    }

    public R7N8DF4OVS(C1947OooOO0 oooOO0) {
        this.o0000OO0 = 9;
        this.o0000OO = new Object();
        this.o0000OOO = new HISPj7KHQ7(1, 1, 1, oooOO0);
        this.o0000OOo = new oOOO0O0O.o0OO0oo0.R7N8DF4OVS();
    }

    public R7N8DF4OVS(oOOO0O0O.o0OOOO00.SJowARcXwM sJowARcXwM, C4030OooO0oo oooO0oo) {
        this.o0000OO0 = 8;
        this.o0000OOO = new Handler(Looper.getMainLooper());
        this.o0000OOo = oooO0oo;
        sJowARcXwM.cWbN6pumKk = this;
        this.o0000OO = new BsUTWEAMAI(sJowARcXwM, this, 0, true, 1);
    }

    public R7N8DF4OVS(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.eyd3OXAZgV eyd3oxazgv, com.moloco.sdk.acm.db.HISPj7KHQ7 hISPj7KHQ7) {
        this.o0000OO0 = 2;
        Object obj = new Object();
        this.o0000OO = eyd3oxazgv;
        this.o0000OOO = hISPj7KHQ7;
        this.o0000OOo = obj;
    }

    public R7N8DF4OVS(List list, List list2) {
        this.o0000OO0 = 1;
        C6940OooO0oo HISPj7KHQ7 = OooO.HISPj7KHQ7();
        C8255OooO0o0.OooOOO0(HISPj7KHQ7, "vastTracker");
        this.o0000OO = list;
        this.o0000OOO = list2;
        this.o0000OOo = HISPj7KHQ7;
    }

    public R7N8DF4OVS(int i, String str, ArrayList arrayList, byte[] bArr) {
        List list;
        this.o0000OO0 = 11;
        this.o0000OO = str;
        if (arrayList == null) {
            list = Collections.emptyList();
        } else {
            list = Collections.unmodifiableList(arrayList);
        }
        this.o0000OOO = list;
        this.o0000OOo = bArr;
    }
}
