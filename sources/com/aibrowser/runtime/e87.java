package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class e87 extends hg7 {
    private static final e87 zbd;
    private si7 zbA;
    private ob7 zbC;
    private db7 zbD;
    private ib7 zbE;
    private bj7 zbF;
    private x17 zbG;
    private tf7 zbH;
    private dd7 zbJ;
    private ie7 zbK;
    private s47 zbL;
    private s47 zbM;
    private s47 zbN;
    private int zbe;
    private int zbf;
    private long zbg;
    private ha7 zbh;
    private ob7 zbi;
    private db7 zbj;
    private za7 zbk;
    private int zbl;
    private j27 zbm;
    private ef7 zbn;
    private q27 zbo;
    private lb7 zbp;
    private i97 zbq;
    private c87 zbr;
    private s77 zbs;
    private b57 zbt;
    private u87 zbu;
    private boolean zbv;
    private l67 zbw;
    private y37 zbx;
    private f37 zby;
    private b77 zbz;
    private byte zbO = 2;
    private qg7 zbB = hh7.n;
    private String zbI = "";

    static {
        e87 e87Var = new e87();
        zbd = e87Var;
        kg7.d(e87.class, e87Var);
    }

    public static e87 o() {
        return zbd;
    }

    public static e87 p(byte[] bArr, yf7 yf7Var) {
        return (e87) kg7.m(zbd, bArr, yf7Var);
    }

    @Override // com.aibrowser.runtime.kg7
    public final Object i(int i, kg7 kg7Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zbO);
        }
        if (i2 == 2) {
            return new ih7(zbd, "\u0001\"\u0000\u0002\u0001'\"\u0000\u0001\t\u0001ဂ\u0000\u0002ဉ\u0001\u0003ᐉ\u0002\u0004ဉ\u0003\u0005ဉ\u0004\u0006᠌\u0005\u0007ᐉ\u0006\bᐉ\u0007\tᐉ\b\nဉ\t\u000bᐉ\n\fဉ\u000e\rဉ\u000b\u000eဉ\r\u0010ဇ\u000f\u0011ဉ\u0010\u0012ဉ\f\u0013ᐉ\u0011\u0014ဉ\u0012\u0015ᐉ\u0013\u0016ဉ\u0014\u0018\u001b\u0019ဉ\u0017\u001aဉ\u0018\u001bᐉ\u0015\u001eဉ\u0016\u001fᐉ\u0019!ဉ\u001a\"ဈ\u001b#ဉ\u001c$ဉ\u001d%ဉ\u001e&ဉ\u001f'ဉ ", new Object[]{"zbe", "zbf", "zbg", "zbh", "zbi", "zbj", "zbk", "zbl", f17.E, "zbm", "zbn", "zbo", "zbp", "zbq", "zbu", "zbr", "zbt", "zbv", "zbw", "zbs", "zbx", "zby", "zbz", "zbA", "zbB", l87.class, "zbE", "zbF", "zbC", "zbD", "zbG", "zbH", "zbI", "zbJ", "zbK", "zbL", "zbM", "zbN"});
        }
        if (i2 == 3) {
            return new e87();
        }
        if (i2 == 4) {
            return new h17(zbd);
        }
        if (i2 == 5) {
            return zbd;
        }
        this.zbO = kg7Var == null ? (byte) 0 : (byte) 1;
        return null;
    }

    public final x17 q() {
        x17 x17Var = this.zbG;
        return x17Var == null ? x17.o() : x17Var;
    }
}
