package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class w17 extends hg7 {
    private static final w17 zbd;
    private int zbD;
    private p17 zbE;
    private i17 zbF;
    private int zbG;
    private int zbe;
    private m17 zbh;
    private q17 zbi;
    private int zbk;
    private wd7 zbl;
    private float zbm;
    private float zbn;
    private float zbo;
    private float zbp;
    private float zbq;
    private s17 zbs;
    private n17 zbu;
    private u17 zbv;
    private v17 zbw;
    private int zbx;
    private long zby;
    private qf7 zbz;
    private byte zbH = 2;
    private int zbf = -1;
    private og7 zbg = lg7.n;
    private int zbj = 2;
    private String zbr = "";
    private String zbt = "";
    private String zbA = "";
    private qg7 zbB = hh7.n;
    private ng7 zbC = cg7.n;

    static {
        w17 w17Var = new w17();
        zbd = w17Var;
        kg7.d(w17.class, w17Var);
    }

    @Override // com.aibrowser.runtime.kg7
    public final Object i(int i, kg7 kg7Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zbH);
        }
        if (i2 == 2) {
            return new ih7(zbd, "\u0001\u001c\u0000\u0001\u0001 \u001c\u0000\u0003\u0005\u0001င\u0000\u0002ᐉ\u0001\u0003ᐉ\u0002\u0004᠌\u0003\u0005᠌\u0004\u0006ဉ\u0005\u0007ခ\t\bဈ\u000b\rᐉ\f\u000eခ\u0006\u000fဈ\r\u0010ᐉ\u000e\u0011ဉ\u000f\u0012ဉ\u0010\u0013င\u0011\u0014ဂ\u0012\u0015ဉ\u0013\u0016ခ\b\u0017ဈ\u0014\u0018\u001a\u0019\u0013\u001aင\u0015\u001bခ\u0007\u001cဉ\u0016\u001d'\u001eᐉ\u0017\u001fခ\n င\u0018", new Object[]{"zbe", "zbf", "zbh", "zbi", "zbj", f17.g, "zbk", f17.f, "zbl", "zbp", "zbr", "zbs", "zbm", "zbt", "zbu", "zbv", "zbw", "zbx", "zby", "zbz", "zbo", "zbA", "zbB", "zbC", "zbD", "zbn", "zbE", "zbg", "zbF", "zbq", "zbG"});
        }
        if (i2 == 3) {
            return new w17();
        }
        if (i2 == 4) {
            return new h17(zbd);
        }
        if (i2 == 5) {
            return zbd;
        }
        this.zbH = kg7Var == null ? (byte) 0 : (byte) 1;
        return null;
    }

    public final String o() {
        return this.zbt;
    }

    public final int p() {
        int iB = oc8.b(this.zbj);
        if (iB == 0) {
            return 3;
        }
        return iB;
    }

    public final float q() {
        return this.zbp;
    }

    public final int r() {
        return this.zbf;
    }

    public final m17 s() {
        m17 m17Var = this.zbh;
        return m17Var == null ? m17.s() : m17Var;
    }

    public final s17 t() {
        s17 s17Var = this.zbs;
        return s17Var == null ? s17.o() : s17Var;
    }
}
