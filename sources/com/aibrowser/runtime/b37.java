package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class b37 extends kg7 {
    private static final b37 zbb;
    private int zbd;
    private qg7 zbe = hh7.n;
    private a37 zbf;
    private float zbg;
    private int zbh;
    private boolean zbi;
    private boolean zbj;

    static {
        b37 b37Var = new b37();
        zbb = b37Var;
        kg7.d(b37.class, b37Var);
        z27 z27VarO = z27.o();
        vh7 vh7Var = vh7.m;
        if (z27VarO != null) {
            return;
        }
        lw.n("Null containingTypeDefaultInstance");
    }

    @Override // com.aibrowser.runtime.kg7
    public final Object i(int i, kg7 kg7Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ih7(zbb, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001\u001b\u0002ဇ\u0003\u0003ဉ\u0000\u0004ခ\u0001\u0005ဇ\u0004\u0006᠌\u0002", new Object[]{"zbd", "zbe", a37.class, "zbi", "zbf", "zbg", "zbj", "zbh", f17.o});
        }
        if (i2 == 3) {
            return new b37();
        }
        if (i2 == 4) {
            return new v27(zbb);
        }
        if (i2 != 5) {
            return null;
        }
        return zbb;
    }
}
