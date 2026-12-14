package com.aibrowser.runtime;

import android.content.Context;
import com.google.ai.edge.litertlm.Backend;
import com.google.ai.edge.litertlm.Contents;
import com.google.ai.edge.litertlm.ConversationConfig;
import com.google.ai.edge.litertlm.Engine;
import com.google.ai.edge.litertlm.EngineConfig;
import com.google.ai.edge.litertlm.Message;
import com.google.ai.edge.litertlm.SamplerConfig;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class m44 implements r9 {
    public final Context a;
    public final bv3 b;
    public final bv3 c;
    public final xy5 d;
    public final oz5 e;
    public Engine f;
    public final l9 g;
    public final mz4 h;

    public m44(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.a = applicationContext;
        this.b = new bv3();
        this.c = new bv3();
        xy5 xy5VarM = rl3.m(w9.a);
        this.d = xy5VarM;
        this.e = new oz5((Object) new p73(this, (byte) 11), (Object) new File(applicationContext.getFilesDir(), "ai-models"), (Object) hw2.w("SmolLM2_135M_Instruct.litertlm"), (byte) 16);
        this.g = new l9();
        this.h = qp2.q(xy5VarM);
    }

    public static ConversationConfig a(List list) throws IOException {
        int iNextIndex;
        t9 t9Var;
        Message messageUser;
        ListIterator listIterator = list.listIterator(list.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                iNextIndex = -1;
                break;
            }
            if (((j9) listIterator.previous()).a == t9.l) {
                iNextIndex = listIterator.nextIndex();
                break;
            }
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            t9Var = t9.k;
            if (!zHasNext) {
                break;
            }
            Object next = it.next();
            if (((j9) next).a == t9Var) {
                arrayList.add(next);
            }
        }
        String strL0 = is0.L0(arrayList, "\n\n", null, null, j44.r, 30);
        List listSubList = list.subList(0, iNextIndex);
        ArrayList<j9> arrayList2 = new ArrayList();
        for (Object obj : listSubList) {
            if (((j9) obj).a != t9Var) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(js0.p0(arrayList2, 10));
        for (j9 j9Var : arrayList2) {
            t9 t9Var2 = j9Var.a;
            String str = j9Var.b;
            int iOrdinal = t9Var2.ordinal();
            if (iOrdinal == 0) {
                lw.r("System messages are handled separately.");
                return null;
            }
            if (iOrdinal == 1) {
                messageUser = Message.INSTANCE.user(str);
            } else {
                if (iOrdinal != 2) {
                    bv1.p();
                    return null;
                }
                messageUser = Message.INSTANCE.model(str);
            }
            arrayList3.add(messageUser);
        }
        return new ConversationConfig(Contents.INSTANCE.of(strL0), arrayList3, null, new SamplerConfig(4, 0.7d, 0.1d, 42), false, null, null, null, false, 192, null, false, 3572, null);
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:52:0x0111 A[Catch: all -> 0x004c, TryCatch #4 {all -> 0x004c, blocks: (B:50:0x010b, B:52:0x0111, B:53:0x0114, B:21:0x0048, B:39:0x0096, B:35:0x0078), top: B:85:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0125 A[Catch: all -> 0x014a, TryCatch #2 {all -> 0x014a, blocks: (B:58:0x011f, B:60:0x0125, B:62:0x012d, B:69:0x0140, B:72:0x014c, B:57:0x011a, B:30:0x0068, B:34:0x0070), top: B:81:0x0068 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x012d A[Catch: all -> 0x014a, TryCatch #2 {all -> 0x014a, blocks: (B:58:0x011f, B:60:0x0125, B:62:0x012d, B:69:0x0140, B:72:0x014c, B:57:0x011a, B:30:0x0068, B:34:0x0070), top: B:81:0x0068 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0139  */
    /* JADX WARN: Code duplicated, block: B:65:0x013a  */
    /* JADX WARN: Code duplicated, block: B:67:0x013d  */
    /* JADX WARN: Code duplicated, block: B:68:0x013e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9, types: [com.aibrowser.runtime.yu3] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [com.aibrowser.runtime.yu3] */
    /* JADX WARN: Type inference failed for: r5v4, types: [com.aibrowser.runtime.yu3] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [com.aibrowser.runtime.yu3] */
    /* JADX WARN: Type inference failed for: r5v7, types: [com.aibrowser.runtime.yu3] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    public final Object b(h11 h11Var) {
        k44 k44Var;
        ?? r5;
        Object a65Var;
        Throwable thA;
        String message;
        String strJ0;
        m44 m44Var;
        ?? r6;
        Engine engine;
        ?? r2;
        Engine engine2;
        za1 za1Var;
        sk skVar;
        ?? r3;
        Engine engine3;
        Object a65Var2;
        Engine engine4;
        ?? r4;
        if (h11Var instanceof k44) {
            k44Var = (k44) h11Var;
            int i = k44Var.p;
            if ((i & Integer.MIN_VALUE) != 0) {
                k44Var.p = i - Integer.MIN_VALUE;
            } else {
                k44Var = new k44(this, h11Var);
            }
        } else {
            k44Var = new k44(this, h11Var);
        }
        Object objO0 = k44Var.n;
        int i2 = k44Var.p;
        ?? r7 = 1;
        xy5 xy5Var = this.d;
        nm6 nm6Var = nm6.a;
        int i3 = 2;
        Integer num = null;
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        e31 e31Var = e31.k;
        try {
            try {
                if (i2 == 0) {
                    et2.M(objO0);
                    bv3 bv3Var = this.b;
                    k44Var.k = bv3Var;
                    k44Var.p = 1;
                    if (bv3Var.a(k44Var) != e31Var) {
                        r5 = bv3Var;
                    }
                    return e31Var;
                }
                if (i2 == 1) {
                    yu3 yu3Var = k44Var.k;
                    et2.M(objO0);
                    r5 = yu3Var;
                } else {
                    if (i2 != 2) {
                        if (i2 != 3) {
                            lw.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        engine2 = k44Var.m;
                        r2 = k44Var.k;
                        try {
                            et2.M(objO0);
                            r3 = r2;
                            engine3 = engine2;
                            a65Var2 = nm6Var;
                            r4 = r3;
                            engine4 = engine3;
                        } catch (Throwable th) {
                            th = th;
                            try {
                                a65Var2 = new a65(th);
                                r4 = r2;
                                engine4 = engine2;
                            } catch (Throwable th2) {
                                th = th2;
                                r7 = r2;
                                a65Var = new a65(th);
                                r5 = r7;
                            }
                        }
                        r7 = r4;
                        if (b65.a(a65Var2) != null) {
                            engine4.close();
                        }
                        et2.M(a65Var2);
                        a65Var = engine4;
                        r5 = r7;
                        thA = b65.a(a65Var);
                        if (thA != null) {
                            message = thA.getMessage();
                            if (message != null) {
                                strJ0 = j06.J0(300, message);
                                if (j06.o0(strJ0)) {
                                    strJ0 = null;
                                }
                                if (strJ0 == null) {
                                    strJ0 = "The bundled AI model could not be loaded on this device.";
                                }
                            } else {
                                strJ0 = "The bundled AI model could not be loaded on this device.";
                            }
                            u9 u9Var = new u9(strJ0);
                            xy5Var.getClass();
                            xy5Var.j(null, u9Var);
                        }
                        et2.M(a65Var);
                        this.f = (Engine) a65Var;
                        x9 x9Var = x9.a;
                        xy5Var.getClass();
                        xy5Var.j(null, x9Var);
                        r5.b(null);
                        return nm6Var;
                    }
                    m44Var = k44Var.l;
                    yu3 yu3Var2 = k44Var.k;
                    et2.M(objO0);
                    r6 = yu3Var2;
                    String absolutePath = ((File) objO0).getAbsolutePath();
                    absolutePath.getClass();
                    m44Var.getClass();
                    engine = new Engine(new EngineConfig(absolutePath, new Backend.CPU(new Integer(et2.o(Runtime.getRuntime().availableProcessors(), 2, 4)), num, i3, z3 ? 1 : 0), null, null, new Integer(1280), null, new File(m44Var.a.getCacheDir(), "litert-lm").getAbsolutePath(), 44, null));
                    try {
                        za1Var = ui1.a;
                        skVar = new sk((byte) 7, z2 ? 1 : 0, engine);
                        k44Var.k = r6;
                        k44Var.l = null;
                        k44Var.m = engine;
                        k44Var.p = 3;
                        if (qp2.o0(za1Var, skVar, k44Var) != e31Var) {
                            r3 = r6;
                            engine3 = engine;
                            a65Var2 = nm6Var;
                            r4 = r3;
                            engine4 = engine3;
                            r7 = r4;
                            if (b65.a(a65Var2) != null) {
                                engine4.close();
                            }
                            et2.M(a65Var2);
                            a65Var = engine4;
                            r5 = r7;
                            thA = b65.a(a65Var);
                            if (thA != null) {
                                message = thA.getMessage();
                                if (message != null) {
                                    strJ0 = j06.J0(300, message);
                                    if (j06.o0(strJ0)) {
                                        strJ0 = null;
                                    }
                                    if (strJ0 == null) {
                                        strJ0 = "The bundled AI model could not be loaded on this device.";
                                    }
                                } else {
                                    strJ0 = "The bundled AI model could not be loaded on this device.";
                                }
                                u9 u9Var2 = new u9(strJ0);
                                xy5Var.getClass();
                                xy5Var.j(null, u9Var2);
                            }
                            et2.M(a65Var);
                            this.f = (Engine) a65Var;
                            x9 x9Var2 = x9.a;
                            xy5Var.getClass();
                            xy5Var.j(null, x9Var2);
                            r5.b(null);
                            return nm6Var;
                        }
                        return e31Var;
                    } catch (Throwable th3) {
                        th = th3;
                        r2 = r6;
                        engine2 = engine;
                        a65Var2 = new a65(th);
                        r4 = r2;
                        engine4 = engine2;
                    }
                }
                if (this.f != null) {
                    r5.b(null);
                    return nm6Var;
                }
                v9 v9Var = v9.a;
                xy5Var.getClass();
                xy5Var.j(null, v9Var);
                oz5 oz5Var = this.e;
                k44Var.k = r5;
                k44Var.l = this;
                k44Var.p = 2;
                oz5Var.getClass();
                za1 za1Var2 = ui1.a;
                objO0 = qp2.o0(qa1.m, new tu((byte) 10, z ? 1 : 0, oz5Var), k44Var);
                if (objO0 != e31Var) {
                    m44Var = this;
                    r6 = r5;
                    String absolutePath2 = ((File) objO0).getAbsolutePath();
                    absolutePath2.getClass();
                    m44Var.getClass();
                    engine = new Engine(new EngineConfig(absolutePath2, new Backend.CPU(new Integer(et2.o(Runtime.getRuntime().availableProcessors(), 2, 4)), num, i3, z3 ? 1 : 0), null, null, new Integer(1280), null, new File(m44Var.a.getCacheDir(), "litert-lm").getAbsolutePath(), 44, null));
                    za1Var = ui1.a;
                    skVar = new sk((byte) 7, z2 ? 1 : 0, engine);
                    k44Var.k = r6;
                    k44Var.l = null;
                    k44Var.m = engine;
                    k44Var.p = 3;
                    if (qp2.o0(za1Var, skVar, k44Var) != e31Var) {
                        r3 = r6;
                        engine3 = engine;
                        a65Var2 = nm6Var;
                        r4 = r3;
                        engine4 = engine3;
                        r7 = r4;
                        if (b65.a(a65Var2) != null) {
                            engine4.close();
                        }
                        et2.M(a65Var2);
                        a65Var = engine4;
                        r5 = r7;
                        thA = b65.a(a65Var);
                        if (thA != null) {
                            message = thA.getMessage();
                            if (message != null) {
                                strJ0 = j06.J0(300, message);
                                if (j06.o0(strJ0)) {
                                    strJ0 = null;
                                }
                                if (strJ0 == null) {
                                    strJ0 = "The bundled AI model could not be loaded on this device.";
                                }
                            } else {
                                strJ0 = "The bundled AI model could not be loaded on this device.";
                            }
                            u9 u9Var3 = new u9(strJ0);
                            xy5Var.getClass();
                            xy5Var.j(null, u9Var3);
                        }
                        et2.M(a65Var);
                        this.f = (Engine) a65Var;
                        x9 x9Var3 = x9.a;
                        xy5Var.getClass();
                        xy5Var.j(null, x9Var3);
                        r5.b(null);
                        return nm6Var;
                    }
                }
                return e31Var;
            } catch (Throwable th4) {
                r5.b(null);
                throw th4;
            }
        } catch (Throwable th5) {
            th = th5;
        }
    }
}
