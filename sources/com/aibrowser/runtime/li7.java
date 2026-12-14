package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class li7 extends kg7 {
    private static final li7 zbb;
    private int zbd;
    private boolean zbe;
    private int zbf;
    private int zbh;
    private int zbi;
    private int zbj;
    private int zbk;
    private boolean zbg = true;
    private String zbl = "";
    private String zbm = "";

    static {
        li7 li7Var = new li7();
        zbb = li7Var;
        kg7.d(li7.class, li7Var);
    }

    @Override // com.aibrowser.runtime.kg7
    public final Object i(int i, kg7 kg7Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            mi7 mi7Var = mi7.c;
            b97 b97Var = b97.E;
            mi7 mi7Var2 = mi7.b;
            return new ih7(zbb, "\u0001\t\u0000\u0001\u0001\t\t\u0000\u0000\u0000\u0001ဇ\u0000\u0002᠌\u0001\u0003ဇ\u0002\u0004᠌\u0003\u0005᠌\u0004\u0006᠌\u0005\u0007᠌\u0006\bဈ\u0007\tဈ\b", new Object[]{"zbd", "zbe", "zbf", mi7Var, "zbg", "zbh", b97Var, "zbi", mi7Var2, "zbj", mi7Var2, "zbk", mi7Var2, "zbl", "zbm"});
        }
        if (i2 == 3) {
            return new li7();
        }
        if (i2 == 4) {
            return new fi7(zbb);
        }
        if (i2 != 5) {
            return null;
        }
        return zbb;
    }
}
