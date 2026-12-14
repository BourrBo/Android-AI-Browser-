package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class jc7 extends kg7 {
    private static final jc7 zbb;
    private int zbd;
    private qg7 zbg;
    private qg7 zbh;
    private qg7 zbi;
    private qg7 zbj;
    private ic7 zbk;
    private qg7 zbl;
    private int zbm;
    private int zbn;
    private ad7 zbo;
    private bd7 zbp;
    private qg7 zbq;
    private String zbr;
    private nc7 zbs;
    private int zbt;
    private qg7 zbu;
    private qg7 zbv;
    private byte zbw = 2;
    private String zbe = "";
    private String zbf = "";

    static {
        jc7 jc7Var = new jc7();
        zbb = jc7Var;
        kg7.d(jc7.class, jc7Var);
    }

    public jc7() {
        hh7 hh7Var = hh7.n;
        this.zbg = hh7Var;
        this.zbh = hh7Var;
        this.zbi = hh7Var;
        this.zbj = hh7Var;
        this.zbl = hh7Var;
        this.zbq = hh7Var;
        this.zbr = "";
        this.zbu = hh7Var;
        this.zbv = hh7Var;
    }

    @Override // com.aibrowser.runtime.kg7
    public final Object i(int i, kg7 kg7Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zbw);
        }
        if (i2 == 2) {
            return new ih7(zbb, "\u0000\u0012\u0000\u0001\u0001ϭ\u0012\u0000\b\u0003\u0001Ȉ\u0002Ȉ\u0003Ț\u0004Ț\u0005Ț\u0006Ț\u0007ᐉ\u0000\b\u001b\t\u0004\n\u0004\u000bᐉ\u0001\fᐉ\u0002\r\u001b\u000eȈ\u000fဉ\u0003\u0010\u0004\u0011ȚϭȚ", new Object[]{"zbd", "zbe", "zbf", "zbg", "zbh", "zbi", "zbj", "zbk", "zbl", qf7.class, "zbm", "zbn", "zbo", "zbp", "zbq", mc7.class, "zbr", "zbs", "zbt", "zbu", "zbv"});
        }
        if (i2 == 3) {
            return new jc7();
        }
        if (i2 == 4) {
            return new wa7(zbb);
        }
        if (i2 == 5) {
            return zbb;
        }
        this.zbw = kg7Var == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
