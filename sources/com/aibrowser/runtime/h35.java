package com.aibrowser.runtime;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
public final class h35 implements z72 {
    public final /* synthetic */ byte k;
    public final String l;
    public final yy2 m;
    public final String n;
    public final yu4 o;

    public /* synthetic */ h35(yy2 yy2Var, String str, String str2, yu4 yu4Var, byte b) {
        this.k = b;
        this.m = yy2Var;
        this.l = str;
        this.n = str2;
        this.o = yu4Var;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() throws NoSuchFieldException {
        byte b = this.k;
        String str = this.n;
        String str2 = this.l;
        yu4 yu4Var = this.o;
        switch (b) {
            case 0:
                wu4 wu4Var = (wu4) yu4Var;
                Object obj = wu4Var.l;
                m35 m35Var = yy2.k;
                String str3 = this.l;
                nl3 nl3VarC = m35Var.c(str3);
                yy2 yy2Var = this.m;
                if (nl3VarC != null) {
                    return yy2Var.P(Integer.parseInt((String) ((ll3) nl3VarC.a()).get(1)), str3);
                }
                if (yy2Var instanceof oy2) {
                    oy2 oy2Var = (oy2) yy2Var;
                    if (oy2Var.l.getAnnotation(Metadata.class) == null) {
                        try {
                            Field fieldT = yy2Var.T(wu4Var.n);
                            if (Modifier.isStatic(fieldT.getModifiers())) {
                                return new ds2(yy2Var, fieldT, obj, fy2.j);
                            }
                        } catch (Exception unused) {
                            if (str3.equals("getEntries()Lkotlin/enums/EnumEntries;")) {
                                return new lr2(oy2Var);
                            }
                        }
                    }
                }
                if (!(yy2Var instanceof pz2)) {
                    return new qe1(yy2Var, str, str3, obj);
                }
                return new i43(yy2Var, str3, wu4Var.l, yy2Var.V(str, str3), fy2.j);
            case 1:
                zt3 zt3Var = (zt3) yu4Var;
                Object obj2 = zt3Var.l;
                m35 m35Var2 = yy2.k;
                String str4 = this.l;
                nl3 nl3VarC2 = m35Var2.c(str4);
                yy2 yy2Var2 = this.m;
                if (nl3VarC2 != null) {
                    return yy2Var2.P(Integer.parseInt((String) ((ll3) nl3VarC2.a()).get(1)), str4);
                }
                if ((yy2Var2 instanceof oy2) && ((oy2) yy2Var2).l.getAnnotation(Metadata.class) == null) {
                    Field fieldT2 = yy2Var2.T(zt3Var.n);
                    if (Modifier.isStatic(fieldT2.getModifiers())) {
                        return new vr2(yy2Var2, fieldT2, obj2, fy2.j);
                    }
                }
                if (!(yy2Var2 instanceof pz2)) {
                    return new yd1(yy2Var2, str, str4, obj2);
                }
                return new t33(yy2Var2, str4, zt3Var.l, yy2Var2.V(str, str4), fy2.j);
            case 2:
                xu4 xu4Var = (xu4) yu4Var;
                yy2 yy2Var3 = this.m;
                boolean z = yy2Var3 instanceof pz2;
                String str5 = this.n;
                if (!z) {
                    return new te1(yy2Var3, str2, str5, xu4Var.l);
                }
                return new l43(yy2Var3, str5, xu4Var.l, yy2Var3.V(str2, str5), fy2.j);
            default:
                au3 au3Var = (au3) yu4Var;
                yy2 yy2Var4 = this.m;
                boolean z2 = yy2Var4 instanceof pz2;
                String str6 = this.n;
                if (!z2) {
                    return new ae1(yy2Var4, str2, str6, au3Var.l);
                }
                return new v33(yy2Var4, str6, au3Var.l, yy2Var4.V(str2, str6), fy2.j);
        }
    }

    public /* synthetic */ h35(String str, yy2 yy2Var, yu4 yu4Var, String str2, byte b) {
        this.k = b;
        this.l = str;
        this.m = yy2Var;
        this.o = yu4Var;
        this.n = str2;
    }
}
