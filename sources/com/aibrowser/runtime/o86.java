package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class o86 implements o82 {
    public final /* synthetic */ jc6 k;
    public final /* synthetic */ jc6 l;
    public final /* synthetic */ uy5 m;
    public final /* synthetic */ uy5 n;
    public final /* synthetic */ boolean o;
    public final /* synthetic */ uy5 p;
    public final /* synthetic */ p82 q;
    public final /* synthetic */ s86 r;

    public o86(jc6 jc6Var, jc6 jc6Var2, mg6 mg6Var, mg6 mg6Var2, boolean z, mg6 mg6Var3, p82 p82Var, s86 s86Var) {
        this.k = jc6Var;
        this.l = jc6Var2;
        this.m = mg6Var;
        this.n = mg6Var2;
        this.o = z;
        this.p = mg6Var3;
        this.q = p82Var;
        this.r = s86Var;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        yp5 yp5VarI;
        yp5 yp5Var;
        io4 io4Var;
        xn4 xn4Var;
        z92 z92Var = (z92) obj;
        int iIntValue = ((Number) obj2).intValue();
        if (z92Var.N(iIntValue & 1, (iIntValue & 3) != 2)) {
            float fFloatValue = ((Number) this.m.getValue()).floatValue();
            jc6 jc6Var = this.k;
            ww5 ww5Var = jc6Var.a;
            jc6 jc6Var2 = this.l;
            ww5 ww5Var2 = jc6Var2.a;
            db6 db6Var = xw5.d;
            db6 db6Var2 = ww5Var.a;
            db6 db6Var3 = ww5Var2.a;
            boolean z = db6Var2 instanceof gd0;
            db6 gd0Var = cb6.a;
            if (!z && !(db6Var3 instanceof gd0)) {
                long jQ = rl3.Q(fFloatValue, db6Var2.a(), db6Var3.a());
                if (jQ != 16) {
                    gd0Var = new ct0(jQ);
                }
            } else if (z && (db6Var3 instanceof gd0)) {
                gd0 gd0Var2 = (gd0) db6Var2;
                gd0 gd0Var3 = (gd0) db6Var3;
                ed0 ed0Var = (ed0) xw5.b(gd0Var2.a, gd0Var3.a, fFloatValue);
                float fX = qu2.x(gd0Var2.b, gd0Var3.b, fFloatValue);
                if (ed0Var != null) {
                    if (ed0Var instanceof lw5) {
                        long jZ = ip2.z(fX, ((lw5) ed0Var).a);
                        if (jZ != 16) {
                            gd0Var = new ct0(jZ);
                        }
                    } else {
                        if (!(ed0Var instanceof wp5)) {
                            lw.q();
                            return null;
                        }
                        gd0Var = new gd0((wp5) ed0Var, fX);
                    }
                }
            } else {
                gd0Var = (db6) xw5.b(db6Var2, db6Var3, fFloatValue);
            }
            db6 db6Var4 = gd0Var;
            h42 h42Var = (h42) xw5.b(ww5Var.f, ww5Var2.f, fFloatValue);
            long jC = xw5.c(fFloatValue, ww5Var.b, ww5Var2.b);
            k52 k52Var = ww5Var.c;
            if (k52Var == null) {
                k52Var = k52.m;
            }
            k52 k52Var2 = ww5Var2.c;
            if (k52Var2 == null) {
                k52Var2 = k52.m;
            }
            k52 k52Var3 = new k52(et2.o(qu2.y(fFloatValue, k52Var.k, k52Var2.k), 1, 1000));
            i52 i52Var = (i52) xw5.b(ww5Var.d, ww5Var2.d, fFloatValue);
            j52 j52Var = (j52) xw5.b(ww5Var.e, ww5Var2.e, fFloatValue);
            String str = (String) xw5.b(ww5Var.g, ww5Var2.g, fFloatValue);
            long jC2 = xw5.c(fFloatValue, ww5Var.h, ww5Var2.h);
            w10 w10Var = ww5Var.i;
            float f = w10Var != null ? w10Var.a : 0.0f;
            w10 w10Var2 = ww5Var2.i;
            float fX2 = qu2.x(f, w10Var2 != null ? w10Var2.a : 0.0f, fFloatValue);
            eb6 eb6Var = ww5Var.j;
            eb6 eb6Var2 = eb6.c;
            if (eb6Var == null) {
                eb6Var = eb6Var2;
            }
            eb6 eb6Var3 = ww5Var2.j;
            if (eb6Var3 != null) {
                eb6Var2 = eb6Var3;
            }
            eb6 eb6Var4 = new eb6(qu2.x(eb6Var.a, eb6Var2.a, fFloatValue), qu2.x(eb6Var.b, eb6Var2.b, fFloatValue));
            qh3 qh3Var = (qh3) xw5.b(ww5Var.k, ww5Var2.k, fFloatValue);
            long jQ2 = rl3.Q(fFloatValue, ww5Var.l, ww5Var2.l);
            d76 d76Var = (d76) xw5.b(ww5Var.m, ww5Var2.m, fFloatValue);
            yp5 yp5Var2 = ww5Var.n;
            yp5 yp5Var3 = ww5Var2.n;
            if (yp5Var2 == null && yp5Var3 == null) {
                yp5Var = null;
            } else {
                if (yp5Var2 == null) {
                    yp5Var3.getClass();
                    yp5VarI = mu7.i(new yp5(yp5Var3.c, ps0.b(0.0f, yp5Var3.a), yp5Var3.b), yp5Var3, fFloatValue);
                } else if (yp5Var3 == null) {
                    yp5VarI = mu7.i(yp5Var2, new yp5(yp5Var2.c, ps0.b(0.0f, yp5Var2.a), yp5Var2.b), fFloatValue);
                } else {
                    yp5VarI = mu7.i(yp5Var2, yp5Var3, fFloatValue);
                }
                yp5Var = yp5VarI;
            }
            io4 io4Var2 = ww5Var.o;
            io4 io4Var3 = ww5Var2.o;
            if (io4Var2 == null && io4Var3 == null) {
                io4Var = null;
            } else {
                if (io4Var2 == null) {
                    io4Var2 = io4.a;
                }
                io4Var = io4Var2;
            }
            ww5 ww5Var3 = new ww5(db6Var4, jC, k52Var3, i52Var, j52Var, h42Var, str, jC2, new w10(fX2), eb6Var4, qh3Var, jQ2, d76Var, yp5Var, io4Var, (an1) xw5.b(ww5Var.p, ww5Var2.p, fFloatValue));
            mh4 mh4Var = jc6Var.b;
            mh4 mh4Var2 = jc6Var2.b;
            int i = nh4.b;
            int i2 = ((b66) xw5.b(new b66(mh4Var.a), new b66(mh4Var2.a), fFloatValue)).a;
            int i3 = ((h76) xw5.b(new h76(mh4Var.b), new h76(mh4Var2.b), fFloatValue)).a;
            long jC3 = xw5.c(fFloatValue, mh4Var.c, mh4Var2.c);
            gb6 gb6Var = mh4Var.d;
            if (gb6Var == null) {
                gb6Var = gb6.c;
            }
            gb6 gb6Var2 = mh4Var2.d;
            if (gb6Var2 == null) {
                gb6Var2 = gb6.c;
            }
            gb6 gb6Var3 = new gb6(xw5.c(fFloatValue, gb6Var.a, gb6Var2.a), xw5.c(fFloatValue, gb6Var.b, gb6Var2.b));
            xn4 xn4Var2 = mh4Var.e;
            xn4 xn4Var3 = mh4Var2.e;
            if (xn4Var2 == null && xn4Var3 == null) {
                xn4Var = null;
            } else {
                xn4 xn4Var4 = xn4.c;
                xn4 xn4Var5 = xn4Var2 == null ? xn4Var4 : xn4Var2;
                boolean z2 = xn4Var5.a;
                if (xn4Var3 == null) {
                    xn4Var3 = xn4Var4;
                }
                boolean z3 = xn4Var3.a;
                xn4Var = z2 == z3 ? xn4Var5 : new xn4(((vp1) xw5.b(new vp1(xn4Var5.b), new vp1(xn4Var3.b), fFloatValue)).a, ((Boolean) xw5.b(Boolean.valueOf(z2), Boolean.valueOf(z3), fFloatValue)).booleanValue());
            }
            jc6 jc6Var3 = new jc6(ww5Var3, new mh4(i2, i3, jC3, gb6Var3, xn4Var, (le3) xw5.b(mh4Var.f, mh4Var2.f, fFloatValue), ((ge3) xw5.b(new ge3(mh4Var.g), new ge3(mh4Var2.g), fFloatValue)).a, ((bi2) xw5.b(new bi2(mh4Var.h), new bi2(mh4Var2.h), fFloatValue)).a, (vb6) xw5.b(mh4Var.i, mh4Var2.i, fFloatValue)));
            if (this.o) {
                jc6Var3 = jc6.a(jc6Var3, ((ps0) this.p.getValue()).a, 0L, null, null, 0L, 0L, null, 16777214);
            }
            et2.b(((ps0) this.n.getValue()).a, jc6Var3, ds3.e0(1157484991, new hf0(this.q, this.r), z92Var), z92Var, 384);
        } else {
            z92Var.Q();
        }
        return nm6.a;
    }
}
