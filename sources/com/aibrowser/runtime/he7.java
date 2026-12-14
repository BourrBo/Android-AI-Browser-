package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class he7 extends kg7 {
    private static final he7 zbb;
    private int zbd;
    private int zbe = -1;
    private int zbf = -1;
    private ng7 zbg;
    private og7 zbh;
    private ng7 zbi;

    static {
        he7 he7Var = new he7();
        zbb = he7Var;
        kg7.d(he7.class, he7Var);
    }

    public he7() {
        cg7 cg7Var = cg7.n;
        this.zbg = cg7Var;
        this.zbh = lg7.n;
        this.zbi = cg7Var;
    }

    @Override // com.aibrowser.runtime.kg7
    public final Object i(int i, kg7 kg7Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ih7(zbb, "\u0001\u0005\u0000\u0001\u0001\u0006\u0005\u0000\u0003\u0000\u0001င\u0000\u0002င\u0001\u0003\u0013\u0004\u0016\u0006\u0013", new Object[]{"zbd", "zbe", "zbf", "zbg", "zbh", "zbi"});
        }
        if (i2 == 3) {
            return new he7();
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
