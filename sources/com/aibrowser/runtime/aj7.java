package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class aj7 extends kg7 {
    private static final aj7 zbb;
    private int zbd;
    private int zbe;
    private int zbf;
    private String zbg = "";

    static {
        aj7 aj7Var = new aj7();
        zbb = aj7Var;
        kg7.d(aj7.class, aj7Var);
    }

    @Override // com.aibrowser.runtime.kg7
    public final Object i(int i, kg7 kg7Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ih7(zbb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001င\u0000\u0002᠌\u0001\u0003ဈ\u0002", new Object[]{"zbd", "zbe", "zbf", mi7.i, "zbg"});
        }
        if (i2 == 3) {
            return new aj7();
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
