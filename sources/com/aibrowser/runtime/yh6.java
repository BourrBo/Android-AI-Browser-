package com.aibrowser.runtime;

import com.aibrowser.core.database.AiBrowserDatabase_Impl;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class yh6 {
    public static final String[] l = {"INSERT", "UPDATE", "DELETE"};
    public final AiBrowserDatabase_Impl a;
    public final LinkedHashMap b;
    public final LinkedHashMap c;
    public final boolean d;
    public final x e;
    public final String[] g;
    public final a24 h;
    public final p61 i;
    public final AtomicBoolean j = new AtomicBoolean(false);
    public z72 k = new i5((byte) 15);
    public final LinkedHashMap f = new LinkedHashMap();

    public yh6(AiBrowserDatabase_Impl aiBrowserDatabase_Impl, LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2, String[] strArr, boolean z, x xVar) {
        String lowerCase;
        this.a = aiBrowserDatabase_Impl;
        this.b = linkedHashMap;
        this.c = linkedHashMap2;
        this.d = z;
        this.e = xVar;
        int length = strArr.length;
        String[] strArr2 = new String[length];
        for (int i = 0; i < length; i++) {
            String str = strArr[i];
            Locale locale = Locale.ROOT;
            String lowerCase2 = str.toLowerCase(locale);
            lowerCase2.getClass();
            this.f.put(lowerCase2, Integer.valueOf(i));
            String str2 = (String) this.b.get(strArr[i]);
            if (str2 != null) {
                lowerCase = str2.toLowerCase(locale);
                lowerCase.getClass();
            } else {
                lowerCase = null;
            }
            if (lowerCase != null) {
                lowerCase2 = lowerCase;
            }
            strArr2[i] = lowerCase2;
        }
        this.g = strArr2;
        for (Map.Entry entry : this.b.entrySet()) {
            String str3 = (String) entry.getValue();
            Locale locale2 = Locale.ROOT;
            String lowerCase3 = str3.toLowerCase(locale2);
            lowerCase3.getClass();
            if (this.f.containsKey(lowerCase3)) {
                String lowerCase4 = ((String) entry.getKey()).toLowerCase(locale2);
                lowerCase4.getClass();
                LinkedHashMap linkedHashMap3 = this.f;
                linkedHashMap3.put(lowerCase4, il3.S(lowerCase3, linkedHashMap3));
            }
        }
        this.h = new a24(this.g.length);
        this.i = new p61(this.g.length);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(rp4 rp4Var, h11 h11Var) {
        oh6 oh6Var;
        if (h11Var instanceof oh6) {
            oh6Var = (oh6) h11Var;
            int i = oh6Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                oh6Var.n = i - Integer.MIN_VALUE;
            } else {
                oh6Var = new oh6(this, h11Var);
            }
        } else {
            oh6Var = new oh6(this, h11Var);
        }
        Object objB = oh6Var.l;
        int i2 = oh6Var.n;
        e31 e31Var = e31.k;
        if (i2 == 0) {
            et2.M(objB);
            xn5 xn5Var = new xn5((byte) 29);
            oh6Var.k = rp4Var;
            oh6Var.n = 1;
            objB = rp4Var.b("SELECT * FROM room_table_modification_log WHERE invalidated = 1", xn5Var, oh6Var);
            if (objB != e31Var) {
            }
            return e31Var;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Set set = (Set) oh6Var.k;
            et2.M(objB);
            return set;
        }
        rp4Var = (rp4) oh6Var.k;
        et2.M(objB);
        Set set2 = (Set) objB;
        if (!set2.isEmpty()) {
            oh6Var.k = set2;
            oh6Var.n = 2;
            if (q88.a(rp4Var, "UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1", oh6Var) == e31Var) {
                return e31Var;
            }
        }
        return set2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final Object b(h11 h11Var) throws Throwable {
        sh6 sh6Var;
        kr krVar;
        Object value;
        int[] iArr;
        if (h11Var instanceof sh6) {
            sh6Var = (sh6) h11Var;
            int i = sh6Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                sh6Var.n = i - Integer.MIN_VALUE;
            } else {
                sh6Var = new sh6(this, h11Var);
            }
        } else {
            sh6Var = new sh6(this, h11Var);
        }
        Object objM = sh6Var.l;
        int i2 = sh6Var.n;
        g11 g11Var = null;
        if (i2 == 0) {
            et2.M(objM);
            AiBrowserDatabase_Impl aiBrowserDatabase_Impl = this.a;
            kr krVar2 = aiBrowserDatabase_Impl.g;
            boolean zB = krVar2.b();
            sq1 sq1Var = sq1.k;
            if (!zB) {
                return sq1Var;
            }
            try {
                if (!this.j.compareAndSet(true, false)) {
                    krVar2.L();
                    return sq1Var;
                }
                if (!((Boolean) this.k.a()).booleanValue()) {
                    krVar2.L();
                    return sq1Var;
                }
                mg mgVar = new mg((byte) 8, g11Var, this);
                sh6Var.k = krVar2;
                sh6Var.n = 1;
                objM = aiBrowserDatabase_Impl.m(false, mgVar, sh6Var);
                e31 e31Var = e31.k;
                if (objM == e31Var) {
                    return e31Var;
                }
                krVar = krVar2;
            } catch (Throwable th) {
                th = th;
                krVar = krVar2;
                krVar.L();
                throw th;
            }
        } else {
            if (i2 != 1) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            krVar = sh6Var.k;
            try {
                et2.M(objM);
            } catch (Throwable th2) {
                th = th2;
                krVar.L();
                throw th;
            }
        }
        Set set = (Set) objM;
        if (!set.isEmpty()) {
            p61 p61Var = this.i;
            set.getClass();
            if (!set.isEmpty()) {
                xy5 xy5Var = p61Var.a;
                do {
                    value = xy5Var.getValue();
                    int[] iArr2 = (int[]) value;
                    int length = iArr2.length;
                    iArr = new int[length];
                    for (int i3 = 0; i3 < length; i3++) {
                        iArr[i3] = set.contains(Integer.valueOf(i3)) ? iArr2[i3] + 1 : iArr2[i3];
                    }
                } while (!xy5Var.h(value, iArr));
            }
            this.e.A(set);
        }
        krVar.L();
        return set;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(String[] strArr, z72 z72Var, z72 z72Var2, h11 h11Var) {
        th6 th6Var;
        int[] iArr;
        if (h11Var instanceof th6) {
            th6Var = (th6) h11Var;
            int i = th6Var.o;
            if ((i & Integer.MIN_VALUE) != 0) {
                th6Var.o = i - Integer.MIN_VALUE;
            } else {
                th6Var = new th6(this, h11Var);
            }
        } else {
            th6Var = new th6(this, h11Var);
        }
        Object objB = th6Var.m;
        int i2 = th6Var.o;
        boolean z = true;
        try {
            if (i2 == 0) {
                et2.M(objB);
                int[] iArr2 = (int[]) h(strArr).l;
                z72Var.a();
                th6Var.k = z72Var2;
                th6Var.l = iArr2;
                th6Var.o = 1;
                objB = b(th6Var);
                Object obj = e31.k;
                if (objB == obj) {
                    return obj;
                }
                iArr = iArr2;
            } else {
                if (i2 != 1) {
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                iArr = th6Var.l;
                z72Var2 = th6Var.k;
                et2.M(objB);
            }
            Set set = (Set) objB;
            if (iArr.length != 0) {
                int length = iArr.length;
                int i3 = 0;
                while (true) {
                    if (i3 >= length) {
                        z = false;
                        break;
                    }
                    if (set.contains(new Integer(iArr[i3]))) {
                        break;
                    }
                    i3++;
                }
            } else if (set.isEmpty()) {
                z = false;
                break;
            }
            Boolean boolValueOf = Boolean.valueOf(z);
            z72Var2.a();
            return boolValueOf;
        } catch (Throwable th) {
            z72Var2.a();
            throw th;
        }
    }

    public final void d(z72 z72Var, z72 z72Var2) {
        z72Var.getClass();
        z72Var2.getClass();
        if (this.j.compareAndSet(false, true)) {
            z72Var.a();
            qp2.U(this.a.e(), new z21(), null, new r12(this, z72Var2, null, (byte) 28), 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0089  */
    /* JADX WARN: Code duplicated, block: B:23:0x008f  */
    /* JADX WARN: Code duplicated, block: B:24:0x0092  */
    /* JADX WARN: Code duplicated, block: B:29:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0075, code lost:
    
        if (com.aibrowser.runtime.q88.a(r1, r3, r4) == r8) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00d5, code lost:
    
        if (com.aibrowser.runtime.q88.a(r11, r3, r4) == r8) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00d7, code lost:
    
        return r8;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00d5 -> B:28:0x00d8). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object e(com.aibrowser.runtime.uf6 r18, int r19, com.aibrowser.runtime.h11 r20) {
        /*
            Method dump skipped, instruction units count: 224
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.yh6.e(com.aibrowser.runtime.uf6, int, com.aibrowser.runtime.h11):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004c  */
    /* JADX WARN: Code duplicated, block: B:18:0x0080 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x007e -> B:19:0x0081). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object f(com.aibrowser.runtime.uf6 r8, int r9, com.aibrowser.runtime.h11 r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof com.aibrowser.runtime.vh6
            if (r0 == 0) goto L13
            r0 = r10
            com.aibrowser.runtime.vh6 r0 = (com.aibrowser.runtime.vh6) r0
            int r1 = r0.r
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.r = r1
            goto L18
        L13:
            com.aibrowser.runtime.vh6 r0 = new com.aibrowser.runtime.vh6
            r0.<init>(r7, r10)
        L18:
            java.lang.Object r10 = r0.p
            int r1 = r0.r
            r2 = 1
            if (r1 == 0) goto L38
            if (r1 != r2) goto L31
            int r7 = r0.o
            int r8 = r0.n
            java.lang.String[] r9 = r0.m
            java.lang.String r1 = r0.l
            com.aibrowser.runtime.rp4 r3 = r0.k
            com.aibrowser.runtime.et2.M(r10)
            r10 = r9
            r9 = r3
            goto L81
        L31:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            com.aibrowser.runtime.lw.r(r7)
            r7 = 0
            return r7
        L38:
            com.aibrowser.runtime.et2.M(r10)
            java.lang.String[] r7 = r7.g
            r7 = r7[r9]
            java.lang.String[] r9 = com.aibrowser.runtime.yh6.l
            r10 = 0
            r1 = 3
            r6 = r1
            r1 = r7
            r7 = r6
            r6 = r9
            r9 = r8
            r8 = r10
            r10 = r6
        L4a:
            if (r8 >= r7) goto L83
            r3 = r10[r8]
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "room_table_modification_trigger_"
            r4.<init>(r5)
            r4.append(r1)
            r5 = 95
            r4.append(r5)
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            java.lang.String r4 = "DROP TRIGGER IF EXISTS `"
            r5 = 96
            java.lang.String r3 = com.aibrowser.runtime.ps4.f(r5, r4, r3)
            r0.k = r9
            r0.l = r1
            r0.m = r10
            r0.n = r8
            r0.o = r7
            r0.r = r2
            java.lang.Object r3 = com.aibrowser.runtime.q88.a(r9, r3, r0)
            com.aibrowser.runtime.e31 r4 = com.aibrowser.runtime.e31.k
            if (r3 != r4) goto L81
            return r4
        L81:
            int r8 = r8 + r2
            goto L4a
        L83:
            com.aibrowser.runtime.nm6 r7 = com.aibrowser.runtime.nm6.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.yh6.f(com.aibrowser.runtime.uf6, int, com.aibrowser.runtime.h11):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(h11 h11Var) {
        wh6 wh6Var;
        kr krVar;
        if (h11Var instanceof wh6) {
            wh6Var = (wh6) h11Var;
            int i = wh6Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                wh6Var.n = i - Integer.MIN_VALUE;
            } else {
                wh6Var = new wh6(this, h11Var);
            }
        } else {
            wh6Var = new wh6(this, h11Var);
        }
        Object obj = wh6Var.l;
        int i2 = wh6Var.n;
        g11 g11Var = null;
        if (i2 == 0) {
            et2.M(obj);
            AiBrowserDatabase_Impl aiBrowserDatabase_Impl = this.a;
            kr krVar2 = aiBrowserDatabase_Impl.g;
            if (krVar2.b()) {
                try {
                    b0 b0Var = new b0((byte) 11, g11Var, this);
                    wh6Var.k = krVar2;
                    wh6Var.n = 1;
                    Object objM = aiBrowserDatabase_Impl.m(false, b0Var, wh6Var);
                    e31 e31Var = e31.k;
                    if (objM == e31Var) {
                        return e31Var;
                    }
                    krVar = krVar2;
                    krVar.L();
                } catch (Throwable th) {
                    th = th;
                    krVar = krVar2;
                    krVar.L();
                    throw th;
                }
            }
        } else {
            if (i2 != 1) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            krVar = wh6Var.k;
            try {
                et2.M(obj);
                krVar.L();
            } catch (Throwable th2) {
                th = th2;
                krVar.L();
                throw th;
            }
        }
        return nm6.a;
    }

    public final gh4 h(String[] strArr) {
        strArr.getClass();
        do5 do5Var = new do5();
        for (String str : strArr) {
            String lowerCase = str.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            Set set = (Set) this.c.get(lowerCase);
            if (set != null) {
                do5Var.addAll(set);
            } else {
                do5Var.add(str);
            }
        }
        String[] strArr2 = (String[]) do5Var.b().toArray(new String[0]);
        int length = strArr2.length;
        int[] iArr = new int[length];
        for (int i = 0; i < length; i++) {
            String str2 = strArr2[i];
            String lowerCase2 = str2.toLowerCase(Locale.ROOT);
            lowerCase2.getClass();
            Integer num = (Integer) this.f.get(lowerCase2);
            if (num == null) {
                lw.n("There is no table with name ".concat(str2));
                return null;
            }
            iArr[i] = num.intValue();
        }
        return new gh4(strArr2, iArr);
    }
}
