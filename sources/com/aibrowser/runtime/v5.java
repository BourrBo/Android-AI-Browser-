package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class v5 implements p82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;

    public /* synthetic */ v5(Object obj, byte b) {
        this.k = b;
        this.l = obj;
    }

    @Override // com.aibrowser.runtime.p82
    public final Object f(Object obj, Object obj2, Object obj3) {
        x5 x5Var;
        byte b = this.k;
        boolean z = false;
        nm6 nm6Var = nm6.a;
        Object obj4 = this.l;
        switch (b) {
            case 0:
                mv0 mv0Var = (mv0) obj4;
                m70 m70Var = (m70) obj;
                z92 z92Var = (z92) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                m70Var.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= z92Var.f(m70Var) ? 4 : 2;
                }
                if (z92Var.N(iIntValue & 1, (iIntValue & 19) != 18)) {
                    int iU = rl3.U(m70Var.a());
                    wc1 wc1Var = m70Var.a;
                    long j = m70Var.b;
                    int iU2 = rl3.U(tz0.c(j) ? wc1Var.S(tz0.g(j)) : Float.POSITIVE_INFINITY);
                    boolean zD = z92Var.d(iU) | z92Var.d(iU2);
                    Object objK = z92Var.K();
                    if (zD || objK == dx0.a) {
                        if (iU < 600) {
                            x5Var = x5.k;
                        } else {
                            x5Var = iU < 840 ? x5.l : x5.m;
                        }
                        objK = new y5(x5Var, iU2 < 480);
                        z92Var.g0(objK);
                    }
                    mv0Var.f((y5) objK, z92Var, 0);
                } else {
                    z92Var.Q();
                }
                return nm6Var;
            case 1:
                q21 q21Var = (q21) obj4;
                int iIntValue2 = ((Integer) obj).intValue();
                int iIntValue3 = ((Integer) obj2).intValue();
                boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                if (!zBooleanValue) {
                    iIntValue2 = q21Var.F.e(iIntValue2);
                }
                if (!zBooleanValue) {
                    iIntValue3 = q21Var.F.e(iIntValue3);
                }
                if (q21Var.D) {
                    long j2 = q21Var.B.b;
                    int i = zb6.c;
                    if (iIntValue2 != ((int) (j2 >> 32)) || iIntValue3 != ((int) (j2 & 4294967295L))) {
                        int iMin = Math.min(iIntValue2, iIntValue3);
                        md2 md2Var = md2.k;
                        if (iMin < 0 || Math.max(iIntValue2, iIntValue3) > q21Var.B.a.l.length()) {
                            y96 y96Var = q21Var.G;
                            y96Var.u(false);
                            y96Var.r(md2Var);
                        } else {
                            if (zBooleanValue || iIntValue2 == iIntValue3) {
                                y96 y96Var2 = q21Var.G;
                                y96Var2.u(false);
                                y96Var2.r(md2Var);
                            } else {
                                q21Var.G.e(true);
                            }
                            q21Var.C.v.A(new bb6(q21Var.B.a, fo2.d(iIntValue2, iIntValue3), (zb6) null));
                            z = true;
                        }
                    }
                }
                return Boolean.valueOf(z);
            case 2:
                u51 u51Var = (u51) obj4;
                int iIntValue4 = ((Integer) obj).intValue();
                String str = (String) obj2;
                dx3 dx3Var = (dx3) obj3;
                str.getClass();
                dx3Var.getClass();
                int iOrdinal = (((dx3Var instanceof hs0) || ((zz2) u51Var.k).d().k(iIntValue4)) ? da5.l : da5.k).ordinal();
                if (iOrdinal == 0) {
                    u51Var.m = ps4.l((String) u51Var.m, "/", ps4.l("{", str, "}"));
                } else {
                    if (iOrdinal != 1) {
                        lw.q();
                        return null;
                    }
                    u51Var.l(str, "{" + str + "}");
                }
                return nm6Var;
            default:
                ((zm5) obj4).e();
                return nm6Var;
        }
    }
}
