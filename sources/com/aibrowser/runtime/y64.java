package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class y64 implements ux4 {
    public pc2 a;
    public volatile ux4 b;

    public static y64 a() {
        pc2 pc2Var = pc2.s;
        x64 x64Var = x64.a;
        y64 y64Var = new y64();
        y64Var.a = pc2Var;
        y64Var.b = x64Var;
        return y64Var;
    }

    @Override // com.aibrowser.runtime.ux4
    public final Object get() {
        return this.b.get();
    }
}
