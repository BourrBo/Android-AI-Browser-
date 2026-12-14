package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class x17 extends hg7 {
    private static final x17 zbd;
    private int zbe;
    private int zbf;
    private int zbg;
    private q17 zbh;
    private int zbj;
    private int zbk;
    private qg7 zbl;
    private s17 zbm;
    private String zbn;
    private qg7 zbo;
    private long zbp;
    private byte zbq = 2;
    private String zbi = "";

    static {
        x17 x17Var = new x17();
        zbd = x17Var;
        kg7.d(x17.class, x17Var);
    }

    public x17() {
        hh7 hh7Var = hh7.n;
        this.zbl = hh7Var;
        this.zbn = "";
        this.zbo = hh7Var;
    }

    public static x17 o() {
        return zbd;
    }

    @Override // com.aibrowser.runtime.kg7
    public final Object i(int i, kg7 kg7Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zbq);
        }
        if (i2 == 2) {
            return new ih7(zbd, "\u0001\u000b\u0000\u0001\u0001\u000b\u000b\u0000\u0002\u0003\u0001င\u0000\u0002င\u0001\u0003ᐉ\u0002\u0004ဈ\u0003\u0005င\u0004\u0006င\u0005\u0007Л\bᐉ\u0006\tဈ\u0007\n\u001a\u000bဂ\b", new Object[]{"zbe", "zbf", "zbg", "zbh", "zbi", "zbj", "zbk", "zbl", w17.class, "zbm", "zbn", "zbo", "zbp"});
        }
        if (i2 == 3) {
            return new x17();
        }
        if (i2 == 4) {
            return new h17(zbd);
        }
        if (i2 == 5) {
            return zbd;
        }
        this.zbq = kg7Var == null ? (byte) 0 : (byte) 1;
        return null;
    }

    public final qg7 p() {
        return this.zbl;
    }
}
