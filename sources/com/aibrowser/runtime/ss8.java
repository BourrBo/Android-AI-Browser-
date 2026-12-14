package com.aibrowser.runtime;

import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class ss8 implements Executor {
    public final fj7 k;

    public ss8() {
        fj7 fj7Var = new fj7(Looper.getMainLooper());
        Looper.getMainLooper();
        this.k = fj7Var;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.k.post(runnable);
    }
}
