package com.aibrowser.runtime;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class kg7 extends nf7 {
    private static final Map zbb = new ConcurrentHashMap();
    protected ph7 zbc;
    private int zbd;

    public kg7() {
        this.zba = 0;
        this.zbd = -1;
        this.zbc = ph7.f;
    }

    public static void d(Class cls, kg7 kg7Var) {
        kg7Var.c();
        zbb.put(cls, kg7Var);
    }

    public static final boolean f(kg7 kg7Var, boolean z) {
        byte bByteValue = ((Byte) kg7Var.i(1, null)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zF = gh7.c.a(kg7Var.getClass()).f(kg7Var);
        if (z) {
            kg7Var.i(2, true == zF ? kg7Var : null);
        }
        return zF;
    }

    public static kg7 l(Class cls) {
        Map map = zbb;
        kg7 kg7Var = (kg7) map.get(cls);
        if (kg7Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                kg7Var = (kg7) map.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (kg7Var != null) {
            return kg7Var;
        }
        try {
            kg7 kg7Var2 = (kg7) ((kg7) sh7.a.allocateInstance(cls)).i(6, null);
            if (kg7Var2 == null) {
                throw new IllegalStateException();
            }
            map.put(cls, kg7Var2);
            return kg7Var2;
        } catch (InstantiationException e2) {
            throw new IllegalStateException(e2);
        }
    }

    public static kg7 m(kg7 kg7Var, byte[] bArr, yf7 yf7Var) throws tg7 {
        int length = bArr.length;
        if (length != 0) {
            kg7 kg7Var2 = (kg7) kg7Var.i(4, null);
            try {
                jh7 jh7VarA = gh7.c.a(kg7Var2.getClass());
                jh7VarA.c(kg7Var2, bArr, 0, length, new rf7(yf7Var));
                jh7VarA.e(kg7Var2);
                kg7Var = kg7Var2;
            } catch (oh7 e) {
                b35.b(e.getMessage());
                return null;
            } catch (tg7 e2) {
                throw e2;
            } catch (IOException e3) {
                if (e3.getCause() instanceof tg7) {
                    throw ((tg7) e3.getCause());
                }
                throw new tg7(e3.getMessage(), e3);
            } catch (IndexOutOfBoundsException unused) {
                b35.b("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return null;
            }
        }
        if (kg7Var == null || f(kg7Var, true)) {
            return kg7Var;
        }
        b35.b(new oh7().getMessage());
        return null;
    }

    public static Object n(Method method, kg7 kg7Var, Object... objArr) {
        try {
            return method.invoke(kg7Var, objArr);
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

    @Override // com.aibrowser.runtime.nf7
    public final int a(jh7 jh7Var) {
        if (g()) {
            int iB = jh7Var.b(this);
            if (iB >= 0) {
                return iB;
            }
            lw.r(ps4.h(iB, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zbd & Integer.MAX_VALUE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int iB2 = jh7Var.b(this);
        if (iB2 >= 0) {
            this.zbd = (this.zbd & Integer.MIN_VALUE) | iB2;
            return iB2;
        }
        lw.r(ps4.h(iB2, "serialized size must be non-negative, was "));
        return 0;
    }

    public final void c() {
        this.zbd &= Integer.MAX_VALUE;
    }

    public final void e() {
        this.zbd = (this.zbd & Integer.MIN_VALUE) | Integer.MAX_VALUE;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return gh7.c.a(getClass()).g(this, (kg7) obj);
    }

    public final boolean g() {
        return (this.zbd & Integer.MIN_VALUE) != 0;
    }

    public final void h(wf7 wf7Var) {
        jh7 jh7VarA = gh7.c.a(getClass());
        ln3 ln3Var = wf7Var.a;
        if (ln3Var == null) {
            ln3Var = new ln3(wf7Var);
        }
        jh7VarA.i(this, ln3Var);
    }

    public final int hashCode() {
        if (g()) {
            return gh7.c.a(getClass()).a(this);
        }
        int i = this.zba;
        if (i != 0) {
            return i;
        }
        int iA = gh7.c.a(getClass()).a(this);
        this.zba = iA;
        return iA;
    }

    public abstract Object i(int i, kg7 kg7Var);

    public final int j() {
        if (g()) {
            int iB = gh7.c.a(getClass()).b(this);
            if (iB >= 0) {
                return iB;
            }
            lw.r(ps4.h(iB, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zbd & Integer.MAX_VALUE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int iB2 = gh7.c.a(getClass()).b(this);
        if (iB2 >= 0) {
            this.zbd = (this.zbd & Integer.MIN_VALUE) | iB2;
            return iB2;
        }
        lw.r(ps4.h(iB2, "serialized size must be non-negative, was "));
        return 0;
    }

    public final eg7 k() {
        return (eg7) i(5, null);
    }

    public final String toString() {
        String string = super.toString();
        char[] cArr = ch7.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(string);
        ch7.c(this, sb, 0);
        return sb.toString();
    }
}
