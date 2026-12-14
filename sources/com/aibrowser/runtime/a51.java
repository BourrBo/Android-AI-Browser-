package com.aibrowser.runtime;

import com.aibrowser.core.database.AiBrowserDatabase;
import java.time.Clock;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class a51 implements sx4 {
    public final z41 a;
    public final b51 b;
    public final byte c;

    /* JADX WARN: Multi-variable type inference failed */
    public a51(z41 z41Var, b51 b51Var, int i) {
        this.a = z41Var;
        this.b = b51Var;
        this.c = i;
    }

    @Override // com.aibrowser.runtime.tx4
    public final Object get() {
        b51 b51Var = this.b;
        z41 z41Var = this.a;
        byte b = this.c;
        switch (b) {
            case 0:
                return new e9(z41Var.b(), (r9) z41Var.t.get(), (p9) z41Var.u.get(), new oz5((AiBrowserDatabase) z41Var.m.get(), q5.b((AiBrowserDatabase) z41Var.m.get()), (Clock) z41Var.o.get()));
            case 1:
                return new ha(z41Var.b(), (p9) z41Var.u.get());
            case 2:
                return new tv((hs1) z41Var.e.get(), new oz5((qs) z41Var.z.get()), new jc(z41Var.a.a));
            case 3:
                return new a60(z41Var.c());
            case 4:
                return new p90(z41Var.a.a, z41Var.a());
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                return new tk1(new fr2(q5.h((AiBrowserDatabase) z41Var.m.get()), (byte) 18), (ff) z41Var.p.get());
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                return new zw1((we0) z41Var.C.get(), (hs1) z41Var.e.get());
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                return new cf2(z41Var.d());
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                return new cg2(b51Var.a, (g71) z41Var.k.get(), z41Var.e(), (hs1) z41Var.e.get());
            case lo8.a /* 9 */:
                b51Var.getClass();
                z41 z41Var2 = b51Var.b;
                return new h53(new d53((r34) z41Var2.h.get(), (g71) z41Var2.k.get(), (wr1) z41Var2.j.get()));
            case lo8.b /* 10 */:
                return new j24(new jc(z41Var.a.a), (p9) z41Var.u.get());
            case 11:
                ln3 ln3Var = new ln3(q5.k((AiBrowserDatabase) z41Var.m.get()), (byte) 8);
                z41 z41Var3 = b51Var.b;
                return new z24(ln3Var, new oz5(z41Var3.a.a, new ln3(q5.k((AiBrowserDatabase) z41Var3.m.get()), (byte) 8), (Clock) z41Var3.o.get()));
            case lo8.c /* 12 */:
                return new mj4(new fr2(q5.m((AiBrowserDatabase) z41Var.m.get()), (byte) 19), (hg) z41Var.D.get());
            case 13:
                return new xk4((yk4) z41Var.E.get());
            case 14:
                yk4 yk4Var = (yk4) z41Var.E.get();
                b51Var.getClass();
                z41 z41Var4 = b51Var.b;
                return new pl4(yk4Var, new tk4(z41Var4.a.a, (r34) z41Var4.h.get()), (p9) z41Var.u.get());
            case xb8.e /* 15 */:
                g71 g71Var = (g71) z41Var.k.get();
                gm2 gm2VarE = z41Var.e();
                lc lcVarF = z41Var.f();
                z41 z41Var5 = b51Var.b;
                z41 z41Var6 = b51Var.b;
                return new bj5(g71Var, gm2VarE, lcVarF, new d14((h65) z41Var5.F.get()), new d14(q5.r((AiBrowserDatabase) z41Var.m.get()), (Clock) z41Var.o.get()), new u95(new oz5((r34) z41Var6.h.get(), (g71) z41Var6.k.get(), (wr1) z41Var6.j.get()), (byte) 5), new fh5(new z85(q5.q((AiBrowserDatabase) z41Var6.m.get()), (Clock) z41Var6.o.get()), new d14(q5.p((AiBrowserDatabase) z41Var6.m.get()), (Clock) z41Var6.o.get()), new eh0((r34) z41Var6.h.get(), (wr1) z41Var6.j.get()), (wr1) z41Var6.j.get()), (g71) z41Var.k.get());
            case 16:
                hs1 hs1Var = (hs1) z41Var.e.get();
                tc tcVar = (tc) z41Var.f.get();
                z41 z41Var7 = b51Var.b;
                return new up5(hs1Var, tcVar, new d14((byte) 18, z41Var7.d(), z41Var7.e(), false), (di) z41Var.G.get(), (sr5) z41Var.H.get(), (rr1) z41Var.I.get(), new o((qs) z41Var.z.get(), (nc) z41Var.s.get()));
            case 17:
                z41 z41Var8 = b51Var.b;
                lc lcVarF2 = z41Var8.f();
                oz5 oz5VarD = z41Var8.d();
                oz5 oz5VarC = z41Var8.c();
                gm2 gm2VarE2 = z41Var8.e();
                z41 z41Var9 = b51Var.b;
                return new r46(new rr(lcVarF2, oz5VarD, oz5VarC, gm2VarE2, new oz5(z41Var9.a.a, new ln3(q5.k((AiBrowserDatabase) z41Var9.m.get()), (byte) 8), (Clock) z41Var9.o.get())), z41Var.a(), (g71) z41Var.k.get(), (ff) z41Var.p.get(), (p9) z41Var.u.get(), (hs1) z41Var.e.get(), b51Var.a);
            case 18:
                return new wg6(z41Var.b(), (p9) z41Var.u.get());
            case 19:
                return new nu6(new d14(q5.u((AiBrowserDatabase) z41Var.m.get()), (Clock) z41Var.o.get()), (iu6) z41Var.J.get());
            default:
                throw new AssertionError((int) b);
        }
    }
}
