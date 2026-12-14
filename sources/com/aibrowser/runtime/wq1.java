package com.aibrowser.runtime;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class wq1 implements AutoCloseable {
    public static final wq1 k = new wq1();
    public static final AtomicInteger l = new AtomicInteger(0);

    @Override // java.lang.AutoCloseable
    public final void close() {
        l.set(0);
    }
}
