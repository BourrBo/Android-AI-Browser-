package com.aibrowser.runtime;

import java.util.LinkedList;
import java.util.Stack;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class sx5 implements o64 {
    public final /* synthetic */ byte a;

    public /* synthetic */ sx5(byte b) {
        this.a = b;
    }

    @Override // com.aibrowser.runtime.o64
    public final void a(ba1 ba1Var) {
        switch (this.a) {
            case 0:
                Stack stack = (Stack) ba1Var.m;
                Object objPop = stack.pop();
                Object objPop2 = stack.pop();
                stack.push(objPop);
                stack.push(objPop2);
                break;
            case 1:
                Stack stack2 = (Stack) ba1Var.m;
                int iIntValue = ((Number) stack2.pop()).intValue();
                if (iIntValue < 0) {
                    lw.n(ps4.h(iIntValue, "rangecheck: "));
                } else {
                    stack2.push(stack2.get((stack2.size() - iIntValue) - 1));
                }
                break;
            case 2:
                ((Stack) ba1Var.m).pop();
                break;
            default:
                Stack stack3 = (Stack) ba1Var.m;
                int iIntValue2 = ((Number) stack3.pop()).intValue();
                int iIntValue3 = ((Number) stack3.pop()).intValue();
                if (iIntValue2 != 0) {
                    if (iIntValue3 < 0) {
                        lw.n(ps4.h(iIntValue3, "rangecheck: "));
                    } else {
                        LinkedList linkedList = new LinkedList();
                        LinkedList linkedList2 = new LinkedList();
                        int i = 0;
                        if (iIntValue2 >= 0) {
                            int i2 = iIntValue3 - iIntValue2;
                            while (iIntValue2 > 0) {
                                linkedList.addFirst(stack3.pop());
                                iIntValue2--;
                            }
                            while (i < i2) {
                                linkedList2.addFirst(stack3.pop());
                                i++;
                            }
                            stack3.addAll(linkedList);
                            stack3.addAll(linkedList2);
                        } else {
                            int i3 = iIntValue3 + iIntValue2;
                            while (i < i3) {
                                linkedList2.addFirst(stack3.pop());
                                i++;
                            }
                            while (iIntValue2 < 0) {
                                linkedList.addFirst(stack3.pop());
                                iIntValue2++;
                            }
                            stack3.addAll(linkedList2);
                            stack3.addAll(linkedList);
                        }
                    }
                    break;
                }
                break;
        }
    }
}
