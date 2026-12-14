package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class gf7 extends kg7 {
    private static final gf7 zbb;
    private int zbA;
    private float zbB;
    private int zbC;
    private float zbD;
    private int zbE;
    private byte zbF = 2;
    private int zbd;
    private qg7 zbe;
    private ge7 zbf;
    private ge7 zbg;
    private String zbh;
    private float zbi;
    private qg7 zbj;
    private qg7 zbk;
    private boolean zbl;
    private String zbm;
    private boolean zbn;
    private qg7 zbo;
    private boolean zbp;
    private boolean zbq;
    private boolean zbr;
    private int zbs;
    private int zbt;
    private int zbu;
    private int zbv;
    private int zbw;
    private int zbx;
    private String zby;
    private float zbz;

    static {
        gf7 gf7Var = new gf7();
        zbb = gf7Var;
        kg7.d(gf7.class, gf7Var);
    }

    public gf7() {
        hh7 hh7Var = hh7.n;
        this.zbe = hh7Var;
        this.zbh = "";
        this.zbj = hh7Var;
        this.zbk = hh7Var;
        this.zbm = "";
        this.zbo = hh7Var;
        this.zbp = true;
        this.zby = "";
        this.zbC = 1;
    }

    @Override // com.aibrowser.runtime.kg7
    public final Object i(int i, kg7 kg7Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zbF);
        }
        if (i2 == 2) {
            return new ih7(zbb, "\u0001\u001b\u0000\u0001\u0001\u001b\u001b\u0000\u0004\u0004\u0001Л\u0002ᔉ\u0000\u0003ᐉ\u0001\u0004ဈ\u0002\u0005ခ\u0003\u0006\u001b\u0007ဇ\u0004\bဈ\u0005\tЛ\nဇ\u0006\u000b\u001b\fဇ\u0007\rဇ\b\u000eဇ\t\u000fင\u000b\u0010င\f\u0011င\r\u0012င\u000e\u0013င\u000f\u0014ဈ\u0010\u0015ခ\u0011\u0016᠌\u0012\u0017᠌\u0014\u0018ခ\u0013\u0019ခ\u0015\u001aင\u0016\u001bင\n", new Object[]{"zbd", "zbe", ze7.class, "zbf", "zbg", "zbh", "zbi", "zbk", he7.class, "zbl", "zbm", "zbj", je7.class, "zbn", "zbo", ye7.class, "zbp", "zbq", "zbr", "zbt", "zbu", "zbv", "zbw", "zbx", "zby", "zbz", "zbA", f17.f, "zbC", b97.t, "zbB", "zbD", "zbE", "zbs"});
        }
        if (i2 == 3) {
            return new gf7();
        }
        if (i2 == 4) {
            return new te7(zbb);
        }
        if (i2 == 5) {
            return zbb;
        }
        this.zbF = kg7Var == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
