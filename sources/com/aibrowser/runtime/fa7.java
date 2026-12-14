package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class fa7 extends kg7 {
    private static final fa7 zbb;
    private int zbd;
    private Object zbf;
    private int zbg;
    private long zbj;
    private int zbl;
    private int zbe = 0;
    private String zbh = "";
    private qg7 zbi = hh7.n;
    private String zbk = "";

    static {
        fa7 fa7Var = new fa7();
        zbb = fa7Var;
        kg7.d(fa7.class, fa7Var);
    }

    @Override // com.aibrowser.runtime.kg7
    public final Object i(int i, kg7 kg7Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ih7(zbb, "\u0001\u000b\u0001\u0001\u0001\u000b\u000b\u0000\u0001\u0000\u0001᠌\u0000\u0002ဈ\u0001\u0003\u001b\u0004ဈ\u0003\u0005<\u0000\u0006<\u0000\u0007<\u0000\b<\u0000\t<\u0000\nဂ\u0002\u000b᠌\u0004", new Object[]{"zbf", "zbe", "zbd", "zbg", b97.e, "zbh", "zbi", ea7.class, "zbk", q77.class, d57.class, n77.class, i67.class, w77.class, "zbj", "zbl", b97.d});
        }
        if (i2 == 3) {
            return new fa7();
        }
        if (i2 == 4) {
            return new o97(zbb);
        }
        if (i2 != 5) {
            return null;
        }
        return zbb;
    }
}
