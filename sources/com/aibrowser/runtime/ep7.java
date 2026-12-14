package com.aibrowser.runtime;

import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ep7 implements Map, Serializable {
    public final /* synthetic */ byte k;
    public final transient Object[] l;
    public transient AbstractCollection m;
    public transient AbstractCollection n;
    public transient AbstractCollection o;

    public /* synthetic */ ep7(Object[] objArr, byte b) {
        this.k = b;
        this.l = objArr;
    }

    @Override // java.util.Map
    public final void clear() {
        switch (this.k) {
            case 0:
                throw new UnsupportedOperationException();
            case 1:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        switch (this.k) {
            case 0:
                return get(obj) != null;
            case 1:
                return get(obj) != null;
            default:
                return get(obj) != null;
        }
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        switch (this.k) {
            case 0:
                bp7 bp7Var = (bp7) this.o;
                if (bp7Var == null) {
                    bp7Var = new bp7(1, this.l);
                    this.o = bp7Var;
                }
                return bp7Var.contains(obj);
            case 1:
                rt8 rt8Var = (rt8) this.o;
                if (rt8Var == null) {
                    rt8Var = new rt8(1, this.l);
                    this.o = rt8Var;
                }
                return rt8Var.contains(obj);
            default:
                st8 st8Var = (st8) this.o;
                if (st8Var == null) {
                    st8Var = new st8(1, this.l);
                    this.o = st8Var;
                }
                return st8Var.contains(obj);
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.io.Serializable, java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.io.Serializable, java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.Serializable, java.lang.Object[]] */
    @Override // java.util.Map
    public final Set entrySet() {
        switch (this.k) {
            case 0:
                wo7 wo7Var = (wo7) this.m;
                if (wo7Var != null) {
                    return wo7Var;
                }
                wo7 wo7Var2 = new wo7(this, this.l, (byte) 0);
                this.m = wo7Var2;
                return wo7Var2;
            case 1:
                ft8 ft8Var = (ft8) this.m;
                if (ft8Var != null) {
                    return ft8Var;
                }
                ft8 ft8Var2 = new ft8(this, this.l, (byte) 0);
                this.m = ft8Var2;
                return ft8Var2;
            default:
                ot8 ot8Var = (ot8) this.m;
                if (ot8Var != null) {
                    return ot8Var;
                }
                ot8 ot8Var2 = new ot8(this, this.l, (byte) 0);
                this.m = ot8Var2;
                return ot8Var2;
        }
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        switch (this.k) {
            case 0:
                if (this == obj) {
                    return true;
                }
                if (obj instanceof Map) {
                    return entrySet().equals(((Map) obj).entrySet());
                }
                return false;
            case 1:
                if (this == obj) {
                    return true;
                }
                if (obj instanceof Map) {
                    return entrySet().equals(((Map) obj).entrySet());
                }
                return false;
            default:
                if (this == obj) {
                    return true;
                }
                if (obj instanceof Map) {
                    return entrySet().equals(((Map) obj).entrySet());
                }
                return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0025  */
    /* JADX WARN: Code duplicated, block: B:23:0x003e  */
    /* JADX WARN: Code duplicated, block: B:5:0x000c  */
    @Override // java.util.Map
    public final Object get(Object obj) {
        Object obj2;
        Object obj3;
        Object obj4;
        byte b = this.k;
        Object[] objArr = this.l;
        switch (b) {
            case 0:
                if (obj == null) {
                    obj2 = null;
                } else {
                    Object obj5 = objArr[0];
                    Objects.requireNonNull(obj5);
                    if (obj5.equals(obj)) {
                        obj2 = objArr[1];
                        Objects.requireNonNull(obj2);
                    } else {
                        obj2 = null;
                    }
                }
                if (obj2 == null) {
                    return null;
                }
                return obj2;
            case 1:
                if (obj == null) {
                    obj3 = null;
                } else {
                    Object obj6 = objArr[0];
                    obj6.getClass();
                    if (obj6.equals(obj)) {
                        obj3 = objArr[1];
                        obj3.getClass();
                    } else {
                        obj3 = null;
                    }
                }
                if (obj3 == null) {
                    return null;
                }
                return obj3;
            default:
                if (obj == null) {
                    obj4 = null;
                } else {
                    Object obj7 = objArr[0];
                    obj7.getClass();
                    if (obj7.equals(obj)) {
                        obj4 = objArr[1];
                        obj4.getClass();
                    } else {
                        obj4 = null;
                    }
                }
                if (obj4 == null) {
                    return null;
                }
                return obj4;
        }
    }

    @Override // java.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        switch (this.k) {
            case 0:
                Object obj3 = get(obj);
                return obj3 != null ? obj3 : obj2;
            case 1:
                Object obj4 = get(obj);
                return obj4 != null ? obj4 : obj2;
            default:
                Object obj5 = get(obj);
                return obj5 != null ? obj5 : obj2;
        }
    }

    /* JADX WARN: Type inference failed for: r2v11, types: [java.io.Serializable, java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r2v17, types: [java.io.Serializable, java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.io.Serializable, java.lang.Object[]] */
    @Override // java.util.Map
    public final int hashCode() {
        switch (this.k) {
            case 0:
                wo7 wo7Var = (wo7) this.m;
                if (wo7Var == null) {
                    wo7Var = new wo7(this, this.l, (byte) 0);
                    this.m = wo7Var;
                }
                Iterator it = wo7Var.iterator();
                int iHashCode = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    iHashCode += next != null ? next.hashCode() : 0;
                }
                return iHashCode;
            case 1:
                ft8 ft8Var = (ft8) this.m;
                if (ft8Var == null) {
                    ft8Var = new ft8(this, this.l, (byte) 0);
                    this.m = ft8Var;
                }
                Iterator it2 = ft8Var.iterator();
                int iHashCode2 = 0;
                while (it2.hasNext()) {
                    Object next2 = it2.next();
                    iHashCode2 += next2 != null ? next2.hashCode() : 0;
                }
                return iHashCode2;
            default:
                ot8 ot8Var = (ot8) this.m;
                if (ot8Var == null) {
                    ot8Var = new ot8(this, this.l, (byte) 0);
                    this.m = ot8Var;
                }
                Iterator it3 = ot8Var.iterator();
                int iHashCode3 = 0;
                while (it3.hasNext()) {
                    Object next3 = it3.next();
                    iHashCode3 += next3 != null ? next3.hashCode() : 0;
                }
                return iHashCode3;
        }
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        switch (this.k) {
        }
        return false;
    }

    @Override // java.util.Map
    public final Set keySet() {
        switch (this.k) {
            case 0:
                wo7 wo7Var = (wo7) this.n;
                if (wo7Var != null) {
                    return wo7Var;
                }
                wo7 wo7Var2 = new wo7(this, new bp7(0, this.l), (byte) 1);
                this.n = wo7Var2;
                return wo7Var2;
            case 1:
                ft8 ft8Var = (ft8) this.n;
                if (ft8Var != null) {
                    return ft8Var;
                }
                ft8 ft8Var2 = new ft8(this, new rt8(0, this.l), (byte) 1);
                this.n = ft8Var2;
                return ft8Var2;
            default:
                ot8 ot8Var = (ot8) this.n;
                if (ot8Var != null) {
                    return ot8Var;
                }
                ot8 ot8Var2 = new ot8(this, new st8(0, this.l), (byte) 1);
                this.n = ot8Var2;
                return ot8Var2;
        }
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        switch (this.k) {
            case 0:
                throw new UnsupportedOperationException();
            case 1:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        switch (this.k) {
            case 0:
                throw new UnsupportedOperationException();
            case 1:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        switch (this.k) {
            case 0:
                throw new UnsupportedOperationException();
            case 1:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Map
    public final int size() {
        switch (this.k) {
        }
        return 1;
    }

    public final String toString() {
        boolean z = true;
        switch (this.k) {
            case 0:
                StringBuilder sb = new StringBuilder((int) Math.min(8L, 1073741824L));
                sb.append('{');
                for (Map.Entry entry : (wo7) entrySet()) {
                    if (!z) {
                        sb.append(", ");
                    }
                    sb.append(entry.getKey());
                    sb.append('=');
                    sb.append(entry.getValue());
                    z = false;
                }
                sb.append('}');
                return sb.toString();
            case 1:
                StringBuilder sb2 = new StringBuilder((int) Math.min(8L, 1073741824L));
                sb2.append('{');
                for (Map.Entry entry2 : (ft8) entrySet()) {
                    if (!z) {
                        sb2.append(", ");
                    }
                    sb2.append(entry2.getKey());
                    sb2.append('=');
                    sb2.append(entry2.getValue());
                    z = false;
                }
                sb2.append('}');
                return sb2.toString();
            default:
                StringBuilder sb3 = new StringBuilder((int) Math.min(8L, 1073741824L));
                sb3.append('{');
                for (Map.Entry entry3 : (ot8) entrySet()) {
                    if (!z) {
                        sb3.append(", ");
                    }
                    sb3.append(entry3.getKey());
                    sb3.append('=');
                    sb3.append(entry3.getValue());
                    z = false;
                }
                sb3.append('}');
                return sb3.toString();
        }
    }

    @Override // java.util.Map
    public final Collection values() {
        switch (this.k) {
            case 0:
                bp7 bp7Var = (bp7) this.o;
                if (bp7Var != null) {
                    return bp7Var;
                }
                bp7 bp7Var2 = new bp7(1, this.l);
                this.o = bp7Var2;
                return bp7Var2;
            case 1:
                rt8 rt8Var = (rt8) this.o;
                if (rt8Var != null) {
                    return rt8Var;
                }
                rt8 rt8Var2 = new rt8(1, this.l);
                this.o = rt8Var2;
                return rt8Var2;
            default:
                st8 st8Var = (st8) this.o;
                if (st8Var != null) {
                    return st8Var;
                }
                st8 st8Var2 = new st8(1, this.l);
                this.o = st8Var2;
                return st8Var2;
        }
    }
}
