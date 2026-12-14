package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class bq1 implements yj2 {
    public final boolean k;

    public bq1(boolean z) {
        this.k = z;
    }

    @Override // com.aibrowser.runtime.yj2
    public final boolean b() {
        return this.k;
    }

    @Override // com.aibrowser.runtime.yj2
    public final sz3 d() {
        return null;
    }

    public final String toString() {
        return l8.j(new StringBuilder("Empty{"), this.k ? "Active" : "New", '}');
    }
}
