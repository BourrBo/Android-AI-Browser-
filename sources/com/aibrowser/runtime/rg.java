package com.aibrowser.runtime;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class rg implements Executor {
    public final /* synthetic */ byte k;
    public final Object l;

    public rg(byte b) {
        this.k = b;
        switch (b) {
            case 1:
                this.l = new Handler(Looper.getMainLooper());
                break;
            case 2:
                this.l = new Handler(Looper.getMainLooper());
                break;
            default:
                this.l = new Handler(Looper.getMainLooper());
                break;
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        byte b = this.k;
        Object obj = this.l;
        switch (b) {
            case 0:
                ((Handler) obj).post(runnable);
                return;
            case 1:
                ((Handler) obj).post(runnable);
                return;
            case 2:
                ((Handler) obj).post(runnable);
                return;
            case 3:
                Handler handler = (Handler) obj;
                runnable.getClass();
                if (handler.post(runnable)) {
                    return;
                }
                throw new RejectedExecutionException(handler + " is shutting down");
            case 4:
                ((Handler) obj).post(runnable);
                return;
            default:
                ((Executor) obj).execute(new kb5(runnable, (byte) 0));
                return;
        }
    }

    public /* synthetic */ rg(Object obj, byte b) {
        this.k = b;
        this.l = obj;
    }
}
