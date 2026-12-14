package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class rp6 extends sm3 {
    public final byte c;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public rp6(int i) {
        StringBuilder sbP = ps4.p("must have at least ", i, " value parameter");
        sbP.append(i > 1 ? "s" : "");
        super(sbP.toString(), (byte) 1);
        this.c = i;
    }

    @Override // com.aibrowser.runtime.jo0
    public final boolean a(es2 es2Var) {
        return es2Var.K().size() >= this.c;
    }
}
