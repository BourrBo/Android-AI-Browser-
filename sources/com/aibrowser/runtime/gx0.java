package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class gx0 extends ex0 {
    public final boolean c;

    public gx0(ho2 ho2Var, boolean z) {
        super(ho2Var);
        this.c = z;
    }

    @Override // com.aibrowser.runtime.ex0
    public final void g(String str) {
        str.getClass();
        if (this.c) {
            super.g(str);
        } else {
            ((ho2) this.b).j(str);
        }
    }
}
