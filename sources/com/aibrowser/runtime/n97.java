package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class n97 extends kg7 {
    private static final n97 zbb;
    private int zbd;
    private String zbe = "";
    private qg7 zbf;
    private qg7 zbg;
    private qg7 zbh;
    private x67 zbi;
    private rc7 zbj;

    static {
        n97 n97Var = new n97();
        zbb = n97Var;
        kg7.d(n97.class, n97Var);
    }

    public n97() {
        hh7 hh7Var = hh7.n;
        this.zbf = hh7Var;
        this.zbg = hh7Var;
        this.zbh = hh7Var;
    }

    @Override // com.aibrowser.runtime.kg7
    public final Object i(int i, kg7 kg7Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ih7(zbb, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0003\u0000\u0001ဈ\u0000\u0002\u001a\u0003ဉ\u0001\u0004\u001a\u0005ဉ\u0002\u0006\u001a", new Object[]{"zbd", "zbe", "zbf", "zbi", "zbh", "zbj", "zbg"});
        }
        if (i2 == 3) {
            return new n97();
        }
        if (i2 == 4) {
            return new d87(zbb);
        }
        if (i2 != 5) {
            return null;
        }
        return zbb;
    }
}
