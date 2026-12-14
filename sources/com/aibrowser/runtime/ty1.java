package com.aibrowser.runtime;

import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ty1 implements Closeable {
    public static final vx2 k;
    public static final pj4 l;

    static {
        vx2 vx2Var;
        try {
            Class.forName("java.nio.file.Files");
            vx2Var = new dz3();
        } catch (ClassNotFoundException unused) {
            vx2Var = new vx2();
        }
        k = vx2Var;
        String str = pj4.l;
        String property = System.getProperty("java.io.tmpdir");
        property.getClass();
        l = zs8.F0(property);
        ClassLoader classLoader = j55.class.getClassLoader();
        classLoader.getClass();
        new j55(classLoader);
    }

    public final ky1 D(pj4 pj4Var) throws FileNotFoundException {
        pj4Var.getClass();
        ky1 ky1VarG = G(pj4Var);
        if (ky1VarG != null) {
            return ky1VarG;
        }
        bv1.r("no such file: ", pj4Var);
        return null;
    }

    public ky1 G(pj4 pj4Var) {
        pj4Var.getClass();
        File file = pj4Var.toFile();
        boolean zIsFile = file.isFile();
        boolean zIsDirectory = file.isDirectory();
        long jLastModified = file.lastModified();
        long length = file.length();
        if (!zIsFile && !zIsDirectory && jLastModified == 0 && length == 0 && !file.exists()) {
            return null;
        }
        return new ky1(zIsFile, zIsDirectory, null, Long.valueOf(length), null, Long.valueOf(jLastModified), null);
    }

    public lw2 H(pj4 pj4Var) {
        return new lw2(new RandomAccessFile(pj4Var.toFile(), "r"));
    }

    public xs5 J(pj4 pj4Var, boolean z) throws IOException {
        pj4Var.getClass();
        if (!z || !w(pj4Var)) {
            return new v74(new FileOutputStream(pj4Var.toFile(), false), new be6());
        }
        throw new IOException(pj4Var + " already exists.");
    }

    public ow5 L(pj4 pj4Var) {
        pj4Var.getClass();
        return new mm2(new FileInputStream(pj4Var.toFile()), be6.d);
    }

    public xs5 a(pj4 pj4Var) {
        pj4Var.getClass();
        return new v74(new FileOutputStream(pj4Var.toFile(), true), new be6());
    }

    public void b(pj4 pj4Var, pj4 pj4Var2) throws IOException {
        pj4Var.getClass();
        pj4Var2.getClass();
        if (pj4Var.toFile().renameTo(pj4Var2.toFile())) {
            return;
        }
        bv1.v("failed to move ", pj4Var, " to ", pj4Var2);
    }

    public final void d(pj4 pj4Var) throws IOException {
        uw uwVar = new uw();
        while (pj4Var != null && !w(pj4Var)) {
            uwVar.addFirst(pj4Var);
            pj4Var = pj4Var.c();
        }
        Iterator<E> it = uwVar.iterator();
        while (it.hasNext()) {
            j((pj4) it.next());
        }
    }

    public void j(pj4 pj4Var) throws IOException {
        pj4Var.getClass();
        throw new IOException(this + " is read-only");
    }

    public void m(pj4 pj4Var) {
        pj4Var.getClass();
        if (Thread.interrupted()) {
            throw new InterruptedIOException("interrupted");
        }
        File file = pj4Var.toFile();
        if (file.delete() || !file.exists()) {
            return;
        }
        zu3.w("failed to delete ", pj4Var);
    }

    public final void t(pj4 pj4Var) {
        pj4Var.getClass();
        m(pj4Var);
    }

    public final boolean w(pj4 pj4Var) {
        pj4Var.getClass();
        return G(pj4Var) != null;
    }

    public List x(pj4 pj4Var) throws IOException {
        File file = pj4Var.toFile();
        String[] list = file.list();
        if (list == null) {
            if (file.exists()) {
                zu3.w("failed to list ", pj4Var);
                return null;
            }
            bv1.r("no such file: ", pj4Var);
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            str.getClass();
            arrayList.add(pj4Var.e(str));
        }
        ms0.q0(arrayList);
        return arrayList;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }
}
