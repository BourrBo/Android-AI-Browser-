package com.aibrowser.runtime;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class cn7 {
    public static final void a(lq3 lq3Var, z92 z92Var, int i) {
        lq3 lq3Var2;
        z92Var.X(-1216637822);
        int i2 = i | 6;
        byte b = 1;
        if (z92Var.N(i2 & 1, (i2 & 3) != 2)) {
            zy1 zy1Var = qt5.a;
            zn1 zn1Var = ws0.a;
            q26.a(zy1Var, null, ((us0) z92Var.j(zn1Var)).u, ((us0) z92Var.j(zn1Var)).v, 0.0f, 0.0f, nl7.a, z92Var, 12582912, 114);
            lq3Var2 = iq3.k;
        } else {
            z92Var.Q();
            lq3Var2 = lq3Var;
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new uf2(lq3Var2, i, b);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object b(w25 w25Var, Member member) throws mi2 {
        try {
            xe1.x.getClass();
            Object obj = xe1.z;
            if (obj == null || obj == null) {
                List listG = w25Var.g();
                if (listG == null || !listG.isEmpty()) {
                    Iterator it = listG.iterator();
                    do {
                        if (it.hasNext()) {
                        }
                    } while (((rz2) it.next()).h() != qz2.m);
                }
                throw new RuntimeException('\'' + w25Var + "' is not an extension property and thus getExtensionDelegate() is not going to work, use getDelegate() instead");
            }
            Object objC = t25.e(w25Var) ? t25.c(w25Var) : null;
            xe1.x.getClass();
            if (objC == xe1.z) {
                objC = null;
            }
            t25.e(w25Var);
            AccessibleObject accessibleObject = member != 0 ? (AccessibleObject) member : null;
            if (accessibleObject != null) {
                accessibleObject.setAccessible(zn8.a(w25Var));
            }
            if (member == 0) {
                return null;
            }
            if (member instanceof Field) {
                return ((Field) member).get(objC);
            }
            if (!(member instanceof Method)) {
                throw new AssertionError("delegate field/method " + member + " neither field nor method");
            }
            int length = ((Method) member).getParameterTypes().length;
            if (length == 0) {
                return ((Method) member).invoke(null, null);
            }
            if (length == 1) {
                Method method = (Method) member;
                if (objC == null) {
                    Class<?> cls = ((Method) member).getParameterTypes()[0];
                    cls.getClass();
                    objC = uo6.f(cls);
                }
                return method.invoke(null, objC);
            }
            if (length == 2) {
                Method method2 = (Method) member;
                Class<?> cls2 = ((Method) member).getParameterTypes()[1];
                cls2.getClass();
                return method2.invoke(null, objC, uo6.f(cls2));
            }
            throw new AssertionError("delegate method " + member + " should take 0, 1, or 2 parameters");
        } catch (IllegalAccessException e) {
            throw new mi2("Cannot obtain the delegate of a non-accessible property. Use \"isAccessible = true\" to make the property accessible", e);
        }
    }

    public static final boolean c(w25 w25Var) {
        w25Var.getClass();
        return yy2.k.d(w25Var.m());
    }
}
