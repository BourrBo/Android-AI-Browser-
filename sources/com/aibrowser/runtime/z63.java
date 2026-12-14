package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class z63 extends kq3 implements ii4 {
    public float y;
    public boolean z;

    @Override // com.aibrowser.runtime.ii4
    public final Object O0(Object obj) {
        ja5 ja5Var = obj instanceof ja5 ? (ja5) obj : null;
        if (ja5Var == null) {
            ja5Var = new ja5();
        }
        ja5Var.a = this.y;
        ja5Var.b = this.z;
        return ja5Var;
    }
}
