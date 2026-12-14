package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class m77 extends kg7 {
    private static final m77 zbb;
    private int zbd;
    private Object zbf;
    private r87 zbg;
    private boolean zbh;
    private da7 zbi;
    private u97 zbj;
    private h87 zbk;
    private int zbl;
    private int zbe = 0;
    private byte zbm = 2;

    static {
        m77 m77Var = new m77();
        zbb = m77Var;
        kg7.d(m77.class, m77Var);
    }

    public static j77 p() {
        return (j77) zbb.k();
    }

    public static /* synthetic */ void q(m77 m77Var, u97 u97Var) {
        m77Var.zbj = u97Var;
        m77Var.zbd |= 8;
    }

    public static /* synthetic */ void r(m77 m77Var, r87 r87Var) {
        m77Var.zbg = r87Var;
        m77Var.zbd |= 1;
    }

    @Override // com.aibrowser.runtime.kg7
    public final Object i(int i, kg7 kg7Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zbm);
        }
        if (i2 == 2) {
            return new ih7(zbb, "\u0001\b\u0001\u0001\u0001\b\b\u0000\u0000\u0001\u0001ᐉ\u0000\u0002ဇ\u0001\u0003ဉ\u0003\u0004ဉ\u0002\u0005:\u0000\u0006:\u0000\u0007ဉ\u0004\bင\u0005", new Object[]{"zbf", "zbe", "zbd", "zbg", "zbh", "zbj", "zbi", "zbk", "zbl"});
        }
        if (i2 == 3) {
            return new m77();
        }
        if (i2 == 4) {
            return new j77(zbb);
        }
        if (i2 == 5) {
            return zbb;
        }
        this.zbm = kg7Var == null ? (byte) 0 : (byte) 1;
        return null;
    }

    public final int o() {
        return this.zbl;
    }

    public final boolean s() {
        if (this.zbe == 6) {
            return ((Boolean) this.zbf).booleanValue();
        }
        return false;
    }

    public final boolean t() {
        if (this.zbe == 5) {
            return ((Boolean) this.zbf).booleanValue();
        }
        return false;
    }

    public final boolean u() {
        return (this.zbd & 32) != 0;
    }
}
