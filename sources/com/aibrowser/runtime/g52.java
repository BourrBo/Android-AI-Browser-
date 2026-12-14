package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g52 {
    public static final float[] a = {8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f};
    public static volatile ax5 b = new ax5(0);
    public static final Object[] c;

    static {
        Object[] objArr = new Object[0];
        c = objArr;
        synchronized (objArr) {
            b.d(115, new h52(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{9.2f, 11.5f, 13.8f, 16.4f, 19.8f, 21.8f, 25.2f, 30.0f, 100.0f}));
            b.d(130, new h52(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{10.4f, 13.0f, 15.6f, 18.8f, 21.6f, 23.6f, 26.4f, 30.0f, 100.0f}));
            b.d(150, new h52(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{12.0f, 15.0f, 18.0f, 22.0f, 24.0f, 26.0f, 28.0f, 30.0f, 100.0f}));
            b.d(180, new h52(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{14.4f, 18.0f, 21.6f, 24.4f, 27.6f, 30.8f, 32.8f, 34.8f, 100.0f}));
            b.d(200, new h52(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{16.0f, 20.0f, 24.0f, 26.0f, 30.0f, 34.0f, 36.0f, 38.0f, 100.0f}));
        }
        if ((b.c(0) / 100.0f) - 0.01f > 1.03f) {
            return;
        }
        tl2.b("You should only apply non-linear scaling to font scales > 1");
    }

    public static f52 a(float f) {
        float fC;
        f52 h52Var;
        float[] fArr = a;
        if (f < 1.03f) {
            return null;
        }
        ax5 ax5Var = b;
        int i = (int) (f * 100.0f);
        ax5Var.getClass();
        f52 f52Var = (f52) qp2.z(ax5Var, i);
        if (f52Var != null) {
            return f52Var;
        }
        ax5 ax5Var2 = b;
        if (ax5Var2.k) {
            qp2.M(ax5Var2);
        }
        int iR = rl3.r(ax5Var2.n, i, ax5Var2.l);
        if (iR >= 0) {
            return (f52) b.f(iR);
        }
        int i2 = -(iR + 1);
        int i3 = i2 - 1;
        if (i2 >= b.e()) {
            h52 h52Var2 = new h52(new float[]{1.0f}, new float[]{f});
            b(f, h52Var2);
            return h52Var2;
        }
        if (i3 < 0) {
            h52Var = new h52(fArr, fArr);
            fC = 1.0f;
        } else {
            fC = b.c(i3) / 100.0f;
            h52Var = (f52) b.f(i3);
        }
        float fA = kq8.a(0.0f, 1.0f, fC, b.c(i2) / 100.0f, f);
        f52 f52Var2 = (f52) b.f(i2);
        float[] fArr2 = new float[9];
        for (int i4 = 0; i4 < 9; i4++) {
            float f2 = fArr[i4];
            fArr2[i4] = kq8.b(h52Var.b(f2), f52Var2.b(f2), fA);
        }
        h52 h52Var3 = new h52(fArr, fArr2);
        b(f, h52Var3);
        return h52Var3;
    }

    public static void b(float f, h52 h52Var) {
        synchronized (c) {
            ax5 ax5VarClone = b.clone();
            ax5VarClone.d((int) (f * 100.0f), h52Var);
            b = ax5VarClone;
        }
    }
}
