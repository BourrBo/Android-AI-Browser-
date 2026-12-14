package com.aibrowser.runtime;

import android.os.Looper;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class e65 {
    public final HashSet a = new HashSet();

    public final void a() {
        if (v78.a == null) {
            v78.a = Looper.getMainLooper().getThread();
        }
        if (Thread.currentThread() != v78.a) {
            lw.r("Must be called on the Main thread.");
            return;
        }
        Iterator it = this.a.iterator();
        if (it.hasNext()) {
            it.next().getClass();
            zu3.c();
        }
    }
}
