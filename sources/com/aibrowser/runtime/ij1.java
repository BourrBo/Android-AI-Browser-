package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ij1 implements z72 {
    public final /* synthetic */ boolean k;
    public final /* synthetic */ gm2 l;
    public final /* synthetic */ String m;

    public /* synthetic */ ij1(boolean z, gm2 gm2Var, String str) {
        this.k = z;
        this.l = gm2Var;
        this.m = str;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        boolean z = this.k;
        gm2 gm2Var = this.l;
        String str = this.m;
        if (z) {
            ic5 ic5Var = (ic5) gm2Var.k;
            synchronized (ic5Var.c) {
            }
        }
        return nm6.a;
    }
}
