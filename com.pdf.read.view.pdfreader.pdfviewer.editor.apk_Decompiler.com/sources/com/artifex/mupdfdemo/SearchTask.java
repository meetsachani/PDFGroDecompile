package com.artifex.mupdfdemo;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.RectF;
import android.os.Handler;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import oOOO0O0O.oO000O0O.C7207OooOOoo;

public abstract class SearchTask {
    private static final int SEARCH_PROGRESS_DELAY = 200;
    private final AlertDialog.Builder mAlertBuilder;
    /* access modifiers changed from: private */
    public final Context mContext;
    /* access modifiers changed from: private */
    public final MuPDFCore mCore;
    /* access modifiers changed from: private */
    public final Handler mHandler = new Handler();
    private AsyncTask<Void, Integer, SearchTaskResult> mSearchTask;

    public SearchTask(Context context, MuPDFCore muPDFCore) {
        this.mContext = context;
        this.mCore = muPDFCore;
        this.mAlertBuilder = new AlertDialog.Builder(context);
    }

    public void go(String str, int i, int i2, int i3, Runnable runnable, Runnable runnable2) {
        if (this.mCore != null) {
            stop();
            if (i3 != -1) {
                i2 = i3 + i;
            }
            final int i4 = i2;
            final ProgressDialogX progressDialogX = new ProgressDialogX(this.mContext);
            progressDialogX.setProgressStyle(1);
            progressDialogX.setTitle(this.mContext.getString(R.string.searching_));
            progressDialogX.setOnCancelListener(new DialogInterface.OnCancelListener() {
                public void onCancel(DialogInterface dialogInterface) {
                    SearchTask.this.stop();
                }
            });
            progressDialogX.setMax(this.mCore.countPages());
            final String str2 = str;
            final int i5 = i;
            final Runnable runnable3 = runnable;
            final Runnable runnable4 = runnable2;
            AnonymousClass2 r0 = new AsyncTask<Void, Integer, SearchTaskResult>() {
                public void onCancelled() {
                    progressDialogX.cancel();
                }

                public void onPreExecute() {
                    super.onPreExecute();
                    SearchTask.this.mHandler.postDelayed(new Runnable() {
                        public void run() {
                            if (!progressDialogX.isCancelled()) {
                                progressDialogX.show();
                                AnonymousClass2 r0 = AnonymousClass2.this;
                                progressDialogX.setProgress(i4);
                            }
                        }
                    }, 200);
                }

                public SearchTaskResult doInBackground(Void... voidArr) {
                    int i = i4;
                    while (i >= 0 && i < SearchTask.this.mCore.countPages() && !isCancelled()) {
                        publishProgress(Integer.valueOf(i));
                        RectF[] searchPage = SearchTask.this.mCore.searchPage(i, str2);
                        if (searchPage != null && searchPage.length > 0) {
                            return new SearchTaskResult(str2, i, searchPage);
                        }
                        i += i5;
                    }
                    return null;
                }

                public void onPostExecute(SearchTaskResult searchTaskResult) {
                    progressDialogX.cancel();
                    if (searchTaskResult != null) {
                        SearchTask.this.onTextFound(searchTaskResult);
                    } else {
                        new C7207OooOOoo(SearchTask.this.mContext, new HISPj7KHQ7(runnable3, 0), new HISPj7KHQ7(runnable4, 1)).show();
                    }
                }

                public void onProgressUpdate(Integer... numArr) {
                    progressDialogX.setProgress(numArr[0].intValue());
                }
            };
            this.mSearchTask = r0;
            r0.execute((Params[]) new Void[0]);
        }
    }

    public abstract void onTextFound(SearchTaskResult searchTaskResult);

    public void stop() {
        AsyncTask<Void, Integer, SearchTaskResult> asyncTask = this.mSearchTask;
        if (asyncTask != null) {
            asyncTask.cancel(true);
            this.mSearchTask = null;
        }
    }
}
