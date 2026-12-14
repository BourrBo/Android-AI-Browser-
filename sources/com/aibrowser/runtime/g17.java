package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class g17 extends kg7 {
    private static final g17 zbb;
    private int zbd;
    private qg7 zbe;
    private int zbf;
    private qg7 zbg;

    static {
        g17 g17Var = new g17();
        zbb = g17Var;
        kg7.d(g17.class, g17Var);
    }

    public g17() {
        hh7 hh7Var = hh7.n;
        this.zbe = hh7Var;
        this.zbg = hh7Var;
    }

    @Override // com.aibrowser.runtime.kg7
    public final Object i(int i, kg7 kg7Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ih7(zbb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0002\u0000\u0001\u001b\u0002င\u0000\u0003\u001a", new Object[]{"zbd", "zbe", hb7.class, "zbf", "zbg"});
        }
        if (i2 == 3) {
            return new g17();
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
