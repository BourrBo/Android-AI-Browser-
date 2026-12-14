package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class bx5 extends rn2 {
    public int k;
    public final /* synthetic */ ax5 l;

    public bx5(ax5 ax5Var) {
        this.l = ax5Var;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.k < this.l.e();
    }

    @Override // com.aibrowser.runtime.rn2
    public final int nextInt() {
        int i = this.k;
        this.k = i + 1;
        return this.l.c(i);
    }
}
