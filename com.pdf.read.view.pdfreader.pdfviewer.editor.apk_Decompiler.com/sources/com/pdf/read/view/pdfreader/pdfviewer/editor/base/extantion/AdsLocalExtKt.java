package com.pdf.read.view.pdfreader.pdfviewer.editor.base.extantion;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Keep;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o.HISPj7KHQ7;
import oOOO0O0O.o00o000o.C2695HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class AdsLocalExtKt {
    /* JADX WARNING: Code restructure failed: missing block: B:133:0x02f2, code lost:
        if (r1.equals(com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.EventKeys.app_lang2) == false) goto L_0x05dc;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:135:0x02fa, code lost:
        if (r1.equals(com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.EventKeys.app_lang) == false) goto L_0x05dc;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:137:0x0302, code lost:
        if (r1.equals(com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.EventKeys.success_result) == false) goto L_0x05dc;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:139:0x030c, code lost:
        if (r1.equals(com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.EventKeys.tools) == false) goto L_0x05dc;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:141:0x0316, code lost:
        if (r1.equals(com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.EventKeys.ob_paywall) == false) goto L_0x05dc;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:143:0x031e, code lost:
        if (r1.equals(com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.EventKeys.ob3) == false) goto L_0x05dc;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:145:0x0326, code lost:
        if (r1.equals(com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.EventKeys.ob2) == false) goto L_0x05dc;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:147:0x032e, code lost:
        if (r1.equals(com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.EventKeys.ob1) == false) goto L_0x05dc;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:148:0x0332, code lost:
        r0 = android.view.LayoutInflater.from(r34);
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, "from(...)");
        r0 = r0.inflate(com.pdf.read.view.pdfreader.pdfviewer.editor.R.layout.gnt_medium_template_btn_bottom, (android.view.ViewGroup) null, false);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:149:0x034a, code lost:
        if (((android.widget.TextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.ad_icon, r0)) == null) goto L_0x0469;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:150:0x034c, code lost:
        r22 = (android.widget.FrameLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.adLib_gnt_id_fl_media, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:151:0x0357, code lost:
        if (r22 == null) goto L_0x0465;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:153:0x0362, code lost:
        if (((androidx.appcompat.widget.AppCompatImageView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.adLib_gnt_id_img_blur_media, r0)) == null) goto L_0x0461;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:155:0x036d, code lost:
        if (((com.google.android.material.imageview.ShapeableImageView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.adLib_gnt_id_img_icon, r0)) == null) goto L_0x045d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:157:0x0378, code lost:
        if (((com.google.android.material.card.MaterialCardView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.adLib_gnt_id_material_card_view, r0)) == null) goto L_0x045b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:159:0x0383, code lost:
        if (((android.widget.TextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.adLib_gnt_id_txt_cta, r0)) == null) goto L_0x0457;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:161:0x038e, code lost:
        if (((android.widget.TextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.adLib_gnt_id_txt_description, r0)) == null) goto L_0x0453;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:163:0x0399, code lost:
        if (((android.widget.TextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.adLib_gnt_id_txt_primary, r0)) == null) goto L_0x044f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:165:0x03a4, code lost:
        if (((androidx.constraintlayout.widget.ConstraintLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.adLib_gnt_id_vg_adView_main, r0)) == null) goto L_0x044b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:167:0x03af, code lost:
        if (((com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.shimmer.ShimmerFrameLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.adLib_gnt_id_vg_shimmer_main, r0)) == null) goto L_0x0447;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:169:0x03ba, code lost:
        if (((androidx.constraintlayout.widget.ConstraintLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.cl_all_ad_data, r0)) == null) goto L_0x0443;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:171:0x03c5, code lost:
        if (((androidx.constraintlayout.widget.ConstraintLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.cl_media, r0)) == null) goto L_0x043f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:172:0x03c7, code lost:
        r23 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.shimmer_ad_icon, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:173:0x03ce, code lost:
        if (r23 == null) goto L_0x043b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:175:0x03d9, code lost:
        if (((androidx.constraintlayout.widget.ConstraintLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.shimmer_all_ad_data, r0)) == null) goto L_0x0437;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:176:0x03db, code lost:
        r24 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.shimmer_body, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:177:0x03e2, code lost:
        if (r24 == null) goto L_0x0433;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:178:0x03e4, code lost:
        r25 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.shimmer_cta, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:179:0x03eb, code lost:
        if (r25 == null) goto L_0x042f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:181:0x03f6, code lost:
        if (((com.google.android.material.imageview.ShapeableImageView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.shimmer_icon, r0)) == null) goto L_0x042b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:182:0x03f8, code lost:
        r26 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.shimmer_media, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:183:0x03ff, code lost:
        if (r26 == null) goto L_0x0427;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:184:0x0401, code lost:
        r27 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.shimmer_primary, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:185:0x0408, code lost:
        if (r27 == null) goto L_0x0423;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:186:0x040a, code lost:
        r20 = new oOOO0O0O.o0oooooo.C7174OooOo0o((androidx.constraintlayout.widget.ConstraintLayout) r0, r22, r23, r24, r25, r26, r27);
        r2.invoke(r20);
        r0 = r20.Wja3o2vx62();
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r0, "null cannot be cast to non-null type android.view.ViewGroup");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:187:0x0423, code lost:
        r10 = com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.shimmer_primary;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:188:0x0427, code lost:
        r10 = com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.shimmer_media;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:189:0x042b, code lost:
        r10 = com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.shimmer_icon;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:190:0x042f, code lost:
        r10 = com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.shimmer_cta;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:191:0x0433, code lost:
        r10 = com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.shimmer_body;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:192:0x0437, code lost:
        r10 = com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.shimmer_all_ad_data;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:193:0x043b, code lost:
        r10 = com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.shimmer_ad_icon;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:194:0x043f, code lost:
        r10 = com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.cl_media;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:195:0x0443, code lost:
        r10 = com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.cl_all_ad_data;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:196:0x0447, code lost:
        r10 = com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.adLib_gnt_id_vg_shimmer_main;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:197:0x044b, code lost:
        r10 = com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.adLib_gnt_id_vg_adView_main;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:198:0x044f, code lost:
        r10 = com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.adLib_gnt_id_txt_primary;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:199:0x0453, code lost:
        r10 = com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.adLib_gnt_id_txt_description;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:200:0x0457, code lost:
        r10 = com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.adLib_gnt_id_txt_cta;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:201:0x045b, code lost:
        r10 = com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.adLib_gnt_id_material_card_view;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:202:0x045d, code lost:
        r10 = com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.adLib_gnt_id_img_icon;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:203:0x0461, code lost:
        r10 = com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.adLib_gnt_id_img_blur_media;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:204:0x0465, code lost:
        r10 = com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.adLib_gnt_id_fl_media;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:205:0x0469, code lost:
        r10 = com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.ad_icon;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:207:0x047d, code lost:
        throw new java.lang.NullPointerException("Missing required view with ID: ".concat(r0.getResources().getResourceName(r10)));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:209:0x0482, code lost:
        if (r1.equals(com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.EventKeys.iu_screen) == false) goto L_0x05dc;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:210:0x0486, code lost:
        r0 = android.view.LayoutInflater.from(r34);
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, "from(...)");
        r0 = r0.inflate(com.pdf.read.view.pdfreader.pdfviewer.editor.R.layout.gnt_medium_template_scanning, (android.view.ViewGroup) null, false);
        r23 = (android.widget.TextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.ad_icon, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:211:0x04a0, code lost:
        if (r23 == null) goto L_0x05bf;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:212:0x04a2, code lost:
        r24 = (android.widget.FrameLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.adLib_gnt_id_fl_media, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:213:0x04ad, code lost:
        if (r24 == null) goto L_0x05bb;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:215:0x04b8, code lost:
        if (((androidx.appcompat.widget.AppCompatImageView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.adLib_gnt_id_img_blur_media, r0)) == null) goto L_0x05b7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:216:0x04ba, code lost:
        r25 = (android.widget.TextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.adLib_gnt_id_txt_cta, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:217:0x04c5, code lost:
        if (r25 == null) goto L_0x05b3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:219:0x04d0, code lost:
        if (((android.widget.TextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.adLib_gnt_id_txt_description, r0)) == null) goto L_0x05af;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:220:0x04d2, code lost:
        r26 = (android.widget.TextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.adLib_gnt_id_txt_primary, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:221:0x04dd, code lost:
        if (r26 == null) goto L_0x05ab;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:223:0x04e8, code lost:
        if (((androidx.constraintlayout.widget.ConstraintLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.adLib_gnt_id_vg_adView_main, r0)) == null) goto L_0x05a7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:225:0x04f3, code lost:
        if (((com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.shimmer.ShimmerFrameLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.adLib_gnt_id_vg_shimmer_main, r0)) == null) goto L_0x05a3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:227:0x04fe, code lost:
        if (((androidx.constraintlayout.widget.ConstraintLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.cl_all_ad_data, r0)) == null) goto L_0x059f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:228:0x0500, code lost:
        r27 = (androidx.constraintlayout.widget.ConstraintLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.cl_media, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:229:0x050b, code lost:
        if (r27 == null) goto L_0x059b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:230:0x050d, code lost:
        r1 = com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.custom_card_view;
        r28 = (android.widget.RelativeLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.custom_card_view, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:231:0x0518, code lost:
        if (r28 == null) goto L_0x05c2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:233:0x0523, code lost:
        if (((androidx.constraintlayout.widget.Guideline) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.guide_line, r0)) == null) goto L_0x0599;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:234:0x0525, code lost:
        r29 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.shimmer_ad_icon, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:235:0x052c, code lost:
        if (r29 == null) goto L_0x0595;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:237:0x0537, code lost:
        if (((androidx.constraintlayout.widget.ConstraintLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.shimmer_all_ad_data, r0)) == null) goto L_0x0591;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:238:0x0539, code lost:
        r30 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.shimmer_body, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:239:0x0540, code lost:
        if (r30 == null) goto L_0x058d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:240:0x0542, code lost:
        r31 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.shimmer_cta, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:241:0x0549, code lost:
        if (r31 == null) goto L_0x0589;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:242:0x054b, code lost:
        r1 = com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.shimmer_guide_line;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:243:0x0554, code lost:
        if (((androidx.constraintlayout.widget.Guideline) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.shimmer_guide_line, r0)) == null) goto L_0x05c2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:244:0x0556, code lost:
        r32 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.shimmer_media, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:245:0x055d, code lost:
        if (r32 == null) goto L_0x0585;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:246:0x055f, code lost:
        r33 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.shimmer_primary, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:247:0x0566, code lost:
        if (r33 == null) goto L_0x0581;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:248:0x0568, code lost:
        r21 = new oOOO0O0O.o0oooooo.C7170OooOo((androidx.constraintlayout.widget.ConstraintLayout) r0, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33);
        r2.invoke(r21);
        r0 = r21.Wja3o2vx62();
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r0, "null cannot be cast to non-null type android.view.ViewGroup");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:249:0x0581, code lost:
        r1 = com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.shimmer_primary;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:250:0x0585, code lost:
        r1 = com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.shimmer_media;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:251:0x0589, code lost:
        r1 = com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.shimmer_cta;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:252:0x058d, code lost:
        r1 = com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.shimmer_body;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:253:0x0591, code lost:
        r1 = com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.shimmer_all_ad_data;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:254:0x0595, code lost:
        r1 = com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.shimmer_ad_icon;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:255:0x0599, code lost:
        r1 = com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.guide_line;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:256:0x059b, code lost:
        r1 = com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.cl_media;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:257:0x059f, code lost:
        r1 = com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.cl_all_ad_data;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:258:0x05a3, code lost:
        r1 = com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.adLib_gnt_id_vg_shimmer_main;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:259:0x05a7, code lost:
        r1 = com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.adLib_gnt_id_vg_adView_main;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:260:0x05ab, code lost:
        r1 = com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.adLib_gnt_id_txt_primary;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:261:0x05af, code lost:
        r1 = com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.adLib_gnt_id_txt_description;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:262:0x05b3, code lost:
        r1 = com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.adLib_gnt_id_txt_cta;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:263:0x05b7, code lost:
        r1 = com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.adLib_gnt_id_img_blur_media;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:264:0x05bb, code lost:
        r1 = com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.adLib_gnt_id_fl_media;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:265:0x05bf, code lost:
        r1 = com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.ad_icon;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:267:0x05d3, code lost:
        throw new java.lang.NullPointerException("Missing required view with ID: ".concat(r0.getResources().getResourceName(r1)));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:269:0x05da, code lost:
        if (r1.equals(com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.EventKeys.ob_permission) == false) goto L_0x05dc;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:270:0x05dc, code lost:
        r0 = r34.getLayoutInflater().inflate(com.pdf.read.view.pdfreader.pdfviewer.editor.R.layout.gnt_medium_btn_bottom, (android.view.ViewGroup) null, false);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:271:0x05f1, code lost:
        if (((android.widget.TextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.ad_icon, r0)) == null) goto L_0x06cc;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:272:0x05f3, code lost:
        r1 = com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.adLib_gnt_id_fl_media;
        r12 = (android.widget.FrameLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.adLib_gnt_id_fl_media, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:273:0x05fd, code lost:
        if (r12 == null) goto L_0x06a8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:274:0x05ff, code lost:
        r3 = com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.adLib_gnt_id_img_blur_media;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:275:0x0608, code lost:
        if (((androidx.appcompat.widget.AppCompatImageView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.adLib_gnt_id_img_blur_media, r0)) == null) goto L_0x06b6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:276:0x060a, code lost:
        r11 = (androidx.cardview.widget.CardView) r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:277:0x0616, code lost:
        if (((android.widget.TextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.adLib_gnt_id_txt_cta, r0)) == null) goto L_0x06c8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:279:0x0621, code lost:
        if (((android.widget.TextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.adLib_gnt_id_txt_description, r0)) == null) goto L_0x06c4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:281:0x062c, code lost:
        if (((android.widget.TextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.adLib_gnt_id_txt_primary, r0)) == null) goto L_0x06c0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:283:0x0637, code lost:
        if (((androidx.constraintlayout.widget.ConstraintLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.adLib_gnt_id_vg_adView_main, r0)) == null) goto L_0x06bc;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:285:0x0642, code lost:
        if (((com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.shimmer.ShimmerFrameLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.adLib_gnt_id_vg_shimmer_main, r0)) == null) goto L_0x06b8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:286:0x0644, code lost:
        r1 = com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.cl_all_ad_data;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:287:0x064d, code lost:
        if (((androidx.constraintlayout.widget.ConstraintLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.cl_all_ad_data, r0)) == null) goto L_0x06a8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:288:0x064f, code lost:
        r3 = com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.cl_media;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:289:0x0658, code lost:
        if (((androidx.constraintlayout.widget.ConstraintLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.cl_media, r0)) == null) goto L_0x06b6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:290:0x065a, code lost:
        r13 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.shimmer_ad_icon, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:291:0x0661, code lost:
        if (r13 == null) goto L_0x06b2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:292:0x0663, code lost:
        r1 = com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.shimmer_all_ad_data;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:293:0x066c, code lost:
        if (((androidx.constraintlayout.widget.ConstraintLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.shimmer_all_ad_data, r0)) == null) goto L_0x06a8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:294:0x066e, code lost:
        r14 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.shimmer_body, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:295:0x0675, code lost:
        if (r14 == null) goto L_0x06ae;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:296:0x0677, code lost:
        r15 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.shimmer_cta, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:297:0x067e, code lost:
        if (r15 == null) goto L_0x06aa;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:298:0x0680, code lost:
        r1 = com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.shimmer_media;
        r16 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.shimmer_media, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:299:0x0687, code lost:
        if (r16 == null) goto L_0x06a8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:300:0x0689, code lost:
        r17 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.shimmer_primary, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:301:0x0690, code lost:
        if (r17 == null) goto L_0x06a4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:302:0x0692, code lost:
        r10 = new oOOO0O0O.o0oooooo.C7171OooOo0(r11, r12, r13, r14, r15, r16, r17);
        r2.invoke(r10);
        r0 = r10.HISPj7KHQ7();
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, "getRoot(...)");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:303:0x06a4, code lost:
        r12 = com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.shimmer_primary;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:304:0x06a8, code lost:
        r12 = r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:305:0x06aa, code lost:
        r12 = com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.shimmer_cta;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:306:0x06ae, code lost:
        r12 = com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.shimmer_body;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:307:0x06b2, code lost:
        r12 = com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.shimmer_ad_icon;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:308:0x06b6, code lost:
        r12 = r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:309:0x06b8, code lost:
        r12 = com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.adLib_gnt_id_vg_shimmer_main;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:310:0x06bc, code lost:
        r12 = com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.adLib_gnt_id_vg_adView_main;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:311:0x06c0, code lost:
        r12 = com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.adLib_gnt_id_txt_primary;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:312:0x06c4, code lost:
        r12 = com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.adLib_gnt_id_txt_description;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:313:0x06c8, code lost:
        r12 = com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.adLib_gnt_id_txt_cta;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:314:0x06cc, code lost:
        r12 = com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.ad_icon;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:316:0x06e0, code lost:
        throw new java.lang.NullPointerException("Missing required view with ID: ".concat(r0.getResources().getResourceName(r12)));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:317:0x06e1, code lost:
        r0 = android.view.LayoutInflater.from(r34);
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, "from(...)");
        r0 = oOOO0O0O.o0oooooo.C7173OooOo0O.HISPj7KHQ7(r0);
        r2.invoke(r0);
        r0 = r0.Wja3o2vx62();
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r0, "null cannot be cast to non-null type android.view.ViewGroup");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:362:0x07f4, code lost:
        if (r1.equals(com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.EventKeys.app_lang2) == false) goto L_0x091a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:364:0x07fc, code lost:
        if (r1.equals(com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.EventKeys.app_lang) == false) goto L_0x091a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:369:0x0825, code lost:
        if (r1.equals(com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.EventKeys.ob3) == false) goto L_0x091a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:371:0x082d, code lost:
        if (r1.equals(com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.EventKeys.ob2) == false) goto L_0x091a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:373:0x0835, code lost:
        if (r1.equals(com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.EventKeys.ob1) != false) goto L_0x0837;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:374:0x0837, code lost:
        r0 = android.view.LayoutInflater.from(r34);
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, "from(...)");
        r0 = r0.inflate(com.pdf.read.view.pdfreader.pdfviewer.editor.R.layout.gnt_ob_native_banner_template_view, (android.view.ViewGroup) null, false);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:375:0x084f, code lost:
        if (((android.widget.TextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.ad_icon, r0)) == null) goto L_0x0905;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:377:0x085a, code lost:
        if (((com.google.android.material.imageview.ShapeableImageView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.adLib_gnt_id_img_icon, r0)) == null) goto L_0x0901;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:379:0x0865, code lost:
        if (((android.widget.TextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.adLib_gnt_id_txt_cta, r0)) == null) goto L_0x08fd;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:381:0x0870, code lost:
        if (((android.widget.TextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.adLib_gnt_id_txt_description, r0)) == null) goto L_0x08f9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:383:0x087b, code lost:
        if (((android.widget.TextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.adLib_gnt_id_txt_primary, r0)) == null) goto L_0x08f5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:385:0x0886, code lost:
        if (((androidx.constraintlayout.widget.ConstraintLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.adLib_gnt_id_vg_adView_main, r0)) == null) goto L_0x08f1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:387:0x0891, code lost:
        if (((com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.shimmer.ShimmerFrameLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.adLib_gnt_id_vg_shimmer_main, r0)) == null) goto L_0x08ed;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:388:0x0893, code lost:
        r8 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.shimmer_ad_icon, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:389:0x089a, code lost:
        if (r8 == null) goto L_0x08e9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:390:0x089c, code lost:
        r9 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.shimmer_body, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:391:0x08a3, code lost:
        if (r9 == null) goto L_0x08e5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:392:0x08a5, code lost:
        r10 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.shimmer_cta, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:393:0x08ac, code lost:
        if (r10 == null) goto L_0x08e1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:395:0x08b7, code lost:
        if (((com.google.android.material.imageview.ShapeableImageView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.shimmer_icon, r0)) == null) goto L_0x08dd;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:396:0x08b9, code lost:
        r11 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.shimmer_primary, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:397:0x08c0, code lost:
        if (r11 == null) goto L_0x08d9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:398:0x08c2, code lost:
        r6 = new oOOO0O0O.o0oooooo.C7176OooOoO0((androidx.constraintlayout.widget.ConstraintLayout) r0, r8, r9, r10, r11);
        r2.invoke(r6);
        r0 = r6.Wja3o2vx62();
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r0, "null cannot be cast to non-null type android.view.ViewGroup");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:399:0x08d9, code lost:
        r10 = com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.shimmer_primary;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:400:0x08dd, code lost:
        r10 = com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.shimmer_icon;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:401:0x08e1, code lost:
        r10 = com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.shimmer_cta;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:402:0x08e5, code lost:
        r10 = com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.shimmer_body;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:403:0x08e9, code lost:
        r10 = com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.shimmer_ad_icon;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:404:0x08ed, code lost:
        r10 = com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.adLib_gnt_id_vg_shimmer_main;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:405:0x08f1, code lost:
        r10 = com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.adLib_gnt_id_vg_adView_main;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:406:0x08f5, code lost:
        r10 = com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.adLib_gnt_id_txt_primary;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:407:0x08f9, code lost:
        r10 = com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.adLib_gnt_id_txt_description;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:408:0x08fd, code lost:
        r10 = com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.adLib_gnt_id_txt_cta;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:409:0x0901, code lost:
        r10 = com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.adLib_gnt_id_img_icon;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:410:0x0905, code lost:
        r10 = com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.ad_icon;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:412:0x0919, code lost:
        throw new java.lang.NullPointerException("Missing required view with ID: ".concat(r0.getResources().getResourceName(r10)));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:413:0x091a, code lost:
        r0 = r34.getLayoutInflater().inflate(com.pdf.read.view.pdfreader.pdfviewer.editor.R.layout.gnt_small_native_template_view, (android.view.ViewGroup) null, false);
        r1 = com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.ad_icon;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:414:0x092f, code lost:
        if (((android.widget.TextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.ad_icon, r0)) == null) goto L_0x09b8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:415:0x0931, code lost:
        r3 = com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.adLib_gnt_id_img_icon;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:416:0x093a, code lost:
        if (((com.google.android.material.imageview.ShapeableImageView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.adLib_gnt_id_img_icon, r0)) == null) goto L_0x09b6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:417:0x093c, code lost:
        r1 = com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.adLib_gnt_id_txt_cta;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:418:0x0945, code lost:
        if (((android.widget.TextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.adLib_gnt_id_txt_cta, r0)) == null) goto L_0x09b8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:419:0x0947, code lost:
        r3 = com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.adLib_gnt_id_txt_description;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:420:0x0950, code lost:
        if (((android.widget.TextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.adLib_gnt_id_txt_description, r0)) == null) goto L_0x09b6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:421:0x0952, code lost:
        r1 = com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.adLib_gnt_id_txt_primary;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:422:0x095b, code lost:
        if (((android.widget.TextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.adLib_gnt_id_txt_primary, r0)) == null) goto L_0x09b8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:423:0x095d, code lost:
        r3 = com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.adLib_gnt_id_vg_adView_main;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:424:0x0966, code lost:
        if (((androidx.constraintlayout.widget.ConstraintLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.adLib_gnt_id_vg_adView_main, r0)) == null) goto L_0x09b6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:425:0x0968, code lost:
        r1 = com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.adLib_gnt_id_vg_shimmer_main;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:426:0x0971, code lost:
        if (((com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.shimmer.ShimmerFrameLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.adLib_gnt_id_vg_shimmer_main, r0)) == null) goto L_0x09b8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:427:0x0973, code lost:
        r3 = com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.shimmer_ad_icon;
        r12 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.shimmer_ad_icon, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:428:0x097a, code lost:
        if (r12 == null) goto L_0x09b6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:429:0x097c, code lost:
        r1 = com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.shimmer_body;
        r13 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.shimmer_body, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:430:0x0983, code lost:
        if (r13 == null) goto L_0x09b8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:431:0x0985, code lost:
        r3 = com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.shimmer_cta;
        r14 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.shimmer_cta, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:432:0x098c, code lost:
        if (r14 == null) goto L_0x09b6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:433:0x098e, code lost:
        r1 = com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.shimmer_icon;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:434:0x0997, code lost:
        if (((com.google.android.material.imageview.ShapeableImageView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.shimmer_icon, r0)) == null) goto L_0x09b8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:435:0x0999, code lost:
        r3 = com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.shimmer_primary;
        r15 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(com.pdf.read.view.pdfreader.pdfviewer.editor.R.id.shimmer_primary, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:436:0x09a0, code lost:
        if (r15 == null) goto L_0x09b6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:437:0x09a2, code lost:
        r10 = new oOOO0O0O.o0oooooo.C7175OooOoO((androidx.constraintlayout.widget.ConstraintLayout) r0, r12, r13, r14, r15);
        r2.invoke(r10);
        r0 = r10.HISPj7KHQ7();
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, "getRoot(...)");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:438:0x09b6, code lost:
        r10 = r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:439:0x09b8, code lost:
        r10 = r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:441:0x09ca, code lost:
        throw new java.lang.NullPointerException("Missing required view with ID: ".concat(r0.getResources().getResourceName(r10)));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:442:?, code lost:
        return r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:445:?, code lost:
        return (android.view.ViewGroup) r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:446:?, code lost:
        return (android.view.ViewGroup) r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:447:?, code lost:
        return r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:448:?, code lost:
        return (android.view.ViewGroup) r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:451:?, code lost:
        return (android.view.ViewGroup) r0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final android.view.ViewGroup HISPj7KHQ7(android.app.Activity r34, java.lang.String r35, java.lang.String r36, kotlin.jvm.functions.Function1 r37) {
        /*
            r0 = r35
            r1 = r36
            r2 = r37
            java.lang.String r3 = "<this>"
            r4 = r34
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r4, r3)
            java.lang.String r3 = "adType"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r0, r3)
            java.lang.String r3 = "adFrom"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r3)
            java.lang.String r3 = "block"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r2, r3)
            java.lang.String r3 = "big_native"
            boolean r3 = r0.equals(r3)
            java.lang.String r8 = "iu_screen"
            java.lang.String r9 = "getRoot(...)"
            r10 = 2131361888(0x7f0a0060, float:1.8343541E38)
            r11 = 2131361887(0x7f0a005f, float:1.834354E38)
            java.lang.String r12 = "null cannot be cast to non-null type android.view.ViewGroup"
            java.lang.String r13 = "from(...)"
            java.lang.String r5 = "Missing required view with ID: "
            r6 = 2131361893(0x7f0a0065, float:1.8343551E38)
            r7 = 2131361906(0x7f0a0072, float:1.8343578E38)
            r14 = 0
            r15 = 0
            if (r3 == 0) goto L_0x02d1
            boolean r0 = r1.equals(r8)
            if (r0 == 0) goto L_0x0179
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r34)
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r13)
            r1 = 2131558593(0x7f0d00c1, float:1.8742506E38)
            android.view.View r0 = r0.inflate(r1, r14, r15)
            android.view.View r1 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r7, r0)
            android.widget.TextView r1 = (android.widget.TextView) r1
            if (r1 == 0) goto L_0x0166
            android.view.View r1 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r11, r0)
            r20 = r1
            android.widget.FrameLayout r20 = (android.widget.FrameLayout) r20
            if (r20 == 0) goto L_0x0164
            android.view.View r1 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r10, r0)
            androidx.appcompat.widget.AppCompatImageView r1 = (androidx.appcompat.widget.AppCompatImageView) r1
            if (r1 == 0) goto L_0x0162
            android.view.View r1 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r6, r0)
            android.widget.TextView r1 = (android.widget.TextView) r1
            if (r1 == 0) goto L_0x0167
            r1 = 2131361894(0x7f0a0066, float:1.8343553E38)
            android.view.View r3 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            android.widget.TextView r3 = (android.widget.TextView) r3
            if (r3 == 0) goto L_0x015e
            r1 = 2131361896(0x7f0a0068, float:1.8343557E38)
            android.view.View r3 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            android.widget.TextView r3 = (android.widget.TextView) r3
            if (r3 == 0) goto L_0x015a
            r1 = 2131361900(0x7f0a006c, float:1.8343565E38)
            android.view.View r3 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            androidx.constraintlayout.widget.ConstraintLayout r3 = (androidx.constraintlayout.widget.ConstraintLayout) r3
            if (r3 == 0) goto L_0x0156
            r1 = 2131361901(0x7f0a006d, float:1.8343567E38)
            android.view.View r3 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.shimmer.ShimmerFrameLayout r3 = (com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.shimmer.ShimmerFrameLayout) r3
            if (r3 == 0) goto L_0x0152
            r1 = 2131362202(0x7f0a019a, float:1.8344178E38)
            android.view.View r3 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            androidx.constraintlayout.widget.ConstraintLayout r3 = (androidx.constraintlayout.widget.ConstraintLayout) r3
            if (r3 == 0) goto L_0x014e
            r1 = 2131362207(0x7f0a019f, float:1.8344188E38)
            android.view.View r3 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            androidx.constraintlayout.widget.ConstraintLayout r3 = (androidx.constraintlayout.widget.ConstraintLayout) r3
            if (r3 == 0) goto L_0x014a
            r1 = 2131362310(0x7f0a0206, float:1.8344397E38)
            android.view.View r3 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            android.widget.RelativeLayout r3 = (android.widget.RelativeLayout) r3
            if (r3 == 0) goto L_0x0146
            r1 = 2131362535(0x7f0a02e7, float:1.8344853E38)
            android.view.View r3 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            androidx.constraintlayout.widget.Guideline r3 = (androidx.constraintlayout.widget.Guideline) r3
            if (r3 == 0) goto L_0x0142
            r1 = 2131363385(0x7f0a0639, float:1.8346577E38)
            android.view.View r21 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            if (r21 == 0) goto L_0x013e
            r1 = 2131363386(0x7f0a063a, float:1.834658E38)
            android.view.View r3 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            androidx.constraintlayout.widget.ConstraintLayout r3 = (androidx.constraintlayout.widget.ConstraintLayout) r3
            if (r3 == 0) goto L_0x013a
            r1 = 2131363388(0x7f0a063c, float:1.8346583E38)
            android.view.View r22 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            if (r22 == 0) goto L_0x0136
            r1 = 2131363389(0x7f0a063d, float:1.8346585E38)
            android.view.View r23 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            if (r23 == 0) goto L_0x0132
            r1 = 2131363392(0x7f0a0640, float:1.8346592E38)
            android.view.View r3 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            androidx.constraintlayout.widget.Guideline r3 = (androidx.constraintlayout.widget.Guideline) r3
            if (r3 == 0) goto L_0x012e
            r1 = 2131363395(0x7f0a0643, float:1.8346598E38)
            android.view.View r24 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            if (r24 == 0) goto L_0x012a
            r1 = 2131363396(0x7f0a0644, float:1.83466E38)
            android.view.View r25 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            if (r25 == 0) goto L_0x0126
            oOOO0O0O.o0oooooo.OooOOO r1 = new oOOO0O0O.o0oooooo.OooOOO
            r19 = r0
            androidx.constraintlayout.widget.ConstraintLayout r19 = (androidx.constraintlayout.widget.ConstraintLayout) r19
            r18 = r1
            r18.<init>(r19, r20, r21, r22, r23, r24, r25)
            r2.invoke(r1)
            android.view.View r0 = r1.Wja3o2vx62()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r0, r12)
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            goto L_0x09b5
        L_0x0126:
            r6 = 2131363396(0x7f0a0644, float:1.83466E38)
            goto L_0x0167
        L_0x012a:
            r6 = 2131363395(0x7f0a0643, float:1.8346598E38)
            goto L_0x0167
        L_0x012e:
            r6 = 2131363392(0x7f0a0640, float:1.8346592E38)
            goto L_0x0167
        L_0x0132:
            r6 = 2131363389(0x7f0a063d, float:1.8346585E38)
            goto L_0x0167
        L_0x0136:
            r6 = 2131363388(0x7f0a063c, float:1.8346583E38)
            goto L_0x0167
        L_0x013a:
            r6 = 2131363386(0x7f0a063a, float:1.834658E38)
            goto L_0x0167
        L_0x013e:
            r6 = 2131363385(0x7f0a0639, float:1.8346577E38)
            goto L_0x0167
        L_0x0142:
            r6 = 2131362535(0x7f0a02e7, float:1.8344853E38)
            goto L_0x0167
        L_0x0146:
            r6 = 2131362310(0x7f0a0206, float:1.8344397E38)
            goto L_0x0167
        L_0x014a:
            r6 = 2131362207(0x7f0a019f, float:1.8344188E38)
            goto L_0x0167
        L_0x014e:
            r6 = 2131362202(0x7f0a019a, float:1.8344178E38)
            goto L_0x0167
        L_0x0152:
            r6 = 2131361901(0x7f0a006d, float:1.8343567E38)
            goto L_0x0167
        L_0x0156:
            r6 = 2131361900(0x7f0a006c, float:1.8343565E38)
            goto L_0x0167
        L_0x015a:
            r6 = 2131361896(0x7f0a0068, float:1.8343557E38)
            goto L_0x0167
        L_0x015e:
            r6 = 2131361894(0x7f0a0066, float:1.8343553E38)
            goto L_0x0167
        L_0x0162:
            r6 = r10
            goto L_0x0167
        L_0x0164:
            r6 = r11
            goto L_0x0167
        L_0x0166:
            r6 = r7
        L_0x0167:
            android.content.res.Resources r0 = r0.getResources()
            java.lang.String r0 = r0.getResourceName(r6)
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = r5.concat(r0)
            r1.<init>(r0)
            throw r1
        L_0x0179:
            android.view.LayoutInflater r0 = r34.getLayoutInflater()
            r1 = 2131558592(0x7f0d00c0, float:1.8742504E38)
            android.view.View r0 = r0.inflate(r1, r14, r15)
            android.view.View r1 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r7, r0)
            android.widget.TextView r1 = (android.widget.TextView) r1
            if (r1 == 0) goto L_0x02be
            r1 = 2131361907(0x7f0a0073, float:1.834358E38)
            android.view.View r3 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            android.widget.TextView r3 = (android.widget.TextView) r3
            if (r3 == 0) goto L_0x0298
            android.view.View r1 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r11, r0)
            r20 = r1
            android.widget.FrameLayout r20 = (android.widget.FrameLayout) r20
            if (r20 == 0) goto L_0x02bc
            android.view.View r1 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r10, r0)
            androidx.appcompat.widget.AppCompatImageView r1 = (androidx.appcompat.widget.AppCompatImageView) r1
            if (r1 == 0) goto L_0x02bf
            r1 = 2131361889(0x7f0a0061, float:1.8343543E38)
            android.view.View r3 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            com.google.android.material.imageview.ShapeableImageView r3 = (com.google.android.material.imageview.ShapeableImageView) r3
            if (r3 == 0) goto L_0x02b8
            r1 = 2131361890(0x7f0a0062, float:1.8343545E38)
            android.view.View r3 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            com.google.android.material.imageview.ShapeableImageView r3 = (com.google.android.material.imageview.ShapeableImageView) r3
            if (r3 == 0) goto L_0x0298
            android.view.View r1 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r6, r0)
            r21 = r1
            android.widget.TextView r21 = (android.widget.TextView) r21
            if (r21 == 0) goto L_0x02b6
            r1 = 2131361894(0x7f0a0066, float:1.8343553E38)
            android.view.View r3 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            android.widget.TextView r3 = (android.widget.TextView) r3
            if (r3 == 0) goto L_0x02b2
            r1 = 2131361896(0x7f0a0068, float:1.8343557E38)
            android.view.View r3 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            android.widget.TextView r3 = (android.widget.TextView) r3
            if (r3 == 0) goto L_0x02ae
            r1 = 2131361897(0x7f0a0069, float:1.834356E38)
            android.view.View r3 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            android.widget.TextView r3 = (android.widget.TextView) r3
            if (r3 == 0) goto L_0x0298
            r3 = 2131361900(0x7f0a006c, float:1.8343565E38)
            android.view.View r1 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r3, r0)
            androidx.constraintlayout.widget.ConstraintLayout r1 = (androidx.constraintlayout.widget.ConstraintLayout) r1
            if (r1 == 0) goto L_0x02aa
            r1 = 2131361901(0x7f0a006d, float:1.8343567E38)
            android.view.View r3 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.shimmer.ShimmerFrameLayout r3 = (com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.shimmer.ShimmerFrameLayout) r3
            if (r3 == 0) goto L_0x02a6
            r1 = 2131362202(0x7f0a019a, float:1.8344178E38)
            android.view.View r3 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            androidx.constraintlayout.widget.ConstraintLayout r3 = (androidx.constraintlayout.widget.ConstraintLayout) r3
            if (r3 == 0) goto L_0x02a2
            r1 = 2131362203(0x7f0a019b, float:1.834418E38)
            android.view.View r3 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            androidx.constraintlayout.widget.ConstraintLayout r3 = (androidx.constraintlayout.widget.ConstraintLayout) r3
            if (r3 == 0) goto L_0x0298
            r3 = 2131362207(0x7f0a019f, float:1.8344188E38)
            android.view.View r1 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r3, r0)
            androidx.constraintlayout.widget.ConstraintLayout r1 = (androidx.constraintlayout.widget.ConstraintLayout) r1
            if (r1 == 0) goto L_0x029e
            r1 = 2131363386(0x7f0a063a, float:1.834658E38)
            android.view.View r3 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            androidx.constraintlayout.widget.ConstraintLayout r3 = (androidx.constraintlayout.widget.ConstraintLayout) r3
            if (r3 == 0) goto L_0x029a
            r1 = 2131363387(0x7f0a063b, float:1.8346581E38)
            android.view.View r3 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            androidx.constraintlayout.widget.ConstraintLayout r3 = (androidx.constraintlayout.widget.ConstraintLayout) r3
            if (r3 == 0) goto L_0x0298
            r3 = 2131363389(0x7f0a063d, float:1.8346585E38)
            android.view.View r22 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r3, r0)
            if (r22 == 0) goto L_0x0294
            r1 = 2131363393(0x7f0a0641, float:1.8346594E38)
            android.view.View r3 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            com.google.android.material.imageview.ShapeableImageView r3 = (com.google.android.material.imageview.ShapeableImageView) r3
            if (r3 == 0) goto L_0x0290
            r10 = 2131363394(0x7f0a0642, float:1.8346596E38)
            android.view.View r1 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r10, r0)
            com.google.android.material.imageview.ShapeableImageView r1 = (com.google.android.material.imageview.ShapeableImageView) r1
            if (r1 == 0) goto L_0x02bf
            r1 = 2131363395(0x7f0a0643, float:1.8346598E38)
            android.view.View r23 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            if (r23 == 0) goto L_0x028c
            r1 = 2131363396(0x7f0a0644, float:1.83466E38)
            android.view.View r24 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            if (r24 == 0) goto L_0x0288
            r10 = 2131363397(0x7f0a0645, float:1.8346602E38)
            android.view.View r25 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r10, r0)
            if (r25 == 0) goto L_0x02bf
            oOOO0O0O.o0oooooo.OooOOOO r1 = new oOOO0O0O.o0oooooo.OooOOOO
            r19 = r0
            androidx.constraintlayout.widget.ConstraintLayout r19 = (androidx.constraintlayout.widget.ConstraintLayout) r19
            r18 = r1
            r18.<init>(r19, r20, r21, r22, r23, r24, r25)
            r2.invoke(r1)
            androidx.constraintlayout.widget.ConstraintLayout r0 = r1.HISPj7KHQ7()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r9)
            goto L_0x09b5
        L_0x0288:
            r10 = 2131363396(0x7f0a0644, float:1.83466E38)
            goto L_0x02bf
        L_0x028c:
            r10 = 2131363395(0x7f0a0643, float:1.8346598E38)
            goto L_0x02bf
        L_0x0290:
            r10 = 2131363393(0x7f0a0641, float:1.8346594E38)
            goto L_0x02bf
        L_0x0294:
            r10 = 2131363389(0x7f0a063d, float:1.8346585E38)
            goto L_0x02bf
        L_0x0298:
            r10 = r1
            goto L_0x02bf
        L_0x029a:
            r10 = 2131363386(0x7f0a063a, float:1.834658E38)
            goto L_0x02bf
        L_0x029e:
            r10 = 2131362207(0x7f0a019f, float:1.8344188E38)
            goto L_0x02bf
        L_0x02a2:
            r10 = 2131362202(0x7f0a019a, float:1.8344178E38)
            goto L_0x02bf
        L_0x02a6:
            r10 = 2131361901(0x7f0a006d, float:1.8343567E38)
            goto L_0x02bf
        L_0x02aa:
            r10 = 2131361900(0x7f0a006c, float:1.8343565E38)
            goto L_0x02bf
        L_0x02ae:
            r10 = 2131361896(0x7f0a0068, float:1.8343557E38)
            goto L_0x02bf
        L_0x02b2:
            r10 = 2131361894(0x7f0a0066, float:1.8343553E38)
            goto L_0x02bf
        L_0x02b6:
            r10 = r6
            goto L_0x02bf
        L_0x02b8:
            r10 = 2131361889(0x7f0a0061, float:1.8343543E38)
            goto L_0x02bf
        L_0x02bc:
            r10 = r11
            goto L_0x02bf
        L_0x02be:
            r10 = r7
        L_0x02bf:
            android.content.res.Resources r0 = r0.getResources()
            java.lang.String r0 = r0.getResourceName(r10)
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = r5.concat(r0)
            r1.<init>(r0)
            throw r1
        L_0x02d1:
            java.lang.String r3 = "medium_native"
            boolean r0 = r0.equals(r3)
            java.lang.String r3 = "ob1"
            java.lang.String r6 = "ob2"
            java.lang.String r10 = "ob3"
            java.lang.String r11 = "success_result"
            java.lang.String r7 = "app_lang"
            java.lang.String r14 = "app_lang2"
            if (r0 == 0) goto L_0x06fa
            int r0 = r36.hashCode()
            switch(r0) {
                case -1669477924: goto L_0x05d4;
                case -1252997409: goto L_0x047e;
                case 109758: goto L_0x032a;
                case 109759: goto L_0x0322;
                case 109760: goto L_0x031a;
                case 3404036: goto L_0x0310;
                case 110545371: goto L_0x0306;
                case 373558233: goto L_0x02fe;
                case 1167588684: goto L_0x02f6;
                case 1835510886: goto L_0x02ee;
                default: goto L_0x02ec;
            }
        L_0x02ec:
            goto L_0x05dc
        L_0x02ee:
            boolean r0 = r1.equals(r14)
            if (r0 != 0) goto L_0x0332
            goto L_0x05dc
        L_0x02f6:
            boolean r0 = r1.equals(r7)
            if (r0 != 0) goto L_0x0486
            goto L_0x05dc
        L_0x02fe:
            boolean r0 = r1.equals(r11)
            if (r0 != 0) goto L_0x06e1
            goto L_0x05dc
        L_0x0306:
            java.lang.String r0 = "tools"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L_0x06e1
            goto L_0x05dc
        L_0x0310:
            java.lang.String r0 = "ob_p"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L_0x06e1
            goto L_0x05dc
        L_0x031a:
            boolean r0 = r1.equals(r10)
            if (r0 != 0) goto L_0x0332
            goto L_0x05dc
        L_0x0322:
            boolean r0 = r1.equals(r6)
            if (r0 != 0) goto L_0x0332
            goto L_0x05dc
        L_0x032a:
            boolean r0 = r1.equals(r3)
            if (r0 != 0) goto L_0x0332
            goto L_0x05dc
        L_0x0332:
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r34)
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r13)
            r1 = 2131558601(0x7f0d00c9, float:1.8742522E38)
            r3 = 0
            android.view.View r0 = r0.inflate(r1, r3, r15)
            r1 = 2131361906(0x7f0a0072, float:1.8343578E38)
            android.view.View r3 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            android.widget.TextView r3 = (android.widget.TextView) r3
            if (r3 == 0) goto L_0x0469
            r1 = 2131361887(0x7f0a005f, float:1.834354E38)
            android.view.View r3 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            r22 = r3
            android.widget.FrameLayout r22 = (android.widget.FrameLayout) r22
            if (r22 == 0) goto L_0x0465
            r1 = 2131361888(0x7f0a0060, float:1.8343541E38)
            android.view.View r3 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            androidx.appcompat.widget.AppCompatImageView r3 = (androidx.appcompat.widget.AppCompatImageView) r3
            if (r3 == 0) goto L_0x0461
            r1 = 2131361889(0x7f0a0061, float:1.8343543E38)
            android.view.View r3 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            com.google.android.material.imageview.ShapeableImageView r3 = (com.google.android.material.imageview.ShapeableImageView) r3
            if (r3 == 0) goto L_0x045d
            r1 = 2131361891(0x7f0a0063, float:1.8343547E38)
            android.view.View r3 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            com.google.android.material.card.MaterialCardView r3 = (com.google.android.material.card.MaterialCardView) r3
            if (r3 == 0) goto L_0x045b
            r3 = 2131361893(0x7f0a0065, float:1.8343551E38)
            android.view.View r1 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r3, r0)
            android.widget.TextView r1 = (android.widget.TextView) r1
            if (r1 == 0) goto L_0x0457
            r1 = 2131361894(0x7f0a0066, float:1.8343553E38)
            android.view.View r3 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            android.widget.TextView r3 = (android.widget.TextView) r3
            if (r3 == 0) goto L_0x0453
            r1 = 2131361896(0x7f0a0068, float:1.8343557E38)
            android.view.View r3 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            android.widget.TextView r3 = (android.widget.TextView) r3
            if (r3 == 0) goto L_0x044f
            r1 = 2131361900(0x7f0a006c, float:1.8343565E38)
            android.view.View r3 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            androidx.constraintlayout.widget.ConstraintLayout r3 = (androidx.constraintlayout.widget.ConstraintLayout) r3
            if (r3 == 0) goto L_0x044b
            r1 = 2131361901(0x7f0a006d, float:1.8343567E38)
            android.view.View r3 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.shimmer.ShimmerFrameLayout r3 = (com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.shimmer.ShimmerFrameLayout) r3
            if (r3 == 0) goto L_0x0447
            r1 = 2131362202(0x7f0a019a, float:1.8344178E38)
            android.view.View r3 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            androidx.constraintlayout.widget.ConstraintLayout r3 = (androidx.constraintlayout.widget.ConstraintLayout) r3
            if (r3 == 0) goto L_0x0443
            r1 = 2131362207(0x7f0a019f, float:1.8344188E38)
            android.view.View r3 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            androidx.constraintlayout.widget.ConstraintLayout r3 = (androidx.constraintlayout.widget.ConstraintLayout) r3
            if (r3 == 0) goto L_0x043f
            r1 = 2131363385(0x7f0a0639, float:1.8346577E38)
            android.view.View r23 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            if (r23 == 0) goto L_0x043b
            r1 = 2131363386(0x7f0a063a, float:1.834658E38)
            android.view.View r3 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            androidx.constraintlayout.widget.ConstraintLayout r3 = (androidx.constraintlayout.widget.ConstraintLayout) r3
            if (r3 == 0) goto L_0x0437
            r1 = 2131363388(0x7f0a063c, float:1.8346583E38)
            android.view.View r24 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            if (r24 == 0) goto L_0x0433
            r1 = 2131363389(0x7f0a063d, float:1.8346585E38)
            android.view.View r25 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            if (r25 == 0) goto L_0x042f
            r1 = 2131363393(0x7f0a0641, float:1.8346594E38)
            android.view.View r3 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            com.google.android.material.imageview.ShapeableImageView r3 = (com.google.android.material.imageview.ShapeableImageView) r3
            if (r3 == 0) goto L_0x042b
            r1 = 2131363395(0x7f0a0643, float:1.8346598E38)
            android.view.View r26 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            if (r26 == 0) goto L_0x0427
            r1 = 2131363396(0x7f0a0644, float:1.83466E38)
            android.view.View r27 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            if (r27 == 0) goto L_0x0423
            oOOO0O0O.o0oooooo.OooOo0o r1 = new oOOO0O0O.o0oooooo.OooOo0o
            r21 = r0
            androidx.constraintlayout.widget.ConstraintLayout r21 = (androidx.constraintlayout.widget.ConstraintLayout) r21
            r20 = r1
            r20.<init>(r21, r22, r23, r24, r25, r26, r27)
            r2.invoke(r1)
            android.view.View r0 = r1.Wja3o2vx62()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r0, r12)
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            goto L_0x09b5
        L_0x0423:
            r10 = 2131363396(0x7f0a0644, float:1.83466E38)
            goto L_0x046c
        L_0x0427:
            r10 = 2131363395(0x7f0a0643, float:1.8346598E38)
            goto L_0x046c
        L_0x042b:
            r10 = 2131363393(0x7f0a0641, float:1.8346594E38)
            goto L_0x046c
        L_0x042f:
            r10 = 2131363389(0x7f0a063d, float:1.8346585E38)
            goto L_0x046c
        L_0x0433:
            r10 = 2131363388(0x7f0a063c, float:1.8346583E38)
            goto L_0x046c
        L_0x0437:
            r10 = 2131363386(0x7f0a063a, float:1.834658E38)
            goto L_0x046c
        L_0x043b:
            r10 = 2131363385(0x7f0a0639, float:1.8346577E38)
            goto L_0x046c
        L_0x043f:
            r10 = 2131362207(0x7f0a019f, float:1.8344188E38)
            goto L_0x046c
        L_0x0443:
            r10 = 2131362202(0x7f0a019a, float:1.8344178E38)
            goto L_0x046c
        L_0x0447:
            r10 = 2131361901(0x7f0a006d, float:1.8343567E38)
            goto L_0x046c
        L_0x044b:
            r10 = 2131361900(0x7f0a006c, float:1.8343565E38)
            goto L_0x046c
        L_0x044f:
            r10 = 2131361896(0x7f0a0068, float:1.8343557E38)
            goto L_0x046c
        L_0x0453:
            r10 = 2131361894(0x7f0a0066, float:1.8343553E38)
            goto L_0x046c
        L_0x0457:
            r10 = 2131361893(0x7f0a0065, float:1.8343551E38)
            goto L_0x046c
        L_0x045b:
            r10 = r1
            goto L_0x046c
        L_0x045d:
            r10 = 2131361889(0x7f0a0061, float:1.8343543E38)
            goto L_0x046c
        L_0x0461:
            r10 = 2131361888(0x7f0a0060, float:1.8343541E38)
            goto L_0x046c
        L_0x0465:
            r10 = 2131361887(0x7f0a005f, float:1.834354E38)
            goto L_0x046c
        L_0x0469:
            r10 = 2131361906(0x7f0a0072, float:1.8343578E38)
        L_0x046c:
            android.content.res.Resources r0 = r0.getResources()
            java.lang.String r0 = r0.getResourceName(r10)
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = r5.concat(r0)
            r1.<init>(r0)
            throw r1
        L_0x047e:
            boolean r0 = r1.equals(r8)
            if (r0 != 0) goto L_0x0486
            goto L_0x05dc
        L_0x0486:
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r34)
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r13)
            r1 = 2131558602(0x7f0d00ca, float:1.8742524E38)
            r3 = 0
            android.view.View r0 = r0.inflate(r1, r3, r15)
            r1 = 2131361906(0x7f0a0072, float:1.8343578E38)
            android.view.View r3 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            r23 = r3
            android.widget.TextView r23 = (android.widget.TextView) r23
            if (r23 == 0) goto L_0x05bf
            r1 = 2131361887(0x7f0a005f, float:1.834354E38)
            android.view.View r3 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            r24 = r3
            android.widget.FrameLayout r24 = (android.widget.FrameLayout) r24
            if (r24 == 0) goto L_0x05bb
            r1 = 2131361888(0x7f0a0060, float:1.8343541E38)
            android.view.View r3 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            androidx.appcompat.widget.AppCompatImageView r3 = (androidx.appcompat.widget.AppCompatImageView) r3
            if (r3 == 0) goto L_0x05b7
            r1 = 2131361893(0x7f0a0065, float:1.8343551E38)
            android.view.View r3 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            r25 = r3
            android.widget.TextView r25 = (android.widget.TextView) r25
            if (r25 == 0) goto L_0x05b3
            r1 = 2131361894(0x7f0a0066, float:1.8343553E38)
            android.view.View r3 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            android.widget.TextView r3 = (android.widget.TextView) r3
            if (r3 == 0) goto L_0x05af
            r1 = 2131361896(0x7f0a0068, float:1.8343557E38)
            android.view.View r3 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            r26 = r3
            android.widget.TextView r26 = (android.widget.TextView) r26
            if (r26 == 0) goto L_0x05ab
            r1 = 2131361900(0x7f0a006c, float:1.8343565E38)
            android.view.View r3 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            androidx.constraintlayout.widget.ConstraintLayout r3 = (androidx.constraintlayout.widget.ConstraintLayout) r3
            if (r3 == 0) goto L_0x05a7
            r1 = 2131361901(0x7f0a006d, float:1.8343567E38)
            android.view.View r3 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.shimmer.ShimmerFrameLayout r3 = (com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.shimmer.ShimmerFrameLayout) r3
            if (r3 == 0) goto L_0x05a3
            r1 = 2131362202(0x7f0a019a, float:1.8344178E38)
            android.view.View r3 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            androidx.constraintlayout.widget.ConstraintLayout r3 = (androidx.constraintlayout.widget.ConstraintLayout) r3
            if (r3 == 0) goto L_0x059f
            r1 = 2131362207(0x7f0a019f, float:1.8344188E38)
            android.view.View r3 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            r27 = r3
            androidx.constraintlayout.widget.ConstraintLayout r27 = (androidx.constraintlayout.widget.ConstraintLayout) r27
            if (r27 == 0) goto L_0x059b
            r1 = 2131362310(0x7f0a0206, float:1.8344397E38)
            android.view.View r3 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            r28 = r3
            android.widget.RelativeLayout r28 = (android.widget.RelativeLayout) r28
            if (r28 == 0) goto L_0x05c2
            r3 = 2131362535(0x7f0a02e7, float:1.8344853E38)
            android.view.View r1 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r3, r0)
            androidx.constraintlayout.widget.Guideline r1 = (androidx.constraintlayout.widget.Guideline) r1
            if (r1 == 0) goto L_0x0599
            r1 = 2131363385(0x7f0a0639, float:1.8346577E38)
            android.view.View r29 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            if (r29 == 0) goto L_0x0595
            r1 = 2131363386(0x7f0a063a, float:1.834658E38)
            android.view.View r3 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            androidx.constraintlayout.widget.ConstraintLayout r3 = (androidx.constraintlayout.widget.ConstraintLayout) r3
            if (r3 == 0) goto L_0x0591
            r1 = 2131363388(0x7f0a063c, float:1.8346583E38)
            android.view.View r30 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            if (r30 == 0) goto L_0x058d
            r1 = 2131363389(0x7f0a063d, float:1.8346585E38)
            android.view.View r31 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            if (r31 == 0) goto L_0x0589
            r1 = 2131363392(0x7f0a0640, float:1.8346592E38)
            android.view.View r3 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            androidx.constraintlayout.widget.Guideline r3 = (androidx.constraintlayout.widget.Guideline) r3
            if (r3 == 0) goto L_0x05c2
            r3 = 2131363395(0x7f0a0643, float:1.8346598E38)
            android.view.View r32 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r3, r0)
            if (r32 == 0) goto L_0x0585
            r1 = 2131363396(0x7f0a0644, float:1.83466E38)
            android.view.View r33 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            if (r33 == 0) goto L_0x0581
            oOOO0O0O.o0oooooo.OooOo r1 = new oOOO0O0O.o0oooooo.OooOo
            r22 = r0
            androidx.constraintlayout.widget.ConstraintLayout r22 = (androidx.constraintlayout.widget.ConstraintLayout) r22
            r21 = r1
            r21.<init>(r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33)
            r2.invoke(r1)
            android.view.View r0 = r1.Wja3o2vx62()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r0, r12)
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            goto L_0x09b5
        L_0x0581:
            r1 = 2131363396(0x7f0a0644, float:1.83466E38)
            goto L_0x05c2
        L_0x0585:
            r1 = 2131363395(0x7f0a0643, float:1.8346598E38)
            goto L_0x05c2
        L_0x0589:
            r1 = 2131363389(0x7f0a063d, float:1.8346585E38)
            goto L_0x05c2
        L_0x058d:
            r1 = 2131363388(0x7f0a063c, float:1.8346583E38)
            goto L_0x05c2
        L_0x0591:
            r1 = 2131363386(0x7f0a063a, float:1.834658E38)
            goto L_0x05c2
        L_0x0595:
            r1 = 2131363385(0x7f0a0639, float:1.8346577E38)
            goto L_0x05c2
        L_0x0599:
            r1 = r3
            goto L_0x05c2
        L_0x059b:
            r1 = 2131362207(0x7f0a019f, float:1.8344188E38)
            goto L_0x05c2
        L_0x059f:
            r1 = 2131362202(0x7f0a019a, float:1.8344178E38)
            goto L_0x05c2
        L_0x05a3:
            r1 = 2131361901(0x7f0a006d, float:1.8343567E38)
            goto L_0x05c2
        L_0x05a7:
            r1 = 2131361900(0x7f0a006c, float:1.8343565E38)
            goto L_0x05c2
        L_0x05ab:
            r1 = 2131361896(0x7f0a0068, float:1.8343557E38)
            goto L_0x05c2
        L_0x05af:
            r1 = 2131361894(0x7f0a0066, float:1.8343553E38)
            goto L_0x05c2
        L_0x05b3:
            r1 = 2131361893(0x7f0a0065, float:1.8343551E38)
            goto L_0x05c2
        L_0x05b7:
            r1 = 2131361888(0x7f0a0060, float:1.8343541E38)
            goto L_0x05c2
        L_0x05bb:
            r1 = 2131361887(0x7f0a005f, float:1.834354E38)
            goto L_0x05c2
        L_0x05bf:
            r1 = 2131361906(0x7f0a0072, float:1.8343578E38)
        L_0x05c2:
            android.content.res.Resources r0 = r0.getResources()
            java.lang.String r0 = r0.getResourceName(r1)
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = r5.concat(r0)
            r1.<init>(r0)
            throw r1
        L_0x05d4:
            java.lang.String r0 = "ob_perm"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L_0x06e1
        L_0x05dc:
            android.view.LayoutInflater r0 = r34.getLayoutInflater()
            r1 = 2131558599(0x7f0d00c7, float:1.8742518E38)
            r3 = 0
            android.view.View r0 = r0.inflate(r1, r3, r15)
            r1 = 2131361906(0x7f0a0072, float:1.8343578E38)
            android.view.View r3 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            android.widget.TextView r3 = (android.widget.TextView) r3
            if (r3 == 0) goto L_0x06cc
            r1 = 2131361887(0x7f0a005f, float:1.834354E38)
            android.view.View r3 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            r12 = r3
            android.widget.FrameLayout r12 = (android.widget.FrameLayout) r12
            if (r12 == 0) goto L_0x06a8
            r3 = 2131361888(0x7f0a0060, float:1.8343541E38)
            android.view.View r1 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r3, r0)
            androidx.appcompat.widget.AppCompatImageView r1 = (androidx.appcompat.widget.AppCompatImageView) r1
            if (r1 == 0) goto L_0x06b6
            r11 = r0
            androidx.cardview.widget.CardView r11 = (androidx.cardview.widget.CardView) r11
            r1 = 2131361893(0x7f0a0065, float:1.8343551E38)
            android.view.View r3 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            android.widget.TextView r3 = (android.widget.TextView) r3
            if (r3 == 0) goto L_0x06c8
            r1 = 2131361894(0x7f0a0066, float:1.8343553E38)
            android.view.View r3 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            android.widget.TextView r3 = (android.widget.TextView) r3
            if (r3 == 0) goto L_0x06c4
            r1 = 2131361896(0x7f0a0068, float:1.8343557E38)
            android.view.View r3 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            android.widget.TextView r3 = (android.widget.TextView) r3
            if (r3 == 0) goto L_0x06c0
            r1 = 2131361900(0x7f0a006c, float:1.8343565E38)
            android.view.View r3 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            androidx.constraintlayout.widget.ConstraintLayout r3 = (androidx.constraintlayout.widget.ConstraintLayout) r3
            if (r3 == 0) goto L_0x06bc
            r1 = 2131361901(0x7f0a006d, float:1.8343567E38)
            android.view.View r3 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.shimmer.ShimmerFrameLayout r3 = (com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.shimmer.ShimmerFrameLayout) r3
            if (r3 == 0) goto L_0x06b8
            r1 = 2131362202(0x7f0a019a, float:1.8344178E38)
            android.view.View r3 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            androidx.constraintlayout.widget.ConstraintLayout r3 = (androidx.constraintlayout.widget.ConstraintLayout) r3
            if (r3 == 0) goto L_0x06a8
            r3 = 2131362207(0x7f0a019f, float:1.8344188E38)
            android.view.View r1 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r3, r0)
            androidx.constraintlayout.widget.ConstraintLayout r1 = (androidx.constraintlayout.widget.ConstraintLayout) r1
            if (r1 == 0) goto L_0x06b6
            r1 = 2131363385(0x7f0a0639, float:1.8346577E38)
            android.view.View r13 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            if (r13 == 0) goto L_0x06b2
            r1 = 2131363386(0x7f0a063a, float:1.834658E38)
            android.view.View r3 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            androidx.constraintlayout.widget.ConstraintLayout r3 = (androidx.constraintlayout.widget.ConstraintLayout) r3
            if (r3 == 0) goto L_0x06a8
            r3 = 2131363388(0x7f0a063c, float:1.8346583E38)
            android.view.View r14 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r3, r0)
            if (r14 == 0) goto L_0x06ae
            r1 = 2131363389(0x7f0a063d, float:1.8346585E38)
            android.view.View r15 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            if (r15 == 0) goto L_0x06aa
            r1 = 2131363395(0x7f0a0643, float:1.8346598E38)
            android.view.View r16 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            if (r16 == 0) goto L_0x06a8
            r3 = 2131363396(0x7f0a0644, float:1.83466E38)
            android.view.View r17 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r3, r0)
            if (r17 == 0) goto L_0x06a4
            oOOO0O0O.o0oooooo.OooOo0 r0 = new oOOO0O0O.o0oooooo.OooOo0
            r10 = r0
            r10.<init>(r11, r12, r13, r14, r15, r16, r17)
            r2.invoke(r0)
            androidx.cardview.widget.CardView r0 = r0.HISPj7KHQ7()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r9)
            goto L_0x09b5
        L_0x06a4:
            r12 = 2131363396(0x7f0a0644, float:1.83466E38)
            goto L_0x06cf
        L_0x06a8:
            r12 = r1
            goto L_0x06cf
        L_0x06aa:
            r12 = 2131363389(0x7f0a063d, float:1.8346585E38)
            goto L_0x06cf
        L_0x06ae:
            r12 = 2131363388(0x7f0a063c, float:1.8346583E38)
            goto L_0x06cf
        L_0x06b2:
            r12 = 2131363385(0x7f0a0639, float:1.8346577E38)
            goto L_0x06cf
        L_0x06b6:
            r12 = r3
            goto L_0x06cf
        L_0x06b8:
            r12 = 2131361901(0x7f0a006d, float:1.8343567E38)
            goto L_0x06cf
        L_0x06bc:
            r12 = 2131361900(0x7f0a006c, float:1.8343565E38)
            goto L_0x06cf
        L_0x06c0:
            r12 = 2131361896(0x7f0a0068, float:1.8343557E38)
            goto L_0x06cf
        L_0x06c4:
            r12 = 2131361894(0x7f0a0066, float:1.8343553E38)
            goto L_0x06cf
        L_0x06c8:
            r12 = 2131361893(0x7f0a0065, float:1.8343551E38)
            goto L_0x06cf
        L_0x06cc:
            r12 = 2131361906(0x7f0a0072, float:1.8343578E38)
        L_0x06cf:
            android.content.res.Resources r0 = r0.getResources()
            java.lang.String r0 = r0.getResourceName(r12)
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = r5.concat(r0)
            r1.<init>(r0)
            throw r1
        L_0x06e1:
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r34)
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r13)
            oOOO0O0O.o0oooooo.OooOo0O r0 = oOOO0O0O.o0oooooo.C7173OooOo0O.HISPj7KHQ7(r0)
            r2.invoke(r0)
            android.view.View r0 = r0.Wja3o2vx62()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r0, r12)
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            goto L_0x09b5
        L_0x06fa:
            int r0 = r36.hashCode()
            switch(r0) {
                case 109758: goto L_0x0831;
                case 109759: goto L_0x0829;
                case 109760: goto L_0x0821;
                case 373558233: goto L_0x0800;
                case 1167588684: goto L_0x07f8;
                case 1835510886: goto L_0x07f0;
                case 2117969918: goto L_0x0703;
                default: goto L_0x0701;
            }
        L_0x0701:
            goto L_0x091a
        L_0x0703:
            java.lang.String r0 = "home_list"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L_0x070d
            goto L_0x091a
        L_0x070d:
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r34)
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r13)
            r1 = 2131558598(0x7f0d00c6, float:1.8742516E38)
            r3 = 0
            android.view.View r0 = r0.inflate(r1, r3, r15)
            r1 = 2131361906(0x7f0a0072, float:1.8343578E38)
            android.view.View r3 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            android.widget.TextView r3 = (android.widget.TextView) r3
            if (r3 == 0) goto L_0x07db
            r1 = 2131361889(0x7f0a0061, float:1.8343543E38)
            android.view.View r3 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            com.google.android.material.imageview.ShapeableImageView r3 = (com.google.android.material.imageview.ShapeableImageView) r3
            if (r3 == 0) goto L_0x07d7
            r1 = 2131361893(0x7f0a0065, float:1.8343551E38)
            android.view.View r3 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            android.widget.TextView r3 = (android.widget.TextView) r3
            if (r3 == 0) goto L_0x07d3
            r1 = 2131361894(0x7f0a0066, float:1.8343553E38)
            android.view.View r3 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            android.widget.TextView r3 = (android.widget.TextView) r3
            if (r3 == 0) goto L_0x07cf
            r1 = 2131361896(0x7f0a0068, float:1.8343557E38)
            android.view.View r3 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            android.widget.TextView r3 = (android.widget.TextView) r3
            if (r3 == 0) goto L_0x07cb
            r1 = 2131361900(0x7f0a006c, float:1.8343565E38)
            android.view.View r3 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            androidx.constraintlayout.widget.ConstraintLayout r3 = (androidx.constraintlayout.widget.ConstraintLayout) r3
            if (r3 == 0) goto L_0x07c7
            r1 = 2131361901(0x7f0a006d, float:1.8343567E38)
            android.view.View r3 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.shimmer.ShimmerFrameLayout r3 = (com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.shimmer.ShimmerFrameLayout) r3
            if (r3 == 0) goto L_0x07c3
            r1 = 2131363385(0x7f0a0639, float:1.8346577E38)
            android.view.View r8 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            if (r8 == 0) goto L_0x07bf
            r1 = 2131363388(0x7f0a063c, float:1.8346583E38)
            android.view.View r9 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            if (r9 == 0) goto L_0x07bb
            r1 = 2131363389(0x7f0a063d, float:1.8346585E38)
            android.view.View r10 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            if (r10 == 0) goto L_0x07b7
            r1 = 2131363393(0x7f0a0641, float:1.8346594E38)
            android.view.View r3 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            com.google.android.material.imageview.ShapeableImageView r3 = (com.google.android.material.imageview.ShapeableImageView) r3
            if (r3 == 0) goto L_0x07b3
            r1 = 2131363396(0x7f0a0644, float:1.83466E38)
            android.view.View r11 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            if (r11 == 0) goto L_0x07af
            oOOO0O0O.o0oooooo.OooOo00 r1 = new oOOO0O0O.o0oooooo.OooOo00
            r7 = r0
            androidx.constraintlayout.widget.ConstraintLayout r7 = (androidx.constraintlayout.widget.ConstraintLayout) r7
            r6 = r1
            r6.<init>(r7, r8, r9, r10, r11)
            r2.invoke(r1)
            android.view.View r0 = r1.Wja3o2vx62()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r0, r12)
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            goto L_0x09b5
        L_0x07af:
            r10 = 2131363396(0x7f0a0644, float:1.83466E38)
            goto L_0x07de
        L_0x07b3:
            r10 = 2131363393(0x7f0a0641, float:1.8346594E38)
            goto L_0x07de
        L_0x07b7:
            r10 = 2131363389(0x7f0a063d, float:1.8346585E38)
            goto L_0x07de
        L_0x07bb:
            r10 = 2131363388(0x7f0a063c, float:1.8346583E38)
            goto L_0x07de
        L_0x07bf:
            r10 = 2131363385(0x7f0a0639, float:1.8346577E38)
            goto L_0x07de
        L_0x07c3:
            r10 = 2131361901(0x7f0a006d, float:1.8343567E38)
            goto L_0x07de
        L_0x07c7:
            r10 = 2131361900(0x7f0a006c, float:1.8343565E38)
            goto L_0x07de
        L_0x07cb:
            r10 = 2131361896(0x7f0a0068, float:1.8343557E38)
            goto L_0x07de
        L_0x07cf:
            r10 = 2131361894(0x7f0a0066, float:1.8343553E38)
            goto L_0x07de
        L_0x07d3:
            r10 = 2131361893(0x7f0a0065, float:1.8343551E38)
            goto L_0x07de
        L_0x07d7:
            r10 = 2131361889(0x7f0a0061, float:1.8343543E38)
            goto L_0x07de
        L_0x07db:
            r10 = 2131361906(0x7f0a0072, float:1.8343578E38)
        L_0x07de:
            android.content.res.Resources r0 = r0.getResources()
            java.lang.String r0 = r0.getResourceName(r10)
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = r5.concat(r0)
            r1.<init>(r0)
            throw r1
        L_0x07f0:
            boolean r0 = r1.equals(r14)
            if (r0 != 0) goto L_0x0837
            goto L_0x091a
        L_0x07f8:
            boolean r0 = r1.equals(r7)
            if (r0 != 0) goto L_0x0837
            goto L_0x091a
        L_0x0800:
            boolean r0 = r1.equals(r11)
            if (r0 != 0) goto L_0x0808
            goto L_0x091a
        L_0x0808:
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r34)
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r13)
            oOOO0O0O.o0oooooo.OooOo0O r0 = oOOO0O0O.o0oooooo.C7173OooOo0O.HISPj7KHQ7(r0)
            r2.invoke(r0)
            android.view.View r0 = r0.Wja3o2vx62()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r0, r12)
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            goto L_0x09b5
        L_0x0821:
            boolean r0 = r1.equals(r10)
            if (r0 != 0) goto L_0x0837
            goto L_0x091a
        L_0x0829:
            boolean r0 = r1.equals(r6)
            if (r0 != 0) goto L_0x0837
            goto L_0x091a
        L_0x0831:
            boolean r0 = r1.equals(r3)
            if (r0 == 0) goto L_0x091a
        L_0x0837:
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r34)
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r13)
            r1 = 2131558603(0x7f0d00cb, float:1.8742526E38)
            r3 = 0
            android.view.View r0 = r0.inflate(r1, r3, r15)
            r1 = 2131361906(0x7f0a0072, float:1.8343578E38)
            android.view.View r3 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            android.widget.TextView r3 = (android.widget.TextView) r3
            if (r3 == 0) goto L_0x0905
            r1 = 2131361889(0x7f0a0061, float:1.8343543E38)
            android.view.View r3 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            com.google.android.material.imageview.ShapeableImageView r3 = (com.google.android.material.imageview.ShapeableImageView) r3
            if (r3 == 0) goto L_0x0901
            r1 = 2131361893(0x7f0a0065, float:1.8343551E38)
            android.view.View r3 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            android.widget.TextView r3 = (android.widget.TextView) r3
            if (r3 == 0) goto L_0x08fd
            r1 = 2131361894(0x7f0a0066, float:1.8343553E38)
            android.view.View r3 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            android.widget.TextView r3 = (android.widget.TextView) r3
            if (r3 == 0) goto L_0x08f9
            r1 = 2131361896(0x7f0a0068, float:1.8343557E38)
            android.view.View r3 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            android.widget.TextView r3 = (android.widget.TextView) r3
            if (r3 == 0) goto L_0x08f5
            r1 = 2131361900(0x7f0a006c, float:1.8343565E38)
            android.view.View r3 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            androidx.constraintlayout.widget.ConstraintLayout r3 = (androidx.constraintlayout.widget.ConstraintLayout) r3
            if (r3 == 0) goto L_0x08f1
            r1 = 2131361901(0x7f0a006d, float:1.8343567E38)
            android.view.View r3 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.shimmer.ShimmerFrameLayout r3 = (com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.shimmer.ShimmerFrameLayout) r3
            if (r3 == 0) goto L_0x08ed
            r1 = 2131363385(0x7f0a0639, float:1.8346577E38)
            android.view.View r8 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            if (r8 == 0) goto L_0x08e9
            r1 = 2131363388(0x7f0a063c, float:1.8346583E38)
            android.view.View r9 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            if (r9 == 0) goto L_0x08e5
            r1 = 2131363389(0x7f0a063d, float:1.8346585E38)
            android.view.View r10 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            if (r10 == 0) goto L_0x08e1
            r1 = 2131363393(0x7f0a0641, float:1.8346594E38)
            android.view.View r3 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            com.google.android.material.imageview.ShapeableImageView r3 = (com.google.android.material.imageview.ShapeableImageView) r3
            if (r3 == 0) goto L_0x08dd
            r1 = 2131363396(0x7f0a0644, float:1.83466E38)
            android.view.View r11 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            if (r11 == 0) goto L_0x08d9
            oOOO0O0O.o0oooooo.OooOoO0 r1 = new oOOO0O0O.o0oooooo.OooOoO0
            r7 = r0
            androidx.constraintlayout.widget.ConstraintLayout r7 = (androidx.constraintlayout.widget.ConstraintLayout) r7
            r6 = r1
            r6.<init>(r7, r8, r9, r10, r11)
            r2.invoke(r1)
            android.view.View r0 = r1.Wja3o2vx62()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r0, r12)
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            goto L_0x09b5
        L_0x08d9:
            r10 = 2131363396(0x7f0a0644, float:1.83466E38)
            goto L_0x0908
        L_0x08dd:
            r10 = 2131363393(0x7f0a0641, float:1.8346594E38)
            goto L_0x0908
        L_0x08e1:
            r10 = 2131363389(0x7f0a063d, float:1.8346585E38)
            goto L_0x0908
        L_0x08e5:
            r10 = 2131363388(0x7f0a063c, float:1.8346583E38)
            goto L_0x0908
        L_0x08e9:
            r10 = 2131363385(0x7f0a0639, float:1.8346577E38)
            goto L_0x0908
        L_0x08ed:
            r10 = 2131361901(0x7f0a006d, float:1.8343567E38)
            goto L_0x0908
        L_0x08f1:
            r10 = 2131361900(0x7f0a006c, float:1.8343565E38)
            goto L_0x0908
        L_0x08f5:
            r10 = 2131361896(0x7f0a0068, float:1.8343557E38)
            goto L_0x0908
        L_0x08f9:
            r10 = 2131361894(0x7f0a0066, float:1.8343553E38)
            goto L_0x0908
        L_0x08fd:
            r10 = 2131361893(0x7f0a0065, float:1.8343551E38)
            goto L_0x0908
        L_0x0901:
            r10 = 2131361889(0x7f0a0061, float:1.8343543E38)
            goto L_0x0908
        L_0x0905:
            r10 = 2131361906(0x7f0a0072, float:1.8343578E38)
        L_0x0908:
            android.content.res.Resources r0 = r0.getResources()
            java.lang.String r0 = r0.getResourceName(r10)
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = r5.concat(r0)
            r1.<init>(r0)
            throw r1
        L_0x091a:
            android.view.LayoutInflater r0 = r34.getLayoutInflater()
            r1 = 2131558604(0x7f0d00cc, float:1.8742529E38)
            r3 = 0
            android.view.View r0 = r0.inflate(r1, r3, r15)
            r1 = 2131361906(0x7f0a0072, float:1.8343578E38)
            android.view.View r3 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            android.widget.TextView r3 = (android.widget.TextView) r3
            if (r3 == 0) goto L_0x09b8
            r3 = 2131361889(0x7f0a0061, float:1.8343543E38)
            android.view.View r1 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r3, r0)
            com.google.android.material.imageview.ShapeableImageView r1 = (com.google.android.material.imageview.ShapeableImageView) r1
            if (r1 == 0) goto L_0x09b6
            r1 = 2131361893(0x7f0a0065, float:1.8343551E38)
            android.view.View r3 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            android.widget.TextView r3 = (android.widget.TextView) r3
            if (r3 == 0) goto L_0x09b8
            r3 = 2131361894(0x7f0a0066, float:1.8343553E38)
            android.view.View r1 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r3, r0)
            android.widget.TextView r1 = (android.widget.TextView) r1
            if (r1 == 0) goto L_0x09b6
            r1 = 2131361896(0x7f0a0068, float:1.8343557E38)
            android.view.View r3 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            android.widget.TextView r3 = (android.widget.TextView) r3
            if (r3 == 0) goto L_0x09b8
            r3 = 2131361900(0x7f0a006c, float:1.8343565E38)
            android.view.View r1 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r3, r0)
            androidx.constraintlayout.widget.ConstraintLayout r1 = (androidx.constraintlayout.widget.ConstraintLayout) r1
            if (r1 == 0) goto L_0x09b6
            r1 = 2131361901(0x7f0a006d, float:1.8343567E38)
            android.view.View r3 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.shimmer.ShimmerFrameLayout r3 = (com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.shimmer.ShimmerFrameLayout) r3
            if (r3 == 0) goto L_0x09b8
            r3 = 2131363385(0x7f0a0639, float:1.8346577E38)
            android.view.View r12 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r3, r0)
            if (r12 == 0) goto L_0x09b6
            r1 = 2131363388(0x7f0a063c, float:1.8346583E38)
            android.view.View r13 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            if (r13 == 0) goto L_0x09b8
            r3 = 2131363389(0x7f0a063d, float:1.8346585E38)
            android.view.View r14 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r3, r0)
            if (r14 == 0) goto L_0x09b6
            r1 = 2131363393(0x7f0a0641, float:1.8346594E38)
            android.view.View r3 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r1, r0)
            com.google.android.material.imageview.ShapeableImageView r3 = (com.google.android.material.imageview.ShapeableImageView) r3
            if (r3 == 0) goto L_0x09b8
            r3 = 2131363396(0x7f0a0644, float:1.83466E38)
            android.view.View r15 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(r3, r0)
            if (r15 == 0) goto L_0x09b6
            oOOO0O0O.o0oooooo.OooOoO r1 = new oOOO0O0O.o0oooooo.OooOoO
            r11 = r0
            androidx.constraintlayout.widget.ConstraintLayout r11 = (androidx.constraintlayout.widget.ConstraintLayout) r11
            r10 = r1
            r10.<init>(r11, r12, r13, r14, r15)
            r2.invoke(r1)
            androidx.constraintlayout.widget.ConstraintLayout r0 = r1.HISPj7KHQ7()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r9)
        L_0x09b5:
            return r0
        L_0x09b6:
            r10 = r3
            goto L_0x09b9
        L_0x09b8:
            r10 = r1
        L_0x09b9:
            android.content.res.Resources r0 = r0.getResources()
            java.lang.String r0 = r0.getResourceName(r10)
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = r5.concat(r0)
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pdf.read.view.pdfreader.pdfviewer.editor.base.extantion.AdsLocalExtKt.HISPj7KHQ7(android.app.Activity, java.lang.String, java.lang.String, kotlin.jvm.functions.Function1):android.view.ViewGroup");
    }

    public static /* synthetic */ ViewGroup Wja3o2vx62(Activity activity, String str, String str2, int i) {
        if ((i & 2) != 0) {
            str2 = "gen";
        }
        return HISPj7KHQ7(activity, str, str2, new HISPj7KHQ7(0));
    }

    @Keep
    private static final <T extends C2695HISPj7KHQ7> ViewGroup inflateBinding(Activity activity, Function1<? super LayoutInflater, ? extends T> function1, Function1<? super T, Unit> function12) {
        LayoutInflater from = LayoutInflater.from(activity);
        C8255OooO0o0.OooOO0o(from, "from(...)");
        C2695HISPj7KHQ7 hISPj7KHQ7 = (C2695HISPj7KHQ7) function1.invoke(from);
        function12.invoke(hISPj7KHQ7);
        View Wja3o2vx62 = hISPj7KHQ7.Wja3o2vx62();
        C8255OooO0o0.OooOO0O(Wja3o2vx62, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) Wja3o2vx62;
    }
}
