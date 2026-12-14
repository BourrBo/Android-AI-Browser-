package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class zk5 implements l34, x82 {
    public final /* synthetic */ z72 k;

    public zk5(z72 z72Var) {
        this.k = z72Var;
    }

    @Override // com.aibrowser.runtime.l34
    public final /* synthetic */ long a() {
        return ((c34) this.k.a()).a;
    }

    @Override // com.aibrowser.runtime.x82
    public final w82 b() {
        return this.k;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof l34) || !(obj instanceof x82)) {
            return false;
        }
        return qp2.o(this.k, ((x82) obj).b());
    }

    public final int hashCode() {
        return this.k.hashCode();
    }
}
