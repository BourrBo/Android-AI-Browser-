package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Stack;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class kw implements o64 {
    public final /* synthetic */ byte a;

    public /* synthetic */ kw(byte b) {
        this.a = b;
    }

    @Override // com.aibrowser.runtime.o64
    public final void a(ba1 ba1Var) {
        switch (this.a) {
            case 0:
                Number numberY = ba1Var.y();
                boolean z = numberY instanceof Integer;
                Stack stack = (Stack) ba1Var.m;
                if (z) {
                    stack.push(Integer.valueOf(Math.abs(numberY.intValue())));
                    return;
                } else {
                    stack.push(Float.valueOf(Math.abs(numberY.floatValue())));
                    return;
                }
            case 1:
                Number numberY2 = ba1Var.y();
                Stack stack2 = (Stack) ba1Var.m;
                Number numberY3 = ba1Var.y();
                if (!(numberY3 instanceof Integer) || !(numberY2 instanceof Integer)) {
                    stack2.push(Float.valueOf(numberY2.floatValue() + numberY3.floatValue()));
                    return;
                }
                long jLongValue = numberY2.longValue() + numberY3.longValue();
                if (jLongValue < -2147483648L || jLongValue > 2147483647L) {
                    stack2.push(Float.valueOf(jLongValue));
                    return;
                } else {
                    stack2.push(Integer.valueOf((int) jLongValue));
                    return;
                }
            case 2:
                float degrees = ((float) Math.toDegrees((float) Math.atan2(ba1Var.z(), ba1Var.z()))) % 360.0f;
                if (degrees < 0.0f) {
                    degrees += 360.0f;
                }
                ((Stack) ba1Var.m).push(Float.valueOf(degrees));
                return;
            case 3:
                Number numberY4 = ba1Var.y();
                boolean z2 = numberY4 instanceof Integer;
                Stack stack3 = (Stack) ba1Var.m;
                if (z2) {
                    stack3.push(numberY4);
                    return;
                } else {
                    stack3.push(Float.valueOf((float) Math.ceil(numberY4.doubleValue())));
                    return;
                }
            case 4:
                ((Stack) ba1Var.m).push(Float.valueOf((float) Math.cos(Math.toRadians(ba1Var.z()))));
                return;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                ((Stack) ba1Var.m).push(Integer.valueOf(ba1Var.y().intValue()));
                return;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                ((Stack) ba1Var.m).push(Float.valueOf(ba1Var.y().floatValue()));
                return;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                ((Stack) ba1Var.m).push(Float.valueOf(ba1Var.y().floatValue() / ba1Var.y().floatValue()));
                return;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                ((Stack) ba1Var.m).push(Float.valueOf((float) Math.pow(ba1Var.y().doubleValue(), ba1Var.y().doubleValue())));
                return;
            case lo8.a /* 9 */:
                Number numberY5 = ba1Var.y();
                boolean z3 = numberY5 instanceof Integer;
                Stack stack4 = (Stack) ba1Var.m;
                if (z3) {
                    stack4.push(numberY5);
                    return;
                } else {
                    stack4.push(Float.valueOf((float) Math.floor(numberY5.doubleValue())));
                    return;
                }
            case lo8.b /* 10 */:
                Stack stack5 = (Stack) ba1Var.m;
                stack5.push(Integer.valueOf(((Integer) stack5.pop()).intValue() / ((Integer) stack5.pop()).intValue()));
                return;
            case 11:
                ((Stack) ba1Var.m).push(Float.valueOf((float) Math.log(ba1Var.y().doubleValue())));
                return;
            case lo8.c /* 12 */:
                ((Stack) ba1Var.m).push(Float.valueOf((float) Math.log10(ba1Var.y().doubleValue())));
                return;
            case 13:
                Stack stack6 = (Stack) ba1Var.m;
                stack6.push(Integer.valueOf(((Integer) stack6.pop()).intValue() % ((Integer) stack6.pop()).intValue()));
                return;
            case 14:
                Number numberY6 = ba1Var.y();
                Stack stack7 = (Stack) ba1Var.m;
                Number numberY7 = ba1Var.y();
                if (!(numberY7 instanceof Integer) || !(numberY6 instanceof Integer)) {
                    stack7.push(Float.valueOf((float) (numberY6.doubleValue() * numberY7.doubleValue())));
                    return;
                }
                long jLongValue2 = numberY6.longValue() * numberY7.longValue();
                if (jLongValue2 < -2147483648L || jLongValue2 > 2147483647L) {
                    stack7.push(Float.valueOf(jLongValue2));
                    return;
                } else {
                    stack7.push(Integer.valueOf((int) jLongValue2));
                    return;
                }
            case xb8.e /* 15 */:
                Number numberY8 = ba1Var.y();
                Stack stack8 = (Stack) ba1Var.m;
                if (!(numberY8 instanceof Integer)) {
                    stack8.push(Float.valueOf(-numberY8.floatValue()));
                    return;
                } else if (numberY8.intValue() == Integer.MIN_VALUE) {
                    stack8.push(Float.valueOf(-numberY8.floatValue()));
                    return;
                } else {
                    stack8.push(Integer.valueOf(-numberY8.intValue()));
                    return;
                }
            case 16:
                Number numberY9 = ba1Var.y();
                boolean z4 = numberY9 instanceof Integer;
                Stack stack9 = (Stack) ba1Var.m;
                if (z4) {
                    stack9.push(Integer.valueOf(numberY9.intValue()));
                    return;
                } else {
                    stack9.push(Float.valueOf(Math.round(numberY9.doubleValue())));
                    return;
                }
            case 17:
                ((Stack) ba1Var.m).push(Float.valueOf((float) Math.sin(Math.toRadians(ba1Var.z()))));
                return;
            case 18:
                float fZ = ba1Var.z();
                if (fZ >= 0.0f) {
                    ((Stack) ba1Var.m).push(Float.valueOf((float) Math.sqrt(fZ)));
                    return;
                } else {
                    lw.n("argument must be nonnegative");
                    return;
                }
            case 19:
                Stack stack10 = (Stack) ba1Var.m;
                Number numberY10 = ba1Var.y();
                Number numberY11 = ba1Var.y();
                if (!(numberY11 instanceof Integer) || !(numberY10 instanceof Integer)) {
                    stack10.push(Float.valueOf(numberY11.floatValue() - numberY10.floatValue()));
                    return;
                }
                long jLongValue3 = numberY11.longValue() - numberY10.longValue();
                if (jLongValue3 < -2147483648L || jLongValue3 > 2147483647L) {
                    stack10.push(Float.valueOf(jLongValue3));
                    return;
                } else {
                    stack10.push(Integer.valueOf((int) jLongValue3));
                    return;
                }
            case 20:
                Number numberY12 = ba1Var.y();
                boolean z5 = numberY12 instanceof Integer;
                Stack stack11 = (Stack) ba1Var.m;
                if (z5) {
                    stack11.push(Integer.valueOf(numberY12.intValue()));
                    return;
                } else {
                    stack11.push(Float.valueOf((int) numberY12.floatValue()));
                    return;
                }
            case 21:
                Stack stack12 = (Stack) ba1Var.m;
                int iIntValue = ((Integer) stack12.pop()).intValue();
                int iIntValue2 = ((Integer) stack12.pop()).intValue();
                if (iIntValue < 0) {
                    stack12.push(Integer.valueOf(iIntValue2 >> Math.abs(iIntValue)));
                    return;
                } else {
                    stack12.push(Integer.valueOf(iIntValue2 << iIntValue));
                    return;
                }
            case 22:
                ((Stack) ba1Var.m).push(Boolean.FALSE);
                return;
            case 23:
                Stack stack13 = (Stack) ba1Var.m;
                Object objPop = stack13.pop();
                if (objPop instanceof Boolean) {
                    stack13.push(Boolean.valueOf(!((Boolean) objPop).booleanValue()));
                    return;
                } else {
                    if (!(objPop instanceof Integer)) {
                        throw new ClassCastException("Operand must be bool or int");
                    }
                    stack13.push(Integer.valueOf(-((Integer) objPop).intValue()));
                    return;
                }
            case 24:
                ((Stack) ba1Var.m).push(Boolean.TRUE);
                return;
            case 25:
                Stack stack14 = (Stack) ba1Var.m;
                ln2 ln2Var = (ln2) stack14.pop();
                if (((Boolean) stack14.pop()).booleanValue()) {
                    ln2Var.a(ba1Var);
                    return;
                }
                return;
            case 26:
                Stack stack15 = (Stack) ba1Var.m;
                ln2 ln2Var2 = (ln2) stack15.pop();
                ln2 ln2Var3 = (ln2) stack15.pop();
                if (((Boolean) stack15.pop()).booleanValue()) {
                    ln2Var3.a(ba1Var);
                    return;
                } else {
                    ln2Var2.a(ba1Var);
                    return;
                }
            case 27:
                Stack stack16 = (Stack) ba1Var.m;
                stack16.push(Boolean.valueOf(b(stack16.pop(), stack16.pop())));
                return;
            case 28:
                Stack stack17 = (Stack) ba1Var.m;
                int iIntValue3 = ((Number) stack17.pop()).intValue();
                if (iIntValue3 > 0) {
                    int size = stack17.size();
                    stack17.addAll(new ArrayList(stack17.subList(size - iIntValue3, size)));
                    return;
                }
                return;
            default:
                Stack stack18 = (Stack) ba1Var.m;
                stack18.push(stack18.peek());
                return;
        }
    }

    public boolean b(Object obj, Object obj2) {
        if ((obj instanceof Number) && (obj2 instanceof Number)) {
            return ((Number) obj).floatValue() == ((Number) obj2).floatValue();
        }
        return obj.equals(obj2);
    }
}
