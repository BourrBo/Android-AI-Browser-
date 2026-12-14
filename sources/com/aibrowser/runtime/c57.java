package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class c57 extends kg7 {
    private static final c57 zbb;
    private int zbd;
    private String zbe = "";
    private int zbf;

    static {
        c57 c57Var = new c57();
        zbb = c57Var;
        kg7.d(c57.class, c57Var);
    }

    @Override // com.aibrowser.runtime.kg7
    public final Object i(int i, kg7 kg7Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ih7(zbb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002င\u0001", new Object[]{"zbd", "zbe", "zbf"});
        }
        if (i2 == 3) {
            return new c57();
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
