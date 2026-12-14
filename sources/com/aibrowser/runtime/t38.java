package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class t38 {
    public static final s43 a(tj6 tj6Var) throws fk6 {
        tj6Var.getClass();
        f91 f91VarQ = tj6Var.q();
        f91VarQ.getClass();
        boolean z = f91VarQ instanceof qq0;
        yp6 yp6Var = yp6.o;
        if (z) {
            List listG = ((qq0) f91VarQ).m().g();
            listG.getClass();
            ArrayList arrayList = new ArrayList(js0.p0(listG, 10));
            Iterator it = listG.iterator();
            while (it.hasNext()) {
                arrayList.add(((tj6) it.next()).m());
            }
            List upperBounds = tj6Var.getUpperBounds();
            upperBounds.getClass();
            y23 y23VarE = tf1.e(tj6Var);
            s43 s43VarH = new gk6(new ky5(arrayList, (byte) 0)).h((s43) is0.D0(upperBounds), yp6Var);
            return s43VarH == null ? y23VarE.n() : s43VarH;
        }
        if (!(f91VarQ instanceof e92)) {
            lw.n("Unsupported descriptor type to build star projection type based on type parameters of it");
            return null;
        }
        List typeParameters = ((e92) f91VarQ).getTypeParameters();
        typeParameters.getClass();
        ArrayList arrayList2 = new ArrayList(js0.p0(typeParameters, 10));
        Iterator it2 = typeParameters.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((tj6) it2.next()).m());
        }
        List upperBounds2 = tj6Var.getUpperBounds();
        upperBounds2.getClass();
        y23 y23VarE2 = tf1.e(tj6Var);
        s43 s43VarH2 = new gk6(new ky5(arrayList2, (byte) 0)).h((s43) is0.D0(upperBounds2), yp6Var);
        return s43VarH2 == null ? y23VarE2.n() : s43VarH2;
    }

    public static final void b(gy2 gy2Var, String str) {
        String string;
        gy2Var.getClass();
        String str2 = "in the polymorphic scope of '" + gy2Var.C() + '\'';
        if (str == null) {
            string = ps4.f('.', "Class discriminator was missing and no default serializers were registered ", str2);
        } else {
            StringBuilder sbR = ps4.r("Serializer for subclass '", str, "' is not found ", str2, ".\nCheck if class with serial name '");
            l8.o(sbR, str, "' exists and serializer is registered in a corresponding SerializersModule.\nTo be registered automatically, class '", str, "' has to be '@Serializable', and the base class '");
            sbR.append(gy2Var.C());
            sbR.append("' has to be sealed and '@Serializable'.");
            string = sbR.toString();
        }
        throw new un5(string);
    }
}
