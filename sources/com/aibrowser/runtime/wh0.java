package com.aibrowser.runtime;

import java.io.IOException;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class wh0 implements Map {
    public final vh0 k;
    public final HashMap l;

    public wh0(HashMap map, vh0 vh0Var) {
        this.l = map;
        this.k = vh0Var;
    }

    public static wh0 a(vh0 vh0Var) throws IOException {
        Object objValueOf;
        HashMap map = new HashMap();
        for (ci0 ci0Var : vh0Var.k.keySet()) {
            th0 th0VarL0 = vh0Var.l0(ci0Var);
            if (th0VarL0 instanceof li0) {
                objValueOf = ((li0) th0VarL0).f0();
            } else if (th0VarL0 instanceof bi0) {
                objValueOf = Integer.valueOf((int) ((bi0) th0VarL0).k);
            } else if (th0VarL0 instanceof ci0) {
                objValueOf = ((ci0) th0VarL0).k;
            } else if (th0VarL0 instanceof yh0) {
                objValueOf = Float.valueOf(((yh0) th0VarL0).k.floatValue());
            } else {
                if (!(th0VarL0 instanceof uh0)) {
                    zu3.w("Error:unknown type of object to convert:", th0VarL0);
                    return null;
                }
                objValueOf = ((uh0) th0VarL0).k ? Boolean.TRUE : Boolean.FALSE;
            }
            map.put(ci0Var.k, objValueOf);
        }
        return new wh0(map, vh0Var);
    }

    @Override // java.util.Map
    public final void clear() {
        this.k.k.clear();
        this.l.clear();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return this.l.containsKey(obj);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return this.l.containsValue(obj);
    }

    @Override // java.util.Map
    public final Set entrySet() {
        return Collections.unmodifiableSet(this.l.entrySet());
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (obj instanceof wh0) {
            return ((wh0) obj).k.equals(this.k);
        }
        return false;
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        return this.l.get(obj);
    }

    @Override // java.util.Map
    public final int hashCode() {
        return this.k.hashCode();
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    public final Set keySet() {
        return this.l.keySet();
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        this.k.z0(ci0.f0((String) obj), ((hi0) obj2).G());
        return this.l.put(obj, obj2);
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        throw new UnsupportedOperationException("Not yet implemented");
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        this.k.w0(ci0.f0((String) obj));
        return this.l.remove(obj);
    }

    @Override // java.util.Map
    public final int size() {
        return this.k.k.size();
    }

    public final String toString() {
        return this.l.toString();
    }

    @Override // java.util.Map
    public final Collection values() {
        return this.l.values();
    }
}
