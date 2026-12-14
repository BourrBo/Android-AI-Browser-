package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class vv2 {
    public static final /* synthetic */ yz2[] a = {new au3(vv2.class, "hasAnnotationsInBytecode", "getHasAnnotationsInBytecode(Lkotlin/metadata/KmClass;)Z", 1), new au3(vv2.class, "hasAnnotationsInBytecode", "getHasAnnotationsInBytecode(Lkotlin/metadata/KmConstructor;)Z", 1), new au3(vv2.class, "hasAnnotationsInBytecode", "getHasAnnotationsInBytecode(Lkotlin/metadata/KmFunction;)Z", 1), new au3(vv2.class, "hasAnnotationsInBytecode", "getHasAnnotationsInBytecode(Lkotlin/metadata/KmProperty;)Z", 1), new au3(vv2.class, "hasAnnotationsInBytecode", "getHasAnnotationsInBytecode(Lkotlin/metadata/KmPropertyAccessorAttributes;)Z", 1), new au3(vv2.class, "hasAnnotationsInBytecode", "getHasAnnotationsInBytecode(Lkotlin/metadata/KmValueParameter;)Z", 1), new au3(vv2.class, "isMovedFromInterfaceCompanion", "isMovedFromInterfaceCompanion(Lkotlin/metadata/KmProperty;)Z", 1), new au3(vv2.class, "hasMethodBodiesInInterface", "getHasMethodBodiesInInterface(Lkotlin/metadata/KmClass;)Z", 1), new au3(vv2.class, "isCompiledInCompatibilityMode", "isCompiledInCompatibilityMode(Lkotlin/metadata/KmClass;)Z", 1)};
    public static final eh0 b;

    static {
        a02 a02Var = d02.c;
        a02Var.getClass();
        zz1 zz1Var = new zz1(a02Var, 1);
        sz1 sz1Var = sz1.r;
        if (zz1Var.b != 1 || zz1Var.c != 1) {
            lw.e(l8.i("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", zz1Var, " was passed"));
            return;
        }
        zz1 zz1Var2 = new zz1(a02Var, 1);
        int i = tz1.r;
        if (zz1Var2.b != 1) {
            lw.e(l8.i("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", zz1Var2, " was passed"));
            return;
        }
        zz1 zz1Var3 = new zz1(a02Var, 1);
        uz1 uz1Var = uz1.r;
        if (zz1Var3.b != 1 || zz1Var3.c != 1) {
            lw.e(l8.i("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", zz1Var3, " was passed"));
            return;
        }
        zz1 zz1Var4 = new zz1(a02Var, 1);
        wz1 wz1Var = wz1.r;
        if (zz1Var4.b != 1 || zz1Var4.c != 1) {
            lw.e(l8.i("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", zz1Var4, " was passed"));
            return;
        }
        zz1 zz1Var5 = new zz1(a02Var, 1);
        vz1 vz1Var = vz1.r;
        if (zz1Var5.b != 1 || zz1Var5.c != 1) {
            lw.e(l8.i("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", zz1Var5, " was passed"));
            return;
        }
        zz1 zz1Var6 = new zz1(a02Var, 1);
        yz1 yz1Var = yz1.r;
        if (zz1Var6.b != 1 || zz1Var6.c != 1) {
            lw.e(l8.i("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", zz1Var6, " was passed"));
            return;
        }
        uv2 uv2Var = uv2.r;
        a02 a02Var2 = mw2.a;
        a02Var2.getClass();
        b = new eh0(uv2Var, new zz1(a02Var2.a, a02Var2.b, 1));
        a02 a02Var3 = mw2.b;
        a02Var3.getClass();
        int i2 = a02Var3.a;
        int i3 = a02Var3.b;
        zz1 zz1Var7 = new zz1(i2, i3, 1);
        if (i3 != 1) {
            lw.e(l8.i("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", zz1Var7, " was passed"));
            return;
        }
        a02 a02Var4 = mw2.c;
        a02Var4.getClass();
        int i4 = a02Var4.a;
        int i5 = a02Var4.b;
        zz1 zz1Var8 = new zz1(i4, i5, 1);
        if (i5 == 1) {
            return;
        }
        lw.e(l8.i("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", zz1Var8, " was passed"));
    }
}
