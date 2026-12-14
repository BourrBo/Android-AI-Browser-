package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class b87 extends kg7 {
    private static final b87 zbb;
    private int zbd;
    private int zbe;
    private int zbf = 2;
    private String zbg = "";

    static {
        b87 b87Var = new b87();
        zbb = b87Var;
        kg7.d(b87.class, b87Var);
    }

    public static z77 o() {
        return (z77) zbb.k();
    }

    public static /* synthetic */ void p(b87 b87Var, int i) {
        b87Var.zbe = i - 1;
        b87Var.zbd |= 1;
    }

    @Override // com.aibrowser.runtime.kg7
    public final Object i(int i, kg7 kg7Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ih7(zbb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003ဈ\u0002", new Object[]{"zbd", "zbe", f17.x, "zbf", "zbg"});
        }
        if (i2 == 3) {
            return new b87();
        }
        if (i2 == 4) {
            return new z77(zbb);
        }
        if (i2 != 5) {
            return null;
        }
        return zbb;
    }
}
