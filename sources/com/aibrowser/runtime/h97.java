package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class h97 extends kg7 {
    private static final h97 zbb;
    private int zbd;
    private int zbe;
    private q37 zbf;
    private jb7 zbg;
    private x87 zbh;
    private xh7 zbi;
    private byte zbj = 2;

    static {
        h97 h97Var = new h97();
        zbb = h97Var;
        kg7.d(h97.class, h97Var);
    }

    @Override // com.aibrowser.runtime.kg7
    public final Object i(int i, kg7 kg7Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zbj);
        }
        if (i2 == 2) {
            return new ih7(zbb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0001\u0001ဉ\u0002\u0002ဉ\u0003\u0003᠌\u0000\u0004ဉ\u0004\u0005ᐉ\u0001", new Object[]{"zbd", "zbg", "zbh", "zbe", b97.c, "zbi", "zbf"});
        }
        if (i2 == 3) {
            return new h97();
        }
        if (i2 == 4) {
            return new d87(zbb);
        }
        if (i2 == 5) {
            return zbb;
        }
        this.zbj = kg7Var == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
