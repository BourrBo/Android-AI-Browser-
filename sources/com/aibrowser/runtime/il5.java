package com.aibrowser.runtime;

import android.view.MotionEvent;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class il5 {
    public static final rk5 a = lr0.L;

    public static final rk5 a() {
        return a;
    }

    public static final boolean b(to4 to4Var) {
        MotionEvent motionEventA;
        List list = to4Var.a;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (((ap4) list.get(i)).i != 2) {
                MotionEvent motionEventA2 = to4Var.a();
                if ((motionEventA2 == null || !motionEventA2.isFromSource(8194)) && ((motionEventA = to4Var.a()) == null || !motionEventA.isFromSource(1048584))) {
                    return false;
                }
            }
        }
        return true;
    }
}
