package com.artifex.mupdfdemo;

import android.app.AlertDialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.RectF;
import android.net.Uri;
import android.text.method.PasswordTransformationMethod;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.EditText;
import com.artifex.mupdfdemo.Annotation;
import com.artifex.mupdfdemo.FilePicker;
import com.artifex.mupdfdemo.MuPDFCore;
import com.artifex.mupdfdemo.MuPDFView;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.util.ArrayList;

public class MuPDFPageView extends PageView implements MuPDFView {
    public Runnable changeReporter;
    private AsyncTask<PointF[][], Void, Void> mAddInk;
    private AsyncTask<PointF[], Void, Void> mAddStrikeOut;
    public Annotation[] mAnnotations;
    private AsyncTask<Void, Void, String> mCheckSignature;
    private final AlertDialog.Builder mChoiceEntryBuilder;
    public final MuPDFCore mCore;
    private AsyncTask<Integer, Void, Void> mDeleteAnnotation;
    public final EditText mEditText;
    public final FilePicker.FilePickerSupport mFilePickerSupport;
    private AsyncTask<Void, Void, Annotation[]> mLoadAnnotations;
    private AsyncTask<Void, Void, RectF[]> mLoadWidgetAreas;
    private AsyncTask<Void, Void, PassClickResult> mPassClick;
    private final AlertDialog mPasswordEntry;
    private final AlertDialog.Builder mPasswordEntryBuilder;
    public final EditText mPasswordText;
    private int mSelectedAnnotationIndex = -1;
    public AsyncTask<String, Void, Void> mSetWidgetChoice;
    public AsyncTask<String, Void, Boolean> mSetWidgetText;
    private AsyncTask<Void, Void, Boolean> mSign;
    public final AlertDialog.Builder mSignatureReportBuilder;
    private final AlertDialog.Builder mSigningDialogBuilder;
    private final AlertDialog mTextEntry;
    private final AlertDialog.Builder mTextEntryBuilder;
    public RectF[] mWidgetAreas;

    /* renamed from: com.artifex.mupdfdemo.MuPDFPageView$21  reason: invalid class name */
    public static /* synthetic */ class AnonymousClass21 {
        static final /* synthetic */ int[] $SwitchMap$com$artifex$mupdfdemo$Annotation$Type;

        /* JADX WARNING: Can't wrap try/catch for region: R(12:0|1|2|3|4|5|6|7|8|9|10|12) */
        /* JADX WARNING: Code restructure failed: missing block: B:13:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                com.artifex.mupdfdemo.Annotation$Type[] r0 = com.artifex.mupdfdemo.Annotation.Type.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                $SwitchMap$com$artifex$mupdfdemo$Annotation$Type = r0
                com.artifex.mupdfdemo.Annotation$Type r1 = com.artifex.mupdfdemo.Annotation.Type.HIGHLIGHT     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = $SwitchMap$com$artifex$mupdfdemo$Annotation$Type     // Catch:{ NoSuchFieldError -> 0x001d }
                com.artifex.mupdfdemo.Annotation$Type r1 = com.artifex.mupdfdemo.Annotation.Type.UNDERLINE     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = $SwitchMap$com$artifex$mupdfdemo$Annotation$Type     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.artifex.mupdfdemo.Annotation$Type r1 = com.artifex.mupdfdemo.Annotation.Type.SQUIGGLY     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = $SwitchMap$com$artifex$mupdfdemo$Annotation$Type     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.artifex.mupdfdemo.Annotation$Type r1 = com.artifex.mupdfdemo.Annotation.Type.STRIKEOUT     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = $SwitchMap$com$artifex$mupdfdemo$Annotation$Type     // Catch:{ NoSuchFieldError -> 0x003e }
                com.artifex.mupdfdemo.Annotation$Type r1 = com.artifex.mupdfdemo.Annotation.Type.INK     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.artifex.mupdfdemo.MuPDFPageView.AnonymousClass21.<clinit>():void");
        }
    }

    /* renamed from: com.artifex.mupdfdemo.MuPDFPageView$AnonymousClass21  reason: case insensitive filesystem */
    public static class C3553AnonymousClass21 {
        static final int[] $SwitchMap$com$artifex$mupdfdemo$SignatureState;

        /* JADX WARNING: Can't wrap try/catch for region: R(16:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|13|14|15|16|17|18|19|20|(3:21|22|24)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(18:0|1|2|3|(2:5|6)|7|9|10|11|13|14|15|16|17|18|19|20|(3:21|22|24)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0037 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x003f */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x0047 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:21:0x0050 */
        static {
            /*
                com.artifex.mupdfdemo.SignatureState[] r0 = com.artifex.mupdfdemo.SignatureState.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                $SwitchMap$com$artifex$mupdfdemo$SignatureState = r0
                r1 = 1
                com.artifex.mupdfdemo.SignatureState r2 = com.artifex.mupdfdemo.SignatureState.NoSupport     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                r0 = 2
                int[] r2 = $SwitchMap$com$artifex$mupdfdemo$SignatureState     // Catch:{ NoSuchFieldError -> 0x001d }
                com.artifex.mupdfdemo.SignatureState r3 = com.artifex.mupdfdemo.SignatureState.Unsigned     // Catch:{ NoSuchFieldError -> 0x001d }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2[r3] = r0     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                r2 = 3
                int[] r3 = $SwitchMap$com$artifex$mupdfdemo$SignatureState     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.artifex.mupdfdemo.SignatureState r4 = com.artifex.mupdfdemo.SignatureState.Signed     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r3[r4] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                com.artifex.mupdfdemo.Annotation$Type[] r3 = com.artifex.mupdfdemo.Annotation.Type.values()
                int r3 = r3.length
                int[] r3 = new int[r3]
                com.artifex.mupdfdemo.Annotation$Type r4 = com.artifex.mupdfdemo.Annotation.Type.HIGHLIGHT     // Catch:{ NoSuchFieldError -> 0x0037 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0037 }
                r3[r4] = r1     // Catch:{ NoSuchFieldError -> 0x0037 }
            L_0x0037:
                com.artifex.mupdfdemo.Annotation$Type r1 = com.artifex.mupdfdemo.Annotation.Type.UNDERLINE     // Catch:{ NoSuchFieldError -> 0x003f }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003f }
                r3[r1] = r0     // Catch:{ NoSuchFieldError -> 0x003f }
            L_0x003f:
                com.artifex.mupdfdemo.Annotation$Type r0 = com.artifex.mupdfdemo.Annotation.Type.SQUIGGLY     // Catch:{ NoSuchFieldError -> 0x0047 }
                int r0 = r0.ordinal()     // Catch:{ NoSuchFieldError -> 0x0047 }
                r3[r0] = r2     // Catch:{ NoSuchFieldError -> 0x0047 }
            L_0x0047:
                com.artifex.mupdfdemo.Annotation$Type r0 = com.artifex.mupdfdemo.Annotation.Type.STRIKEOUT     // Catch:{ NoSuchFieldError -> 0x0050 }
                int r0 = r0.ordinal()     // Catch:{ NoSuchFieldError -> 0x0050 }
                r1 = 4
                r3[r0] = r1     // Catch:{ NoSuchFieldError -> 0x0050 }
            L_0x0050:
                com.artifex.mupdfdemo.Annotation$Type r0 = com.artifex.mupdfdemo.Annotation.Type.INK     // Catch:{ NoSuchFieldError -> 0x0059 }
                int r0 = r0.ordinal()     // Catch:{ NoSuchFieldError -> 0x0059 }
                r1 = 5
                r3[r0] = r1     // Catch:{ NoSuchFieldError -> 0x0059 }
            L_0x0059:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.artifex.mupdfdemo.MuPDFPageView.C3553AnonymousClass21.<clinit>():void");
        }
    }

    public MuPDFPageView(Context context, FilePicker.FilePickerSupport filePickerSupport, MuPDFCore muPDFCore, Point point, MuPDFPageAdapter muPDFPageAdapter) {
        super(context, point, muPDFPageAdapter);
        this.mFilePickerSupport = filePickerSupport;
        this.mCore = muPDFCore;
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        this.mTextEntryBuilder = builder;
        builder.setTitle(getContext().getString(R.string.fill_out_text_field));
        EditText editText = (EditText) ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(R.layout.textentry, (ViewGroup) null);
        this.mEditText = editText;
        builder.setView(editText);
        builder.setNegativeButton(R.string.str_action_cancel, new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        });
        builder.setPositiveButton(R.string.str_action_ok, new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface dialogInterface, int i) {
                MuPDFPageView.this.mSetWidgetText = new AsyncTask<String, Void, Boolean>() {
                    public Boolean doInBackground(String... strArr) {
                        MuPDFPageView muPDFPageView = MuPDFPageView.this;
                        return Boolean.valueOf(muPDFPageView.mCore.setFocusedWidgetText(muPDFPageView.mPageNumber, strArr[0]));
                    }

                    public void onPostExecute(Boolean bool) {
                        MuPDFPageView.this.changeReporter.run();
                        if (!bool.booleanValue()) {
                            MuPDFPageView muPDFPageView = MuPDFPageView.this;
                            muPDFPageView.invokeTextDialog(muPDFPageView.mEditText.getText().toString());
                        }
                    }
                };
                MuPDFPageView muPDFPageView = MuPDFPageView.this;
                muPDFPageView.mSetWidgetText.execute((Params[]) new String[]{muPDFPageView.mEditText.getText().toString()});
            }
        });
        this.mTextEntry = builder.create();
        AlertDialog.Builder builder2 = new AlertDialog.Builder(context);
        this.mChoiceEntryBuilder = builder2;
        builder2.setTitle(getContext().getString(R.string.choose_value));
        AlertDialog.Builder builder3 = new AlertDialog.Builder(context);
        this.mSigningDialogBuilder = builder3;
        builder3.setTitle("Select certificate and sign?");
        builder3.setNegativeButton(R.string.str_action_cancel, new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        });
        builder3.setPositiveButton(R.string.str_action_okay, new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface dialogInterface, int i) {
                new FilePicker(MuPDFPageView.this.mFilePickerSupport) {
                    public void onPick(Uri uri) {
                        MuPDFPageView.this.signWithKeyFile(uri);
                    }
                }.pick();
            }
        });
        AlertDialog.Builder builder4 = new AlertDialog.Builder(context);
        this.mSignatureReportBuilder = builder4;
        builder4.setTitle("Signature checked");
        builder4.setPositiveButton(R.string.str_action_okay, new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        });
        EditText editText2 = new EditText(context);
        this.mPasswordText = editText2;
        editText2.setInputType(128);
        editText2.setTransformationMethod(new PasswordTransformationMethod());
        AlertDialog.Builder builder5 = new AlertDialog.Builder(context);
        this.mPasswordEntryBuilder = builder5;
        builder5.setTitle(R.string.str_enter_password);
        builder5.setView(editText2);
        builder5.setNegativeButton(R.string.str_action_cancel, new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        });
        this.mPasswordEntry = builder5.create();
    }

    public void addMarkup(PointF[] pointFArr, Annotation.Type type) {
        this.mCore.addMarkupAnnotation(this.mPageNumber, pointFArr, type);
    }

    public boolean copySelection() {
        final StringBuilder sb = new StringBuilder();
        processSelectedText(new TextProcessor() {
            StringBuilder line;

            public void onEndLine() {
                if (sb.length() > 0) {
                    sb.append(10);
                }
                sb.append(this.line);
            }

            public void onStartLine() {
                this.line = new StringBuilder();
            }

            public void onWord(TextWord textWord) {
                if (this.line.length() > 0) {
                    this.line.append(' ');
                }
                this.line.append(textWord.w);
            }
        });
        if (sb.length() == 0) {
            return false;
        }
        ((ClipboardManager) this.mContext.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("MuPDF", sb));
        deselectText();
        return true;
    }

    public void deleteSelectedAnnotation() {
        if (this.mSelectedAnnotationIndex != -1) {
            AsyncTask<Integer, Void, Void> asyncTask = this.mDeleteAnnotation;
            if (asyncTask != null) {
                asyncTask.cancel(true);
            }
            AnonymousClass15 r0 = new AsyncTask<Integer, Void, Void>() {
                public Void doInBackground(Integer... numArr) {
                    MuPDFPageView muPDFPageView = MuPDFPageView.this;
                    muPDFPageView.mCore.deleteAnnotation(muPDFPageView.mPageNumber, numArr[0].intValue());
                    return null;
                }

                public void onPostExecute(Void voidR) {
                    MuPDFPageView.this.loadAnnotations();
                    MuPDFPageView.this.update();
                }
            };
            this.mDeleteAnnotation = r0;
            r0.execute((Params[]) new Integer[]{Integer.valueOf(this.mSelectedAnnotationIndex)});
            this.mSelectedAnnotationIndex = -1;
            setItemSelectBox((RectF) null);
        }
    }

    public void deselectAnnotation() {
        this.mSelectedAnnotationIndex = -1;
        setItemSelectBox((RectF) null);
    }

    public CancellableTaskDefinition<Void, Void> getDrawPageTask(Bitmap bitmap, int i, int i2, int i3, int i4, int i5, int i6) {
        final Bitmap bitmap2 = bitmap;
        final int i7 = i;
        final int i8 = i2;
        final int i9 = i3;
        final int i10 = i4;
        final int i11 = i5;
        final int i12 = i6;
        return new MuPDFCancellableTaskDefinition<Void, Void>(this.mCore) {
            public Void doInBackground(MuPDFCore.Cookie cookie, Void... voidArr) {
                MuPDFPageView muPDFPageView = MuPDFPageView.this;
                muPDFPageView.mCore.drawPage(bitmap2, muPDFPageView.mPageNumber, i7, i8, i9, i10, i11, i12, cookie);
                return null;
            }
        };
    }

    public LinkInfo[] getLinkInfo() {
        return this.mCore.getPageLinks(this.mPageNumber);
    }

    public TextWord[][] getText() {
        return this.mCore.textLines(this.mPageNumber);
    }

    public CancellableTaskDefinition<Void, Void> getUpdatePageTask(Bitmap bitmap, int i, int i2, int i3, int i4, int i5, int i6) {
        final Bitmap bitmap2 = bitmap;
        final int i7 = i;
        final int i8 = i2;
        final int i9 = i3;
        final int i10 = i4;
        final int i11 = i5;
        final int i12 = i6;
        return new MuPDFCancellableTaskDefinition<Void, Void>(this.mCore) {
            public Void doInBackground(MuPDFCore.Cookie cookie, Void... voidArr) {
                MuPDFPageView muPDFPageView = MuPDFPageView.this;
                muPDFPageView.mCore.updatePage(bitmap2, muPDFPageView.mPageNumber, i7, i8, i9, i10, i11, i12, cookie);
                return null;
            }
        };
    }

    public LinkInfo hitLink(float f, float f2) {
        float width = (this.mSourceScale * ((float) getWidth())) / ((float) this.mSize.x);
        float left = (f - ((float) getLeft())) / width;
        float top = (f2 - ((float) getTop())) / width;
        for (LinkInfo linkInfo : this.mLinks) {
            if (linkInfo.rect.contains(left, top)) {
                return linkInfo;
            }
        }
        return null;
    }

    public void invokeChoiceDialog(final String[] strArr) {
        this.mChoiceEntryBuilder.setItems(strArr, new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface dialogInterface, int i) {
                MuPDFPageView.this.mSetWidgetChoice = new AsyncTask<String, Void, Void>() {
                    public Void doInBackground(String... strArr) {
                        MuPDFPageView.this.mCore.setFocusedWidgetChoiceSelected(new String[]{strArr[0]});
                        return null;
                    }

                    public void onPostExecute(Void voidR) {
                        MuPDFPageView.this.changeReporter.run();
                    }
                };
                MuPDFPageView.this.mSetWidgetChoice.execute((Params[]) new String[]{strArr[i]});
            }
        });
        this.mChoiceEntryBuilder.create().show();
    }

    public void invokeSignatureCheckingDialog() {
        AnonymousClass10 r0 = new AsyncTask<Void, Void, String>() {
            public String doInBackground(Void... voidArr) {
                return MuPDFPageView.this.mCore.checkFocusedSignature();
            }

            public void onPostExecute(String str) {
                AlertDialog create = MuPDFPageView.this.mSignatureReportBuilder.create();
                create.setMessage(str);
                create.show();
            }
        };
        this.mCheckSignature = r0;
        r0.execute((Params[]) new Void[0]);
    }

    public void invokeSigningDialog() {
        this.mSigningDialogBuilder.create().show();
    }

    public void invokeTextDialog(String str) {
        this.mEditText.setText(str);
        this.mTextEntry.getWindow().setSoftInputMode(5);
        this.mTextEntry.show();
    }

    public void loadAnnotations() {
        this.mAnnotations = null;
        AsyncTask<Void, Void, Annotation[]> asyncTask = this.mLoadAnnotations;
        if (asyncTask != null) {
            asyncTask.cancel(true);
        }
        AnonymousClass19 r0 = new AsyncTask<Void, Void, Annotation[]>() {
            public Annotation[] doInBackground(Void... voidArr) {
                MuPDFPageView muPDFPageView = MuPDFPageView.this;
                return muPDFPageView.mCore.getAnnoations(muPDFPageView.mPageNumber);
            }

            public void onPostExecute(Annotation[] annotationArr) {
                MuPDFPageView.this.mAnnotations = annotationArr;
            }
        };
        this.mLoadAnnotations = r0;
        r0.execute((Params[]) new Void[0]);
    }

    public boolean markupSelection(final Annotation.Type type) {
        final ArrayList arrayList = new ArrayList();
        processSelectedText(new TextProcessor() {
            RectF rect;

            public void onEndLine() {
                if (!this.rect.isEmpty()) {
                    ArrayList arrayList = arrayList;
                    RectF rectF = this.rect;
                    arrayList.add(new PointF(rectF.left, rectF.bottom));
                    ArrayList arrayList2 = arrayList;
                    RectF rectF2 = this.rect;
                    arrayList2.add(new PointF(rectF2.right, rectF2.bottom));
                    ArrayList arrayList3 = arrayList;
                    RectF rectF3 = this.rect;
                    arrayList3.add(new PointF(rectF3.right, rectF3.top));
                    ArrayList arrayList4 = arrayList;
                    RectF rectF4 = this.rect;
                    arrayList4.add(new PointF(rectF4.left, rectF4.top));
                }
            }

            public void onStartLine() {
                this.rect = new RectF();
            }

            public void onWord(TextWord textWord) {
                this.rect.union(textWord);
            }
        });
        if (arrayList.size() == 0) {
            return false;
        }
        AnonymousClass14 r1 = new AsyncTask<PointF[], Void, Void>() {
            public Void doInBackground(PointF[]... pointFArr) {
                MuPDFPageView.this.addMarkup(pointFArr[0], type);
                return null;
            }

            public void onPostExecute(Void voidR) {
                MuPDFPageView.this.loadAnnotations();
                MuPDFPageView.this.update();
            }
        };
        this.mAddStrikeOut = r1;
        r1.execute((Params[]) new PointF[][]{(PointF[]) arrayList.toArray(new PointF[arrayList.size()])});
        deselectText();
        return true;
    }

    public MuPDFView.Hit passClickEvent(float f, float f2) {
        boolean z;
        int i;
        float width = (this.mSourceScale * ((float) getWidth())) / ((float) this.mSize.x);
        final float left = (f - ((float) getLeft())) / width;
        final float top = (f2 - ((float) getTop())) / width;
        if (this.mAnnotations != null) {
            int i2 = 0;
            while (true) {
                Annotation[] annotationArr = this.mAnnotations;
                if (i2 >= annotationArr.length) {
                    z = false;
                    break;
                } else if (annotationArr[i2].contains(left, top)) {
                    z = true;
                    break;
                } else {
                    i2++;
                }
            }
            if (z && ((i = AnonymousClass21.$SwitchMap$com$artifex$mupdfdemo$Annotation$Type[this.mAnnotations[i2].type.ordinal()]) == 1 || i == 2 || i == 3 || i == 4 || i == 5)) {
                this.mSelectedAnnotationIndex = i2;
                setItemSelectBox(this.mAnnotations[i2]);
                return MuPDFView.Hit.Annotation;
            }
        } else {
            z = false;
        }
        this.mSelectedAnnotationIndex = -1;
        setItemSelectBox((RectF) null);
        if (!this.mCore.javascriptSupported()) {
            return MuPDFView.Hit.Nothing;
        }
        if (this.mWidgetAreas != null) {
            int i3 = 0;
            while (true) {
                RectF[] rectFArr = this.mWidgetAreas;
                if (i3 >= rectFArr.length || z) {
                    break;
                }
                if (rectFArr[i3].contains(left, top)) {
                    z = true;
                }
                i3++;
            }
        }
        if (!z) {
            return MuPDFView.Hit.Nothing;
        }
        AnonymousClass11 r0 = new AsyncTask<Void, Void, PassClickResult>() {
            public PassClickResult doInBackground(Void... voidArr) {
                MuPDFPageView muPDFPageView = MuPDFPageView.this;
                return muPDFPageView.mCore.passClickEvent(muPDFPageView.mPageNumber, left, top);
            }

            public void onPostExecute(PassClickResult passClickResult) {
                if (passClickResult.changed) {
                    MuPDFPageView.this.changeReporter.run();
                }
                passClickResult.acceptVisitor(new PassClickResultVisitor() {
                    public void visitChoice(PassClickResultChoice passClickResultChoice) {
                        MuPDFPageView.this.invokeChoiceDialog(passClickResultChoice.options);
                    }

                    public void visitSignature(PassClickResultSignature passClickResultSignature) {
                        int i = C3553AnonymousClass21.$SwitchMap$com$artifex$mupdfdemo$SignatureState[passClickResultSignature.state.ordinal()];
                        if (i == 1) {
                            MuPDFPageView.this.warnNoSignatureSupport();
                        } else if (i == 2) {
                            MuPDFPageView.this.invokeSigningDialog();
                        } else if (i == 3) {
                            MuPDFPageView.this.invokeSignatureCheckingDialog();
                        }
                    }

                    public void visitText(PassClickResultText passClickResultText) {
                        MuPDFPageView.this.invokeTextDialog(passClickResultText.text);
                    }
                });
            }
        };
        this.mPassClick = r0;
        r0.execute((Params[]) new Void[0]);
        return MuPDFView.Hit.Widget;
    }

    public void releaseResources() {
        AsyncTask<Void, Void, PassClickResult> asyncTask = this.mPassClick;
        if (asyncTask != null) {
            asyncTask.cancel(true);
            this.mPassClick = null;
        }
        AsyncTask<Void, Void, RectF[]> asyncTask2 = this.mLoadWidgetAreas;
        if (asyncTask2 != null) {
            asyncTask2.cancel(true);
            this.mLoadWidgetAreas = null;
        }
        AsyncTask<Void, Void, Annotation[]> asyncTask3 = this.mLoadAnnotations;
        if (asyncTask3 != null) {
            asyncTask3.cancel(true);
            this.mLoadAnnotations = null;
        }
        AsyncTask<String, Void, Boolean> asyncTask4 = this.mSetWidgetText;
        if (asyncTask4 != null) {
            asyncTask4.cancel(true);
            this.mSetWidgetText = null;
        }
        AsyncTask<String, Void, Void> asyncTask5 = this.mSetWidgetChoice;
        if (asyncTask5 != null) {
            asyncTask5.cancel(true);
            this.mSetWidgetChoice = null;
        }
        AsyncTask<PointF[], Void, Void> asyncTask6 = this.mAddStrikeOut;
        if (asyncTask6 != null) {
            asyncTask6.cancel(true);
            this.mAddStrikeOut = null;
        }
        AsyncTask<Integer, Void, Void> asyncTask7 = this.mDeleteAnnotation;
        if (asyncTask7 != null) {
            asyncTask7.cancel(true);
            this.mDeleteAnnotation = null;
        }
        super.releaseResources();
    }

    public boolean saveDraw() {
        if (getDraw() == null) {
            return false;
        }
        AsyncTask<PointF[][], Void, Void> asyncTask = this.mAddInk;
        if (asyncTask != null) {
            asyncTask.cancel(true);
            this.mAddInk = null;
        }
        AnonymousClass16 r0 = new AsyncTask<PointF[][], Void, Void>() {
            public Void doInBackground(PointF[][]... pointFArr) {
                MuPDFPageView muPDFPageView = MuPDFPageView.this;
                muPDFPageView.mCore.addInkAnnotation(muPDFPageView.mPageNumber, pointFArr[0]);
                return null;
            }

            public void onPostExecute(Void voidR) {
                MuPDFPageView.this.loadAnnotations();
                MuPDFPageView.this.update();
            }
        };
        this.mAddInk = r0;
        r0.execute((Params[]) new PointF[][][]{getDraw()});
        cancelDraw();
        return true;
    }

    public void setChangeReporter(Runnable runnable) {
        this.changeReporter = runnable;
    }

    public void setPage(final int i, PointF pointF) {
        loadAnnotations();
        AnonymousClass20 r0 = new AsyncTask<Void, Void, RectF[]>() {
            public RectF[] doInBackground(Void... voidArr) {
                return MuPDFPageView.this.mCore.getWidgetAreas(i);
            }

            public void onPostExecute(RectF[] rectFArr) {
                MuPDFPageView.this.mWidgetAreas = rectFArr;
            }
        };
        this.mLoadWidgetAreas = r0;
        r0.execute((Params[]) new Void[0]);
        super.setPage(i, pointF);
    }

    public void setScale(float f) {
    }

    public void signWithKeyFile(final Uri uri) {
        this.mPasswordEntry.getWindow().setSoftInputMode(5);
        this.mPasswordEntry.setButton(-1, "Sign", new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
                MuPDFPageView muPDFPageView = MuPDFPageView.this;
                muPDFPageView.signWithKeyFileAndPassword(uri, muPDFPageView.mPasswordText.getText().toString());
            }
        });
        this.mPasswordEntry.show();
    }

    public void signWithKeyFileAndPassword(final Uri uri, final String str) {
        AnonymousClass8 r0 = new AsyncTask<Void, Void, Boolean>() {
            public Boolean doInBackground(Void... voidArr) {
                return Boolean.valueOf(MuPDFPageView.this.mCore.signFocusedSignature(Uri.decode(uri.getEncodedPath()), str));
            }

            public void onPostExecute(Boolean bool) {
                if (bool.booleanValue()) {
                    MuPDFPageView.this.changeReporter.run();
                    return;
                }
                MuPDFPageView.this.mPasswordText.setText("");
                MuPDFPageView.this.signWithKeyFile(uri);
            }
        };
        this.mSign = r0;
        r0.execute((Params[]) new Void[0]);
    }

    public void warnNoSignatureSupport() {
        AlertDialog create = this.mSignatureReportBuilder.create();
        create.setTitle("App built with no signature support");
        create.show();
    }
}
