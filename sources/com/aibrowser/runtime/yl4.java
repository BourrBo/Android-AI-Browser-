package com.aibrowser.runtime;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class yl4 extends AbstractMap implements Map, dz2 {
    public lr0 k = new lr0(15);
    public jh6 l;
    public Object m;
    public int n;
    public int o;
    public zl4 p;

    public yl4(zl4 zl4Var) {
        this.l = zl4Var.k;
        this.o = zl4Var.l;
        this.p = zl4Var;
    }

    public final zl4 a() {
        jh6 jh6Var = this.l;
        zl4 zl4Var = this.p;
        if (jh6Var != zl4Var.k) {
            this.k = new lr0((byte) 15);
            zl4Var = new zl4(this.l, this.o);
        }
        this.p = zl4Var;
        return zl4Var;
    }

    public final boolean b(Object obj) {
        return this.l.d(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    public final Object c(Object obj) {
        return this.l.g(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        this.l = jh6.e;
        e(0);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof ox4) {
            return b((ox4) obj);
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof pp6) {
            return super.containsValue((pp6) obj);
        }
        return false;
    }

    public final Object d(Object obj) {
        this.m = null;
        jh6 jh6VarN = this.l.n(obj != null ? obj.hashCode() : 0, obj, 0, this);
        if (jh6VarN == null) {
            jh6VarN = jh6.e;
        }
        this.l = jh6VarN;
        return this.m;
    }

    public final void e(int i) {
        this.o = i;
        this.n++;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        return new dm4(this, (byte) 0);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object get(Object obj) {
        if (obj instanceof ox4) {
            return (pp6) c((ox4) obj);
        }
        return null;
    }

    @Override // java.util.Map
    public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        return !(obj instanceof ox4) ? obj2 : (pp6) super.getOrDefault((ox4) obj, (pp6) obj2);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        return new dm4(this, (byte) 1);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        this.m = null;
        this.l = this.l.l(obj != null ? obj.hashCode() : 0, obj, obj2, 0, this);
        return this.m;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void putAll(Map map) {
        am4 am4VarA = null;
        am4 am4Var = map instanceof am4 ? (am4) map : null;
        if (am4Var == null) {
            yl4 yl4Var = map instanceof yl4 ? (yl4) map : null;
            if (yl4Var != null) {
                am4VarA = yl4Var.a();
            }
        } else {
            am4VarA = am4Var;
        }
        if (am4VarA == null) {
            super.putAll(map);
            return;
        }
        vc1 vc1Var = new vc1();
        vc1Var.a = 0;
        int i = this.o;
        jh6 jh6Var = this.l;
        jh6 jh6Var2 = am4VarA.k;
        jh6Var2.getClass();
        this.l = jh6Var.m(jh6Var2, 0, vc1Var, this);
        int i2 = (am4VarA.l + i) - vc1Var.a;
        if (i != i2) {
            e(i2);
        }
    }

    @Override // java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        int i = this.o;
        jh6 jh6VarO = this.l.o(obj != null ? obj.hashCode() : 0, obj, obj2, 0, this);
        if (jh6VarO == null) {
            jh6VarO = jh6.e;
        }
        this.l = jh6VarO;
        return i != this.o;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.o;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        return new xk3(this, (byte) 1);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object remove(Object obj) {
        if (obj instanceof ox4) {
            return (pp6) d((ox4) obj);
        }
        return null;
    }
}
