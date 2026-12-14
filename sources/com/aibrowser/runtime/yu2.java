package com.aibrowser.runtime;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
@tn5(with = bv2.class)
public final class yu2 extends eu2 implements Map<String, eu2>, az2 {
    public static final xu2 Companion = new xu2();
    public final Map k;

    public yu2(Map map) {
        map.getClass();
        this.k = map;
    }

    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ eu2 compute(String str, BiFunction<? super String, ? super eu2, ? extends eu2> biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ eu2 computeIfAbsent(String str, Function<? super String, ? extends eu2> function) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ eu2 computeIfPresent(String str, BiFunction<? super String, ? super eu2, ? extends eu2> biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        if (!(obj instanceof String)) {
            return false;
        }
        return this.k.containsKey((String) obj);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        if (!(obj instanceof eu2)) {
            return false;
        }
        return this.k.containsValue((eu2) obj);
    }

    @Override // java.util.Map
    public final Set<Map.Entry<String, eu2>> entrySet() {
        return this.k.entrySet();
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        return qp2.o(this.k, obj);
    }

    @Override // java.util.Map
    public final eu2 get(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return (eu2) this.k.get((String) obj);
    }

    @Override // java.util.Map
    public final int hashCode() {
        return this.k.hashCode();
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.k.isEmpty();
    }

    @Override // java.util.Map
    public final Set<String> keySet() {
        return this.k.keySet();
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ eu2 merge(String str, eu2 eu2Var, BiFunction<? super eu2, ? super eu2, ? extends eu2> biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ eu2 put(String str, eu2 eu2Var) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final void putAll(Map<? extends String, ? extends eu2> map) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ eu2 putIfAbsent(String str, eu2 eu2Var) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final eu2 remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ eu2 replace(String str, eu2 eu2Var) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final void replaceAll(BiFunction<? super String, ? super eu2, ? extends eu2> biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final int size() {
        return this.k.size();
    }

    public final String toString() {
        return is0.L0(this.k.entrySet(), ",", "{", "}", new hn2((byte) 4), 24);
    }

    @Override // java.util.Map
    public final Collection<eu2> values() {
        return this.k.values();
    }

    @Override // java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ boolean replace(String str, eu2 eu2Var, eu2 eu2Var2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
