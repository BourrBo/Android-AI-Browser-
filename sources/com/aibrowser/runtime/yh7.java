package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class yh7 extends kg7 {
    private static final yh7 zbb;
    private int zbd;
    private int zbe;
    private zi7 zbf;
    private qi7 zbg;
    private ri7 zbh;

    static {
        yh7 yh7Var = new yh7();
        zbb = yh7Var;
        kg7.d(yh7.class, yh7Var);
    }

    @Override // com.aibrowser.runtime.kg7
    public final Object i(int i, kg7 kg7Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ih7(zbb, "\u0001\u0004\u0000\u0001\u0001\u0005\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0005ဉ\u0003", new Object[]{"zbd", "zbe", b97.D, "zbf", "zbg", "zbh"});
        }
        if (i2 == 3) {
            return new yh7();
        }
        if (i2 == 4) {
            return new te7(zbb);
        }
        if (i2 != 5) {
            return null;
        }
        return zbb;
    }
}
