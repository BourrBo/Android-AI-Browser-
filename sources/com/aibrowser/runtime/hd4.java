package com.aibrowser.runtime;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class hd4 extends n94 {
    protected static final float m = -1.0f;

    public hd4() {
    }

    public Object A(String str, float f) {
        th0 th0VarN0 = G().n0(str);
        if (!(th0VarN0 instanceof rh0)) {
            if (th0VarN0 instanceof ei0) {
                return Float.valueOf(((ei0) th0VarN0).f0());
            }
            if (f == m) {
                return null;
            }
            return Float.valueOf(f);
        }
        rh0 rh0Var = (rh0) th0VarN0;
        ArrayList arrayList = rh0Var.k;
        float[] fArr = new float[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            th0 th0VarJ0 = rh0Var.j0(i);
            if (th0VarJ0 instanceof ei0) {
                fArr[i] = ((ei0) th0VarJ0).f0();
            }
        }
        return fArr;
    }

    public Object B(String str, String str2) {
        th0 th0VarN0 = G().n0(str);
        if (th0VarN0 instanceof ei0) {
            return Float.valueOf(((ei0) th0VarN0).f0());
        }
        return th0VarN0 instanceof ci0 ? ((ci0) th0VarN0).k : str2;
    }

    public String C(String str) {
        vh0 vh0VarG = G();
        vh0VarG.getClass();
        return vh0VarG.v0(ci0.f0(str));
    }

    public boolean E(String str) {
        return G().n0(str) != null;
    }

    public void F(String str, String[] strArr) {
        th0 th0VarN0 = G().n0(str);
        rh0 rh0Var = new rh0();
        for (String str2 : strArr) {
            rh0Var.f0(ci0.f0(str2));
        }
        vh0 vh0VarG = G();
        vh0VarG.getClass();
        vh0VarG.z0(ci0.f0(str), rh0Var);
        l(th0VarN0, G().n0(str));
    }

    public void H(String str, float[] fArr) {
        rh0 rh0Var = new rh0();
        for (float f : fArr) {
            rh0Var.f0(new yh0(f));
        }
        th0 th0VarN0 = G().n0(str);
        vh0 vh0VarG = G();
        vh0VarG.getClass();
        vh0VarG.z0(ci0.f0(str), rh0Var);
        l(th0VarN0, G().n0(str));
    }

    public void I(String str, String[] strArr) {
        th0 th0VarN0 = G().n0(str);
        rh0 rh0Var = new rh0();
        for (String str2 : strArr) {
            rh0Var.f0(new li0(str2));
        }
        vh0 vh0VarG = G();
        vh0VarG.getClass();
        vh0VarG.z0(ci0.f0(str), rh0Var);
        l(th0VarN0, G().n0(str));
    }

    public void J(String str, kb4 kb4Var) {
        th0 th0VarN0 = G().n0(str);
        vh0 vh0VarG = G();
        vh0VarG.getClass();
        vh0VarG.A0(ci0.f0(str), kb4Var);
        l(th0VarN0, kb4Var == null ? null : kb4Var.k);
    }

    public void K(String str, cb4 cb4Var) {
        th0 th0VarN0 = G().n0(str);
        vh0 vh0VarG = G();
        vh0VarG.getClass();
        vh0VarG.A0(ci0.f0(str), cb4Var);
        l(th0VarN0, cb4Var == null ? null : cb4Var.G());
    }

    public void L(String str, int i) {
        th0 th0VarN0 = G().n0(str);
        vh0 vh0VarG = G();
        vh0VarG.getClass();
        vh0VarG.y0(ci0.f0(str), i);
        l(th0VarN0, G().n0(str));
    }

    public void M(String str, String str2) {
        th0 th0VarN0 = G().n0(str);
        vh0 vh0VarG = G();
        vh0VarG.getClass();
        vh0VarG.B0(ci0.f0(str), str2);
        l(th0VarN0, G().n0(str));
    }

    public void N(String str, float f) {
        th0 th0VarN0 = G().n0(str);
        vh0 vh0VarG = G();
        vh0VarG.getClass();
        vh0VarG.x0(ci0.f0(str), f);
        l(th0VarN0, G().n0(str));
    }

    public void O(String str, int i) {
        th0 th0VarN0 = G().n0(str);
        vh0 vh0VarG = G();
        vh0VarG.getClass();
        vh0VarG.y0(ci0.f0(str), i);
        l(th0VarN0, G().n0(str));
    }

    public void P(String str, String str2) {
        th0 th0VarN0 = G().n0(str);
        vh0 vh0VarG = G();
        vh0VarG.getClass();
        vh0VarG.D0(ci0.f0(str), str2);
        l(th0VarN0, G().n0(str));
    }

    public String[] p(String str) {
        th0 th0VarN0 = G().n0(str);
        if (!(th0VarN0 instanceof rh0)) {
            return null;
        }
        rh0 rh0Var = (rh0) th0VarN0;
        ArrayList arrayList = rh0Var.k;
        String[] strArr = new String[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            strArr[i] = ((ci0) rh0Var.j0(i)).k;
        }
        return strArr;
    }

    public kb4 q(String str) {
        rh0 rh0Var = (rh0) G().n0(str);
        if (rh0Var != null) {
            return new kb4(rh0Var);
        }
        return null;
    }

    public Object r(String str) {
        rh0 rh0Var = (rh0) G().n0(str);
        if (rh0Var == null) {
            return null;
        }
        ArrayList arrayList = rh0Var.k;
        if (arrayList.size() == 3) {
            return new kb4(rh0Var);
        }
        if (arrayList.size() == 4) {
            return new cb4(rh0Var);
        }
        return null;
    }

    public int s(String str, int i) {
        vh0 vh0VarG = G();
        vh0VarG.getClass();
        return vh0VarG.r0(ci0.f0(str), null, i);
    }

    public String u(String str) {
        vh0 vh0VarG = G();
        vh0VarG.getClass();
        return vh0VarG.u0(ci0.f0(str));
    }

    public String v(String str, String str2) {
        vh0 vh0VarG = G();
        vh0VarG.getClass();
        String strU0 = vh0VarG.u0(ci0.f0(str));
        return strU0 == null ? str2 : strU0;
    }

    public Object x(String str, String str2) {
        th0 th0VarN0 = G().n0(str);
        if (!(th0VarN0 instanceof rh0)) {
            return th0VarN0 instanceof ci0 ? ((ci0) th0VarN0).k : str2;
        }
        rh0 rh0Var = (rh0) th0VarN0;
        ArrayList arrayList = rh0Var.k;
        String[] strArr = new String[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            th0 th0VarJ0 = rh0Var.j0(i);
            if (th0VarJ0 instanceof ci0) {
                strArr[i] = ((ci0) th0VarJ0).k;
            }
        }
        return strArr;
    }

    public float y(String str) {
        vh0 vh0VarG = G();
        vh0VarG.getClass();
        return vh0VarG.q0(ci0.f0(str), m);
    }

    public float z(String str, float f) {
        vh0 vh0VarG = G();
        vh0VarG.getClass();
        return vh0VarG.q0(ci0.f0(str), f);
    }

    public hd4(vh0 vh0Var) {
        super(vh0Var);
    }
}
