package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class cm5 implements bm5 {
    public static final gm2 l = new gm2(new tc5((byte) 6), new uc5((byte) 24));
    public boolean a;
    public final ArrayList b = new ArrayList();
    public final lt3 c;
    public final AtomicLong d;
    public xk5 e;
    public eh f;
    public pl5 g;
    public uk5 h;
    public xk5 i;
    public xk5 j;
    public final hi4 k;

    public cm5(long j) {
        lt3 lt3Var = pi3.a;
        this.c = new lt3();
        this.d = new AtomicLong(j);
        lt3 lt3Var2 = pi3.a;
        lt3Var2.getClass();
        this.k = ip2.A(lt3Var2);
    }

    public final lt3 a() {
        return (lt3) this.k.getValue();
    }

    public final long b() {
        AtomicLong atomicLong = this.d;
        long andIncrement = atomicLong.getAndIncrement();
        while (andIncrement == 0) {
            andIncrement = atomicLong.getAndIncrement();
        }
        return andIncrement;
    }

    public final boolean c(o53 o53Var, long j, long j2, rk5 rk5Var, boolean z) {
        pl5 pl5Var = this.g;
        if (pl5Var == null) {
            return true;
        }
        rl5 rl5Var = pl5Var.k;
        long jA = rl5Var.a(o53Var, j);
        long jA2 = rl5Var.a(o53Var, j2);
        rl5Var.o(z);
        return rl5Var.t(jA, jA2, false, rk5Var);
    }

    public final void d() {
        uk5 uk5Var = this.h;
        if (uk5Var != null) {
            uk5Var.a();
        }
    }

    public final void e(o53 o53Var, long j, rk5 rk5Var, boolean z) {
        eh ehVar = this.f;
        if (ehVar != null) {
            ehVar.F(Boolean.valueOf(z), o53Var, new c34(j), rk5Var);
        }
    }

    public final ArrayList f(o53 o53Var) {
        boolean z = this.a;
        ArrayList arrayList = this.b;
        if (!z) {
            ms0.r0(arrayList, new cu0(new aq4(o53Var, (byte) 10), (byte) 1));
            this.a = true;
        }
        return arrayList;
    }
}
