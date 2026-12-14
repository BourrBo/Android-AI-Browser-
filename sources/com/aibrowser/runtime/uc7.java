package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class uc7 extends kg7 {
    private static final uc7 zbb;
    private int zbd;
    private qg7 zbf;
    private qg7 zbg;
    private qg7 zbh;
    private qg7 zbi;
    private vc7 zbj;
    private byte zbk = 2;
    private String zbe = "";

    static {
        uc7 uc7Var = new uc7();
        zbb = uc7Var;
        kg7.d(uc7.class, uc7Var);
    }

    public uc7() {
        hh7 hh7Var = hh7.n;
        this.zbf = hh7Var;
        this.zbg = hh7Var;
        this.zbh = hh7Var;
        this.zbi = hh7Var;
    }

    @Override // com.aibrowser.runtime.kg7
    public final Object i(int i, kg7 kg7Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zbk);
        }
        if (i2 == 2) {
            return new ih7(zbb, "\u0001\u0006\u0000\u0001\u0001ϫ\u0006\u0000\u0004\u0001\u0001ဈ\u0000\u0002\u001a\u0003\u001a\u0004ᐉ\u0001Ϫ\u001aϫ\u001a", new Object[]{"zbd", "zbe", "zbf", "zbh", "zbj", "zbg", "zbi"});
        }
        if (i2 == 3) {
            return new uc7();
        }
        if (i2 == 4) {
            return new wa7(zbb);
        }
        if (i2 == 5) {
            return zbb;
        }
        this.zbk = kg7Var == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
