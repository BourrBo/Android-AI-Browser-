package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class r37 extends kg7 {
    private static final r37 zbb;
    private int zbd;
    private s37 zbe;
    private i37 zbf;
    private m37 zbg;

    static {
        r37 r37Var = new r37();
        zbb = r37Var;
        kg7.d(r37.class, r37Var);
    }

    @Override // com.aibrowser.runtime.kg7
    public final Object i(int i, kg7 kg7Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ih7(zbb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002", new Object[]{"zbd", "zbe", "zbf", "zbg"});
        }
        if (i2 == 3) {
            return new r37();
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
