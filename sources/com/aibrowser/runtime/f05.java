package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class f05 extends v55 {
    public final String l;
    public final long m;
    public final oz4 n;

    public f05(String str, long j, oz4 oz4Var) {
        this.l = str;
        this.m = j;
        this.n = oz4Var;
    }

    @Override // com.aibrowser.runtime.v55
    public final wd0 W() {
        return this.n;
    }

    @Override // com.aibrowser.runtime.v55
    public final long a() {
        return this.m;
    }

    @Override // com.aibrowser.runtime.v55
    public final im3 b() {
        String str = this.l;
        if (str != null) {
            m35 m35Var = im3.d;
            try {
                return oq8.a(str);
            } catch (IllegalArgumentException unused) {
            }
        }
        return null;
    }
}
