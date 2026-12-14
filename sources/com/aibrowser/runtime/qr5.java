package com.aibrowser.runtime;

import android.content.Context;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.libraries.vision.visionkit.pipeline.AndroidAssetUtil;
import com.google.android.libraries.vision.visionkit.pipeline.alt.PipelineException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class qr5 {
    public boolean a;
    public boolean b;
    public final Object c;
    public final Object d;
    public Object e;

    public qr5(vm vmVar, boolean z, o oVar, on onVar, boolean z2) {
        oVar.getClass();
        this.c = vmVar;
        this.a = z;
        this.d = oVar;
        this.e = onVar;
        this.b = z2;
    }

    public static void a(Object obj, ArrayList arrayList, m mVar) {
        arrayList.add(obj);
        Iterable iterable = (Iterable) mVar.A(obj);
        if (iterable != null) {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                a(it.next(), arrayList, mVar);
            }
        }
    }

    public static xs3 c(w43 w43Var) {
        zr5 zr5VarG;
        zr5 zr5VarG2;
        String str = os2.a;
        w43Var.getClass();
        k02 k02VarF = xc8.f(w43Var);
        if (k02VarF == null || (zr5VarG = xc8.N(k02VarF)) == null) {
            zr5VarG = xc8.g(w43Var);
            zr5VarG.getClass();
        }
        tu1 tu1Var = lk6.a;
        pq0 pq0VarA = zr5VarG.o0().A();
        uq3 uq3Var = pq0VarA instanceof uq3 ? (uq3) pq0VarA : null;
        if (os2.k.containsKey(uq3Var != null ? rf1.f(uq3Var) : null)) {
            return xs3.k;
        }
        k02 k02VarF2 = xc8.f(w43Var);
        if (k02VarF2 == null || (zr5VarG2 = xc8.Y(k02VarF2)) == null) {
            zr5VarG2 = xc8.g(w43Var);
            zr5VarG2.getClass();
        }
        pq0 pq0VarA2 = zr5VarG2.o0().A();
        uq3 uq3Var2 = pq0VarA2 instanceof uq3 ? (uq3) pq0VarA2 : null;
        if (os2.j.containsKey(uq3Var2 != null ? rf1.f(uq3Var2) : null)) {
            return xs3.l;
        }
        return null;
    }

    public static e14 d(w43 w43Var) {
        zr5 zr5VarG;
        zr5 zr5VarG2;
        w43Var.getClass();
        k02 k02VarF = xc8.f(w43Var);
        if (k02VarF == null || (zr5VarG = xc8.N(k02VarF)) == null) {
            zr5VarG = xc8.g(w43Var);
            zr5VarG.getClass();
        }
        if (xc8.F(zr5VarG)) {
            return e14.l;
        }
        k02 k02VarF2 = xc8.f(w43Var);
        if (k02VarF2 == null || (zr5VarG2 = xc8.Y(k02VarF2)) == null) {
            zr5VarG2 = xc8.g(w43Var);
            zr5VarG2.getClass();
        }
        if (xc8.F(zr5VarG2)) {
            return null;
        }
        return e14.m;
    }

    public vx6 b(vj6 vj6Var) {
        List list;
        e14 e14Var;
        vj6Var.getClass();
        if (!(vj6Var instanceof g93)) {
            return null;
        }
        List upperBounds = ((tj6) vj6Var).getUpperBounds();
        upperBounds.getClass();
        if (upperBounds.isEmpty()) {
            return null;
        }
        Iterator it = upperBounds.iterator();
        while (it.hasNext()) {
            if (!xc8.B((w43) it.next())) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : upperBounds) {
                    if (d((w43) obj) != null) {
                        arrayList.add(obj);
                    }
                }
                b73 b73VarT = hw2.t(fc3.l, new b2(upperBounds, this));
                boolean zIsEmpty = arrayList.isEmpty();
                e14 e14Var2 = e14.k;
                if (!zIsEmpty) {
                    if (!arrayList.isEmpty()) {
                        Iterator it2 = arrayList.iterator();
                        if (it2.hasNext()) {
                            ((w43) it2.next()).getClass();
                            list = upperBounds;
                        }
                    }
                    return new vx6(e14Var2, false);
                }
                if (((List) b73VarT.getValue()).isEmpty()) {
                    return null;
                }
                List list2 = (List) b73VarT.getValue();
                if (list2 == null || !list2.isEmpty()) {
                    Iterator it3 = list2.iterator();
                    if (it3.hasNext()) {
                        ((w43) it3.next()).getClass();
                        list = (List) b73VarT.getValue();
                    }
                }
                return new vx6(e14Var2, true);
                if (list != null && list.isEmpty()) {
                    e14Var = e14.l;
                    break;
                }
                Iterator it4 = list.iterator();
                while (true) {
                    if (!it4.hasNext()) {
                        e14Var = e14.l;
                        break;
                    }
                    if (!xc8.H((w43) it4.next())) {
                        e14Var = e14.m;
                        break;
                    }
                }
                return new vx6(e14Var, list != upperBounds);
            }
        }
        return null;
    }

    public ArrayList e(w43 w43Var) {
        o oVar = (o) this.d;
        vs2 vs2Var = (vs2) ((b73) oVar.n).getValue();
        qn qnVar = ((is2) oVar.l).j;
        w43Var.getClass();
        c2 c2Var = new c2(w43Var, qn.b(qnVar, vs2Var, ((s43) w43Var).getAnnotations()), null);
        m mVar = new m(this, (byte) 3);
        ArrayList arrayList = new ArrayList(1);
        a(c2Var, arrayList, mVar);
        return arrayList;
    }

    public r67 f() {
        z87 z87Var = (z87) this.d;
        boolean z = this.a;
        rb7 rb7Var = rb7.k;
        if (z) {
            return new r67(0, rb7Var);
        }
        na7 na7Var = (na7) this.e;
        if (na7Var == null) {
            if (!AndroidAssetUtil.a((Context) this.c)) {
                Log.d("PipelineManager", "Failed to initiate native asset manager.");
            }
            String str = z87Var.a;
            String str2 = z87Var.b;
            String str3 = z87Var.c;
            boolean z2 = z87Var.d;
            j77 j77VarP = m77.p();
            int i = 4;
            char c = z2 ? (char) 4 : (char) 0;
            p87 p87VarO = r87.o();
            t67 t67VarO = x67.o();
            t67VarO.e();
            x67.p((x67) t67VarO.l, str2);
            t67VarO.e();
            x67.q((x67) t67VarO.l, str);
            t67VarO.e();
            x67.r((x67) t67VarO.l);
            t67VarO.e();
            x67.t((x67) t67VarO.l);
            if (!str3.isEmpty()) {
                yd7 yd7VarO = zd7.o();
                ae7 ae7VarO = ce7.o();
                ae7VarO.e();
                ((ce7) ae7VarO.l).zbe = str3;
                yd7VarO.e();
                zd7.p((zd7) yd7VarO.l, (ce7) ae7VarO.a());
                t67VarO.e();
                x67.s((x67) t67VarO.l, (zd7) yd7VarO.a());
            }
            p87VarO.e();
            r87.p((r87) p87VarO.l, (x67) t67VarO.a());
            if (c == 0) {
                i = 1;
            } else if (c == 1) {
                i = 2;
            } else if (c == 2) {
                i = 3;
            } else if (c != 3) {
                i = c != 4 ? 0 : 5;
            }
            z77 z77VarO = b87.o();
            z77VarO.e();
            b87.p((b87) z77VarO.l, i);
            p87VarO.e();
            r87.r((r87) p87VarO.l, (b87) z77VarO.a());
            fb7 fb7VarO = hb7.o();
            fb7VarO.e();
            hb7.p((hb7) fb7VarO.l);
            p87VarO.e();
            r87.q((r87) p87VarO.l, (hb7) fb7VarO.a());
            j77VarP.e();
            m77.r((m77) j77VarP.l, (r87) p87VarO.a());
            t97 t97VarO = u97.o();
            t97VarO.e();
            u97.p((u97) t97VarO.l);
            j77VarP.e();
            m77.q((m77) j77VarP.l, (u97) t97VarO.a());
            na7Var = new na7((m77) j77VarP.a());
            this.e = na7Var;
        }
        try {
            c17 c17Var = na7Var.b;
            long j = na7Var.c;
            if (j == 0) {
                throw new PipelineException(9, "Pipeline has been closed or was not initialized");
            }
            try {
                c17Var.start(j);
                c17Var.waitUntilIdle(na7Var.c);
                this.a = true;
                return new r67(0, rb7Var);
            } catch (PipelineException e) {
                c17Var.stop(na7Var.c);
                throw e;
            }
        } catch (PipelineException e2) {
            return new r67(1, new ub7(new RemoteException("Failed to initialize detector. ".concat((String) e2.getRootCauseMessage().b()))));
        }
    }

    public qr5(Context context, z87 z87Var) {
        this.b = true;
        this.c = context;
        this.d = z87Var;
    }
}
