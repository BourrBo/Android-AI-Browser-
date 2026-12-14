package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class f67 extends kg7 {
    private static final f67 zbb;
    private int zbd;
    private Object zbf;
    private boolean zbg;
    private hb7 zbh;
    private boolean zbi;
    private pa7 zbj;
    private float zbk;
    private boolean zbl;
    private boolean zbm;
    private boolean zbo;
    private float zbp;
    private int zbq;
    private e77 zbr;
    private int zbe = 0;
    private byte zbs = 2;
    private int zbn = -1;

    static {
        f67 f67Var = new f67();
        zbb = f67Var;
        kg7.d(f67.class, f67Var);
    }

    @Override // com.aibrowser.runtime.kg7
    public final Object i(int i, kg7 kg7Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zbs);
        }
        if (i2 == 2) {
            return new ih7(zbb, "\u0004\u000e\u0001\u0001\u0001\u000e\u000e\u0000\u0000\u0001\u0001м\u0000\u0002ဉ\u0001\u0003ဉ\u0003\u0004ဇ\u0006\u0005င\u0007\u0006ဇ\b\u0007ဇ\u0000\bခ\t\tင\n\nဇ\u0002\u000bဉ\u000b\fခ\u0004\rဇ\u0005\u000e<\u0000", new Object[]{"zbf", "zbe", "zbd", q37.class, "zbh", "zbj", "zbm", "zbn", "zbo", "zbg", "zbp", "zbq", "zbi", "zbr", "zbk", "zbl", f87.class});
        }
        if (i2 == 3) {
            return new f67();
        }
        if (i2 == 4) {
            return new i57(zbb);
        }
        if (i2 == 5) {
            return zbb;
        }
        this.zbs = kg7Var == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
