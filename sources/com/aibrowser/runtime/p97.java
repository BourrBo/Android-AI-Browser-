package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class p97 extends kg7 {
    private static final p97 zbb;
    private int zbd;
    private boolean zbe;
    private float zbf = 0.2f;
    private qg7 zbg = hh7.n;

    static {
        p97 p97Var = new p97();
        zbb = p97Var;
        kg7.d(p97.class, p97Var);
    }

    @Override // com.aibrowser.runtime.kg7
    public final Object i(int i, kg7 kg7Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ih7(zbb, "\u0001\u0003\u0000\u0001\u0001\u0004\u0003\u0000\u0001\u0000\u0001ဇ\u0000\u0002ခ\u0001\u0004\u001b", new Object[]{"zbd", "zbe", "zbf", "zbg", s97.class});
        }
        if (i2 == 3) {
            return new p97();
        }
        if (i2 == 4) {
            return new d87(zbb);
        }
        if (i2 != 5) {
            return null;
        }
        return zbb;
    }
}
