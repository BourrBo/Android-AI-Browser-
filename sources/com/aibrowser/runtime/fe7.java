package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class fe7 extends kg7 {
    private static final fe7 zbb;
    private int zbd;
    private int zbe;
    private int zbg;
    private boolean zbh;
    private int zbi;
    private boolean zbk;
    private yh7 zbl;
    private qg7 zbf = hh7.n;
    private int zbj = 1;

    static {
        fe7 fe7Var = new fe7();
        zbb = fe7Var;
        kg7.d(fe7.class, fe7Var);
    }

    @Override // com.aibrowser.runtime.kg7
    public final Object i(int i, kg7 kg7Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ih7(zbb, "\u0004\b\u0000\u0001\u0001\b\b\u0000\u0001\u0000\u0001င\u0000\u0002\u001b\u0003င\u0001\u0004ဇ\u0002\u0005င\u0003\u0006င\u0004\u0007ဇ\u0005\bဉ\u0006", new Object[]{"zbd", "zbe", "zbf", ee7.class, "zbg", "zbh", "zbi", "zbj", "zbk", "zbl"});
        }
        if (i2 == 3) {
            return new fe7();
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
