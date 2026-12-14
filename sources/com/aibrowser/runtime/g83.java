package com.aibrowser.runtime;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g83 {
    public final Object a;

    public g83(byte b) {
        switch (b) {
            case 1:
                et3 et3Var = un2.a;
                this.a = new et3();
                break;
            case 2:
                this.a = new Object();
                break;
            case 3:
                this.a = ip2.A(Boolean.FALSE);
                break;
            default:
                this.a = new HashMap();
                break;
        }
    }

    public abstract void a(dn5 dn5Var);

    public abstract void b();

    public abstract Object c(Object obj);

    public abstract void d();

    public Object e(Object obj) {
        synchronized (((HashMap) this.a)) {
            try {
                if (((HashMap) this.a).containsKey(obj)) {
                    return ((HashMap) this.a).get(obj);
                }
                Object objC = c(obj);
                ((HashMap) this.a).put(obj, objC);
                return objC;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean f(long j, Object obj) {
        if (fn6.g) {
            return fn6.e(j, obj);
        }
        return ((byte) ((fn6.f((-4) & j, obj) >>> ((int) ((j & 3) << 3))) & 255)) != 0;
    }

    public abstract Object g();

    public double h(long j, Object obj) {
        return Double.longBitsToDouble(((Unsafe) this.a).getLong(obj, j));
    }

    public float i(long j, Object obj) {
        return Float.intBitsToFloat(((Unsafe) this.a).getInt(obj, j));
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public List j(ca3 ca3Var, int i, long j) {
        et3 et3Var = (et3) this.a;
        List list = (List) et3Var.b(i);
        if (list != null) {
            return list;
        }
        y93 y93Var = ca3Var.m;
        et3 et3Var2 = ca3Var.n;
        List listO = (List) et3Var2.b(i);
        if (listO == null) {
            Object objB = y93Var.b(i);
            listO = ca3Var.l.O(ca3Var.k.a(i, objB, y93Var.c(i)), objB);
            et3Var2.h(i, listO);
        }
        int size = listO.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(((vl3) listO.get(i2)).F(j));
        }
        et3Var.h(i, arrayList);
        return arrayList;
    }

    public abstract Object k();

    public void l(Object obj, long j, boolean z) {
        if (fn6.g) {
            fn6.k(z ? (byte) 1 : (byte) 0, j, obj);
        } else {
            fn6.l(z ? (byte) 1 : (byte) 0, j, obj);
        }
    }

    public void m(byte b, long j, Object obj) {
        if (fn6.g) {
            fn6.k(b, j, obj);
        } else {
            fn6.l(b, j, obj);
        }
    }

    public void n(Object obj, long j, double d) {
        ((Unsafe) this.a).putLong(obj, j, Double.doubleToLongBits(d));
    }

    public void o(Object obj, long j, float f) {
        ((Unsafe) this.a).putInt(obj, j, Float.floatToIntBits(f));
    }

    public abstract k82 p(dn5 dn5Var);

    public abstract void q(en0 en0Var);

    public abstract void r(Object obj);

    public boolean s() {
        Unsafe unsafe = (Unsafe) this.a;
        if (unsafe == null) {
            return false;
        }
        try {
            Class<?> cls = unsafe.getClass();
            cls.getMethod("objectFieldOffset", Field.class);
            cls.getMethod("arrayBaseOffset", Class.class);
            cls.getMethod("arrayIndexScale", Class.class);
            Class cls2 = Long.TYPE;
            cls.getMethod("getInt", Object.class, cls2);
            cls.getMethod("putInt", Object.class, cls2, Integer.TYPE);
            cls.getMethod("getLong", Object.class, cls2);
            cls.getMethod("putLong", Object.class, cls2, cls2);
            cls.getMethod("getObject", Object.class, cls2);
            cls.getMethod("putObject", Object.class, cls2, Object.class);
            return true;
        } catch (Throwable th) {
            fn6.i(th);
            return false;
        }
    }

    public boolean t() {
        return false;
    }

    public g83(Unsafe unsafe) {
        this.a = unsafe;
    }

    public void v() {
    }

    public void u(pg6 pg6Var) {
    }
}
