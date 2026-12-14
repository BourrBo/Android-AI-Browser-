package com.aibrowser.runtime;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'EF0' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class vh7 {
    public static final vh7 m;
    public static final vh7 n;
    public static final vh7 o;
    public static final vh7 p;
    public static final /* synthetic */ vh7[] q;
    public final wh7 k;
    public final byte l;

    /* JADX INFO: Fake field, exist only in values array */
    vh7 EF1;

    /* JADX INFO: Fake field, exist only in values array */
    vh7 EF2;

    /* JADX INFO: Fake field, exist only in values array */
    vh7 EF0;

    static {
        vh7 vh7Var = new vh7("DOUBLE", 0, wh7.n, 1);
        vh7 vh7Var2 = new vh7("FLOAT", 1, wh7.m, 5);
        wh7 wh7Var = wh7.l;
        vh7 vh7Var3 = new vh7("INT64", 2, wh7Var, 0);
        vh7 vh7Var4 = new vh7("UINT64", 3, wh7Var, 0);
        wh7 wh7Var2 = wh7.k;
        vh7 vh7Var5 = new vh7("INT32", 4, wh7Var2, 0);
        m = vh7Var5;
        vh7 vh7Var6 = new vh7("FIXED64", 5, wh7Var, 1);
        vh7 vh7Var7 = new vh7("FIXED32", 6, wh7Var2, 5);
        vh7 vh7Var8 = new vh7("BOOL", 7, wh7.o, 0);
        vh7 vh7Var9 = new vh7("STRING", 8, wh7.p, 2);
        n = vh7Var9;
        wh7 wh7Var3 = wh7.s;
        vh7 vh7Var10 = new vh7("GROUP", 9, wh7Var3, 3);
        o = vh7Var10;
        vh7 vh7Var11 = new vh7("MESSAGE", 10, wh7Var3, 2);
        p = vh7Var11;
        q = new vh7[]{vh7Var, vh7Var2, vh7Var3, vh7Var4, vh7Var5, vh7Var6, vh7Var7, vh7Var8, vh7Var9, vh7Var10, vh7Var11, new vh7("BYTES", 11, wh7.q, 2), new vh7("UINT32", 12, wh7Var2, 0), new vh7("ENUM", 13, wh7.r, 0), new vh7("SFIXED32", 14, wh7Var2, 5), new vh7("SFIXED64", 15, wh7Var, 1), new vh7("SINT32", 16, wh7Var2, 0), new vh7("SINT64", 17, wh7Var, 0)};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public vh7(String str, int i, wh7 wh7Var, int i2) {
        super(str, i);
        this.k = wh7Var;
        this.l = i2;
    }

    public static vh7[] values() {
        return (vh7[]) q.clone();
    }
}
