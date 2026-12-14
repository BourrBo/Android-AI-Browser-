package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class o42 implements Comparable {
    public double k;
    public final uy1 l;

    public o42(uy1 uy1Var) {
        this.l = uy1Var;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Double.compare(((o42) obj).k, this.k);
    }
}
