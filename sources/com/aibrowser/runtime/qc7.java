package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class qc7 extends kg7 {
    private static final qc7 zbb;
    private int zbd;
    private String zbe = "";
    private pc7 zbf;

    static {
        qc7 qc7Var = new qc7();
        zbb = qc7Var;
        kg7.d(qc7.class, qc7Var);
    }

    @Override // com.aibrowser.runtime.kg7
    public final Object i(int i, kg7 kg7Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ih7(zbb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဉ\u0001", new Object[]{"zbd", "zbe", "zbf"});
        }
        if (i2 == 3) {
            return new qc7();
        }
        if (i2 == 4) {
            return new wa7(zbb);
        }
        if (i2 != 5) {
            return null;
        }
        return zbb;
    }
}
