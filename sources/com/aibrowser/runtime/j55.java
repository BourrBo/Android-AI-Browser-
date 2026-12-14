package com.aibrowser.runtime;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.JarURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class j55 extends ty1 {
    public static final pj4 p;
    public final ClassLoader m;
    public final ty1 n;
    public final o36 o;

    static {
        String str = pj4.l;
        p = zs8.F0("/");
    }

    public j55(ClassLoader classLoader) {
        vx2 vx2Var = ty1.k;
        vx2Var.getClass();
        this.m = classLoader;
        this.n = vx2Var;
        this.o = new o36(new p73(this, (byte) 16));
    }

    @Override // com.aibrowser.runtime.ty1
    public final ky1 G(pj4 pj4Var) {
        pj4Var.getClass();
        if (!mn7.g(pj4Var)) {
            return null;
        }
        pj4 pj4Var2 = p;
        pj4Var2.getClass();
        String strS = c.a(pj4Var2, pj4Var, true).d(pj4Var2).k.s();
        for (gh4 gh4Var : (List) this.o.getValue()) {
            ky1 ky1VarG = ((ty1) gh4Var.k).G(((pj4) gh4Var.l).e(strS));
            if (ky1VarG != null) {
                return ky1VarG;
            }
        }
        return null;
    }

    @Override // com.aibrowser.runtime.ty1
    public final lw2 H(pj4 pj4Var) throws FileNotFoundException {
        if (!mn7.g(pj4Var)) {
            bv1.r("file not found: ", pj4Var);
            return null;
        }
        pj4 pj4Var2 = p;
        pj4Var2.getClass();
        String strS = c.a(pj4Var2, pj4Var, true).d(pj4Var2).k.s();
        Iterator it = ((List) this.o.getValue()).iterator();
        while (it.hasNext()) {
            gh4 gh4Var = (gh4) it.next();
            try {
                return ((ty1) gh4Var.k).H(((pj4) gh4Var.l).e(strS));
            } catch (FileNotFoundException unused) {
            }
        }
        bv1.r("file not found: ", pj4Var);
        return null;
    }

    @Override // com.aibrowser.runtime.ty1
    public final xs5 J(pj4 pj4Var, boolean z) throws IOException {
        pj4Var.getClass();
        throw new IOException(this + " is read-only");
    }

    @Override // com.aibrowser.runtime.ty1
    public final ow5 L(pj4 pj4Var) throws IOException {
        pj4Var.getClass();
        if (!mn7.g(pj4Var)) {
            bv1.r("file not found: ", pj4Var);
            return null;
        }
        pj4 pj4Var2 = p;
        pj4Var2.getClass();
        URL resource = this.m.getResource(c.a(pj4Var2, pj4Var, false).d(pj4Var2).k.s());
        if (resource == null) {
            bv1.r("file not found: ", pj4Var);
            return null;
        }
        URLConnection uRLConnectionOpenConnection = resource.openConnection();
        if (uRLConnectionOpenConnection instanceof JarURLConnection) {
            ((JarURLConnection) uRLConnectionOpenConnection).setUseCaches(false);
        }
        InputStream inputStream = uRLConnectionOpenConnection.getInputStream();
        inputStream.getClass();
        return ls8.a(inputStream);
    }

    @Override // com.aibrowser.runtime.ty1
    public final xs5 a(pj4 pj4Var) throws IOException {
        pj4Var.getClass();
        throw new IOException(this + " is read-only");
    }

    @Override // com.aibrowser.runtime.ty1
    public final void b(pj4 pj4Var, pj4 pj4Var2) throws IOException {
        pj4Var.getClass();
        pj4Var2.getClass();
        throw new IOException(this + " is read-only");
    }

    @Override // com.aibrowser.runtime.ty1
    public final void m(pj4 pj4Var) throws IOException {
        pj4Var.getClass();
        throw new IOException(this + " is read-only");
    }

    @Override // com.aibrowser.runtime.ty1
    public final List x(pj4 pj4Var) throws FileNotFoundException {
        pj4 pj4Var2 = p;
        pj4Var2.getClass();
        String strS = c.a(pj4Var2, pj4Var, true).d(pj4Var2).k.s();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        boolean z = false;
        for (gh4 gh4Var : (List) this.o.getValue()) {
            ty1 ty1Var = (ty1) gh4Var.k;
            pj4 pj4Var3 = (pj4) gh4Var.l;
            try {
                List listX = ty1Var.x(pj4Var3.e(strS));
                ArrayList<pj4> arrayList = new ArrayList();
                for (Object obj : listX) {
                    if (mn7.g((pj4) obj)) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(js0.p0(arrayList, 10));
                for (pj4 pj4Var4 : arrayList) {
                    pj4Var4.getClass();
                    String strReplace = j06.w0(pj4Var3.k.s(), pj4Var4.k.s()).replace('\\', '/');
                    strReplace.getClass();
                    arrayList2.add(pj4Var2.e(strReplace));
                }
                ns0.s0(linkedHashSet, arrayList2);
                z = true;
            } catch (IOException unused) {
            }
        }
        if (z) {
            return is0.j1(linkedHashSet);
        }
        bv1.r("file not found: ", pj4Var);
        return null;
    }
}
