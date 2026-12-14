package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class nf6 {
    public final long a;
    public final long b;
    public final boolean c;

    public nf6(long j, long j2, boolean z) {
        this.a = j;
        this.b = j2;
        this.c = z;
    }

    public final nf6 a(nf6 nf6Var) {
        return new nf6(c34.f(this.a, nf6Var.a), Math.max(this.b, nf6Var.b), this.c || nf6Var.c);
    }
}
