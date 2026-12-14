package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class re7 extends hg7 {
    private static final re7 zbd;
    private int zbA;
    private float zbB;
    private boolean zbC;
    private int zbD;
    private byte zbE = 2;
    private int zbe;
    private qg7 zbf;
    private ge7 zbg;
    private ge7 zbh;
    private ge7 zbi;
    private String zbj;
    private float zbk;
    private qg7 zbl;
    private qg7 zbm;
    private float zbn;
    private String zbo;
    private boolean zbp;
    private qg7 zbq;
    private int zbr;
    private int zbs;
    private boolean zbt;
    private ne7 zbu;
    private boolean zbv;
    private int zbw;
    private int zbx;
    private int zby;
    private jf7 zbz;

    static {
        re7 re7Var = new re7();
        zbd = re7Var;
        kg7.d(re7.class, re7Var);
    }

    public re7() {
        hh7 hh7Var = hh7.n;
        this.zbf = hh7Var;
        this.zbj = "";
        this.zbl = hh7Var;
        this.zbm = hh7Var;
        this.zbo = "";
        this.zbq = hh7Var;
    }

    @Override // com.aibrowser.runtime.kg7
    public final Object i(int i, kg7 kg7Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zbE);
        }
        if (i2 == 2) {
            return new ih7(zbd, "\u0001\u0019\u0000\u0001\u0001d\u0019\u0000\u0004\u0006\u0001Л\u0002ᐉ\u0000\u0003ᐉ\u0001\u0004ဈ\u0003\u0005ခ\u0004\u0006\u001b\u0007ခ\u0005\bဈ\u0006\tЛ\nဇ\u0007\u000b\u001b\fင\b\rင\t\u000eဇ\n\u000fᐉ\u000b\u0010ဇ\f\u0011င\r\u0012င\u000e\u0013ᐉ\u0002\u0014င\u000f\u0015ဉ\u0010\u0016᠌\u0011\u0017ခ\u0012\u0018ဇ\u0013dင\u0014", new Object[]{"zbe", "zbf", gf7.class, "zbg", "zbh", "zbj", "zbk", "zbm", he7.class, "zbn", "zbo", "zbl", je7.class, "zbp", "zbq", ye7.class, "zbr", "zbs", "zbt", "zbu", "zbv", "zbw", "zbx", "zbi", "zby", "zbz", "zbA", f17.f, "zbB", "zbC", "zbD"});
        }
        if (i2 == 3) {
            return new re7();
        }
        if (i2 == 4) {
            return new h17(zbd);
        }
        if (i2 == 5) {
            return zbd;
        }
        this.zbE = kg7Var == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
