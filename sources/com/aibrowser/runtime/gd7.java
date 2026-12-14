package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class gd7 extends kg7 {
    private static final gd7 zbb;
    private int zbd;
    private qg7 zbe = hh7.n;
    private int zbf;
    private int zbg;

    static {
        gd7 gd7Var = new gd7();
        zbb = gd7Var;
        kg7.d(gd7.class, gd7Var);
    }

    @Override // com.aibrowser.runtime.kg7
    public final Object i(int i, kg7 kg7Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ih7(zbb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001b\u0002᠌\u0000\u0003᠌\u0001", new Object[]{"zbd", "zbe", fd7.class, "zbf", b97.m, "zbg", b97.l});
        }
        if (i2 == 3) {
            return new gd7();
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
