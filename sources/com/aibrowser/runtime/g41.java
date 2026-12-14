package com.aibrowser.runtime;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class g41 extends x26 implements o82 {
    public zh2 k;
    public boolean l;
    public final /* synthetic */ xf5 m;
    public final /* synthetic */ String n;
    public final /* synthetic */ int o;
    public final /* synthetic */ eh0 p;
    public final /* synthetic */ mf5 q;
    public final /* synthetic */ String r;
    public final /* synthetic */ ob5 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g41(xf5 xf5Var, String str, int i, eh0 eh0Var, mf5 mf5Var, String str2, ob5 ob5Var, g11 g11Var) {
        super(2, g11Var);
        this.m = xf5Var;
        this.n = str;
        this.o = i;
        this.p = eh0Var;
        this.q = mf5Var;
        this.r = str2;
        this.s = ob5Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        return new g41(this.m, this.n, this.o, this.p, this.q, this.r, this.s, g11Var);
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        return ((g41) create((d31) obj, (g11) obj2)).invokeSuspend(nm6.a);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x006a  */
    /* JADX WARN: Code duplicated, block: B:31:0x00c8 A[Catch: all -> 0x0151, TryCatch #1 {all -> 0x0151, blocks: (B:29:0x00b4, B:31:0x00c8, B:34:0x00d0, B:35:0x00d2, B:36:0x00db, B:38:0x00e1, B:43:0x00f7, B:46:0x00fc, B:48:0x0100, B:42:0x00f1, B:49:0x0104, B:50:0x0112, B:52:0x0118, B:54:0x0127, B:55:0x012b, B:57:0x013d, B:59:0x014d, B:39:0x00e7), top: B:77:0x00b4, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:34:0x00d0 A[Catch: all -> 0x0151, TryCatch #1 {all -> 0x0151, blocks: (B:29:0x00b4, B:31:0x00c8, B:34:0x00d0, B:35:0x00d2, B:36:0x00db, B:38:0x00e1, B:43:0x00f7, B:46:0x00fc, B:48:0x0100, B:42:0x00f1, B:49:0x0104, B:50:0x0112, B:52:0x0118, B:54:0x0127, B:55:0x012b, B:57:0x013d, B:59:0x014d, B:39:0x00e7), top: B:77:0x00b4, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00e1 A[Catch: all -> 0x0151, TRY_LEAVE, TryCatch #1 {all -> 0x0151, blocks: (B:29:0x00b4, B:31:0x00c8, B:34:0x00d0, B:35:0x00d2, B:36:0x00db, B:38:0x00e1, B:43:0x00f7, B:46:0x00fc, B:48:0x0100, B:42:0x00f1, B:49:0x0104, B:50:0x0112, B:52:0x0118, B:54:0x0127, B:55:0x012b, B:57:0x013d, B:59:0x014d, B:39:0x00e7), top: B:77:0x00b4, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:52:0x0118 A[Catch: all -> 0x0151, TryCatch #1 {all -> 0x0151, blocks: (B:29:0x00b4, B:31:0x00c8, B:34:0x00d0, B:35:0x00d2, B:36:0x00db, B:38:0x00e1, B:43:0x00f7, B:46:0x00fc, B:48:0x0100, B:42:0x00f1, B:49:0x0104, B:50:0x0112, B:52:0x0118, B:54:0x0127, B:55:0x012b, B:57:0x013d, B:59:0x014d, B:39:0x00e7), top: B:77:0x00b4, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x013d A[Catch: all -> 0x0151, TryCatch #1 {all -> 0x0151, blocks: (B:29:0x00b4, B:31:0x00c8, B:34:0x00d0, B:35:0x00d2, B:36:0x00db, B:38:0x00e1, B:43:0x00f7, B:46:0x00fc, B:48:0x0100, B:42:0x00f1, B:49:0x0104, B:50:0x0112, B:52:0x0118, B:54:0x0127, B:55:0x012b, B:57:0x013d, B:59:0x014d, B:39:0x00e7), top: B:77:0x00b4, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x014c  */
    /* JADX WARN: Code duplicated, block: B:65:0x015d  */
    /* JADX WARN: Code duplicated, block: B:67:0x0160  */
    /* JADX WARN: Code duplicated, block: B:69:0x0168  */
    /* JADX WARN: Code duplicated, block: B:80:0x0100 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x00db A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x0127 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x0112 A[SYNTHETIC] */
    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) throws IOException {
        zh2 zh2VarB;
        String str;
        zh2 zh2VarI;
        String str2;
        Object a65Var;
        Throwable thA;
        eu2 eu2Var;
        Iterable iterableF;
        ArrayList arrayList;
        Iterator it;
        HashSet hashSet;
        ArrayList arrayList2;
        eu2 eu2Var2;
        boolean zO;
        Object a65Var2;
        t7 t7Var;
        boolean z = this.l;
        eh0 eh0Var = this.p;
        int i = this.o;
        String str3 = this.n;
        xf5 xf5Var = this.m;
        if (!z) {
            et2.M(obj);
            if (!xf5Var.g || j06.o0(str3) || i <= 0) {
                lw.n("Failed requirement.");
                return null;
            }
            String strA = et7.a(xf5Var.c);
            if (strA == null) {
                lw.n("Required value was null.");
                return null;
            }
            yh2 yh2Var = new yh2();
            yh2Var.d(null, strA);
            zh2VarB = yh2Var.b();
            if (xf5Var.f) {
                wr1 wr1Var = (wr1) eh0Var.m;
                String str4 = xf5Var.a;
                this.k = zh2VarB;
                this.l = true;
                obj = wr1Var.c(str4, this);
                e31 e31Var = e31.k;
                if (obj == e31Var) {
                    return e31Var;
                }
            } else {
                str = null;
            }
            zh2VarI = zh2VarB.i("/v1/search");
            if (zh2VarI != null) {
                lw.u("Invalid connector search path.");
                return null;
            }
            yh2 yh2VarG = zh2VarI.g();
            yh2VarG.a("q", str3);
            yh2VarG.a("pageno", String.valueOf(i));
            yh2VarG.a("categories", this.q.k);
            yh2VarG.a("language", j06.J0(32, this.r));
            yh2VarG.a("safesearch", this.s.k);
            zh2 zh2VarB2 = yh2VarG.b();
            fg5 fg5Var = new fg5(str, xf5Var.e);
            pu2 pu2Var = jz0.a;
            String strB = eh0Var.B(zh2VarB2, 1048576L, fg5Var);
            str2 = xf5Var.b;
            str2.getClass();
            try {
                yu2 yu2VarG = gu2.g(jz0.a.c(strB));
                eu2Var = (eu2) yu2VarG.get("results");
                if (eu2Var != null) {
                    iterableF = gu2.f(eu2Var);
                } else {
                    iterableF = null;
                }
                if (iterableF == null) {
                    iterableF = lq1.k;
                }
                arrayList = new ArrayList();
                it = iterableF.iterator();
                while (it.hasNext()) {
                    try {
                        a65Var2 = jz0.b(gu2.g((eu2) it.next()), zh2VarB, str2);
                    } catch (Throwable th) {
                        a65Var2 = new a65(th);
                    }
                    if (a65Var2 instanceof a65) {
                        a65Var2 = null;
                    }
                    t7Var = (t7) a65Var2;
                    if (t7Var != null) {
                        arrayList.add(t7Var);
                    }
                }
                hashSet = new HashSet();
                arrayList2 = new ArrayList();
                for (Object obj2 : arrayList) {
                    if (hashSet.add(((t7) obj2).b)) {
                        arrayList2.add(obj2);
                    }
                }
                List listE1 = is0.e1(arrayList2, 25);
                eu2Var2 = (eu2) yu2VarG.get("has_next_page");
                if (eu2Var2 != null) {
                    zO = qp2.o(gu2.c(gu2.h(eu2Var2)), Boolean.TRUE);
                } else {
                    zO = false;
                }
                a65Var = new kz0(listE1, zO);
            } catch (Throwable th2) {
                a65Var = new a65(th2);
            }
            thA = b65.a(a65Var);
            if (thA == null) {
                return (kz0) a65Var;
            }
            throw new IOException("Connector returned invalid JSON.", thA);
        }
        if (!z) {
            lw.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        zh2VarB = this.k;
        et2.M(obj);
        str = (String) obj;
        if (str == null) {
            lw.u("Connector credential is unavailable.");
            return null;
        }
        zh2VarI = zh2VarB.i("/v1/search");
        if (zh2VarI != null) {
            lw.u("Invalid connector search path.");
            return null;
        }
        yh2 yh2VarG2 = zh2VarI.g();
        yh2VarG2.a("q", str3);
        yh2VarG2.a("pageno", String.valueOf(i));
        yh2VarG2.a("categories", this.q.k);
        yh2VarG2.a("language", j06.J0(32, this.r));
        yh2VarG2.a("safesearch", this.s.k);
        zh2 zh2VarB3 = yh2VarG2.b();
        fg5 fg5Var2 = new fg5(str, xf5Var.e);
        pu2 pu2Var2 = jz0.a;
        String strB2 = eh0Var.B(zh2VarB3, 1048576L, fg5Var2);
        str2 = xf5Var.b;
        str2.getClass();
        yu2 yu2VarG2 = gu2.g(jz0.a.c(strB2));
        eu2Var = (eu2) yu2VarG2.get("results");
        if (eu2Var != null) {
            iterableF = gu2.f(eu2Var);
        } else {
            iterableF = null;
        }
        if (iterableF == null) {
            iterableF = lq1.k;
        }
        arrayList = new ArrayList();
        it = iterableF.iterator();
        while (it.hasNext()) {
            a65Var2 = jz0.b(gu2.g((eu2) it.next()), zh2VarB, str2);
            if (a65Var2 instanceof a65) {
                a65Var2 = null;
            }
            t7Var = (t7) a65Var2;
            if (t7Var != null) {
                arrayList.add(t7Var);
            }
        }
        hashSet = new HashSet();
        arrayList2 = new ArrayList();
        while (r1.hasNext()) {
            if (hashSet.add(((t7) obj2).b)) {
                arrayList2.add(obj2);
            }
        }
        List listE2 = is0.e1(arrayList2, 25);
        eu2Var2 = (eu2) yu2VarG2.get("has_next_page");
        if (eu2Var2 != null) {
            zO = qp2.o(gu2.c(gu2.h(eu2Var2)), Boolean.TRUE);
        } else {
            zO = false;
        }
        a65Var = new kz0(listE2, zO);
        thA = b65.a(a65Var);
        if (thA == null) {
            return (kz0) a65Var;
        }
        throw new IOException("Connector returned invalid JSON.", thA);
    }
}
