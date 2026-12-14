package com.aibrowser.runtime;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class xk5 implements k82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ rl5 l;

    public /* synthetic */ xk5(rl5 rl5Var, byte b) {
        this.k = b;
        this.l = rl5Var;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        pk5 pk5Var;
        pk5 pk5Var2;
        qk5 qk5VarJ;
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        rl5 rl5Var = this.l;
        switch (b) {
            case 0:
                return new ze(rl5Var, (byte) 13);
            case 1:
                if (rl5Var.k.a().b(((Long) obj).longValue())) {
                    rl5Var.m();
                    rl5Var.p(null);
                }
                return nm6Var;
            case 2:
                long jLongValue = ((Long) obj).longValue();
                qk5 qk5VarJ2 = rl5Var.j();
                if (qk5VarJ2 != null && (pk5Var2 = qk5VarJ2.a) != null && jLongValue == pk5Var2.c) {
                    rl5Var.x.setValue(null);
                }
                qk5 qk5VarJ3 = rl5Var.j();
                if (qk5VarJ3 != null && (pk5Var = qk5VarJ3.b) != null && jLongValue == pk5Var.c) {
                    rl5Var.y.setValue(null);
                }
                if (rl5Var.k.a().b(jLongValue)) {
                    rl5Var.u();
                }
                fa3 fa3Var = (fa3) rl5Var.F.g(jLongValue);
                if (fa3Var != null) {
                    fa3Var.b();
                }
                return nm6Var;
            case 3:
                o53 o53Var = (o53) obj;
                c15 c15Var = (c15) rl5Var.t.getValue();
                if (c15Var == null) {
                    return null;
                }
                o53 o53Var2 = rl5Var.v;
                if (o53Var2 != null) {
                    return rl3.a0(c15Var, o53Var2, o53Var);
                }
                ul2.d("Required value was null.");
                bv1.t();
                return null;
            case 4:
                o53 o53Var3 = (o53) obj;
                cm5 cm5Var = rl5Var.k;
                rl5Var.v = o53Var3;
                if (o53Var3 != null && o53Var3.s() && (qk5VarJ = rl5Var.j()) != null && cm5Var.a().e == 0) {
                    ArrayList arrayListF = cm5Var.f(rl5Var.n());
                    if (!arrayListF.isEmpty()) {
                        cm5Var.k.setValue(au7.a(qk5VarJ, arrayListF, new uc5((byte) 23), new tc5((byte) 5), new js3(qk5VarJ, (byte) 1)));
                    }
                    o32.a(rl5Var.r);
                }
                if (((Boolean) rl5Var.s.getValue()).booleanValue() && rl5Var.j() != null) {
                    c34 c34Var = o53Var3 != null ? new c34(o53Var3.e(0L)) : null;
                    if (!qp2.o(rl5Var.u, c34Var)) {
                        rl5Var.u = c34Var;
                        rl5Var.s();
                        rl5Var.u();
                    }
                }
                return nm6Var;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                hi4 hi4Var = rl5Var.s;
                s32 s32Var = (s32) obj;
                if (!s32Var.a() && ((Boolean) hi4Var.getValue()).booleanValue()) {
                    rl5Var.m();
                }
                hi4Var.setValue(Boolean.valueOf(s32Var.a()));
                return nm6Var;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                rl5Var.o(((Boolean) obj).booleanValue());
                return nm6Var;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                rl5Var.p((qk5) obj);
                return nm6Var;
            default:
                if (rl5Var.k.a().b(((Long) obj).longValue())) {
                    rl5Var.w.setValue(nm6Var);
                    rl5Var.s();
                    rl5Var.u();
                }
                return nm6Var;
        }
    }
}
