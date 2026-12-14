package com.aibrowser.runtime;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class dz {
    public static final eh0 A;
    public static final /* synthetic */ yz2[] a = {new au3(dz.class, "hasAnnotations", "getHasAnnotations(Lkotlin/metadata/KmClass;)Z", 1), new au3(dz.class, "hasAnnotations", "getHasAnnotations(Lkotlin/metadata/KmConstructor;)Z", 1), new au3(dz.class, "hasAnnotations", "getHasAnnotations(Lkotlin/metadata/KmFunction;)Z", 1), new au3(dz.class, "hasAnnotations", "getHasAnnotations(Lkotlin/metadata/KmProperty;)Z", 1), new au3(dz.class, "hasAnnotations", "getHasAnnotations(Lkotlin/metadata/KmPropertyAccessorAttributes;)Z", 1), new au3(dz.class, "hasAnnotations", "getHasAnnotations(Lkotlin/metadata/KmValueParameter;)Z", 1), new au3(dz.class, "hasAnnotations", "getHasAnnotations(Lkotlin/metadata/KmTypeAlias;)Z", 1), new au3(dz.class, "modality", "getModality(Lkotlin/metadata/KmClass;)Lkotlin/reflect/jvm/internal/impl/km/Modality;", 1), new au3(dz.class, "visibility", "getVisibility(Lkotlin/metadata/KmClass;)Lkotlin/reflect/jvm/internal/impl/km/Visibility;", 1), new au3(dz.class, "kind", "getKind(Lkotlin/metadata/KmClass;)Lkotlin/reflect/jvm/internal/impl/km/ClassKind;", 1), new au3(dz.class, "isInner", "isInner(Lkotlin/metadata/KmClass;)Z", 1), new au3(dz.class, "isData", "isData(Lkotlin/metadata/KmClass;)Z", 1), new au3(dz.class, "isExternal", "isExternal(Lkotlin/metadata/KmClass;)Z", 1), new au3(dz.class, "isExpect", "isExpect(Lkotlin/metadata/KmClass;)Z", 1), new au3(dz.class, "isValue", "isValue(Lkotlin/metadata/KmClass;)Z", 1), new au3(dz.class, "isFunInterface", "isFunInterface(Lkotlin/metadata/KmClass;)Z", 1), new au3(dz.class, "hasEnumEntries", "getHasEnumEntries(Lkotlin/metadata/KmClass;)Z", 1), new au3(dz.class, "visibility", "getVisibility(Lkotlin/metadata/KmConstructor;)Lkotlin/reflect/jvm/internal/impl/km/Visibility;", 1), new au3(dz.class, "isSecondary", "isSecondary(Lkotlin/metadata/KmConstructor;)Z", 1), new au3(dz.class, "hasNonStableParameterNames", "getHasNonStableParameterNames(Lkotlin/metadata/KmConstructor;)Z", 1), new au3(dz.class, "returnValueStatus", "getReturnValueStatus(Lkotlin/metadata/KmConstructor;)Lkotlin/reflect/jvm/internal/impl/km/ReturnValueStatus;", 1), new au3(dz.class, "kind", "getKind(Lkotlin/metadata/KmFunction;)Lkotlin/reflect/jvm/internal/impl/km/MemberKind;", 1), new au3(dz.class, "visibility", "getVisibility(Lkotlin/metadata/KmFunction;)Lkotlin/reflect/jvm/internal/impl/km/Visibility;", 1), new au3(dz.class, "modality", "getModality(Lkotlin/metadata/KmFunction;)Lkotlin/reflect/jvm/internal/impl/km/Modality;", 1), new au3(dz.class, "isOperator", "isOperator(Lkotlin/metadata/KmFunction;)Z", 1), new au3(dz.class, "isInfix", "isInfix(Lkotlin/metadata/KmFunction;)Z", 1), new au3(dz.class, "isInline", "isInline(Lkotlin/metadata/KmFunction;)Z", 1), new au3(dz.class, "isTailrec", "isTailrec(Lkotlin/metadata/KmFunction;)Z", 1), new au3(dz.class, "isExternal", "isExternal(Lkotlin/metadata/KmFunction;)Z", 1), new au3(dz.class, "isSuspend", "isSuspend(Lkotlin/metadata/KmFunction;)Z", 1), new au3(dz.class, "isExpect", "isExpect(Lkotlin/metadata/KmFunction;)Z", 1), new au3(dz.class, "hasNonStableParameterNames", "getHasNonStableParameterNames(Lkotlin/metadata/KmFunction;)Z", 1), new au3(dz.class, "returnValueStatus", "getReturnValueStatus(Lkotlin/metadata/KmFunction;)Lkotlin/reflect/jvm/internal/impl/km/ReturnValueStatus;", 1), new au3(dz.class, "visibility", "getVisibility(Lkotlin/metadata/KmProperty;)Lkotlin/reflect/jvm/internal/impl/km/Visibility;", 1), new au3(dz.class, "modality", "getModality(Lkotlin/metadata/KmProperty;)Lkotlin/reflect/jvm/internal/impl/km/Modality;", 1), new au3(dz.class, "kind", "getKind(Lkotlin/metadata/KmProperty;)Lkotlin/reflect/jvm/internal/impl/km/MemberKind;", 1), new au3(dz.class, "isVar", "isVar(Lkotlin/metadata/KmProperty;)Z", 1), new au3(dz.class, "isConst", "isConst(Lkotlin/metadata/KmProperty;)Z", 1), new au3(dz.class, "isLateinit", "isLateinit(Lkotlin/metadata/KmProperty;)Z", 1), new au3(dz.class, "hasConstant", "getHasConstant(Lkotlin/metadata/KmProperty;)Z", 1), new au3(dz.class, "isExternal", "isExternal(Lkotlin/metadata/KmProperty;)Z", 1), new au3(dz.class, "isDelegated", "isDelegated(Lkotlin/metadata/KmProperty;)Z", 1), new au3(dz.class, "isExpect", "isExpect(Lkotlin/metadata/KmProperty;)Z", 1), new au3(dz.class, "returnValueStatus", "getReturnValueStatus(Lkotlin/metadata/KmProperty;)Lkotlin/reflect/jvm/internal/impl/km/ReturnValueStatus;", 1), new au3(dz.class, "visibility", "getVisibility(Lkotlin/metadata/KmPropertyAccessorAttributes;)Lkotlin/reflect/jvm/internal/impl/km/Visibility;", 1), new au3(dz.class, "modality", "getModality(Lkotlin/metadata/KmPropertyAccessorAttributes;)Lkotlin/reflect/jvm/internal/impl/km/Modality;", 1), new au3(dz.class, "isNotDefault", "isNotDefault(Lkotlin/metadata/KmPropertyAccessorAttributes;)Z", 1), new au3(dz.class, "isExternal", "isExternal(Lkotlin/metadata/KmPropertyAccessorAttributes;)Z", 1), new au3(dz.class, "isInline", "isInline(Lkotlin/metadata/KmPropertyAccessorAttributes;)Z", 1), new au3(dz.class, "isNullable", "isNullable(Lkotlin/metadata/KmType;)Z", 1), new au3(dz.class, "isSuspend", "isSuspend(Lkotlin/metadata/KmType;)Z", 1), new au3(dz.class, "isDefinitelyNonNull", "isDefinitelyNonNull(Lkotlin/metadata/KmType;)Z", 1), new au3(dz.class, "isReified", "isReified(Lkotlin/metadata/KmTypeParameter;)Z", 1), new au3(dz.class, "visibility", "getVisibility(Lkotlin/metadata/KmTypeAlias;)Lkotlin/reflect/jvm/internal/impl/km/Visibility;", 1), new au3(dz.class, "declaresDefaultValue", "getDeclaresDefaultValue(Lkotlin/metadata/KmValueParameter;)Z", 1), new au3(dz.class, "isCrossinline", "isCrossinline(Lkotlin/metadata/KmValueParameter;)Z", 1), new au3(dz.class, "isNoinline", "isNoinline(Lkotlin/metadata/KmValueParameter;)Z", 1), new au3(dz.class, "isNegated", "isNegated(Lkotlin/metadata/KmEffectExpression;)Z", 1), new au3(dz.class, "isNullCheckPredicate", "isNullCheckPredicate(Lkotlin/metadata/KmEffectExpression;)Z", 1)};
    public static final o b;
    public static final o c;
    public static final o d;
    public static final eh0 e;
    public static final eh0 f;
    public static final o g;
    public static final o h;
    public static final o i;
    public static final eh0 j;
    public static final eh0 k;
    public static final eh0 l;
    public static final eh0 m;
    public static final eh0 n;
    public static final o o;
    public static final o p;
    public static final eh0 q;
    public static final eh0 r;
    public static final o s;
    public static final o t;
    public static final eh0 u;
    public static final eh0 v;
    public static final eh0 w;
    public static final eh0 x;
    public static final eh0 y;
    public static final eh0 z;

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
        int i2 = tz1.r;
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
        zz1 zz1Var7 = new zz1(a02Var, 1);
        if (zz1Var7.b != 1) {
            lw.e(l8.i("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", zz1Var7, " was passed"));
            return;
        }
        b = bj8.b(sy.r);
        c = bj8.d(bz.r);
        oy oyVar = oy.r;
        b02 b02Var = d02.f;
        b02Var.getClass();
        wt1 wt1Var = bq0.t;
        ArrayList arrayList = new ArrayList(js0.p0(wt1Var, 10));
        x0 x0Var = new x0(wt1Var, (byte) 0);
        while (x0Var.hasNext()) {
            arrayList.add(((bq0) x0Var.next()).k);
        }
        d = new o(oyVar, b02Var, wt1Var, arrayList);
        a02 a02Var2 = d02.g;
        a02Var2.getClass();
        zz1 zz1Var8 = new zz1(a02Var2, 1);
        sz1 sz1Var2 = sz1.r;
        e = new eh0(sz1Var2, zz1Var8);
        a02 a02Var3 = d02.h;
        a02Var3.getClass();
        zz1 zz1Var9 = new zz1(a02Var3, 1);
        if (zz1Var9.b != 1 || zz1Var9.c != 1) {
            lw.e(l8.i("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", zz1Var9, " was passed"));
            return;
        }
        a02 a02Var4 = d02.i;
        a02Var4.getClass();
        zz1 zz1Var10 = new zz1(a02Var4, 1);
        if (zz1Var10.b != 1 || zz1Var10.c != 1) {
            lw.e(l8.i("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", zz1Var10, " was passed"));
            return;
        }
        a02 a02Var5 = d02.j;
        a02Var5.getClass();
        zz1 zz1Var11 = new zz1(a02Var5, 1);
        if (zz1Var11.b != 1 || zz1Var11.c != 1) {
            lw.e(l8.i("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", zz1Var11, " was passed"));
            return;
        }
        a02 a02Var6 = d02.k;
        a02Var6.getClass();
        f = new eh0(sz1Var2, new zz1(a02Var6, 1));
        a02 a02Var7 = d02.l;
        a02Var7.getClass();
        zz1 zz1Var12 = new zz1(a02Var7, 1);
        if (zz1Var12.b != 1 || zz1Var12.c != 1) {
            lw.e(l8.i("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", zz1Var12, " was passed"));
            return;
        }
        a02 a02Var8 = d02.m;
        a02Var8.getClass();
        zz1 zz1Var13 = new zz1(a02Var8, 1);
        if (zz1Var13.b != 1 || zz1Var13.c != 1) {
            lw.e(l8.i("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", zz1Var13, " was passed"));
            return;
        }
        g = bj8.d(cz.r);
        a02 a02Var9 = d02.n;
        a02Var9.getClass();
        zz1 zz1Var14 = new zz1(a02Var9, 1);
        int i3 = tz1.r;
        if (zz1Var14.b != 1) {
            lw.e(l8.i("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", zz1Var14, " was passed"));
            return;
        }
        a02 a02Var10 = d02.o;
        a02Var10.getClass();
        zz1 zz1Var15 = new zz1(a02Var10, 1);
        if (zz1Var15.b != 1) {
            lw.e(l8.i("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", zz1Var15, " was passed"));
            return;
        }
        vy vyVar = vy.r;
        b02 b02Var2 = d02.p;
        b02Var2.getClass();
        bj8.c(vyVar, b02Var2);
        bj8.a(py.r);
        h = bj8.d(xy.r);
        i = bj8.b(ty.r);
        a02 a02Var11 = d02.r;
        a02Var11.getClass();
        zz1 zz1Var16 = new zz1(a02Var11, 1);
        uz1 uz1Var2 = uz1.r;
        j = new eh0(uz1Var2, zz1Var16);
        a02 a02Var12 = d02.s;
        a02Var12.getClass();
        k = new eh0(uz1Var2, new zz1(a02Var12, 1));
        a02 a02Var13 = d02.t;
        a02Var13.getClass();
        l = new eh0(uz1Var2, new zz1(a02Var13, 1));
        a02 a02Var14 = d02.u;
        a02Var14.getClass();
        zz1 zz1Var17 = new zz1(a02Var14, 1);
        if (zz1Var17.b != 1 || zz1Var17.c != 1) {
            lw.e(l8.i("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", zz1Var17, " was passed"));
            return;
        }
        a02 a02Var15 = d02.v;
        a02Var15.getClass();
        m = new eh0(uz1Var2, new zz1(a02Var15, 1));
        a02 a02Var16 = d02.w;
        a02Var16.getClass();
        n = new eh0(uz1Var2, new zz1(a02Var16, 1));
        a02 a02Var17 = d02.x;
        a02Var17.getClass();
        zz1 zz1Var18 = new zz1(a02Var17, 1);
        if (zz1Var18.b != 1 || zz1Var18.c != 1) {
            lw.e(l8.i("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", zz1Var18, " was passed"));
            return;
        }
        a02 a02Var18 = d02.y;
        a02Var18.getClass();
        zz1 zz1Var19 = new zz1(a02Var18, 1);
        if (zz1Var19.b != 1 || zz1Var19.c != 1) {
            lw.e(l8.i("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", zz1Var19, " was passed"));
            return;
        }
        wy wyVar = wy.r;
        b02 b02Var3 = d02.z;
        b02Var3.getClass();
        bj8.c(wyVar, b02Var3);
        o = bj8.d(yy.r);
        p = bj8.b(qy.r);
        bj8.a(ny.r);
        a02 a02Var19 = d02.A;
        a02Var19.getClass();
        zz1 zz1Var20 = new zz1(a02Var19, 1);
        wz1 wz1Var2 = wz1.r;
        q = new eh0(wz1Var2, zz1Var20);
        a02 a02Var20 = d02.D;
        a02Var20.getClass();
        zz1 zz1Var21 = new zz1(a02Var20, 1);
        if (zz1Var21.b != 1 || zz1Var21.c != 1) {
            lw.e(l8.i("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", zz1Var21, " was passed"));
            return;
        }
        a02 a02Var21 = d02.E;
        a02Var21.getClass();
        zz1 zz1Var22 = new zz1(a02Var21, 1);
        if (zz1Var22.b != 1 || zz1Var22.c != 1) {
            lw.e(l8.i("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", zz1Var22, " was passed"));
            return;
        }
        a02 a02Var22 = d02.F;
        a02Var22.getClass();
        zz1 zz1Var23 = new zz1(a02Var22, 1);
        if (zz1Var23.b != 1 || zz1Var23.c != 1) {
            lw.e(l8.i("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", zz1Var23, " was passed"));
            return;
        }
        a02 a02Var23 = d02.G;
        a02Var23.getClass();
        zz1 zz1Var24 = new zz1(a02Var23, 1);
        if (zz1Var24.b != 1 || zz1Var24.c != 1) {
            lw.e(l8.i("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", zz1Var24, " was passed"));
            return;
        }
        a02 a02Var24 = d02.H;
        a02Var24.getClass();
        r = new eh0(wz1Var2, new zz1(a02Var24, 1));
        a02 a02Var25 = d02.I;
        a02Var25.getClass();
        zz1 zz1Var25 = new zz1(a02Var25, 1);
        if (zz1Var25.b != 1 || zz1Var25.c != 1) {
            lw.e(l8.i("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", zz1Var25, " was passed"));
            return;
        }
        uy uyVar = uy.r;
        b02 b02Var4 = d02.J;
        b02Var4.getClass();
        bj8.c(uyVar, b02Var4);
        s = bj8.d(zy.r);
        t = bj8.b(ry.r);
        a02 a02Var26 = d02.N;
        a02Var26.getClass();
        zz1 zz1Var26 = new zz1(a02Var26, 1);
        vz1 vz1Var2 = vz1.r;
        if (zz1Var26.b != 1 || zz1Var26.c != 1) {
            lw.e(l8.i("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", zz1Var26, " was passed"));
            return;
        }
        a02 a02Var27 = d02.O;
        a02Var27.getClass();
        u = new eh0(vz1Var2, new zz1(a02Var27, 1));
        a02 a02Var28 = d02.P;
        a02Var28.getClass();
        v = new eh0(vz1Var2, new zz1(a02Var28, 1));
        zz1 zz1Var27 = new zz1(0, 1, 1);
        xz1 xz1Var = xz1.r;
        w = new eh0(xz1Var, zz1Var27);
        a02 a02Var29 = d02.a;
        x = new eh0(xz1Var, new zz1(a02Var29.a + 1, a02Var29.b, 1));
        a02 a02Var30 = d02.b;
        y = new eh0(xz1Var, new zz1(a02Var30.a + 1, a02Var30.b, 1));
        z = new eh0(my.r, new zz1(0, 1, 1));
        bj8.d(az.r);
        a02 a02Var31 = d02.K;
        a02Var31.getClass();
        A = new eh0(yz1.r, new zz1(a02Var31, 1));
        a02 a02Var32 = d02.L;
        a02Var32.getClass();
        zz1 zz1Var28 = new zz1(a02Var32, 1);
        if (zz1Var28.b != 1 || zz1Var28.c != 1) {
            lw.e(l8.i("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", zz1Var28, " was passed"));
            return;
        }
        a02 a02Var33 = d02.M;
        a02Var33.getClass();
        zz1 zz1Var29 = new zz1(a02Var33, 1);
        if (zz1Var29.b != 1 || zz1Var29.c != 1) {
            lw.e(l8.i("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", zz1Var29, " was passed"));
            return;
        }
        a02 a02Var34 = d02.Q;
        a02Var34.getClass();
        zz1 zz1Var30 = new zz1(a02Var34, 1);
        if (zz1Var30.b != 1) {
            lw.e(l8.i("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", zz1Var30, " was passed"));
            return;
        }
        a02 a02Var35 = d02.R;
        a02Var35.getClass();
        zz1 zz1Var31 = new zz1(a02Var35, 1);
        if (zz1Var31.b == 1) {
            return;
        }
        lw.e(l8.i("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", zz1Var31, " was passed"));
    }

    public static final bq0 a(z13 z13Var) {
        return (bq0) d.y(a[9], z13Var);
    }

    public static final qt6 b(l23 l23Var) {
        l23Var.getClass();
        return (qt6) o.y(a[33], l23Var);
    }
}
