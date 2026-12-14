package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.HashMap;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v35 com.aibrowser.runtime.r43[], still in use, count: 1, list:
  (r1v35 com.aibrowser.runtime.r43[]) from 0x026a: CONSTRUCTOR (r2v9 com.aibrowser.runtime.wt1) = (r1v35 com.aibrowser.runtime.r43[]) A[MD:(java.lang.Enum[]):void (m)] (LINE:619) call: com.aibrowser.runtime.wt1.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class r43 {
    CLASS(true),
    ANNOTATION_CLASS(true),
    TYPE_PARAMETER(false),
    PROPERTY(true),
    FIELD(true),
    LOCAL_VARIABLE(true),
    VALUE_PARAMETER(true),
    CONSTRUCTOR(true),
    FUNCTION(true),
    PROPERTY_GETTER(true),
    PROPERTY_SETTER(true),
    TYPE(false),
    /* JADX INFO: Fake field, exist only in values array */
    EXPRESSION(false),
    FILE(false),
    /* JADX INFO: Fake field, exist only in values array */
    TYPEALIAS(false),
    /* JADX INFO: Fake field, exist only in values array */
    PROPERTY_PARAMETER(false),
    /* JADX INFO: Fake field, exist only in values array */
    STAR_PROJECTION(false),
    /* JADX INFO: Fake field, exist only in values array */
    PROPERTY_PARAMETER(false),
    CLASS_ONLY(false),
    OBJECT(false),
    STANDALONE_OBJECT(false),
    COMPANION_OBJECT(false),
    INTERFACE(false),
    ENUM_CLASS(false),
    ENUM_ENTRY(false),
    LOCAL_CLASS(false),
    /* JADX INFO: Fake field, exist only in values array */
    LOCAL_FUNCTION(false),
    /* JADX INFO: Fake field, exist only in values array */
    MEMBER_FUNCTION(false),
    /* JADX INFO: Fake field, exist only in values array */
    COMPANION_MEMBER_FUNCTION(false),
    /* JADX INFO: Fake field, exist only in values array */
    TOP_LEVEL_FUNCTION(false),
    /* JADX INFO: Fake field, exist only in values array */
    COMPANION_EXTENSION_FUNCTION(false),
    /* JADX INFO: Fake field, exist only in values array */
    MEMBER_PROPERTY(false),
    /* JADX INFO: Fake field, exist only in values array */
    COMPANION_MEMBER_PROPERTY(false),
    /* JADX INFO: Fake field, exist only in values array */
    MEMBER_PROPERTY_WITH_BACKING_FIELD(false),
    /* JADX INFO: Fake field, exist only in values array */
    MEMBER_PROPERTY_WITH_DELEGATE(false),
    /* JADX INFO: Fake field, exist only in values array */
    MEMBER_PROPERTY_WITHOUT_FIELD_OR_DELEGATE(false),
    /* JADX INFO: Fake field, exist only in values array */
    TOP_LEVEL_PROPERTY(false),
    /* JADX INFO: Fake field, exist only in values array */
    COMPANION_EXTENSION_PROPERTY(false),
    /* JADX INFO: Fake field, exist only in values array */
    TOP_LEVEL_PROPERTY_WITH_BACKING_FIELD(false),
    /* JADX INFO: Fake field, exist only in values array */
    TOP_LEVEL_PROPERTY_WITH_DELEGATE(false),
    /* JADX INFO: Fake field, exist only in values array */
    TOP_LEVEL_PROPERTY_WITHOUT_FIELD_OR_DELEGATE(false),
    /* JADX INFO: Fake field, exist only in values array */
    BACKING_FIELD(true),
    /* JADX INFO: Fake field, exist only in values array */
    INITIALIZER(false),
    /* JADX INFO: Fake field, exist only in values array */
    DESTRUCTURING_DECLARATION(false),
    /* JADX INFO: Fake field, exist only in values array */
    LAMBDA_EXPRESSION(false),
    /* JADX INFO: Fake field, exist only in values array */
    ANONYMOUS_FUNCTION(false),
    /* JADX INFO: Fake field, exist only in values array */
    OBJECT_LITERAL(false);

    public static final /* synthetic */ wt1 I;
    public static final HashMap l;
    public final boolean k;

    static {
        wt1 wt1Var = new wt1(r43VarArr);
        I = wt1Var;
        l = new HashMap();
        x0 x0Var = new x0(wt1Var, (byte) 0);
        while (x0Var.hasNext()) {
            r43 r43Var = (r43) x0Var.next();
            l.put(r43Var.name(), r43Var);
        }
        wt1 wt1Var2 = I;
        ArrayList arrayList = new ArrayList();
        wt1Var2.getClass();
        x0 x0Var2 = new x0(wt1Var2, (byte) 0);
        while (x0Var2.hasNext()) {
            Object next = x0Var2.next();
            if (((r43) next).k) {
                arrayList.add(next);
            }
        }
        is0.n1(arrayList);
        is0.n1(I);
        r43 r43Var2 = ANNOTATION_CLASS;
        r43 r43Var3 = CLASS;
        qp2.W(r43Var2, r43Var3);
        qp2.W(LOCAL_CLASS, r43Var3);
        qp2.W(CLASS_ONLY, r43Var3);
        r43 r43Var4 = COMPANION_OBJECT;
        r43 r43Var5 = OBJECT;
        qp2.W(r43Var4, r43Var5, r43Var3);
        qp2.W(STANDALONE_OBJECT, r43Var5, r43Var3);
        qp2.W(INTERFACE, r43Var3);
        qp2.W(ENUM_CLASS, r43Var3);
        r43 r43Var6 = ENUM_ENTRY;
        r43 r43Var7 = PROPERTY;
        r43 r43Var8 = FIELD;
        qp2.W(r43Var6, r43Var7, r43Var8);
        r43 r43Var9 = PROPERTY_SETTER;
        qp2.V(r43Var9);
        r43 r43Var10 = PROPERTY_GETTER;
        qp2.V(r43Var10);
        qp2.V(FUNCTION);
        r43 r43Var11 = FILE;
        qp2.V(r43Var11);
        rn rnVar = rn.CONSTRUCTOR_PARAMETER;
        r43 r43Var12 = VALUE_PARAMETER;
        il3.U(new gh4(rnVar, r43Var12), new gh4(rn.FIELD, r43Var8), new gh4(rn.PROPERTY, r43Var7), new gh4(rn.FILE, r43Var11), new gh4(rn.PROPERTY_GETTER, r43Var10), new gh4(rn.PROPERTY_SETTER, r43Var9), new gh4(rn.RECEIVER, r43Var12), new gh4(rn.SETTER_PARAMETER, r43Var12), new gh4(rn.PROPERTY_DELEGATE_FIELD, r43Var8));
    }

    public r43(boolean z) {
        super(str, i);
        this.k = z;
    }

    public static r43 valueOf(String str) {
        return (r43) Enum.valueOf(r43.class, str);
    }

    public static r43[] values() {
        return (r43[]) H.clone();
    }
}
