package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ga7 extends kg7 {
    private static final ga7 zbb;
    private int zbd;
    private float zbf;
    private boolean zbg;
    private yh7 zbi;
    private boolean zbj;
    private boolean zbk;
    private og7 zbe = lg7.n;
    private int zbh = 1;

    static {
        ga7 ga7Var = new ga7();
        zbb = ga7Var;
        kg7.d(ga7.class, ga7Var);
    }

    @Override // com.aibrowser.runtime.kg7
    public final Object i(int i, kg7 kg7Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ih7(zbb, "\u0001\u0007\u0000\u0001\u0001\b\u0007\u0000\u0001\u0000\u0001ࠞ\u0002ခ\u0000\u0003ဇ\u0001\u0004᠌\u0002\u0005ဉ\u0003\u0007ဇ\u0004\bဇ\u0005", new Object[]{"zbd", "zbe", b97.e, "zbf", "zbg", "zbh", b97.f, "zbi", "zbj", "zbk"});
        }
        if (i2 == 3) {
            return new ga7();
        }
        if (i2 == 4) {
            return new o97(zbb);
        }
        if (i2 != 5) {
            return null;
        }
        return zbb;
    }
}
