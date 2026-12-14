package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class e37 extends kg7 {
    private static final e37 zbb;
    private int zbd;
    private c37 zbe;
    private qg7 zbf = hh7.n;
    private float zbg;

    static {
        e37 e37Var = new e37();
        zbb = e37Var;
        kg7.d(e37.class, e37Var);
    }

    @Override // com.aibrowser.runtime.kg7
    public final Object i(int i, kg7 kg7Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ih7(zbb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဉ\u0000\u0002\u001b\u0003ခ\u0001", new Object[]{"zbd", "zbe", "zbf", d37.class, "zbg"});
        }
        if (i2 == 3) {
            return new e37();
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
