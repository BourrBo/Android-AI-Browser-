package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class gv2 extends u0 {
    public final eu2 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gv2(nt2 nt2Var, eu2 eu2Var, String str) {
        super(nt2Var, str);
        eu2Var.getClass();
        this.f = eu2Var;
        this.a.add("primitive");
    }

    @Override // com.aibrowser.runtime.u0
    public final eu2 F(String str) {
        str.getClass();
        if (str == "primitive") {
            return this.f;
        }
        lw.n("This input can only handle primitives with 'primitive' tag");
        return null;
    }

    @Override // com.aibrowser.runtime.u0
    public final eu2 T() {
        return this.f;
    }

    @Override // com.aibrowser.runtime.kx0
    public final int l(nn5 nn5Var) {
        nn5Var.getClass();
        return 0;
    }
}
