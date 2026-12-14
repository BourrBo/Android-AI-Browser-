package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class bz3 implements az3 {
    public final k2 c = k2.c;
    public final y74 d = new y74(y74.d);

    public final boolean a(s43 s43Var, s43 s43Var2) {
        s43Var.getClass();
        s43Var2.getClass();
        return qe0.n(vc8.a(false, null, this.c, 6), s43Var.r0(), s43Var2.r0());
    }

    public final boolean b(s43 s43Var, s43 s43Var2) {
        s43Var.getClass();
        s43Var2.getClass();
        xi6 xi6VarA = vc8.a(true, null, this.c, 6);
        hk6 hk6Var = xi6VarA.c;
        pn6 pn6VarR0 = s43Var.r0();
        pn6 pn6VarR1 = s43Var2.r0();
        if (pn6VarR0 == pn6VarR1) {
            return true;
        }
        o82 o82VarO = hk6Var.O();
        Boolean bool = o82VarO != null ? (Boolean) o82VarO.invoke(pn6VarR0, pn6VarR1) : null;
        return bool != null ? bool.booleanValue() : qe0.l.j(xi6VarA, hk6Var, pn6VarR0, pn6VarR1);
    }
}
