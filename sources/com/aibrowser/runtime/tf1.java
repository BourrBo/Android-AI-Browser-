package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class tf1 {
    public static final /* synthetic */ int a = 0;

    static {
        cv3.e("value");
    }

    public static final boolean a(up6 up6Var) {
        Boolean boolC = qe8.c(qp2.V(up6Var), pm8.o, sf1.r);
        boolC.getClass();
        return boolC.booleanValue();
    }

    public static ck0 b(ck0 ck0Var, k82 k82Var) {
        ck0Var.getClass();
        return (ck0) qe8.a(qp2.V(ck0Var), new qe0((byte) 21), new s41(new m15(), k82Var));
    }

    public static final c62 c(f91 f91Var) {
        d62 d62VarF = rf1.f(f91Var);
        d62VarF.getClass();
        if (!d62VarF.d()) {
            d62VarF = null;
        }
        if (d62VarF != null) {
            return d62VarF.i();
        }
        return null;
    }

    public static final uq3 d(jn jnVar) {
        jnVar.getClass();
        pq0 pq0VarA = jnVar.getType().o0().A();
        if (pq0VarA instanceof uq3) {
            return (uq3) pq0VarA;
        }
        return null;
    }

    public static final y23 e(f91 f91Var) {
        f91Var.getClass();
        xq3 xq3VarC = rf1.c(f91Var);
        xq3VarC.getClass();
        return xq3VarC.f();
    }

    public static final aq0 f(pq0 pq0Var) {
        f91 f91VarQ;
        aq0 aq0VarF;
        if (pq0Var == null || (f91VarQ = pq0Var.q()) == null) {
            return null;
        }
        if (f91VarQ instanceof ie4) {
            c62 c62Var = ((je4) ((ie4) f91VarQ)).o;
            cv3 name = pq0Var.getName();
            name.getClass();
            return new aq0(c62Var, name);
        }
        if (!(f91VarQ instanceof qq0) || (aq0VarF = f((pq0) f91VarQ)) == null) {
            return null;
        }
        cv3 name2 = pq0Var.getName();
        name2.getClass();
        return aq0VarF.d(name2);
    }

    public static final c62 g(f91 f91Var) {
        f91Var.getClass();
        c62 c62VarG = rf1.g(f91Var);
        return c62VarG != null ? c62VarG : rf1.f(f91Var.q()).a(f91Var.getName()).i();
    }

    public static final void h(xq3 xq3Var) {
        xq3Var.getClass();
        if (xq3Var.W(hn7.a) == null) {
            return;
        }
        zu3.c();
    }

    public static final ck0 i(ck0 ck0Var) {
        ck0Var.getClass();
        return ck0Var instanceof qu4 ? ((qu4) ck0Var).r : ck0Var;
    }
}
