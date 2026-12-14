package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class pe7 extends kg7 {
    private static final pe7 zbb;
    private int zbd;
    private vf7 zbe;
    private vf7 zbf;
    private vf7 zbg;
    private ge7 zbh;
    private String zbi;
    private byte zbj = 2;

    static {
        pe7 pe7Var = new pe7();
        zbb = pe7Var;
        kg7.d(pe7.class, pe7Var);
    }

    public pe7() {
        uf7 uf7Var = vf7.l;
        this.zbe = uf7Var;
        this.zbf = uf7Var;
        this.zbg = uf7Var;
        this.zbi = "";
    }

    @Override // com.aibrowser.runtime.kg7
    public final Object i(int i, kg7 kg7Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zbj);
        }
        if (i2 == 2) {
            return new ih7(zbb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0002\u0001ᔊ\u0000\u0002ည\u0001\u0003ည\u0002\u0004ᐉ\u0003\u0005ဈ\u0004", new Object[]{"zbd", "zbe", "zbf", "zbg", "zbh", "zbi"});
        }
        if (i2 == 3) {
            return new pe7();
        }
        if (i2 == 4) {
            return new wc7(zbb);
        }
        if (i2 == 5) {
            return zbb;
        }
        this.zbj = kg7Var == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
