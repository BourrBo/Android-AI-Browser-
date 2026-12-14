package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class oa2 implements Comparable {
    public final short k;
    public final rx6 l;
    public final boolean m;

    /* JADX WARN: Multi-variable type inference failed */
    public oa2(int i, rx6 rx6Var, boolean z) {
        this.k = i;
        this.l = rx6Var;
        this.m = z;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.k - ((oa2) obj).k;
    }
}
