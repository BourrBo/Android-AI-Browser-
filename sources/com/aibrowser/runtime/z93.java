package com.aibrowser.runtime;

import android.os.Build;
import android.view.View;
import com.google.ai.edge.litertlm.R;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class z93 implements p82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object o;

    public /* synthetic */ z93(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.k = b;
        this.l = obj;
        this.m = obj2;
        this.n = obj3;
        this.o = obj4;
    }

    @Override // com.aibrowser.runtime.p82
    public final Object f(Object obj, Object obj2, Object obj3) {
        ka3 ka3Var;
        lq3 lq3VarY0;
        Object obj4;
        Object objJ;
        byte b = this.k;
        wz7 wz7Var = dx0.a;
        Object obj5 = this.o;
        Object obj6 = this.n;
        Object obj7 = this.m;
        Object obj8 = this.l;
        switch (b) {
            case 0:
                ka3 ka3Var2 = (ka3) obj8;
                lq3 lq3Var = (lq3) obj7;
                ba3 ba3Var = (ba3) obj6;
                ku3 ku3Var = (ku3) obj5;
                rb5 rb5Var = (rb5) obj;
                z92 z92Var = (z92) obj2;
                ((Integer) obj3).getClass();
                Object objK = z92Var.K();
                if (objK == wz7Var) {
                    objK = new x93(rb5Var, new f21(ku3Var, (byte) 1));
                    z92Var.g0(objK);
                }
                x93 x93Var = (x93) objK;
                Object objK2 = z92Var.K();
                if (objK2 == wz7Var) {
                    gm2 gm2Var = new gm2();
                    gm2Var.k = x93Var;
                    pt3 pt3Var = u14.a;
                    gm2Var.l = new pt3();
                    objK2 = new e16(gm2Var);
                    z92Var.g0(objK2);
                }
                e16 e16Var = (e16) objK2;
                if (ka3Var2 != null) {
                    z92Var.W(1743490539);
                    z92Var.W(887527095);
                    String str = Build.FINGERPRINT;
                    if (str == null || !str.equals("robolectric")) {
                        z92Var.W(1345729441);
                        View view = (View) z92Var.j(ie.f);
                        boolean zF = z92Var.f(view);
                        Object objK3 = z92Var.K();
                        if (zF || objK3 == wz7Var) {
                            Object tag = view.getTag(R.id.compose_prefetch_scheduler);
                            ts4 xhVar = tag instanceof ts4 ? (ts4) tag : null;
                            if (xhVar == null) {
                                xhVar = new xh(view);
                                view.setTag(R.id.compose_prefetch_scheduler, xhVar);
                            }
                            objK3 = xhVar;
                            z92Var.g0(objK3);
                        }
                        obj4 = (ts4) objK3;
                        z92Var.p(false);
                    } else {
                        z92Var.W(1345548711);
                        Object objK4 = z92Var.K();
                        if (objK4 == wz7Var) {
                            objK4 = new us4();
                            z92Var.g0(objK4);
                        }
                        obj4 = (us4) objK4;
                        z92Var.p(false);
                    }
                    Object obj9 = obj4;
                    z92Var.p(false);
                    Object[] objArr = {ka3Var2, x93Var, e16Var, obj9};
                    boolean zF2 = z92Var.f(ka3Var2) | z92Var.h(x93Var) | z92Var.h(e16Var) | z92Var.h(obj9);
                    Object objK5 = z92Var.K();
                    if (zF2 || objK5 == wz7Var) {
                        ka3Var = ka3Var2;
                        objK5 = new d21(ka3Var, x93Var, e16Var, obj9, (byte) 2);
                        z92Var.g0(objK5);
                    } else {
                        ka3Var = ka3Var2;
                    }
                    rl3.h(objArr, (k82) objK5, z92Var);
                    z92Var.p(false);
                } else {
                    ka3Var = ka3Var2;
                    z92Var.W(1744076749);
                    z92Var.p(false);
                }
                int i = la3.a;
                if (ka3Var != null && (lq3VarY0 = lq3Var.y0(new eh6(ka3Var))) != null) {
                    lq3Var = lq3VarY0;
                }
                boolean zF3 = z92Var.f(x93Var) | z92Var.f(ba3Var);
                Object objK6 = z92Var.K();
                if (zF3 || objK6 == wz7Var) {
                    objK6 = new k70(x93Var, ba3Var, (byte) 6);
                    z92Var.g0(objK6);
                }
                y75.k(e16Var, lq3Var, (o82) objK6, z92Var, 8);
                return nm6.a;
            default:
                final lw5 lw5Var = (lw5) obj8;
                final uc3 uc3Var = (uc3) obj7;
                final bb6 bb6Var = (bb6) obj6;
                final k34 k34Var = (k34) obj5;
                lq3 lq3Var2 = (lq3) obj;
                z92 z92Var2 = (z92) obj2;
                ((Integer) obj3).getClass();
                z92Var2.W(-84507373);
                boolean zBooleanValue = ((Boolean) z92Var2.j(ay0.y)).booleanValue();
                boolean zG = z92Var2.g(zBooleanValue);
                Object objK7 = z92Var2.K();
                if (zG || objK7 == wz7Var) {
                    objK7 = new d41(zBooleanValue);
                    z92Var2.g0(objK7);
                }
                final d41 d41Var = (d41) objK7;
                boolean z = lw5Var.a != 16;
                if (((hc3) ((hv6) z92Var2.j(ay0.u))).a() && uc3Var.b() && zb6.d(bb6Var.b) && z) {
                    z92Var2.W(-707487962);
                    an anVar = bb6Var.a;
                    zb6 zb6Var = new zb6(bb6Var.b);
                    boolean zH = z92Var2.h(d41Var);
                    Object objK8 = z92Var2.K();
                    if (zH || objK8 == wz7Var) {
                        objK8 = new sc((byte) 17, null, d41Var);
                        z92Var2.g0(objK8);
                    }
                    rl3.j(anVar, zb6Var, (o82) objK8, z92Var2);
                    boolean zH2 = z92Var2.h(d41Var) | z92Var2.h(k34Var) | z92Var2.f(bb6Var) | z92Var2.h(uc3Var) | z92Var2.f(lw5Var);
                    Object objK9 = z92Var2.K();
                    if (zH2 || objK9 == wz7Var) {
                        k82 k82Var = new k82() { // from class: com.aibrowser.runtime.s76
                            @Override // com.aibrowser.runtime.k82
                            public final Object A(Object obj10) {
                                k63 k63Var = (k63) obj10;
                                k63Var.b();
                                float fG = d41Var.c.g();
                                if (fG != 0.0f) {
                                    long j = bb6Var.b;
                                    int i2 = zb6.c;
                                    int i3 = k34Var.i((int) (j >> 32));
                                    qb6 qb6VarD = uc3Var.d();
                                    c15 c15VarC = qb6VarD != null ? qb6VarD.a.c(i3) : new c15(0.0f, 0.0f, 0.0f, 0.0f);
                                    float fFloor = (float) Math.floor(k63Var.m0(2.0f));
                                    float f = fFloor < 1.0f ? 1.0f : fFloor;
                                    float f2 = f / 2.0f;
                                    float f3 = c15VarC.a + f2;
                                    float fIntBitsToFloat = Float.intBitsToFloat((int) (k63Var.k.h() >> 32)) - f2;
                                    if (f3 > fIntBitsToFloat) {
                                        f3 = fIntBitsToFloat;
                                    }
                                    if (f3 >= f2) {
                                        f2 = f3;
                                    }
                                    float fFloor2 = ((int) f) % 2 == 1 ? ((float) Math.floor(f2)) + 0.5f : (float) Math.rint(f2);
                                    zm1.l0(k63Var, lw5Var, (((long) Float.floatToRawIntBits(fFloor2)) << 32) | (((long) Float.floatToRawIntBits(c15VarC.b)) & 4294967295L), (((long) Float.floatToRawIntBits(fFloor2)) << 32) | (((long) Float.floatToRawIntBits(c15VarC.d)) & 4294967295L), f, fG);
                                }
                                return nm6.a;
                            }
                        };
                        z92Var2.g0(k82Var);
                        objK9 = k82Var;
                    }
                    objJ = qp2.J(lq3Var2, (k82) objK9);
                    z92Var2.p(false);
                } else {
                    z92Var2.W(-705473241);
                    z92Var2.p(false);
                    objJ = iq3.k;
                }
                z92Var2.p(false);
                return objJ;
        }
    }
}
