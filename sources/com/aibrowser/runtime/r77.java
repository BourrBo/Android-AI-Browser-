package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class r77 extends kg7 {
    private static final r77 zbb;
    private int zbd;
    private long zbe;
    private long zbf;

    static {
        r77 r77Var = new r77();
        zbb = r77Var;
        kg7.d(r77.class, r77Var);
    }

    @Override // com.aibrowser.runtime.kg7
    public final Object i(int i, kg7 kg7Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ih7(zbb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဂ\u0001", new Object[]{"zbd", "zbe", "zbf"});
        }
        if (i2 == 3) {
            return new r77();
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
