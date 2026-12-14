package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ne7 extends kg7 {
    private static final ne7 zbb;
    private ng7 zbA;
    private og7 zbB;
    private float zbC;
    private int zbD;
    private int zbE;
    private byte zbF = 2;
    private int zbd;
    private ge7 zbe;
    private float zbf;
    private vf7 zbg;
    private vf7 zbh;
    private ge7 zbi;
    private int zbj;
    private qg7 zbk;
    private boolean zbl;
    private boolean zbm;
    private qg7 zbn;
    private String zbo;
    private String zbp;
    private qg7 zbq;
    private qg7 zbr;
    private int zbs;
    private int zbt;
    private float zbu;
    private float zbv;
    private float zbw;
    private int zbx;
    private ve7 zby;
    private qg7 zbz;

    static {
        ne7 ne7Var = new ne7();
        zbb = ne7Var;
        kg7.d(ne7.class, ne7Var);
    }

    public ne7() {
        uf7 uf7Var = vf7.l;
        this.zbg = uf7Var;
        this.zbh = uf7Var;
        hh7 hh7Var = hh7.n;
        this.zbk = hh7Var;
        this.zbn = hh7Var;
        this.zbo = "";
        this.zbp = "";
        this.zbq = hh7Var;
        this.zbr = hh7Var;
        this.zbt = 1;
        this.zbz = hh7Var;
        this.zbA = cg7.n;
        this.zbB = lg7.n;
    }

    @Override // com.aibrowser.runtime.kg7
    public final Object i(int i, kg7 kg7Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zbF);
        }
        if (i2 == 2) {
            return new ih7(zbb, "\u0001\u001b\u0000\u0001\u0001d\u001b\u0000\u0007\u0007\u0001ᔉ\u0000\u0002ခ\u0001\u0003ည\u0002\u0004ည\u0003\u0005င\u0005\u0006ᐉ\u0004\u0007Л\bဇ\u0006\tဇ\u0007\nЛ\u000bဈ\b\fЛ\rЛ\u000eင\n\u000f᠌\u000b\u0010ခ\u000e\u0011ဈ\t\u0012င\u000f\u0013ဉ\u0010\u0014Л\u0015\u0013\u0016\u0016\u0017ခ\f\u0018ခ\r\u0019ခ\u0011\u001aင\u0012dင\u0013", new Object[]{"zbd", "zbe", "zbf", "zbg", "zbh", "zbj", "zbi", "zbk", oe7.class, "zbl", "zbm", "zbn", lf7.class, "zbo", "zbq", ge7.class, "zbr", je7.class, "zbs", "zbt", b97.t, "zbw", "zbp", "zbx", "zby", "zbz", ge7.class, "zbA", "zbB", "zbu", "zbv", "zbC", "zbD", "zbE"});
        }
        if (i2 == 3) {
            return new ne7();
        }
        if (i2 == 4) {
            return new wc7(zbb);
        }
        if (i2 == 5) {
            return zbb;
        }
        this.zbF = kg7Var == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
