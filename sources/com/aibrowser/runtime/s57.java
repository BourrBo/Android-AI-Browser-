package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class s57 extends kg7 {
    private static final s57 zbb;
    private int zbd;
    private u57 zbe;
    private z57 zbf;
    private r57 zbg;
    private k57 zbh;
    private f57 zbi;
    private x57 zbj;
    private m57 zbk;

    static {
        s57 s57Var = new s57();
        zbb = s57Var;
        kg7.d(s57.class, s57Var);
    }

    @Override // com.aibrowser.runtime.kg7
    public final Object i(int i, kg7 kg7Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ih7(zbb, "\u0000\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဉ\u0003\u0005ဉ\u0004\u0006ဉ\u0005\u0007ဉ\u0006", new Object[]{"zbd", "zbe", "zbf", "zbg", "zbh", "zbi", "zbj", "zbk"});
        }
        if (i2 == 3) {
            return new s57();
        }
        if (i2 == 4) {
            return new i57(zbb);
        }
        if (i2 != 5) {
            return null;
        }
        return zbb;
    }
}
