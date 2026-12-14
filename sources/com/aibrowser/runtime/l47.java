package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class l47 extends kg7 {
    private static final l47 zbb;
    private int zbd;
    private Object zbf;
    private h47 zbg;
    private qg7 zbk;
    private qg7 zbl;
    private qg7 zbn;
    private int zbe = 0;
    private zg7 zbm = zg7.l;
    private String zbh = "";
    private String zbi = "";
    private String zbj = "";

    static {
        l47 l47Var = new l47();
        zbb = l47Var;
        kg7.d(l47.class, l47Var);
    }

    public l47() {
        hh7 hh7Var = hh7.n;
        this.zbk = hh7Var;
        this.zbl = hh7Var;
        this.zbn = hh7Var;
    }

    @Override // com.aibrowser.runtime.kg7
    public final Object i(int i, kg7 kg7Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ih7(zbb, "\u0000\t\u0001\u0001\u0001\u000b\t\u0001\u0003\u0000\u0001ဉ\u0000\u0002Ȉ\u0003\u001b\u0004\u001b\u0005<\u0000\b2\t\u001b\nȈ\u000bȈ", new Object[]{"zbf", "zbe", "zbd", "zbg", "zbh", "zbk", j47.class, "zbl", k47.class, g47.class, "zbm", i47.a, "zbn", qf7.class, "zbi", "zbj"});
        }
        if (i2 == 3) {
            return new l47();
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
