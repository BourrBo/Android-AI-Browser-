package com.aibrowser.runtime;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class md0 implements ut6 {
    public Object k = td0.p;
    public jl0 l;
    public final /* synthetic */ rd0 m;

    public md0(rd0 rd0Var) {
        this.m = rd0Var;
    }

    @Override // com.aibrowser.runtime.ut6
    public final void a(yj5 yj5Var, int i) {
        jl0 jl0Var = this.l;
        if (jl0Var != null) {
            jl0Var.a(yj5Var, i);
        }
    }

    public final Object b(h11 h11Var) {
        sn0 sn0VarN;
        Object obj = this.k;
        boolean z = true;
        if (obj == td0.p || obj == td0.l) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = rd0.q;
            rd0 rd0Var = this.m;
            sn0 sn0Var = (sn0) atomicReferenceFieldUpdater.get(rd0Var);
            while (!rd0Var.y()) {
                long andIncrement = rd0.m.getAndIncrement(rd0Var);
                long j = td0.b;
                long j2 = andIncrement / j;
                int i = (int) (andIncrement % j);
                if (sn0Var.n != j2) {
                    sn0VarN = rd0Var.n(j2, sn0Var);
                    if (sn0VarN == null) {
                        continue;
                    }
                } else {
                    sn0VarN = sn0Var;
                }
                Object objK = rd0Var.K(sn0VarN, i, andIncrement, null);
                nv5 nv5Var = td0.m;
                if (objK == nv5Var) {
                    lw.r("unreachable");
                    return null;
                }
                nv5 nv5Var2 = td0.o;
                if (objK == nv5Var2) {
                    if (andIncrement < rd0Var.u()) {
                        sn0VarN.a();
                    }
                    sn0Var = sn0VarN;
                } else {
                    if (objK == td0.n) {
                        rd0 rd0Var2 = this.m;
                        jl0 jl0VarF0 = pj6.f0(vp2.n(h11Var));
                        try {
                            this.l = jl0VarF0;
                            Object objK2 = rd0Var2.K(sn0VarN, i, andIncrement, this);
                            if (objK2 != nv5Var) {
                                if (objK2 == nv5Var2) {
                                    if (andIncrement < rd0Var2.u()) {
                                        sn0VarN.a();
                                    }
                                    sn0 sn0Var2 = (sn0) rd0.q.get(rd0Var2);
                                    while (true) {
                                        if (rd0Var2.y()) {
                                            jl0 jl0Var = this.l;
                                            jl0Var.getClass();
                                            this.l = null;
                                            this.k = td0.l;
                                            Throwable thQ = rd0Var.q();
                                            if (thQ != null) {
                                                jl0Var.resumeWith(new a65(thQ));
                                                break;
                                            }
                                            jl0Var.resumeWith(Boolean.FALSE);
                                            break;
                                        }
                                        long andIncrement2 = rd0.m.getAndIncrement(rd0Var2);
                                        long j3 = td0.b;
                                        long j4 = andIncrement2 / j3;
                                        int i2 = (int) (andIncrement2 % j3);
                                        if (sn0Var2.n != j4) {
                                            sn0 sn0VarN2 = rd0Var2.n(j4, sn0Var2);
                                            if (sn0VarN2 != null) {
                                                sn0Var2 = sn0VarN2;
                                            }
                                        }
                                        Object objK3 = rd0Var2.K(sn0Var2, i2, andIncrement2, this);
                                        if (objK3 == td0.m) {
                                            a(sn0Var2, i2);
                                            break;
                                        }
                                        if (objK3 == td0.o) {
                                            if (andIncrement2 < rd0Var2.u()) {
                                                sn0Var2.a();
                                            }
                                        } else {
                                            if (objK3 == td0.n) {
                                                throw new IllegalStateException("unexpected");
                                            }
                                            sn0Var2.a();
                                            this.k = objK3;
                                            this.l = null;
                                        }
                                    }
                                } else {
                                    sn0VarN.a();
                                    this.k = objK2;
                                    this.l = null;
                                }
                                jl0VarF0.g(Boolean.TRUE, null);
                                break;
                            }
                            a(sn0VarN, i);
                            return jl0VarF0.p();
                        } catch (Throwable th) {
                            jl0VarF0.A();
                            throw th;
                        }
                    }
                    sn0VarN.a();
                    this.k = objK;
                }
            }
            this.k = td0.l;
            Throwable thQ2 = rd0Var.q();
            if (thQ2 != null) {
                int i3 = tx5.a;
                throw thQ2;
            }
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public final Object c() {
        Object obj = this.k;
        nv5 nv5Var = td0.p;
        if (obj == nv5Var) {
            lw.r("`hasNext()` has not been invoked");
            return null;
        }
        this.k = nv5Var;
        if (obj != td0.l) {
            return obj;
        }
        Throwable thR = this.m.r();
        int i = tx5.a;
        throw thR;
    }
}
