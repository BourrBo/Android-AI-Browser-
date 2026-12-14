package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class xd7 extends kg7 {
    private static final xd7 zbb;
    private int zbd;
    private int zbe;
    private int zbf;
    private int zbg;
    private int zbh;
    private float zbi;
    private byte zbj = 2;

    static {
        xd7 xd7Var = new xd7();
        zbb = xd7Var;
        kg7.d(xd7.class, xd7Var);
    }

    public static xd7 t() {
        return zbb;
    }

    @Override // com.aibrowser.runtime.kg7
    public final Object i(int i, kg7 kg7Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zbj);
        }
        if (i2 == 2) {
            return new ih7(zbb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0004\u0001ᔄ\u0000\u0002ᔄ\u0001\u0003ᔄ\u0002\u0004ᔄ\u0003\u0005ခ\u0004", new Object[]{"zbd", "zbe", "zbf", "zbg", "zbh", "zbi"});
        }
        if (i2 == 3) {
            return new xd7();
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

    public final float o() {
        return this.zbi;
    }

    public final int p() {
        return this.zbh;
    }

    public final int q() {
        return this.zbe;
    }

    public final int r() {
        return this.zbf;
    }

    public final int s() {
        return this.zbg;
    }
}
