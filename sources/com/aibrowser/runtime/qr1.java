package com.aibrowser.runtime;

import android.net.Uri;
import android.os.ParcelFileDescriptor;
import com.aibrowser.core.database.AiBrowserDatabase;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class qr1 extends x26 implements o82 {
    public jq4 k;
    public qq4 l;
    public nj5 m;
    public kg5 n;
    public Object o;
    public Throwable p;
    public byte q;
    public /* synthetic */ Object r;
    public final /* synthetic */ rr1 s;
    public final /* synthetic */ Uri t;
    public final /* synthetic */ char[] u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qr1(Uri uri, g11 g11Var, rr1 rr1Var, char[] cArr) {
        super(2, g11Var);
        this.s = rr1Var;
        this.t = uri;
        this.u = cArr;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        qr1 qr1Var = new qr1(this.t, g11Var, this.s, this.u);
        qr1Var.r = obj;
        return qr1Var;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        return ((qr1) create((d31) obj, (g11) obj2)).invokeSuspend(nm6.a);
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0215 A[PHI: r2 r9 r10
  0x0215: PHI (r2v26 com.aibrowser.runtime.qq4) = (r2v23 com.aibrowser.runtime.qq4), (r2v28 com.aibrowser.runtime.qq4) binds: [B:102:0x0211, B:33:0x009c] A[DONT_GENERATE, DONT_INLINE]
  0x0215: PHI (r9v13 com.aibrowser.runtime.jq4) = (r9v11 com.aibrowser.runtime.jq4), (r9v15 com.aibrowser.runtime.jq4) binds: [B:102:0x0211, B:33:0x009c] A[DONT_GENERATE, DONT_INLINE]
  0x0215: PHI (r10v18 java.lang.Object) = (r10v17 java.lang.Object), (r10v22 java.lang.Object) binds: [B:102:0x0211, B:33:0x009c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:107:0x0230  */
    /* JADX WARN: Code duplicated, block: B:112:0x0254  */
    /* JADX WARN: Code duplicated, block: B:115:0x0278  */
    /* JADX WARN: Code duplicated, block: B:116:0x027a A[Catch: all -> 0x0074, PHI: r2 r3 r9 r10 r11
  0x027a: PHI (r2v38 com.aibrowser.runtime.rr1) = (r2v33 com.aibrowser.runtime.rr1), (r2v44 com.aibrowser.runtime.rr1) binds: [B:114:0x0276, B:25:0x006f] A[DONT_GENERATE, DONT_INLINE]
  0x027a: PHI (r3v14 ??) = (r3v22 ??), (r3v23 ??) binds: [B:114:0x0276, B:25:0x006f] A[DONT_GENERATE, DONT_INLINE]
  0x027a: PHI (r9v21 com.aibrowser.runtime.nj5) = (r9v19 com.aibrowser.runtime.nj5), (r9v23 com.aibrowser.runtime.nj5) binds: [B:114:0x0276, B:25:0x006f] A[DONT_GENERATE, DONT_INLINE]
  0x027a: PHI (r10v28 com.aibrowser.runtime.qq4) = (r10v26 com.aibrowser.runtime.qq4), (r10v29 com.aibrowser.runtime.qq4) binds: [B:114:0x0276, B:25:0x006f] A[DONT_GENERATE, DONT_INLINE]
  0x027a: PHI (r11v32 com.aibrowser.runtime.jq4) = (r11v30 com.aibrowser.runtime.jq4), (r11v36 com.aibrowser.runtime.jq4) binds: [B:114:0x0276, B:25:0x006f] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #1 {all -> 0x0074, blocks: (B:25:0x006f, B:116:0x027a, B:30:0x008a, B:113:0x0259), top: B:181:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:119:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:126:0x02b5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:130:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:133:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:134:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:138:0x0308  */
    /* JADX WARN: Code duplicated, block: B:144:0x0317  */
    /* JADX WARN: Code duplicated, block: B:192:0x02b6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:210:? A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [com.aibrowser.runtime.g71] */
    /* JADX WARN: Type inference failed for: r0v42 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9, types: [com.aibrowser.runtime.kg5] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v12, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v0, types: [byte] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v4, types: [com.aibrowser.runtime.kg5] */
    /* JADX WARN: Type inference failed for: r2v40 */
    /* JADX WARN: Type inference failed for: r2v45 */
    /* JADX WARN: Type inference failed for: r2v46, types: [com.aibrowser.runtime.kg5] */
    /* JADX WARN: Type inference failed for: r2v49 */
    /* JADX WARN: Type inference failed for: r2v50 */
    /* JADX WARN: Type inference failed for: r2v52 */
    /* JADX WARN: Type inference failed for: r2v53 */
    /* JADX WARN: Type inference failed for: r2v54 */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v14, types: [com.aibrowser.runtime.kg5] */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [com.aibrowser.runtime.kg5] */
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
    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) throws IOException {
        ?? r1;
        ?? r2;
        nj5 nj5Var;
        qq4 qq4Var;
        Object a65Var;
        ?? r3;
        Throwable thA;
        ln3 ln3Var;
        ?? r0;
        Throwable th;
        hs1 hs1Var;
        ?? r4;
        rr1 rr1Var;
        ?? r5;
        ?? r6;
        Throwable thA2;
        jq4 jq4Var;
        Object objR;
        qq4 qq4Var2;
        Object objT;
        nj5 nj5Var2;
        Object objS;
        nj5 nj5Var3;
        jq4 jq4Var2;
        kg5 kg5Var;
        ln3 ln3Var2;
        qq4 qq4Var3;
        kg5 kg5Var2;
        jq4 jq4Var3;
        qq4 qq4Var4;
        nj5 nj5Var4;
        rr1 rr1Var2;
        hs1 hs1Var2;
        nj5 nj5VarA;
        g71 g71Var;
        kg5 kg5VarD;
        ?? r7;
        d31 d31Var = (d31) this.r;
        ?? r8 = this.q;
        ?? r9 = 4;
        Object a65Var2 = nm6.a;
        rr1 rr1Var3 = this.s;
        e31 e31Var = e31.k;
        try {
            try {
                switch (r8) {
                    case 0:
                        et2.M(obj);
                        m35 m35Var = rr1.i;
                        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = rr1Var3.a.getContentResolver().openFileDescriptor(this.t, "r");
                        if (parcelFileDescriptorOpenFileDescriptor == null) {
                            lw.n("The selected backup cannot be opened.");
                            return null;
                        }
                        try {
                            FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                            try {
                                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                byte[] bArr = new byte[16384];
                                while (true) {
                                    int i = fileInputStream.read(bArr);
                                    if (i < 0) {
                                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                                        byteArray.getClass();
                                        fileInputStream.close();
                                        parcelFileDescriptorOpenFileDescriptor.close();
                                        try {
                                            byte[] bArr2 = gq4.a;
                                            byte[] bArrA = gq4.a(byteArray, this.u);
                                            Arrays.fill(byteArray, 0, byteArray.length, (byte) 0);
                                            try {
                                                jq4Var = (jq4) rr1Var3.h.a(jq4.Companion.serializer(), q06.S(bArrA));
                                                Arrays.fill(bArrA, 0, bArrA.length, (byte) 0);
                                                if (jq4Var.a != 1) {
                                                    lw.n("This backup version is not supported.");
                                                    return null;
                                                }
                                                long jMillis = rr1Var3.e.millis() + 86400000;
                                                long j = jq4Var.b;
                                                xq4 xq4Var = jq4Var.c;
                                                if (0 > j || j > jMillis) {
                                                    lw.n("The backup creation time is invalid.");
                                                    return null;
                                                }
                                                String str = xq4Var.r;
                                                Set set = xq4Var.i;
                                                str.getClass();
                                                String string = j06.K0(str).toString();
                                                if (string.length() == 0) {
                                                    string = "";
                                                } else {
                                                    int length = string.length();
                                                    if (8 > length || length >= 513) {
                                                        lw.n("A custom user agent must contain between 8 and 512 characters.");
                                                        return null;
                                                    }
                                                    for (int i2 = 0; i2 < string.length(); i2++) {
                                                        if (Character.isISOControl(string.charAt(i2))) {
                                                            lw.n("A custom user agent must not contain control characters.");
                                                            return null;
                                                        }
                                                    }
                                                }
                                                if (!string.equals(xq4Var.r)) {
                                                    lw.n("Failed requirement.");
                                                    return null;
                                                }
                                                wt1 wt1Var = kg5.t;
                                                if (wt1Var == null || !wt1Var.isEmpty()) {
                                                    Iterator it = wt1Var.iterator();
                                                    do {
                                                        if (it.hasNext()) {
                                                        }
                                                    } while (!((kg5) it.next()).k.equals(xq4Var.s));
                                                    if (set.size() > 32) {
                                                        lw.n("Failed requirement.");
                                                        return null;
                                                    }
                                                    Set set2 = set;
                                                    m35 m35Var2 = rr1.i;
                                                    if (!(set2 instanceof Collection) || !set2.isEmpty()) {
                                                        Iterator it2 = set2.iterator();
                                                        while (it2.hasNext()) {
                                                            if (!m35Var2.d((CharSequence) it2.next())) {
                                                                lw.n("Failed requirement.");
                                                                return null;
                                                            }
                                                        }
                                                    }
                                                    ln3 ln3Var3 = rr1Var3.b;
                                                    this.r = d31Var;
                                                    this.k = jq4Var;
                                                    this.q = (byte) 1;
                                                    objR = y75.R(this, new r85(ln3Var3, null), (AiBrowserDatabase) ln3Var3.l);
                                                    if (objR != e31Var) {
                                                    }
                                                    return e31Var;
                                                }
                                                lw.n("Failed requirement.");
                                                return null;
                                            } catch (Throwable th2) {
                                                Arrays.fill(bArrA, 0, bArrA.length, (byte) 0);
                                                throw th2;
                                            }
                                        } catch (Throwable th3) {
                                            Arrays.fill(byteArray, 0, byteArray.length, (byte) 0);
                                            throw th3;
                                        }
                                    }
                                    if (byteArrayOutputStream.size() + i > 33554432) {
                                        throw new IllegalArgumentException("The backup archive is too large.");
                                    }
                                    byteArrayOutputStream.write(bArr, 0, i);
                                }
                                qq4Var2 = (qq4) objR;
                                mz4 mz4Var = rr1Var3.c.e;
                                hj0 hj0Var = new hj0(2, null, (byte) 4);
                                this.r = d31Var;
                                this.k = jq4Var;
                                this.l = qq4Var2;
                                this.q = (byte) 2;
                                objT = b91.t(mz4Var, hj0Var, this);
                                if (objT != e31Var) {
                                    nj5Var2 = ((kj5) objT).a;
                                    b71 b71Var = rr1Var3.d.e;
                                    this.r = d31Var;
                                    this.k = jq4Var;
                                    this.l = qq4Var2;
                                    this.m = nj5Var2;
                                    this.q = (byte) 3;
                                    objS = b91.s(b71Var, this);
                                    if (objS != e31Var) {
                                        jq4 jq4Var4 = jq4Var;
                                        qq4Var = qq4Var2;
                                        nj5Var3 = nj5Var2;
                                        jq4Var2 = jq4Var4;
                                        kg5Var = (kg5) objS;
                                        try {
                                            ln3Var2 = rr1Var3.b;
                                            qq4Var3 = jq4Var2.d;
                                            this.r = d31Var;
                                            this.k = jq4Var2;
                                            this.l = qq4Var;
                                            this.m = nj5Var3;
                                            this.n = kg5Var;
                                            this.o = rr1Var3;
                                            this.p = null;
                                            this.q = (byte) 4;
                                            if (ln3Var2.p(qq4Var3, this) != e31Var) {
                                                kg5Var2 = kg5Var;
                                                jq4Var3 = jq4Var2;
                                                qq4Var4 = qq4Var;
                                                nj5Var4 = nj5Var3;
                                                rr1Var2 = rr1Var3;
                                                hs1Var2 = rr1Var2.c;
                                                nj5VarA = bh8.a(jq4Var3.c, nj5Var4);
                                                this.r = d31Var;
                                                this.k = jq4Var3;
                                                this.l = qq4Var4;
                                                this.m = nj5Var4;
                                                this.n = kg5Var2;
                                                this.o = rr1Var2;
                                                this.p = null;
                                                this.q = (byte) 5;
                                                r9 = kg5Var2;
                                                if (hs1Var2.d(nj5VarA, this) != e31Var) {
                                                    g71Var = rr1Var2.d;
                                                    wz7 wz7Var = kg5.n;
                                                    String str2 = jq4Var3.c.s;
                                                    wz7Var.getClass();
                                                    kg5VarD = wz7.d(str2);
                                                    this.r = d31Var;
                                                    this.k = null;
                                                    this.l = qq4Var4;
                                                    this.m = nj5Var4;
                                                    this.n = r9;
                                                    this.o = null;
                                                    this.p = null;
                                                    this.q = (byte) 6;
                                                    if (g71Var.c(kg5VarD, this) != e31Var) {
                                                        r7 = r9;
                                                        nj5Var = nj5Var4;
                                                        qq4Var = qq4Var4;
                                                        a65Var = a65Var2;
                                                        r3 = r7;
                                                        thA = b65.a(a65Var);
                                                        if (thA == null) {
                                                            return a65Var2;
                                                        }
                                                        try {
                                                            ln3Var = rr1Var3.b;
                                                            this.r = null;
                                                            this.k = null;
                                                            this.l = null;
                                                            this.m = nj5Var;
                                                            this.n = r3;
                                                            this.o = rr1Var3;
                                                            this.p = thA;
                                                            this.q = (byte) 7;
                                                            if (ln3Var.p(qq4Var, this) != e31Var) {
                                                                r0 = r3;
                                                                th = thA;
                                                                hs1Var = rr1Var3.c;
                                                                this.r = null;
                                                                this.k = null;
                                                                this.l = null;
                                                                this.m = null;
                                                                this.n = r0;
                                                                this.o = rr1Var3;
                                                                this.p = th;
                                                                this.q = (byte) 8;
                                                                if (hs1Var.d(nj5Var, this) == e31Var) {
                                                                    r4 = r0;
                                                                    rr1Var = rr1Var3;
                                                                    r8 = th;
                                                                    r5 = rr1Var.d;
                                                                    this.r = null;
                                                                    this.k = null;
                                                                    this.l = null;
                                                                    this.m = null;
                                                                    this.n = null;
                                                                    this.o = r8;
                                                                    this.p = null;
                                                                    this.q = (byte) 9;
                                                                    if (r5.c(r4, this) != e31Var) {
                                                                        r6 = r8;
                                                                        thA2 = b65.a(a65Var2);
                                                                        if (thA2 != null) {
                                                                            throw r6;
                                                                        }
                                                                        r6.addSuppressed(thA2);
                                                                        throw r6;
                                                                    }
                                                                }
                                                            }
                                                        } catch (Throwable th4) {
                                                            th = th4;
                                                            r1 = thA;
                                                            a65Var2 = new a65(th);
                                                            r6 = r1;
                                                        }
                                                    }
                                                }
                                            }
                                        } catch (Throwable th5) {
                                            th = th5;
                                            nj5Var = nj5Var3;
                                            r2 = kg5Var;
                                            a65Var = new a65(th);
                                            r3 = r2;
                                        }
                                    }
                                }
                                return e31Var;
                            } catch (Throwable th6) {
                                try {
                                    throw th6;
                                } catch (Throwable th7) {
                                    t60.r(fileInputStream, th6);
                                    throw th7;
                                }
                            }
                        } catch (Throwable th8) {
                            try {
                                throw th8;
                            } catch (Throwable th9) {
                                t60.r(parcelFileDescriptorOpenFileDescriptor, th8);
                                throw th9;
                            }
                        }
                    case 1:
                        jq4 jq4Var5 = this.k;
                        et2.M(obj);
                        jq4Var = jq4Var5;
                        objR = obj;
                        qq4Var2 = (qq4) objR;
                        mz4 mz4Var2 = rr1Var3.c.e;
                        hj0 hj0Var2 = new hj0(2, null, (byte) 4);
                        this.r = d31Var;
                        this.k = jq4Var;
                        this.l = qq4Var2;
                        this.q = (byte) 2;
                        objT = b91.t(mz4Var2, hj0Var2, this);
                        if (objT != e31Var) {
                            nj5Var2 = ((kj5) objT).a;
                            b71 b71Var2 = rr1Var3.d.e;
                            this.r = d31Var;
                            this.k = jq4Var;
                            this.l = qq4Var2;
                            this.m = nj5Var2;
                            this.q = (byte) 3;
                            objS = b91.s(b71Var2, this);
                            if (objS != e31Var) {
                                jq4 jq4Var6 = jq4Var;
                                qq4Var = qq4Var2;
                                nj5Var3 = nj5Var2;
                                jq4Var2 = jq4Var6;
                                kg5Var = (kg5) objS;
                                ln3Var2 = rr1Var3.b;
                                qq4Var3 = jq4Var2.d;
                                this.r = d31Var;
                                this.k = jq4Var2;
                                this.l = qq4Var;
                                this.m = nj5Var3;
                                this.n = kg5Var;
                                this.o = rr1Var3;
                                this.p = null;
                                this.q = (byte) 4;
                                if (ln3Var2.p(qq4Var3, this) != e31Var) {
                                    kg5Var2 = kg5Var;
                                    jq4Var3 = jq4Var2;
                                    qq4Var4 = qq4Var;
                                    nj5Var4 = nj5Var3;
                                    rr1Var2 = rr1Var3;
                                    hs1Var2 = rr1Var2.c;
                                    nj5VarA = bh8.a(jq4Var3.c, nj5Var4);
                                    this.r = d31Var;
                                    this.k = jq4Var3;
                                    this.l = qq4Var4;
                                    this.m = nj5Var4;
                                    this.n = kg5Var2;
                                    this.o = rr1Var2;
                                    this.p = null;
                                    this.q = (byte) 5;
                                    r9 = kg5Var2;
                                    if (hs1Var2.d(nj5VarA, this) != e31Var) {
                                        g71Var = rr1Var2.d;
                                        wz7 wz7Var2 = kg5.n;
                                        String str3 = jq4Var3.c.s;
                                        wz7Var2.getClass();
                                        kg5VarD = wz7.d(str3);
                                        this.r = d31Var;
                                        this.k = null;
                                        this.l = qq4Var4;
                                        this.m = nj5Var4;
                                        this.n = r9;
                                        this.o = null;
                                        this.p = null;
                                        this.q = (byte) 6;
                                        if (g71Var.c(kg5VarD, this) != e31Var) {
                                            r7 = r9;
                                            nj5Var = nj5Var4;
                                            qq4Var = qq4Var4;
                                            a65Var = a65Var2;
                                            r3 = r7;
                                            thA = b65.a(a65Var);
                                            if (thA == null) {
                                                return a65Var2;
                                            }
                                            ln3Var = rr1Var3.b;
                                            this.r = null;
                                            this.k = null;
                                            this.l = null;
                                            this.m = nj5Var;
                                            this.n = r3;
                                            this.o = rr1Var3;
                                            this.p = thA;
                                            this.q = (byte) 7;
                                            if (ln3Var.p(qq4Var, this) != e31Var) {
                                                r0 = r3;
                                                th = thA;
                                                hs1Var = rr1Var3.c;
                                                this.r = null;
                                                this.k = null;
                                                this.l = null;
                                                this.m = null;
                                                this.n = r0;
                                                this.o = rr1Var3;
                                                this.p = th;
                                                this.q = (byte) 8;
                                                if (hs1Var.d(nj5Var, this) == e31Var) {
                                                    r4 = r0;
                                                    rr1Var = rr1Var3;
                                                    r8 = th;
                                                    r5 = rr1Var.d;
                                                    this.r = null;
                                                    this.k = null;
                                                    this.l = null;
                                                    this.m = null;
                                                    this.n = null;
                                                    this.o = r8;
                                                    this.p = null;
                                                    this.q = (byte) 9;
                                                    if (r5.c(r4, this) != e31Var) {
                                                        r6 = r8;
                                                        thA2 = b65.a(a65Var2);
                                                        if (thA2 != null) {
                                                            throw r6;
                                                        }
                                                        r6.addSuppressed(thA2);
                                                        throw r6;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        return e31Var;
                    case 2:
                        qq4Var2 = this.l;
                        jq4Var = this.k;
                        et2.M(obj);
                        objT = obj;
                        nj5Var2 = ((kj5) objT).a;
                        b71 b71Var3 = rr1Var3.d.e;
                        this.r = d31Var;
                        this.k = jq4Var;
                        this.l = qq4Var2;
                        this.m = nj5Var2;
                        this.q = (byte) 3;
                        objS = b91.s(b71Var3, this);
                        if (objS != e31Var) {
                            jq4 jq4Var7 = jq4Var;
                            qq4Var = qq4Var2;
                            nj5Var3 = nj5Var2;
                            jq4Var2 = jq4Var7;
                            kg5Var = (kg5) objS;
                            ln3Var2 = rr1Var3.b;
                            qq4Var3 = jq4Var2.d;
                            this.r = d31Var;
                            this.k = jq4Var2;
                            this.l = qq4Var;
                            this.m = nj5Var3;
                            this.n = kg5Var;
                            this.o = rr1Var3;
                            this.p = null;
                            this.q = (byte) 4;
                            if (ln3Var2.p(qq4Var3, this) != e31Var) {
                                kg5Var2 = kg5Var;
                                jq4Var3 = jq4Var2;
                                qq4Var4 = qq4Var;
                                nj5Var4 = nj5Var3;
                                rr1Var2 = rr1Var3;
                                hs1Var2 = rr1Var2.c;
                                nj5VarA = bh8.a(jq4Var3.c, nj5Var4);
                                this.r = d31Var;
                                this.k = jq4Var3;
                                this.l = qq4Var4;
                                this.m = nj5Var4;
                                this.n = kg5Var2;
                                this.o = rr1Var2;
                                this.p = null;
                                this.q = (byte) 5;
                                r9 = kg5Var2;
                                if (hs1Var2.d(nj5VarA, this) != e31Var) {
                                    g71Var = rr1Var2.d;
                                    wz7 wz7Var3 = kg5.n;
                                    String str4 = jq4Var3.c.s;
                                    wz7Var3.getClass();
                                    kg5VarD = wz7.d(str4);
                                    this.r = d31Var;
                                    this.k = null;
                                    this.l = qq4Var4;
                                    this.m = nj5Var4;
                                    this.n = r9;
                                    this.o = null;
                                    this.p = null;
                                    this.q = (byte) 6;
                                    if (g71Var.c(kg5VarD, this) != e31Var) {
                                        r7 = r9;
                                        nj5Var = nj5Var4;
                                        qq4Var = qq4Var4;
                                        a65Var = a65Var2;
                                        r3 = r7;
                                        thA = b65.a(a65Var);
                                        if (thA == null) {
                                            return a65Var2;
                                        }
                                        ln3Var = rr1Var3.b;
                                        this.r = null;
                                        this.k = null;
                                        this.l = null;
                                        this.m = nj5Var;
                                        this.n = r3;
                                        this.o = rr1Var3;
                                        this.p = thA;
                                        this.q = (byte) 7;
                                        if (ln3Var.p(qq4Var, this) != e31Var) {
                                            r0 = r3;
                                            th = thA;
                                            hs1Var = rr1Var3.c;
                                            this.r = null;
                                            this.k = null;
                                            this.l = null;
                                            this.m = null;
                                            this.n = r0;
                                            this.o = rr1Var3;
                                            this.p = th;
                                            this.q = (byte) 8;
                                            if (hs1Var.d(nj5Var, this) == e31Var) {
                                                r4 = r0;
                                                rr1Var = rr1Var3;
                                                r8 = th;
                                                r5 = rr1Var.d;
                                                this.r = null;
                                                this.k = null;
                                                this.l = null;
                                                this.m = null;
                                                this.n = null;
                                                this.o = r8;
                                                this.p = null;
                                                this.q = (byte) 9;
                                                if (r5.c(r4, this) != e31Var) {
                                                    r6 = r8;
                                                    thA2 = b65.a(a65Var2);
                                                    if (thA2 != null) {
                                                        throw r6;
                                                    }
                                                    r6.addSuppressed(thA2);
                                                    throw r6;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        return e31Var;
                    case 3:
                        nj5Var3 = this.m;
                        qq4Var = this.l;
                        jq4Var2 = this.k;
                        et2.M(obj);
                        objS = obj;
                        kg5Var = (kg5) objS;
                        ln3Var2 = rr1Var3.b;
                        qq4Var3 = jq4Var2.d;
                        this.r = d31Var;
                        this.k = jq4Var2;
                        this.l = qq4Var;
                        this.m = nj5Var3;
                        this.n = kg5Var;
                        this.o = rr1Var3;
                        this.p = null;
                        this.q = (byte) 4;
                        if (ln3Var2.p(qq4Var3, this) != e31Var) {
                            kg5Var2 = kg5Var;
                            jq4Var3 = jq4Var2;
                            qq4Var4 = qq4Var;
                            nj5Var4 = nj5Var3;
                            rr1Var2 = rr1Var3;
                            hs1Var2 = rr1Var2.c;
                            nj5VarA = bh8.a(jq4Var3.c, nj5Var4);
                            this.r = d31Var;
                            this.k = jq4Var3;
                            this.l = qq4Var4;
                            this.m = nj5Var4;
                            this.n = kg5Var2;
                            this.o = rr1Var2;
                            this.p = null;
                            this.q = (byte) 5;
                            r9 = kg5Var2;
                            if (hs1Var2.d(nj5VarA, this) != e31Var) {
                                g71Var = rr1Var2.d;
                                wz7 wz7Var4 = kg5.n;
                                String str5 = jq4Var3.c.s;
                                wz7Var4.getClass();
                                kg5VarD = wz7.d(str5);
                                this.r = d31Var;
                                this.k = null;
                                this.l = qq4Var4;
                                this.m = nj5Var4;
                                this.n = r9;
                                this.o = null;
                                this.p = null;
                                this.q = (byte) 6;
                                if (g71Var.c(kg5VarD, this) != e31Var) {
                                    r7 = r9;
                                    nj5Var = nj5Var4;
                                    qq4Var = qq4Var4;
                                    a65Var = a65Var2;
                                    r3 = r7;
                                    thA = b65.a(a65Var);
                                    if (thA == null) {
                                        return a65Var2;
                                    }
                                    ln3Var = rr1Var3.b;
                                    this.r = null;
                                    this.k = null;
                                    this.l = null;
                                    this.m = nj5Var;
                                    this.n = r3;
                                    this.o = rr1Var3;
                                    this.p = thA;
                                    this.q = (byte) 7;
                                    if (ln3Var.p(qq4Var, this) != e31Var) {
                                        r0 = r3;
                                        th = thA;
                                        hs1Var = rr1Var3.c;
                                        this.r = null;
                                        this.k = null;
                                        this.l = null;
                                        this.m = null;
                                        this.n = r0;
                                        this.o = rr1Var3;
                                        this.p = th;
                                        this.q = (byte) 8;
                                        if (hs1Var.d(nj5Var, this) == e31Var) {
                                            r4 = r0;
                                            rr1Var = rr1Var3;
                                            r8 = th;
                                            r5 = rr1Var.d;
                                            this.r = null;
                                            this.k = null;
                                            this.l = null;
                                            this.m = null;
                                            this.n = null;
                                            this.o = r8;
                                            this.p = null;
                                            this.q = (byte) 9;
                                            if (r5.c(r4, this) != e31Var) {
                                                r6 = r8;
                                                thA2 = b65.a(a65Var2);
                                                if (thA2 != null) {
                                                    throw r6;
                                                }
                                                r6.addSuppressed(thA2);
                                                throw r6;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        return e31Var;
                    case 4:
                        rr1Var2 = (rr1) this.o;
                        kg5 kg5Var3 = this.n;
                        nj5Var4 = this.m;
                        qq4Var4 = this.l;
                        jq4Var3 = this.k;
                        et2.M(obj);
                        kg5Var2 = kg5Var3;
                        hs1Var2 = rr1Var2.c;
                        nj5VarA = bh8.a(jq4Var3.c, nj5Var4);
                        this.r = d31Var;
                        this.k = jq4Var3;
                        this.l = qq4Var4;
                        this.m = nj5Var4;
                        this.n = kg5Var2;
                        this.o = rr1Var2;
                        this.p = null;
                        this.q = (byte) 5;
                        r9 = kg5Var2;
                        if (hs1Var2.d(nj5VarA, this) != e31Var) {
                            g71Var = rr1Var2.d;
                            wz7 wz7Var5 = kg5.n;
                            String str6 = jq4Var3.c.s;
                            wz7Var5.getClass();
                            kg5VarD = wz7.d(str6);
                            this.r = d31Var;
                            this.k = null;
                            this.l = qq4Var4;
                            this.m = nj5Var4;
                            this.n = r9;
                            this.o = null;
                            this.p = null;
                            this.q = (byte) 6;
                            if (g71Var.c(kg5VarD, this) != e31Var) {
                                r7 = r9;
                                nj5Var = nj5Var4;
                                qq4Var = qq4Var4;
                                a65Var = a65Var2;
                                r3 = r7;
                                thA = b65.a(a65Var);
                                if (thA == null) {
                                    return a65Var2;
                                }
                                ln3Var = rr1Var3.b;
                                this.r = null;
                                this.k = null;
                                this.l = null;
                                this.m = nj5Var;
                                this.n = r3;
                                this.o = rr1Var3;
                                this.p = thA;
                                this.q = (byte) 7;
                                if (ln3Var.p(qq4Var, this) != e31Var) {
                                    r0 = r3;
                                    th = thA;
                                    hs1Var = rr1Var3.c;
                                    this.r = null;
                                    this.k = null;
                                    this.l = null;
                                    this.m = null;
                                    this.n = r0;
                                    this.o = rr1Var3;
                                    this.p = th;
                                    this.q = (byte) 8;
                                    if (hs1Var.d(nj5Var, this) == e31Var) {
                                        r4 = r0;
                                        rr1Var = rr1Var3;
                                        r8 = th;
                                        r5 = rr1Var.d;
                                        this.r = null;
                                        this.k = null;
                                        this.l = null;
                                        this.m = null;
                                        this.n = null;
                                        this.o = r8;
                                        this.p = null;
                                        this.q = (byte) 9;
                                        if (r5.c(r4, this) != e31Var) {
                                            r6 = r8;
                                            thA2 = b65.a(a65Var2);
                                            if (thA2 != null) {
                                                throw r6;
                                            }
                                            r6.addSuppressed(thA2);
                                            throw r6;
                                        }
                                    }
                                }
                            }
                        }
                        return e31Var;
                    case qs4.STRING_FIELD_NUMBER /* 5 */:
                        rr1Var2 = (rr1) this.o;
                        kg5 kg5Var4 = this.n;
                        nj5Var4 = this.m;
                        qq4Var4 = this.l;
                        jq4Var3 = this.k;
                        et2.M(obj);
                        r9 = kg5Var4;
                        g71Var = rr1Var2.d;
                        wz7 wz7Var6 = kg5.n;
                        String str7 = jq4Var3.c.s;
                        wz7Var6.getClass();
                        kg5VarD = wz7.d(str7);
                        this.r = d31Var;
                        this.k = null;
                        this.l = qq4Var4;
                        this.m = nj5Var4;
                        this.n = r9;
                        this.o = null;
                        this.p = null;
                        this.q = (byte) 6;
                        if (g71Var.c(kg5VarD, this) != e31Var) {
                            r7 = r9;
                            nj5Var = nj5Var4;
                            qq4Var = qq4Var4;
                            a65Var = a65Var2;
                            r3 = r7;
                            thA = b65.a(a65Var);
                            if (thA == null) {
                                return a65Var2;
                            }
                            ln3Var = rr1Var3.b;
                            this.r = null;
                            this.k = null;
                            this.l = null;
                            this.m = nj5Var;
                            this.n = r3;
                            this.o = rr1Var3;
                            this.p = thA;
                            this.q = (byte) 7;
                            if (ln3Var.p(qq4Var, this) != e31Var) {
                                r0 = r3;
                                th = thA;
                                hs1Var = rr1Var3.c;
                                this.r = null;
                                this.k = null;
                                this.l = null;
                                this.m = null;
                                this.n = r0;
                                this.o = rr1Var3;
                                this.p = th;
                                this.q = (byte) 8;
                                if (hs1Var.d(nj5Var, this) == e31Var) {
                                    r4 = r0;
                                    rr1Var = rr1Var3;
                                    r8 = th;
                                    r5 = rr1Var.d;
                                    this.r = null;
                                    this.k = null;
                                    this.l = null;
                                    this.m = null;
                                    this.n = null;
                                    this.o = r8;
                                    this.p = null;
                                    this.q = (byte) 9;
                                    if (r5.c(r4, this) != e31Var) {
                                        r6 = r8;
                                        thA2 = b65.a(a65Var2);
                                        if (thA2 != null) {
                                            throw r6;
                                        }
                                        r6.addSuppressed(thA2);
                                        throw r6;
                                    }
                                }
                            }
                        }
                        return e31Var;
                    case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                        r2 = this.n;
                        nj5Var = this.m;
                        qq4Var = this.l;
                        try {
                            et2.M(obj);
                            r7 = r2;
                            a65Var = a65Var2;
                            r3 = r7;
                        } catch (Throwable th10) {
                            th = th10;
                            a65Var = new a65(th);
                            r3 = r2;
                        }
                        thA = b65.a(a65Var);
                        if (thA == null) {
                            return a65Var2;
                        }
                        ln3Var = rr1Var3.b;
                        this.r = null;
                        this.k = null;
                        this.l = null;
                        this.m = nj5Var;
                        this.n = r3;
                        this.o = rr1Var3;
                        this.p = thA;
                        this.q = (byte) 7;
                        if (ln3Var.p(qq4Var, this) != e31Var) {
                            r0 = r3;
                            th = thA;
                            hs1Var = rr1Var3.c;
                            this.r = null;
                            this.k = null;
                            this.l = null;
                            this.m = null;
                            this.n = r0;
                            this.o = rr1Var3;
                            this.p = th;
                            this.q = (byte) 8;
                            if (hs1Var.d(nj5Var, this) == e31Var) {
                                r4 = r0;
                                rr1Var = rr1Var3;
                                r8 = th;
                                r5 = rr1Var.d;
                                this.r = null;
                                this.k = null;
                                this.l = null;
                                this.m = null;
                                this.n = null;
                                this.o = r8;
                                this.p = null;
                                this.q = (byte) 9;
                                if (r5.c(r4, this) != e31Var) {
                                    r6 = r8;
                                    thA2 = b65.a(a65Var2);
                                    if (thA2 != null) {
                                        throw r6;
                                    }
                                    r6.addSuppressed(thA2);
                                    throw r6;
                                }
                            }
                        }
                        return e31Var;
                    case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                        Throwable th11 = this.p;
                        rr1Var3 = (rr1) this.o;
                        kg5 kg5Var5 = this.n;
                        nj5Var = this.m;
                        et2.M(obj);
                        r0 = kg5Var5;
                        th = th11;
                        hs1Var = rr1Var3.c;
                        this.r = null;
                        this.k = null;
                        this.l = null;
                        this.m = null;
                        this.n = r0;
                        this.o = rr1Var3;
                        this.p = th;
                        this.q = (byte) 8;
                        if (hs1Var.d(nj5Var, this) == e31Var) {
                            r4 = r0;
                            rr1Var = rr1Var3;
                            r8 = th;
                            r5 = rr1Var.d;
                            this.r = null;
                            this.k = null;
                            this.l = null;
                            this.m = null;
                            this.n = null;
                            this.o = r8;
                            this.p = null;
                            this.q = (byte) 9;
                            if (r5.c(r4, this) != e31Var) {
                                r6 = r8;
                                thA2 = b65.a(a65Var2);
                                if (thA2 != null) {
                                    throw r6;
                                }
                                r6.addSuppressed(thA2);
                                throw r6;
                            }
                        }
                        return e31Var;
                    case qs4.BYTES_FIELD_NUMBER /* 8 */:
                        Throwable th12 = this.p;
                        rr1Var = (rr1) this.o;
                        kg5 kg5Var6 = this.n;
                        et2.M(obj);
                        r8 = th12;
                        r4 = kg5Var6;
                        r5 = rr1Var.d;
                        this.r = null;
                        this.k = null;
                        this.l = null;
                        this.m = null;
                        this.n = null;
                        this.o = r8;
                        this.p = null;
                        this.q = (byte) 9;
                        if (r5.c(r4, this) != e31Var) {
                            r6 = r8;
                            thA2 = b65.a(a65Var2);
                            if (thA2 != null) {
                                throw r6;
                            }
                            r6.addSuppressed(thA2);
                            throw r6;
                        }
                        return e31Var;
                    case lo8.a /* 9 */:
                        r1 = (Throwable) this.o;
                        try {
                            et2.M(obj);
                            r6 = r1;
                            break;
                        } catch (Throwable th13) {
                            th = th13;
                            a65Var2 = new a65(th);
                            r6 = r1;
                        }
                        thA2 = b65.a(a65Var2);
                        if (thA2 != null) {
                            throw r6;
                        }
                        r6.addSuppressed(thA2);
                        throw r6;
                    default:
                        lw.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                }
            } catch (Throwable th14) {
                th = th14;
                r2 = r9;
                nj5Var = nj5Var4;
                qq4Var = qq4Var4;
            }
        } catch (Throwable th15) {
            th = th15;
            r1 = r8;
        }
    }
}
