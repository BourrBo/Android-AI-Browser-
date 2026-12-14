package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class i37 extends kg7 {
    private static final i37 zbb;
    private ng7 zbd;
    private ng7 zbe;
    private ng7 zbf;
    private ng7 zbg;
    private ng7 zbh;
    private ng7 zbi;

    static {
        i37 i37Var = new i37();
        zbb = i37Var;
        kg7.d(i37.class, i37Var);
    }

    public i37() {
        cg7 cg7Var = cg7.n;
        this.zbd = cg7Var;
        this.zbe = cg7Var;
        this.zbf = cg7Var;
        this.zbg = cg7Var;
        this.zbh = cg7Var;
        this.zbi = cg7Var;
    }

    @Override // com.aibrowser.runtime.kg7
    public final Object i(int i, kg7 kg7Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ih7(zbb, "\u0001\u0006\u0000\u0000\u0001\u0006\u0006\u0000\u0006\u0000\u0001\u0013\u0002\u0013\u0003\u0013\u0004\u0013\u0005\u0013\u0006\u0013", new Object[]{"zbd", "zbe", "zbf", "zbg", "zbh", "zbi"});
        }
        if (i2 == 3) {
            return new i37();
        }
        if (i2 == 4) {
            return new v27(zbb);
        }
        if (i2 != 5) {
            return null;
        }
        return zbb;
    }
}
