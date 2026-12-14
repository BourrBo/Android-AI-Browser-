package com.aibrowser.runtime;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class q62 implements LayoutInflater.Factory2 {
    public final a72 k;

    public q62(a72 a72Var) {
        this.k = a72Var;
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean zIsAssignableFrom;
        h72 h72VarH;
        boolean zEquals = p62.class.getName().equals(str);
        a72 a72Var = this.k;
        if (zEquals) {
            return new p62(context, attributeSet, a72Var);
        }
        if ("fragment".equals(str)) {
            String attributeValue = attributeSet.getAttributeValue(null, "class");
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, hy4.a);
            if (attributeValue == null) {
                attributeValue = typedArrayObtainStyledAttributes.getString(0);
            }
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(1, -1);
            String string = typedArrayObtainStyledAttributes.getString(2);
            typedArrayObtainStyledAttributes.recycle();
            if (attributeValue != null) {
                try {
                    zIsAssignableFrom = l62.class.isAssignableFrom(u62.a(context.getClassLoader(), attributeValue));
                } catch (ClassNotFoundException unused) {
                    zIsAssignableFrom = false;
                }
                if (zIsAssignableFrom) {
                    int id = view != null ? view.getId() : 0;
                    if (id == -1 && resourceId == -1 && string == null) {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
                    }
                    l62 l62VarC = resourceId != -1 ? a72Var.C(resourceId) : null;
                    if (l62VarC == null && string != null) {
                        l62VarC = a72Var.D(string);
                    }
                    if (l62VarC == null && id != -1) {
                        l62VarC = a72Var.C(id);
                    }
                    if (l62VarC == null) {
                        u62 u62VarG = a72Var.G();
                        context.getClassLoader();
                        l62VarC = l62.y(u62VarG.a.w.Z, attributeValue);
                        l62VarC.x = true;
                        l62VarC.H = resourceId != 0 ? resourceId : id;
                        l62VarC.I = id;
                        l62VarC.J = string;
                        l62VarC.y = true;
                        l62VarC.D = a72Var;
                        n62 n62Var = a72Var.w;
                        l62VarC.E = n62Var;
                        Context context2 = n62Var.Z;
                        l62VarC.L();
                        h72VarH = a72Var.a(l62VarC);
                        if (a72.J(2)) {
                            Log.v("FragmentManager", "Fragment " + l62VarC + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    } else {
                        if (l62VarC.y) {
                            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
                        }
                        l62VarC.y = true;
                        l62VarC.D = a72Var;
                        n62 n62Var2 = a72Var.w;
                        l62VarC.E = n62Var2;
                        Context context3 = n62Var2.Z;
                        l62VarC.L();
                        h72VarH = a72Var.h(l62VarC);
                        if (a72.J(2)) {
                            Log.v("FragmentManager", "Retained Fragment " + l62VarC + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    }
                    ViewGroup viewGroup = (ViewGroup) view;
                    j72.d(l62VarC, viewGroup);
                    l62VarC.P = viewGroup;
                    h72VarH.k();
                    h72VarH.i();
                    lw.r(ps4.l("Fragment ", attributeValue, " did not create a view."));
                    return null;
                }
            }
        }
        return null;
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}
