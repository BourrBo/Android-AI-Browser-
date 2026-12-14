package com.aibrowser.runtime;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class lf1 implements k82 {
    public final /* synthetic */ byte k;
    public static final lf1 l = new lf1((byte) 0);
    public static final lf1 m = new lf1((byte) 1);
    public static final lf1 n = new lf1((byte) 2);
    public static final lf1 o = new lf1((byte) 3);
    public static final lf1 p = new lf1((byte) 4);
    public static final lf1 q = new lf1((byte) 5);
    public static final lf1 r = new lf1((byte) 6);
    public static final lf1 s = new lf1((byte) 7);
    public static final lf1 t = new lf1((byte) 8);
    public static final lf1 u = new lf1((byte) 9);
    public static final lf1 v = new lf1((byte) 10);
    public static final lf1 w = new lf1((byte) 11);
    public static final lf1 x = new lf1((byte) 12);
    public static final lf1 y = new lf1((byte) 13);
    public static final lf1 z = new lf1((byte) 14);
    public static final lf1 A = new lf1((byte) 15);
    public static final lf1 B = new lf1((byte) 16);
    public static final lf1 C = new lf1((byte) 17);
    public static final lf1 D = new lf1((byte) 18);
    public static final lf1 E = new lf1((byte) 19);
    public static final lf1 F = new lf1((byte) 20);
    public static final lf1 G = new lf1((byte) 21);
    public static final lf1 H = new lf1((byte) 22);
    public static final lf1 I = new lf1((byte) 23);
    public static final lf1 J = new lf1((byte) 24);
    public static final lf1 K = new lf1((byte) 25);
    public static final lf1 L = new lf1((byte) 26);
    public static final lf1 M = new lf1((byte) 27);
    public static final lf1 N = new lf1((byte) 28);
    public static final lf1 O = new lf1((byte) 29);

    public /* synthetic */ lf1(byte b) {
        this.k = b;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        s43 type;
        switch (this.k) {
            case 0:
                mf1 mf1Var = mf1.c;
                return "";
            case 1:
                s43 s43Var = (s43) obj;
                yz2[] yz2VarArr = pf1.Z;
                s43Var.getClass();
                return s43Var;
            case 2:
                yz2[] yz2VarArr2 = pf1.Z;
                ((up6) obj).getClass();
                return "...";
            case 3:
                f91 f91Var = (f91) obj;
                int i = tf1.a;
                f91Var.getClass();
                return f91Var.q();
            case 4:
                return ((up6) obj).getType();
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                r25 r25Var = (r25) obj;
                cu0 cu0Var = jx1.a;
                r25Var.getClass();
                yy2 yy2VarD = ((s25) r25Var).k.d;
                if (yy2VarD == null) {
                    yy2VarD = r25Var.D();
                }
                gy2 gy2Var = yy2VarD instanceof gy2 ? (gy2) yy2VarD : null;
                return Boolean.valueOf(gy2Var != null && hw2.m(gy2Var).isInterface());
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                r25 r25Var2 = (r25) obj;
                cu0 cu0Var2 = jx1.a;
                r25Var2.getClass();
                yy2 yy2VarD2 = ((s25) r25Var2).k.d;
                if (yy2VarD2 == null) {
                    yy2VarD2 = r25Var2.D();
                }
                return Boolean.valueOf(qp2.o(yy2VarD2, f35.a.b(Object.class)));
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                ((aq0) obj).getClass();
                return 0;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                return Boolean.TRUE;
            case lo8.a /* 9 */:
                s43 s43Var2 = (s43) obj;
                s43Var2.getClass();
                return s43Var2.toString();
            case lo8.b /* 10 */:
                s43 s43Var3 = (s43) obj;
                s43Var3.getClass();
                return s43Var3.toString();
            case 11:
                rz2 rz2Var = (rz2) obj;
                rz2Var.getClass();
                return p15.b(hw2.m(go8.b(rz2Var.getType())));
            case lo8.c /* 12 */:
                xq3 xq3Var = (xq3) obj;
                Map map = yq2.a;
                xq3Var.getClass();
                up6 up6VarB = of8.b(wq2.b, xq3Var.f().j(dy5.t));
                return (up6VarB == null || (type = up6VarB.getType()) == null) ? xu1.c(vu1.M, new String[0]) : type;
            case 13:
                xq3 xq3Var2 = (xq3) obj;
                qe0 qe0Var = wv2.d;
                xq3Var2.getClass();
                List list = (List) c48.a(xq3Var2.N(wv2.f).o, rb3.r[0]);
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list) {
                    if (obj2 instanceof oe0) {
                        arrayList.add(obj2);
                    }
                }
                return (f91) is0.D0(arrayList);
            case 14:
                Class<?> returnType = ((Method) obj).getReturnType();
                returnType.getClass();
                return p15.b(returnType);
            case xb8.e /* 15 */:
                nw1 nw1Var = (nw1) obj;
                nw1 nw1Var2 = ux2.a;
                nw1Var.getClass();
                nw1Var.a(tx2.a);
                nw1Var.a(tx2.b);
                nw1Var.a(tx2.c);
                nw1Var.a(tx2.d);
                nw1Var.a(tx2.e);
                nw1Var.a(tx2.f);
                nw1Var.a(tx2.g);
                nw1Var.a(tx2.h);
                nw1Var.a(tx2.i);
                nw1Var.a(tx2.j);
                nw1Var.a(tx2.k);
                nw1Var.a(tx2.l);
                nw1Var.a(vn5.a);
                return nm6.a;
            case 16:
                su4 su4Var = (su4) obj;
                m35 m35Var = yy2.k;
                su4Var.getClass();
                return mf1.e.n(su4Var) + " | " + ua5.b(su4Var).a();
            case 17:
                j23 j23Var = (j23) obj;
                m35 m35Var2 = yy2.k;
                j23Var.getClass();
                return j23Var.b + " | " + an8.c(j23Var).a;
            case 18:
                e92 e92Var = (e92) obj;
                m35 m35Var3 = yy2.k;
                e92Var.getClass();
                return mf1.e.n(e92Var) + " | " + ua5.c(e92Var).a();
            case 19:
                Method method = (Method) obj;
                m35 m35Var4 = yy2.k;
                method.getClass();
                return fr7.c(method);
            case 20:
                d23 d23Var = (d23) obj;
                m35 m35Var5 = yy2.k;
                d23Var.getClass();
                return String.valueOf(an8.b(d23Var).a);
            case 21:
                Constructor constructor = (Constructor) obj;
                m35 m35Var6 = yy2.k;
                constructor.getClass();
                return fr7.a(constructor);
            case 22:
                Field field = (Field) obj;
                m35 m35Var7 = yy2.k;
                return field.getName() + ' ' + field.getType();
            case 23:
                a03 a03Var = (a03) obj;
                a03Var.getClass();
                vy2 vy2VarJ = a03Var.J();
                c03 c03Var = vy2VarJ instanceof c03 ? (c03) vy2VarJ : null;
                if (c03Var != null) {
                    return (a03) is0.F0(c03Var.getUpperBounds());
                }
                return null;
            case 24:
                gh4 gh4Var = (gh4) obj;
                gh4Var.getClass();
                return ((String) gh4Var.k) + " = " + ((y13) gh4Var.l);
            case 25:
                i25 i25Var = (i25) obj;
                int i2 = q83.v;
                i25Var.getClass();
                return Boolean.valueOf(!Modifier.isStatic(i25Var.b().getModifiers()));
            case 26:
                ur5 ur5Var = (ur5) obj;
                yz2[] yz2VarArr3 = c93.m;
                ur5Var.getClass();
                return ur5Var;
            case 27:
                i25 i25Var2 = (i25) obj;
                int i3 = e93.p;
                i25Var2.getClass();
                return Boolean.valueOf(Modifier.isStatic(i25Var2.b().getModifiers()));
            case 28:
                um3 um3Var = (um3) obj;
                int i4 = e93.p;
                um3Var.getClass();
                return um3Var.f();
            default:
                int i5 = e93.p;
                pq0 pq0VarA = ((s43) obj).o0().A();
                if (pq0VarA instanceof uq3) {
                    return (uq3) pq0VarA;
                }
                return null;
        }
    }
}
