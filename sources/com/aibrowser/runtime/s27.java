package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class s27 extends hg7 {
    private static final s27 zbd;
    private int zbe;
    private Object zbg;
    private Object zbi;
    private vf7 zbl;
    private yh7 zbm;
    private int zbn;
    private int zbo;
    private boolean zbp;
    private int zbq;
    private vf7 zbr;
    private int zbf = 0;
    private int zbh = 0;
    private byte zbs = 2;
    private String zbj = "FaceAttributesClientBrainEmbedder";
    private String zbk = "";

    static {
        s27 s27Var = new s27();
        zbd = s27Var;
        kg7.d(s27.class, s27Var);
    }

    public s27() {
        uf7 uf7Var = vf7.l;
        this.zbl = uf7Var;
        this.zbp = true;
        this.zbq = 1;
        this.zbr = uf7Var;
    }

    @Override // com.aibrowser.runtime.kg7
    public final Object i(int i, kg7 kg7Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zbs);
        }
        if (i2 == 2) {
            return new ih7(zbd, "\u0004\r\u0002\u0001\u0002\u0010\r\u0000\u0000\u0001\u0002<\u0000\u0003;\u0000\u0004ဇ\u0006\u0005᠌\u0007\u0007м\u0001\b;\u0001\tဈ\u0000\nဈ\u0001\fင\u0004\rဉ\u0003\u000eည\b\u000fည\u0002\u0010င\u0005", new Object[]{"zbg", "zbf", "zbi", "zbh", "zbe", z17.class, "zbp", "zbq", f17.n, z27.class, "zbj", "zbk", "zbn", "zbm", "zbr", "zbl", "zbo"});
        }
        if (i2 == 3) {
            return new s27();
        }
        if (i2 == 4) {
            return new h17(zbd);
        }
        if (i2 == 5) {
            return zbd;
        }
        this.zbs = kg7Var == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
