package com.aibrowser.runtime;

import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class yt3 {
    public final LinkedHashMap a;
    public final d45 b;

    public yt3(LinkedHashMap linkedHashMap, boolean z) {
        this.a = linkedHashMap;
        this.b = new d45(z);
    }

    public final Map a() {
        gh4 gh4Var;
        Set<Map.Entry> setEntrySet = this.a.entrySet();
        int iT = il3.T(js0.p0(setEntrySet, 10));
        if (iT < 16) {
            iT = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iT);
        for (Map.Entry entry : setEntrySet) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                byte[] bArr = (byte[]) value;
                gh4Var = new gh4(entry.getKey(), Arrays.copyOf(bArr, bArr.length));
            } else {
                gh4Var = new gh4(entry.getKey(), entry.getValue());
            }
            linkedHashMap.put(gh4Var.k, gh4Var.l);
        }
        Map mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        mapUnmodifiableMap.getClass();
        return mapUnmodifiableMap;
    }

    public final void b() {
        if (((AtomicBoolean) this.b.l).get()) {
            lw.r("Do mutate preferences once returned to DataStore.");
        }
    }

    public final Object c(gs4 gs4Var) {
        gs4Var.getClass();
        Object obj = this.a.get(gs4Var);
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        return Arrays.copyOf(bArr, bArr.length);
    }

    public final void d(gs4 gs4Var) {
        gs4Var.getClass();
        b();
        this.a.remove(gs4Var);
    }

    public final void e(gs4 gs4Var, Object obj) {
        gs4Var.getClass();
        f(gs4Var, obj);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x005d  */
    public final boolean equals(Object obj) {
        boolean zO;
        if (obj instanceof yt3) {
            LinkedHashMap linkedHashMap = ((yt3) obj).a;
            LinkedHashMap linkedHashMap2 = this.a;
            if (linkedHashMap != linkedHashMap2) {
                if (linkedHashMap.size() == linkedHashMap2.size()) {
                    if (!linkedHashMap.isEmpty()) {
                        for (Map.Entry entry : linkedHashMap.entrySet()) {
                            Object obj2 = linkedHashMap2.get(entry.getKey());
                            if (obj2 != null) {
                                Object value = entry.getValue();
                                if (!(value instanceof byte[])) {
                                    zO = qp2.o(value, obj2);
                                } else if ((obj2 instanceof byte[]) && Arrays.equals((byte[]) value, (byte[]) obj2)) {
                                    zO = true;
                                } else {
                                    zO = false;
                                }
                            } else {
                                zO = false;
                            }
                            if (!zO) {
                            }
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final void f(gs4 gs4Var, Object obj) {
        gs4Var.getClass();
        b();
        if (obj == null) {
            d(gs4Var);
            return;
        }
        boolean z = obj instanceof Set;
        LinkedHashMap linkedHashMap = this.a;
        if (z) {
            Set setUnmodifiableSet = Collections.unmodifiableSet(is0.n1((Set) obj));
            setUnmodifiableSet.getClass();
            linkedHashMap.put(gs4Var, setUnmodifiableSet);
        } else if (!(obj instanceof byte[])) {
            linkedHashMap.put(gs4Var, obj);
        } else {
            byte[] bArr = (byte[]) obj;
            linkedHashMap.put(gs4Var, Arrays.copyOf(bArr, bArr.length));
        }
    }

    public final int hashCode() {
        Iterator it = this.a.entrySet().iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            Object value = ((Map.Entry) it.next()).getValue();
            iHashCode += value instanceof byte[] ? Arrays.hashCode((byte[]) value) : value.hashCode();
        }
        return iHashCode;
    }

    public final String toString() {
        return is0.L0(this.a.entrySet(), ",\n", "{\n", "\n}", new hn2((byte) 29), 24);
    }

    public /* synthetic */ yt3(boolean z) {
        this(new LinkedHashMap(), z);
    }
}
