package com.aibrowser.runtime;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class nd0 extends j92 implements p82 {
    public static final nd0 r = new nd0(3, rd0.class, "registerSelectForReceive", "registerSelectForReceive(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);

    @Override // com.aibrowser.runtime.p82
    public final Object f(Object obj, Object obj2, Object obj3) {
        sn0 sn0Var;
        rd0 rd0Var = (rd0) obj;
        fk5 fk5Var = (fk5) obj2;
        AtomicLongFieldUpdater atomicLongFieldUpdater = rd0.l;
        rd0Var.getClass();
        sn0 sn0Var2 = (sn0) mx.a.getObjectVolatile(rd0Var, rd0.y);
        while (!rd0Var.y()) {
            long andIncrement = rd0.m.getAndIncrement(rd0Var);
            long j = td0.b;
            long j2 = andIncrement / j;
            int i = (int) (andIncrement % j);
            if (sn0Var2.n != j2) {
                sn0 sn0VarN = rd0Var.n(j2, sn0Var2);
                if (sn0VarN == null) {
                    continue;
                } else {
                    sn0Var = sn0VarN;
                }
            } else {
                sn0Var = sn0Var2;
            }
            Object objK = rd0Var.K(sn0Var, i, andIncrement, fk5Var);
            sn0 sn0Var3 = sn0Var;
            if (objK == td0.m) {
                ut6 ut6Var = fk5Var instanceof ut6 ? (ut6) fk5Var : null;
                if (ut6Var != null) {
                    ut6Var.a(sn0Var3, i);
                }
            } else if (objK == td0.o) {
                if (andIncrement < rd0Var.u()) {
                    sn0Var3.a();
                }
                sn0Var2 = sn0Var3;
            } else {
                if (objK == td0.n) {
                    lw.r("unexpected");
                    return null;
                }
                sn0Var3.a();
                ((ek5) fk5Var).o = objK;
            }
            return nm6.a;
        }
        ((ek5) fk5Var).o = td0.l;
        return nm6.a;
    }
}
