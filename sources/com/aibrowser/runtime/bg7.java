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
public final class bg7 {
    public static final bg7 l;
    public static final bg7 m;
    public static final bg7[] n;
    public static final /* synthetic */ bg7[] o;
    public final byte k;

    /* JADX INFO: Fake field, exist only in values array */
    bg7 EF0;

    static {
        ug7 ug7Var = ug7.DOUBLE;
        bg7 bg7Var = new bg7("DOUBLE", 0, 0, 1, ug7Var);
        ug7 ug7Var2 = ug7.FLOAT;
        bg7 bg7Var2 = new bg7("FLOAT", 1, 1, 1, ug7Var2);
        ug7 ug7Var3 = ug7.LONG;
        bg7 bg7Var3 = new bg7("INT64", 2, 2, 1, ug7Var3);
        bg7 bg7Var4 = new bg7("UINT64", 3, 3, 1, ug7Var3);
        ug7 ug7Var4 = ug7.INT;
        bg7 bg7Var5 = new bg7("INT32", 4, 4, 1, ug7Var4);
        bg7 bg7Var6 = new bg7("FIXED64", 5, 5, 1, ug7Var3);
        bg7 bg7Var7 = new bg7("FIXED32", 6, 6, 1, ug7Var4);
        ug7 ug7Var5 = ug7.BOOLEAN;
        bg7 bg7Var8 = new bg7("BOOL", 7, 7, 1, ug7Var5);
        ug7 ug7Var6 = ug7.STRING;
        bg7 bg7Var9 = new bg7("STRING", 8, 8, 1, ug7Var6);
        ug7 ug7Var7 = ug7.MESSAGE;
        bg7 bg7Var10 = new bg7("MESSAGE", 9, 9, 1, ug7Var7);
        ug7 ug7Var8 = ug7.BYTE_STRING;
        bg7 bg7Var11 = new bg7("BYTES", 10, 10, 1, ug7Var8);
        bg7 bg7Var12 = new bg7("UINT32", 11, 11, 1, ug7Var4);
        ug7 ug7Var9 = ug7.ENUM;
        bg7 bg7Var13 = new bg7("ENUM", 12, 12, 1, ug7Var9);
        bg7 bg7Var14 = new bg7("SFIXED32", 13, 13, 1, ug7Var4);
        bg7 bg7Var15 = new bg7("SFIXED64", 14, 14, 1, ug7Var3);
        bg7 bg7Var16 = new bg7("SINT32", 15, 15, 1, ug7Var4);
        bg7 bg7Var17 = new bg7("SINT64", 16, 16, 1, ug7Var3);
        bg7 bg7Var18 = new bg7("GROUP", 17, 17, 1, ug7Var7);
        bg7 bg7Var19 = new bg7("DOUBLE_LIST", 18, 18, 2, ug7Var);
        bg7 bg7Var20 = new bg7("FLOAT_LIST", 19, 19, 2, ug7Var2);
        bg7 bg7Var21 = new bg7("INT64_LIST", 20, 20, 2, ug7Var3);
        bg7 bg7Var22 = new bg7("UINT64_LIST", 21, 21, 2, ug7Var3);
        bg7 bg7Var23 = new bg7("INT32_LIST", 22, 22, 2, ug7Var4);
        bg7 bg7Var24 = new bg7("FIXED64_LIST", 23, 23, 2, ug7Var3);
        bg7 bg7Var25 = new bg7("FIXED32_LIST", 24, 24, 2, ug7Var4);
        bg7 bg7Var26 = new bg7("BOOL_LIST", 25, 25, 2, ug7Var5);
        bg7 bg7Var27 = new bg7("STRING_LIST", 26, 26, 2, ug7Var6);
        bg7 bg7Var28 = new bg7("MESSAGE_LIST", 27, 27, 2, ug7Var7);
        bg7 bg7Var29 = new bg7("BYTES_LIST", 28, 28, 2, ug7Var8);
        bg7 bg7Var30 = new bg7("UINT32_LIST", 29, 29, 2, ug7Var4);
        bg7 bg7Var31 = new bg7("ENUM_LIST", 30, 30, 2, ug7Var9);
        bg7 bg7Var32 = new bg7("SFIXED32_LIST", 31, 31, 2, ug7Var4);
        bg7 bg7Var33 = new bg7("SFIXED64_LIST", 32, 32, 2, ug7Var3);
        bg7 bg7Var34 = new bg7("SINT32_LIST", 33, 33, 2, ug7Var4);
        bg7 bg7Var35 = new bg7("SINT64_LIST", 34, 34, 2, ug7Var3);
        bg7 bg7Var36 = new bg7("DOUBLE_LIST_PACKED", 35, 35, 3, ug7Var);
        l = bg7Var36;
        bg7 bg7Var37 = new bg7("FLOAT_LIST_PACKED", 36, 36, 3, ug7Var2);
        bg7 bg7Var38 = new bg7("INT64_LIST_PACKED", 37, 37, 3, ug7Var3);
        bg7 bg7Var39 = new bg7("UINT64_LIST_PACKED", 38, 38, 3, ug7Var3);
        bg7 bg7Var40 = new bg7("INT32_LIST_PACKED", 39, 39, 3, ug7Var4);
        bg7 bg7Var41 = new bg7("FIXED64_LIST_PACKED", 40, 40, 3, ug7Var3);
        bg7 bg7Var42 = new bg7("FIXED32_LIST_PACKED", 41, 41, 3, ug7Var4);
        bg7 bg7Var43 = new bg7("BOOL_LIST_PACKED", 42, 42, 3, ug7Var5);
        bg7 bg7Var44 = new bg7("UINT32_LIST_PACKED", 43, 43, 3, ug7Var4);
        bg7 bg7Var45 = new bg7("ENUM_LIST_PACKED", 44, 44, 3, ug7Var9);
        bg7 bg7Var46 = new bg7("SFIXED32_LIST_PACKED", 45, 45, 3, ug7Var4);
        bg7 bg7Var47 = new bg7("SFIXED64_LIST_PACKED", 46, 46, 3, ug7Var3);
        bg7 bg7Var48 = new bg7("SINT32_LIST_PACKED", 47, 47, 3, ug7Var4);
        bg7 bg7Var49 = new bg7("SINT64_LIST_PACKED", 48, 48, 3, ug7Var3);
        m = bg7Var49;
        o = new bg7[]{bg7Var, bg7Var2, bg7Var3, bg7Var4, bg7Var5, bg7Var6, bg7Var7, bg7Var8, bg7Var9, bg7Var10, bg7Var11, bg7Var12, bg7Var13, bg7Var14, bg7Var15, bg7Var16, bg7Var17, bg7Var18, bg7Var19, bg7Var20, bg7Var21, bg7Var22, bg7Var23, bg7Var24, bg7Var25, bg7Var26, bg7Var27, bg7Var28, bg7Var29, bg7Var30, bg7Var31, bg7Var32, bg7Var33, bg7Var34, bg7Var35, bg7Var36, bg7Var37, bg7Var38, bg7Var39, bg7Var40, bg7Var41, bg7Var42, bg7Var43, bg7Var44, bg7Var45, bg7Var46, bg7Var47, bg7Var48, bg7Var49, new bg7("GROUP_LIST", 49, 49, 2, ug7Var7), new bg7("MAP", 50, 50, 4, ug7.VOID)};
        bg7[] bg7VarArrValues = values();
        n = new bg7[bg7VarArrValues.length];
        for (bg7 bg7Var50 : bg7VarArrValues) {
            n[bg7Var50.k] = bg7Var50;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public bg7(String str, int i, int i2, int i3, ug7 ug7Var) {
        super(str, i);
        this.k = i2;
        int i4 = i3 - 1;
        if (i4 == 1 || i4 == 3) {
            Class cls = ug7Var.k;
        }
        if (i3 == 1) {
            ug7 ug7Var2 = ug7.VOID;
            ug7Var.ordinal();
        }
    }

    public static bg7[] values() {
        return (bg7[]) o.clone();
    }
}
