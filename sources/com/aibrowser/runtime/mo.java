package com.aibrowser.runtime;

import java.util.function.IntConsumer;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class mo implements Runnable {
    public final /* synthetic */ byte k;
    public final /* synthetic */ IntConsumer l;
    public final /* synthetic */ int m;

    public /* synthetic */ mo(IntConsumer intConsumer, int i, byte b) {
        this.k = b;
        this.l = intConsumer;
        this.m = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.k;
        int i = this.m;
        IntConsumer intConsumer = this.l;
        switch (b) {
            case 0:
                intConsumer.accept(i);
                break;
            default:
                intConsumer.accept(i);
                break;
        }
    }
}
