package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ya7 extends kg7 {
    private static final ya7 zbb;
    private int zbd;
    private Object zbf;
    private int zbg;
    private int zbh;
    private int zbe = 0;
    private qg7 zbi = hh7.n;

    static {
        ya7 ya7Var = new ya7();
        zbb = ya7Var;
        kg7.d(ya7.class, ya7Var);
    }

    @Override // com.aibrowser.runtime.kg7
    public final Object i(int i, kg7 kg7Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ih7(zbb, "\u0001\u0005\u0001\u0001\u0001\u0005\u0005\u0000\u0001\u0000\u0001=\u0000\u0002င\u0000\u0003င\u0001\u0004<\u0000\u0005\u001b", new Object[]{"zbf", "zbe", "zbd", "zbg", "zbh", xa7.class, "zbi", ua7.class});
        }
        if (i2 == 3) {
            return new ya7();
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
