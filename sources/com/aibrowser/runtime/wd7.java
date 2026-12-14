package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class wd7 extends kg7 {
    private static final wd7 zbb;
    private int zbd;
    private int zbe;
    private int zbf;
    private int zbg = 2;
    private float zbh;
    private boolean zbi;

    static {
        wd7 wd7Var = new wd7();
        zbb = wd7Var;
        kg7.d(wd7.class, wd7Var);
    }

    @Override // com.aibrowser.runtime.kg7
    public final Object i(int i, kg7 kg7Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ih7(zbb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003᠌\u0002\u0004ခ\u0003\u0005ဇ\u0004", new Object[]{"zbd", "zbe", b97.n, "zbf", b97.p, "zbg", b97.o, "zbh", "zbi"});
        }
        if (i2 == 3) {
            return new wd7();
        }
        if (i2 == 4) {
            return new wc7(zbb);
        }
        if (i2 != 5) {
            return null;
        }
        return zbb;
    }
}
