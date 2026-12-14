package com.aibrowser.runtime;

import java.util.ArrayList;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/aibrowser/runtime/bj5;", "Lcom/aibrowser/runtime/gs6;", "search"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class bj5 extends gs6 {
    public final kz4 A;
    public final g71 b;
    public final gm2 c;
    public final d14 d;
    public final u95 e;
    public final fh5 f;
    public final g71 g;
    public final xy5 h;
    public final xy5 i;
    public final xy5 j;
    public final xy5 k;
    public final xy5 l;
    public final xy5 m;
    public vx5 n;
    public long o;
    public lv3 p;
    public final bv3 q;
    public final xy5 r;
    public final mz4 s;
    public final xy5 t;
    public final xy5 u;
    public final xy5 v;
    public final mz4 w;
    public final mz4 x;
    public final mz4 y;
    public final mz4 z;

    public bj5(g71 g71Var, gm2 gm2Var, lc lcVar, d14 d14Var, d14 d14Var2, u95 u95Var, fh5 fh5Var, g71 g71Var2) {
        g71Var.getClass();
        g71Var2.getClass();
        this.b = g71Var;
        this.c = gm2Var;
        this.d = d14Var2;
        this.e = u95Var;
        this.f = fh5Var;
        this.g = g71Var2;
        xy5 xy5VarM = rl3.m("");
        this.h = xy5VarM;
        xy5 xy5VarM2 = rl3.m(null);
        this.i = xy5VarM2;
        Boolean bool = Boolean.FALSE;
        xy5 xy5VarM3 = rl3.m(bool);
        this.j = xy5VarM3;
        this.k = rl3.m(null);
        xy5 xy5VarM4 = rl3.m(null);
        this.l = xy5VarM4;
        hi5 hi5Var = hi5.k;
        lq1 lq1Var = lq1.k;
        xy5 xy5VarM5 = rl3.m(new d55(hi5Var, null, false, null, lq1Var, 0));
        this.m = xy5VarM5;
        this.q = new bv3();
        xy5 xy5VarM6 = rl3.m(bool);
        this.r = xy5VarM6;
        d45 d45Var = g71Var2.d;
        nr0 nr0VarD = b91.D(this);
        hq3 hq3Var = qq5.a;
        mz4 mz4VarI0 = qp2.i0(d45Var, nr0VarD, hq3Var, null);
        this.s = mz4VarI0;
        xy5 xy5VarM7 = rl3.m("");
        this.t = xy5VarM7;
        xy5 xy5VarM8 = rl3.m(bool);
        this.u = xy5VarM8;
        xy5 xy5VarM9 = rl3.m("");
        this.v = xy5VarM9;
        b71 b71Var = g71Var.e;
        nr0 nr0VarD2 = b91.D(this);
        kg5 kg5Var = kg5.r;
        mz4 mz4VarI1 = qp2.i0(b71Var, nr0VarD2, hq3Var, kg5Var);
        this.w = mz4VarI1;
        mz4 mz4VarI2 = qp2.i0(g71Var.f, b91.D(this), hq3Var, null);
        this.x = mz4VarI2;
        mz4 mz4VarI3 = qp2.i0(fh5Var.l, b91.D(this), hq3Var, lq1Var);
        this.y = mz4VarI3;
        u95 u95Var2 = new u95(new s12(new vm0((byte) 17), new ba1(new e12[]{xy5VarM, mz4VarI1, mz4VarI2}, new l95(4, null, (byte) 1), (byte) 15), null), (byte) 25);
        b0 b0Var = new b0(d14Var, this, null, (byte) 7);
        int i = k22.a;
        j22 j22Var = new j22((byte) 0, null, b0Var);
        iq1 iq1Var = iq1.k;
        kd0 kd0Var = kd0.k;
        on0 on0Var = new on0(j22Var, u95Var2, iq1Var, -2, kd0Var);
        kr krVar = new kr(new k85(fj8.a(((wg5) gm2Var.k).a, new String[]{"search_history"}, new uc5((byte) 12)), (byte) 2), (ba1) lcVar.p, wi5.r, (byte) 8);
        ba1 ba1VarV = rl3.v(mz4VarI2, xy5VarM2, xy5VarM3, xy5VarM4, xy5VarM5, ui5.r);
        ba1 ba1Var = new ba1(new e12[]{xy5VarM7, xy5VarM8, xy5VarM9, new y85(fj8.a(((cj5) d14Var2.l).a, new String[]{"search_workspaces"}, new uc5((byte) 20)), (byte) 1)}, aj5.r, (byte) 16);
        ba1 ba1VarV2 = rl3.v(fh5Var.n, fh5Var.o, fh5Var.p, fh5Var.q, fh5Var.r, ri5.r);
        kr krVar2 = new kr(fh5Var.s, fh5Var.t, si5.r, (byte) 8);
        ba1 ba1VarV3 = rl3.v(ba1VarV, ba1Var, new ba1(new e12[]{fh5Var.m, mz4VarI3, ba1VarV2, krVar2}, new xi5(5, null), (byte) 16), mz4VarI0, xy5VarM6, yi5.r);
        g11 g11Var = null;
        qp2.U(b91.D(this), null, null, new ni5(this, g11Var, (byte) 0), 3);
        qp2.U(b91.D(this), null, null, new ni5(this, g11Var, (byte) 1), 3);
        qp2.U(b91.D(this), null, null, new ni5(this, g11Var, (byte) 2), 3);
        this.z = qp2.i0(rl3.v(xy5VarM, mz4VarI1, krVar, on0Var, ba1VarV3, new zi5(null)), b91.D(this), new qy5(5000L, Long.MAX_VALUE), new ki5("", kg5Var, lq1Var, null, "", false, null, hi5Var, null, false, lq1Var, mf5.WEB, ji5.ANY, yg5.k, ob5.STRICT, false, null, "", false, "", lq1Var, null, lq1Var, 0, new tg5(), lq1Var, "", false, lz0.k, false, "", "", null));
        this.A = cb8.a(new on0(new nj0((byte) 2, null, this), xy5VarM4, iq1Var, -2, kd0Var), b91.D(this));
    }

    public final void e(lv3 lv3Var) {
        if (this.s.k.getValue() == null) {
            this.p = lv3Var;
            return;
        }
        this.p = null;
        vx5 vx5Var = this.n;
        if (vx5Var != null) {
            vx5Var.a(null);
        }
        long j = 1 + this.o;
        this.o = j;
        xy5 xy5Var = this.l;
        xy5Var.getClass();
        xy5Var.j(null, lv3Var);
        xy5 xy5Var2 = this.m;
        d55 d55VarA = d55.a((d55) xy5Var2.getValue(), hi5.l, null, true, null, lq1.k, 0, 8);
        xy5Var2.getClass();
        xy5Var2.j(null, d55VarA);
        this.n = qp2.U(b91.D(this), null, null, new qi5(this, j, lv3Var, null), 3);
    }

    public final void f() {
        this.p = null;
        this.k.i(null);
        this.l.i(null);
        vx5 vx5Var = this.n;
        if (vx5Var != null) {
            vx5Var.a(null);
        }
        this.o++;
        xy5 xy5Var = this.m;
        d55 d55VarA = d55.a((d55) xy5Var.getValue(), null, null, false, null, lq1.k, 0, 41);
        xy5Var.getClass();
        xy5Var.j(null, d55VarA);
    }

    public final ArrayList g() {
        Iterable iterable = (Iterable) this.y.k.getValue();
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            if (((xf5) obj).g) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object h(String str, h11 h11Var) throws Throwable {
        vi5 vi5Var;
        long jNanoTime;
        ii5 ii5Var;
        if (h11Var instanceof vi5) {
            vi5Var = (vi5) h11Var;
            int i = vi5Var.o;
            if ((i & Integer.MIN_VALUE) != 0) {
                vi5Var.o = i - Integer.MIN_VALUE;
            } else {
                vi5Var = new vi5(this, h11Var);
            }
        } else {
            vi5Var = new vi5(this, h11Var);
        }
        Object objO0 = vi5Var.m;
        int i2 = vi5Var.o;
        xy5 xy5Var = this.m;
        e31 e31Var = e31.k;
        if (i2 != 0) {
            if (i2 == 1) {
                jNanoTime = vi5Var.l;
                et2.M(objO0);
            } else {
                if (i2 != 2) {
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ii5Var = vi5Var.k;
                et2.M(objO0);
            }
            d55 d55VarA = d55.a((d55) xy5Var.getValue(), ii5Var.a, null, false, ii5Var.b, null, 0, 54);
            xy5Var.getClass();
            xy5Var.j(null, d55VarA);
            return nm6.a;
        }
        et2.M(objO0);
        d55 d55VarA2 = d55.a((d55) xy5Var.getValue(), hi5.l, null, false, null, null, 0, 62);
        xy5Var.getClass();
        xy5Var.j(null, d55VarA2);
        jNanoTime = System.nanoTime();
        vi5Var.l = jNanoTime;
        vi5Var.o = 1;
        u95 u95Var = this.e;
        u95Var.getClass();
        za1 za1Var = ui1.a;
        objO0 = qp2.o0(qa1.m, new z6(str, u95Var, (g11) null, (byte) 1), vi5Var);
        if (objO0 != e31Var) {
        }
        return e31Var;
        ii5 ii5Var2 = (ii5) objO0;
        boolean z = ii5Var2.a == hi5.m;
        long jNanoTime2 = (System.nanoTime() - jNanoTime) / 1000000;
        if (jNanoTime2 < 0) {
            jNanoTime2 = 0;
        }
        rg5 rg5Var = new rg5(pg5.k, z, jNanoTime2, 0, 0);
        vi5Var.k = ii5Var2;
        vi5Var.l = jNanoTime;
        vi5Var.o = 2;
        if (this.f.d(rg5Var, vi5Var) != e31Var) {
            ii5Var = ii5Var2;
            d55 d55VarA3 = d55.a((d55) xy5Var.getValue(), ii5Var.a, null, false, ii5Var.b, null, 0, 54);
            xy5Var.getClass();
            xy5Var.j(null, d55VarA3);
            return nm6.a;
        }
        return e31Var;
    }

    public final void i(vf5 vf5Var) {
        qp2.U(b91.D(this), null, null, new r12(this, vf5Var, null, (byte) 15), 3);
    }

    public final void j() {
        String str;
        ob5 ob5Var = (ob5) this.s.k.getValue();
        if (ob5Var != null) {
            g11 g11Var = null;
            if (this.w.k.getValue() != kg5.o) {
                ob5Var = null;
            }
            if (ob5Var == null) {
                return;
            }
            xy5 xy5Var = this.k;
            String str2 = (String) xy5Var.getValue();
            if (str2 == null || (str = (String) this.x.k.getValue()) == null) {
                return;
            }
            xy5Var.i(null);
            qp2.U(b91.D(this), null, null, new ti5(this, str2, g11Var, (byte) 2), 3);
            e(new lv3(str, str2, ob5Var, g()));
        }
    }
}
