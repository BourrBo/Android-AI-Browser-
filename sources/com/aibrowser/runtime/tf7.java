package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class tf7 extends kg7 {
    private static final tf7 zbb;
    private qg7 zbd = hh7.n;

    static {
        tf7 tf7Var = new tf7();
        zbb = tf7Var;
        kg7.d(tf7.class, tf7Var);
    }

    @Override // com.aibrowser.runtime.kg7
    public final Object i(int i, kg7 kg7Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ih7(zbb, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zbd", lh7.class});
        }
        if (i2 == 3) {
            return new tf7();
        }
        if (i2 == 4) {
            return new te7(zbb);
        }
        if (i2 != 5) {
            return null;
        }
        return zbb;
    }
}
