package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class l17 extends kg7 {
    private static final l17 zbb;
    private int zbd;
    private xd7 zbf;
    private byte zbg = 2;
    private qg7 zbe = hh7.n;

    static {
        l17 l17Var = new l17();
        zbb = l17Var;
        kg7.d(l17.class, l17Var);
    }

    public static l17 p() {
        return zbb;
    }

    @Override // com.aibrowser.runtime.kg7
    public final Object i(int i, kg7 kg7Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zbg);
        }
        if (i2 == 2) {
            return new ih7(zbb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0002\u0001Л\u0002ᐉ\u0000", new Object[]{"zbd", "zbe", k17.class, "zbf"});
        }
        if (i2 == 3) {
            return new l17();
        }
        if (i2 == 4) {
            return new j17(zbb);
        }
        if (i2 == 5) {
            return zbb;
        }
        this.zbg = kg7Var == null ? (byte) 0 : (byte) 1;
        return null;
    }

    public final xd7 o() {
        xd7 xd7Var = this.zbf;
        return xd7Var == null ? xd7.t() : xd7Var;
    }
}
