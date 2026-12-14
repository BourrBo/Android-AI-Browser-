package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class mu2 extends un5 {
    public final String k;

    public mu2(String str) {
        super(str);
        this.k = str;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return this.k;
    }
}
