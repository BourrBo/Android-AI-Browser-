package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class m17 extends kg7 {
    private static final m17 zbb;
    private Object zbe;
    private int zbd = 0;
    private byte zbf = 2;

    static {
        m17 m17Var = new m17();
        zbb = m17Var;
        kg7.d(m17.class, m17Var);
    }

    public static m17 s() {
        return zbb;
    }

    @Override // com.aibrowser.runtime.kg7
    public final Object i(int i, kg7 kg7Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zbf);
        }
        if (i2 == 2) {
            return new ih7(zbb, "\u0001\u0003\u0001\u0000\u0001\u0003\u0003\u0000\u0000\u0003\u0001м\u0000\u0002м\u0000\u0003м\u0000", new Object[]{"zbe", "zbd", l17.class, xd7.class, vd7.class});
        }
        if (i2 == 3) {
            return new m17();
        }
        if (i2 == 4) {
            return new j17(zbb);
        }
        if (i2 == 5) {
            return zbb;
        }
        this.zbf = kg7Var == null ? (byte) 0 : (byte) 1;
        return null;
    }

    public final boolean o() {
        return this.zbd == 1;
    }

    public final vd7 p() {
        return this.zbd == 3 ? (vd7) this.zbe : vd7.o();
    }

    public final xd7 q() {
        return this.zbd == 2 ? (xd7) this.zbe : xd7.t();
    }

    public final l17 r() {
        return this.zbd == 1 ? (l17) this.zbe : l17.p();
    }

    public final boolean t() {
        return this.zbd == 3;
    }
}
