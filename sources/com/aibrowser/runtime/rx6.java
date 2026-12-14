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
/* JADX INFO: loaded from: classes2.dex */
public class rx6 {
    public static final rx6 m;
    public static final rx6 n;
    public static final lx6 o;
    public static final nx6 p;
    public static final rx6 q;
    public static final /* synthetic */ rx6[] r;
    public final tx6 k;
    public final byte l;

    /* JADX INFO: Fake field, exist only in values array */
    rx6 EF0;

    /* JADX INFO: Fake field, exist only in values array */
    rx6 EF1;

    /* JADX INFO: Fake field, exist only in values array */
    rx6 EF2;

    static {
        rx6 rx6Var = new rx6("DOUBLE", 0, tx6.o, 1);
        rx6 rx6Var2 = new rx6("FLOAT", 1, tx6.n, 5);
        tx6 tx6Var = tx6.m;
        rx6 rx6Var3 = new rx6("INT64", 2, tx6Var, 0);
        rx6 rx6Var4 = new rx6("UINT64", 3, tx6Var, 0);
        tx6 tx6Var2 = tx6.l;
        rx6 rx6Var5 = new rx6("INT32", 4, tx6Var2, 0);
        m = rx6Var5;
        rx6 rx6Var6 = new rx6("FIXED64", 5, tx6Var, 1);
        rx6 rx6Var7 = new rx6("FIXED32", 6, tx6Var2, 5);
        rx6 rx6Var8 = new rx6("BOOL", 7, tx6.p, 0);
        n = rx6Var8;
        jx6 jx6Var = new jx6("STRING", 8, tx6.q, 2);
        tx6 tx6Var3 = tx6.t;
        lx6 lx6Var = new lx6("GROUP", 9, tx6Var3, 3);
        o = lx6Var;
        nx6 nx6Var = new nx6("MESSAGE", 10, tx6Var3, 2);
        p = nx6Var;
        px6 px6Var = new px6("BYTES", 11, tx6.r, 2);
        rx6 rx6Var9 = new rx6("UINT32", 12, tx6Var2, 0);
        rx6 rx6Var10 = new rx6("ENUM", 13, tx6.s, 0);
        q = rx6Var10;
        r = new rx6[]{rx6Var, rx6Var2, rx6Var3, rx6Var4, rx6Var5, rx6Var6, rx6Var7, rx6Var8, jx6Var, lx6Var, nx6Var, px6Var, rx6Var9, rx6Var10, new rx6("SFIXED32", 14, tx6Var2, 5), new rx6("SFIXED64", 15, tx6Var, 1), new rx6("SINT32", 16, tx6Var2, 0), new rx6("SINT64", 17, tx6Var, 0)};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public rx6(String str, int i, tx6 tx6Var, int i2) {
        super(str, i);
        this.k = tx6Var;
        this.l = i2;
    }

    public static rx6 valueOf(String str) {
        return (rx6) Enum.valueOf(rx6.class, str);
    }

    public static rx6[] values() {
        return (rx6[]) r.clone();
    }

    public boolean a() {
        return !(this instanceof jx6);
    }
}
