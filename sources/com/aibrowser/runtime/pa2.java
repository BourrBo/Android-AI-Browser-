package com.aibrowser.runtime;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class pa2 {
    public final d1 a;
    public final Object b;
    public final d1 c;
    public final oa2 d;
    public final Method e;

    public pa2(d1 d1Var, Object obj, d1 d1Var2, oa2 oa2Var, Class cls) {
        if (d1Var == null) {
            lw.n("Null containingTypeDefaultInstance");
            throw null;
        }
        if (oa2Var.l == rx6.p && d1Var2 == null) {
            lw.n("Null messageDefaultInstance");
            throw null;
        }
        this.a = d1Var;
        this.b = obj;
        this.c = d1Var2;
        this.d = oa2Var;
        if (!ro2.class.isAssignableFrom(cls)) {
            this.e = null;
            return;
        }
        try {
            this.e = cls.getMethod("valueOf", Integer.TYPE);
        } catch (NoSuchMethodException e) {
            String name = cls.getName();
            StringBuilder sb = new StringBuilder(name.length() + 52);
            sb.append("Generated message class \"");
            sb.append(name);
            sb.append("\" missing method \"valueOf\".");
            throw new RuntimeException(sb.toString(), e);
        }
    }

    public final Object a(Object obj) {
        if (this.d.l.k != tx6.s) {
            return obj;
        }
        try {
            return this.e.invoke(null, (Integer) obj);
        } catch (IllegalAccessException e) {
            zu3.l("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            zu3.l("Unexpected exception thrown by generated accessor method.", cause);
            return null;
        }
    }

    public final Object b(Object obj) {
        return this.d.l.k == tx6.s ? Integer.valueOf(((ro2) obj).a()) : obj;
    }
}
