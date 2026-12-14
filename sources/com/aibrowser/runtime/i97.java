package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class i97 extends kg7 {
    private static final i97 zbb;
    private int zbd;
    private ba7 zbe;
    private ed7 zbf;
    private c77 zbg;
    private y97 zbh;
    private m97 zbi;
    private k97 zbj;
    private w97 zbk;
    private byte zbl = 2;

    static {
        i97 i97Var = new i97();
        zbb = i97Var;
        kg7.d(i97.class, i97Var);
    }

    @Override // com.aibrowser.runtime.kg7
    public final Object i(int i, kg7 kg7Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zbl);
        }
        if (i2 == 2) {
            return new ih7(zbb, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0001\u0001ဉ\u0000\u0002ဉ\u0001\u0003ᐉ\u0002\u0004ဉ\u0003\u0005ဉ\u0004\u0006ဉ\u0005\u0007ဉ\u0006", new Object[]{"zbd", "zbe", "zbf", "zbg", "zbh", "zbi", "zbj", "zbk"});
        }
        if (i2 == 3) {
            return new i97();
        }
        if (i2 == 4) {
            return new d87(zbb);
        }
        if (i2 == 5) {
            return zbb;
        }
        this.zbl = kg7Var == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
