package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class n94 extends fa4 {
    private kd4 l;

    public n94() {
    }

    public static String d(float[] fArr) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < fArr.length; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(fArr[i]);
        }
        sb.append(']');
        return sb.toString();
    }

    public static String e(Object[] objArr) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < objArr.length; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(objArr[i]);
        }
        sb.append(']');
        return sb.toString();
    }

    public static n94 f(vh0 vh0Var) {
        String strU0 = vh0Var.u0(ci0.s3);
        if (be4.m.equals(strU0)) {
            return new be4(vh0Var);
        }
        if (wb4.n.equals(strU0)) {
            return new wb4(vh0Var);
        }
        if (sc4.n.equals(strU0)) {
            return new sc4(vh0Var);
        }
        if ("Table".equals(strU0)) {
            return new od4(vh0Var);
        }
        if (sb4.n.equals(strU0)) {
            return new sb4(vh0Var);
        }
        return (ia4.W0.equals(strU0) || ia4.X0.equals(strU0) || ia4.Y0.equals(strU0) || ia4.Z0.equals(strU0) || ia4.a1.equals(strU0) || ia4.b1.equals(strU0) || ia4.c1.equals(strU0)) ? new ia4(vh0Var) : new ba4(vh0Var);
    }

    private kd4 h() {
        return this.l;
    }

    private boolean i(th0 th0Var, th0 th0Var2) {
        if (th0Var == null) {
            return th0Var2 != null;
        }
        return true ^ th0Var.equals(th0Var2);
    }

    public String g() {
        return G().u0(ci0.s3);
    }

    public boolean isEmpty() {
        return G().k.size() == 1 && g() != null;
    }

    public void k() {
        if (h() != null) {
            h().B(this);
        }
    }

    public void l(th0 th0Var, th0 th0Var2) {
        if (i(th0Var, th0Var2)) {
            k();
        }
    }

    public void n(String str) {
        G().B0(ci0.s3, str);
    }

    public void o(kd4 kd4Var) {
        this.l = kd4Var;
    }

    public String toString() {
        return "O=" + g();
    }

    public n94(vh0 vh0Var) {
        super(vh0Var);
    }
}
