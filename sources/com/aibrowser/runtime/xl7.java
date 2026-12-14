package com.aibrowser.runtime;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class xl7 extends AbstractMap implements Serializable {
    public static final Object t = new Object();
    public transient Object k;
    public transient int[] l;
    public transient Object[] m;
    public transient Object[] n;
    public transient int o = Math.min(Math.max(12, 1), 1073741823);
    public transient int p;
    public transient dl7 q;
    public transient dl7 r;
    public transient pl7 s;

    public final int[] a() {
        int[] iArr = this.l;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    public final Object[] b() {
        Object[] objArr = this.m;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    public final Object[] c() {
        Object[] objArr = this.n;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        if (f()) {
            return;
        }
        this.o += 32;
        Map mapD = d();
        if (mapD != null) {
            this.o = Math.min(Math.max(size(), 3), 1073741823);
            mapD.clear();
            this.k = null;
            this.p = 0;
            return;
        }
        Arrays.fill(b(), 0, this.p, (Object) null);
        Arrays.fill(c(), 0, this.p, (Object) null);
        Object obj = this.k;
        Objects.requireNonNull(obj);
        if (obj instanceof byte[]) {
            Arrays.fill((byte[]) obj, (byte) 0);
        } else if (obj instanceof short[]) {
            Arrays.fill((short[]) obj, (short) 0);
        } else {
            Arrays.fill((int[]) obj, 0);
        }
        Arrays.fill(a(), 0, this.p, 0);
        this.p = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Map mapD = d();
        if (mapD != null) {
            return mapD.containsKey(obj);
        }
        return h(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(Object obj) {
        Map mapD = d();
        if (mapD != null) {
            return mapD.containsValue(obj);
        }
        for (int i = 0; i < this.p; i++) {
            if (yd8.c(obj, c()[i])) {
                return true;
            }
        }
        return false;
    }

    public final Map d() {
        Object obj = this.k;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    public final void e(int i, int i2) {
        Object obj = this.k;
        Objects.requireNonNull(obj);
        int[] iArrA = a();
        Object[] objArrB = b();
        Object[] objArrC = c();
        int size = size();
        int i3 = size - 1;
        if (i >= i3) {
            objArrB[i] = null;
            objArrC[i] = null;
            iArrA[i] = 0;
            return;
        }
        int i4 = i + 1;
        Object obj2 = objArrB[i3];
        objArrB[i] = obj2;
        objArrC[i] = objArrC[i3];
        objArrB[i3] = null;
        objArrC[i3] = null;
        iArrA[i] = iArrA[i3];
        iArrA[i3] = 0;
        int iC = kd8.c(obj2) & i2;
        int iD = jd8.d(iC, obj);
        if (iD == size) {
            jd8.f(iC, i4, obj);
            return;
        }
        while (true) {
            int i5 = iD - 1;
            int i6 = iArrA[i5];
            int i7 = i6 & i2;
            if (i7 == size) {
                iArrA[i5] = ((~i2) & i6) | (i4 & i2);
                return;
            }
            iD = i7;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        dl7 dl7Var = this.r;
        if (dl7Var != null) {
            return dl7Var;
        }
        dl7 dl7Var2 = new dl7(this, (byte) 0);
        this.r = dl7Var2;
        return dl7Var2;
    }

    public final boolean f() {
        return this.k == null;
    }

    public final int g() {
        return (1 << (this.o & 31)) - 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Map mapD = d();
        if (mapD != null) {
            return mapD.get(obj);
        }
        int iH = h(obj);
        if (iH == -1) {
            return null;
        }
        return c()[iH];
    }

    public final int h(Object obj) {
        if (f()) {
            return -1;
        }
        int iC = kd8.c(obj);
        int iG = g();
        Object obj2 = this.k;
        Objects.requireNonNull(obj2);
        int iD = jd8.d(iC & iG, obj2);
        if (iD != 0) {
            int i = ~iG;
            int i2 = iC & i;
            do {
                int i3 = iD - 1;
                int i4 = a()[i3];
                if ((i4 & i) == i2 && yd8.c(obj, b()[i3])) {
                    return i3;
                }
                iD = i4 & iG;
            } while (iD != 0);
        }
        return -1;
    }

    public final int i(int i, int i2, int i3, int i4) {
        int i5 = i2 - 1;
        Object objE = jd8.e(i2);
        if (i4 != 0) {
            jd8.f(i3 & i5, i4 + 1, objE);
        }
        Object obj = this.k;
        Objects.requireNonNull(obj);
        int[] iArrA = a();
        for (int i6 = 0; i6 <= i; i6++) {
            int iD = jd8.d(i6, obj);
            while (iD != 0) {
                int i7 = iD - 1;
                int i8 = iArrA[i7];
                int i9 = ((~i) & i8) | i6;
                int i10 = i9 & i5;
                int iD2 = jd8.d(i10, objE);
                jd8.f(i10, iD, objE);
                iArrA[i7] = ((~i5) & i9) | (iD2 & i5);
                iD = i8 & i;
            }
        }
        this.k = objE;
        this.o = ((32 - Integer.numberOfLeadingZeros(i5)) & 31) | (this.o & (-32));
        return i5;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    public final Object j(Object obj) {
        if (!f()) {
            int iG = g();
            Object obj2 = this.k;
            Objects.requireNonNull(obj2);
            int iC = jd8.c(obj, null, iG, obj2, a(), b(), null);
            if (iC != -1) {
                Object obj3 = c()[iC];
                e(iC, iG);
                this.p--;
                this.o += 32;
                return obj3;
            }
        }
        return t;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        dl7 dl7Var = this.q;
        if (dl7Var != null) {
            return dl7Var;
        }
        dl7 dl7Var2 = new dl7(this, (byte) 1);
        this.q = dl7Var2;
        return dl7Var2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        int i;
        int i2 = 32;
        if (f()) {
            if (!f()) {
                lw.r("Arrays already allocated");
                return null;
            }
            int i3 = this.o;
            int iMax = Math.max(i3 + 1, 2);
            int iHighestOneBit = Integer.highestOneBit(iMax);
            if (iMax > iHighestOneBit && (iHighestOneBit = iHighestOneBit + iHighestOneBit) <= 0) {
                iHighestOneBit = 1073741824;
            }
            int iMax2 = Math.max(4, iHighestOneBit);
            this.k = jd8.e(iMax2);
            this.o = ((32 - Integer.numberOfLeadingZeros(iMax2 - 1)) & 31) | (this.o & (-32));
            this.l = new int[i3];
            this.m = new Object[i3];
            this.n = new Object[i3];
        }
        Map mapD = d();
        if (mapD != null) {
            return mapD.put(obj, obj2);
        }
        int[] iArrA = a();
        Object[] objArrB = b();
        Object[] objArrC = c();
        int i4 = this.p;
        int i5 = i4 + 1;
        int iC = kd8.c(obj);
        int iG = g();
        int i6 = iC & iG;
        Object obj3 = this.k;
        Objects.requireNonNull(obj3);
        int iD = jd8.d(i6, obj3);
        if (iD == 0) {
            if (i5 > iG) {
                iG = i(iG, (iG + 1) * (iG < 32 ? 4 : 2), iC, i4);
            } else {
                Object obj4 = this.k;
                Objects.requireNonNull(obj4);
                jd8.f(i6, i5, obj4);
            }
            i = 1;
        } else {
            int i7 = ~iG;
            int i8 = iC & i7;
            int i9 = 0;
            while (true) {
                int i10 = iD - 1;
                int i11 = iArrA[i10];
                i = 1;
                int i12 = i11 & i7;
                int i13 = i2;
                if (i12 == i8 && yd8.c(obj, objArrB[i10])) {
                    Object obj5 = objArrC[i10];
                    objArrC[i10] = obj2;
                    return obj5;
                }
                int i14 = i11 & iG;
                int i15 = i9 + 1;
                if (i14 == 0) {
                    if (i15 < 9) {
                        if (i5 <= iG) {
                            iArrA[i10] = i12 | (i5 & iG);
                            break;
                        }
                        iG = i(iG, (iG + 1) * (iG < i13 ? 4 : 2), iC, i4);
                        break;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(g() + 1, 1.0f);
                    int i16 = isEmpty() ? -1 : 0;
                    while (i16 >= 0) {
                        linkedHashMap.put(b()[i16], c()[i16]);
                        int i17 = i16 + 1;
                        i16 = i17 < this.p ? i17 : -1;
                    }
                    this.k = linkedHashMap;
                    this.l = null;
                    this.m = null;
                    this.n = null;
                    this.o += 32;
                    return linkedHashMap.put(obj, obj2);
                }
                iD = i14;
                i9 = i15;
                i2 = i13;
            }
        }
        int length = a().length;
        if (i5 > length) {
            int i18 = i;
            int iMin = Math.min(1073741823, (Math.max(i18, length >>> 1) + length) | i18);
            if (iMin != length) {
                this.l = Arrays.copyOf(a(), iMin);
                this.m = Arrays.copyOf(b(), iMin);
                this.n = Arrays.copyOf(c(), iMin);
            }
        }
        a()[i4] = (~iG) & iC;
        b()[i4] = obj;
        c()[i4] = obj2;
        this.p = i5;
        this.o += 32;
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        Map mapD = d();
        if (mapD != null) {
            return mapD.remove(obj);
        }
        Object objJ = j(obj);
        if (objJ == t) {
            return null;
        }
        return objJ;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        Map mapD = d();
        return mapD != null ? mapD.size() : this.p;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        pl7 pl7Var = this.s;
        if (pl7Var != null) {
            return pl7Var;
        }
        pl7 pl7Var2 = new pl7(this);
        this.s = pl7Var2;
        return pl7Var2;
    }
}
