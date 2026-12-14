package com.aibrowser.runtime;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class zn8 {
    public static final boolean a(ey2 ey2Var) {
        jk0 jk0VarY;
        if (ey2Var instanceof jz2) {
            yz2 yz2Var = (yz2) ey2Var;
            Field fieldB = an7.b(yz2Var);
            if (!(fieldB != null ? fieldB.isAccessible() : true)) {
                return false;
            }
            Method methodC = an7.c(yz2Var.b());
            if (!(methodC != null ? methodC.isAccessible() : true)) {
                return false;
            }
            Method methodC2 = an7.c(((jz2) ey2Var).c());
            if (!(methodC2 != null ? methodC2.isAccessible() : true)) {
                return false;
            }
        } else if (ey2Var instanceof yz2) {
            yz2 yz2Var2 = (yz2) ey2Var;
            Field fieldB2 = an7.b(yz2Var2);
            if (!(fieldB2 != null ? fieldB2.isAccessible() : true)) {
                return false;
            }
            Method methodC3 = an7.c(yz2Var2.b());
            if (!(methodC3 != null ? methodC3.isAccessible() : true)) {
                return false;
            }
        } else if (ey2Var instanceof tz2) {
            Field fieldB3 = an7.b(((tz2) ey2Var).S());
            if (!(fieldB3 != null ? fieldB3.isAccessible() : true)) {
                return false;
            }
            Method methodC4 = an7.c((zy2) ey2Var);
            if (!(methodC4 != null ? methodC4.isAccessible() : true)) {
                return false;
            }
        } else if (ey2Var instanceof ez2) {
            Field fieldB4 = an7.b(((ez2) ey2Var).S());
            if (!(fieldB4 != null ? fieldB4.isAccessible() : true)) {
                return false;
            }
            Method methodC5 = an7.c((zy2) ey2Var);
            if (!(methodC5 != null ? methodC5.isAccessible() : true)) {
                return false;
            }
        } else {
            if (!(ey2Var instanceof zy2)) {
                StringBuilder sb = new StringBuilder("Unknown callable: ");
                sb.append(ey2Var);
                Class<?> cls = ey2Var.getClass();
                sb.append(" (");
                sb.append(cls);
                sb.append(')');
                throw new UnsupportedOperationException(sb.toString());
            }
            zy2 zy2Var = (zy2) ey2Var;
            Method methodC6 = an7.c(zy2Var);
            if (!(methodC6 != null ? methodC6.isAccessible() : true)) {
                return false;
            }
            r25 r25VarA = uo6.a(ey2Var);
            Member memberB = (r25VarA == null || (jk0VarY = r25VarA.y()) == null) ? null : jk0VarY.b();
            AccessibleObject accessibleObject = memberB instanceof AccessibleObject ? (AccessibleObject) memberB : null;
            if (!(accessibleObject != null ? accessibleObject.isAccessible() : true)) {
                return false;
            }
            Constructor constructorA = an7.a(zy2Var);
            if (!(constructorA != null ? constructorA.isAccessible() : true)) {
                return false;
            }
        }
        return true;
    }
}
