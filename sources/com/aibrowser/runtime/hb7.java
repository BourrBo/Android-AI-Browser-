package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class hb7 extends kg7 {
    private static final hb7 zbb;
    private int zbd;
    private gb7 zbg;
    private ra7 zbh;
    private ra7 zbi;
    private b67 zbj;
    private float zbm;
    private qg7 zbn;
    private qg7 zbo;
    private boolean zbp;
    private yh7 zbq;
    private int zbr;
    private String zbe = "";
    private String zbf = "";
    private String zbk = "en";
    private int zbl = -1;

    static {
        hb7 hb7Var = new hb7();
        zbb = hb7Var;
        kg7.d(hb7.class, hb7Var);
    }

    public hb7() {
        hh7 hh7Var = hh7.n;
        this.zbn = hh7Var;
        this.zbo = hh7Var;
        this.zbr = -1;
    }

    public static fb7 o() {
        return (fb7) zbb.k();
    }

    public static /* synthetic */ void p(hb7 hb7Var) {
        hb7Var.zbd |= 1;
        hb7Var.zbe = "PassThroughCoarseClassifier";
    }

    @Override // com.aibrowser.runtime.kg7
    public final Object i(int i, kg7 kg7Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ih7(zbb, "\u0001\u000e\u0000\u0001\u0001\u000f\u000e\u0000\u0002\u0000\u0001ဈ\u0000\u0002င\u0007\u0003ခ\b\u0004\u001a\u0005\u001a\u0006ဉ\u0002\bဇ\t\tဉ\n\nဉ\u0003\u000bဈ\u0006\fဉ\u0004\rင\u000b\u000eဉ\u0005\u000fဈ\u0001", new Object[]{"zbd", "zbe", "zbl", "zbm", "zbn", "zbo", "zbg", "zbp", "zbq", "zbh", "zbk", "zbi", "zbr", "zbj", "zbf"});
        }
        if (i2 == 3) {
            return new hb7();
        }
        if (i2 == 4) {
            return new fb7(zbb);
        }
        if (i2 != 5) {
            return null;
        }
        return zbb;
    }
}
