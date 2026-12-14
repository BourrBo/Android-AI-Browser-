package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class hi7 extends kg7 {
    private static final hi7 zbb;
    private int zbd;
    private int zbe;
    private int zbf;
    private qg7 zbg = hh7.n;
    private int zbh;

    static {
        hi7 hi7Var = new hi7();
        zbb = hi7Var;
        kg7.d(hi7.class, hi7Var);
    }

    @Override // com.aibrowser.runtime.kg7
    public final Object i(int i, kg7 kg7Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ih7(zbb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001᠌\u0000\u0002င\u0001\u0003\u001a\u0004င\u0002", new Object[]{"zbd", "zbe", b97.y, "zbf", "zbg", "zbh"});
        }
        if (i2 == 3) {
            return new hi7();
        }
        if (i2 == 4) {
            return new fi7(zbb);
        }
        if (i2 != 5) {
            return null;
        }
        return zbb;
    }
}
