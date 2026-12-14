package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class gx4 extends ix4 {
    public final jv4 d;
    public final gx4 e;
    public final aq0 f;
    public final iv4 g;
    public final boolean h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gx4(jv4 jv4Var, ev3 ev3Var, ri1 ri1Var, qw5 qw5Var, gx4 gx4Var) {
        super(ev3Var, ri1Var, qw5Var);
        jv4Var.getClass();
        ev3Var.getClass();
        this.d = jv4Var;
        this.e = gx4Var;
        this.f = or8.a(ev3Var, jv4Var.o);
        iv4 iv4Var = (iv4) d02.f.d(jv4Var.n);
        this.g = iv4Var == null ? iv4.CLASS : iv4Var;
        this.h = d02.g.d(jv4Var.n).booleanValue();
        d02.h.getClass();
    }

    @Override // com.aibrowser.runtime.ix4
    public final c62 a() {
        return this.f.a();
    }
}
