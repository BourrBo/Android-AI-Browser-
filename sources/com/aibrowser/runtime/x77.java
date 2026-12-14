package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class x77 extends kg7 {
    private static final x77 zbb;
    private int zbd;
    private boolean zbe;
    private String zbf = "";

    static {
        x77 x77Var = new x77();
        zbb = x77Var;
        kg7.d(x77.class, x77Var);
    }

    @Override // com.aibrowser.runtime.kg7
    public final Object i(int i, kg7 kg7Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ih7(zbb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဈ\u0001", new Object[]{"zbd", "zbe", "zbf"});
        }
        if (i2 == 3) {
            return new x77();
        }
        if (i2 == 4) {
            return new m67(zbb);
        }
        if (i2 != 5) {
            return null;
        }
        return zbb;
    }
}
