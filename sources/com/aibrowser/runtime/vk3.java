package com.aibrowser.runtime;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class vk3 implements Map, Serializable, dz2 {
    public static final vk3 x;
    public Object[] k;
    public Object[] l;
    public int[] m;
    public int[] n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public dm4 t;
    public xk3 u;
    public wk3 v;
    public boolean w;

    static {
        vk3 vk3Var = new vk3(0);
        vk3Var.w = true;
        x = vk3Var;
    }

    public vk3(int i) {
        if (i < 0) {
            lw.n("capacity must be non-negative.");
            throw null;
        }
        Object[] objArr = new Object[i];
        int[] iArr = new int[i];
        int iHighestOneBit = Integer.highestOneBit((i < 1 ? 1 : i) * 3);
        this.k = objArr;
        this.l = null;
        this.m = iArr;
        this.n = new int[iHighestOneBit];
        this.o = 2;
        this.p = 0;
        this.q = Integer.numberOfLeadingZeros(iHighestOneBit) + 1;
    }

    public final int a(Object obj) {
        c();
        while (true) {
            int i = i(obj);
            int i2 = this.o * 2;
            int length = this.n.length / 2;
            if (i2 > length) {
                i2 = length;
            }
            int i3 = 0;
            while (true) {
                int[] iArr = this.n;
                int i4 = iArr[i];
                if (i4 == 0) {
                    int i5 = this.p;
                    Object[] objArr = this.k;
                    if (i5 >= objArr.length) {
                        f(1);
                        break;
                    }
                    int i6 = i5 + 1;
                    this.p = i6;
                    objArr[i5] = obj;
                    this.m[i5] = i;
                    iArr[i] = i6;
                    this.s++;
                    this.r++;
                    if (i3 > this.o) {
                        this.o = i3;
                    }
                    return i5;
                }
                if (qp2.o(this.k[i4 - 1], obj)) {
                    return -i4;
                }
                i3++;
                if (i3 > i2) {
                    j(this.n.length * 2);
                    break;
                }
                i = i == 0 ? this.n.length - 1 : i - 1;
            }
        }
    }

    public final vk3 b() {
        c();
        this.w = true;
        if (this.s > 0) {
            return this;
        }
        vk3 vk3Var = x;
        vk3Var.getClass();
        return vk3Var;
    }

    public final void c() {
        if (this.w) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Map
    public final void clear() {
        c();
        int i = this.p - 1;
        if (i >= 0) {
            int i2 = 0;
            while (true) {
                int[] iArr = this.m;
                int i3 = iArr[i2];
                if (i3 >= 0) {
                    this.n[i3] = 0;
                    iArr[i2] = -1;
                }
                if (i2 == i) {
                    break;
                } else {
                    i2++;
                }
            }
        }
        up8.a(this.k, 0, this.p);
        Object[] objArr = this.l;
        if (objArr != null) {
            up8.a(objArr, 0, this.p);
        }
        this.s = 0;
        this.p = 0;
        this.r++;
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return g(obj) >= 0;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return h(obj) >= 0;
    }

    public final void d(boolean z) {
        int i;
        Object[] objArr = this.l;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            i = this.p;
            if (i2 >= i) {
                break;
            }
            int[] iArr = this.m;
            int i4 = iArr[i2];
            if (i4 >= 0) {
                Object[] objArr2 = this.k;
                objArr2[i3] = objArr2[i2];
                if (objArr != null) {
                    objArr[i3] = objArr[i2];
                }
                if (z) {
                    iArr[i3] = i4;
                    this.n[i4] = i3 + 1;
                }
                i3++;
            }
            i2++;
        }
        up8.a(this.k, i3, i);
        if (objArr != null) {
            up8.a(objArr, i3, this.p);
        }
        this.p = i3;
    }

    public final boolean e(Collection collection) {
        boolean zO;
        collection.getClass();
        for (Object obj : collection) {
            if (obj != null) {
                try {
                    Map.Entry entry = (Map.Entry) obj;
                    int iG = g(entry.getKey());
                    if (iG < 0) {
                        zO = false;
                    } else {
                        Object[] objArr = this.l;
                        objArr.getClass();
                        zO = qp2.o(objArr[iG], entry.getValue());
                    }
                    if (!zO) {
                    }
                } catch (ClassCastException unused) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.Map
    public final Set entrySet() {
        wk3 wk3Var = this.v;
        if (wk3Var != null) {
            return wk3Var;
        }
        wk3 wk3Var2 = new wk3(this);
        this.v = wk3Var2;
        return wk3Var2;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        return this.s == map.size() && e(map.entrySet());
    }

    public final void f(int i) {
        Object[] objArr = this.k;
        int length = objArr.length;
        int i2 = this.p;
        int i3 = length - i2;
        int i4 = i2 - this.s;
        if (i3 < i && i3 + i4 >= i && i4 >= objArr.length / 4) {
            d(true);
            return;
        }
        int i5 = i2 + i;
        if (i5 < 0) {
            throw new OutOfMemoryError();
        }
        if (i5 > objArr.length) {
            int length2 = objArr.length;
            int i6 = length2 + (length2 >> 1);
            if (i6 - i5 < 0) {
                i6 = i5;
            }
            if (i6 - 2147483639 > 0) {
                i6 = i5 > 2147483639 ? Integer.MAX_VALUE : 2147483639;
            }
            this.k = Arrays.copyOf(objArr, i6);
            Object[] objArr2 = this.l;
            this.l = objArr2 != null ? Arrays.copyOf(objArr2, i6) : null;
            this.m = Arrays.copyOf(this.m, i6);
            int iHighestOneBit = Integer.highestOneBit((i6 >= 1 ? i6 : 1) * 3);
            if (iHighestOneBit > this.n.length) {
                j(iHighestOneBit);
            }
        }
    }

    public final int g(Object obj) {
        int i = i(obj);
        int i2 = this.o;
        while (true) {
            int i3 = this.n[i];
            if (i3 == 0) {
                return -1;
            }
            int i4 = i3 - 1;
            if (qp2.o(this.k[i4], obj)) {
                return i4;
            }
            i2--;
            if (i2 < 0) {
                return -1;
            }
            i = i == 0 ? this.n.length - 1 : i - 1;
        }
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        int iG = g(obj);
        if (iG < 0) {
            return null;
        }
        Object[] objArr = this.l;
        objArr.getClass();
        return objArr[iG];
    }

    public final int h(Object obj) {
        int i = this.p;
        while (true) {
            i--;
            if (i < 0) {
                return -1;
            }
            if (this.m[i] >= 0) {
                Object[] objArr = this.l;
                objArr.getClass();
                if (qp2.o(objArr[i], obj)) {
                    return i;
                }
            }
        }
    }

    @Override // java.util.Map
    public final int hashCode() {
        rk3 rk3Var = new rk3(this);
        int i = 0;
        while (rk3Var.hasNext()) {
            int i2 = rk3Var.k;
            vk3 vk3Var = (vk3) rk3Var.n;
            if (i2 >= vk3Var.p) {
                zu3.r();
                return 0;
            }
            rk3Var.k = i2 + 1;
            rk3Var.l = i2;
            Object obj = vk3Var.k[i2];
            int iHashCode = obj != null ? obj.hashCode() : 0;
            Object[] objArr = vk3Var.l;
            objArr.getClass();
            Object obj2 = objArr[rk3Var.l];
            int iHashCode2 = obj2 != null ? obj2.hashCode() : 0;
            rk3Var.c();
            i += iHashCode ^ iHashCode2;
        }
        return i;
    }

    public final int i(Object obj) {
        return ((obj != null ? obj.hashCode() : 0) * (-1640531527)) >>> this.q;
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.s == 0;
    }

    public final void j(int i) {
        int[] iArr;
        this.r++;
        int i2 = 0;
        if (this.p > this.s) {
            d(false);
        }
        this.n = new int[i];
        this.q = Integer.numberOfLeadingZeros(i) + 1;
        while (i2 < this.p) {
            int i3 = i2 + 1;
            int i4 = i(this.k[i2]);
            int i5 = this.o;
            while (true) {
                iArr = this.n;
                if (iArr[i4] == 0) {
                    break;
                }
                i5--;
                if (i5 < 0) {
                    lw.r("This cannot happen with fixed magic multiplier and grow-only hash array. Have object hashCodes changed?");
                    return;
                }
                i4 = i4 == 0 ? iArr.length - 1 : i4 - 1;
            }
            iArr[i4] = i3;
            this.m[i2] = i4;
            i2 = i3;
        }
    }

    public final void k(int i) {
        int i2;
        int i3;
        int i4;
        int[] iArr;
        Object[] objArr = this.k;
        objArr.getClass();
        objArr[i] = null;
        Object[] objArr2 = this.l;
        if (objArr2 != null) {
            objArr2[i] = null;
        }
        int length = this.m[i];
        loop0: while (true) {
            int i5 = length;
            int i6 = 0;
            do {
                length = length == 0 ? this.n.length - 1 : length - 1;
                int[] iArr2 = this.n;
                i2 = iArr2[length];
                i6++;
                if (i6 > this.o) {
                    iArr2[i5] = 0;
                    break loop0;
                } else if (i2 == 0) {
                    iArr2[i5] = 0;
                    break loop0;
                } else {
                    i3 = i2 - 1;
                    i4 = i(this.k[i3]) - length;
                    iArr = this.n;
                }
            } while ((i4 & (iArr.length - 1)) < i6);
            iArr[i5] = i2;
            this.m[i3] = i5;
        }
        this.m[i] = -1;
        this.s--;
        this.r++;
    }

    @Override // java.util.Map
    public final Set keySet() {
        dm4 dm4Var = this.t;
        if (dm4Var != null) {
            return dm4Var;
        }
        dm4 dm4Var2 = new dm4(this, (byte) 2);
        this.t = dm4Var2;
        return dm4Var2;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        c();
        int iA = a(obj);
        Object[] objArr = this.l;
        if (objArr == null) {
            int length = this.k.length;
            if (length < 0) {
                lw.n("capacity must be non-negative.");
                return null;
            }
            objArr = new Object[length];
            this.l = objArr;
        }
        if (iA >= 0) {
            objArr[iA] = obj2;
            return null;
        }
        int i = (-iA) - 1;
        Object obj3 = objArr[i];
        objArr[i] = obj2;
        return obj3;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        map.getClass();
        c();
        Set<Map.Entry> setEntrySet = map.entrySet();
        if (setEntrySet.isEmpty()) {
            return;
        }
        f(setEntrySet.size());
        for (Map.Entry entry : setEntrySet) {
            int iA = a(entry.getKey());
            Object[] objArr = this.l;
            if (objArr == null) {
                int length = this.k.length;
                if (length < 0) {
                    lw.n("capacity must be non-negative.");
                    return;
                } else {
                    objArr = new Object[length];
                    this.l = objArr;
                }
            }
            if (iA >= 0) {
                objArr[iA] = entry.getValue();
            } else {
                int i = (-iA) - 1;
                if (!qp2.o(entry.getValue(), objArr[i])) {
                    objArr[i] = entry.getValue();
                }
            }
        }
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        c();
        int iG = g(obj);
        if (iG < 0) {
            return null;
        }
        Object[] objArr = this.l;
        objArr.getClass();
        Object obj2 = objArr[iG];
        k(iG);
        return obj2;
    }

    @Override // java.util.Map
    public final int size() {
        return this.s;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder((this.s * 3) + 2);
        sb.append("{");
        rk3 rk3Var = new rk3(this);
        int i = 0;
        while (rk3Var.hasNext()) {
            if (i > 0) {
                sb.append(", ");
            }
            int i2 = rk3Var.k;
            vk3 vk3Var = (vk3) rk3Var.n;
            if (i2 >= vk3Var.p) {
                zu3.r();
                return null;
            }
            rk3Var.k = i2 + 1;
            rk3Var.l = i2;
            Object obj = vk3Var.k[i2];
            if (obj == vk3Var) {
                sb.append("(this Map)");
            } else {
                sb.append(obj);
            }
            sb.append('=');
            Object[] objArr = vk3Var.l;
            objArr.getClass();
            Object obj2 = objArr[rk3Var.l];
            if (obj2 == vk3Var) {
                sb.append("(this Map)");
            } else {
                sb.append(obj2);
            }
            rk3Var.c();
            i++;
        }
        sb.append("}");
        return sb.toString();
    }

    @Override // java.util.Map
    public final Collection values() {
        xk3 xk3Var = this.u;
        if (xk3Var != null) {
            return xk3Var;
        }
        xk3 xk3Var2 = new xk3(this, (byte) 0);
        this.u = xk3Var2;
        return xk3Var2;
    }

    public vk3() {
        this(8);
    }
}
