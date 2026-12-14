package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class zd7 extends kg7 {
    private static final zd7 zbb;
    private int zbd;
    private ce7 zbe;
    private double zbf;
    private double zbg;

    static {
        zd7 zd7Var = new zd7();
        zbb = zd7Var;
        kg7.d(zd7.class, zd7Var);
    }

    public static yd7 o() {
        return (yd7) zbb.k();
    }

    public static /* synthetic */ void p(zd7 zd7Var, ce7 ce7Var) {
        zd7Var.zbe = ce7Var;
        zd7Var.zbd |= 1;
    }

    @Override // com.aibrowser.runtime.kg7
    public final Object i(int i, kg7 kg7Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ih7(zbb, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002\u0000\u0003\u0000", new Object[]{"zbd", "zbe", "zbf", "zbg"});
        }
        if (i2 == 3) {
            return new zd7();
        }
        if (i2 == 4) {
            return new yd7(zbb);
        }
        if (i2 != 5) {
            return null;
        }
        return zbb;
    }
}
