package com.google.ai.edge.litertlm;

import com.aibrowser.runtime.cv2;
import com.aibrowser.runtime.f35;
import com.aibrowser.runtime.gh4;
import com.aibrowser.runtime.il3;
import com.aibrowser.runtime.js0;
import com.aibrowser.runtime.kl3;
import com.aibrowser.runtime.m35;
import com.aibrowser.runtime.nl3;
import com.aibrowser.runtime.ps4;
import com.aibrowser.runtime.sm8;
import com.aibrowser.runtime.uy2;
import com.aibrowser.runtime.xn5;
import com.aibrowser.runtime.zu2;
import com.aibrowser.runtime.zy2;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0005\u001a\f\u0010\u0006\u001a\u00020\u0007*\u00020\u0007H\u0002\u001a\f\u0010\b\u001a\u00020\u0007*\u00020\u0007H\u0002¨\u0006\t"}, d2 = {"tool", "Lcom/google/ai/edge/litertlm/ToolProvider;", "toolSet", "Lcom/google/ai/edge/litertlm/ToolSet;", "openApiTool", "Lcom/google/ai/edge/litertlm/OpenApiTool;", "camelToSnakeCase", "", "snakeToCamelCase", "third_party.odml.litert_lm.kotlin.java.com.google.ai.edge.litertlm_litertlm-android"}, k = 2, mv = {2, 4, 0}, xi = 48)
public final class ToolKt {

    /* JADX INFO: renamed from: com.google.ai.edge.litertlm.ToolKt$tool$1 */
    /* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
    @Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u0010¢\u0006\u0002\b\u0006¨\u0006\u0007"}, d2 = {"com/google/ai/edge/litertlm/ToolKt$tool$1", "Lcom/google/ai/edge/litertlm/ToolProvider;", "provideTools", "", "", "Lcom/google/ai/edge/litertlm/InternalJsonTool;", "provideTools$third_party_odml_litert_lm_kotlin_java_com_google_ai_edge_litertlm_litertlm_android", "third_party.odml.litert_lm.kotlin.java.com.google.ai.edge.litertlm_litertlm-android"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class AnonymousClass1 extends ToolProvider {
        public AnonymousClass1() {
        }

        @Override // com.google.ai.edge.litertlm.ToolProvider
        public Map<String, InternalJsonTool> provideTools$third_party_odml_litert_lm_kotlin_java_com_google_ai_edge_litertlm_litertlm_android() {
            boolean convertCamelToSnakeCaseInToolDescription = ExperimentalFlags.INSTANCE.getConvertCamelToSnakeCaseInToolDescription();
            ArrayList arrayListD = uy2.d(f35.a.b(toolSet.getClass()));
            ArrayList<zy2> arrayList = new ArrayList();
            for (Object obj : arrayListD) {
                List annotations = ((zy2) obj).getAnnotations();
                if (annotations == null || !annotations.isEmpty()) {
                    Iterator it = annotations.iterator();
                    while (it.hasNext()) {
                        if (((Annotation) it.next()) instanceof Tool) {
                            arrayList.add(obj);
                            break;
                        }
                    }
                }
            }
            ToolSet toolSet = toolSet;
            ArrayList arrayList2 = new ArrayList(js0.p0(arrayList, 10));
            for (zy2 zy2Var : arrayList) {
                String name = zy2Var.getName();
                if (convertCamelToSnakeCaseInToolDescription) {
                    name = ToolKt.camelToSnakeCase(name);
                }
                arrayList2.add(new gh4(name, new ReflectionTool(toolSet, zy2Var, convertCamelToSnakeCaseInToolDescription)));
            }
            return il3.X(arrayList2);
        }
    }

    /* JADX INFO: renamed from: com.google.ai.edge.litertlm.ToolKt$tool$2 */
    /* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
    @Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u0010¢\u0006\u0002\b\u0006¨\u0006\u0007"}, d2 = {"com/google/ai/edge/litertlm/ToolKt$tool$2", "Lcom/google/ai/edge/litertlm/ToolProvider;", "provideTools", "", "", "Lcom/google/ai/edge/litertlm/InternalJsonTool;", "provideTools$third_party_odml_litert_lm_kotlin_java_com_google_ai_edge_litertlm_litertlm_android", "third_party.odml.litert_lm.kotlin.java.com.google.ai.edge.litertlm_litertlm-android"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class AnonymousClass2 extends ToolProvider {
        public AnonymousClass2() {
        }

        @Override // com.google.ai.edge.litertlm.ToolProvider
        public Map<String, InternalJsonTool> provideTools$third_party_odml_litert_lm_kotlin_java_com_google_ai_edge_litertlm_litertlm_android() {
            try {
                final zu2 zu2VarA = sm8.b(openApiTool.getToolDescriptionJsonString()).a();
                try {
                    String strB = zu2VarA.f("name").b();
                    strB.getClass();
                    final OpenApiTool openApiTool = openApiTool;
                    Map<String, InternalJsonTool> mapSingletonMap = Collections.singletonMap(strB, new InternalJsonTool() { // from class: com.google.ai.edge.litertlm.ToolKt$tool$2$provideTools$jsonTool$1
                        @Override // com.google.ai.edge.litertlm.InternalJsonTool
                        public Object execute(zu2 params) {
                            params.getClass();
                            return openApiTool.execute(params.toString());
                        }

                        @Override // com.google.ai.edge.litertlm.InternalJsonTool
                        /* JADX INFO: renamed from: getToolDescription, reason: from getter */
                        public zu2 get$toolDescription() {
                            return zu2VarA;
                        }
                    });
                    mapSingletonMap.getClass();
                    return mapSingletonMap;
                } catch (Throwable th) {
                    throw new ToolException(ps4.k("Failed to parse field \"name\" as String. ", th.getMessage()), th);
                }
            } catch (cv2 e) {
                throw new ToolException(ps4.k("Failed to parse JSON. ", e.getMessage()), e);
            }
        }
    }

    public static final String camelToSnakeCase(String str) {
        String lowerCase = new m35("(?<=[a-zA-Z])[A-Z]").f(str, new xn5((byte) 27)).toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        return lowerCase;
    }

    public static final CharSequence camelToSnakeCase$lambda$0(kl3 kl3Var) {
        kl3Var.getClass();
        String strGroup = ((nl3) kl3Var).a.group();
        strGroup.getClass();
        return "_".concat(strGroup);
    }

    private static final String snakeToCamelCase(String str) {
        return new m35("_([a-z])").f(str, new xn5((byte) 26));
    }

    public static final CharSequence snakeToCamelCase$lambda$0(kl3 kl3Var) {
        kl3Var.getClass();
        String strGroup = ((nl3) kl3Var).a.group();
        strGroup.getClass();
        String upperCase = strGroup.substring(1).toUpperCase(Locale.ROOT);
        upperCase.getClass();
        return upperCase;
    }

    public static final ToolProvider tool(ToolSet toolSet) {
        toolSet.getClass();
        return new ToolProvider() { // from class: com.google.ai.edge.litertlm.ToolKt.tool.1
            public AnonymousClass1() {
            }

            @Override // com.google.ai.edge.litertlm.ToolProvider
            public Map<String, InternalJsonTool> provideTools$third_party_odml_litert_lm_kotlin_java_com_google_ai_edge_litertlm_litertlm_android() {
                boolean convertCamelToSnakeCaseInToolDescription = ExperimentalFlags.INSTANCE.getConvertCamelToSnakeCaseInToolDescription();
                ArrayList arrayListD = uy2.d(f35.a.b(toolSet.getClass()));
                ArrayList<zy2> arrayList = new ArrayList();
                for (Object obj : arrayListD) {
                    List annotations = ((zy2) obj).getAnnotations();
                    if (annotations == null || !annotations.isEmpty()) {
                        Iterator it = annotations.iterator();
                        while (it.hasNext()) {
                            if (((Annotation) it.next()) instanceof Tool) {
                                arrayList.add(obj);
                                break;
                            }
                        }
                    }
                }
                ToolSet toolSet2 = toolSet;
                ArrayList arrayList2 = new ArrayList(js0.p0(arrayList, 10));
                for (zy2 zy2Var : arrayList) {
                    String name = zy2Var.getName();
                    if (convertCamelToSnakeCaseInToolDescription) {
                        name = ToolKt.camelToSnakeCase(name);
                    }
                    arrayList2.add(new gh4(name, new ReflectionTool(toolSet2, zy2Var, convertCamelToSnakeCaseInToolDescription)));
                }
                return il3.X(arrayList2);
            }
        };
    }

    public static final ToolProvider tool(OpenApiTool openApiTool) {
        openApiTool.getClass();
        return new ToolProvider() { // from class: com.google.ai.edge.litertlm.ToolKt.tool.2
            public AnonymousClass2() {
            }

            @Override // com.google.ai.edge.litertlm.ToolProvider
            public Map<String, InternalJsonTool> provideTools$third_party_odml_litert_lm_kotlin_java_com_google_ai_edge_litertlm_litertlm_android() {
                try {
                    final zu2 zu2VarA = sm8.b(openApiTool.getToolDescriptionJsonString()).a();
                    try {
                        String strB = zu2VarA.f("name").b();
                        strB.getClass();
                        final OpenApiTool openApiTool2 = openApiTool;
                        Map<String, InternalJsonTool> mapSingletonMap = Collections.singletonMap(strB, new InternalJsonTool() { // from class: com.google.ai.edge.litertlm.ToolKt$tool$2$provideTools$jsonTool$1
                            @Override // com.google.ai.edge.litertlm.InternalJsonTool
                            public Object execute(zu2 params) {
                                params.getClass();
                                return openApiTool2.execute(params.toString());
                            }

                            @Override // com.google.ai.edge.litertlm.InternalJsonTool
                            /* JADX INFO: renamed from: getToolDescription, reason: from getter */
                            public zu2 get$toolDescription() {
                                return zu2VarA;
                            }
                        });
                        mapSingletonMap.getClass();
                        return mapSingletonMap;
                    } catch (Throwable th) {
                        throw new ToolException(ps4.k("Failed to parse field \"name\" as String. ", th.getMessage()), th);
                    }
                } catch (cv2 e) {
                    throw new ToolException(ps4.k("Failed to parse JSON. ", e.getMessage()), e);
                }
            }
        };
    }
}
