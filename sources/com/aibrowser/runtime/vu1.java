package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public enum vu1 {
    /* JADX INFO: Fake field, exist only in values array */
    EF1("Unresolved type for %s", true),
    /* JADX INFO: Fake field, exist only in values array */
    EF2("Unresolved type parameter type", true),
    /* JADX INFO: Fake field, exist only in values array */
    EF3("Unresolved class %s", true),
    m("Unresolved java class %s", true),
    /* JADX INFO: Fake field, exist only in values array */
    EF5("Unresolved declaration %s", true),
    n("Unresolved type for %s (arrayDimensions=%s)", true),
    /* JADX INFO: Fake field, exist only in values array */
    EF7("Unresolved type alias %s", false),
    /* JADX INFO: Fake field, exist only in values array */
    EF8("Return type for %s cannot be resolved", false),
    o("Return type for function cannot be resolved", false),
    /* JADX INFO: Fake field, exist only in values array */
    EF10("Return type for property %s cannot be resolved", false),
    /* JADX INFO: Fake field, exist only in values array */
    EF11("Return type for constructor %s cannot be resolved", false),
    /* JADX INFO: Fake field, exist only in values array */
    EF12("Implicit return type for function %s cannot be resolved", false),
    /* JADX INFO: Fake field, exist only in values array */
    EF13("Implicit return type for property %s cannot be resolved", false),
    /* JADX INFO: Fake field, exist only in values array */
    EF14("Implicit return type for property accessor %s cannot be resolved", false),
    /* JADX INFO: Fake field, exist only in values array */
    EF15("%s() return type", false),
    /* JADX INFO: Fake field, exist only in values array */
    EF1("Recursive type", false),
    p("Recursive type alias %s", false),
    /* JADX INFO: Fake field, exist only in values array */
    EF1("Recursive annotation's type", false),
    q("Cyclic upper bounds", false),
    r("Cyclic supertypes", false),
    /* JADX INFO: Fake field, exist only in values array */
    EF2("Cannot infer a lambda context receiver type", false),
    s("Cannot infer a lambda parameter type", false),
    t("Cannot infer a type variable %s", false),
    /* JADX INFO: Fake field, exist only in values array */
    EF1("Resolution error type (%s)", false),
    /* JADX INFO: Fake field, exist only in values array */
    EF2("Error expected type", false),
    /* JADX INFO: Fake field, exist only in values array */
    EF1("Error type for data flow", false),
    /* JADX INFO: Fake field, exist only in values array */
    EF2("Failed to reconstruct type %s", false),
    u("Unable to substitute type (%s)", false),
    v("Special DONT_CARE type", false),
    /* JADX INFO: Fake field, exist only in values array */
    EF1("Stub type %s", false),
    /* JADX INFO: Fake field, exist only in values array */
    EF2("Function placeholder type (arguments: %s)", false),
    /* JADX INFO: Fake field, exist only in values array */
    EF1("Error type for a compiler exception while analyzing %s", false),
    w("Error java flexible type with id %s. (%s..%s)", false),
    x("Error raw type %s", false),
    /* JADX INFO: Fake field, exist only in values array */
    EF2("Inconsistent type %s (parameters.size = %s, arguments.size = %s)", false),
    /* JADX INFO: Fake field, exist only in values array */
    EF1("Illegal type range for dynamic type %s..%s", false),
    y("Unknown type parameter %s. Please try recompiling module containing \"%s\"", false),
    z("Couldn't deserialize type parameter %s in %s", false),
    A("Inconsistent suspend function type in metadata with constructor %s", false),
    /* JADX INFO: Fake field, exist only in values array */
    EF1("Unexpected id of a flexible type %s. (%s..%s)", false),
    B("Unknown type", false),
    /* JADX INFO: Fake field, exist only in values array */
    EF1("No type specified for %s", false),
    /* JADX INFO: Fake field, exist only in values array */
    EF2("Loop range has no type", false),
    /* JADX INFO: Fake field, exist only in values array */
    EF1("Loop parameter has no type", false),
    /* JADX INFO: Fake field, exist only in values array */
    EF2("Missed a type for a value parameter %s", false),
    C("Missed a type argument for a type parameter %s", false),
    /* JADX INFO: Fake field, exist only in values array */
    EF2("Error type for parse error argument %s", false),
    /* JADX INFO: Fake field, exist only in values array */
    EF1("Error type for star projection directly passing as a call type argument", false),
    /* JADX INFO: Fake field, exist only in values array */
    EF2("Dynamic type in a not allowed context", false),
    /* JADX INFO: Fake field, exist only in values array */
    EF1("Not an annotation type %s in the annotation context", false),
    /* JADX INFO: Fake field, exist only in values array */
    EF2("Unit type returned by inc or dec", false),
    /* JADX INFO: Fake field, exist only in values array */
    EF1("Return not allowed", false),
    /* JADX INFO: Fake field, exist only in values array */
    EF2("Unresolved 'Parcel' type", true),
    /* JADX INFO: Fake field, exist only in values array */
    EF0("Kapt error type", false),
    /* JADX INFO: Fake field, exist only in values array */
    EF1("Error type for synthetic element", false),
    /* JADX INFO: Fake field, exist only in values array */
    EF0("Error type in ad hoc resolve for lighter classes", false),
    /* JADX INFO: Fake field, exist only in values array */
    EF1("Error expression type", false),
    /* JADX INFO: Fake field, exist only in values array */
    EF0("Error receiver type for %s", false),
    D("Error constant value %s", false),
    /* JADX INFO: Fake field, exist only in values array */
    EF0("Empty callable reference", false),
    /* JADX INFO: Fake field, exist only in values array */
    EF1("Unsupported callable reference type %s", false),
    /* JADX INFO: Fake field, exist only in values array */
    EF0("Error delegation type for %s", false),
    /* JADX INFO: Fake field, exist only in values array */
    EF1("Type is unavailable for declaration %s", false),
    /* JADX INFO: Fake field, exist only in values array */
    EF0("Error type parameter", false),
    /* JADX INFO: Fake field, exist only in values array */
    EF1("Error type projection", false),
    /* JADX INFO: Fake field, exist only in values array */
    EF0("Error super type", false),
    /* JADX INFO: Fake field, exist only in values array */
    EF1("Supertype of error type %s", false),
    E("Error property type", false),
    F("Error class", false),
    G("Type for error type constructor (%s)", false),
    H("Intersection of error types %s", false),
    I("Cannot compute erased upper bound of a type parameter %s", false),
    J("Unsigned type %s not found", false),
    K("Not found the corresponding enum class for given enum entry %s.%s", false),
    L("Not found recorded type for %s", false),
    /* JADX INFO: Fake field, exist only in values array */
    EF0("Descriptor not found for function %s", false),
    /* JADX INFO: Fake field, exist only in values array */
    EF1("Cannot build class type, descriptor not found for builder %s", false),
    /* JADX INFO: Fake field, exist only in values array */
    EF0("Cannot build type parameter type, descriptor not found for builder %s", false),
    M("Type for unmapped Java annotation target to Kotlin one", false),
    N("Unknown type for an array element of a java annotation argument", false),
    O("No fqName for annotation %s", false),
    /* JADX INFO: Fake field, exist only in values array */
    EF1100("No fqName for %s", false),
    /* JADX INFO: Fake field, exist only in values array */
    EF1113("Type for generated error expression", false);

    public final String k;
    public final boolean l;

    vu1(String str, boolean z2) {
        this.k = str;
        this.l = z2;
    }
}
