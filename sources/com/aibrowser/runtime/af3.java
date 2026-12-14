package com.aibrowser.runtime;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Comparator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class af3 extends AbstractMap implements Serializable {
    public static final j31 r = new j31(16);
    public ze3 l;
    public ye3 p;
    public ye3 q;
    public int m = 0;
    public int n = 0;
    public final Comparator k = r;
    public final ze3 o = new ze3();

    public final ze3 a(Object obj, boolean z) {
        int iCompareTo;
        ze3 ze3Var;
        ze3 ze3Var2 = this.l;
        j31 j31Var = r;
        Comparator comparator = this.k;
        if (ze3Var2 != null) {
            Comparable comparable = comparator == j31Var ? (Comparable) obj : null;
            while (true) {
                Object obj2 = ze3Var2.p;
                iCompareTo = comparable != null ? comparable.compareTo(obj2) : comparator.compare(obj, obj2);
                if (iCompareTo == 0) {
                    return ze3Var2;
                }
                ze3 ze3Var3 = iCompareTo < 0 ? ze3Var2.l : ze3Var2.m;
                if (ze3Var3 == null) {
                    break;
                }
                ze3Var2 = ze3Var3;
            }
        } else {
            iCompareTo = 0;
        }
        if (!z) {
            return null;
        }
        ze3 ze3Var4 = this.o;
        if (ze3Var2 != null) {
            ze3Var = new ze3(ze3Var2, obj, ze3Var4, ze3Var4.o);
            if (iCompareTo < 0) {
                ze3Var2.l = ze3Var;
            } else {
                ze3Var2.m = ze3Var;
            }
            b(ze3Var2, true);
        } else {
            if (comparator == j31Var && !(obj instanceof Comparable)) {
                throw new ClassCastException(obj.getClass().getName().concat(" is not Comparable"));
            }
            ze3Var = new ze3(ze3Var2, obj, ze3Var4, ze3Var4.o);
            this.l = ze3Var;
        }
        this.m++;
        this.n++;
        return ze3Var;
    }

    public final void b(ze3 ze3Var, boolean z) {
        while (ze3Var != null) {
            ze3 ze3Var2 = ze3Var.l;
            ze3 ze3Var3 = ze3Var.m;
            int i = ze3Var2 != null ? ze3Var2.r : 0;
            int i2 = ze3Var3 != null ? ze3Var3.r : 0;
            int i3 = i - i2;
            if (i3 == -2) {
                ze3 ze3Var4 = ze3Var3.l;
                ze3 ze3Var5 = ze3Var3.m;
                int i4 = (ze3Var4 != null ? ze3Var4.r : 0) - (ze3Var5 != null ? ze3Var5.r : 0);
                if (i4 == -1 || (i4 == 0 && !z)) {
                    e(ze3Var);
                } else {
                    f(ze3Var3);
                    e(ze3Var);
                }
                if (z) {
                    return;
                }
            } else if (i3 == 2) {
                ze3 ze3Var6 = ze3Var2.l;
                ze3 ze3Var7 = ze3Var2.m;
                int i5 = (ze3Var6 != null ? ze3Var6.r : 0) - (ze3Var7 != null ? ze3Var7.r : 0);
                if (i5 == 1 || (i5 == 0 && !z)) {
                    f(ze3Var);
                } else {
                    e(ze3Var2);
                    f(ze3Var);
                }
                if (z) {
                    return;
                }
            } else if (i3 == 0) {
                ze3Var.r = i + 1;
                if (z) {
                    return;
                }
            } else {
                ze3Var.r = Math.max(i, i2) + 1;
                if (!z) {
                    return;
                }
            }
            ze3Var = ze3Var.k;
        }
    }

    public final void c(ze3 ze3Var, boolean z) {
        ze3 ze3Var2;
        ze3 ze3Var3;
        int i;
        if (z) {
            ze3 ze3Var4 = ze3Var.o;
            ze3Var4.n = ze3Var.n;
            ze3Var.n.o = ze3Var4;
        }
        ze3 ze3Var5 = ze3Var.l;
        ze3 ze3Var6 = ze3Var.m;
        ze3 ze3Var7 = ze3Var.k;
        int i2 = 0;
        if (ze3Var5 == null || ze3Var6 == null) {
            if (ze3Var5 != null) {
                d(ze3Var, ze3Var5);
                ze3Var.l = null;
            } else if (ze3Var6 != null) {
                d(ze3Var, ze3Var6);
                ze3Var.m = null;
            } else {
                d(ze3Var, null);
            }
            b(ze3Var7, false);
            this.m--;
            this.n++;
            return;
        }
        if (ze3Var5.r > ze3Var6.r) {
            ze3 ze3Var8 = ze3Var5.m;
            while (true) {
                ze3 ze3Var9 = ze3Var8;
                ze3Var3 = ze3Var5;
                ze3Var5 = ze3Var9;
                if (ze3Var5 == null) {
                    break;
                } else {
                    ze3Var8 = ze3Var5.m;
                }
            }
        } else {
            ze3 ze3Var10 = ze3Var6.l;
            while (true) {
                ze3Var2 = ze3Var6;
                ze3Var6 = ze3Var10;
                if (ze3Var6 == null) {
                    break;
                } else {
                    ze3Var10 = ze3Var6.l;
                }
            }
            ze3Var3 = ze3Var2;
        }
        c(ze3Var3, false);
        ze3 ze3Var11 = ze3Var.l;
        if (ze3Var11 != null) {
            i = ze3Var11.r;
            ze3Var3.l = ze3Var11;
            ze3Var11.k = ze3Var3;
            ze3Var.l = null;
        } else {
            i = 0;
        }
        ze3 ze3Var12 = ze3Var.m;
        if (ze3Var12 != null) {
            i2 = ze3Var12.r;
            ze3Var3.m = ze3Var12;
            ze3Var12.k = ze3Var3;
            ze3Var.m = null;
        }
        ze3Var3.r = Math.max(i, i2) + 1;
        d(ze3Var, ze3Var3);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        this.l = null;
        this.m = 0;
        this.n++;
        ze3 ze3Var = this.o;
        ze3Var.o = ze3Var;
        ze3Var.n = ze3Var;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        ze3 ze3VarA = null;
        if (obj != null) {
            try {
                ze3VarA = a(obj, false);
            } catch (ClassCastException unused) {
            }
        }
        return ze3VarA != null;
    }

    public final void d(ze3 ze3Var, ze3 ze3Var2) {
        ze3 ze3Var3 = ze3Var.k;
        ze3Var.k = null;
        if (ze3Var2 != null) {
            ze3Var2.k = ze3Var3;
        }
        if (ze3Var3 == null) {
            this.l = ze3Var2;
        } else if (ze3Var3.l == ze3Var) {
            ze3Var3.l = ze3Var2;
        } else {
            ze3Var3.m = ze3Var2;
        }
    }

    public final void e(ze3 ze3Var) {
        ze3 ze3Var2 = ze3Var.l;
        ze3 ze3Var3 = ze3Var.m;
        ze3 ze3Var4 = ze3Var3.l;
        ze3 ze3Var5 = ze3Var3.m;
        ze3Var.m = ze3Var4;
        if (ze3Var4 != null) {
            ze3Var4.k = ze3Var;
        }
        d(ze3Var, ze3Var3);
        ze3Var3.l = ze3Var;
        ze3Var.k = ze3Var3;
        int iMax = Math.max(ze3Var2 != null ? ze3Var2.r : 0, ze3Var4 != null ? ze3Var4.r : 0) + 1;
        ze3Var.r = iMax;
        ze3Var3.r = Math.max(iMax, ze3Var5 != null ? ze3Var5.r : 0) + 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        ye3 ye3Var = this.p;
        if (ye3Var != null) {
            return ye3Var;
        }
        ye3 ye3Var2 = new ye3(this, (byte) 0);
        this.p = ye3Var2;
        return ye3Var2;
    }

    public final void f(ze3 ze3Var) {
        ze3 ze3Var2 = ze3Var.l;
        ze3 ze3Var3 = ze3Var.m;
        ze3 ze3Var4 = ze3Var2.l;
        ze3 ze3Var5 = ze3Var2.m;
        ze3Var.l = ze3Var5;
        if (ze3Var5 != null) {
            ze3Var5.k = ze3Var;
        }
        d(ze3Var, ze3Var2);
        ze3Var2.m = ze3Var;
        ze3Var.k = ze3Var2;
        int iMax = Math.max(ze3Var3 != null ? ze3Var3.r : 0, ze3Var5 != null ? ze3Var5.r : 0) + 1;
        ze3Var.r = iMax;
        ze3Var2.r = Math.max(iMax, ze3Var4 != null ? ze3Var4.r : 0) + 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        ze3 ze3VarA;
        if (obj != null) {
            try {
                ze3VarA = a(obj, false);
            } catch (ClassCastException unused) {
                ze3VarA = null;
            }
        } else {
            ze3VarA = null;
        }
        if (ze3VarA != null) {
            return ze3VarA.q;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        ye3 ye3Var = this.q;
        if (ye3Var != null) {
            return ye3Var;
        }
        ye3 ye3Var2 = new ye3(this, (byte) 1);
        this.q = ye3Var2;
        return ye3Var2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        if (obj == null) {
            zu3.f("key == null");
            return null;
        }
        if (obj2 == null) {
            zu3.f("value == null");
            return null;
        }
        ze3 ze3VarA = a(obj, true);
        Object obj3 = ze3VarA.q;
        ze3VarA.q = obj2;
        return obj3;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        ze3 ze3VarA;
        if (obj != null) {
            try {
                ze3VarA = a(obj, false);
            } catch (ClassCastException unused) {
                ze3VarA = null;
            }
        } else {
            ze3VarA = null;
        }
        if (ze3VarA != null) {
            c(ze3VarA, true);
        }
        if (ze3VarA != null) {
            return ze3VarA.q;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.m;
    }
}
