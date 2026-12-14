package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class g92 extends i91 implements e92 {
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean G;
    public Collection H;
    public volatile h2 I;
    public final e92 J;
    public final int K;
    public e92 L;
    public Map M;
    public List o;
    public List p;
    public s43 q;
    public List r;
    public e73 s;
    public e73 t;
    public fq3 u;
    public uf1 v;
    public boolean w;
    public boolean x;
    public boolean y;
    public boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g92(int i, wn wnVar, f91 f91Var, e92 e92Var, cv3 cv3Var, qw5 qw5Var) {
        super(f91Var, wnVar, cv3Var, qw5Var);
        if (f91Var == null) {
            B(0);
            throw null;
        }
        if (wnVar == null) {
            B(1);
            throw null;
        }
        if (cv3Var == null) {
            B(2);
            throw null;
        }
        if (i == 0) {
            B(3);
            throw null;
        }
        if (qw5Var == null) {
            B(4);
            throw null;
        }
        this.v = vf1.i;
        this.w = false;
        this.x = false;
        this.y = false;
        this.z = false;
        this.A = false;
        this.B = false;
        this.C = false;
        this.D = false;
        this.E = false;
        this.F = true;
        this.G = false;
        this.H = null;
        this.I = null;
        this.L = null;
        this.M = null;
        this.J = e92Var == null ? this : e92Var;
        this.K = i;
    }

    public static /* synthetic */ void B(int i) {
        String str;
        int i2;
        switch (i) {
            case lo8.a /* 9 */:
            case 13:
            case 14:
            case xb8.e /* 15 */:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case 23:
            case 26:
            case 27:
                str = "@NotNull method %s.%s must not return null";
                break;
            case lo8.b /* 10 */:
            case 11:
            case lo8.c /* 12 */:
            case 17:
            case 22:
            case 24:
            case 25:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i) {
            case lo8.a /* 9 */:
            case 13:
            case 14:
            case xb8.e /* 15 */:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case 23:
            case 26:
            case 27:
                i2 = 2;
                break;
            case lo8.b /* 10 */:
            case 11:
            case lo8.c /* 12 */:
            case 17:
            case 22:
            case 24:
            case 25:
            default:
                i2 = 3;
                break;
        }
        Object[] objArr = new Object[i2];
        switch (i) {
            case 1:
                objArr[0] = "annotations";
                break;
            case 2:
                objArr[0] = "name";
                break;
            case 3:
                objArr[0] = "kind";
                break;
            case 4:
                objArr[0] = "source";
                break;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                objArr[0] = "contextReceiverParameters";
                break;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                objArr[0] = "typeParameters";
                break;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
            case 28:
            case 30:
                objArr[0] = "unsubstitutedValueParameters";
                break;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
            case lo8.b /* 10 */:
                objArr[0] = "visibility";
                break;
            case lo8.a /* 9 */:
            case 13:
            case 14:
            case xb8.e /* 15 */:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case 23:
            case 26:
            case 27:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl";
                break;
            case 11:
                objArr[0] = "unsubstitutedReturnType";
                break;
            case lo8.c /* 12 */:
                objArr[0] = "extensionReceiverParameter";
                break;
            case 17:
                objArr[0] = "overriddenDescriptors";
                break;
            case 22:
                objArr[0] = "originalSubstitutor";
                break;
            case 24:
            case 29:
            case 31:
                objArr[0] = "substitutor";
                break;
            case 25:
                objArr[0] = "configuration";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i) {
            case lo8.a /* 9 */:
                objArr[1] = "initialize";
                break;
            case lo8.b /* 10 */:
            case 11:
            case lo8.c /* 12 */:
            case 17:
            case 22:
            case 24:
            case 25:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl";
                break;
            case 13:
                objArr[1] = "getContextReceiverParameters";
                break;
            case 14:
                objArr[1] = "getOverriddenDescriptors";
                break;
            case xb8.e /* 15 */:
                objArr[1] = "getModality";
                break;
            case 16:
                objArr[1] = "getVisibility";
                break;
            case 18:
                objArr[1] = "getTypeParameters";
                break;
            case 19:
                objArr[1] = "getValueParameters";
                break;
            case 20:
                objArr[1] = "getOriginal";
                break;
            case 21:
                objArr[1] = "getKind";
                break;
            case 23:
                objArr[1] = "newCopyBuilder";
                break;
            case 26:
                objArr[1] = "copy";
                break;
            case 27:
                objArr[1] = "getSourceToUseForCopy";
                break;
        }
        switch (i) {
            case qs4.STRING_FIELD_NUMBER /* 5 */:
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                objArr[2] = "initialize";
                break;
            case lo8.a /* 9 */:
            case 13:
            case 14:
            case xb8.e /* 15 */:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case 23:
            case 26:
            case 27:
                break;
            case lo8.b /* 10 */:
                objArr[2] = "setVisibility";
                break;
            case 11:
                objArr[2] = "setReturnType";
                break;
            case lo8.c /* 12 */:
                objArr[2] = "setExtensionReceiverParameter";
                break;
            case 17:
                objArr[2] = "setOverriddenDescriptors";
                break;
            case 22:
                objArr[2] = "substitute";
                break;
            case 24:
                objArr[2] = "newCopyBuilder";
                break;
            case 25:
                objArr[2] = "doSubstitute";
                break;
            case 28:
            case 29:
            case 30:
            case 31:
                objArr[2] = "getSubstitutedValueParameters";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i) {
            case lo8.a /* 9 */:
            case 13:
            case 14:
            case xb8.e /* 15 */:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case 23:
            case 26:
            case 27:
                throw new IllegalStateException(str2);
            case lo8.b /* 10 */:
            case 11:
            case lo8.c /* 12 */:
            case 17:
            case 22:
            case 24:
            case 25:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    public static ArrayList w0(e92 e92Var, List list, gk6 gk6Var, boolean z, boolean z2, boolean[] zArr) throws fk6 {
        if (list == null) {
            B(30);
            throw null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            up6 up6Var = (up6) it.next();
            s43 type = up6Var.getType();
            yp6 yp6Var = yp6.n;
            s43 s43VarH = gk6Var.h(type, yp6Var);
            s43 s43Var = up6Var.t;
            s43 s43VarH2 = s43Var == null ? null : gk6Var.h(s43Var, yp6Var);
            if (s43VarH == null) {
                return null;
            }
            if ((s43VarH != up6Var.getType() || s43Var != s43VarH2) && zArr != null) {
                zArr[0] = true;
            }
            b2 b2Var = up6Var instanceof tp6 ? new b2((List) ((tp6) up6Var).v.getValue()) : null;
            up6 up6Var2 = z ? null : up6Var;
            int i = up6Var.p;
            wn annotations = up6Var.getAnnotations();
            cv3 name = up6Var.getName();
            boolean zU0 = up6Var.u0();
            boolean z3 = up6Var.r;
            boolean z4 = up6Var.s;
            qw5 qw5VarD = z2 ? up6Var.d() : qw5.h;
            annotations.getClass();
            name.getClass();
            qw5VarD.getClass();
            arrayList.add(b2Var == null ? new up6(e92Var, up6Var2, i, annotations, name, s43VarH, zU0, z3, z4, s43VarH2, qw5VarD) : new tp6(e92Var, up6Var2, i, annotations, name, s43VarH, zU0, z3, z4, s43VarH2, qw5VarD, b2Var));
        }
        return arrayList;
    }

    public boolean A() {
        return this.G;
    }

    public void A0(boolean z) {
        this.G = z;
    }

    public final void B0(zr5 zr5Var) {
        if (zr5Var != null) {
            this.q = zr5Var;
        } else {
            B(11);
            throw null;
        }
    }

    @Override // com.aibrowser.runtime.km3
    public final boolean C() {
        return this.B;
    }

    public boolean F() {
        return this.A;
    }

    @Override // com.aibrowser.runtime.ak0
    public Object G(kg1 kg1Var) {
        Map map = this.M;
        if (map == null) {
            return null;
        }
        return map.get(kg1Var);
    }

    @Override // com.aibrowser.runtime.ak0
    public final List K() {
        List list = this.p;
        if (list != null) {
            return list;
        }
        B(19);
        throw null;
    }

    @Override // com.aibrowser.runtime.e92
    public final e92 O() {
        return this.L;
    }

    @Override // com.aibrowser.runtime.ak0
    public final e73 Q() {
        return this.t;
    }

    @Override // com.aibrowser.runtime.ak0
    public final e73 U() {
        return this.s;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [com.aibrowser.runtime.e92] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    @Override // com.aibrowser.runtime.i91, com.aibrowser.runtime.g91, com.aibrowser.runtime.f91
    /* JADX INFO: renamed from: a */
    public e92 s0() {
        e92 e92VarS0;
        e92 e92Var = this.J;
        ?? r1 = this;
        if (e92Var != this) {
            e92VarS0 = e92Var.s0();
        }
        if (r1 != 0) {
            r1 = e92VarS0;
            return r1;
        }
        r1 = e92VarS0;
        B(20);
        throw null;
    }

    @Override // com.aibrowser.runtime.ak0
    public final List a0() {
        List list = this.r;
        if (list != null) {
            return list;
        }
        B(13);
        throw null;
    }

    @Override // com.aibrowser.runtime.e92
    public final boolean d0() {
        return this.C;
    }

    @Override // com.aibrowser.runtime.k91
    public final uf1 e() {
        uf1 uf1Var = this.v;
        if (uf1Var != null) {
            return uf1Var;
        }
        B(16);
        throw null;
    }

    @Override // com.aibrowser.runtime.ck0
    public void e0(Collection collection) {
        if (collection == null) {
            B(17);
            throw null;
        }
        this.H = collection;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (((e92) it.next()).h0()) {
                this.D = true;
                return;
            }
        }
    }

    @Override // com.aibrowser.runtime.q16
    public e92 g(gk6 gk6Var) {
        if (gk6Var == null) {
            B(22);
            throw null;
        }
        if (gk6Var.a.e()) {
            return this;
        }
        f92 f92VarY0 = y0(gk6Var);
        f92VarY0.o = s0();
        f92VarY0.y = true;
        f92VarY0.G = true;
        return f92VarY0.H.v0(f92VarY0);
    }

    @Override // com.aibrowser.runtime.ak0
    public final List getTypeParameters() {
        List list = this.o;
        if (list != null) {
            return list;
        }
        lw.o("typeParameters == null for ", this);
        return null;
    }

    @Override // com.aibrowser.runtime.ck0
    public final int h() {
        int i = this.K;
        if (i != 0) {
            return i;
        }
        B(21);
        throw null;
    }

    @Override // com.aibrowser.runtime.e92
    public final boolean h0() {
        return this.D;
    }

    public boolean i() {
        return this.E;
    }

    @Override // com.aibrowser.runtime.e92
    public d92 i0() {
        return y0(gk6.b);
    }

    public boolean j() {
        return this.z;
    }

    @Override // com.aibrowser.runtime.km3
    public final boolean j0() {
        return false;
    }

    @Override // com.aibrowser.runtime.ak0
    public s43 k() {
        return this.q;
    }

    public boolean l() {
        return this.y;
    }

    @Override // com.aibrowser.runtime.km3
    public final fq3 n() {
        fq3 fq3Var = this.u;
        if (fq3Var != null) {
            return fq3Var;
        }
        B(15);
        throw null;
    }

    @Override // com.aibrowser.runtime.e92
    public final boolean p() {
        if (this.w) {
            return true;
        }
        Iterator it = s0().r().iterator();
        while (it.hasNext()) {
            if (((e92) it.next()).p()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.aibrowser.runtime.ck0, com.aibrowser.runtime.ak0
    public Collection r() {
        h2 h2Var = this.I;
        if (h2Var != null) {
            this.H = (Collection) h2Var.a();
            this.I = null;
        }
        Collection collection = this.H;
        if (collection == null) {
            collection = Collections.EMPTY_LIST;
        }
        if (collection != null) {
            return collection;
        }
        B(14);
        throw null;
    }

    @Override // com.aibrowser.runtime.e92
    public final boolean t() {
        if (this.x) {
            return true;
        }
        Iterator it = s0().r().iterator();
        while (it.hasNext()) {
            if (((e92) it.next()).t()) {
                return true;
            }
        }
        return false;
    }

    public final e92 t0(f91 f91Var, fq3 fq3Var, uf1 uf1Var) {
        e92 e92VarBuild = i0().y(f91Var).p(fq3Var).f(uf1Var).m(2).z().build();
        if (e92VarBuild != null) {
            return e92VarBuild;
        }
        B(26);
        throw null;
    }

    public abstract g92 u0(int i, wn wnVar, f91 f91Var, e92 e92Var, cv3 cv3Var, qw5 qw5Var);

    /* JADX WARN: Code duplicated, block: B:103:0x0221  */
    /* JADX WARN: Code duplicated, block: B:106:0x0226  */
    /* JADX WARN: Code duplicated, block: B:114:0x0247  */
    /* JADX WARN: Code duplicated, block: B:116:0x024b  */
    /* JADX WARN: Code duplicated, block: B:118:0x024e  */
    /* JADX WARN: Code duplicated, block: B:120:0x0256  */
    /* JADX WARN: Code duplicated, block: B:129:0x01e6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:131:0x01d0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:47:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:49:0x0113  */
    /* JADX WARN: Code duplicated, block: B:50:0x0115  */
    /* JADX WARN: Code duplicated, block: B:52:0x011e  */
    /* JADX WARN: Code duplicated, block: B:55:0x0125  */
    /* JADX WARN: Code duplicated, block: B:58:0x012c  */
    /* JADX WARN: Code duplicated, block: B:60:0x0132  */
    /* JADX WARN: Code duplicated, block: B:61:0x0134  */
    /* JADX WARN: Code duplicated, block: B:63:0x013f  */
    /* JADX WARN: Code duplicated, block: B:72:0x0164  */
    /* JADX WARN: Code duplicated, block: B:73:0x0166  */
    /* JADX WARN: Code duplicated, block: B:81:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:82:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:87:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:89:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:92:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:97:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:98:0x0217  */
    public g92 v0(f92 f92Var) throws fk6 {
        wn annotations;
        char c;
        e73 e73Var;
        e73 e73Var2;
        e73 e73Var3;
        e73 e73Var4;
        ArrayList arrayListW0;
        s43 s43VarH;
        char c2;
        boolean z;
        Boolean bool;
        boolean zBooleanValue;
        LinkedHashMap linkedHashMap;
        Map map;
        e92 e92Var;
        h2 h2Var;
        e73 e73VarG;
        char c3;
        s43 s43VarH2;
        char c4;
        yp6 yp6Var = yp6.n;
        boolean[] zArr = new boolean[1];
        char c5 = 0;
        if (f92Var.C != null) {
            annotations = getAnnotations();
            wn wnVar = f92Var.C;
            annotations.getClass();
            wnVar.getClass();
            if (annotations.isEmpty()) {
                annotations = wnVar;
            } else if (!wnVar.isEmpty()) {
                annotations = new yn(new wn[]{annotations, wnVar});
            }
        } else {
            annotations = getAnnotations();
        }
        wn wnVar2 = annotations;
        f91 f91Var = f92Var.l;
        e92 e92Var2 = f92Var.o;
        int i = f92Var.p;
        cv3 cv3Var = f92Var.v;
        qw5 qw5VarD = f92Var.y ? ((i91) (e92Var2 != null ? e92Var2 : s0())).d() : qw5.h;
        if (qw5VarD == null) {
            B(27);
            throw null;
        }
        g92 g92VarU0 = u0(i, wnVar2, f91Var, e92Var2, cv3Var, qw5VarD);
        List typeParameters = f92Var.B;
        if (typeParameters == null) {
            typeParameters = getTypeParameters();
        }
        zArr[0] = (zArr[0] ? 1 : 0) | (!typeParameters.isEmpty() ? 1 : 0);
        ArrayList arrayList = new ArrayList(typeParameters.size());
        gk6 gk6VarC = qf8.c(typeParameters, f92Var.k, g92VarU0, arrayList, zArr);
        if (gk6VarC != null) {
            ArrayList arrayList2 = new ArrayList();
            if (f92Var.r.isEmpty()) {
                c = c5;
                e73Var = f92Var.s;
                if (e73Var != null) {
                    s43VarH2 = gk6VarC.h(e73Var.getType(), yp6Var);
                    if (s43VarH2 != null) {
                        f92Var.s.t0();
                        e73 e73Var5 = new e73(g92VarU0, new kw1(g92VarU0, s43VarH2), f92Var.s.getAnnotations());
                        boolean z2 = zArr[c];
                        if (s43VarH2 != f92Var.s.getType()) {
                            c4 = 1;
                        } else {
                            c4 = c;
                        }
                        zArr[c] = c4 | (z2 ? 1 : 0);
                        e73Var2 = e73Var5;
                    }
                } else {
                    e73Var2 = null;
                }
                e73Var3 = f92Var.t;
                if (e73Var3 != null) {
                    e73VarG = e73Var3.g(gk6VarC);
                    if (e73VarG != null) {
                        boolean z3 = zArr[c];
                        if (e73VarG != f92Var.t) {
                            c3 = 1;
                        } else {
                            c3 = c;
                        }
                        zArr[c] = (z3 ? 1 : 0) | c3;
                        e73Var4 = e73VarG;
                    }
                } else {
                    e73Var4 = null;
                }
                arrayListW0 = w0(g92VarU0, f92Var.q, gk6VarC, f92Var.z, f92Var.y, zArr);
                if (arrayListW0 != null) {
                    boolean z4 = zArr[c];
                    if (s43VarH != f92Var.u) {
                        c2 = 1;
                    } else {
                        c2 = c;
                    }
                    z = (z4 ? 1 : 0) | c2;
                    zArr[c] = z;
                    if (z != 0) {
                    }
                    g92VarU0.x0(e73Var2, e73Var4, arrayList2, arrayList, arrayListW0, s43VarH, f92Var.m, f92Var.n);
                    g92VarU0.w = this.w;
                    g92VarU0.x = this.x;
                    g92VarU0.y = this.y;
                    g92VarU0.z = this.z;
                    g92VarU0.A = this.A;
                    g92VarU0.E = this.E;
                    g92VarU0.B = this.B;
                    g92VarU0.z0(this.F);
                    g92VarU0.C = f92Var.A;
                    g92VarU0.D = f92Var.D;
                    bool = f92Var.F;
                    if (bool != null) {
                        zBooleanValue = bool.booleanValue();
                    } else {
                        zBooleanValue = this.G;
                    }
                    g92VarU0.A0(zBooleanValue);
                    if (f92Var.E.isEmpty()) {
                        linkedHashMap = f92Var.E;
                        map = this.M;
                        if (map != null) {
                            for (Map.Entry entry : map.entrySet()) {
                                if (!linkedHashMap.containsKey(entry.getKey())) {
                                    linkedHashMap.put(entry.getKey(), entry.getValue());
                                }
                            }
                        }
                        if (linkedHashMap.size() == 1) {
                            g92VarU0.M = Collections.singletonMap(linkedHashMap.keySet().iterator().next(), linkedHashMap.values().iterator().next());
                        } else {
                            g92VarU0.M = linkedHashMap;
                        }
                    } else {
                        linkedHashMap = f92Var.E;
                        map = this.M;
                        if (map != null) {
                            while (r3.hasNext()) {
                                if (!linkedHashMap.containsKey(entry.getKey())) {
                                    linkedHashMap.put(entry.getKey(), entry.getValue());
                                }
                            }
                        }
                        if (linkedHashMap.size() == 1) {
                            g92VarU0.M = Collections.singletonMap(linkedHashMap.keySet().iterator().next(), linkedHashMap.values().iterator().next());
                        } else {
                            g92VarU0.M = linkedHashMap;
                        }
                    }
                    if (f92Var.x) {
                        e92Var = this.L;
                        if (e92Var == null) {
                            e92Var = this;
                        }
                        g92VarU0.L = e92Var.g(gk6VarC);
                    } else {
                        e92Var = this.L;
                        if (e92Var == null) {
                            e92Var = this;
                        }
                        g92VarU0.L = e92Var.g(gk6VarC);
                    }
                    if (f92Var.w) {
                        if (f92Var.k.e()) {
                            h2Var = this.I;
                            if (h2Var != null) {
                                g92VarU0.I = h2Var;
                                return g92VarU0;
                            }
                            g92VarU0.e0(r());
                            return g92VarU0;
                        }
                        g92VarU0.I = new h2((Object) this, (Object) gk6VarC, (byte) 9);
                    }
                    return g92VarU0;
                }
            } else {
                int i2 = 0;
                for (e73 e73Var6 : f92Var.r) {
                    s43 s43VarH3 = gk6VarC.h(e73Var6.getType(), yp6Var);
                    if (s43VarH3 != null) {
                        char c6 = c5;
                        int i3 = i2 + 1;
                        arrayList2.add(lf8.b(g92VarU0, s43VarH3, ((x01) e73Var6.t0()).r0(), e73Var6.getAnnotations(), i2));
                        zArr[c6] = (zArr[c6] ? 1 : 0) | (s43VarH3 != e73Var6.getType() ? (char) 1 : c6);
                        c5 = c6;
                        i2 = i3;
                    }
                }
                c = c5;
                e73Var = f92Var.s;
                if (e73Var != null) {
                    s43VarH2 = gk6VarC.h(e73Var.getType(), yp6Var);
                    if (s43VarH2 != null) {
                        f92Var.s.t0();
                        e73 e73Var7 = new e73(g92VarU0, new kw1(g92VarU0, s43VarH2), f92Var.s.getAnnotations());
                        boolean z5 = zArr[c];
                        if (s43VarH2 != f92Var.s.getType()) {
                            c4 = 1;
                        } else {
                            c4 = c;
                        }
                        zArr[c] = c4 | (z5 ? 1 : 0);
                        e73Var2 = e73Var7;
                    }
                } else {
                    e73Var2 = null;
                }
                e73Var3 = f92Var.t;
                if (e73Var3 != null) {
                    e73VarG = e73Var3.g(gk6VarC);
                    if (e73VarG != null) {
                        boolean z6 = zArr[c];
                        if (e73VarG != f92Var.t) {
                            c3 = 1;
                        } else {
                            c3 = c;
                        }
                        zArr[c] = (z6 ? 1 : 0) | c3;
                        e73Var4 = e73VarG;
                    }
                } else {
                    e73Var4 = null;
                }
                arrayListW0 = w0(g92VarU0, f92Var.q, gk6VarC, f92Var.z, f92Var.y, zArr);
                if (arrayListW0 != null && (s43VarH = gk6VarC.h(f92Var.u, yp6.o)) != null) {
                    boolean z7 = zArr[c];
                    if (s43VarH != f92Var.u) {
                        c2 = 1;
                    } else {
                        c2 = c;
                    }
                    z = (z7 ? 1 : 0) | c2;
                    zArr[c] = z;
                    if (z != 0 && f92Var.G) {
                        return this;
                    }
                    g92VarU0.x0(e73Var2, e73Var4, arrayList2, arrayList, arrayListW0, s43VarH, f92Var.m, f92Var.n);
                    g92VarU0.w = this.w;
                    g92VarU0.x = this.x;
                    g92VarU0.y = this.y;
                    g92VarU0.z = this.z;
                    g92VarU0.A = this.A;
                    g92VarU0.E = this.E;
                    g92VarU0.B = this.B;
                    g92VarU0.z0(this.F);
                    g92VarU0.C = f92Var.A;
                    g92VarU0.D = f92Var.D;
                    bool = f92Var.F;
                    if (bool != null) {
                        zBooleanValue = bool.booleanValue();
                    } else {
                        zBooleanValue = this.G;
                    }
                    g92VarU0.A0(zBooleanValue);
                    if (f92Var.E.isEmpty() || this.M != null) {
                        linkedHashMap = f92Var.E;
                        map = this.M;
                        if (map != null) {
                            while (r3.hasNext()) {
                                if (!linkedHashMap.containsKey(entry.getKey())) {
                                    linkedHashMap.put(entry.getKey(), entry.getValue());
                                }
                            }
                        }
                        if (linkedHashMap.size() == 1) {
                            g92VarU0.M = Collections.singletonMap(linkedHashMap.keySet().iterator().next(), linkedHashMap.values().iterator().next());
                        } else {
                            g92VarU0.M = linkedHashMap;
                        }
                    }
                    if (f92Var.x || this.L != null) {
                        e92Var = this.L;
                        if (e92Var == null) {
                            e92Var = this;
                        }
                        g92VarU0.L = e92Var.g(gk6VarC);
                    }
                    if (f92Var.w && !s0().r().isEmpty()) {
                        if (f92Var.k.e()) {
                            h2Var = this.I;
                            if (h2Var != null) {
                                g92VarU0.I = h2Var;
                                return g92VarU0;
                            }
                            g92VarU0.e0(r());
                            return g92VarU0;
                        }
                        g92VarU0.I = new h2((Object) this, (Object) gk6VarC, (byte) 9);
                    }
                    return g92VarU0;
                }
            }
        }
        return null;
    }

    @Override // com.aibrowser.runtime.f91
    public Object w(j91 j91Var, Object obj) {
        return j91Var.h(this, obj);
    }

    public void x0(e73 e73Var, e73 e73Var2, List list, List list2, List list3, s43 s43Var, fq3 fq3Var, uf1 uf1Var) {
        if (list == null) {
            B(5);
            throw null;
        }
        if (list2 == null) {
            B(6);
            throw null;
        }
        if (list3 == null) {
            B(7);
            throw null;
        }
        if (uf1Var == null) {
            B(8);
            throw null;
        }
        this.o = is0.j1(list2);
        this.p = is0.j1(list3);
        this.q = s43Var;
        this.u = fq3Var;
        this.v = uf1Var;
        this.s = e73Var;
        this.t = e73Var2;
        this.r = list;
        for (int i = 0; i < list2.size(); i++) {
            tj6 tj6Var = (tj6) list2.get(i);
            if (tj6Var.getIndex() != i) {
                StringBuilder sb = new StringBuilder();
                sb.append(tj6Var);
                int index = tj6Var.getIndex();
                sb.append(" index is ");
                sb.append(index);
                sb.append(" but position is ");
                sb.append(i);
                throw new IllegalStateException(sb.toString());
            }
        }
        for (int i2 = 0; i2 < list3.size(); i2++) {
            up6 up6Var = (up6) list3.get(i2);
            if (up6Var.p != i2) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(up6Var);
                int i3 = up6Var.p;
                sb2.append("index is ");
                sb2.append(i3);
                sb2.append(" but position is ");
                sb2.append(i2);
                throw new IllegalStateException(sb2.toString());
            }
        }
    }

    public final f92 y0(gk6 gk6Var) {
        if (gk6Var != null) {
            return new f92(this, gk6Var.a, q(), n(), e(), h(), K(), a0(), this.s, k());
        }
        B(24);
        throw null;
    }

    public void z0(boolean z) {
        this.F = z;
    }
}
