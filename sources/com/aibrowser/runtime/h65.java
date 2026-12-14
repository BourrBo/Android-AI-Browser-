package com.aibrowser.runtime;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class h65 {
    public final ConcurrentHashMap a = new ConcurrentHashMap();
    public final sj0 b;
    public final zh2 c;
    public final List d;
    public final List e;

    public h65(sj0 sj0Var, zh2 zh2Var, List list, List list2) {
        this.b = sj0Var;
        this.c = zh2Var;
        this.d = list;
        this.e = list2;
    }

    public final vj0 a(Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "returnType == null");
        Objects.requireNonNull(annotationArr, "annotations == null");
        List list = this.e;
        int iIndexOf = list.indexOf(null) + 1;
        int size = list.size();
        for (int i = iIndexOf; i < size; i++) {
            vj0 vj0VarA = ((uj0) list.get(i)).a(type, annotationArr);
            if (vj0VarA != null) {
                return vj0VarA;
            }
        }
        StringBuilder sb = new StringBuilder("Could not locate call adapter for ");
        sb.append(type);
        sb.append(".\n  Tried:");
        int size2 = list.size();
        while (iIndexOf < size2) {
            sb.append("\n   * ");
            sb.append(((uj0) list.get(iIndexOf)).getClass().getName());
            iIndexOf++;
        }
        throw new IllegalArgumentException(sb.toString());
    }

    public final m11 b(Type type, Annotation[] annotationArr, Annotation[] annotationArr2) {
        vj8 vj8Var;
        Objects.requireNonNull(type, "type == null");
        Objects.requireNonNull(annotationArr2, "methodAnnotations == null");
        List list = this.d;
        int iIndexOf = list.indexOf(null) + 1;
        int size = list.size();
        for (int i = iIndexOf; i < size; i++) {
            switch (((ce0) list.get(i)).a) {
                case 0:
                    if (w45.class.isAssignableFrom(mu7.e(type))) {
                        vj8Var = vj8.n;
                        break;
                    }
                default:
                    vj8Var = null;
                    break;
            }
            if (vj8Var != null) {
                return vj8Var;
            }
        }
        StringBuilder sb = new StringBuilder("Could not locate RequestBody converter for ");
        sb.append(type);
        sb.append(".\n  Tried:");
        int size2 = list.size();
        while (iIndexOf < size2) {
            sb.append("\n   * ");
            sb.append(((ce0) list.get(iIndexOf)).getClass().getName());
            iIndexOf++;
        }
        throw new IllegalArgumentException(sb.toString());
    }

    /* JADX WARN: Code duplicated, block: B:8:0x002e  */
    public final m11 c(Type type, Annotation[] annotationArr) {
        m11 m11Var;
        m11 fr2Var;
        Objects.requireNonNull(type, "type == null");
        Objects.requireNonNull(annotationArr, "annotations == null");
        List list = this.d;
        int iIndexOf = list.indexOf(null) + 1;
        int size = list.size();
        for (int i = iIndexOf; i < size; i++) {
            switch (((ce0) list.get(i)).a) {
                case 0:
                    if (type == v55.class) {
                        m11Var = mu7.h(annotationArr, uz5.class) ? pm8.n : pc2.n;
                    } else if (type == Void.class) {
                        m11Var = zs8.n;
                    } else if (mu7.b && type == nm6.class) {
                        m11Var = sr8.n;
                    } else {
                        fr2Var = null;
                    }
                    fr2Var = m11Var;
                    break;
                default:
                    if (mu7.e(type) != Optional.class) {
                        fr2Var = null;
                    } else {
                        fr2Var = new fr2((Object) c(mu7.d(0, (ParameterizedType) type), annotationArr), (byte) 10);
                    }
                    break;
            }
            if (fr2Var != null) {
                return fr2Var;
            }
        }
        StringBuilder sb = new StringBuilder("Could not locate ResponseBody converter for ");
        sb.append(type);
        sb.append(".\n  Tried:");
        int size2 = list.size();
        while (iIndexOf < size2) {
            sb.append("\n   * ");
            sb.append(((ce0) list.get(iIndexOf)).getClass().getName());
            iIndexOf++;
        }
        throw new IllegalArgumentException(sb.toString());
    }

    public final void d(Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "type == null");
        List list = this.d;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ((ce0) list.get(i)).getClass();
        }
    }
}
