package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class u17 extends kg7 {
    private static final u17 zbb;
    private int zbd;
    private int zbe;
    private int zbf;
    private int zbg;
    private int zbh;
    private int zbi;
    private qg7 zbj;
    private qg7 zbk;

    static {
        u17 u17Var = new u17();
        zbb = u17Var;
        kg7.d(u17.class, u17Var);
    }

    public u17() {
        hh7 hh7Var = hh7.n;
        this.zbj = hh7Var;
        this.zbk = hh7Var;
    }

    @Override // com.aibrowser.runtime.kg7
    public final Object i(int i, kg7 kg7Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ih7(zbb, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0002\u0000\u0001င\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004\u0006\u001b\u0007\u001b", new Object[]{"zbd", "zbe", "zbf", "zbg", "zbh", "zbi", "zbj", t17.class, "zbk", t17.class});
        }
        if (i2 == 3) {
            return new u17();
        }
        if (i2 == 4) {
            return new j17(zbb);
        }
        if (i2 != 5) {
            return null;
        }
        return zbb;
    }
}
