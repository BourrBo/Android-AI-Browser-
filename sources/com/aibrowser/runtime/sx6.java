package com.aibrowser.runtime;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'EF2' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public class sx6 {
    public static final kx6 m;
    public static final mx6 n;
    public static final ox6 o;
    public static final /* synthetic */ sx6[] p;
    public final ux6 k;
    public final byte l;

    /* JADX INFO: Fake field, exist only in values array */
    sx6 EF0;

    /* JADX INFO: Fake field, exist only in values array */
    sx6 EF1;

    /* JADX INFO: Fake field, exist only in values array */
    sx6 EF2;

    static {
        sx6 sx6Var = new sx6("DOUBLE", 0, ux6.n, 1);
        sx6 sx6Var2 = new sx6("FLOAT", 1, ux6.m, 5);
        ux6 ux6Var = ux6.l;
        sx6 sx6Var3 = new sx6("INT64", 2, ux6Var, 0);
        sx6 sx6Var4 = new sx6("UINT64", 3, ux6Var, 0);
        ux6 ux6Var2 = ux6.k;
        sx6 sx6Var5 = new sx6("INT32", 4, ux6Var2, 0);
        sx6 sx6Var6 = new sx6("FIXED64", 5, ux6Var, 1);
        sx6 sx6Var7 = new sx6("FIXED32", 6, ux6Var2, 5);
        sx6 sx6Var8 = new sx6("BOOL", 7, ux6.o, 0);
        kx6 kx6Var = new kx6("STRING", 8, ux6.p, 2);
        m = kx6Var;
        ux6 ux6Var3 = ux6.s;
        mx6 mx6Var = new mx6("GROUP", 9, ux6Var3, 3);
        n = mx6Var;
        ox6 ox6Var = new ox6("MESSAGE", 10, ux6Var3, 2);
        o = ox6Var;
        p = new sx6[]{sx6Var, sx6Var2, sx6Var3, sx6Var4, sx6Var5, sx6Var6, sx6Var7, sx6Var8, kx6Var, mx6Var, ox6Var, new qx6("BYTES", 11, ux6.q, 2), new sx6("UINT32", 12, ux6Var2, 0), new sx6("ENUM", 13, ux6.r, 0), new sx6("SFIXED32", 14, ux6Var2, 5), new sx6("SFIXED64", 15, ux6Var, 1), new sx6("SINT32", 16, ux6Var2, 0), new sx6("SINT64", 17, ux6Var, 0)};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public sx6(String str, int i, ux6 ux6Var, int i2) {
        super(str, i);
        this.k = ux6Var;
        this.l = i2;
    }

    public static sx6 valueOf(String str) {
        return (sx6) Enum.valueOf(sx6.class, str);
    }

    public static sx6[] values() {
        return (sx6[]) p.clone();
    }
}
