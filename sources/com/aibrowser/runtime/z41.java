package com.aibrowser.runtime;

import com.aibrowser.core.database.AiBrowserDatabase;
import java.time.Clock;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class z41 implements u6, ck1, m5, zn5, ga2 {
    public final cw a;
    public final z41 b = this;
    public final sx4 c = ps4.d(this, 1);
    public final sx4 d = ps4.d(this, 2);
    public final sx4 e = ps4.d(this, 0);
    public final sx4 f = ps4.d(this, 3);
    public final sx4 g = ps4.d(this, 5);
    public final sx4 h = ps4.d(this, 4);
    public final sx4 i = ps4.d(this, 8);
    public final sx4 j = ps4.d(this, 7);
    public final sx4 k = ps4.d(this, 6);
    public final sx4 l = ps4.d(this, 10);
    public final sx4 m = ps4.d(this, 11);
    public final sx4 n = ps4.d(this, 12);
    public final sx4 o = ps4.d(this, 13);
    public final sx4 p = ps4.d(this, 9);
    public final sx4 q = ps4.d(this, 15);
    public final sx4 r = ps4.d(this, 16);
    public final sx4 s = ps4.d(this, 14);
    public final sx4 t = ps4.d(this, 17);
    public final sx4 u = ps4.d(this, 18);
    public final sx4 v = ps4.d(this, 21);
    public final sx4 w = ps4.d(this, 22);
    public final sx4 x = ps4.d(this, 20);
    public final sx4 y = ps4.d(this, 23);
    public final sx4 z = ps4.d(this, 19);
    public final sx4 A = ps4.d(this, 24);
    public final sx4 B = ps4.d(this, 25);
    public final sx4 C = ps4.d(this, 26);
    public final sx4 D = ps4.d(this, 27);
    public final sx4 E = ps4.d(this, 28);
    public final sx4 F = ps4.d(this, 29);
    public final sx4 G = ps4.d(this, 30);
    public final sx4 H = ps4.d(this, 31);
    public final sx4 I = ps4.d(this, 32);
    public final sx4 J = ps4.d(this, 33);

    public z41(cw cwVar) {
        this.a = cwVar;
    }

    public final eh0 a() {
        return new eh0((wj2) this.A.get(), new oz5((hs1) this.e.get(), new ao6(), (lf6) this.B.get(), (we0) this.C.get()));
    }

    public final sj3 b() {
        return new sj3((r9) this.t.get(), new q9(new dd2()), new dd2());
    }

    public final oz5 c() {
        sx4 sx4Var = this.m;
        return new oz5((AiBrowserDatabase) sx4Var.get(), q5.e((AiBrowserDatabase) sx4Var.get()), (Clock) this.o.get());
    }

    public final oz5 d() {
        sx4 sx4Var = this.m;
        return new oz5((AiBrowserDatabase) sx4Var.get(), q5.j((AiBrowserDatabase) sx4Var.get()), (Clock) this.o.get());
    }

    public final gm2 e() {
        AiBrowserDatabase aiBrowserDatabase = (AiBrowserDatabase) this.m.get();
        aiBrowserDatabase.getClass();
        wg5 wg5VarW = aiBrowserDatabase.w();
        hq2.m(wg5VarW);
        Clock clock = (Clock) this.o.get();
        clock.getClass();
        gm2 gm2Var = new gm2();
        gm2Var.k = wg5VarW;
        gm2Var.l = clock;
        return gm2Var;
    }

    public final lc f() {
        sx4 sx4Var = this.m;
        return new lc((AiBrowserDatabase) sx4Var.get(), q5.s((AiBrowserDatabase) sx4Var.get()), q5.t((AiBrowserDatabase) sx4Var.get()), q5.n((AiBrowserDatabase) sx4Var.get()), (Clock) this.o.get());
    }
}
