package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ef7 extends kg7 {
    private static final ef7 zbb;
    private int zbd;
    private int zbf;
    private int zbg;
    private qg7 zbi;
    private ff7 zbj;
    private qg7 zbk;
    private ue7 zbl;
    private se7 zbm;
    private qg7 zbn;
    private byte zbo = 2;
    private vf7 zbe = vf7.l;
    private String zbh = "";

    static {
        ef7 ef7Var = new ef7();
        zbb = ef7Var;
        kg7.d(ef7.class, ef7Var);
    }

    public ef7() {
        hh7 hh7Var = hh7.n;
        this.zbi = hh7Var;
        this.zbk = hh7Var;
        this.zbn = hh7Var;
    }

    @Override // com.aibrowser.runtime.kg7
    public final Object i(int i, kg7 kg7Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zbo);
        }
        if (i2 == 2) {
            return new ih7(zbb, "\u0001\n\u0000\u0001\u0001\n\n\u0000\u0003\u0004\u0001ᔊ\u0000\u0002ဈ\u0003\u0003Л\u0004ဉ\u0004\u0005Л\u0006ဉ\u0005\u0007ဉ\u0006\bЛ\tင\u0001\nင\u0002", new Object[]{"zbd", "zbe", "zbh", "zbi", re7.class, "zbj", "zbk", df7.class, "zbl", "zbm", "zbn", cf7.class, "zbf", "zbg"});
        }
        if (i2 == 3) {
            return new ef7();
        }
        if (i2 == 4) {
            return new te7(zbb);
        }
        if (i2 == 5) {
            return zbb;
        }
        this.zbo = kg7Var == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
