package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class n27 extends kg7 {
    private static final n27 zbb;
    private int zbd;
    private qg7 zbe = hh7.n;
    private String zbf = "";

    static {
        n27 n27Var = new n27();
        zbb = n27Var;
        kg7.d(n27.class, n27Var);
    }

    @Override // com.aibrowser.runtime.kg7
    public final Object i(int i, kg7 kg7Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ih7(zbb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000", new Object[]{"zbd", "zbe", c57.class, "zbf"});
        }
        if (i2 == 3) {
            return new n27();
        }
        if (i2 == 4) {
            return new j17(zbb);
        }
        if (i2 != 5) {
            return null;
        }
        return zbb;
    }
}
