package com.aibrowser.runtime;

import android.content.Context;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class gu4 implements Runnable {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Context l;

    public /* synthetic */ gu4(Context context, byte b) {
        this.k = b;
        this.l = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.k;
        byte b2 = 1;
        Context context = this.l;
        switch (b) {
            case 0:
                new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new gu4(context, b2));
                break;
            default:
                b91.V(context, new hw((byte) 1), b91.h, false);
                break;
        }
    }
}
