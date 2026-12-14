package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class vd7 extends kg7 {
    private static final vd7 zbb;
    private int zbd;
    private ud7 zbe;
    private double zbf;
    private boolean zbg;
    private xd7 zbh;
    private byte zbi = 2;

    static {
        vd7 vd7Var = new vd7();
        zbb = vd7Var;
        kg7.d(vd7.class, vd7Var);
    }

    public static vd7 o() {
        return zbb;
    }

    @Override // com.aibrowser.runtime.kg7
    public final Object i(int i, kg7 kg7Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zbi);
        }
        if (i2 == 2) {
            return new ih7(zbb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0001\u0001ဉ\u0000\u0002က\u0001\u0003ဇ\u0002\u0004ᐉ\u0003", new Object[]{"zbd", "zbe", "zbf", "zbg", "zbh"});
        }
        if (i2 == 3) {
            return new vd7();
        }
        if (i2 == 4) {
            return new wc7(zbb);
        }
        if (i2 == 5) {
            return zbb;
        }
        this.zbi = kg7Var == null ? (byte) 0 : (byte) 1;
        return null;
    }

    public final xd7 p() {
        xd7 xd7Var = this.zbh;
        return xd7Var == null ? xd7.t() : xd7Var;
    }
}
