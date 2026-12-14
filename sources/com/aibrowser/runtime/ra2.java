package com.aibrowser.runtime;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ra2 extends e1 {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, ra2> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize;
    protected qm6 unknownFields;

    public ra2() {
        this.memoizedHashCode = 0;
        this.memoizedSerializedSize = -1;
        this.unknownFields = qm6.f;
    }

    public static ra2 d(Class cls) {
        ra2 ra2Var = defaultInstanceMap.get(cls);
        if (ra2Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                ra2Var = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (ra2Var != null) {
            return ra2Var;
        }
        try {
            ra2 ra2Var2 = (ra2) ((ra2) fn6.a.allocateInstance(cls)).c(6);
            if (ra2Var2 == null) {
                throw new IllegalStateException();
            }
            defaultInstanceMap.put(cls, ra2Var2);
            return ra2Var2;
        } catch (InstantiationException e2) {
            throw new IllegalStateException(e2);
        }
    }

    public static Object e(Method method, ra2 ra2Var, Object... objArr) {
        try {
            return method.invoke(ra2Var, objArr);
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

    public static final boolean f(ra2 ra2Var, boolean z) {
        byte bByteValue = ((Byte) ra2Var.c(1)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        lx4 lx4Var = lx4.c;
        lx4Var.getClass();
        boolean zD = lx4Var.a(ra2Var.getClass()).d(ra2Var);
        if (z) {
            ra2Var.c(2);
        }
        return zD;
    }

    public static void j(Class cls, ra2 ra2Var) {
        ra2Var.h();
        defaultInstanceMap.put(cls, ra2Var);
    }

    @Override // com.aibrowser.runtime.e1
    public final int a(ld5 ld5Var) {
        int iE;
        int iE2;
        if (g()) {
            if (ld5Var == null) {
                lx4 lx4Var = lx4.c;
                lx4Var.getClass();
                iE2 = lx4Var.a(getClass()).e(this);
            } else {
                iE2 = ld5Var.e(this);
            }
            if (iE2 >= 0) {
                return iE2;
            }
            lw.r(ps4.h(iE2, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.memoizedSerializedSize;
        if ((i & Integer.MAX_VALUE) != Integer.MAX_VALUE) {
            return i & Integer.MAX_VALUE;
        }
        if (ld5Var == null) {
            lx4 lx4Var2 = lx4.c;
            lx4Var2.getClass();
            iE = lx4Var2.a(getClass()).e(this);
        } else {
            iE = ld5Var.e(this);
        }
        k(iE);
        return iE;
    }

    @Override // com.aibrowser.runtime.e1
    public final void b(bs0 bs0Var) {
        lx4 lx4Var = lx4.c;
        lx4Var.getClass();
        ld5 ld5VarA = lx4Var.a(getClass());
        d45 d45Var = bs0Var.a;
        if (d45Var == null) {
            d45Var = new d45(bs0Var);
        }
        ld5VarA.h(this, d45Var);
    }

    public abstract Object c(int i);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        lx4 lx4Var = lx4.c;
        lx4Var.getClass();
        return lx4Var.a(getClass()).g(this, (ra2) obj);
    }

    public final boolean g() {
        return (this.memoizedSerializedSize & MUTABLE_FLAG_MASK) != 0;
    }

    public final void h() {
        this.memoizedSerializedSize &= Integer.MAX_VALUE;
    }

    public final int hashCode() {
        if (g()) {
            lx4 lx4Var = lx4.c;
            lx4Var.getClass();
            return lx4Var.a(getClass()).a(this);
        }
        int i = this.memoizedHashCode;
        if (i != 0) {
            return i;
        }
        lx4 lx4Var2 = lx4.c;
        lx4Var2.getClass();
        int iA = lx4Var2.a(getClass()).a(this);
        this.memoizedHashCode = iA;
        return iA;
    }

    public final ra2 i() {
        return (ra2) c(4);
    }

    public final void k(int i) {
        if (i < 0) {
            lw.r(ps4.h(i, "serialized size must be non-negative, was "));
        } else {
            this.memoizedSerializedSize = (i & Integer.MAX_VALUE) | (this.memoizedSerializedSize & MUTABLE_FLAG_MASK);
        }
    }

    public final String toString() {
        return ko3.d(this, super.toString());
    }
}
