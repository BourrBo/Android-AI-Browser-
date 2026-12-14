package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class gu5 implements Map {
    public Object[] k;

    public final int a(Object obj) {
        if (!isEmpty() && obj != null) {
            int i = 0;
            while (true) {
                Object[] objArr = this.k;
                if (i >= objArr.length) {
                    break;
                }
                if (obj.equals(objArr[i])) {
                    return i;
                }
                i += 2;
            }
        }
        return -1;
    }

    @Override // java.util.Map
    public final void clear() {
        this.k = null;
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return a(obj) >= 0;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        int i = -1;
        if (!isEmpty() && obj != null) {
            int i2 = 1;
            while (true) {
                Object[] objArr = this.k;
                if (i2 >= objArr.length) {
                    break;
                }
                if (obj.equals(objArr[i2])) {
                    i = i2;
                    break;
                }
                i2 += 2;
            }
        }
        return i >= 0;
    }

    @Override // java.util.Map
    public final Set entrySet() {
        if (isEmpty()) {
            return Collections.EMPTY_SET;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (int i = 0; i < this.k.length; i += 2) {
            linkedHashSet.add(new fu5(this, i));
        }
        return Collections.unmodifiableSet(linkedHashSet);
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        int iA = a(obj);
        if (iA < 0) {
            return null;
        }
        return this.k[iA + 1];
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        Object[] objArr = this.k;
        return objArr == null || objArr.length == 0;
    }

    @Override // java.util.Map
    public final Set keySet() {
        if (isEmpty()) {
            return Collections.EMPTY_SET;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int i = 0;
        while (true) {
            Object[] objArr = this.k;
            if (i >= objArr.length) {
                return Collections.unmodifiableSet(linkedHashSet);
            }
            linkedHashSet.add(objArr[i]);
            i += 2;
        }
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        if (obj == null || obj2 == null) {
            zu3.f("Key or value must not be null.");
            return null;
        }
        if (this.k == null) {
            this.k = new Object[]{obj, obj2};
            return null;
        }
        int iA = a(obj);
        Object[] objArr = this.k;
        if (iA >= 0) {
            int i = iA + 1;
            Object obj3 = objArr[i];
            objArr[i] = obj2;
            return obj3;
        }
        int length = objArr.length;
        Object[] objArr2 = new Object[length + 2];
        System.arraycopy(objArr, 0, objArr2, 0, length);
        objArr2[length] = obj;
        objArr2[length + 1] = obj2;
        this.k = objArr2;
        return null;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        Object[] objArr = this.k;
        int i = 0;
        if (objArr == null || objArr.length == 0) {
            this.k = new Object[map.size() << 1];
            for (Map.Entry entry : map.entrySet()) {
                if (entry.getKey() == null || entry.getValue() == null) {
                    zu3.f("Key or value must not be null.");
                    return;
                }
                int i2 = i + 1;
                this.k[i] = entry.getKey();
                i += 2;
                this.k[i2] = entry.getValue();
            }
            return;
        }
        int length = objArr.length;
        int size = (map.size() << 1) + length;
        Object[] objArr2 = new Object[size];
        System.arraycopy(this.k, 0, objArr2, 0, length);
        for (Map.Entry entry2 : map.entrySet()) {
            if (entry2.getKey() == null || entry2.getValue() == null) {
                zu3.f("Key or value must not be null.");
                return;
            }
            int iA = a(entry2.getKey());
            if (iA >= 0) {
                objArr2[iA + 1] = entry2.getValue();
            } else {
                int i3 = length + 1;
                objArr2[length] = entry2.getKey();
                length += 2;
                objArr2[i3] = entry2.getValue();
            }
        }
        if (length < size) {
            Object[] objArr3 = new Object[length];
            System.arraycopy(objArr2, 0, objArr3, 0, length);
            objArr2 = objArr3;
        }
        this.k = objArr2;
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        int iA = a(obj);
        if (iA < 0) {
            return null;
        }
        Object[] objArr = this.k;
        Object obj2 = objArr[iA + 1];
        int length = objArr.length;
        if (length == 2) {
            this.k = null;
            return obj2;
        }
        Object[] objArr2 = new Object[length - 2];
        System.arraycopy(objArr, 0, objArr2, 0, iA);
        System.arraycopy(this.k, iA + 2, objArr2, iA, (length - iA) - 2);
        this.k = objArr2;
        return obj2;
    }

    @Override // java.util.Map
    public final int size() {
        Object[] objArr = this.k;
        if (objArr == null) {
            return 0;
        }
        return objArr.length >> 1;
    }

    @Override // java.util.Map
    public final Collection values() {
        if (isEmpty()) {
            return Collections.EMPTY_SET;
        }
        int i = 1;
        ArrayList arrayList = new ArrayList(this.k.length >> 1);
        while (true) {
            Object[] objArr = this.k;
            if (i >= objArr.length) {
                return Collections.unmodifiableList(arrayList);
            }
            arrayList.add(objArr[i]);
            i += 2;
        }
    }
}
