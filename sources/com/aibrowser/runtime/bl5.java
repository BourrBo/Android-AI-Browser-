package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class bl5 {
    public final long a;
    public final bm5 b;
    public final long c;
    public oz5 d = oz5.o;
    public qs3 e;
    public final t70 f;
    public final lq3 g;

    public bl5(long j, bm5 bm5Var, long j2) {
        this.a = j;
        this.b = bm5Var;
        this.c = j2;
        t70 t70Var = new t70();
        this.f = t70Var;
        lq3 lq3VarL = he.l(new vl5(bm5Var, j, new al5(this, (byte) 3)), t70Var);
        yo4.a.getClass();
        this.g = hw2.v(lq3VarL);
    }

    public final lq3 a() {
        return this.g;
    }

    public final void b() {
        al5 al5Var = new al5(this, (byte) 0);
        al5 al5Var2 = new al5(this, (byte) 1);
        al5 al5Var3 = new al5(this, (byte) 2);
        t70 t70Var = this.f;
        long j = this.a;
        qs3 qs3Var = new qs3(j, al5Var, al5Var2, al5Var3, t70Var);
        cm5 cm5Var = (cm5) this.b;
        lt3 lt3Var = cm5Var.c;
        if (j == 0) {
            ul2.a("The selectable contains an invalid id: " + j);
        }
        if (lt3Var.b(j)) {
            ul2.a("Another selectable with the id: " + j + " has already subscribed.");
        }
        lt3Var.i(j, qs3Var);
        cm5Var.b.add(qs3Var);
        cm5Var.a = false;
        this.e = qs3Var;
    }

    public final void c() {
        qs3 qs3Var = this.e;
        if (qs3Var != null) {
            cm5 cm5Var = (cm5) this.b;
            lt3 lt3Var = cm5Var.c;
            long j = qs3Var.a;
            if (lt3Var.b(j)) {
                cm5Var.b.remove(qs3Var);
                lt3Var.g(j);
                xk5 xk5Var = cm5Var.j;
                if (xk5Var != null) {
                    xk5Var.A(Long.valueOf(j));
                }
            }
            this.e = null;
        }
    }

    public final void d(pb6 pb6Var) {
        xk5 xk5Var;
        pb6 pb6Var2 = (pb6) this.d.m;
        if (pb6Var2 != null && !qp2.o(pb6Var2.a.a, pb6Var.a.a) && (xk5Var = ((cm5) this.b).i) != null) {
            xk5Var.A(Long.valueOf(this.a));
        }
        this.d = oz5.c(this.d, null, pb6Var, null, 5);
    }
}
