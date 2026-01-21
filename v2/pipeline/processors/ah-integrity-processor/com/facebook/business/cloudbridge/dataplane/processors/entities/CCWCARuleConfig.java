/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.Gson
 *  com.google.gson.GsonBuilder
 *  kotlin.Metadata
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.IntRange
 *  kotlin.ranges.RangesKt
 *  kotlin.text.Regex
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.dataplane.processors.entities;

import com.facebook.business.cloudbridge.dataplane.processors.entities.ConditionDeserializer;
import com.facebook.business.cloudbridge.dataplane.processors.entities.OrCondition;
import com.facebook.business.cloudbridge.dataplane.processors.entities.RuleCondition;
import com.facebook.business.cloudbridge.dataplane.processors.entities.RuleDefinition;
import com.facebook.business.cloudbridge.dataplane.processors.entities.SingleCondition;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cBS\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\b\u00a2\u0006\u0002\u0010\u000bJ\u0011\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0011\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0011\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0017\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\bH\u00c6\u0003JW\u0010\u0016\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\bH\u00c6\u0001J\u0013\u0010\u0017\u001a\u00020\n2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0019\u001a\u00020\u001aH\u00d6\u0001J\t\u0010\u001b\u001a\u00020\tH\u00d6\u0001R\u001f\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000f\u00a8\u0006\u001d"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/processors/entities/CCWCARuleConfig;", "", "ccRules", "", "Lcom/facebook/business/cloudbridge/dataplane/processors/entities/RuleDefinition;", "wcaRules", "valueRules", "blacklistedIframeReferrers", "", "", "", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/Map;)V", "getBlacklistedIframeReferrers", "()Ljava/util/Map;", "getCcRules", "()Ljava/util/List;", "getValueRules", "getWcaRules", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "Companion", "signals.cloudbridge.v2.pipeline.processors.ah-integrity-processor.jar-java17"})
public final class CCWCARuleConfig {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @Nullable
    private final List<RuleDefinition> ccRules;
    @Nullable
    private final List<RuleDefinition> wcaRules;
    @Nullable
    private final List<RuleDefinition> valueRules;
    @Nullable
    private final Map<String, Boolean> blacklistedIframeReferrers;

    public CCWCARuleConfig(@Nullable List<RuleDefinition> ccRules, @Nullable List<RuleDefinition> wcaRules, @Nullable List<RuleDefinition> valueRules, @Nullable Map<String, Boolean> blacklistedIframeReferrers) {
        this.ccRules = ccRules;
        this.wcaRules = wcaRules;
        this.valueRules = valueRules;
        this.blacklistedIframeReferrers = blacklistedIframeReferrers;
    }

    public /* synthetic */ CCWCARuleConfig(List list, List list2, List list3, Map map, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            list = null;
        }
        if ((n & 2) != 0) {
            list2 = null;
        }
        if ((n & 4) != 0) {
            list3 = null;
        }
        if ((n & 8) != 0) {
            map = null;
        }
        this(list, list2, list3, map);
    }

    @Nullable
    public final List<RuleDefinition> getCcRules() {
        return this.ccRules;
    }

    @Nullable
    public final List<RuleDefinition> getWcaRules() {
        return this.wcaRules;
    }

    @Nullable
    public final List<RuleDefinition> getValueRules() {
        return this.valueRules;
    }

    @Nullable
    public final Map<String, Boolean> getBlacklistedIframeReferrers() {
        return this.blacklistedIframeReferrers;
    }

    @Nullable
    public final List<RuleDefinition> component1() {
        return this.ccRules;
    }

    @Nullable
    public final List<RuleDefinition> component2() {
        return this.wcaRules;
    }

    @Nullable
    public final List<RuleDefinition> component3() {
        return this.valueRules;
    }

    @Nullable
    public final Map<String, Boolean> component4() {
        return this.blacklistedIframeReferrers;
    }

    @NotNull
    public final CCWCARuleConfig copy(@Nullable List<RuleDefinition> ccRules, @Nullable List<RuleDefinition> wcaRules, @Nullable List<RuleDefinition> valueRules, @Nullable Map<String, Boolean> blacklistedIframeReferrers) {
        return new CCWCARuleConfig(ccRules, wcaRules, valueRules, blacklistedIframeReferrers);
    }

    public static /* synthetic */ CCWCARuleConfig copy$default(CCWCARuleConfig cCWCARuleConfig, List list, List list2, List list3, Map map, int n, Object object) {
        if ((n & 1) != 0) {
            list = cCWCARuleConfig.ccRules;
        }
        if ((n & 2) != 0) {
            list2 = cCWCARuleConfig.wcaRules;
        }
        if ((n & 4) != 0) {
            list3 = cCWCARuleConfig.valueRules;
        }
        if ((n & 8) != 0) {
            map = cCWCARuleConfig.blacklistedIframeReferrers;
        }
        return cCWCARuleConfig.copy(list, list2, list3, map);
    }

    @NotNull
    public String toString() {
        return "CCWCARuleConfig(ccRules=" + this.ccRules + ", wcaRules=" + this.wcaRules + ", valueRules=" + this.valueRules + ", blacklistedIframeReferrers=" + this.blacklistedIframeReferrers + ")";
    }

    public int hashCode() {
        int result = this.ccRules == null ? 0 : ((Object)this.ccRules).hashCode();
        result = result * 31 + (this.wcaRules == null ? 0 : ((Object)this.wcaRules).hashCode());
        result = result * 31 + (this.valueRules == null ? 0 : ((Object)this.valueRules).hashCode());
        result = result * 31 + (this.blacklistedIframeReferrers == null ? 0 : ((Object)this.blacklistedIframeReferrers).hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CCWCARuleConfig)) {
            return false;
        }
        CCWCARuleConfig cCWCARuleConfig = (CCWCARuleConfig)other;
        if (!Intrinsics.areEqual(this.ccRules, cCWCARuleConfig.ccRules)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.wcaRules, cCWCARuleConfig.wcaRules)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.valueRules, cCWCARuleConfig.valueRules)) {
            return false;
        }
        return Intrinsics.areEqual(this.blacklistedIframeReferrers, cCWCARuleConfig.blacklistedIframeReferrers);
    }

    public CCWCARuleConfig() {
        this(null, null, null, null, 15, null);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0007J(\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\nH\u0002J\u0016\u0010\u000e\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u0010J\u0016\u0010\u0011\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u0012J\u0015\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\nH\u0000\u00a2\u0006\u0002\b\u0015J\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\n\u00a8\u0006\u0019"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/processors/entities/CCWCARuleConfig$Companion;", "", "()V", "matchAnyValue", "", "fieldValue", "ruleCondition", "Lcom/facebook/business/cloudbridge/dataplane/processors/entities/RuleCondition;", "matchCondition", "fieldVal", "", "ruleVal", "op", "fieldName", "matchOrCondition", "rule", "Lcom/facebook/business/cloudbridge/dataplane/processors/entities/OrCondition;", "matchSingleCondition", "Lcom/facebook/business/cloudbridge/dataplane/processors/entities/SingleCondition;", "normalizeUrlValue", "urlVal", "normalizeUrlValue$signals_cloudbridge_v2_pipeline_processors_ah_integrity_processor_jar_java17", "parseCCWCAConfig", "Lcom/facebook/business/cloudbridge/dataplane/processors/entities/CCWCARuleConfig;", "configJSON", "signals.cloudbridge.v2.pipeline.processors.ah-integrity-processor.jar-java17"})
    @SourceDebugExtension(value={"SMAP\nCCWCARuleConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CCWCARuleConfig.kt\ncom/facebook/business/cloudbridge/dataplane/processors/entities/CCWCARuleConfig$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,136:1\n1755#2,3:137\n1755#2,3:141\n1#3:140\n*S KotlinDebug\n*F\n+ 1 CCWCARuleConfig.kt\ncom/facebook/business/cloudbridge/dataplane/processors/entities/CCWCARuleConfig$Companion\n*L\n92#1:137,3\n115#1:141,3\n*E\n"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final CCWCARuleConfig parseCCWCAConfig(@NotNull String configJSON) {
            Intrinsics.checkNotNullParameter((Object)configJSON, (String)"configJSON");
            Gson gson = new GsonBuilder().registerTypeAdapter((Type)((Object)RuleCondition.class), (Object)new ConditionDeserializer()).create();
            Object object = gson.fromJson(configJSON, CCWCARuleConfig.class);
            Intrinsics.checkNotNullExpressionValue((Object)object, (String)"fromJson(...)");
            return (CCWCARuleConfig)object;
        }

        @NotNull
        public final String normalizeUrlValue$signals_cloudbridge_v2_pipeline_processors_ah_integrity_processor_jar_java17(@NotNull String urlVal) {
            Intrinsics.checkNotNullParameter((Object)urlVal, (String)"urlVal");
            Object[] objectArray = new String[]{"http://", "https://", "www."};
            List prefixesToDelete = CollectionsKt.listOf((Object[])objectArray);
            String string = urlVal.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue((Object)string, (String)"toLowerCase(...)");
            String url = string;
            for (String prefix : prefixesToDelete) {
                if (!StringsKt.startsWith$default((String)url, (String)prefix, (boolean)false, (int)2, null) || url.length() <= prefix.length()) continue;
                url = StringsKt.slice((String)url, (IntRange)RangesKt.until((int)prefix.length(), (int)url.length()));
            }
            CharSequence charSequence = url;
            Regex regex = new Regex("/+$");
            String string2 = "";
            return regex.replace(charSequence, string2);
        }

        private final boolean matchCondition(String fieldVal, String ruleVal, String op, String fieldName) {
            return switch (op) {
                case "contains" -> StringsKt.contains$default((CharSequence)fieldVal, (CharSequence)ruleVal, (boolean)false, (int)2, null);
                case "not_contains" -> {
                    if (!StringsKt.contains$default((CharSequence)fieldVal, (CharSequence)ruleVal, (boolean)false, (int)2, null)) {
                        yield true;
                    }
                    yield false;
                }
                case "i_contains" -> {
                    String v1 = fieldVal.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue((Object)v1, (String)"toLowerCase(...)");
                    CharSequence v2 = v1;
                    String v3 = ruleVal.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue((Object)v3, (String)"toLowerCase(...)");
                    yield StringsKt.contains$default((CharSequence)v2, (CharSequence)v3, (boolean)false, (int)2, null);
                }
                case "i_not_contains" -> {
                    String v4 = fieldVal.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue((Object)v4, (String)"toLowerCase(...)");
                    CharSequence v5 = v4;
                    String v6 = ruleVal.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue((Object)v6, (String)"toLowerCase(...)");
                    if (!StringsKt.contains$default((CharSequence)v5, (CharSequence)v6, (boolean)false, (int)2, null)) {
                        yield true;
                    }
                    yield false;
                }
                case "regex_match" -> new Regex(ruleVal).matches((CharSequence)fieldVal);
                case "==", "eq", "=" -> {
                    String v7 = fieldName.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue((Object)v7, (String)"toLowerCase(...)");
                    if (Intrinsics.areEqual((Object)v7, (Object)"url")) {
                        String normalizedFieldVal = this.normalizeUrlValue$signals_cloudbridge_v2_pipeline_processors_ah_integrity_processor_jar_java17(fieldVal);
                        String normalizedRuleVal = this.normalizeUrlValue$signals_cloudbridge_v2_pipeline_processors_ah_integrity_processor_jar_java17(ruleVal);
                        yield Intrinsics.areEqual((Object)normalizedFieldVal, (Object)normalizedRuleVal);
                    }
                    yield Intrinsics.areEqual((Object)fieldVal, (Object)ruleVal);
                }
                case "neq", "ne", "!=" -> {
                    String v8 = fieldName.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue((Object)v8, (String)"toLowerCase(...)");
                    if (Intrinsics.areEqual((Object)v8, (Object)"url")) {
                        String normalizedRuleVal;
                        String normalizedFieldVal = this.normalizeUrlValue$signals_cloudbridge_v2_pipeline_processors_ah_integrity_processor_jar_java17(fieldVal);
                        if (!Intrinsics.areEqual((Object)normalizedFieldVal, (Object)(normalizedRuleVal = this.normalizeUrlValue$signals_cloudbridge_v2_pipeline_processors_ah_integrity_processor_jar_java17(ruleVal)))) {
                            yield true;
                        }
                        yield false;
                    }
                    if (!Intrinsics.areEqual((Object)fieldVal, (Object)ruleVal)) {
                        yield true;
                    }
                    yield false;
                }
                case "lt", "<" -> {
                    if (Double.parseDouble(fieldVal) < Double.parseDouble(ruleVal)) {
                        yield true;
                    }
                    yield false;
                }
                case "<=", "lte", "le" -> {
                    if (Double.parseDouble(fieldVal) <= Double.parseDouble(ruleVal)) {
                        yield true;
                    }
                    yield false;
                }
                case "gt", ">" -> {
                    if (Double.parseDouble(fieldVal) > Double.parseDouble(ruleVal)) {
                        yield true;
                    }
                    yield false;
                }
                case "gte", "ge", ">=" -> {
                    if (Double.parseDouble(fieldVal) >= Double.parseDouble(ruleVal)) {
                        yield true;
                    }
                    yield false;
                }
                case "starts_with" -> StringsKt.startsWith$default((String)fieldVal, (String)ruleVal, (boolean)false, (int)2, null);
                case "i_starts_with" -> {
                    String v9 = fieldVal.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue((Object)v9, (String)"toLowerCase(...)");
                    String v10 = ruleVal.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue((Object)v10, (String)"toLowerCase(...)");
                    yield StringsKt.startsWith$default((String)v9, (String)v10, (boolean)false, (int)2, null);
                }
                case "i_str_eq" -> {
                    String v11 = fieldVal.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue((Object)v11, (String)"toLowerCase(...)");
                    String v12 = ruleVal.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue((Object)v12, (String)"toLowerCase(...)");
                    yield Intrinsics.areEqual((Object)v11, (Object)v12);
                }
                case "i_str_neq" -> {
                    String v13 = fieldVal.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue((Object)v13, (String)"toLowerCase(...)");
                    String v14 = ruleVal.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue((Object)v14, (String)"toLowerCase(...)");
                    if (!Intrinsics.areEqual((Object)v13, (Object)v14)) {
                        yield true;
                    }
                    yield false;
                }
                default -> false;
            };
        }

        public final boolean matchOrCondition(@NotNull String fieldVal, @NotNull OrCondition rule) {
            Object object;
            Object $this$matchOrCondition_u24lambda_u241;
            Intrinsics.checkNotNullParameter((Object)fieldVal, (String)"fieldVal");
            Intrinsics.checkNotNullParameter((Object)rule, (String)"rule");
            String op = rule.getOperator();
            List<String> ruleVals = rule.getFieldValues();
            Object object2 = this;
            try {
                boolean bl;
                block7: {
                    $this$matchOrCondition_u24lambda_u241 = object2;
                    boolean bl2 = false;
                    Iterable $this$any$iv = ruleVals;
                    boolean $i$f$any = false;
                    if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                        bl = false;
                    } else {
                        for (Object element$iv : $this$any$iv) {
                            String ruleVal = (String)element$iv;
                            boolean bl3 = false;
                            if (!super.matchCondition(fieldVal, ruleVal, op, rule.getFieldName())) continue;
                            bl = true;
                            break block7;
                        }
                        bl = false;
                    }
                }
                $this$matchOrCondition_u24lambda_u241 = Result.constructor-impl((Object)bl);
            }
            catch (Throwable bl2) {
                $this$matchOrCondition_u24lambda_u241 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)bl2));
            }
            object2 = $this$matchOrCondition_u24lambda_u241;
            Throwable throwable = Result.exceptionOrNull-impl((Object)object2);
            if (throwable == null) {
                object = object2;
            } else {
                Throwable it = throwable;
                boolean bl = false;
                object = false;
            }
            return (Boolean)object;
        }

        public final boolean matchSingleCondition(@NotNull String fieldVal, @NotNull SingleCondition rule) {
            Object object;
            Object $this$matchSingleCondition_u24lambda_u243;
            Intrinsics.checkNotNullParameter((Object)fieldVal, (String)"fieldVal");
            Intrinsics.checkNotNullParameter((Object)rule, (String)"rule");
            String op = rule.getOperator();
            String ruleVal = rule.getFieldValue();
            Object object2 = this;
            try {
                $this$matchSingleCondition_u24lambda_u243 = object2;
                boolean bl = false;
                $this$matchSingleCondition_u24lambda_u243 = Result.constructor-impl((Object)super.matchCondition(fieldVal, ruleVal, op, rule.getFieldName()));
            }
            catch (Throwable bl) {
                $this$matchSingleCondition_u24lambda_u243 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)bl));
            }
            object2 = $this$matchSingleCondition_u24lambda_u243;
            Throwable throwable = Result.exceptionOrNull-impl((Object)object2);
            if (throwable == null) {
                object = object2;
            } else {
                Throwable it = throwable;
                boolean bl = false;
                object = false;
            }
            return (Boolean)object;
        }

        /*
         * Enabled force condition propagation
         * Lifted jumps to return sites
         */
        public final boolean matchAnyValue(@NotNull Object fieldValue, @NotNull RuleCondition ruleCondition) {
            boolean bl;
            Intrinsics.checkNotNullParameter((Object)fieldValue, (String)"fieldValue");
            Intrinsics.checkNotNullParameter((Object)ruleCondition, (String)"ruleCondition");
            if (fieldValue instanceof List) {
                boolean bl2;
                Iterable $this$any$iv = (Iterable)fieldValue;
                boolean $i$f$any = false;
                if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                    return false;
                }
                Iterator iterator = $this$any$iv.iterator();
                do {
                    Object element$iv;
                    if (!iterator.hasNext()) return false;
                    Object item = element$iv = iterator.next();
                    boolean bl3 = false;
                    if (item != null) {
                        Object it;
                        boolean bl4 = false;
                        RuleCondition ruleCondition2 = ruleCondition;
                        if (ruleCondition2 instanceof SingleCondition) {
                            bl2 = Companion.matchSingleCondition(it.toString(), (SingleCondition)ruleCondition);
                            continue;
                        }
                        if (!(ruleCondition2 instanceof OrCondition)) throw new NoWhenBranchMatchedException();
                        bl2 = Companion.matchOrCondition(it.toString(), (OrCondition)ruleCondition);
                        continue;
                    }
                    bl2 = false;
                } while (!bl2);
                return true;
            }
            String stringValue = fieldValue.toString();
            RuleCondition ruleCondition3 = ruleCondition;
            if (ruleCondition3 instanceof SingleCondition) {
                bl = this.matchSingleCondition(stringValue, (SingleCondition)ruleCondition);
                return bl;
            } else {
                if (!(ruleCondition3 instanceof OrCondition)) throw new NoWhenBranchMatchedException();
                bl = this.matchOrCondition(stringValue, (OrCondition)ruleCondition);
            }
            return bl;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

