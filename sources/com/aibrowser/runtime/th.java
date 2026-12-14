package com.aibrowser.runtime;

import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class th implements k82 {
    public final /* synthetic */ byte k;
    public static final th l = new th(0);
    public static final th m = new th(1);
    public static final th n = new th(2);
    public static final th o = new th(3);
    public static final th p = new th(4);
    public static final th q = new th(5);
    public static final th r = new th(6);
    public static final th s = new th(7);
    public static final th t = new th(8);
    public static final th u = new th(9);
    public static final th v = new th(10);
    public static final th w = new th(11);
    public static final th x = new th(12);
    public static final th y = new th(13);
    public static final th z = new th(14);
    public static final th A = new th(15);
    public static final th B = new th(16);
    public static final th C = new th(17);
    public static final th D = new th(18);
    public static final th E = new th(19);
    public static final th F = new th(20);
    public static final th G = new th(21);
    public static final th H = new th(22);
    public static final th I = new th(23);
    public static final th J = new th(24);
    public static final th K = new th(25);
    public static final th L = new th(26);
    public static final th M = new th(27);
    public static final th N = new th(28);
    public static final th O = new th(29);

    public /* synthetic */ th(byte b) {
        this.k = b;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        String string;
        Class<?> declaringClass;
        byte b = this.k;
        lq1 lq1Var = lq1.k;
        nm6 nm6Var = nm6.a;
        boolean z2 = true;
        switch (b) {
            case 0:
                return nm6Var;
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                String str = (String) entry.getKey();
                Object value = entry.getValue();
                if (value instanceof boolean[]) {
                    string = Arrays.toString((boolean[]) value);
                    string.getClass();
                } else if (value instanceof char[]) {
                    string = Arrays.toString((char[]) value);
                    string.getClass();
                } else if (value instanceof byte[]) {
                    string = Arrays.toString((byte[]) value);
                    string.getClass();
                } else if (value instanceof short[]) {
                    string = Arrays.toString((short[]) value);
                    string.getClass();
                } else if (value instanceof int[]) {
                    string = Arrays.toString((int[]) value);
                    string.getClass();
                } else if (value instanceof float[]) {
                    string = Arrays.toString((float[]) value);
                    string.getClass();
                } else if (value instanceof long[]) {
                    string = Arrays.toString((long[]) value);
                    string.getClass();
                } else if (value instanceof double[]) {
                    string = Arrays.toString((double[]) value);
                    string.getClass();
                } else if (value instanceof Object[]) {
                    string = Arrays.toString((Object[]) value);
                    string.getClass();
                } else {
                    string = value.toString();
                }
                return str + '=' + string;
            case 2:
                n03 n03VarM = rl3.f.m(((o03) obj).a);
                if (n03VarM != n03.COPY && n03VarM != n03.CUT) {
                    z2 = false;
                }
                return Boolean.valueOf(z2);
            case 3:
                return Boolean.valueOf(obj instanceof oh1);
            case 4:
                ck0 ck0Var = (ck0) obj;
                int i = se0.l;
                ck0Var.getClass();
                return Boolean.valueOf(is0.y0(ix5.f, tq8.b(ck0Var)));
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                ck0 ck0Var2 = (ck0) obj;
                int i2 = se0.l;
                ck0Var2.getClass();
                return Boolean.valueOf((ck0Var2 instanceof e92) && is0.y0(ix5.f, tq8.b(ck0Var2)));
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                Class cls = (Class) obj;
                hy0 hy0Var = pj0.a;
                cls.getClass();
                return new oy2(cls);
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                Class cls2 = (Class) obj;
                hy0 hy0Var2 = pj0.a;
                cls2.getClass();
                return new pz2(cls2);
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                Class cls3 = (Class) obj;
                hy0 hy0Var3 = pj0.a;
                cls3.getClass();
                return ao8.d(pj0.a(cls3), lq1Var, false, lq1Var, null);
            case lo8.a /* 9 */:
                Class cls4 = (Class) obj;
                hy0 hy0Var4 = pj0.a;
                cls4.getClass();
                return ao8.d(pj0.a(cls4), lq1Var, true, lq1Var, null);
            case lo8.b /* 10 */:
                hy0 hy0Var5 = pj0.a;
                ((Class) obj).getClass();
                return new ConcurrentHashMap();
            case 11:
                gy2 gy2Var = (gy2) obj;
                gy2Var.getClass();
                if (!gy2Var.o() || (declaringClass = hw2.m(gy2Var).getDeclaringClass()) == null) {
                    return null;
                }
                return f35.a.b(declaringClass);
            case lo8.c /* 12 */:
                gy2 gy2Var2 = (gy2) obj;
                gy2Var2.getClass();
                return gy2Var2.getTypeParameters();
            case 13:
                pn6 pn6Var = (pn6) obj;
                pn6Var.getClass();
                return Boolean.valueOf(pn6Var.o0() instanceof am0);
            case 14:
                ((e92) obj).getClass();
                return null;
            case xb8.e /* 15 */:
                ((e92) obj).getClass();
                return null;
            case 16:
                ((e92) obj).getClass();
                return null;
            case 17:
                ck0 ck0Var3 = (ck0) obj;
                ck0Var3.getClass();
                return Boolean.valueOf(uc8.a(ck0Var3));
            case 18:
                wn wnVar = (wn) obj;
                wnVar.getClass();
                return new os0(wnVar, (byte) 0);
            case 19:
                zy2 zy2Var = (zy2) obj;
                zy2Var.getClass();
                return "  - " + zy2Var + " (" + an7.c(zy2Var) + ')';
            case 20:
                TypeVariable typeVariable = (TypeVariable) obj;
                typeVariable.getClass();
                Type[] bounds = typeVariable.getBounds();
                bounds.getClass();
                Object objJ0 = ix.J0(bounds);
                if (objJ0 instanceof TypeVariable) {
                    return (TypeVariable) objJ0;
                }
                return null;
            case 21:
                Class cls5 = (Class) obj;
                cls5.getClass();
                if (Modifier.isStatic(cls5.getModifiers())) {
                    return null;
                }
                return cls5.getDeclaringClass();
            case 22:
                Class cls6 = (Class) obj;
                cls6.getClass();
                TypeVariable[] typeParameters = cls6.getTypeParameters();
                typeParameters.getClass();
                return ix.r0(typeParameters);
            case 23:
                ParameterizedType parameterizedType = (ParameterizedType) obj;
                parameterizedType.getClass();
                Type ownerType = parameterizedType.getOwnerType();
                if (ownerType instanceof ParameterizedType) {
                    return (ParameterizedType) ownerType;
                }
                return null;
            case 24:
                ParameterizedType parameterizedType2 = (ParameterizedType) obj;
                parameterizedType2.getClass();
                Type[] actualTypeArguments = parameterizedType2.getActualTypeArguments();
                actualTypeArguments.getClass();
                return ix.d1(actualTypeArguments);
            case 25:
                zy2 zy2Var2 = (zy2) obj;
                zy2Var2.getClass();
                return "  - " + zy2Var2 + " (" + an7.a(zy2Var2) + ')';
            case 26:
                n23 n23Var = (n23) obj;
                n23Var.getClass();
                return n23Var.e;
            case 27:
                n23 n23Var2 = (n23) obj;
                n23Var2.getClass();
                return n23Var2.c;
            case 28:
                float[] fArr = ((tl3) obj).a;
                return nm6Var;
            default:
                s43 s43Var = (s43) obj;
                mf1 mf1Var = mf1.c;
                s43Var.getClass();
                return s43Var;
        }
    }
}
