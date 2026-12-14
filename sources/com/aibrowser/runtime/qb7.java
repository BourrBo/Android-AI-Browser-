package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class qb7 extends kg7 {
    private static final qb7 zbb;
    private int zbd;
    private int zbf;
    private int zbe = 1;
    private int zbg = 4;
    private int zbh = 240;
    private og7 zbi = lg7.n;

    static {
        qb7 qb7Var = new qb7();
        zbb = qb7Var;
        kg7.d(qb7.class, qb7Var);
    }

    @Override // com.aibrowser.runtime.kg7
    public final Object i(int i, kg7 kg7Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ih7(zbb, "\u0001\u0005\u0000\u0001\u0003\n\u0005\u0000\u0001\u0000\u0003᠌\u0000\u0007င\u0001\bင\u0002\tင\u0003\nࠬ", new Object[]{"zbd", "zbe", b97.i, "zbf", "zbg", "zbh", "zbi", b97.h});
        }
        if (i2 == 3) {
            return new qb7();
        }
        if (i2 == 4) {
            return new wa7(zbb);
        }
        if (i2 != 5) {
            return null;
        }
        return zbb;
    }
}
