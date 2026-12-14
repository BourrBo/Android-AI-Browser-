package com.aibrowser.runtime;

import android.os.Parcel;
import android.os.Parcelable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class dr6 {
    public final cx a;
    public final cx b;
    public final cx c;

    public dr6(cx cxVar, cx cxVar2, cx cxVar3) {
        this.a = cxVar;
        this.b = cxVar2;
        this.c = cxVar3;
    }

    public abstract er6 a();

    public final Class b(Class cls) throws ClassNotFoundException {
        String name = cls.getName();
        cx cxVar = this.c;
        Class cls2 = (Class) cxVar.get(name);
        if (cls2 != null) {
            return cls2;
        }
        Class<?> cls3 = Class.forName(cls.getPackage().getName() + "." + cls.getSimpleName() + "Parcelizer", false, cls.getClassLoader());
        cxVar.put(cls.getName(), cls3);
        return cls3;
    }

    public final Method c(String str) throws NoSuchMethodException {
        cx cxVar = this.a;
        Method method = (Method) cxVar.get(str);
        if (method != null) {
            return method;
        }
        System.currentTimeMillis();
        Method declaredMethod = Class.forName(str, true, dr6.class.getClassLoader()).getDeclaredMethod("read", dr6.class);
        cxVar.put(str, declaredMethod);
        return declaredMethod;
    }

    public final Method d(Class cls) throws NoSuchMethodException, ClassNotFoundException {
        String name = cls.getName();
        cx cxVar = this.b;
        Method method = (Method) cxVar.get(name);
        if (method != null) {
            return method;
        }
        Class clsB = b(cls);
        System.currentTimeMillis();
        Method declaredMethod = clsB.getDeclaredMethod("write", cls, dr6.class);
        cxVar.put(cls.getName(), declaredMethod);
        return declaredMethod;
    }

    public abstract boolean e(int i);

    public final Parcelable f(Parcelable parcelable, int i) {
        if (!e(i)) {
            return parcelable;
        }
        return ((er6) this).e.readParcelable(er6.class.getClassLoader());
    }

    public final fr6 g() {
        String string = ((er6) this).e.readString();
        if (string == null) {
            return null;
        }
        try {
            return (fr6) c(string).invoke(null, a());
        } catch (ClassNotFoundException e) {
            zu3.l("VersionedParcel encountered ClassNotFoundException", e);
            return null;
        } catch (IllegalAccessException e2) {
            zu3.l("VersionedParcel encountered IllegalAccessException", e2);
            return null;
        } catch (NoSuchMethodException e3) {
            zu3.l("VersionedParcel encountered NoSuchMethodException", e3);
            return null;
        } catch (InvocationTargetException e4) {
            if (e4.getCause() instanceof RuntimeException) {
                throw ((RuntimeException) e4.getCause());
            }
            zu3.l("VersionedParcel encountered InvocationTargetException", e4);
            return null;
        }
    }

    public abstract void h(int i);

    public final void i(fr6 fr6Var) {
        if (fr6Var == null) {
            ((er6) this).e.writeString(null);
            return;
        }
        try {
            ((er6) this).e.writeString(b(fr6Var.getClass()).getName());
            er6 er6VarA = a();
            try {
                d(fr6Var.getClass()).invoke(null, fr6Var, er6VarA);
                Parcel parcel = er6VarA.e;
                int i = er6VarA.i;
                if (i >= 0) {
                    int i2 = er6VarA.d.get(i);
                    int iDataPosition = parcel.dataPosition();
                    parcel.setDataPosition(i2);
                    parcel.writeInt(iDataPosition - i2);
                    parcel.setDataPosition(iDataPosition);
                }
            } catch (ClassNotFoundException e) {
                zu3.l("VersionedParcel encountered ClassNotFoundException", e);
            } catch (IllegalAccessException e2) {
                zu3.l("VersionedParcel encountered IllegalAccessException", e2);
            } catch (NoSuchMethodException e3) {
                zu3.l("VersionedParcel encountered NoSuchMethodException", e3);
            } catch (InvocationTargetException e4) {
                if (e4.getCause() instanceof RuntimeException) {
                    throw ((RuntimeException) e4.getCause());
                }
                zu3.l("VersionedParcel encountered InvocationTargetException", e4);
            }
        } catch (ClassNotFoundException e5) {
            zu3.l(fr6Var.getClass().getSimpleName().concat(" does not have a Parcelizer"), e5);
        }
    }
}
