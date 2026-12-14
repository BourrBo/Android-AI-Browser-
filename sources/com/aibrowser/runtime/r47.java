package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class r47 extends kg7 {
    private static final r47 zbb;
    private int zbd;
    private qg7 zbe;
    private qg7 zbf;
    private qg7 zbg;
    private long zbh;
    private String zbi;
    private qg7 zbj;
    private String zbk;
    private n47 zbl;
    private h47 zbm;
    private pg7 zbn;
    private int zbo;

    static {
        r47 r47Var = new r47();
        zbb = r47Var;
        kg7.d(r47.class, r47Var);
    }

    public r47() {
        hh7 hh7Var = hh7.n;
        this.zbe = hh7Var;
        this.zbf = hh7Var;
        this.zbg = hh7Var;
        this.zbi = "";
        this.zbj = hh7Var;
        this.zbk = "";
        this.zbn = wg7.n;
    }

    @Override // com.aibrowser.runtime.kg7
    public final Object i(int i, kg7 kg7Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ih7(zbb, "\u0000\u000b\u0000\u0001\u0001\u000b\u000b\u0000\u0005\u0000\u0001\u001b\u0002\u001b\u0003\u0002\u0004Ȉ\u0005Ț\u0006Ȉ\u0007ဉ\u0001\b%\t\u0004\n\u001b\u000bဉ\u0000", new Object[]{"zbd", "zbe", o47.class, "zbf", p47.class, "zbh", "zbi", "zbj", "zbk", "zbm", "zbn", "zbo", "zbg", m47.class, "zbl"});
        }
        if (i2 == 3) {
            return new r47();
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
