/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.audience.managers.impls;

import com.facebook.business.audience.dos.AudienceCriteriaDO;
import com.facebook.business.audience.dos.AudienceCriteriaGroupDO;
import com.facebook.business.audience.dos.AudienceCriterionDO;
import com.facebook.business.audience.dos.AudienceRecordDO;
import com.facebook.business.audience.dos.AudienceRuleDO;
import com.facebook.business.audience.managers.impls.AudienceConditionEvaluatorFactory;
import com.facebook.business.audience.managers.interfaces.AudienceConditionEvaluator;
import com.facebook.business.audience.vos.AudienceCriteriaGroupOperatorVO;
import java.util.Collection;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J&\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nJ\u0012\u0010\f\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\nH\u0002J\u0018\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\nH\u0002J\u0018\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\nH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0012"}, d2={"Lcom/facebook/business/audience/managers/impls/AudienceRuleMatcher;", "", "evaluatorFactory", "Lcom/facebook/business/audience/managers/impls/AudienceConditionEvaluatorFactory;", "(Lcom/facebook/business/audience/managers/impls/AudienceConditionEvaluatorFactory;)V", "isMatchedByRule", "", "rule", "Lcom/facebook/business/audience/dos/AudienceRuleDO;", "incoming", "Lcom/facebook/business/audience/dos/AudienceRecordDO;", "snapshot", "isValidRecord", "record", "matchesCriteria", "criteria", "Lcom/facebook/business/audience/dos/AudienceCriteriaDO;", "matchesCriteriaGroup", "signals.cloudbridge.v2.audience.jar-java17"})
@SourceDebugExtension(value={"SMAP\nAudienceRuleMatcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AudienceRuleMatcher.kt\ncom/facebook/business/audience/managers/impls/AudienceRuleMatcher\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,92:1\n1#2:93\n1755#3,3:94\n1734#3,3:97\n1755#3,3:100\n1734#3,3:103\n*S KotlinDebug\n*F\n+ 1 AudienceRuleMatcher.kt\ncom/facebook/business/audience/managers/impls/AudienceRuleMatcher\n*L\n64#1:94,3\n75#1:97,3\n79#1:100,3\n86#1:103,3\n*E\n"})
public final class AudienceRuleMatcher {
    @NotNull
    private final AudienceConditionEvaluatorFactory evaluatorFactory;

    @Inject
    public AudienceRuleMatcher(@NotNull AudienceConditionEvaluatorFactory evaluatorFactory) {
        Intrinsics.checkNotNullParameter((Object)evaluatorFactory, (String)"evaluatorFactory");
        this.evaluatorFactory = evaluatorFactory;
    }

    /*
     * Unable to fully structure code
     */
    public final boolean isMatchedByRule(@NotNull AudienceRuleDO rule, @Nullable AudienceRecordDO incoming, @Nullable AudienceRecordDO snapshot) {
        Intrinsics.checkNotNullParameter((Object)rule, (String)"rule");
        isValid = this.isValidRecord(incoming) != false || this.isValidRecord(snapshot) != false;
        v0 = incoming;
        if (v0 != null) {
            it = v0;
            $i$a$-let-AudienceRuleMatcher$isMatchedByRule$isCriteriaMatched$1 = false;
            v1 = this.matchesCriteriaGroup(rule, it);
        } else {
            v1 = false;
        }
        if (v1) ** GOTO lbl-1000
        v2 = snapshot;
        if (v2 != null) {
            it = v2;
            $i$a$-let-AudienceRuleMatcher$isMatchedByRule$isCriteriaMatched$2 = false;
            v3 = this.matchesCriteriaGroup(rule, it);
        } else {
            v3 = false;
        }
        if (v3) lbl-1000:
        // 2 sources

        {
            v4 = true;
        } else {
            v4 = false;
        }
        isCriteriaMatched = v4;
        return isValid != false && isCriteriaMatched != false;
    }

    public static /* synthetic */ boolean isMatchedByRule$default(AudienceRuleMatcher audienceRuleMatcher, AudienceRuleDO audienceRuleDO, AudienceRecordDO audienceRecordDO, AudienceRecordDO audienceRecordDO2, int n, Object object) {
        if ((n & 2) != 0) {
            audienceRecordDO = null;
        }
        if ((n & 4) != 0) {
            audienceRecordDO2 = null;
        }
        return audienceRuleMatcher.isMatchedByRule(audienceRuleDO, audienceRecordDO, audienceRecordDO2);
    }

    /*
     * WARNING - void declaration
     */
    private final boolean isValidRecord(AudienceRecordDO record) {
        boolean bl;
        block5: {
            AudienceRecordDO audienceRecordDO = record;
            if (audienceRecordDO != null) {
                void $this$any$iv;
                AudienceRecordDO it = audienceRecordDO;
                boolean bl2 = false;
                Object object = new String[]{it.getEmail(), it.getPhone(), it.getMadid(), it.getFirstName(), it.getLastName(), it.getFirstInitial(), it.getZipCode(), it.getCity(), it.getState(), it.getCountry(), it.getExternalId()};
                object = CollectionsKt.listOf((Object[])object);
                boolean $i$f$any = false;
                if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                    bl = false;
                } else {
                    for (Object element$iv : $this$any$iv) {
                        String field = (String)element$iv;
                        boolean bl3 = false;
                        CharSequence charSequence = field;
                        if (!(!(charSequence == null || StringsKt.isBlank((CharSequence)charSequence)))) continue;
                        bl = true;
                        break block5;
                    }
                    bl = false;
                }
            } else {
                bl = false;
            }
        }
        return bl;
    }

    private final boolean matchesCriteriaGroup(AudienceRuleDO rule, AudienceRecordDO record) {
        boolean bl;
        block12: {
            AudienceCriteriaGroupDO criteriaGroup = rule.getCriteriaGroup();
            String string = criteriaGroup.getOperator();
            if (Intrinsics.areEqual((Object)string, (Object)AudienceCriteriaGroupOperatorVO.NO_CRITERIA.toString())) {
                bl = true;
            } else if (Intrinsics.areEqual((Object)string, (Object)AudienceCriteriaGroupOperatorVO.ALL.toString())) {
                Iterable $this$all$iv = criteriaGroup.getCriteriaList();
                boolean $i$f$all = false;
                if ($this$all$iv instanceof Collection && ((Collection)$this$all$iv).isEmpty()) {
                    bl = true;
                } else {
                    for (Object element$iv : $this$all$iv) {
                        AudienceCriteriaDO criteria = (AudienceCriteriaDO)element$iv;
                        boolean bl2 = false;
                        if (this.matchesCriteria(criteria, record)) continue;
                        bl = false;
                        break block12;
                    }
                    bl = true;
                }
            } else if (Intrinsics.areEqual((Object)string, (Object)AudienceCriteriaGroupOperatorVO.ANY.toString())) {
                Iterable $this$any$iv = criteriaGroup.getCriteriaList();
                boolean $i$f$any = false;
                if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                    bl = false;
                } else {
                    for (Object element$iv : $this$any$iv) {
                        AudienceCriteriaDO criteria = (AudienceCriteriaDO)element$iv;
                        boolean bl3 = false;
                        if (!this.matchesCriteria(criteria, record)) continue;
                        bl = true;
                        break block12;
                    }
                    bl = false;
                }
            } else {
                bl = false;
            }
        }
        return bl;
    }

    private final boolean matchesCriteria(AudienceCriteriaDO criteria, AudienceRecordDO record) {
        boolean bl;
        block3: {
            Iterable $this$all$iv = criteria.getConditions();
            boolean $i$f$all = false;
            if ($this$all$iv instanceof Collection && ((Collection)$this$all$iv).isEmpty()) {
                bl = true;
            } else {
                for (Object element$iv : $this$all$iv) {
                    AudienceCriterionDO condition = (AudienceCriterionDO)element$iv;
                    boolean bl2 = false;
                    AudienceConditionEvaluator evaluator = this.evaluatorFactory.getEvaluator(condition);
                    if (evaluator.matches(condition, record)) continue;
                    bl = false;
                    break block3;
                }
                bl = true;
            }
        }
        return bl;
    }
}

