package com.aibrowser.runtime;

import android.os.Handler;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class ob1 extends ao2 {
    public final Object c = new Object();
    public final ExecutorService d = Executors.newFixedThreadPool(4, new nb1());
    public volatile Handler e;
}
