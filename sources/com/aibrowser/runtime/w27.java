package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class w27 extends kg7 {
    private static final w27 zbb;
    private int zbd;
    private String zbe = "";
    private ng7 zbf;
    private ng7 zbg;
    private qg7 zbh;

    static {
        w27 w27Var = new w27();
        zbb = w27Var;
        kg7.d(w27.class, w27Var);
    }

    public w27() {
        cg7 cg7Var = cg7.n;
        this.zbf = cg7Var;
        this.zbg = cg7Var;
        this.zbh = hh7.n;
    }

    @Override // com.aibrowser.runtime.kg7
    public final Object i(int i, kg7 kg7Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ih7(zbb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0003\u0000\u0001ဈ\u0000\u0002$\u0003$\u0004\u001a", new Object[]{"zbd", "zbe", "zbf", "zbg", "zbh"});
        }
        if (i2 == 3) {
            return new w27();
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
