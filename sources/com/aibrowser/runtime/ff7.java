package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ff7 extends kg7 {
    private static final ff7 zbb;
    private int zbd;
    private int zbe;
    private int zbf;
    private float zbg;
    private float zbh;
    private int zbi;
    private int zbj;
    private int zbk;
    private int zbl;
    private int zbm;
    private float zbo;
    private float zbq;
    private qg7 zbr;
    private ng7 zbs;
    private ng7 zbt;
    private qg7 zbu;
    private ng7 zbv;
    private ng7 zbw;
    private String zbn = "";
    private String zbp = "";

    static {
        ff7 ff7Var = new ff7();
        zbb = ff7Var;
        kg7.d(ff7.class, ff7Var);
    }

    public ff7() {
        hh7 hh7Var = hh7.n;
        this.zbr = hh7Var;
        cg7 cg7Var = cg7.n;
        this.zbs = cg7Var;
        this.zbt = cg7Var;
        this.zbu = hh7Var;
        this.zbv = cg7Var;
        this.zbw = cg7Var;
    }

    @Override // com.aibrowser.runtime.kg7
    public final Object i(int i, kg7 kg7Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ih7(zbb, "\u0001\u0013\u0000\u0001\u0001\u0013\u0013\u0000\u0006\u0000\u0001င\u0000\u0002င\u0001\u0003ခ\u0002\u0004ခ\u0003\u0005င\u0004\u0006င\u0005\u0007င\u0006\bင\u0007\tင\b\nဈ\u000b\u000b\u001a\fဈ\t\rခ\n\u000eခ\f\u000f$\u0010$\u0011\u001a\u0012$\u0013$", new Object[]{"zbd", "zbe", "zbf", "zbg", "zbh", "zbi", "zbj", "zbk", "zbl", "zbm", "zbp", "zbr", "zbn", "zbo", "zbq", "zbs", "zbt", "zbu", "zbv", "zbw"});
        }
        if (i2 == 3) {
            return new ff7();
        }
        if (i2 == 4) {
            return new te7(zbb);
        }
        if (i2 != 5) {
            return null;
        }
        return zbb;
    }
}
