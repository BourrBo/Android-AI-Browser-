package com.aibrowser.runtime;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class el {
    public static final qx5 a = b91.R(0.0f, 0.0f, null, 7);

    static {
        Map map = rt6.a;
        Float.floatToRawIntBits(1.0f);
        Float.floatToRawIntBits(1.0f);
        Float.floatToRawIntBits(1.0f);
        Float.floatToRawIntBits(1.0f);
    }

    public static final uy5 a(Object obj, ji6 ji6Var, nm nmVar, Float f, String str, z92 z92Var, int i, int i2) {
        if ((i2 & 8) != 0) {
            f = null;
        }
        Object objK = z92Var.K();
        Object obj2 = dx0.a;
        if (objK == obj2) {
            objK = ip2.A(null);
            z92Var.g0(objK);
        }
        ku3 ku3Var = (ku3) objK;
        Object objK2 = z92Var.K();
        if (objK2 == obj2) {
            objK2 = new al(obj, ji6Var, f);
            z92Var.g0(objK2);
        }
        al alVar = (al) objK2;
        Object objE = ip2.E(null, z92Var);
        if (f != null && (nmVar instanceof qx5)) {
            qx5 qx5Var = (qx5) nmVar;
            if (!qp2.o(qx5Var.c, f)) {
                nmVar = new qx5(qx5Var.a, qx5Var.b, f);
            }
        }
        Object objE2 = ip2.E(nmVar, z92Var);
        Object objK3 = z92Var.K();
        if (objK3 == obj2) {
            objK3 = qp2.h(-1, 6, null);
            z92Var.g0(objK3);
        }
        Object obj3 = (en0) objK3;
        boolean zH = z92Var.h(obj3) | z92Var.h(obj);
        Object objK4 = z92Var.K();
        if (zH || objK4 == obj2) {
            objK4 = new bl(obj3, obj, (byte) 0);
            z92Var.g0(objK4);
        }
        rl3.n((z72) objK4, z92Var);
        boolean zH2 = z92Var.h(obj3) | z92Var.h(alVar) | z92Var.f(objE2) | z92Var.f(objE);
        Object objK5 = z92Var.K();
        if (zH2 || objK5 == obj2) {
            Object dlVar = new dl(obj3, alVar, objE2, objE, null, (byte) 0);
            z92Var.g0(dlVar);
            objK5 = dlVar;
        }
        rl3.i((o82) objK5, z92Var, obj3);
        uy5 uy5Var = (uy5) ku3Var.getValue();
        return uy5Var == null ? alVar.c : uy5Var;
    }
}
