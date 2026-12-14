package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class kc7 extends kg7 {
    private static final kc7 zbb;
    private int zbd;
    private qg7 zbe;
    private qg7 zbf;
    private qg7 zbg;
    private int zbh;
    private qg7 zbi;
    private qg7 zbj;
    private qg7 zbk;
    private qg7 zbl;
    private qg7 zbm;
    private int zbn;
    private boolean zbo;
    private ad7 zbp;
    private bd7 zbq;
    private qg7 zbr;
    private nc7 zbs;
    private String zbt;
    private String zbu;
    private oc7 zbv;
    private qg7 zbw;
    private byte zbx = 2;

    static {
        kc7 kc7Var = new kc7();
        zbb = kc7Var;
        kg7.d(kc7.class, kc7Var);
    }

    public kc7() {
        hh7 hh7Var = hh7.n;
        this.zbe = hh7Var;
        this.zbf = hh7Var;
        this.zbg = hh7Var;
        this.zbi = hh7Var;
        this.zbj = hh7Var;
        this.zbk = hh7Var;
        this.zbl = hh7Var;
        this.zbm = hh7Var;
        this.zbr = hh7Var;
        this.zbt = "";
        this.zbu = "";
        this.zbw = hh7Var;
    }

    @Override // com.aibrowser.runtime.kg7
    public final Object i(int i, kg7 kg7Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zbx);
        }
        if (i2 == 2) {
            return new ih7(zbb, "\u0000\u0013\u0000\u0001\u0001Ϫ\u0013\u0000\n\b\u0001Л\u0006Л\u0007Л\b\u0004\tЛ\nȚ\u000b\u0004\fᐉ\u0000\rᐉ\u0001\u000eЛ\u000fȚ\u0010Ț\u0011Ț\u0012ဉ\u0002\u0013Ȉ\u0014Ȉ\u0015\u0007ϩᐉ\u0003Ϫ\u001b", new Object[]{"zbd", "zbe", jc7.class, "zbf", sc7.class, "zbg", uc7.class, "zbh", "zbi", xc7.class, "zbj", "zbn", "zbp", "zbq", "zbr", lc7.class, "zbk", "zbl", "zbm", "zbs", "zbt", "zbu", "zbo", "zbv", "zbw", qf7.class});
        }
        if (i2 == 3) {
            return new kc7();
        }
        if (i2 == 4) {
            return new wa7(zbb);
        }
        if (i2 == 5) {
            return zbb;
        }
        this.zbx = kg7Var == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
