package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class m97 extends kg7 {
    private static final m97 zbb;
    private int zbd;
    private vf7 zbe = vf7.l;
    private float zbf;

    static {
        m97 m97Var = new m97();
        zbb = m97Var;
        kg7.d(m97.class, m97Var);
    }

    @Override // com.aibrowser.runtime.kg7
    public final Object i(int i, kg7 kg7Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ih7(zbb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ည\u0000\u0002ခ\u0001", new Object[]{"zbd", "zbe", "zbf"});
        }
        if (i2 == 3) {
            return new m97();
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
