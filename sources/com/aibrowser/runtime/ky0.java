package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class ky0 extends rd0 {
    public final kd0 C;

    public ky0(int i, kd0 kd0Var) {
        super(i);
        this.C = kd0Var;
        if (kd0Var == kd0.k) {
            zu3.h("This implementation does not support suspension for senders, use ", f35.a.b(rd0.class).C(), " instead");
            throw null;
        }
        if (i >= 1) {
            return;
        }
        lw.e(ps4.i("Buffered channel capacity must be at least 1, but ", i, " was specified"));
        throw null;
    }

    @Override // com.aibrowser.runtime.rd0
    public final boolean A() {
        return this.C == kd0.l;
    }

    public final Object O(Object obj, boolean z) throws ni1 {
        kd0 kd0Var = this.C;
        kd0 kd0Var2 = kd0.m;
        nm6 nm6Var = nm6.a;
        if (kd0Var == kd0Var2) {
            Object objL = super.l(obj);
            return (!(objL instanceof qn0) || (objL instanceof pn0)) ? objL : nm6Var;
        }
        Object obj2 = td0.d;
        sn0 sn0Var = (sn0) rd0.p.get(this);
        while (true) {
            long andIncrement = rd0.l.getAndIncrement(this);
            long j = 1152921504606846975L & andIncrement;
            boolean zX = x(andIncrement, false);
            int i = td0.b;
            long j2 = i;
            long j3 = j / j2;
            int i2 = (int) (j % j2);
            if (sn0Var.n != j3) {
                sn0 sn0VarO = o(j3, sn0Var);
                if (sn0VarO != null) {
                    sn0Var = sn0VarO;
                } else if (zX) {
                    return new pn0(t());
                }
            }
            int iL = L(sn0Var, i2, obj, j, obj2, zX);
            if (iL == 0) {
                sn0Var.a();
                return nm6Var;
            }
            if (iL != 1) {
                if (iL != 2) {
                    if (iL == 3) {
                        lw.r("unexpected");
                        return null;
                    }
                    if (iL == 4) {
                        if (j < s()) {
                            sn0Var.a();
                        }
                        return new pn0(t());
                    }
                    if (iL == 5) {
                        sn0Var.a();
                    }
                } else {
                    if (zX) {
                        sn0Var.i();
                        return new pn0(t());
                    }
                    ut6 ut6Var = obj2 instanceof ut6 ? (ut6) obj2 : null;
                    if (ut6Var != null) {
                        ut6Var.a(sn0Var, i2 + i);
                    }
                    k((sn0Var.n * j2) + ((long) i2));
                }
            }
            return nm6Var;
        }
    }

    @Override // com.aibrowser.runtime.rd0, com.aibrowser.runtime.dn5
    public final Object i(g11 g11Var, Object obj) throws Throwable {
        if (O(obj, true) instanceof pn0) {
            throw t();
        }
        return nm6.a;
    }

    @Override // com.aibrowser.runtime.rd0, com.aibrowser.runtime.dn5
    public final Object l(Object obj) {
        return O(obj, false);
    }
}
