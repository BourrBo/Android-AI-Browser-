package com.aibrowser.runtime;

import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class oj extends ThreadLocal {
    @Override // java.lang.ThreadLocal
    public final Object initialValue() {
        Choreographer choreographer = Choreographer.getInstance();
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper != null) {
            qj qjVar = new qj(choreographer, Handler.createAsync(looperMyLooper));
            return t60.L(qjVar, qjVar.v);
        }
        lw.r("no Looper on this thread");
        return null;
    }
}
