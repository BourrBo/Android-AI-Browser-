package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class j87 extends kg7 {
    private static final j87 zbb;
    private int zbd;
    private ra7 zbe;

    static {
        j87 j87Var = new j87();
        zbb = j87Var;
        kg7.d(j87.class, j87Var);
    }

    @Override // com.aibrowser.runtime.kg7
    public final Object i(int i, kg7 kg7Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ih7(zbb, "\u0001\u0001\u0000\u0001\u0004\u0004\u0001\u0000\u0000\u0000\u0004ဉ\u0000", new Object[]{"zbd", "zbe"});
        }
        if (i2 == 3) {
            return new j87();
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
