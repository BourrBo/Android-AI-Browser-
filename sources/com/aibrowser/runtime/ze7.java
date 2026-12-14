package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ze7 extends kg7 {
    private static final ze7 zbb;
    private int zbd;
    private int zbe;
    private ge7 zbg;
    private ge7 zbh;
    private float zbj;
    private ge7 zbl;
    private ge7 zbm;
    private pe7 zbn;
    private bf7 zbp;
    private byte zbq = 2;
    private og7 zbf = lg7.n;
    private String zbi = "";
    private qg7 zbk = hh7.n;
    private boolean zbo = true;

    static {
        ze7 ze7Var = new ze7();
        zbb = ze7Var;
        kg7.d(ze7.class, ze7Var);
    }

    @Override // com.aibrowser.runtime.kg7
    public final Object i(int i, kg7 kg7Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zbq);
        }
        if (i2 == 2) {
            return new ih7(zbb, "\u0001\f\u0000\u0001\u0001\f\f\u0000\u0002\b\u0001ᔄ\u0000\u0002ᔉ\u0001\u0003ᐉ\u0002\u0004ဈ\u0003\u0005ခ\u0004\u0006ᐉ\u0005\u0007ᐉ\u0006\bᐉ\u0007\tဇ\b\nᐉ\t\u000bЛ\f\u0016", new Object[]{"zbd", "zbe", "zbg", "zbh", "zbi", "zbj", "zbl", "zbm", "zbn", "zbo", "zbp", "zbk", je7.class, "zbf"});
        }
        if (i2 == 3) {
            return new ze7();
        }
        if (i2 == 4) {
            return new te7(zbb);
        }
        if (i2 == 5) {
            return zbb;
        }
        this.zbq = kg7Var == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
