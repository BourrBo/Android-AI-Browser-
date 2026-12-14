package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class x01 extends l1 implements n05 {
    public final /* synthetic */ byte l = 1;
    public final cv3 m;
    public final Object n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x01(ak0 ak0Var, s43 s43Var, cv3 cv3Var) {
        super(s43Var);
        ak0Var.getClass();
        s43Var.getClass();
        this.n = ak0Var;
        this.m = cv3Var;
    }

    public final cv3 r0() {
        switch (this.l) {
            case 0:
                break;
        }
        return this.m;
    }

    public final String toString() {
        byte b = this.l;
        Object obj = this.n;
        switch (b) {
            case 0:
                return getType() + ": Ctx { " + ((uq3) obj) + " }";
            default:
                return "Cxt { " + ((ak0) obj) + " }";
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x01(uq3 uq3Var, s43 s43Var, cv3 cv3Var) {
        super(s43Var);
        s43Var.getClass();
        this.n = uq3Var;
        this.m = cv3Var;
    }
}
