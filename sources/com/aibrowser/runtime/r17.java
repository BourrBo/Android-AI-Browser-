package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class r17 extends kg7 {
    private static final r17 zbb;
    private int zbd;
    private byte zbg = 2;
    private String zbe = "";
    private float zbf = 1.0f;

    static {
        r17 r17Var = new r17();
        zbb = r17Var;
        kg7.d(r17.class, r17Var);
    }

    @Override // com.aibrowser.runtime.kg7
    public final Object i(int i, kg7 kg7Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zbg);
        }
        if (i2 == 2) {
            return new ih7(zbb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0001\u0001ᔈ\u0000\u0002ခ\u0001", new Object[]{"zbd", "zbe", "zbf"});
        }
        if (i2 == 3) {
            return new r17();
        }
        if (i2 == 4) {
            return new j17(zbb);
        }
        if (i2 == 5) {
            return zbb;
        }
        this.zbg = kg7Var == null ? (byte) 0 : (byte) 1;
        return null;
    }

    public final float o() {
        return this.zbf;
    }

    public final String p() {
        return this.zbe;
    }
}
