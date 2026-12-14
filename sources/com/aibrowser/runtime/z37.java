package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class z37 extends kg7 {
    private static final z37 zbb;
    private int zbd;
    private float zbe;
    private float zbf;
    private float zbg;
    private float zbh;
    private a47 zbi;
    private float zbj;
    private t37 zbk;
    private float zbl;
    private vf7 zbm;
    private vf7 zbn;
    private byte zbo = 2;

    static {
        z37 z37Var = new z37();
        zbb = z37Var;
        kg7.d(z37.class, z37Var);
    }

    public z37() {
        uf7 uf7Var = vf7.l;
        this.zbm = uf7Var;
        this.zbn = uf7Var;
    }

    @Override // com.aibrowser.runtime.kg7
    public final Object i(int i, kg7 kg7Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zbo);
        }
        if (i2 == 2) {
            return new ih7(zbb, "\u0001\n\u0000\u0001\u0001\n\n\u0000\u0000\u0004\u0001ᔁ\u0000\u0002ᔁ\u0001\u0003ᔁ\u0002\u0004ခ\u0003\u0005ခ\u0007\u0006ည\b\u0007ခ\u0005\bဉ\u0006\tᐉ\u0004\nည\t", new Object[]{"zbd", "zbe", "zbf", "zbg", "zbh", "zbl", "zbm", "zbj", "zbk", "zbi", "zbn"});
        }
        if (i2 == 3) {
            return new z37();
        }
        if (i2 == 4) {
            return new v27(zbb);
        }
        if (i2 == 5) {
            return zbb;
        }
        this.zbo = kg7Var == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
