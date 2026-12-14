package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class yi7 extends kg7 {
    private static final yi7 zbb;
    private int zbd;
    private int zbf;
    private boolean zbh;
    private qg7 zbj;
    private qg7 zbk;
    private qg7 zbl;
    private int zbm;
    private String zbe = "";
    private String zbg = "";
    private String zbi = "";

    static {
        yi7 yi7Var = new yi7();
        zbb = yi7Var;
        kg7.d(yi7.class, yi7Var);
    }

    public yi7() {
        hh7 hh7Var = hh7.n;
        this.zbj = hh7Var;
        this.zbk = hh7Var;
        this.zbl = hh7Var;
    }

    @Override // com.aibrowser.runtime.kg7
    public final Object i(int i, kg7 kg7Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ih7(zbb, "\u0001\t\u0000\u0001\u0001\n\t\u0000\u0003\u0000\u0001ဈ\u0000\u0002င\u0001\u0003\u001a\u0004\u001b\u0006ဈ\u0002\u0007ဇ\u0003\bဈ\u0004\t\u001a\nင\u0005", new Object[]{"zbd", "zbe", "zbf", "zbj", "zbk", wi7.class, "zbg", "zbh", "zbi", "zbl", "zbm"});
        }
        if (i2 == 3) {
            return new yi7();
        }
        if (i2 == 4) {
            return new fi7(zbb);
        }
        if (i2 != 5) {
            return null;
        }
        return zbb;
    }
}
