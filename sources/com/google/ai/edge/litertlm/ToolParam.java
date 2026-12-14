package com.google.ai.edge.litertlm;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
@Target({ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\u0002\u0018\u00002\u00020\u0001B\b\u0012\u0006\u0010\u0002\u001a\u00020\u0003R\u000f\u0010\u0002\u001a\u00020\u0003¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0004Ê\u0001\u0012\b\u0006\u0012\u000e\b\u0007\u0012\n\b\fJ\u0006\b\n0\b8\tÊ\u0001\u000e\b\n\u0012\n\b\u000b\u0012\u0006\b\n0\f8\r¨\u0006\u0005"}, d2 = {"Lcom/google/ai/edge/litertlm/ToolParam;", "", "description", "", "()Ljava/lang/String;", "third_party.odml.litert_lm.kotlin.java.com.google.ai.edge.litertlm_litertlm-android", "Lkotlin/annotation/Target;", "allowedTargets", "Lkotlin/annotation/AnnotationTarget;", "VALUE_PARAMETER", "Lkotlin/annotation/Retention;", "value", "Lkotlin/annotation/AnnotationRetention;", "RUNTIME"}, k = 1, mv = {2, 4, 0}, xi = 48)
public @interface ToolParam {
    String description();
}
