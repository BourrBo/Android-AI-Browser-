package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class o37 extends kg7 {
    private static final o37 zbb;
    private int zbd;
    private String zbe = "";
    private vf7 zbf;
    private p37 zbg;
    private String zbh;
    private vf7 zbi;
    private p37 zbj;
    private String zbk;
    private vf7 zbl;
    private p37 zbm;
    private String zbn;
    private String zbo;
    private p37 zbp;

    static {
        o37 o37Var = new o37();
        zbb = o37Var;
        kg7.d(o37.class, o37Var);
    }

    public o37() {
        uf7 uf7Var = vf7.l;
        this.zbf = uf7Var;
        this.zbh = "";
        this.zbi = uf7Var;
        this.zbk = "";
        this.zbl = uf7Var;
        this.zbn = "";
        this.zbo = "";
    }

    @Override // com.aibrowser.runtime.kg7
    public final Object i(int i, kg7 kg7Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ih7(zbb, "\u0001\f\u0000\u0001\u0001\f\f\u0000\u0000\u0000\u0001ဈ\u0000\u0002ည\u0001\u0003ည\u0004\u0004ဈ\u0003\u0005ဈ\u0006\u0006ည\u0007\u0007ဈ\t\bဈ\n\tဉ\u0002\nဉ\u0005\u000bဉ\b\fဉ\u000b", new Object[]{"zbd", "zbe", "zbf", "zbi", "zbh", "zbk", "zbl", "zbn", "zbo", "zbg", "zbj", "zbm", "zbp"});
        }
        if (i2 == 3) {
            return new o37();
        }
        if (i2 == 4) {
            return new v27(zbb);
        }
        if (i2 != 5) {
            return null;
        }
        return zbb;
    }
}
