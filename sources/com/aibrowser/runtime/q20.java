package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class q20 implements k82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;

    public /* synthetic */ q20(od3 od3Var, wd3 wd3Var, k82 k82Var) {
        this.k = (byte) 3;
        this.m = od3Var;
        this.n = wd3Var;
        this.l = k82Var;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) throws Throwable {
        byte b = this.k;
        byte b2 = 1;
        byte b3 = 0;
        nm6 nm6Var = nm6.a;
        Object obj2 = this.n;
        Object obj3 = this.m;
        Object obj4 = this.l;
        switch (b) {
            case 0:
                k82 k82Var = (k82) obj4;
                ku3 ku3Var = (ku3) obj2;
                bb6 bb6Var = (bb6) obj;
                ((ku3) obj3).setValue(bb6Var);
                boolean zO = qp2.o((String) ku3Var.getValue(), bb6Var.a.l);
                an anVar = bb6Var.a;
                ku3Var.setValue(anVar.l);
                if (!zO) {
                    k82Var.A(anVar.l);
                }
                return nm6Var;
            case 1:
                uc3 uc3Var = (uc3) obj4;
                bb6 bb6Var2 = (bb6) obj3;
                k34 k34Var = (k34) obj2;
                zm1 zm1Var = (zm1) obj;
                qb6 qb6VarD = uc3Var.d();
                if (qb6VarD != null) {
                    pl0 pl0VarV = zm1Var.r0().v();
                    long j = ((zb6) uc3Var.A.getValue()).a;
                    long j2 = ((zb6) uc3Var.B.getValue()).a;
                    pb6 pb6Var = qb6VarD.a;
                    zg zgVar = uc3Var.y;
                    long j3 = uc3Var.z;
                    if (!zb6.d(j)) {
                        zgVar.g(j3);
                        int i = k34Var.i(zb6.g(j));
                        int i2 = k34Var.i(zb6.f(j));
                        if (i != i2) {
                            pl0VarV.r(pb6Var.j(i, i2), zgVar);
                        }
                    } else if (!zb6.d(j2)) {
                        long jB = pb6Var.a.b.b();
                        ps0 ps0Var = jB != 16 ? new ps0(jB) : null;
                        long j4 = ps0Var != null ? ps0Var.a : ps0.b;
                        zgVar.g(ps0.b(ps0.c(j4) * 0.2f, j4));
                        int i3 = k34Var.i(zb6.g(j2));
                        int i4 = k34Var.i(zb6.f(j2));
                        if (i3 != i4) {
                            pl0VarV.r(pb6Var.j(i3, i4), zgVar);
                        }
                    } else if (!zb6.d(bb6Var2.b)) {
                        zgVar.g(j3);
                        long j5 = bb6Var2.b;
                        int i5 = k34Var.i(zb6.g(j5));
                        int i6 = k34Var.i(zb6.f(j5));
                        if (i5 != i6) {
                            pl0VarV.r(pb6Var.j(i5, i6), zgVar);
                        }
                    }
                    ao2.u(pl0VarV, pb6Var);
                }
                return nm6Var;
            case 2:
                ku3 ku3Var2 = (ku3) obj3;
                ArrayList arrayList = (ArrayList) obj4;
                List list = (List) obj2;
                tm4 tm4Var = (tm4) obj;
                tm4Var.k = true;
                int size = arrayList.size();
                for (int i7 = 0; i7 < size; i7++) {
                    ((gb3) arrayList.get(i7)).l(tm4Var);
                }
                int size2 = list.size();
                for (int i8 = 0; i8 < size2; i8++) {
                    ((gb3) list.get(i8)).l(tm4Var);
                }
                tm4Var.k = false;
                ku3Var2.getValue();
                return nm6Var;
            case 3:
                od3 od3Var = (od3) obj3;
                final wd3 wd3Var = (wd3) obj2;
                final k82 k82Var2 = (k82) obj4;
                final m15 m15Var = new m15();
                ld3 ld3Var = new ld3() { // from class: com.aibrowser.runtime.id3
                    @Override // com.aibrowser.runtime.ld3
                    public final void b(od3 od3Var2, bd3 bd3Var) {
                        int i9 = kd3.a[bd3Var.ordinal()];
                        m15 m15Var2 = m15Var;
                        if (i9 == 1) {
                            m15Var2.k = k82Var2.A(wd3Var);
                        } else {
                            if (i9 != 2) {
                                return;
                            }
                            xd3 xd3Var = (xd3) m15Var2.k;
                            if (xd3Var != null) {
                                xd3Var.a();
                            }
                            m15Var2.k = null;
                        }
                    }
                };
                od3Var.m().a(ld3Var);
                return new jd3(od3Var, ld3Var, m15Var, b3);
            case 4:
                se4 se4Var = (se4) obj3;
                ab abVar = (ab) obj2;
                k63 k63Var = (k63) obj;
                long j6 = ((kt5) ((m86) obj4).get()).a;
                float fIntBitsToFloat = Float.intBitsToFloat((int) (j6 >> 32));
                if (fIntBitsToFloat > 0.0f) {
                    float fM0 = k63Var.m0(4.0f);
                    rl0 rl0Var = k63Var.k;
                    float fM1 = k63Var.m0(se4Var.d(k63Var.getLayoutDirection()));
                    float fA = abVar.a(rl3.U(fIntBitsToFloat), rl3.U((Float.intBitsToFloat((int) (rl0Var.h() >> 32)) - fM1) - k63Var.m0(se4Var.b(k63Var.getLayoutDirection()))), k63Var.getLayoutDirection()) + fM1;
                    float f = fIntBitsToFloat / 2.0f;
                    float f2 = fA + f;
                    float f3 = (f2 - f) - fM0;
                    float f4 = f3 < 0.0f ? 0.0f : f3;
                    float f5 = f2 + f + fM0;
                    float fIntBitsToFloat2 = Float.intBitsToFloat((int) (rl0Var.h() >> 32));
                    float f6 = f5 > fIntBitsToFloat2 ? fIntBitsToFloat2 : f5;
                    float fIntBitsToFloat3 = Float.intBitsToFloat((int) (j6 & 4294967295L));
                    float f7 = (-fIntBitsToFloat3) / 2.0f;
                    float f8 = fIntBitsToFloat3 / 2.0f;
                    kr krVar = rl0Var.l;
                    long jZ = krVar.z();
                    krVar.v().e();
                    try {
                        ((kr) ((d45) krVar.l).l).v().m(f4, f7, f6, f8, 0);
                        k63Var.b();
                    } finally {
                        ps4.u(krVar, jZ);
                    }
                } else {
                    k63Var.b();
                }
                return nm6Var;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                sb5 sb5Var = (sb5) obj4;
                xb5 xb5Var = (xb5) obj2;
                du3 du3Var = sb5Var.l;
                if (du3Var.b(obj3)) {
                    zu3.h("Key ", obj3, " was used multiple times ");
                    return null;
                }
                sb5Var.k.remove(obj3);
                du3Var.n(obj3, xb5Var);
                return new jd3(sb5Var, obj3, xb5Var, b2);
            default:
                tv0 tv0Var = (tv0) obj2;
                Throwable th = (Throwable) obj;
                ((b6) obj4).A(th);
                rd0 rd0Var = (rd0) ((u51) obj3).m;
                rd0Var.g(th, false);
                while (true) {
                    Object objA = rn0.a(rd0Var.f());
                    if (objA == null) {
                        return nm6Var;
                    }
                    tv0Var.invoke(objA, th);
                }
                break;
        }
    }

    public /* synthetic */ q20(ku3 ku3Var, ArrayList arrayList, List list, boolean z) {
        this.k = (byte) 2;
        this.m = ku3Var;
        this.l = arrayList;
        this.n = list;
    }

    public /* synthetic */ q20(Object obj, Object obj2, Object obj3, byte b) {
        this.k = b;
        this.l = obj;
        this.m = obj2;
        this.n = obj3;
    }
}
