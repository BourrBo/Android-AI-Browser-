package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class nb7 extends hg7 {
    private static final nb7 zbd;
    private int zbe;
    private long zbf;
    private ia7 zbg;
    private la7 zbh;
    private byte zbj = 2;
    private qg7 zbi = hh7.n;

    static {
        nb7 nb7Var = new nb7();
        zbd = nb7Var;
        kg7.d(nb7.class, nb7Var);
    }

    @Override // com.aibrowser.runtime.kg7
    public final Object i(int i, kg7 kg7Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zbj);
        }
        if (i2 == 2) {
            return new ih7(zbd, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001ဂ\u0000\u0002ဉ\u0001\u0003\u001b\u0004ဉ\u0002", new Object[]{"zbe", "zbf", "zbg", "zbi", ma7.class, "zbh"});
        }
        if (i2 == 3) {
            return new nb7();
        }
        if (i2 == 4) {
            return new h17(zbd);
        }
        if (i2 == 5) {
            return zbd;
        }
        this.zbj = kg7Var == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
