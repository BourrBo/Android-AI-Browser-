package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class f87 extends kg7 {
    private static final f87 zbb;
    private int zbd;
    private b67 zbe;
    private ra7 zbf;
    private String zbg = "en";
    private int zbh = -1;
    private float zbi;
    private qg7 zbj;
    private qg7 zbk;
    private int zbl;
    private yh7 zbm;

    static {
        f87 f87Var = new f87();
        zbb = f87Var;
        kg7.d(f87.class, f87Var);
    }

    public f87() {
        hh7 hh7Var = hh7.n;
        this.zbj = hh7Var;
        this.zbk = hh7Var;
        this.zbl = -1;
    }

    @Override // com.aibrowser.runtime.kg7
    public final Object i(int i, kg7 kg7Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ih7(zbb, "\u0004\t\u0000\u0001\u0001\t\t\u0000\u0002\u0000\u0001ဉ\u0001\u0002ဈ\u0002\u0003င\u0003\u0004ခ\u0004\u0005\u001a\u0006\u001a\u0007င\u0005\bဉ\u0006\tဉ\u0000", new Object[]{"zbd", "zbf", "zbg", "zbh", "zbi", "zbj", "zbk", "zbl", "zbm", "zbe"});
        }
        if (i2 == 3) {
            return new f87();
        }
        if (i2 == 4) {
            return new d87(zbb);
        }
        if (i2 != 5) {
            return null;
        }
        return zbb;
    }
}
