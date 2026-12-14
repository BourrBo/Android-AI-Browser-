package com.aibrowser.runtime;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ff8 {
    public static Handler a(Looper looper) {
        return Handler.createAsync(looper);
    }
}
