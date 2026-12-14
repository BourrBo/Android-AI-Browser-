package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class yc7 extends kg7 {
    private static final yc7 zbb;
    private int zbd;
    private int zbe = 0;
    private Object zbf;
    private hb7 zbg;

    static {
        yc7 yc7Var = new yc7();
        zbb = yc7Var;
        kg7.d(yc7.class, yc7Var);
    }

    @Override // com.aibrowser.runtime.kg7
    public final Object i(int i, kg7 kg7Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ih7(zbb, "\u0004\u0003\u0001\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002<\u0000\u0003<\u0000", new Object[]{"zbf", "zbe", "zbd", "zbg", e77.class, w47.class});
        }
        if (i2 == 3) {
            return new yc7();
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
