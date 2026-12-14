package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Collection;
import java.util.UUID;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/aibrowser/runtime/r46;", "Lcom/aibrowser/runtime/gs6;", "tabs"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class r46 extends gs6 {
    public final rr b;
    public final eh0 c;
    public final g71 d;
    public final ff e;
    public final p9 f;
    public final hs1 g;
    public final ac5 h;
    public final mz4 i;
    public final xy5 j;
    public final xy5 k;
    public final xy5 l;
    public final o m;
    public final mz4 n;
    public final mz4 o;

    public r46(rr rrVar, eh0 eh0Var, g71 g71Var, ff ffVar, p9 p9Var, hs1 hs1Var, ac5 ac5Var) {
        g71Var.getClass();
        ffVar.getClass();
        p9Var.getClass();
        hs1Var.getClass();
        ac5Var.getClass();
        this.b = rrVar;
        this.c = eh0Var;
        this.d = g71Var;
        this.e = ffVar;
        this.f = p9Var;
        this.g = hs1Var;
        this.h = ac5Var;
        mz4 mz4VarI0 = qp2.i0((ba1) ((lc) rrVar.l).p, b91.D(this), new qy5(5000L, Long.MAX_VALUE), new vc0());
        this.i = mz4VarI0;
        xy5 xy5VarM = rl3.m(lq1.k);
        this.j = xy5VarM;
        g11 g11Var = null;
        xy5 xy5VarM2 = rl3.m(null);
        this.k = xy5VarM2;
        xy5 xy5VarM3 = rl3.m(new c46(null, false, null, false, false, null, null, null));
        this.l = xy5VarM3;
        o oVar = new o(b91.D(this), (oz5) rrVar.n);
        this.m = oVar;
        b71 b71Var = g71Var.e;
        nr0 nr0VarD = b91.D(this);
        kg5 kg5Var = kg5.r;
        hq3 hq3Var = qq5.a;
        qp2.i0(b71Var, nr0VarD, hq3Var, kg5Var);
        this.n = qp2.i0(g71Var.f, b91.D(this), hq3Var, null);
        kr krVar = new kr((Object) rl3.v(mz4VarI0, xy5VarM, xy5VarM2, xy5VarM3, (xy5) oVar.n, new o46(this, null)), (Object) hs1Var.e, (Object) new mi5(3, g11Var, (byte) 1), (byte) 8);
        nr0 nr0VarD2 = b91.D(this);
        qy5 qy5Var = new qy5(5000L, Long.MAX_VALUE);
        ((wj2) eh0Var.l).getClass();
        boolean zB = ru6.b("MULTI_PROFILE");
        vc0 vc0Var = null;
        wc0 wc0Var = null;
        String str = null;
        boolean z = false;
        boolean z2 = false;
        this.o = qp2.i0(krVar, nr0VarD2, qy5Var, new m46(vc0Var, wc0Var, str, z, z2, zB, null, false, false, null, null, null, 16351));
        qp2.U(b91.D(this), null, null, new n46(this, g11Var, (byte) 0), 3);
    }

    public static void k(r46 r46Var, String str, zs5 zs5Var, int i) {
        if ((i & 1) != 0) {
            str = ((c46) r46Var.l.getValue()).h;
        }
        String str2 = str;
        if ((i & 2) != 0) {
            zs5Var = ((c46) r46Var.l.getValue()).g;
        }
        zs5 zs5Var2 = zs5Var;
        g80 g80Var = (i & 4) != 0 ? ((c46) r46Var.l.getValue()).f : null;
        xy5 xy5Var = r46Var.l;
        xy5Var.j(null, c46.a((c46) xy5Var.getValue(), null, false, null, false, false, g80Var, zs5Var2, str2, 31));
    }

    public final void e(String str, boolean z) {
        xy5 xy5Var = this.l;
        xy5 xy5Var2 = this.k;
        g11 g11Var = null;
        if (!z) {
            xy5Var2.i(null);
            c46 c46VarA = c46.a((c46) xy5Var.getValue(), null, false, null, false, false, null, null, null, 248);
            xy5Var.getClass();
            xy5Var.j(null, c46VarA);
            qp2.U(b91.D(this), null, null, new q46(this, str, g11Var, (byte) 0), 3);
            return;
        }
        ((wj2) this.c.l).getClass();
        if (!ru6.b("MULTI_PROFILE")) {
            k(this, "Private browsing requires a newer Android System WebView.", null, 6);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String string = UUID.randomUUID().toString();
        string.getClass();
        wc0 wc0Var = new wc0(string, str, "Private tab", ((m46) this.o.k.getValue()).a.a.size(), null, false, true, jCurrentTimeMillis, jCurrentTimeMillis);
        xy5 xy5Var3 = this.j;
        ArrayList arrayListU0 = is0.U0((Collection) xy5Var3.getValue(), wc0Var);
        xy5Var3.getClass();
        xy5Var3.j(null, arrayListU0);
        xy5Var2.getClass();
        xy5Var2.j(null, string);
        ((xy5) this.m.n).j(null, Boolean.FALSE);
        c46 c46VarA2 = c46.a((c46) xy5Var.getValue(), null, false, null, false, false, null, null, null, 248);
        xy5Var.getClass();
        xy5Var.j(null, c46VarA2);
    }

    public final void f(uk ukVar, g80 g80Var) {
        wc0 wc0Var;
        ukVar.getClass();
        xy5 xy5Var = this.l;
        if (((c46) xy5Var.getValue()).e || (wc0Var = ((m46) this.o.k.getValue()).b) == null) {
            return;
        }
        c46 c46VarA = c46.a((c46) xy5Var.getValue(), null, false, null, false, true, null, null, null, 111);
        xy5Var.getClass();
        xy5Var.j(null, c46VarA);
        qp2.U(b91.D(this), null, null, new z6(this, wc0Var, g80Var, ukVar, null, (byte) 8), 3);
    }

    public final void g(wc0 wc0Var) {
        wc0Var.getClass();
        xy5 xy5Var = this.l;
        c46 c46VarA = c46.a((c46) xy5Var.getValue(), null, false, null, false, false, null, null, null, 248);
        xy5Var.getClass();
        g11 g11Var = null;
        xy5Var.j(null, c46VarA);
        boolean z = wc0Var.g;
        o oVar = this.m;
        xy5 xy5Var2 = this.k;
        if (z) {
            xy5Var2.i(wc0Var.a);
            ((xy5) oVar.n).j(null, Boolean.FALSE);
        } else {
            xy5Var2.i(null);
            qp2.U(b91.D(this), null, null, new p46(this, wc0Var, g11Var, (byte) 1), 3);
            oVar.B(wc0Var.b);
        }
    }

    public final void h(uk ukVar) {
        g11 g11Var = null;
        xy5 xy5Var = this.l;
        if (ukVar == null) {
            c46 c46VarA = c46.a((c46) xy5Var.getValue(), null, false, null, false, false, null, null, null, 243);
            xy5Var.getClass();
            xy5Var.j(null, c46VarA);
        } else {
            c46 c46VarA2 = c46.a((c46) xy5Var.getValue(), null, false, null, true, false, null, null, null, 247);
            xy5Var.getClass();
            xy5Var.j(null, c46VarA2);
            qp2.U(b91.D(this), null, null, new oa5((Object) this, (Object) ukVar, g11Var, (byte) 6), 3);
        }
    }

    public final void i(boolean z) {
        xy5 xy5Var = this.l;
        c46 c46VarA = c46.a((c46) xy5Var.getValue(), null, z, null, false, false, null, null, null, 253);
        xy5Var.getClass();
        xy5Var.j(null, c46VarA);
    }

    public final void j(et5 et5Var, uk ukVar, String str) {
        it5 it5Var;
        it5 it5Var2;
        wc0 wc0Var;
        str.getClass();
        mz4 mz4Var = this.o;
        h55 h55Var = ((m46) mz4Var.k.getValue()).l;
        if (h55Var == null) {
            return;
        }
        it5 it5Var3 = h55Var.e;
        if (!(et5Var instanceof ct5)) {
            if (et5Var instanceof bt5) {
                it5Var2 = new it5(it5Var3.a, Boolean.valueOf(((bt5) et5Var).a));
            } else {
                if (!et5Var.equals(dt5.a)) {
                    bv1.p();
                    return;
                }
                it5Var = null;
            }
            wc0Var = ((m46) mz4Var.k.getValue()).b;
            if (wc0Var != null || wc0Var.g) {
            }
            qp2.U(b91.D(this), null, null, new a7(this, h55Var, it5Var, ukVar, str, (g11) null), 3);
            return;
        }
        it5Var2 = new it5(Boolean.valueOf(((ct5) et5Var).a), it5Var3.b);
        it5Var = it5Var2;
        wc0Var = ((m46) mz4Var.k.getValue()).b;
        if (wc0Var != null) {
        }
    }
}
