package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class g47 extends kg7 {
    private static final g47 zbb;
    private qg7 zbd = hh7.n;

    static {
        g47 g47Var = new g47();
        zbb = g47Var;
        kg7.d(g47.class, g47Var);
    }

    @Override // com.aibrowser.runtime.kg7
    public final Object i(int i, kg7 kg7Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ih7(zbb, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zbd", t47.class});
        }
        if (i2 == 3) {
            return new g47();
        }
        if (i2 == 4) {
            return new c47(zbb);
        }
        if (i2 != 5) {
            return null;
        }
        return zbb;
    }
}
