package com.aibrowser.runtime;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class v53 implements o82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ List l;

    public /* synthetic */ v53(List list, byte b) {
        this.k = b;
        this.l = list;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0081 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x0083 A[LOOP:0: B:19:0x0053->B:30:0x0083, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:46:0x00bb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x00bd A[LOOP:2: B:36:0x008e->B:47:0x00bd, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:67:0x0077 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x0029 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x00b1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x0029 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0029  */
    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        Object next;
        String str;
        gh4 gh4Var;
        String str2;
        Object next2;
        String str3;
        String str4;
        byte b = this.k;
        List list = this.l;
        switch (b) {
            case 0:
                z92 z92Var = (z92) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (z92Var.N(iIntValue & 1, (iIntValue & 3) != 2)) {
                    int size = list.size();
                    for (int i = 0; i < size; i++) {
                        o82 o82Var = (o82) list.get(i);
                        int iHashCode = Long.hashCode(z92Var.T);
                        xw0.c.getClass();
                        i5 i5Var = wz7.m;
                        z92Var.Z();
                        if (z92Var.S) {
                            z92Var.k(i5Var);
                        } else {
                            z92Var.j0();
                        }
                        qu2.M(wz7.q, z92Var, Integer.valueOf(iHashCode));
                        o82Var.invoke(z92Var, 0);
                        z92Var.p(true);
                    }
                } else {
                    z92Var.Q();
                }
                return nm6.a;
            default:
                CharSequence charSequence = (CharSequence) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                charSequence.getClass();
                if (list.size() == 1) {
                    String str5 = (String) is0.Y0(list);
                    int iM0 = j06.m0(charSequence, str5, iIntValue2, false, 4);
                    if (iM0 < 0) {
                        gh4Var = null;
                    } else {
                        gh4Var = new gh4(Integer.valueOf(iM0), str5);
                    }
                } else {
                    if (iIntValue2 < 0) {
                        iIntValue2 = 0;
                    }
                    yn2 yn2Var = new yn2(iIntValue2, charSequence.length(), 1);
                    boolean z = charSequence instanceof String;
                    int i2 = yn2Var.m;
                    int i3 = yn2Var.l;
                    if (z) {
                        if ((i2 <= 0 || iIntValue2 > i3) && (i2 >= 0 || i3 > iIntValue2)) {
                            gh4Var = null;
                        } else {
                            while (true) {
                                Iterator it = list.iterator();
                                do {
                                    if (it.hasNext()) {
                                        next2 = it.next();
                                        str4 = (String) next2;
                                    } else {
                                        next2 = null;
                                    }
                                    str3 = (String) next2;
                                    if (str3 != null) {
                                        gh4Var = new gh4(Integer.valueOf(iIntValue2), str3);
                                    } else if (iIntValue2 != i3) {
                                        iIntValue2 += i2;
                                    } else {
                                        gh4Var = null;
                                    }
                                } while (!str4.regionMatches(0, (String) charSequence, iIntValue2, str4.length()));
                                str3 = (String) next2;
                                if (str3 != null) {
                                    gh4Var = new gh4(Integer.valueOf(iIntValue2), str3);
                                } else if (iIntValue2 != i3) {
                                    iIntValue2 += i2;
                                } else {
                                    gh4Var = null;
                                }
                            }
                        }
                    } else if ((i2 <= 0 || iIntValue2 > i3) && (i2 >= 0 || i3 > iIntValue2)) {
                        gh4Var = null;
                    } else {
                        int i4 = iIntValue2;
                        while (true) {
                            Iterator it2 = list.iterator();
                            do {
                                if (it2.hasNext()) {
                                    next = it2.next();
                                    str2 = (String) next;
                                } else {
                                    next = null;
                                }
                                str = (String) next;
                                if (str != null) {
                                    gh4Var = new gh4(Integer.valueOf(i4), str);
                                } else if (i4 != i3) {
                                    i4 += i2;
                                } else {
                                    gh4Var = null;
                                }
                            } while (!j06.v0(str2, 0, charSequence, i4, str2.length(), false));
                            str = (String) next;
                            if (str != null) {
                                gh4Var = new gh4(Integer.valueOf(i4), str);
                            } else if (i4 != i3) {
                                i4 += i2;
                            } else {
                                gh4Var = null;
                            }
                        }
                    }
                }
                if (gh4Var != null) {
                    return new gh4(gh4Var.k, Integer.valueOf(((String) gh4Var.l).length()));
                }
                return null;
        }
    }
}
