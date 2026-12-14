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
/* JADX INFO: loaded from: classes.dex */
public final class hy1 {
    public static final hy1 l;
    public static final hy1 m;
    public static final hy1[] n;
    public static final /* synthetic */ hy1[] o;
    public final byte k;

    /* JADX INFO: Fake field, exist only in values array */
    hy1 EF0;

    static {
        ps2 ps2Var = ps2.DOUBLE;
        hy1 hy1Var = new hy1("DOUBLE", 0, 0, 1, ps2Var);
        ps2 ps2Var2 = ps2.FLOAT;
        hy1 hy1Var2 = new hy1("FLOAT", 1, 1, 1, ps2Var2);
        ps2 ps2Var3 = ps2.LONG;
        hy1 hy1Var3 = new hy1("INT64", 2, 2, 1, ps2Var3);
        hy1 hy1Var4 = new hy1("UINT64", 3, 3, 1, ps2Var3);
        ps2 ps2Var4 = ps2.INT;
        hy1 hy1Var5 = new hy1("INT32", 4, 4, 1, ps2Var4);
        hy1 hy1Var6 = new hy1("FIXED64", 5, 5, 1, ps2Var3);
        hy1 hy1Var7 = new hy1("FIXED32", 6, 6, 1, ps2Var4);
        ps2 ps2Var5 = ps2.BOOLEAN;
        hy1 hy1Var8 = new hy1("BOOL", 7, 7, 1, ps2Var5);
        ps2 ps2Var6 = ps2.STRING;
        hy1 hy1Var9 = new hy1("STRING", 8, 8, 1, ps2Var6);
        ps2 ps2Var7 = ps2.MESSAGE;
        hy1 hy1Var10 = new hy1("MESSAGE", 9, 9, 1, ps2Var7);
        ps2 ps2Var8 = ps2.BYTE_STRING;
        hy1 hy1Var11 = new hy1("BYTES", 10, 10, 1, ps2Var8);
        hy1 hy1Var12 = new hy1("UINT32", 11, 11, 1, ps2Var4);
        ps2 ps2Var9 = ps2.ENUM;
        hy1 hy1Var13 = new hy1("ENUM", 12, 12, 1, ps2Var9);
        hy1 hy1Var14 = new hy1("SFIXED32", 13, 13, 1, ps2Var4);
        hy1 hy1Var15 = new hy1("SFIXED64", 14, 14, 1, ps2Var3);
        hy1 hy1Var16 = new hy1("SINT32", 15, 15, 1, ps2Var4);
        hy1 hy1Var17 = new hy1("SINT64", 16, 16, 1, ps2Var3);
        hy1 hy1Var18 = new hy1("GROUP", 17, 17, 1, ps2Var7);
        hy1 hy1Var19 = new hy1("DOUBLE_LIST", 18, 18, 2, ps2Var);
        hy1 hy1Var20 = new hy1("FLOAT_LIST", 19, 19, 2, ps2Var2);
        hy1 hy1Var21 = new hy1("INT64_LIST", 20, 20, 2, ps2Var3);
        hy1 hy1Var22 = new hy1("UINT64_LIST", 21, 21, 2, ps2Var3);
        hy1 hy1Var23 = new hy1("INT32_LIST", 22, 22, 2, ps2Var4);
        hy1 hy1Var24 = new hy1("FIXED64_LIST", 23, 23, 2, ps2Var3);
        hy1 hy1Var25 = new hy1("FIXED32_LIST", 24, 24, 2, ps2Var4);
        hy1 hy1Var26 = new hy1("BOOL_LIST", 25, 25, 2, ps2Var5);
        hy1 hy1Var27 = new hy1("STRING_LIST", 26, 26, 2, ps2Var6);
        hy1 hy1Var28 = new hy1("MESSAGE_LIST", 27, 27, 2, ps2Var7);
        hy1 hy1Var29 = new hy1("BYTES_LIST", 28, 28, 2, ps2Var8);
        hy1 hy1Var30 = new hy1("UINT32_LIST", 29, 29, 2, ps2Var4);
        hy1 hy1Var31 = new hy1("ENUM_LIST", 30, 30, 2, ps2Var9);
        hy1 hy1Var32 = new hy1("SFIXED32_LIST", 31, 31, 2, ps2Var4);
        hy1 hy1Var33 = new hy1("SFIXED64_LIST", 32, 32, 2, ps2Var3);
        hy1 hy1Var34 = new hy1("SINT32_LIST", 33, 33, 2, ps2Var4);
        hy1 hy1Var35 = new hy1("SINT64_LIST", 34, 34, 2, ps2Var3);
        hy1 hy1Var36 = new hy1("DOUBLE_LIST_PACKED", 35, 35, 3, ps2Var);
        l = hy1Var36;
        hy1 hy1Var37 = new hy1("FLOAT_LIST_PACKED", 36, 36, 3, ps2Var2);
        hy1 hy1Var38 = new hy1("INT64_LIST_PACKED", 37, 37, 3, ps2Var3);
        hy1 hy1Var39 = new hy1("UINT64_LIST_PACKED", 38, 38, 3, ps2Var3);
        hy1 hy1Var40 = new hy1("INT32_LIST_PACKED", 39, 39, 3, ps2Var4);
        hy1 hy1Var41 = new hy1("FIXED64_LIST_PACKED", 40, 40, 3, ps2Var3);
        hy1 hy1Var42 = new hy1("FIXED32_LIST_PACKED", 41, 41, 3, ps2Var4);
        hy1 hy1Var43 = new hy1("BOOL_LIST_PACKED", 42, 42, 3, ps2Var5);
        hy1 hy1Var44 = new hy1("UINT32_LIST_PACKED", 43, 43, 3, ps2Var4);
        hy1 hy1Var45 = new hy1("ENUM_LIST_PACKED", 44, 44, 3, ps2Var9);
        hy1 hy1Var46 = new hy1("SFIXED32_LIST_PACKED", 45, 45, 3, ps2Var4);
        hy1 hy1Var47 = new hy1("SFIXED64_LIST_PACKED", 46, 46, 3, ps2Var3);
        hy1 hy1Var48 = new hy1("SINT32_LIST_PACKED", 47, 47, 3, ps2Var4);
        hy1 hy1Var49 = new hy1("SINT64_LIST_PACKED", 48, 48, 3, ps2Var3);
        m = hy1Var49;
        o = new hy1[]{hy1Var, hy1Var2, hy1Var3, hy1Var4, hy1Var5, hy1Var6, hy1Var7, hy1Var8, hy1Var9, hy1Var10, hy1Var11, hy1Var12, hy1Var13, hy1Var14, hy1Var15, hy1Var16, hy1Var17, hy1Var18, hy1Var19, hy1Var20, hy1Var21, hy1Var22, hy1Var23, hy1Var24, hy1Var25, hy1Var26, hy1Var27, hy1Var28, hy1Var29, hy1Var30, hy1Var31, hy1Var32, hy1Var33, hy1Var34, hy1Var35, hy1Var36, hy1Var37, hy1Var38, hy1Var39, hy1Var40, hy1Var41, hy1Var42, hy1Var43, hy1Var44, hy1Var45, hy1Var46, hy1Var47, hy1Var48, hy1Var49, new hy1("GROUP_LIST", 49, 49, 2, ps2Var7), new hy1("MAP", 50, 50, 4, ps2.VOID)};
        hy1[] hy1VarArrValues = values();
        n = new hy1[hy1VarArrValues.length];
        for (hy1 hy1Var50 : hy1VarArrValues) {
            n[hy1Var50.k] = hy1Var50;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public hy1(String str, int i, int i2, int i3, ps2 ps2Var) {
        super(str, i);
        this.k = i2;
        int iX = ps4.x(i3);
        if (iX == 1 || iX == 3) {
            Class cls = ps2Var.k;
        }
        if (i3 == 1) {
            ps2Var.ordinal();
        }
    }

    public static hy1 valueOf(String str) {
        return (hy1) Enum.valueOf(hy1.class, str);
    }

    public static hy1[] values() {
        return (hy1[]) o.clone();
    }
}
