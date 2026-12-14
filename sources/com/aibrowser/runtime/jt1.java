package com.aibrowser.runtime;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class jt1 {
    public static final ji6 a = new ji6(fl.q, fl.r);
    public static final qx5 b = b91.R(0.0f, 400.0f, null, 5);
    public static final qx5 c = b91.R(0.0f, 400.0f, null, 5);
    public static final qx5 d;
    public static final qx5 e;

    static {
        Map map = rt6.a;
        d = b91.R(0.0f, 400.0f, new vn2(4294967297L), 1);
        e = b91.R(0.0f, 400.0f, new eo2(4294967297L), 1);
    }

    public static final void a(pg6 pg6Var, z72 z72Var, z92 z92Var, int i) {
        int i2;
        z92Var.X(-1186853286);
        if ((i & 6) == 0) {
            i2 = (z92Var.f(pg6Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= z92Var.h(z72Var) ? 32 : 16;
        }
        if (z92Var.N(i2 & 1, (i2 & 19) != 18)) {
            hi4 hi4Var = pg6Var.e;
            hi4 hi4Var2 = pg6Var.d;
            boolean z = hi4Var.getValue() != null;
            if (qp2.o(pg6Var.a.g(), hi4Var2.getValue()) && !z) {
                z72Var.a();
            }
            Object objK = z92Var.K();
            wz7 wz7Var = dx0.a;
            Object obj = objK;
            if (objK == wz7Var) {
                boolean[] zArr = {z};
                z92Var.g0(zArr);
                obj = zArr;
            }
            boolean[] zArr2 = (boolean[]) obj;
            Object objK2 = z92Var.K();
            if (objK2 == wz7Var) {
                objK2 = new Object[1];
                z92Var.g0(objK2);
            }
            Object[] objArr = (Object[]) objK2;
            if (!qp2.o(objArr[0], hi4Var2.getValue())) {
                if (!z && !zArr2[0]) {
                    z72Var.a();
                }
                objArr[0] = hi4Var2.getValue();
            }
            zArr2[0] = z;
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new at1(pg6Var, z72Var, i);
        }
    }

    public static pt1 b(qx5 qx5Var, v30 v30Var) {
        x30 x30Var;
        if (v30Var.equals(lr0.x)) {
            x30Var = lr0.o;
        } else {
            x30Var = v30Var.equals(lr0.z) ? lr0.q : lr0.p;
        }
        return c(qx5Var, x30Var, new ft1(1, (byte) 4));
    }

    public static final pt1 c(qx5 qx5Var, bb bbVar, k82 k82Var) {
        return new pt1(new qg6((dx1) null, (zt5) null, new bn0(bbVar, k82Var, qx5Var, true), (ed5) null, (LinkedHashMap) null, 123));
    }

    public static pt1 d(mz1 mz1Var, int i) {
        if ((i & 1) != 0) {
            mz1Var = b91.R(0.0f, 400.0f, null, 5);
        }
        return new pt1(new qg6(new dx1(0.0f, mz1Var), (zt5) null, (bn0) null, (ed5) null, (LinkedHashMap) null, 126));
    }

    public static gw1 e(mz1 mz1Var, int i) {
        if ((i & 1) != 0) {
            mz1Var = b91.R(0.0f, 400.0f, null, 5);
        }
        return new gw1(new qg6(new dx1(0.0f, mz1Var), (zt5) null, (bn0) null, (ed5) null, (LinkedHashMap) null, 126));
    }

    public static gw1 f(qx5 qx5Var, v30 v30Var) {
        x30 x30Var;
        if (v30Var.equals(lr0.x)) {
            x30Var = lr0.o;
        } else {
            x30Var = v30Var.equals(lr0.z) ? lr0.q : lr0.p;
        }
        return g(qx5Var, x30Var, new ft1(1, (byte) 5));
    }

    public static final gw1 g(qx5 qx5Var, bb bbVar, k82 k82Var) {
        return new gw1(new qg6((dx1) null, (zt5) null, new bn0(bbVar, k82Var, qx5Var, true), (ed5) null, (LinkedHashMap) null, 123));
    }
}
