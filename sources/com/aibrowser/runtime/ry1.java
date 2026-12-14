package com.aibrowser.runtime;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class ry1 implements mr0 {
    public final File a;
    public final js5 b;
    public final ai c;
    public final AtomicBoolean d;
    public final bv3 e;

    public ry1(File file, js5 js5Var, ai aiVar) {
        js5Var.getClass();
        this.a = file;
        this.b = js5Var;
        this.c = aiVar;
        this.d = new AtomicBoolean(false);
        this.e = new bv3();
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0069 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x006b  */
    /* JADX WARN: Code duplicated, block: B:34:0x006f A[Catch: all -> 0x0070, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0070, blocks: (B:34:0x006f, B:43:0x0080, B:42:0x007d, B:39:0x0078), top: B:50:0x0020, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [com.aibrowser.runtime.ry1] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v12, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.aibrowser.runtime.x51] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v6, types: [boolean] */
    public final Object a(x51 x51Var, h11 h11Var) throws Throwable {
        py1 py1Var;
        ?? G;
        Throwable th;
        ny1 ny1Var;
        ?? r5;
        if (h11Var instanceof py1) {
            py1Var = (py1) h11Var;
            int i = py1Var.o;
            if ((i & Integer.MIN_VALUE) != 0) {
                py1Var.o = i - Integer.MIN_VALUE;
            } else {
                py1Var = new py1(this, h11Var);
            }
        } else {
            py1Var = new py1(this, h11Var);
        }
        Object obj = py1Var.m;
        int i2 = py1Var.o;
        bv3 bv3Var = this.e;
        try {
            if (i2 != 0) {
                if (i2 != 1) {
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                this = py1Var.k;
                ny1Var = py1Var.l;
                try {
                    et2.M(obj);
                    r5 = this;
                    try {
                        ny1Var.close();
                        th = null;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                    if (th == null) {
                        throw th;
                    }
                    if (r5 != 0) {
                        bv3Var.b(null);
                    }
                    return obj;
                } catch (Throwable th3) {
                    th = th3;
                    try {
                        ny1Var.close();
                    } catch (Throwable th4) {
                        oh8.a(th, th4);
                    }
                    throw th;
                }
            }
            et2.M(obj);
            if (this.d.get()) {
                lw.r("StorageConnection has already been disposed.");
                return null;
            }
            G = bv3Var.g();
            try {
                ny1 ny1Var2 = new ny1(this.a);
                try {
                    Boolean boolValueOf = Boolean.valueOf((boolean) G);
                    py1Var.l = ny1Var2;
                    py1Var.k = G;
                    py1Var.o = 1;
                    Object objF = x51Var.f(ny1Var2, boolValueOf, py1Var);
                    e31 e31Var = e31.k;
                    if (objF == e31Var) {
                        return e31Var;
                    }
                    obj = objF;
                    r5 = G == true ? 1 : 0;
                    ny1Var = ny1Var2;
                    ny1Var.close();
                    th = null;
                    if (th == null) {
                        throw th;
                    }
                    if (r5 != 0) {
                        bv3Var.b(null);
                    }
                    return obj;
                } catch (Throwable th5) {
                    th = th5;
                    this = G == true ? 1 : 0;
                    ny1Var = ny1Var2;
                    ny1Var.close();
                    throw th;
                }
            } catch (Throwable th6) {
                th = th6;
                if (G != 0) {
                    bv3Var.b(null);
                }
                throw th;
            }
        } catch (Throwable th7) {
            th = th7;
            G = this;
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00bc A[Catch: all -> 0x00f4, IOException -> 0x00f6, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x00f4, blocks: (B:42:0x00bc, B:44:0x00c2, B:46:0x00d5, B:47:0x00f3, B:54:0x00ff, B:66:0x0116, B:68:0x011c, B:69:0x011f, B:61:0x010e, B:60:0x010b), top: B:78:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x00ff A[Catch: all -> 0x00f4, IOException -> 0x00f6, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x00f4, blocks: (B:42:0x00bc, B:44:0x00c2, B:46:0x00d5, B:47:0x00f3, B:54:0x00ff, B:66:0x0116, B:68:0x011c, B:69:0x011f, B:61:0x010e, B:60:0x010b), top: B:78:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x00c2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v2, types: [com.aibrowser.runtime.o82] */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v2, types: [com.aibrowser.runtime.g11, com.aibrowser.runtime.qy1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v3, types: [com.aibrowser.runtime.yu3] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9, types: [com.aibrowser.runtime.yu3] */
    /* JADX WARN: Type inference failed for: r9v27 */
    /* JADX WARN: Type inference failed for: r9v28 */
    /* JADX WARN: Type inference failed for: r9v6, types: [com.aibrowser.runtime.bv3, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final Object b(n61 n61Var, h11 h11Var) throws Throwable {
        ?? qy1Var;
        ?? r11;
        ?? r10;
        ?? r9;
        File file;
        xy1 xy1Var;
        Throwable th;
        xy1 xy1Var2;
        ?? r1;
        File file2;
        if (h11Var instanceof qy1) {
            qy1 qy1Var2 = (qy1) h11Var;
            int i = qy1Var2.p;
            if ((i & Integer.MIN_VALUE) != 0) {
                qy1Var2.p = i - Integer.MIN_VALUE;
                qy1Var = qy1Var2;
            } else {
                qy1Var = new qy1(this, h11Var);
            }
        } else {
            qy1Var = new qy1(this, h11Var);
        }
        Object obj = qy1Var.n;
        int i2 = qy1Var.p;
        File file3 = this.a;
        e31 e31Var = e31.k;
        try {
            try {
                try {
                    try {
                        try {
                            if (i2 == 0) {
                                et2.M(obj);
                                if (this.d.get()) {
                                    lw.r("StorageConnection has already been disposed.");
                                    return null;
                                }
                                File parentFile = file3.getCanonicalFile().getParentFile();
                                if (parentFile != null) {
                                    parentFile.mkdirs();
                                    if (!parentFile.isDirectory()) {
                                        zu3.w("Unable to create parent directories of ", file3);
                                        return null;
                                    }
                                }
                                qy1Var.k = n61Var;
                                ?? r12 = this.e;
                                qy1Var.l = r12;
                                qy1Var.p = 1;
                                Object objA = r12.a(qy1Var);
                                r9 = r12;
                                r10 = n61Var;
                                if (objA != e31Var) {
                                }
                                return e31Var;
                            }
                            if (i2 != 1) {
                                if (i2 != 2) {
                                    lw.r("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                xy1Var2 = qy1Var.m;
                                File file4 = (File) qy1Var.l;
                                yu3 yu3Var = (yu3) qy1Var.k;
                                try {
                                    et2.M(obj);
                                    r1 = yu3Var;
                                    file2 = file4;
                                    try {
                                        xy1Var2.close();
                                        th = null;
                                    } catch (Throwable th2) {
                                        th = th2;
                                    }
                                    if (th == null) {
                                        throw th;
                                    }
                                    if (file2.exists()) {
                                        try {
                                            Files.move(file2.toPath(), file3.toPath(), StandardCopyOption.REPLACE_EXISTING);
                                        } catch (IOException unused) {
                                            throw new IOException("Unable to rename " + file2 + " to " + file3 + ". This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file.");
                                        }
                                    }
                                    r1.b(null);
                                    return nm6.a;
                                } catch (Throwable th3) {
                                    th = th3;
                                    try {
                                        xy1Var2.close();
                                    } catch (Throwable th4) {
                                        oh8.a(th, th4);
                                    }
                                    throw th;
                                }
                            }
                            yu3 yu3Var2 = (yu3) qy1Var.l;
                            o82 o82Var = (o82) qy1Var.k;
                            et2.M(obj);
                            r9 = yu3Var2;
                            r10 = o82Var;
                            qy1Var.k = r9;
                            qy1Var.l = file;
                            qy1Var.m = xy1Var;
                            qy1Var.p = 2;
                            if (r10.invoke(xy1Var, qy1Var) != e31Var) {
                                r1 = r9;
                                file2 = file;
                                xy1Var2 = xy1Var;
                                xy1Var2.close();
                                th = null;
                                if (th == null) {
                                    throw th;
                                }
                                if (file2.exists()) {
                                    Files.move(file2.toPath(), file3.toPath(), StandardCopyOption.REPLACE_EXISTING);
                                }
                                r1.b(null);
                                return nm6.a;
                            }
                            return e31Var;
                        } catch (Throwable th5) {
                            th = th5;
                            xy1Var2 = xy1Var;
                            xy1Var2.close();
                            throw th;
                        }
                        xy1Var = new xy1(file);
                    } catch (IOException e) {
                        e = e;
                        r11 = file;
                        if (!r11.exists()) {
                            throw e;
                        }
                        r11.delete();
                        throw e;
                    }
                    file = new File(file3.getAbsolutePath() + ".tmp");
                } catch (Throwable th6) {
                    qy1Var = r9;
                    th = th6;
                    qy1Var.b(null);
                    throw th;
                }
            } catch (Throwable th7) {
                th = th7;
            }
        } catch (IOException e2) {
            e = e2;
            r11 = n61Var;
        }
    }

    @Override // com.aibrowser.runtime.mr0
    public final void close() {
        this.d.set(true);
        this.c.a();
    }
}
