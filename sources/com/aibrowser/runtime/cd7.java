package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class cd7 extends kg7 {
    private static final cd7 zbb;
    private int zbd;
    private int zbe;
    private ia7 zbf;
    private String zbg = "";

    static {
        cd7 cd7Var = new cd7();
        zbb = cd7Var;
        kg7.d(cd7.class, cd7Var);
    }

    @Override // com.aibrowser.runtime.kg7
    public final Object i(int i, kg7 kg7Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ih7(zbb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001င\u0000\u0002ဉ\u0001\u0003ဈ\u0002", new Object[]{"zbd", "zbe", "zbf", "zbg"});
        }
        if (i2 == 3) {
            return new cd7();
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
