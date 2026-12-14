package com.aibrowser.runtime;

import com.google.ai.edge.litertlm.R;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class o8 implements p82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;

    public /* synthetic */ o8(Object obj, byte b) {
        this.k = b;
        this.l = obj;
    }

    @Override // com.aibrowser.runtime.p82
    public final Object f(Object obj, Object obj2, Object obj3) {
        byte b = this.k;
        xx0 xx0Var = i63.c0;
        nm6 nm6Var = nm6.a;
        Object obj4 = this.l;
        switch (b) {
            case 0:
                z92 z92Var = (z92) obj2;
                int iIntValue = ((Number) obj3).intValue();
                ((ht0) obj).getClass();
                if (z92Var.N(iIntValue & 1, (iIntValue & 17) != 16)) {
                    lq3 lq3VarW = ds3.W(iq3.k, 12.0f);
                    x7 x7Var = (x7) obj4;
                    gt0 gt0VarA = et0.a(ds3.c, lr0.x, z92Var, 0);
                    int iHashCode = Long.hashCode(z92Var.T);
                    zl4 zl4VarL = z92Var.l();
                    lq3 lq3VarD0 = he.d0(z92Var, lq3VarW);
                    xw0.c.getClass();
                    z92Var.Z();
                    if (z92Var.S) {
                        z92Var.k(xx0Var);
                    } else {
                        z92Var.j0();
                    }
                    qu2.M(wz7.p, z92Var, gt0VarA);
                    qu2.M(wz7.o, z92Var, zl4VarL);
                    qu2.M(wz7.q, z92Var, Integer.valueOf(iHashCode));
                    qu2.F(z92Var);
                    qu2.M(wz7.n, z92Var, lq3VarD0);
                    mb6.b(ao2.B(x7Var.a == t9.l ? R.string.ai_chat_user : R.string.ai_chat_assistant, z92Var), null, ((us0) z92Var.j(ws0.a)).a, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var.j(bl6.a)).n, z92Var, 0, 0, 131066);
                    String str = x7Var.b;
                    if (str.length() == 0) {
                        str = "…";
                    }
                    mb6.b(str, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var, 0, 0, 262142);
                    z92Var.p(true);
                } else {
                    z92Var.Q();
                }
                return nm6Var;
            case 1:
                long j = ((ps0) obj).a;
                z92 z92Var2 = (z92) obj2;
                int iIntValue2 = ((Number) obj3).intValue();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= z92Var2.e(j) ? 4 : 2;
                }
                if (z92Var2.N(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    qb1.b(((u66) obj4).c, j, z92Var2, (iIntValue2 << 3) & 112);
                } else {
                    z92Var2.Q();
                }
                return nm6Var;
            case 2:
                z92 z92Var3 = (z92) obj2;
                int iIntValue3 = ((Number) obj3).intValue();
                ((ht0) obj).getClass();
                if (z92Var3.N(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    iq3 iq3Var = iq3.k;
                    lq3 lq3VarX = ds3.X(iq3Var, 16.0f, 14.0f);
                    yf2 yf2Var = (yf2) obj4;
                    gt0 gt0VarA2 = et0.a(ds3.c, lr0.x, z92Var3, 0);
                    int iHashCode2 = Long.hashCode(z92Var3.T);
                    zl4 zl4VarL2 = z92Var3.l();
                    lq3 lq3VarD1 = he.d0(z92Var3, lq3VarX);
                    xw0.c.getClass();
                    z92Var3.Z();
                    if (z92Var3.S) {
                        z92Var3.k(xx0Var);
                    } else {
                        z92Var3.j0();
                    }
                    qu2.M(wz7.p, z92Var3, gt0VarA2);
                    qu2.M(wz7.o, z92Var3, zl4VarL2);
                    qu2.M(wz7.q, z92Var3, Integer.valueOf(iHashCode2));
                    qu2.F(z92Var3);
                    qu2.M(wz7.n, z92Var3, lq3VarD1);
                    String str2 = yf2Var.b;
                    long j2 = ((us0) z92Var3.j(ws0.a)).a;
                    zn1 zn1Var = bl6.a;
                    mb6.b(str2, null, j2, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var3.j(zn1Var)).g, z92Var3, 0, 0, 131066);
                    mb6.b(yf2Var.a, ds3.Z(iq3Var, 0.0f, 6.0f, 0.0f, 0.0f, 13), 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var3.j(zn1Var)).m, z92Var3, 48, 0, 131068);
                    z92Var3.p(true);
                } else {
                    z92Var3.Q();
                }
                return nm6Var;
            case 3:
                z92 z92Var4 = (z92) obj2;
                int iIntValue4 = ((Number) obj3).intValue();
                ((ma5) obj).getClass();
                if (z92Var4.N(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    mb6.b(ao2.B(((Boolean) ((ku3) obj4).getValue()).booleanValue() ? R.string.password_hide : R.string.password_show, z92Var4), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var4, 0, 0, 262142);
                } else {
                    z92Var4.Q();
                }
                return nm6Var;
            case 4:
                z92 z92Var5 = (z92) obj2;
                int iIntValue5 = ((Number) obj3).intValue();
                ((ma5) obj).getClass();
                if (z92Var5.N(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                    mb6.b(ao2.C(R.string.pdf_match_page, new Object[]{Integer.valueOf(((il4) obj4).a + 1)}, z92Var5), null, 0L, 0L, null, 0L, null, 0L, 0, false, 1, 0, null, z92Var5, 0, 24576, 245758);
                } else {
                    z92Var5.Q();
                }
                return nm6Var;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                ef6 ef6Var = (ef6) obj;
                z92 z92Var6 = (z92) obj2;
                int iIntValue6 = ((Number) obj3).intValue();
                if ((iIntValue6 & 6) == 0) {
                    iIntValue6 |= (iIntValue6 & 8) == 0 ? z92Var6.f(ef6Var) : z92Var6.h(ef6Var) ? 4 : 2;
                }
                if (z92Var6.N(iIntValue6 & 1, (iIntValue6 & 19) != 18)) {
                    cf6.a(ef6Var, null, 0.0f, null, 0L, 0L, ds3.e0(-999924215, new s8((String) obj4, (byte) 1), z92Var6), z92Var6, (iIntValue6 & 14) | 805306368);
                } else {
                    z92Var6.Q();
                }
                return nm6Var;
            default:
                lq3 lq3Var = (lq3) obj;
                z92 z92Var7 = (z92) obj2;
                ((Number) obj3).intValue();
                z92Var7.W(-1498516085);
                qx5 qx5VarA = vp2.A(qr3.l, z92Var7);
                qx5 qx5VarA2 = vp2.A(qr3.n, z92Var7);
                pg6 pg6Var = (pg6) obj4;
                ji6 ji6Var = t60.M;
                g83 g83Var = pg6Var.a;
                hi4 hi4Var = pg6Var.d;
                boolean zBooleanValue = ((Boolean) g83Var.g()).booleanValue();
                z92Var7.W(-1553362193);
                float f = zBooleanValue ? 1.0f : 0.8f;
                z92Var7.p(false);
                Float fValueOf = Float.valueOf(f);
                boolean zBooleanValue2 = ((Boolean) hi4Var.getValue()).booleanValue();
                z92Var7.W(-1553362193);
                float f2 = zBooleanValue2 ? 1.0f : 0.8f;
                z92Var7.p(false);
                Float fValueOf2 = Float.valueOf(f2);
                pg6Var.f();
                z92Var7.W(386845748);
                z92Var7.p(false);
                mg6 mg6VarW = he.w(pg6Var, fValueOf, fValueOf2, qx5VarA, ji6Var, z92Var7, 196608);
                boolean zBooleanValue3 = ((Boolean) pg6Var.a.g()).booleanValue();
                z92Var7.W(2073045083);
                float f3 = zBooleanValue3 ? 1.0f : 0.0f;
                z92Var7.p(false);
                Float fValueOf3 = Float.valueOf(f3);
                boolean zBooleanValue4 = ((Boolean) hi4Var.getValue()).booleanValue();
                z92Var7.W(2073045083);
                float f4 = zBooleanValue4 ? 1.0f : 0.0f;
                z92Var7.p(false);
                Float fValueOf4 = Float.valueOf(f4);
                pg6Var.f();
                z92Var7.W(-281714272);
                z92Var7.p(false);
                lq3 lq3VarG = y75.G(lq3Var, ((Number) mg6VarW.t.getValue()).floatValue(), ((Number) mg6VarW.t.getValue()).floatValue(), ((Number) he.w(pg6Var, fValueOf3, fValueOf4, qx5VarA2, ji6Var, z92Var7, 196608).t.getValue()).floatValue(), 0.0f, null, 131064);
                z92Var7.p(false);
                return lq3VarG;
        }
    }
}
