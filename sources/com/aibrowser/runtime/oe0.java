package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class oe0 extends je4 implements ie4 {
    public final je0 q;
    public final fv3 r;
    public final o s;
    public ew4 t;
    public sg1 u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oe0(c62 c62Var, ci3 ci3Var, xq3 xq3Var, ew4 ew4Var, je0 je0Var) {
        super(xq3Var, c62Var);
        c62Var.getClass();
        xq3Var.getClass();
        this.q = je0Var;
        mw4 mw4Var = ew4Var.n;
        mw4Var.getClass();
        kw4 kw4Var = ew4Var.o;
        kw4Var.getClass();
        fv3 fv3Var = new fv3(mw4Var, kw4Var);
        this.r = fv3Var;
        this.s = new o(ew4Var, fv3Var, je0Var, new dj6(this, (byte) 12));
        this.t = ew4Var;
    }

    @Override // com.aibrowser.runtime.ie4
    public final um3 J() {
        sg1 sg1Var = this.u;
        if (sg1Var != null) {
            return sg1Var;
        }
        qp2.m0("_memberScope");
        throw null;
    }

    @Override // com.aibrowser.runtime.je4, com.aibrowser.runtime.g91
    public final String toString() {
        StringBuilder sb = new StringBuilder("builtins package fragment for ");
        sb.append(this.o);
        sb.append(" from ");
        int i = tf1.a;
        xq3 xq3VarC = rf1.c(this);
        xq3VarC.getClass();
        sb.append(xq3VarC);
        return sb.toString();
    }

    public final void u0(wf1 wf1Var) {
        wf1Var.getClass();
        ew4 ew4Var = this.t;
        if (ew4Var == null) {
            lw.r("Repeated call to DeserializedPackageFragmentImpl::initialize");
            return;
        }
        this.t = null;
        dw4 dw4Var = ew4Var.p;
        dw4Var.getClass();
        this.u = new sg1(this, dw4Var, this.r, this.q, null, wf1Var, "scope of " + this, new d2(this, (byte) 18));
    }
}
