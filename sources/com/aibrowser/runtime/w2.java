package com.aibrowser.runtime;

import java.text.BreakIterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class w2 extends v2 {
    public static w2 e;
    public static w2 f;
    public static w2 g;
    public static final i55 h = i55.l;
    public static final i55 i = i55.k;
    public final /* synthetic */ byte c;
    public Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w2(byte b) {
        super((byte) 0);
        this.c = b;
    }

    @Override // com.aibrowser.runtime.v2
    public final int[] f(int i2) {
        int iD;
        switch (this.c) {
            case 0:
                int length = j().length();
                if (length <= 0 || i2 >= length) {
                    return null;
                }
                if (i2 < 0) {
                    i2 = 0;
                }
                do {
                    BreakIterator breakIterator = (BreakIterator) this.d;
                    if (breakIterator == null) {
                        qp2.m0("impl");
                        throw null;
                    }
                    boolean zIsBoundary = breakIterator.isBoundary(i2);
                    BreakIterator breakIterator2 = (BreakIterator) this.d;
                    if (zIsBoundary) {
                        if (breakIterator2 == null) {
                            qp2.m0("impl");
                            throw null;
                        }
                        int iFollowing = breakIterator2.following(i2);
                        if (iFollowing == -1) {
                            return null;
                        }
                        return i(i2, iFollowing);
                    }
                    if (breakIterator2 == null) {
                        qp2.m0("impl");
                        throw null;
                    }
                    i2 = breakIterator2.following(i2);
                } while (i2 != -1);
                return null;
            case 1:
                if (j().length() <= 0 || i2 >= j().length()) {
                    return null;
                }
                if (i2 < 0) {
                    i2 = 0;
                }
                while (!r(i2) && (!r(i2) || (i2 != 0 && r(i2 - 1)))) {
                    BreakIterator breakIterator3 = (BreakIterator) this.d;
                    if (breakIterator3 == null) {
                        qp2.m0("impl");
                        throw null;
                    }
                    i2 = breakIterator3.following(i2);
                    if (i2 == -1) {
                        return null;
                    }
                }
                BreakIterator breakIterator4 = (BreakIterator) this.d;
                if (breakIterator4 == null) {
                    qp2.m0("impl");
                    throw null;
                }
                int iFollowing2 = breakIterator4.following(i2);
                if (iFollowing2 == -1 || !q(iFollowing2)) {
                    return null;
                }
                return i(i2, iFollowing2);
            default:
                if (j().length() <= 0 || i2 >= j().length()) {
                    return null;
                }
                pb6 pb6Var = (pb6) this.d;
                i55 i55Var = h;
                if (i2 < 0) {
                    if (pb6Var == null) {
                        qp2.m0("layoutResult");
                        throw null;
                    }
                    iD = pb6Var.b.d(0);
                } else {
                    if (pb6Var == null) {
                        qp2.m0("layoutResult");
                        throw null;
                    }
                    int iD2 = pb6Var.b.d(i2);
                    iD = o(iD2, i55Var) == i2 ? iD2 : iD2 + 1;
                }
                pb6 pb6Var2 = (pb6) this.d;
                if (pb6Var2 == null) {
                    qp2.m0("layoutResult");
                    throw null;
                }
                if (iD >= pb6Var2.b.f) {
                    return null;
                }
                return i(o(iD, i55Var), o(iD, i) + 1);
        }
    }

    @Override // com.aibrowser.runtime.v2
    public void k(String str) {
        switch (this.c) {
            case 0:
                this.a = str;
                BreakIterator breakIterator = (BreakIterator) this.d;
                if (breakIterator != null) {
                    breakIterator.setText(str);
                    return;
                } else {
                    qp2.m0("impl");
                    throw null;
                }
            case 1:
                this.a = str;
                BreakIterator breakIterator2 = (BreakIterator) this.d;
                if (breakIterator2 != null) {
                    breakIterator2.setText(str);
                    return;
                } else {
                    qp2.m0("impl");
                    throw null;
                }
            default:
                super.k(str);
                return;
        }
    }

    @Override // com.aibrowser.runtime.v2
    public final int[] m(int i2) {
        int iD;
        switch (this.c) {
            case 0:
                int length = j().length();
                if (length <= 0 || i2 <= 0) {
                    return null;
                }
                if (i2 > length) {
                    i2 = length;
                }
                do {
                    BreakIterator breakIterator = (BreakIterator) this.d;
                    if (breakIterator == null) {
                        qp2.m0("impl");
                        throw null;
                    }
                    boolean zIsBoundary = breakIterator.isBoundary(i2);
                    BreakIterator breakIterator2 = (BreakIterator) this.d;
                    if (zIsBoundary) {
                        if (breakIterator2 == null) {
                            qp2.m0("impl");
                            throw null;
                        }
                        int iPreceding = breakIterator2.preceding(i2);
                        if (iPreceding == -1) {
                            return null;
                        }
                        return i(iPreceding, i2);
                    }
                    if (breakIterator2 == null) {
                        qp2.m0("impl");
                        throw null;
                    }
                    i2 = breakIterator2.preceding(i2);
                } while (i2 != -1);
                return null;
            case 1:
                int length2 = j().length();
                if (length2 <= 0 || i2 <= 0) {
                    return null;
                }
                if (i2 > length2) {
                    i2 = length2;
                }
                while (i2 > 0 && !r(i2 - 1) && !q(i2)) {
                    BreakIterator breakIterator3 = (BreakIterator) this.d;
                    if (breakIterator3 == null) {
                        qp2.m0("impl");
                        throw null;
                    }
                    i2 = breakIterator3.preceding(i2);
                    if (i2 == -1) {
                        return null;
                    }
                }
                BreakIterator breakIterator4 = (BreakIterator) this.d;
                if (breakIterator4 == null) {
                    qp2.m0("impl");
                    throw null;
                }
                int iPreceding2 = breakIterator4.preceding(i2);
                if (iPreceding2 == -1 || !r(iPreceding2)) {
                    return null;
                }
                if (iPreceding2 == 0 || !r(iPreceding2 - 1)) {
                    return i(iPreceding2, i2);
                }
                return null;
            default:
                if (j().length() <= 0 || i2 <= 0) {
                    return null;
                }
                int length3 = j().length();
                pb6 pb6Var = (pb6) this.d;
                i55 i55Var = i;
                if (i2 > length3) {
                    if (pb6Var == null) {
                        qp2.m0("layoutResult");
                        throw null;
                    }
                    iD = pb6Var.b.d(j().length());
                } else {
                    if (pb6Var == null) {
                        qp2.m0("layoutResult");
                        throw null;
                    }
                    int iD2 = pb6Var.b.d(i2);
                    iD = o(iD2, i55Var) + 1 == i2 ? iD2 : iD2 - 1;
                }
                if (iD < 0) {
                    return null;
                }
                return i(o(iD, h), o(iD, i55Var) + 1);
        }
    }

    public int o(int i2, i55 i55Var) {
        pb6 pb6Var = (pb6) this.d;
        if (pb6Var == null) {
            qp2.m0("layoutResult");
            throw null;
        }
        int iH = pb6Var.h(i2);
        pb6 pb6Var2 = (pb6) this.d;
        if (pb6Var2 == null) {
            qp2.m0("layoutResult");
            throw null;
        }
        i55 i55VarI = pb6Var2.i(iH);
        pb6 pb6Var3 = (pb6) this.d;
        if (i55Var != i55VarI) {
            if (pb6Var3 != null) {
                return pb6Var3.h(i2);
            }
            qp2.m0("layoutResult");
            throw null;
        }
        if (pb6Var3 != null) {
            return pb6Var3.b.c(i2, false) - 1;
        }
        qp2.m0("layoutResult");
        throw null;
    }

    public void p(String str, pb6 pb6Var) {
        this.a = str;
        this.d = pb6Var;
    }

    public boolean q(int i2) {
        if (i2 <= 0 || !r(i2 - 1)) {
            return false;
        }
        return i2 == j().length() || !r(i2);
    }

    public boolean r(int i2) {
        if (i2 < 0 || i2 >= j().length()) {
            return false;
        }
        return Character.isLetterOrDigit(j().codePointAt(i2));
    }
}
