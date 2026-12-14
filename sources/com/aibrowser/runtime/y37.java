package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class y37 extends kg7 {
    private static final y37 zbb;
    private int zbd;
    private long zbe;
    private int zbh;
    private int zbi;
    private qg7 zbj;
    private String zbk;
    private v37 zbl;
    private vf7 zbm;
    private d47 zbn;
    private String zbo;
    private qg7 zbp;
    private qg7 zbq;
    private vf7 zbr;
    private String zbs;
    private byte zbt = 2;
    private String zbf = "";
    private String zbg = "";

    static {
        y37 y37Var = new y37();
        zbb = y37Var;
        kg7.d(y37.class, y37Var);
    }

    public y37() {
        hh7 hh7Var = hh7.n;
        this.zbj = hh7Var;
        this.zbk = "";
        uf7 uf7Var = vf7.l;
        this.zbm = uf7Var;
        this.zbo = "";
        this.zbp = hh7Var;
        this.zbq = hh7Var;
        this.zbr = uf7Var;
        this.zbs = "";
    }

    @Override // com.aibrowser.runtime.kg7
    public final Object i(int i, kg7 kg7Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zbt);
        }
        if (i2 == 2) {
            return new ih7(zbb, "\u0001\u000f\u0000\u0001\u0001\u001c\u000f\u0000\u0003\u0004\u0001ᔂ\u0000\u0002б\u0010ဈ\u0001\u0011ဈ\u0002\u0012င\u0003\u0013င\u0004\u0014\u001a\u0015ဈ\u0005\u0016ည\u0007\u0017ᐉ\b\u0018ᐉ\u0006\u0019ည\n\u001aဈ\t\u001bဈ\u000b\u001c\u001b", new Object[]{"zbd", "zbe", "zbp", x37.class, "zbf", "zbg", "zbh", "zbi", "zbj", "zbk", "zbm", "zbn", "zbl", "zbr", "zbo", "zbs", "zbq", w37.class});
        }
        if (i2 == 3) {
            return new y37();
        }
        if (i2 == 4) {
            return new v27(zbb);
        }
        if (i2 == 5) {
            return zbb;
        }
        this.zbt = kg7Var == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
