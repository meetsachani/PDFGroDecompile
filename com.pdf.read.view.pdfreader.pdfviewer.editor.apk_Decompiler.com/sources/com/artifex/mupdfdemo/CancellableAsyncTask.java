package com.artifex.mupdfdemo;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

public class CancellableAsyncTask<Params, Result> {
    private final AsyncTask<Params, Void, Result> asyncTask;
    private final CancellableTaskDefinition<Params, Result> ourTask;

    public CancellableAsyncTask(final CancellableTaskDefinition<Params, Result> cancellableTaskDefinition) {
        if (cancellableTaskDefinition != null) {
            this.ourTask = cancellableTaskDefinition;
            this.asyncTask = new AsyncTask<Params, Void, Result>() {
                public Result doInBackground(Params... paramsArr) {
                    return cancellableTaskDefinition.doInBackground(paramsArr);
                }

                public void onPostExecute(Result result) {
                    CancellableAsyncTask.this.onPostExecute(result);
                    cancellableTaskDefinition.doCleanup();
                }

                public void onPreExecute() {
                    CancellableAsyncTask.this.onPreExecute();
                }
            };
            return;
        }
        throw new IllegalArgumentException();
    }

    public void cancelAndWait() {
        this.asyncTask.cancel(true);
        this.ourTask.doCancel();
        try {
            this.asyncTask.get();
        } catch (InterruptedException | CancellationException | ExecutionException e) {
            e.printStackTrace();
        }
        this.ourTask.doCleanup();
    }

    public void execute(Params... paramsArr) {
        this.asyncTask.execute(paramsArr);
    }

    public void onPostExecute(Result result) {
    }

    public void onPreExecute() {
    }
}
