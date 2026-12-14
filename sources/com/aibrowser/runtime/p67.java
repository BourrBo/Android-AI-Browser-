package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class p67 extends kg7 {
    private static final p67 zbb;
    private Object zbe;
    private int zbd = 0;
    private byte zbg = 2;
    private qg7 zbf = hh7.n;

    static {
        p67 p67Var = new p67();
        zbb = p67Var;
        kg7.d(p67.class, p67Var);
    }

    @Override // com.aibrowser.runtime.kg7
    public final Object i(int i, kg7 kg7Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zbg);
        }
        if (i2 == 2) {
            return new ih7(zbb, "\u0004\u0002\u0001\u0000\u0001\u0003\u0002\u0000\u0001\u0001\u0001:\u0000\u0003Л", new Object[]{"zbe", "zbd", "zbf", s27.class});
        }
        if (i2 == 3) {
            return new p67();
        }
        if (i2 == 4) {
            return new m67(zbb);
        }
        if (i2 == 5) {
            return zbb;
        }
        this.zbg = kg7Var == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
