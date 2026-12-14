package com.aibrowser.runtime;

import android.util.Log;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class e10 implements x62 {
    public final ArrayList a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public boolean g;
    public String h;
    public int i;
    public CharSequence j;
    public int k;
    public CharSequence l;
    public ArrayList m;
    public ArrayList n;
    public boolean o;
    public ArrayList p;
    public final a72 q;
    public boolean r;
    public int s;

    public e10(a72 a72Var) {
        a72Var.G();
        n62 n62Var = a72Var.w;
        if (n62Var != null) {
            n62Var.Z.getClassLoader();
        }
        this.a = new ArrayList();
        this.o = false;
        this.s = -1;
        this.q = a72Var;
    }

    @Override // com.aibrowser.runtime.x62
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        if (a72.J(2)) {
            Log.v("FragmentManager", "Run: " + this);
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (!this.g) {
            return true;
        }
        this.q.d.add(this);
        return true;
    }

    public final void b(p62 p62Var, l62 l62Var, String str) {
        l62Var.P = p62Var;
        l62Var.z = true;
        i(p62Var.getId(), l62Var, str);
    }

    public final void c(k72 k72Var) {
        this.a.add(k72Var);
        k72Var.d = this.b;
        k72Var.e = this.c;
        k72Var.f = this.d;
        k72Var.g = this.e;
    }

    public final void d(int i) {
        if (this.g) {
            if (a72.J(2)) {
                Log.v("FragmentManager", "Bump nesting in " + this + " by " + i);
            }
            ArrayList arrayList = this.a;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                k72 k72Var = (k72) arrayList.get(i2);
                l62 l62Var = k72Var.b;
                if (l62Var != null) {
                    l62Var.C += i;
                    if (a72.J(2)) {
                        Log.v("FragmentManager", "Bump nesting of " + k72Var.b + " to " + k72Var.b.C);
                    }
                }
            }
        }
    }

    public final void e() {
        ArrayList arrayList = this.a;
        int size = arrayList.size() - 1;
        while (size >= 0) {
            k72 k72Var = (k72) arrayList.get(size);
            if (k72Var.c) {
                if (k72Var.a == 8) {
                    k72Var.c = false;
                    arrayList.remove(size - 1);
                    size--;
                } else {
                    int i = k72Var.b.I;
                    k72Var.a = 2;
                    k72Var.c = false;
                    for (int i2 = size - 1; i2 >= 0; i2--) {
                        k72 k72Var2 = (k72) arrayList.get(i2);
                        if (k72Var2.c && k72Var2.b.I == i) {
                            arrayList.remove(i2);
                            size--;
                        }
                    }
                }
            }
            size--;
        }
    }

    public final void f() {
        g(false, true);
    }

    public final int g(boolean z, boolean z2) {
        if (this.r) {
            lw.r("commit already called");
            return 0;
        }
        if (a72.J(2)) {
            Log.v("FragmentManager", "Commit: " + this);
            PrintWriter printWriter = new PrintWriter(new ki3());
            k("  ", printWriter, true);
            printWriter.close();
        }
        this.r = true;
        boolean z3 = this.g;
        a72 a72Var = this.q;
        if (z3) {
            this.s = a72Var.k.getAndIncrement();
        } else {
            this.s = -1;
        }
        if (z2) {
            a72Var.y(this, z);
        }
        return this.s;
    }

    public final void h() {
        if (this.g) {
            lw.r("This transaction is already being added to the back stack");
            return;
        }
        a72 a72Var = this.q;
        if (a72Var.w == null || a72Var.J) {
            return;
        }
        a72Var.z(true);
        e10 e10Var = a72Var.h;
        if (e10Var != null) {
            e10Var.r = false;
            e10Var.e();
            if (a72.J(3)) {
                Log.d("FragmentManager", "Reversing mTransitioningOp " + a72Var.h + " as part of execSingleAction for action " + this);
            }
            a72Var.h.g(false, false);
            a72Var.h.a(a72Var.L, a72Var.M);
            Iterator it = a72Var.h.a.iterator();
            while (it.hasNext()) {
                l62 l62Var = ((k72) it.next()).b;
                if (l62Var != null) {
                    l62Var.w = false;
                }
            }
            a72Var.h = null;
        }
        a(a72Var.L, a72Var.M);
        a72Var.b = true;
        try {
            a72Var.U(a72Var.L, a72Var.M);
            a72Var.e();
            a72Var.f0();
            if (a72Var.K) {
                a72Var.K = false;
                a72Var.d0();
            }
            ((HashMap) a72Var.c.l).values().removeAll(Collections.singleton(null));
        } catch (Throwable th) {
            a72Var.e();
            throw th;
        }
    }

    public final void i(int i, l62 l62Var, String str) {
        String str2 = l62Var.V;
        if (str2 != null) {
            j72.c(l62Var, str2);
        }
        Class<?> cls = l62Var.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            lw.j("Fragment ", cls.getCanonicalName(), " must be a public static class to be  properly recreated from instance state.");
            return;
        }
        if (str != null) {
            String str3 = l62Var.J;
            if (str3 != null && !str.equals(str3)) {
                StringBuilder sb = new StringBuilder("Can't change tag of fragment ");
                sb.append(l62Var);
                String str4 = l62Var.J;
                sb.append(": was ");
                sb.append(str4);
                sb.append(" now ");
                sb.append(str);
                throw new IllegalStateException(sb.toString());
            }
            l62Var.J = str;
        }
        if (i != 0) {
            if (i == -1) {
                throw new IllegalArgumentException("Can't add fragment " + l62Var + " with tag " + str + " to container view with no id");
            }
            int i2 = l62Var.H;
            if (i2 != 0 && i2 != i) {
                StringBuilder sb2 = new StringBuilder("Can't change container ID of fragment ");
                sb2.append(l62Var);
                int i3 = l62Var.H;
                sb2.append(": was ");
                sb2.append(i3);
                sb2.append(" now ");
                sb2.append(i);
                throw new IllegalStateException(sb2.toString());
            }
            l62Var.H = i;
            l62Var.I = i;
        }
        c(new k72(1, l62Var));
        l62Var.D = this.q;
    }

    public final void j(String str, PrintWriter printWriter) {
        k(str, printWriter, true);
    }

    public final void k(String str, PrintWriter printWriter, boolean z) {
        String str2;
        if (z) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.h);
            printWriter.print(" mIndex=");
            printWriter.print(this.s);
            printWriter.print(" mCommitted=");
            printWriter.println(this.r);
            if (this.f != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f));
            }
            if (this.b != 0 || this.c != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.b));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.c));
            }
            if (this.d != 0 || this.e != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.d));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.e));
            }
            if (this.i != 0 || this.j != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.i));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.j);
            }
            if (this.k != 0 || this.l != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.k));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.l);
            }
        }
        ArrayList arrayList = this.a;
        if (arrayList.isEmpty()) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Operations:");
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            k72 k72Var = (k72) arrayList.get(i);
            switch (k72Var.a) {
                case 0:
                    str2 = "NULL";
                    break;
                case 1:
                    str2 = "ADD";
                    break;
                case 2:
                    str2 = "REPLACE";
                    break;
                case 3:
                    str2 = "REMOVE";
                    break;
                case 4:
                    str2 = "HIDE";
                    break;
                case qs4.STRING_FIELD_NUMBER /* 5 */:
                    str2 = "SHOW";
                    break;
                case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                    str2 = "DETACH";
                    break;
                case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                    str2 = "ATTACH";
                    break;
                case qs4.BYTES_FIELD_NUMBER /* 8 */:
                    str2 = "SET_PRIMARY_NAV";
                    break;
                case lo8.a /* 9 */:
                    str2 = "UNSET_PRIMARY_NAV";
                    break;
                case lo8.b /* 10 */:
                    str2 = "OP_SET_MAX_LIFECYCLE";
                    break;
                default:
                    str2 = "cmd=" + k72Var.a;
                    break;
            }
            printWriter.print(str);
            printWriter.print("  Op #");
            printWriter.print(i);
            printWriter.print(": ");
            printWriter.print(str2);
            printWriter.print(" ");
            printWriter.println(k72Var.b);
            if (z) {
                if (k72Var.d != 0 || k72Var.e != 0) {
                    printWriter.print(str);
                    printWriter.print("enterAnim=#");
                    printWriter.print(Integer.toHexString(k72Var.d));
                    printWriter.print(" exitAnim=#");
                    printWriter.println(Integer.toHexString(k72Var.e));
                }
                if (k72Var.f != 0 || k72Var.g != 0) {
                    printWriter.print(str);
                    printWriter.print("popEnterAnim=#");
                    printWriter.print(Integer.toHexString(k72Var.f));
                    printWriter.print(" popExitAnim=#");
                    printWriter.println(Integer.toHexString(k72Var.g));
                }
            }
        }
    }

    public final void l() {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            k72 k72Var = (k72) arrayList.get(i);
            l62 l62Var = k72Var.b;
            if (l62Var != null) {
                l62Var.c0(false);
                int i2 = this.f;
                if (l62Var.S != null || i2 != 0) {
                    l62Var.g();
                    l62Var.S.getClass();
                }
                l62Var.g();
                l62Var.S.getClass();
            }
            int i3 = k72Var.a;
            a72 a72Var = this.q;
            switch (i3) {
                case 1:
                    l62Var.b0(k72Var.d, k72Var.e, k72Var.f, k72Var.g);
                    a72Var.Y(l62Var, false);
                    a72Var.a(l62Var);
                    break;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + k72Var.a);
                case 3:
                    l62Var.b0(k72Var.d, k72Var.e, k72Var.f, k72Var.g);
                    a72Var.T(l62Var);
                    break;
                case 4:
                    l62Var.b0(k72Var.d, k72Var.e, k72Var.f, k72Var.g);
                    a72Var.I(l62Var);
                    break;
                case qs4.STRING_FIELD_NUMBER /* 5 */:
                    l62Var.b0(k72Var.d, k72Var.e, k72Var.f, k72Var.g);
                    a72Var.Y(l62Var, false);
                    a72.c0(l62Var);
                    break;
                case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                    l62Var.b0(k72Var.d, k72Var.e, k72Var.f, k72Var.g);
                    a72Var.i(l62Var);
                    break;
                case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                    l62Var.b0(k72Var.d, k72Var.e, k72Var.f, k72Var.g);
                    a72Var.Y(l62Var, false);
                    a72Var.c(l62Var);
                    break;
                case qs4.BYTES_FIELD_NUMBER /* 8 */:
                    a72Var.a0(l62Var);
                    break;
                case lo8.a /* 9 */:
                    a72Var.a0(null);
                    break;
                case lo8.b /* 10 */:
                    k72Var.h = l62Var.W;
                    a72Var.Z(l62Var, k72Var.i);
                    break;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002f A[PHI: r7
  0x002f: PHI (r7v7 char) = (r7v6 char), (r7v8 char) binds: [B:8:0x001f, B:13:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    public final void m() {
        ArrayList arrayList = this.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            k72 k72Var = (k72) arrayList.get(size);
            l62 l62Var = k72Var.b;
            if (l62Var != null) {
                l62Var.c0(true);
                int i = this.f;
                char c = 8194;
                char c2 = 4097;
                if (i != 4097) {
                    if (i != 8194) {
                        c = 4100;
                        c2 = 8197;
                        if (i != 8197) {
                            if (i == 4099) {
                                c = 4099;
                            } else if (i != 4100) {
                                c = 0;
                            } else {
                                c = c2;
                            }
                        }
                    } else {
                        c = c2;
                    }
                }
                if (l62Var.S != null || c != 0) {
                    l62Var.g();
                    l62Var.S.getClass();
                }
                l62Var.g();
                l62Var.S.getClass();
            }
            int i2 = k72Var.a;
            a72 a72Var = this.q;
            switch (i2) {
                case 1:
                    l62Var.b0(k72Var.d, k72Var.e, k72Var.f, k72Var.g);
                    a72Var.Y(l62Var, true);
                    a72Var.T(l62Var);
                    break;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + k72Var.a);
                case 3:
                    l62Var.b0(k72Var.d, k72Var.e, k72Var.f, k72Var.g);
                    a72Var.a(l62Var);
                    break;
                case 4:
                    l62Var.b0(k72Var.d, k72Var.e, k72Var.f, k72Var.g);
                    a72Var.getClass();
                    a72.c0(l62Var);
                    break;
                case qs4.STRING_FIELD_NUMBER /* 5 */:
                    l62Var.b0(k72Var.d, k72Var.e, k72Var.f, k72Var.g);
                    a72Var.Y(l62Var, true);
                    a72Var.I(l62Var);
                    break;
                case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                    l62Var.b0(k72Var.d, k72Var.e, k72Var.f, k72Var.g);
                    a72Var.c(l62Var);
                    break;
                case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                    l62Var.b0(k72Var.d, k72Var.e, k72Var.f, k72Var.g);
                    a72Var.Y(l62Var, true);
                    a72Var.i(l62Var);
                    break;
                case qs4.BYTES_FIELD_NUMBER /* 8 */:
                    a72Var.a0(null);
                    break;
                case lo8.a /* 9 */:
                    a72Var.a0(l62Var);
                    break;
                case lo8.b /* 10 */:
                    k72Var.i = l62Var.W;
                    a72Var.Z(l62Var, k72Var.h);
                    break;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00ab  */
    public final l62 n(ArrayList arrayList, l62 l62Var) {
        int i = 0;
        l62 l62Var2 = l62Var;
        int i2 = 0;
        while (true) {
            ArrayList arrayList2 = this.a;
            if (i2 >= arrayList2.size()) {
                return l62Var2;
            }
            k72 k72Var = (k72) arrayList2.get(i2);
            int i3 = k72Var.a;
            if (i3 == 1) {
                arrayList.add(k72Var.b);
            } else if (i3 == 2) {
                l62 l62Var3 = k72Var.b;
                int i4 = l62Var3.I;
                int size = arrayList.size() - 1;
                int i5 = i;
                while (size >= 0) {
                    l62 l62Var4 = (l62) arrayList.get(size);
                    if (l62Var4.I == i4) {
                        if (l62Var4 == l62Var3) {
                            i5 = 1;
                        } else {
                            if (l62Var4 == l62Var2) {
                                arrayList2.add(i2, new k72(9, l62Var4, i));
                                i2++;
                                l62Var2 = null;
                            }
                            k72 k72Var2 = new k72(3, l62Var4, i);
                            k72Var2.d = k72Var.d;
                            k72Var2.f = k72Var.f;
                            k72Var2.e = k72Var.e;
                            k72Var2.g = k72Var.g;
                            arrayList2.add(i2, k72Var2);
                            arrayList.remove(l62Var4);
                            i2++;
                        }
                    }
                    size--;
                    i = 0;
                }
                if (i5 != 0) {
                    arrayList2.remove(i2);
                    i2--;
                } else {
                    k72Var.a = 1;
                    k72Var.c = true;
                    arrayList.add(l62Var3);
                }
            } else if (i3 == 3 || i3 == 6) {
                arrayList.remove(k72Var.b);
                l62 l62Var5 = k72Var.b;
                if (l62Var5 == l62Var2) {
                    arrayList2.add(i2, new k72(9, l62Var5));
                    i2++;
                    l62Var2 = null;
                }
            } else if (i3 == 7) {
                arrayList.add(k72Var.b);
            } else if (i3 == 8) {
                arrayList2.add(i2, new k72(9, l62Var2, i));
                k72Var.c = true;
                i2++;
                l62Var2 = k72Var.b;
            }
            i2++;
            i = 0;
        }
    }

    public final void o(l62 l62Var) {
        a72 a72Var = l62Var.D;
        if (a72Var == null || a72Var == this.q) {
            c(new k72(3, l62Var));
            return;
        }
        throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + l62Var.toString() + " is already attached to a FragmentManager.");
    }

    public final void p(aj ajVar) {
        ArrayList arrayList = this.p;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.p = arrayList;
        }
        arrayList.add(ajVar);
    }

    public final void q() {
        if (this.p != null) {
            for (int i = 0; i < this.p.size(); i++) {
                ((Runnable) this.p.get(i)).run();
            }
            this.p = null;
        }
    }

    public final void r() {
        this.o = true;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0025  */
    /* JADX WARN: Code duplicated, block: B:14:0x002b  */
    public final l62 s(ArrayList arrayList, l62 l62Var) {
        ArrayList arrayList2 = this.a;
        for (int size = arrayList2.size() - 1; size >= 0; size--) {
            k72 k72Var = (k72) arrayList2.get(size);
            int i = k72Var.a;
            if (i == 1) {
                arrayList.remove(k72Var.b);
            } else if (i != 3) {
                switch (i) {
                    case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                        arrayList.add(k72Var.b);
                        break;
                    case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                        arrayList.remove(k72Var.b);
                        break;
                    case qs4.BYTES_FIELD_NUMBER /* 8 */:
                        l62Var = null;
                        break;
                    case lo8.a /* 9 */:
                        l62Var = k72Var.b;
                        break;
                    case lo8.b /* 10 */:
                        k72Var.i = k72Var.h;
                        break;
                }
            } else {
                arrayList.add(k72Var.b);
            }
        }
        return l62Var;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("BackStackEntry{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.s >= 0) {
            sb.append(" #");
            sb.append(this.s);
        }
        if (this.h != null) {
            sb.append(" ");
            sb.append(this.h);
        }
        sb.append("}");
        return sb.toString();
    }
}
