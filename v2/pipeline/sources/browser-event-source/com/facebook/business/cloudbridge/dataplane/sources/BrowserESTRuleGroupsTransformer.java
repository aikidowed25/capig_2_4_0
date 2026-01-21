/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.pipeline.source.ahPixel.vos.EventRuleGroupVO
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.ConditionActionType
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.ConditionExtractorType
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.ConditionGroupType
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.ConditionOperatorType
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.ConditionTargetType
 *  io.vertx.core.json.Json
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.dataplane.sources;

import com.facebook.business.cloudbridge.dataplane.routes.eventSetupTool.ESTUtils;
import com.facebook.business.cloudbridge.pipeline.source.ahPixel.vos.EventRuleGroupVO;
import com.facebook.business.cloudbridge.storage.config.dataobjects.ConditionActionType;
import com.facebook.business.cloudbridge.storage.config.dataobjects.ConditionExtractorType;
import com.facebook.business.cloudbridge.storage.config.dataobjects.ConditionGroupType;
import com.facebook.business.cloudbridge.storage.config.dataobjects.ConditionOperatorType;
import com.facebook.business.cloudbridge.storage.config.dataobjects.ConditionTargetType;
import io.vertx.core.json.Json;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0005\u0015\u0016\u0017\u0018\u0019B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002J\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\nJ\u000e\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\rJ\u000e\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001a"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/sources/BrowserESTRuleGroupsTransformer;", "", "estUtils", "Lcom/facebook/business/cloudbridge/dataplane/routes/eventSetupTool/ESTUtils;", "(Lcom/facebook/business/cloudbridge/dataplane/routes/eventSetupTool/ESTUtils;)V", "convertToClientSideCondition", "Lcom/facebook/business/cloudbridge/dataplane/sources/BrowserESTRuleGroupsTransformer$ClientSideCondition;", "condition", "Lcom/facebook/business/cloudbridge/dataplane/sources/BrowserESTRuleGroupsTransformer$CloudbridgeCondition;", "convertToClientSideESTRuleGroups", "", "Lcom/facebook/business/cloudbridge/dataplane/sources/BrowserESTRuleGroupsTransformer$ClientSideRuleGroup;", "ruleGroups", "Lcom/facebook/business/cloudbridge/pipeline/source/ahPixel/vos/EventRuleGroupVO;", "convertToClientSideRuleGroup", "rule", "convertToCloudbridgeCondition", "convertToCloudbridgeConditionGroups", "Lcom/facebook/business/cloudbridge/dataplane/sources/BrowserESTRuleGroupsTransformer$CloudbridgeConditionGroups;", "conditionGroups", "Lcom/facebook/business/cloudbridge/dataplane/sources/BrowserESTRuleGroupsTransformer$ClientSideConditionGroups;", "ClientSideCondition", "ClientSideConditionGroups", "ClientSideRuleGroup", "CloudbridgeCondition", "CloudbridgeConditionGroups", "signals.cloudbridge.v2.pipeline.sources.browser-event-source.jar-java17"})
@SourceDebugExtension(value={"SMAP\nBrowserESTRuleGroupsTransformer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BrowserESTRuleGroupsTransformer.kt\ncom/facebook/business/cloudbridge/dataplane/sources/BrowserESTRuleGroupsTransformer\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,110:1\n1557#2:111\n1628#2,3:112\n1557#2:115\n1628#2,3:116\n1557#2:119\n1628#2,3:120\n*S KotlinDebug\n*F\n+ 1 BrowserESTRuleGroupsTransformer.kt\ncom/facebook/business/cloudbridge/dataplane/sources/BrowserESTRuleGroupsTransformer\n*L\n79#1:111\n79#1:112,3\n88#1:115\n88#1:116,3\n107#1:119\n107#1:120,3\n*E\n"})
public final class BrowserESTRuleGroupsTransformer {
    @NotNull
    private final ESTUtils estUtils;

    @Inject
    public BrowserESTRuleGroupsTransformer(@NotNull ESTUtils estUtils) {
        Intrinsics.checkNotNullParameter((Object)estUtils, (String)"estUtils");
        this.estUtils = estUtils;
    }

    private final ClientSideCondition convertToClientSideCondition(CloudbridgeCondition condition) {
        return new ClientSideCondition(ConditionActionType.Companion.fromInt(condition.getAction()), ConditionExtractorType.Companion.fromInt(condition.getExtractor()), ConditionOperatorType.Companion.fromInt(condition.getOperator()), ConditionTargetType.Companion.fromInt(condition.getTargetType()), condition.getValue());
    }

    @NotNull
    public final CloudbridgeCondition convertToCloudbridgeCondition(@NotNull ClientSideCondition condition) {
        Intrinsics.checkNotNullParameter((Object)condition, (String)"condition");
        if (!this.estUtils.isValidInputString(condition.getValue())) {
            throw new Exception("Invalid input for condition value");
        }
        return new CloudbridgeCondition(condition.getAction().getValue(), condition.getExtractor().getValue(), condition.getOperator().getValue(), condition.getTarget_type().getValue(), condition.getValue());
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    public final CloudbridgeConditionGroups convertToCloudbridgeConditionGroups(@NotNull ClientSideConditionGroups conditionGroups) {
        void $this$mapTo$iv$iv;
        Intrinsics.checkNotNullParameter((Object)conditionGroups, (String)"conditionGroups");
        Iterable $this$map$iv = conditionGroups.getConditions();
        boolean $i$f$map = false;
        Iterable iterable = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            void condition;
            ClientSideCondition clientSideCondition = (ClientSideCondition)item$iv$iv;
            Collection collection = destination$iv$iv;
            boolean bl = false;
            collection.add(this.convertToCloudbridgeCondition((ClientSideCondition)condition));
        }
        List convertedConditions = (List)destination$iv$iv;
        return new CloudbridgeConditionGroups(conditionGroups.getType().getValue(), convertedConditions);
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    public final ClientSideRuleGroup convertToClientSideRuleGroup(@NotNull EventRuleGroupVO rule) {
        void $this$mapTo$iv$iv;
        Intrinsics.checkNotNullParameter((Object)rule, (String)"rule");
        CloudbridgeConditionGroups decodedConditionGroups = (CloudbridgeConditionGroups)Json.decodeValue((String)rule.getCondition(), CloudbridgeConditionGroups.class);
        List<CloudbridgeCondition> decodedConditions = decodedConditionGroups.getConditions();
        Iterable $this$map$iv = decodedConditions;
        boolean $i$f$map = false;
        Iterable iterable = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            void cbCondition;
            CloudbridgeCondition cloudbridgeCondition = (CloudbridgeCondition)item$iv$iv;
            Collection collection = destination$iv$iv;
            boolean bl = false;
            collection.add(this.convertToClientSideCondition((CloudbridgeCondition)cbCondition));
        }
        List convertToClientSideConditions = (List)destination$iv$iv;
        ClientSideConditionGroups convertToClientSideConditionGroups = new ClientSideConditionGroups(ConditionGroupType.Companion.fromInt(decodedConditionGroups.getType()), convertToClientSideConditions);
        String string = rule.getRuleId();
        String string2 = rule.getRuleStatusType();
        Intrinsics.checkNotNull((Object)string2);
        String string3 = rule.getRulePurpose();
        Intrinsics.checkNotNull((Object)string3);
        String string4 = rule.getDerivedEventName();
        Intrinsics.checkNotNull((Object)string4);
        String string5 = rule.getRuleCreationSourceType();
        Intrinsics.checkNotNull((Object)string5);
        return new ClientSideRuleGroup(string, string2, string3, string4, string5, convertToClientSideConditionGroups);
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    public final List<ClientSideRuleGroup> convertToClientSideESTRuleGroups(@NotNull List<EventRuleGroupVO> ruleGroups) {
        void $this$mapTo$iv$iv;
        Intrinsics.checkNotNullParameter(ruleGroups, (String)"ruleGroups");
        Iterable $this$map$iv = ruleGroups;
        boolean $i$f$map = false;
        Iterable iterable = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            void ruleGroup;
            EventRuleGroupVO eventRuleGroupVO = (EventRuleGroupVO)item$iv$iv;
            Collection collection = destination$iv$iv;
            boolean bl = false;
            collection.add(this.convertToClientSideRuleGroup((EventRuleGroupVO)ruleGroup));
        }
        return (List)destination$iv$iv;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\fJ\t\u0010\u0017\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0019\u001a\u00020\u0007H\u00c6\u0003J\t\u0010\u001a\u001a\u00020\tH\u00c6\u0003J\t\u0010\u001b\u001a\u00020\u000bH\u00c6\u0003J;\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bH\u00c6\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010 \u001a\u00020!H\u00d6\u0001J\t\u0010\"\u001a\u00020\u000bH\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016\u00a8\u0006#"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/sources/BrowserESTRuleGroupsTransformer$ClientSideCondition;", "", "action", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/ConditionActionType;", "extractor", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/ConditionExtractorType;", "operator", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/ConditionOperatorType;", "target_type", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/ConditionTargetType;", "value", "", "(Lcom/facebook/business/cloudbridge/storage/config/dataobjects/ConditionActionType;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/ConditionExtractorType;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/ConditionOperatorType;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/ConditionTargetType;Ljava/lang/String;)V", "getAction", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/ConditionActionType;", "getExtractor", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/ConditionExtractorType;", "getOperator", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/ConditionOperatorType;", "getTarget_type", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/ConditionTargetType;", "getValue", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.pipeline.sources.browser-event-source.jar-java17"})
    public static final class ClientSideCondition {
        @NotNull
        private final ConditionActionType action;
        @NotNull
        private final ConditionExtractorType extractor;
        @NotNull
        private final ConditionOperatorType operator;
        @NotNull
        private final ConditionTargetType target_type;
        @NotNull
        private final String value;

        public ClientSideCondition(@NotNull ConditionActionType action, @NotNull ConditionExtractorType extractor, @NotNull ConditionOperatorType operator, @NotNull ConditionTargetType target_type, @NotNull String value) {
            Intrinsics.checkNotNullParameter((Object)action, (String)"action");
            Intrinsics.checkNotNullParameter((Object)extractor, (String)"extractor");
            Intrinsics.checkNotNullParameter((Object)operator, (String)"operator");
            Intrinsics.checkNotNullParameter((Object)target_type, (String)"target_type");
            Intrinsics.checkNotNullParameter((Object)value, (String)"value");
            this.action = action;
            this.extractor = extractor;
            this.operator = operator;
            this.target_type = target_type;
            this.value = value;
        }

        @NotNull
        public final ConditionActionType getAction() {
            return this.action;
        }

        @NotNull
        public final ConditionExtractorType getExtractor() {
            return this.extractor;
        }

        @NotNull
        public final ConditionOperatorType getOperator() {
            return this.operator;
        }

        @NotNull
        public final ConditionTargetType getTarget_type() {
            return this.target_type;
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }

        @NotNull
        public final ConditionActionType component1() {
            return this.action;
        }

        @NotNull
        public final ConditionExtractorType component2() {
            return this.extractor;
        }

        @NotNull
        public final ConditionOperatorType component3() {
            return this.operator;
        }

        @NotNull
        public final ConditionTargetType component4() {
            return this.target_type;
        }

        @NotNull
        public final String component5() {
            return this.value;
        }

        @NotNull
        public final ClientSideCondition copy(@NotNull ConditionActionType action, @NotNull ConditionExtractorType extractor, @NotNull ConditionOperatorType operator, @NotNull ConditionTargetType target_type, @NotNull String value) {
            Intrinsics.checkNotNullParameter((Object)action, (String)"action");
            Intrinsics.checkNotNullParameter((Object)extractor, (String)"extractor");
            Intrinsics.checkNotNullParameter((Object)operator, (String)"operator");
            Intrinsics.checkNotNullParameter((Object)target_type, (String)"target_type");
            Intrinsics.checkNotNullParameter((Object)value, (String)"value");
            return new ClientSideCondition(action, extractor, operator, target_type, value);
        }

        public static /* synthetic */ ClientSideCondition copy$default(ClientSideCondition clientSideCondition, ConditionActionType conditionActionType, ConditionExtractorType conditionExtractorType, ConditionOperatorType conditionOperatorType, ConditionTargetType conditionTargetType, String string, int n, Object object) {
            if ((n & 1) != 0) {
                conditionActionType = clientSideCondition.action;
            }
            if ((n & 2) != 0) {
                conditionExtractorType = clientSideCondition.extractor;
            }
            if ((n & 4) != 0) {
                conditionOperatorType = clientSideCondition.operator;
            }
            if ((n & 8) != 0) {
                conditionTargetType = clientSideCondition.target_type;
            }
            if ((n & 0x10) != 0) {
                string = clientSideCondition.value;
            }
            return clientSideCondition.copy(conditionActionType, conditionExtractorType, conditionOperatorType, conditionTargetType, string);
        }

        @NotNull
        public String toString() {
            return "ClientSideCondition(action=" + this.action + ", extractor=" + this.extractor + ", operator=" + this.operator + ", target_type=" + this.target_type + ", value=" + this.value + ")";
        }

        public int hashCode() {
            int result = this.action.hashCode();
            result = result * 31 + this.extractor.hashCode();
            result = result * 31 + this.operator.hashCode();
            result = result * 31 + this.target_type.hashCode();
            result = result * 31 + this.value.hashCode();
            return result;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ClientSideCondition)) {
                return false;
            }
            ClientSideCondition clientSideCondition = (ClientSideCondition)other;
            if (this.action != clientSideCondition.action) {
                return false;
            }
            if (this.extractor != clientSideCondition.extractor) {
                return false;
            }
            if (this.operator != clientSideCondition.operator) {
                return false;
            }
            if (this.target_type != clientSideCondition.target_type) {
                return false;
            }
            return Intrinsics.areEqual((Object)this.value, (Object)clientSideCondition.value);
        }
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003J#\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u0016"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/sources/BrowserESTRuleGroupsTransformer$ClientSideConditionGroups;", "", "type", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/ConditionGroupType;", "conditions", "", "Lcom/facebook/business/cloudbridge/dataplane/sources/BrowserESTRuleGroupsTransformer$ClientSideCondition;", "(Lcom/facebook/business/cloudbridge/storage/config/dataobjects/ConditionGroupType;Ljava/util/List;)V", "getConditions", "()Ljava/util/List;", "getType", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/ConditionGroupType;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "signals.cloudbridge.v2.pipeline.sources.browser-event-source.jar-java17"})
    public static final class ClientSideConditionGroups {
        @NotNull
        private final ConditionGroupType type;
        @NotNull
        private final List<ClientSideCondition> conditions;

        public ClientSideConditionGroups(@NotNull ConditionGroupType type, @NotNull List<ClientSideCondition> conditions) {
            Intrinsics.checkNotNullParameter((Object)type, (String)"type");
            Intrinsics.checkNotNullParameter(conditions, (String)"conditions");
            this.type = type;
            this.conditions = conditions;
        }

        @NotNull
        public final ConditionGroupType getType() {
            return this.type;
        }

        @NotNull
        public final List<ClientSideCondition> getConditions() {
            return this.conditions;
        }

        @NotNull
        public final ConditionGroupType component1() {
            return this.type;
        }

        @NotNull
        public final List<ClientSideCondition> component2() {
            return this.conditions;
        }

        @NotNull
        public final ClientSideConditionGroups copy(@NotNull ConditionGroupType type, @NotNull List<ClientSideCondition> conditions) {
            Intrinsics.checkNotNullParameter((Object)type, (String)"type");
            Intrinsics.checkNotNullParameter(conditions, (String)"conditions");
            return new ClientSideConditionGroups(type, conditions);
        }

        public static /* synthetic */ ClientSideConditionGroups copy$default(ClientSideConditionGroups clientSideConditionGroups, ConditionGroupType conditionGroupType, List list, int n, Object object) {
            if ((n & 1) != 0) {
                conditionGroupType = clientSideConditionGroups.type;
            }
            if ((n & 2) != 0) {
                list = clientSideConditionGroups.conditions;
            }
            return clientSideConditionGroups.copy(conditionGroupType, list);
        }

        @NotNull
        public String toString() {
            return "ClientSideConditionGroups(type=" + this.type + ", conditions=" + this.conditions + ")";
        }

        public int hashCode() {
            int result = this.type.hashCode();
            result = result * 31 + ((Object)this.conditions).hashCode();
            return result;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ClientSideConditionGroups)) {
                return false;
            }
            ClientSideConditionGroups clientSideConditionGroups = (ClientSideConditionGroups)other;
            if (this.type != clientSideConditionGroups.type) {
                return false;
            }
            return Intrinsics.areEqual(this.conditions, clientSideConditionGroups.conditions);
        }
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\tH\u00c6\u0003JE\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\tH\u00c6\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001d\u001a\u00020\u001eH\u00d6\u0001J\t\u0010\u001f\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000e\u00a8\u0006 "}, d2={"Lcom/facebook/business/cloudbridge/dataplane/sources/BrowserESTRuleGroupsTransformer$ClientSideRuleGroup;", "", "id", "", "status", "rule_type", "event_type", "creation_source", "condition_group", "Lcom/facebook/business/cloudbridge/dataplane/sources/BrowserESTRuleGroupsTransformer$ClientSideConditionGroups;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/cloudbridge/dataplane/sources/BrowserESTRuleGroupsTransformer$ClientSideConditionGroups;)V", "getCondition_group", "()Lcom/facebook/business/cloudbridge/dataplane/sources/BrowserESTRuleGroupsTransformer$ClientSideConditionGroups;", "getCreation_source", "()Ljava/lang/String;", "getEvent_type", "getId", "getRule_type", "getStatus", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.pipeline.sources.browser-event-source.jar-java17"})
    public static final class ClientSideRuleGroup {
        @NotNull
        private final String id;
        @NotNull
        private final String status;
        @NotNull
        private final String rule_type;
        @NotNull
        private final String event_type;
        @NotNull
        private final String creation_source;
        @NotNull
        private final ClientSideConditionGroups condition_group;

        public ClientSideRuleGroup(@NotNull String id, @NotNull String status, @NotNull String rule_type, @NotNull String event_type, @NotNull String creation_source, @NotNull ClientSideConditionGroups condition_group) {
            Intrinsics.checkNotNullParameter((Object)id, (String)"id");
            Intrinsics.checkNotNullParameter((Object)status, (String)"status");
            Intrinsics.checkNotNullParameter((Object)rule_type, (String)"rule_type");
            Intrinsics.checkNotNullParameter((Object)event_type, (String)"event_type");
            Intrinsics.checkNotNullParameter((Object)creation_source, (String)"creation_source");
            Intrinsics.checkNotNullParameter((Object)condition_group, (String)"condition_group");
            this.id = id;
            this.status = status;
            this.rule_type = rule_type;
            this.event_type = event_type;
            this.creation_source = creation_source;
            this.condition_group = condition_group;
        }

        @NotNull
        public final String getId() {
            return this.id;
        }

        @NotNull
        public final String getStatus() {
            return this.status;
        }

        @NotNull
        public final String getRule_type() {
            return this.rule_type;
        }

        @NotNull
        public final String getEvent_type() {
            return this.event_type;
        }

        @NotNull
        public final String getCreation_source() {
            return this.creation_source;
        }

        @NotNull
        public final ClientSideConditionGroups getCondition_group() {
            return this.condition_group;
        }

        @NotNull
        public final String component1() {
            return this.id;
        }

        @NotNull
        public final String component2() {
            return this.status;
        }

        @NotNull
        public final String component3() {
            return this.rule_type;
        }

        @NotNull
        public final String component4() {
            return this.event_type;
        }

        @NotNull
        public final String component5() {
            return this.creation_source;
        }

        @NotNull
        public final ClientSideConditionGroups component6() {
            return this.condition_group;
        }

        @NotNull
        public final ClientSideRuleGroup copy(@NotNull String id, @NotNull String status, @NotNull String rule_type, @NotNull String event_type, @NotNull String creation_source, @NotNull ClientSideConditionGroups condition_group) {
            Intrinsics.checkNotNullParameter((Object)id, (String)"id");
            Intrinsics.checkNotNullParameter((Object)status, (String)"status");
            Intrinsics.checkNotNullParameter((Object)rule_type, (String)"rule_type");
            Intrinsics.checkNotNullParameter((Object)event_type, (String)"event_type");
            Intrinsics.checkNotNullParameter((Object)creation_source, (String)"creation_source");
            Intrinsics.checkNotNullParameter((Object)condition_group, (String)"condition_group");
            return new ClientSideRuleGroup(id, status, rule_type, event_type, creation_source, condition_group);
        }

        public static /* synthetic */ ClientSideRuleGroup copy$default(ClientSideRuleGroup clientSideRuleGroup, String string, String string2, String string3, String string4, String string5, ClientSideConditionGroups clientSideConditionGroups, int n, Object object) {
            if ((n & 1) != 0) {
                string = clientSideRuleGroup.id;
            }
            if ((n & 2) != 0) {
                string2 = clientSideRuleGroup.status;
            }
            if ((n & 4) != 0) {
                string3 = clientSideRuleGroup.rule_type;
            }
            if ((n & 8) != 0) {
                string4 = clientSideRuleGroup.event_type;
            }
            if ((n & 0x10) != 0) {
                string5 = clientSideRuleGroup.creation_source;
            }
            if ((n & 0x20) != 0) {
                clientSideConditionGroups = clientSideRuleGroup.condition_group;
            }
            return clientSideRuleGroup.copy(string, string2, string3, string4, string5, clientSideConditionGroups);
        }

        @NotNull
        public String toString() {
            return "ClientSideRuleGroup(id=" + this.id + ", status=" + this.status + ", rule_type=" + this.rule_type + ", event_type=" + this.event_type + ", creation_source=" + this.creation_source + ", condition_group=" + this.condition_group + ")";
        }

        public int hashCode() {
            int result = this.id.hashCode();
            result = result * 31 + this.status.hashCode();
            result = result * 31 + this.rule_type.hashCode();
            result = result * 31 + this.event_type.hashCode();
            result = result * 31 + this.creation_source.hashCode();
            result = result * 31 + this.condition_group.hashCode();
            return result;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ClientSideRuleGroup)) {
                return false;
            }
            ClientSideRuleGroup clientSideRuleGroup = (ClientSideRuleGroup)other;
            if (!Intrinsics.areEqual((Object)this.id, (Object)clientSideRuleGroup.id)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.status, (Object)clientSideRuleGroup.status)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.rule_type, (Object)clientSideRuleGroup.rule_type)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.event_type, (Object)clientSideRuleGroup.event_type)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.creation_source, (Object)clientSideRuleGroup.creation_source)) {
                return false;
            }
            return Intrinsics.areEqual((Object)this.condition_group, (Object)clientSideRuleGroup.condition_group);
        }
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u00a2\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\bH\u00c6\u0003J;\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bH\u00c6\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001a\u001a\u00020\u0003H\u00d6\u0001J\t\u0010\u001b\u001a\u00020\bH\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010\u00a8\u0006\u001c"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/sources/BrowserESTRuleGroupsTransformer$CloudbridgeCondition;", "", "action", "", "extractor", "operator", "targetType", "value", "", "(IIIILjava/lang/String;)V", "getAction", "()I", "getExtractor", "getOperator", "getTargetType", "getValue", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "signals.cloudbridge.v2.pipeline.sources.browser-event-source.jar-java17"})
    public static final class CloudbridgeCondition {
        private final int action;
        private final int extractor;
        private final int operator;
        private final int targetType;
        @NotNull
        private final String value;

        public CloudbridgeCondition(int action, int extractor, int operator, int targetType, @NotNull String value) {
            Intrinsics.checkNotNullParameter((Object)value, (String)"value");
            this.action = action;
            this.extractor = extractor;
            this.operator = operator;
            this.targetType = targetType;
            this.value = value;
        }

        public final int getAction() {
            return this.action;
        }

        public final int getExtractor() {
            return this.extractor;
        }

        public final int getOperator() {
            return this.operator;
        }

        public final int getTargetType() {
            return this.targetType;
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }

        public final int component1() {
            return this.action;
        }

        public final int component2() {
            return this.extractor;
        }

        public final int component3() {
            return this.operator;
        }

        public final int component4() {
            return this.targetType;
        }

        @NotNull
        public final String component5() {
            return this.value;
        }

        @NotNull
        public final CloudbridgeCondition copy(int action, int extractor, int operator, int targetType, @NotNull String value) {
            Intrinsics.checkNotNullParameter((Object)value, (String)"value");
            return new CloudbridgeCondition(action, extractor, operator, targetType, value);
        }

        public static /* synthetic */ CloudbridgeCondition copy$default(CloudbridgeCondition cloudbridgeCondition, int n, int n2, int n3, int n4, String string, int n5, Object object) {
            if ((n5 & 1) != 0) {
                n = cloudbridgeCondition.action;
            }
            if ((n5 & 2) != 0) {
                n2 = cloudbridgeCondition.extractor;
            }
            if ((n5 & 4) != 0) {
                n3 = cloudbridgeCondition.operator;
            }
            if ((n5 & 8) != 0) {
                n4 = cloudbridgeCondition.targetType;
            }
            if ((n5 & 0x10) != 0) {
                string = cloudbridgeCondition.value;
            }
            return cloudbridgeCondition.copy(n, n2, n3, n4, string);
        }

        @NotNull
        public String toString() {
            return "CloudbridgeCondition(action=" + this.action + ", extractor=" + this.extractor + ", operator=" + this.operator + ", targetType=" + this.targetType + ", value=" + this.value + ")";
        }

        public int hashCode() {
            int result = Integer.hashCode(this.action);
            result = result * 31 + Integer.hashCode(this.extractor);
            result = result * 31 + Integer.hashCode(this.operator);
            result = result * 31 + Integer.hashCode(this.targetType);
            result = result * 31 + this.value.hashCode();
            return result;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CloudbridgeCondition)) {
                return false;
            }
            CloudbridgeCondition cloudbridgeCondition = (CloudbridgeCondition)other;
            if (this.action != cloudbridgeCondition.action) {
                return false;
            }
            if (this.extractor != cloudbridgeCondition.extractor) {
                return false;
            }
            if (this.operator != cloudbridgeCondition.operator) {
                return false;
            }
            if (this.targetType != cloudbridgeCondition.targetType) {
                return false;
            }
            return Intrinsics.areEqual((Object)this.value, (Object)cloudbridgeCondition.value);
        }
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003J#\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0003H\u00d6\u0001J\t\u0010\u0013\u001a\u00020\u0014H\u00d6\u0001R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u0015"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/sources/BrowserESTRuleGroupsTransformer$CloudbridgeConditionGroups;", "", "type", "", "conditions", "", "Lcom/facebook/business/cloudbridge/dataplane/sources/BrowserESTRuleGroupsTransformer$CloudbridgeCondition;", "(ILjava/util/List;)V", "getConditions", "()Ljava/util/List;", "getType", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "signals.cloudbridge.v2.pipeline.sources.browser-event-source.jar-java17"})
    public static final class CloudbridgeConditionGroups {
        private final int type;
        @NotNull
        private final List<CloudbridgeCondition> conditions;

        public CloudbridgeConditionGroups(int type, @NotNull List<CloudbridgeCondition> conditions) {
            Intrinsics.checkNotNullParameter(conditions, (String)"conditions");
            this.type = type;
            this.conditions = conditions;
        }

        public final int getType() {
            return this.type;
        }

        @NotNull
        public final List<CloudbridgeCondition> getConditions() {
            return this.conditions;
        }

        public final int component1() {
            return this.type;
        }

        @NotNull
        public final List<CloudbridgeCondition> component2() {
            return this.conditions;
        }

        @NotNull
        public final CloudbridgeConditionGroups copy(int type, @NotNull List<CloudbridgeCondition> conditions) {
            Intrinsics.checkNotNullParameter(conditions, (String)"conditions");
            return new CloudbridgeConditionGroups(type, conditions);
        }

        public static /* synthetic */ CloudbridgeConditionGroups copy$default(CloudbridgeConditionGroups cloudbridgeConditionGroups, int n, List list, int n2, Object object) {
            if ((n2 & 1) != 0) {
                n = cloudbridgeConditionGroups.type;
            }
            if ((n2 & 2) != 0) {
                list = cloudbridgeConditionGroups.conditions;
            }
            return cloudbridgeConditionGroups.copy(n, list);
        }

        @NotNull
        public String toString() {
            return "CloudbridgeConditionGroups(type=" + this.type + ", conditions=" + this.conditions + ")";
        }

        public int hashCode() {
            int result = Integer.hashCode(this.type);
            result = result * 31 + ((Object)this.conditions).hashCode();
            return result;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CloudbridgeConditionGroups)) {
                return false;
            }
            CloudbridgeConditionGroups cloudbridgeConditionGroups = (CloudbridgeConditionGroups)other;
            if (this.type != cloudbridgeConditionGroups.type) {
                return false;
            }
            return Intrinsics.areEqual(this.conditions, cloudbridgeConditionGroups.conditions);
        }
    }
}

