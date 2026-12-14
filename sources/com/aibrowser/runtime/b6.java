package com.aibrowser.runtime;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b6 implements k82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;

    public /* synthetic */ b6(Object obj, byte b) {
        this.k = b;
        this.l = obj;
    }

    /* JADX WARN: Code duplicated, block: B:258:0x05ea  */
    /* JADX WARN: Code duplicated, block: B:271:0x0641  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) throws Throwable {
        g50 g50VarU0;
        int i;
        boolean z;
        float f;
        c15 c15Var;
        pl0 pl0Var;
        rl0 rl0Var;
        kr krVar;
        float f2;
        float f3;
        long jZ;
        fb3 fb3Var;
        fb3 fb3Var2;
        Bundle bundle;
        Throwable th;
        float f4 = 0.0f;
        Throwable th2 = null;
        switch (this.k) {
            case 0:
                c6 c6Var = (c6) this.l;
                c6Var.A.invoke((k66) obj, t60.s(c6Var, ie.b));
                return nm6.a;
            case 1:
                lw3 lw3Var = (lw3) this.l;
                String str = (String) obj;
                str.getClass();
                lw3.a(lw3Var, new eu6(str));
                return nm6.a;
            case 2:
                ej3 ej3Var = (ej3) obj;
                sd sdVar = ((ld) this.l).z;
                if (sdVar.getInsetsListener().q.g() > 0) {
                    et3 et3Var = uw6.a;
                    ej3Var.k = true;
                    gj3 gj3Var = ej3Var.n;
                    o53 o53VarX0 = gj3Var.x0();
                    if (vn2.a(ej3Var.l, 9223372034707292159L)) {
                        ej3Var.l = pj6.q0(o53VarX0.D(0L));
                        ej3Var.m = o53VarX0.p();
                    }
                    gj3Var.z0().Q.b();
                    long jP = o53VarX0.p();
                    du3 du3Var = sdVar.getInsetsListener().p;
                    int i2 = (int) (jP >> 32);
                    int i3 = (int) (jP & 4294967295L);
                    for (sw6 sw6Var : uw6.b) {
                        Object objG = du3Var.g(sw6Var);
                        objG.getClass();
                        ix6 ix6Var = (ix6) objG;
                        uw6.a(ej3Var, ((tw6) sw6Var).c, ix6Var.h, i2, i3);
                        if (((Boolean) ix6Var.b.getValue()).booleanValue()) {
                            uw6.a(ej3Var, ix6Var.f, ix6Var.j, i2, i3);
                            uw6.a(ej3Var, ix6Var.g, ix6Var.k, i2, i3);
                        }
                        uw6.a(ej3Var, ((tw6) sw6Var).d, ix6Var.i, i2, i3);
                    }
                    tt3 tt3Var = sdVar.getInsetsListener().r;
                    if (tt3Var.j()) {
                        cw5 cw5Var = sdVar.getInsetsListener().s;
                        Object[] objArr = tt3Var.a;
                        int i4 = tt3Var.b;
                        for (int i5 = 0; i5 < i4; i5++) {
                            ku3 ku3Var = (ku3) objArr[i5];
                            bm2 bm2Var = (bm2) cw5Var.get(i5);
                            Rect rect = (Rect) ku3Var.getValue();
                            ej3Var.b(bm2Var.b(), rect.left);
                            ej3Var.b(bm2Var.d(), rect.top);
                            ej3Var.b(bm2Var.c(), rect.right);
                            ej3Var.b(bm2Var.a(), rect.bottom);
                        }
                    }
                }
                return nm6.a;
            case 3:
                return new dj((l20) this.l, (byte) 1);
            case 4:
                l60 l60Var = (l60) this.l;
                xi0 xi0Var = (xi0) obj;
                if (xi0Var.a() * l60Var.B < 0.0f || kt5.c(xi0Var.k.h()) <= 0.0f) {
                    return xi0Var.b(new o20((byte) 4));
                }
                final float fMin = Math.min(vk1.b(l60Var.B, 0.0f) ? 1.0f : (float) Math.ceil(xi0Var.a() * l60Var.B), (float) Math.ceil(kt5.c(xi0Var.k.h()) / 2.0f));
                final float f5 = fMin / 2.0f;
                final long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f5)) << 32) | (((long) Float.floatToRawIntBits(f5)) & 4294967295L);
                final long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (xi0Var.k.h() >> 32)) - fMin)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (xi0Var.k.h() & 4294967295L)) - fMin)) & 4294967295L);
                float f6 = fMin * 2.0f;
                boolean z2 = f6 > kt5.c(xi0Var.k.h());
                qu2 qu2VarA = l60Var.D.a(xi0Var.k.h(), xi0Var.k.getLayoutDirection(), xi0Var);
                if (!(qu2VarA instanceof f74)) {
                    if (!(qu2VarA instanceof h74)) {
                        boolean z3 = z2;
                        if (!(qu2VarA instanceof g74)) {
                            lw.q();
                            return null;
                        }
                        final lw5 lw5Var = l60Var.C;
                        final long j = z3 ? 0L : jFloatToRawIntBits;
                        if (z3) {
                            jFloatToRawIntBits2 = xi0Var.k.h();
                        }
                        final long j2 = jFloatToRawIntBits2;
                        final an1 r06Var = z3 ? yy1.a : new r06(fMin, 0.0f, 0, 0, 30);
                        return xi0Var.b(new k82() { // from class: com.aibrowser.runtime.i60
                            @Override // com.aibrowser.runtime.k82
                            public final Object A(Object obj2) {
                                k63 k63Var = (k63) obj2;
                                k63Var.b();
                                zm1.u0(k63Var, lw5Var, j, j2, 0.0f, r06Var, 104);
                                return nm6.a;
                            }
                        });
                    }
                    final lw5 lw5Var2 = l60Var.C;
                    y95 y95Var = ((h74) qu2VarA).b;
                    if (ao2.t(y95Var)) {
                        final long j3 = y95Var.e;
                        final r06 r06Var2 = new r06(fMin, 0.0f, 0, 0, 30);
                        final boolean z4 = z2;
                        return xi0Var.b(new k82() { // from class: com.aibrowser.runtime.j60
                            @Override // com.aibrowser.runtime.k82
                            public final Object A(Object obj2) throws Throwable {
                                long j4;
                                k63 k63Var = (k63) obj2;
                                k63Var.b();
                                rl0 rl0Var2 = k63Var.k;
                                boolean z5 = z4;
                                ed0 ed0Var = lw5Var2;
                                long j5 = j3;
                                if (z5) {
                                    zm1.o(k63Var, ed0Var, 0L, 0L, j5, null, 246);
                                } else {
                                    float fIntBitsToFloat = Float.intBitsToFloat((int) (j5 >> 32));
                                    float f7 = f5;
                                    if (fIntBitsToFloat < f7) {
                                        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (rl0Var2.h() >> 32));
                                        float f8 = fMin;
                                        float f9 = fIntBitsToFloat2 - f8;
                                        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (rl0Var2.h() & 4294967295L)) - f8;
                                        kr krVar2 = rl0Var2.l;
                                        long jZ2 = krVar2.z();
                                        krVar2.v().e();
                                        try {
                                            ((kr) ((d45) krVar2.l).l).v().m(f8, f8, f9, fIntBitsToFloat3, 0);
                                            j4 = jZ2;
                                            try {
                                                zm1.o(k63Var, ed0Var, 0L, 0L, j5, null, 246);
                                                ps4.u(krVar2, j4);
                                            } catch (Throwable th3) {
                                                th = th3;
                                                ps4.u(krVar2, j4);
                                                throw th;
                                            }
                                        } catch (Throwable th4) {
                                            th = th4;
                                            j4 = jZ2;
                                        }
                                    } else {
                                        zm1.o(k63Var, ed0Var, jFloatToRawIntBits, jFloatToRawIntBits2, he.m0(f7, j5), r06Var2, 208);
                                    }
                                }
                                return nm6.a;
                            }
                        });
                    }
                    boolean z5 = z2;
                    h60 h60Var = l60Var.A;
                    if (h60Var == null) {
                        h60Var = new h60();
                        l60Var.A = h60Var;
                    }
                    gh ghVarG = h60Var.g();
                    ghVarG.g();
                    gh.c(ghVarG, y95Var);
                    if (!z5) {
                        gh ghVarA = ih.a();
                        gh.c(ghVarA, new y95(fMin, fMin, (y95Var.c - y95Var.a) - fMin, (y95Var.d - y95Var.b) - fMin, he.m0(fMin, y95Var.e), he.m0(fMin, y95Var.f), he.m0(fMin, y95Var.g), he.m0(fMin, y95Var.h)));
                        ghVarG.f(ghVarG, ghVarA, 0);
                    }
                    return xi0Var.b(new i50(ghVarG, lw5Var2, (byte) 1));
                }
                lw5 lw5Var3 = l60Var.C;
                f74 f74Var = (f74) qu2VarA;
                gh ghVar = f74Var.b;
                if (z2) {
                    return xi0Var.b(new v(f74Var, lw5Var3, (byte) 16));
                }
                if (lw5Var3 != null) {
                    g50VarU0 = zs8.U0(ps0.b(1.0f, lw5Var3.a));
                    i = 1;
                } else {
                    g50VarU0 = null;
                    i = 0;
                }
                c15 c15VarD = ghVar.d();
                float f7 = c15VarD.b;
                float f8 = c15VarD.a;
                h60 h60Var2 = l60Var.A;
                if (h60Var2 == null) {
                    h60Var2 = new h60();
                    l60Var.A = h60Var2;
                }
                gh ghVarG2 = h60Var2.g();
                ghVarG2.g();
                gh.b(ghVarG2, c15VarD);
                ghVarG2.f(ghVarG2, ghVar, 0);
                m15 m15Var = new m15();
                long jCeil = (((long) ((int) Math.ceil(c15VarD.c - f8))) << 32) | (((long) ((int) Math.ceil(c15VarD.d - f7))) & 4294967295L);
                h60 h60Var3 = l60Var.A;
                h60Var3.getClass();
                xf xfVarA = h60Var3.a;
                pl0 pl0Var2 = h60Var3.b;
                oi2 oi2VarA = xfVarA != null ? oi2.a(xfVarA.a()) : null;
                if (oi2VarA == null ? false : oi2.c(oi2VarA.d())) {
                    z = true;
                } else if (oi2.b(i, xfVarA != null ? oi2.a(xfVarA.a()) : null)) {
                    z = true;
                } else {
                    z = false;
                }
                try {
                    try {
                        if (xfVarA != null && pl0Var2 != null) {
                            f = 1.0f;
                            c15Var = c15VarD;
                            if (Float.intBitsToFloat((int) (xi0Var.k.h() >> 32)) > xfVarA.c() || Float.intBitsToFloat((int) (xi0Var.k.h() & 4294967295L)) > xfVarA.b() || !z) {
                            }
                            rl0Var = h60Var3.c;
                            if (rl0Var == null) {
                                rl0Var = new rl0();
                                h60Var3.c = rl0Var;
                            }
                            krVar = rl0Var.l;
                            ql0 ql0Var = rl0Var.k;
                            rl0 rl0Var2 = rl0Var;
                            long jD = fo2.D(jCeil);
                            p53 layoutDirection = xi0Var.k.getLayoutDirection();
                            wc1 wc1Var = ql0Var.a;
                            p53 p53Var = ql0Var.b;
                            pl0 pl0Var3 = ql0Var.c;
                            long j4 = ql0Var.d;
                            ql0Var.a = xi0Var;
                            ql0Var.b = layoutDirection;
                            ql0Var.c = pl0Var;
                            ql0Var.d = jD;
                            uc ucVar = (uc) pl0Var;
                            ucVar.e();
                            zm1.j(rl0Var2, ps0.b, 0L, jD, 0.0f, 58);
                            f2 = -f8;
                            f3 = -f7;
                            ((d45) krVar.l).v(f2, f3);
                            zm1.B(rl0Var2, f74Var.b, lw5Var3, 0.0f, new r06(f6, 0.0f, 0, 0, 30), 52);
                            float fIntBitsToFloat = (Float.intBitsToFloat((int) (rl0Var2.h() >> 32)) + f) / Float.intBitsToFloat((int) (rl0Var2.h() >> 32));
                            float fIntBitsToFloat2 = (Float.intBitsToFloat((int) (rl0Var2.h() & 4294967295L)) + f) / Float.intBitsToFloat((int) (rl0Var2.h() & 4294967295L));
                            long jC0 = rl0Var2.C0();
                            jZ = krVar.z();
                            krVar.v().e();
                            ((d45) krVar.l).s(fIntBitsToFloat, fIntBitsToFloat2, jC0);
                            zm1.B(rl0Var2, ghVarG2, lw5Var3, 0.0f, null, 28);
                            krVar.v().p();
                            krVar.K(jZ);
                            ((d45) krVar.l).v(-f2, -f3);
                            ucVar.p();
                            ql0Var.a = wc1Var;
                            ql0Var.b = p53Var;
                            ql0Var.c = pl0Var3;
                            ql0Var.d = j4;
                            xfVarA.d();
                            m15Var.k = xfVarA;
                            return xi0Var.b(new k60(c15Var, m15Var, jCeil, g50VarU0));
                        }
                        f = 1.0f;
                        c15Var = c15VarD;
                        ((d45) krVar.l).s(fIntBitsToFloat, fIntBitsToFloat2, jC0);
                        zm1.B(rl0Var2, ghVarG2, lw5Var3, 0.0f, null, 28);
                        krVar.v().p();
                        krVar.K(jZ);
                        ((d45) krVar.l).v(-f2, -f3);
                        ucVar.p();
                        ql0Var.a = wc1Var;
                        ql0Var.b = p53Var;
                        ql0Var.c = pl0Var3;
                        ql0Var.d = j4;
                        xfVarA.d();
                        m15Var.k = xfVarA;
                        return xi0Var.b(new k60(c15Var, m15Var, jCeil, g50VarU0));
                    } catch (Throwable th3) {
                        krVar.v().p();
                        krVar.K(jZ);
                        throw th3;
                    }
                    zm1.B(rl0Var2, f74Var.b, lw5Var3, 0.0f, new r06(f6, 0.0f, 0, 0, 30), 52);
                    float fIntBitsToFloat3 = (Float.intBitsToFloat((int) (rl0Var2.h() >> 32)) + f) / Float.intBitsToFloat((int) (rl0Var2.h() >> 32));
                    float fIntBitsToFloat4 = (Float.intBitsToFloat((int) (rl0Var2.h() & 4294967295L)) + f) / Float.intBitsToFloat((int) (rl0Var2.h() & 4294967295L));
                    long jC1 = rl0Var2.C0();
                    jZ = krVar.z();
                    krVar.v().e();
                } catch (Throwable th4) {
                    ((d45) krVar.l).v(-f2, -f3);
                    throw th4;
                }
                pl0Var = pl0Var2;
                xfVarA = zk8.a((int) (jCeil >> 32), (int) (jCeil & 4294967295L), i);
                h60Var3.a = xfVarA;
                uc ucVarA = qb8.a(xfVarA);
                h60Var3.b = ucVarA;
                pl0Var = ucVarA;
                rl0Var = h60Var3.c;
                if (rl0Var == null) {
                    rl0Var = new rl0();
                    h60Var3.c = rl0Var;
                }
                krVar = rl0Var.l;
                ql0 ql0Var2 = rl0Var.k;
                rl0 rl0Var3 = rl0Var;
                long jD2 = fo2.D(jCeil);
                p53 layoutDirection2 = xi0Var.k.getLayoutDirection();
                wc1 wc1Var2 = ql0Var2.a;
                p53 p53Var2 = ql0Var2.b;
                pl0 pl0Var4 = ql0Var2.c;
                long j5 = ql0Var2.d;
                ql0Var2.a = xi0Var;
                ql0Var2.b = layoutDirection2;
                ql0Var2.c = pl0Var;
                ql0Var2.d = jD2;
                uc ucVar2 = (uc) pl0Var;
                ucVar2.e();
                zm1.j(rl0Var3, ps0.b, 0L, jD2, 0.0f, 58);
                f2 = -f8;
                f3 = -f7;
                ((d45) krVar.l).v(f2, f3);
                break;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                k63 k63Var = (k63) obj;
                ((i50) this.l).A(k63Var);
                k63Var.b();
                return nm6.a;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                bx0 bx0Var = (bx0) this.l;
                qi qiVar = bx0Var.x;
                if (qiVar != null) {
                    return qiVar;
                }
                qi qiVar2 = new qi(bx0Var.a);
                bx0Var.x = qiVar2;
                return qiVar2;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                at6 at6Var = (at6) this.l;
                zl4 zl4Var = (zl4) obj;
                zn1 zn1Var = ng2.a;
                zl4Var.getClass();
                View view = ((bt6) qp2.g0(zl4Var, zn1Var)).a;
                while (view != null) {
                    Object tag = view.getTag(at6Var.g());
                    if (tag != null) {
                        return tag;
                    }
                    Object objX = et2.x(view);
                    view = objX instanceof View ? (View) objX : null;
                }
                return null;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                o61 o61Var = (o61) this.l;
                Throwable th5 = (Throwable) obj;
                if (th5 != null) {
                    o61Var.q.c(new gz1(th5));
                }
                if (o61Var.s.l != es3.r) {
                    ((ry1) o61Var.s.getValue()).close();
                }
                return nm6.a;
            case lo8.a /* 9 */:
                tk6 tk6Var = (tk6) obj;
                return ((i42) this.l).a(new tk6(null, tk6Var.b, tk6Var.c, tk6Var.d, tk6Var.e)).k;
            case lo8.b /* 10 */:
                rd0 rd0Var = (rd0) this.l;
                nm6 nm6Var = nm6.a;
                if (mb2.b.compareAndSet(false, true)) {
                    rd0Var.l(nm6Var);
                }
                return nm6Var;
            case 11:
                vc2 vc2Var = (vc2) this.l;
                zm1 zm1Var = (zm1) obj;
                pl0 pl0VarV = zm1Var.r0().v();
                o82 o82Var = vc2Var.n;
                if (o82Var != null) {
                    o82Var.invoke(pl0VarV, (sc2) zm1Var.r0().m);
                }
                return nm6.a;
            case lo8.c /* 12 */:
                return new dj((w93) this.l, (byte) 3);
            case 13:
                return new dj((fa3) this.l, (byte) 5);
            case 14:
                nb3 nb3Var = (nb3) this.l;
                float f9 = -((Float) obj).floatValue();
                if ((f9 >= 0.0f || nb3Var.c()) && (f9 <= 0.0f || nb3Var.b())) {
                    if (Math.abs(nb3Var.h) > 0.5f) {
                        ul2.c("entered drag with non-zero pending scroll");
                    }
                    nb3Var.d = true;
                    float f10 = nb3Var.h + f9;
                    nb3Var.h = f10;
                    if (Math.abs(f10) > 0.5f) {
                        float f11 = nb3Var.h;
                        int iRound = Math.round(f11);
                        fb3 fb3VarH = ((fb3) nb3Var.f.getValue()).h(iRound, !nb3Var.b);
                        if (fb3VarH == null || (fb3Var2 = nb3Var.c) == null) {
                            fb3Var = fb3VarH;
                        } else {
                            fb3 fb3VarH2 = fb3Var2.h(iRound, true);
                            if (fb3VarH2 != null) {
                                nb3Var.c = fb3VarH2;
                                fb3Var = fb3VarH;
                            } else {
                                fb3Var = null;
                            }
                        }
                        if (fb3Var != null) {
                            nb3Var.g(fb3Var, nb3Var.b, true);
                            nb3Var.w.setValue(nm6.a);
                            nb3Var.k(f11 - nb3Var.h, fb3Var);
                        } else {
                            i63 i63Var = nb3Var.l;
                            if (i63Var != null) {
                                i63Var.k();
                            }
                            nb3Var.k(f11 - nb3Var.h, nb3Var.j());
                        }
                    }
                    if (Math.abs(nb3Var.h) > 0.5f) {
                        f9 -= nb3Var.h;
                        nb3Var.h = 0.0f;
                    }
                    f4 = f9;
                }
                return Float.valueOf(-f4);
            case xb8.e /* 15 */:
                ub5 ub5Var = (ub5) this.l;
                return Boolean.valueOf(ub5Var != null ? ub5Var.c(obj) : true);
            case 16:
                Bundle bundle2 = (Bundle) this.l;
                String str2 = (String) obj;
                str2.getClass();
                return Boolean.valueOf(!bundle2.containsKey(str2));
            case 17:
                Bundle bundle3 = (Bundle) obj;
                lw3 lw3VarM = fo2.m((Context) this.l);
                if (bundle3 != null) {
                    bundle3.setClassLoader(lw3VarM.a.getClassLoader());
                }
                wv3 wv3Var = lw3VarM.b;
                LinkedHashMap linkedHashMap = wv3Var.m;
                if (bundle3 == null) {
                    th = null;
                } else {
                    if (bundle3.containsKey("android-support-nav:controller:navigatorState")) {
                        bundle = bundle3.getBundle("android-support-nav:controller:navigatorState");
                        if (bundle == null) {
                            gs7.c("android-support-nav:controller:navigatorState");
                            throw null;
                        }
                    } else {
                        bundle = null;
                    }
                    wv3Var.d = bundle;
                    wv3Var.e = bundle3.containsKey("android-support-nav:controller:backStack") ? (Bundle[]) et2.z("android-support-nav:controller:backStack", bundle3).toArray(new Bundle[0]) : null;
                    linkedHashMap.clear();
                    if (bundle3.containsKey("android-support-nav:controller:backStackDestIds") && bundle3.containsKey("android-support-nav:controller:backStackIds")) {
                        int[] intArray = bundle3.getIntArray("android-support-nav:controller:backStackDestIds");
                        if (intArray == null) {
                            gs7.c("android-support-nav:controller:backStackDestIds");
                            throw null;
                        }
                        ArrayList<String> stringArrayList = bundle3.getStringArrayList("android-support-nav:controller:backStackIds");
                        if (stringArrayList == null) {
                            gs7.c("android-support-nav:controller:backStackIds");
                            throw null;
                        }
                        int length = intArray.length;
                        int i6 = 0;
                        int i7 = 0;
                        while (i6 < length) {
                            int i8 = i7 + 1;
                            Throwable th6 = th2;
                            wv3Var.l.put(Integer.valueOf(intArray[i6]), !qp2.o(stringArrayList.get(i7), "") ? (String) stringArrayList.get(i7) : th6);
                            i6++;
                            i7 = i8;
                            th2 = th6;
                        }
                    }
                    th = th2;
                    if (bundle3.containsKey("android-support-nav:controller:backStackStates")) {
                        ArrayList<String> stringArrayList2 = bundle3.getStringArrayList("android-support-nav:controller:backStackStates");
                        if (stringArrayList2 == null) {
                            gs7.c("android-support-nav:controller:backStackStates");
                            throw th;
                        }
                        for (String str3 : stringArrayList2) {
                            if (bundle3.containsKey("android-support-nav:controller:backStackStates:" + str3)) {
                                ArrayList arrayListZ = et2.z("android-support-nav:controller:backStackStates:" + str3, bundle3);
                                uw uwVar = new uw(arrayListZ.size());
                                Iterator it = arrayListZ.iterator();
                                while (it.hasNext()) {
                                    uwVar.addLast(new sv3((Bundle) it.next()));
                                }
                                linkedHashMap.put(str3, uwVar);
                            }
                        }
                    }
                }
                if (bundle3 != null) {
                    boolean z6 = bundle3.getBoolean("android-support-nav:controller:deepLinkHandled", false);
                    Boolean boolValueOf = (z6 || !bundle3.getBoolean("android-support-nav:controller:deepLinkHandled", true)) ? Boolean.valueOf(z6) : th;
                    lw3VarM.e = boolValueOf != 0 ? boolValueOf.booleanValue() : false;
                }
                return lw3VarM;
            case 18:
                x14 x14Var = (x14) this.l;
                hq0 hq0Var = (hq0) obj;
                hq0Var.getClass();
                List list = x14Var.b;
                list.getClass();
                hq0Var.b = list;
                return nm6.a;
            case 19:
                ((tx0) this.l).y(obj);
                return nm6.a;
            case 20:
                y05 y05Var = (y05) this.l;
                Throwable th7 = (Throwable) obj;
                CancellationException cancellationExceptionA = lh8.a("Recomposer effect job completed", th7);
                synchronized (y05Var.c) {
                    try {
                        bt2 bt2Var = y05Var.d;
                        if (bt2Var != null) {
                            xy5 xy5Var = y05Var.u;
                            v05 v05Var = v05.l;
                            xy5Var.getClass();
                            xy5Var.j(null, v05Var);
                            bt2Var.a(cancellationExceptionA);
                            y05Var.r = null;
                            bt2Var.j(new gl1(y05Var, th7, (byte) 23));
                        } else {
                            y05Var.e = cancellationExceptionA;
                            xy5 xy5Var2 = y05Var.u;
                            v05 v05Var2 = v05.k;
                            xy5Var2.getClass();
                            xy5Var2.j(null, v05Var2);
                        }
                    } catch (Throwable th8) {
                        throw th8;
                    }
                }
                return nm6.a;
            case 21:
                ub5 ub5Var2 = ((sb5) this.l).m;
                return Boolean.valueOf(ub5Var2 != null ? ub5Var2.c(obj) : true);
            case 22:
                hf5 hf5Var = (hf5) this.l;
                return new c34(hf5Var.d(hf5Var.k, ((c34) obj).a, hf5Var.j));
            case 23:
                sm5.n((um5) obj, ((l75) this.l).a);
                return nm6.a;
            case 24:
                ((List) obj).add((Float) ((ta3) this.l).a());
                return true;
            case 25:
                z72 z72Var = (z72) this.l;
                obj.getClass();
                return z72Var.a();
            case 26:
                rs5 rs5Var = (rs5) this.l;
                dn5 dn5Var = rs5Var.f;
                dn5Var.getClass();
                if (!qp2.o(rs5Var.f, dn5Var)) {
                    ur4.b("Requested a SingleSubscriptionSnapshotFlowManager to manage multiple subscriptions");
                }
                eu3 eu3Var = rs5Var.e;
                Object obj2 = rs5Var.c;
                if (eu3Var != null) {
                    if (obj2 != null) {
                        ur4.b("workingSoleWatchedObject must be null when workingWatchSet is non-null");
                    }
                    eu3Var.a(obj);
                } else if (obj2 == null) {
                    rs5Var.c = obj;
                } else {
                    eu3 eu3Var2 = hd5.a;
                    eu3 eu3Var3 = new eu3();
                    eu3Var3.a(obj2);
                    eu3Var3.a(obj);
                    rs5Var.e = eu3Var3;
                    rs5Var.c = null;
                }
                return nm6.a;
            case 27:
                ew5 ew5Var = (ew5) this.l;
                synchronized (ew5Var.g) {
                    dw5 dw5Var = ew5Var.i;
                    dw5Var.getClass();
                    Object obj3 = dw5Var.b;
                    obj3.getClass();
                    int i9 = dw5Var.d;
                    pt3 pt3Var = dw5Var.c;
                    if (pt3Var == null) {
                        pt3Var = new pt3();
                        dw5Var.c = pt3Var;
                        dw5Var.f.n(obj3, pt3Var);
                    }
                    dw5Var.b(obj, i9, obj3, pt3Var);
                }
                return nm6.a;
            case 28:
                mm mmVar = (mm) obj;
                ((o82) this.l).invoke(mmVar.e.getValue(), t60.M.b.A(mmVar.f));
                return nm6.a;
            default:
                p96 p96Var = (p96) this.l;
                float fFloatValue = ((Float) obj).floatValue();
                di4 di4Var = p96Var.a;
                float fG = di4Var.g() + fFloatValue;
                di4 di4Var2 = p96Var.b;
                if (fG > di4Var2.g()) {
                    fFloatValue = di4Var2.g() - di4Var.g();
                } else if (fG < 0.0f) {
                    fFloatValue = -di4Var.g();
                }
                di4Var.h(di4Var.g() + fFloatValue);
                return Float.valueOf(fFloatValue);
        }
    }
}
