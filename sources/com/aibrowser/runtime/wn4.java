package com.aibrowser.runtime;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class wn4 extends CancellationException {
    public final /* synthetic */ byte k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wn4(String str, byte b) {
        super(str);
        this.k = b;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        switch (this.k) {
            case 0:
                setStackTrace(pj6.F);
                break;
            default:
                setStackTrace(y75.I);
                break;
        }
        return this;
    }
}
