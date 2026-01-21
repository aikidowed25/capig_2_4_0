/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.audience.mapping;

import com.facebook.business.audience.dos.AudienceCriteriaDO;
import com.facebook.business.audience.dos.AudienceCriteriaGroupDO;
import com.facebook.business.audience.dos.AudienceCriterionDO;
import com.facebook.business.audience.dos.AudienceDataDO;
import com.facebook.business.audience.dos.AudienceEventDataDO;
import com.facebook.business.audience.dos.AudienceRecordDO;
import com.facebook.business.audience.dos.AudienceRuleDO;
import com.facebook.business.audience.dos.AudienceStoreDO;
import com.facebook.business.audience.dos.PaginatedAudienceDO;
import com.facebook.business.audience.mapping.AudienceRecordBuilder;
import com.facebook.business.audience.vos.AudienceCriteriaGroupOperatorVO;
import com.facebook.business.audience.vos.AudienceCriteriaGroupVO;
import com.facebook.business.audience.vos.AudienceCriteriaVO;
import com.facebook.business.audience.vos.AudienceCriterionOperatorVO;
import com.facebook.business.audience.vos.AudienceCriterionTypeVO;
import com.facebook.business.audience.vos.AudienceCriterionVO;
import com.facebook.business.audience.vos.AudienceEventVO;
import com.facebook.business.audience.vos.AudienceRecordVO;
import com.facebook.business.audience.vos.AudienceRuleStatusVO;
import com.facebook.business.audience.vos.AudienceRuleVO;
import com.facebook.business.audience.vos.AudienceStoreVO;
import com.facebook.business.audience.vos.PaginatedAudienceVO;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0007\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\tH\u0002J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\fH\u0002J\u0010\u0010\n\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u000eH\u0002J\u000e\u0010\n\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u0010J\u000e\u0010\n\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0012J\u0016\u0010\n\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016J:\u0010\u0017\u001a\b\u0012\u0004\u0012\u0002H\u00190\u0018\"\u0004\b\u0000\u0010\u001a\"\u0004\b\u0001\u0010\u00192\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u001a0\u00182\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u0002H\u001a\u0012\u0004\u0012\u0002H\u00190\u001cJ\u0010\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\u001e\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\bH\u0002J\u0010\u0010\u001f\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020 H\u0002JP\u0010!\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020\u00102\n\b\u0002\u0010#\u001a\u0004\u0018\u00010$2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00162\u0010\b\u0002\u0010&\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00182\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u000bJ+\u0010!\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020\u00122\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010*\u001a\u0004\u0018\u00010+\u00a2\u0006\u0002\u0010,J\u0010\u0010!\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u000bH\u0002J\u0016\u0010!\u001a\u00020-2\u0006\u0010\u0005\u001a\u00020 2\u0006\u0010\"\u001a\u00020-J\u001e\u0010!\u001a\u00020-2\u0006\u0010\u0005\u001a\u00020 2\u0006\u0010.\u001a\u00020\u00162\u0006\u0010/\u001a\u00020\u0016J&\u0010!\u001a\u00020\u00102\u0006\u0010.\u001a\u00020\u00162\u0006\u0010%\u001a\u00020\u00162\u0006\u0010'\u001a\u00020\u00162\u0006\u0010(\u001a\u00020\u000bJ&\u0010!\u001a\u00020\u00122\u0006\u00100\u001a\u00020\u00162\u0006\u00101\u001a\u00020\u00162\u0006\u0010)\u001a\u00020\u00162\u0006\u0010*\u001a\u00020+J\u0010\u00102\u001a\u0002032\u0006\u0010\u0005\u001a\u00020 H\u0002J\u001a\u00104\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020-2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u000e\u00a8\u00065"}, d2={"Lcom/facebook/business/audience/mapping/AudienceDataObjectMapper;", "", "()V", "fromCriteriaDO", "Lcom/facebook/business/audience/vos/AudienceCriteriaVO;", "from", "Lcom/facebook/business/audience/dos/AudienceCriteriaDO;", "fromCriterionDO", "Lcom/facebook/business/audience/vos/AudienceCriterionVO;", "Lcom/facebook/business/audience/dos/AudienceCriterionDO;", "fromPersistenceEntity", "Lcom/facebook/business/audience/vos/AudienceCriteriaGroupVO;", "Lcom/facebook/business/audience/dos/AudienceCriteriaGroupDO;", "Lcom/facebook/business/audience/vos/AudienceRecordVO;", "Lcom/facebook/business/audience/dos/AudienceRecordDO;", "Lcom/facebook/business/audience/vos/AudienceRuleVO;", "Lcom/facebook/business/audience/dos/AudienceRuleDO;", "Lcom/facebook/business/audience/vos/AudienceStoreVO;", "Lcom/facebook/business/audience/dos/AudienceStoreDO;", "Lcom/facebook/business/audience/vos/PaginatedAudienceVO;", "Lcom/facebook/business/audience/dos/PaginatedAudienceDO;", "ruleId", "", "fromPersistenceEntityList", "", "R", "T", "transform", "Lkotlin/Function1;", "toCriteriaDO", "toCriterionDO", "toPersistenceDeviceType", "Lcom/facebook/business/audience/vos/AudienceEventVO;", "toPersistenceEntity", "to", "status", "Lcom/facebook/business/audience/vos/AudienceRuleStatusVO;", "name", "consumerIds", "description", "criteriaGroup", "storeName", "retention", "", "(Lcom/facebook/business/audience/dos/AudienceStoreDO;Ljava/lang/String;Ljava/lang/Long;)Lcom/facebook/business/audience/dos/AudienceStoreDO;", "Lcom/facebook/business/audience/dos/AudienceDataDO;", "storeId", "dataKey", "tenantId", "destinationId", "toPersistenceEntityEvent", "Lcom/facebook/business/audience/dos/AudienceEventDataDO;", "toPersistenceRecordEntity", "signals.cloudbridge.v2.audience.jar-java17"})
@SourceDebugExtension(value={"SMAP\nAudienceDataObjectMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AudienceDataObjectMapper.kt\ncom/facebook/business/audience/mapping/AudienceDataObjectMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,377:1\n1557#2:378\n1628#2,3:379\n1557#2:383\n1628#2,3:384\n1557#2:387\n1628#2,3:388\n1557#2:391\n1628#2,3:392\n1557#2:395\n1628#2,3:396\n1863#2,2:399\n1#3:382\n*S KotlinDebug\n*F\n+ 1 AudienceDataObjectMapper.kt\ncom/facebook/business/audience/mapping/AudienceDataObjectMapper\n*L\n31#1:378\n31#1:379,3\n149#1:383\n149#1:384,3\n154#1:387\n154#1:388,3\n192#1:391\n192#1:392,3\n197#1:395\n197#1:396,3\n279#1:399,2\n*E\n"})
public final class AudienceDataObjectMapper {
    @Inject
    public AudienceDataObjectMapper() {
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    public final <T, R> List<R> fromPersistenceEntityList(@NotNull List<? extends T> from, @NotNull Function1<? super T, ? extends R> transform) {
        void $this$mapTo$iv$iv;
        Intrinsics.checkNotNullParameter(from, (String)"from");
        Intrinsics.checkNotNullParameter(transform, (String)"transform");
        Iterable $this$map$iv = from;
        boolean $i$f$map = false;
        Iterable iterable = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        Iterator iterator = $this$mapTo$iv$iv.iterator();
        while (iterator.hasNext()) {
            void it;
            Object item$iv$iv;
            Object t = item$iv$iv = iterator.next();
            Collection collection = destination$iv$iv;
            boolean bl = false;
            collection.add(transform.invoke((Object)it));
        }
        return (List)destination$iv$iv;
    }

    @NotNull
    public final AudienceStoreVO fromPersistenceEntity(@NotNull AudienceStoreDO from) {
        Intrinsics.checkNotNullParameter((Object)from, (String)"from");
        CharSequence charSequence = from.getId();
        if (charSequence == null || StringsKt.isBlank((CharSequence)charSequence)) {
            throw new IllegalArgumentException("Invalid AudienceStoreDO ID: " + from.getId());
        }
        return new AudienceStoreVO(from.getId(), from.getDestinationId(), from.getName(), from.getRetention(), from.getTenantId());
    }

    @NotNull
    public final AudienceStoreDO toPersistenceEntity(@NotNull String tenantId, @NotNull String destinationId, @NotNull String storeName, long retention) {
        Intrinsics.checkNotNullParameter((Object)tenantId, (String)"tenantId");
        Intrinsics.checkNotNullParameter((Object)destinationId, (String)"destinationId");
        Intrinsics.checkNotNullParameter((Object)storeName, (String)"storeName");
        Instant currentTimeStamp = Instant.now();
        Intrinsics.checkNotNull((Object)currentTimeStamp);
        return new AudienceStoreDO(null, tenantId, destinationId, storeName, retention, currentTimeStamp, currentTimeStamp);
    }

    @NotNull
    public final AudienceStoreDO toPersistenceEntity(@NotNull AudienceStoreDO to, @Nullable String storeName, @Nullable Long retention) {
        Intrinsics.checkNotNullParameter((Object)to, (String)"to");
        String string = storeName;
        if (string == null) {
            string = to.getName();
        }
        Long l = retention;
        long l2 = l != null ? l.longValue() : to.getRetention();
        Instant instant = Instant.now();
        Intrinsics.checkNotNullExpressionValue((Object)instant, (String)"now(...)");
        return AudienceStoreDO.copy$default(to, null, null, null, string, l2, instant, null, 71, null);
    }

    public static /* synthetic */ AudienceStoreDO toPersistenceEntity$default(AudienceDataObjectMapper audienceDataObjectMapper, AudienceStoreDO audienceStoreDO, String string, Long l, int n, Object object) {
        if ((n & 2) != 0) {
            string = null;
        }
        if ((n & 4) != 0) {
            l = null;
        }
        return audienceDataObjectMapper.toPersistenceEntity(audienceStoreDO, string, l);
    }

    @NotNull
    public final AudienceRuleDO toPersistenceEntity(@NotNull String storeId, @NotNull String name, @NotNull String description, @NotNull AudienceCriteriaGroupVO criteriaGroup) {
        Intrinsics.checkNotNullParameter((Object)storeId, (String)"storeId");
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)description, (String)"description");
        Intrinsics.checkNotNullParameter((Object)criteriaGroup, (String)"criteriaGroup");
        String string = AudienceRuleStatusVO.INIT.toString();
        List list = CollectionsKt.emptyList();
        Instant instant = Instant.now();
        Intrinsics.checkNotNullExpressionValue((Object)instant, (String)"now(...)");
        return new AudienceRuleDO(null, storeId, name, string, list, 0L, null, instant, description, this.toPersistenceEntity(criteriaGroup));
    }

    @NotNull
    public final AudienceRuleDO toPersistenceEntity(@NotNull AudienceRuleDO to, @Nullable AudienceRuleStatusVO status, @Nullable String name, @Nullable List<String> consumerIds, @Nullable String description, @Nullable AudienceCriteriaGroupVO criteriaGroup) {
        Object object;
        String string;
        List<String> list;
        String string2;
        Object object2;
        block8: {
            block7: {
                String string3;
                List<String> list2;
                String string4;
                Intrinsics.checkNotNullParameter((Object)to, (String)"to");
                Object object3 = status;
                if (object3 == null || (object3 = object3.toString()) == null) {
                    object3 = object2 = to.getStatus();
                }
                if ((string4 = name) == null) {
                    string4 = string2 = to.getName();
                }
                if ((list2 = consumerIds) == null || (list2 = CollectionsKt.toList((Iterable)list2)) == null) {
                    list2 = list = to.getConsumerIds();
                }
                if ((string3 = description) == null) {
                    string3 = string = to.getDescription();
                }
                if ((object = criteriaGroup) == null) break block7;
                AudienceCriteriaGroupVO it = object;
                boolean bl = false;
                AudienceCriteriaGroupDO audienceCriteriaGroupDO = this.toPersistenceEntity(it);
                object = audienceCriteriaGroupDO;
                if (audienceCriteriaGroupDO != null) break block8;
            }
            object = to.getCriteriaGroup();
        }
        Object object4 = object;
        return AudienceRuleDO.copy$default(to, null, null, string2, (String)object2, list, 0L, null, null, string, (AudienceCriteriaGroupDO)object4, 227, null);
    }

    public static /* synthetic */ AudienceRuleDO toPersistenceEntity$default(AudienceDataObjectMapper audienceDataObjectMapper, AudienceRuleDO audienceRuleDO, AudienceRuleStatusVO audienceRuleStatusVO, String string, List list, String string2, AudienceCriteriaGroupVO audienceCriteriaGroupVO, int n, Object object) {
        if ((n & 2) != 0) {
            audienceRuleStatusVO = null;
        }
        if ((n & 4) != 0) {
            string = null;
        }
        if ((n & 8) != 0) {
            list = null;
        }
        if ((n & 0x10) != 0) {
            string2 = null;
        }
        if ((n & 0x20) != 0) {
            audienceCriteriaGroupVO = null;
        }
        return audienceDataObjectMapper.toPersistenceEntity(audienceRuleDO, audienceRuleStatusVO, string, list, string2, audienceCriteriaGroupVO);
    }

    @NotNull
    public final AudienceRuleVO fromPersistenceEntity(@NotNull AudienceRuleDO from) {
        Intrinsics.checkNotNullParameter((Object)from, (String)"from");
        CharSequence charSequence = from.getId();
        if (charSequence == null || StringsKt.isBlank((CharSequence)charSequence)) {
            throw new IllegalArgumentException("Invalid AudienceRuleDO ID: " + from.getId());
        }
        return new AudienceRuleVO(from.getId(), from.getStoreId(), from.getName(), AudienceRuleStatusVO.valueOf(from.getStatus()), CollectionsKt.toList((Iterable)from.getConsumerIds()), from.getNumRecords(), from.getDescription(), this.fromPersistenceEntity(from.getCriteriaGroup()));
    }

    @NotNull
    public final PaginatedAudienceVO fromPersistenceEntity(@NotNull PaginatedAudienceDO from, @NotNull String ruleId) {
        Intrinsics.checkNotNullParameter((Object)from, (String)"from");
        Intrinsics.checkNotNullParameter((Object)ruleId, (String)"ruleId");
        return new PaginatedAudienceVO(ruleId, from.getTotalRecords(), from.getEndTimestamp(), this.fromPersistenceEntityList(from.getAddedAudiences(), (Function1)new Function1<AudienceRecordDO, AudienceRecordVO>((Object)this){

            public final AudienceRecordVO invoke(AudienceRecordDO p0) {
                Intrinsics.checkNotNullParameter((Object)p0, (String)"p0");
                return AudienceDataObjectMapper.access$fromPersistenceEntity((AudienceDataObjectMapper)this.receiver, p0);
            }
        }), this.fromPersistenceEntityList(from.getRemovedAudiences(), (Function1)new Function1<AudienceRecordDO, AudienceRecordVO>((Object)this){

            public final AudienceRecordVO invoke(AudienceRecordDO p0) {
                Intrinsics.checkNotNullParameter((Object)p0, (String)"p0");
                return AudienceDataObjectMapper.access$fromPersistenceEntity((AudienceDataObjectMapper)this.receiver, p0);
            }
        }), from.getNextPageToken(), from.getNextPageToken() != null);
    }

    /*
     * WARNING - void declaration
     */
    private final AudienceCriteriaGroupVO fromPersistenceEntity(AudienceCriteriaGroupDO from) {
        void $this$mapTo$iv$iv;
        void $this$map$iv;
        Iterable iterable = from.getCriteriaList();
        AudienceCriteriaGroupOperatorVO audienceCriteriaGroupOperatorVO = AudienceCriteriaGroupOperatorVO.valueOf(from.getOperator());
        boolean $i$f$map = false;
        void var4_5 = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            void it;
            AudienceCriteriaDO audienceCriteriaDO = (AudienceCriteriaDO)item$iv$iv;
            Collection collection = destination$iv$iv;
            boolean bl = false;
            collection.add(this.fromCriteriaDO((AudienceCriteriaDO)it));
        }
        List list = (List)destination$iv$iv;
        AudienceCriteriaGroupOperatorVO audienceCriteriaGroupOperatorVO2 = audienceCriteriaGroupOperatorVO;
        return new AudienceCriteriaGroupVO(audienceCriteriaGroupOperatorVO2, list);
    }

    /*
     * WARNING - void declaration
     */
    private final AudienceCriteriaVO fromCriteriaDO(AudienceCriteriaDO from) {
        void $this$mapTo$iv$iv;
        Iterable $this$map$iv = from.getConditions();
        boolean $i$f$map = false;
        Iterable iterable = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            void it;
            AudienceCriterionDO audienceCriterionDO = (AudienceCriterionDO)item$iv$iv;
            Collection collection = destination$iv$iv;
            boolean bl = false;
            collection.add(this.fromCriterionDO((AudienceCriterionDO)it));
        }
        List list = (List)destination$iv$iv;
        return new AudienceCriteriaVO(list);
    }

    private final AudienceCriterionVO fromCriterionDO(AudienceCriterionDO from) {
        return new AudienceCriterionVO(AudienceCriterionTypeVO.valueOf(from.getType()), AudienceCriterionOperatorVO.valueOf(from.getOperator()), from.getValue());
    }

    private final AudienceRecordVO fromPersistenceEntity(AudienceRecordDO from) {
        return new AudienceRecordVO(from.getDataKey(), from.getEmail(), from.getPhone(), from.getMadid(), from.getFirstName(), from.getLastName(), from.getFirstInitial(), from.getZipCode(), from.getCity(), from.getState(), from.getCountry(), from.getBirthYear(), from.getBirthMonth(), from.getBirthDay(), from.getGender(), from.getSgwEntityId(), from.getClientSessionId(), from.getExternalId());
    }

    /*
     * WARNING - void declaration
     */
    private final AudienceCriteriaGroupDO toPersistenceEntity(AudienceCriteriaGroupVO from) {
        void $this$mapTo$iv$iv;
        void $this$map$iv;
        Iterable iterable = from.getCriteriaList();
        String string = from.getOperator().name();
        boolean $i$f$map = false;
        void var4_5 = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            void it;
            AudienceCriteriaVO audienceCriteriaVO = (AudienceCriteriaVO)item$iv$iv;
            Collection collection = destination$iv$iv;
            boolean bl = false;
            collection.add(this.toCriteriaDO((AudienceCriteriaVO)it));
        }
        List list = (List)destination$iv$iv;
        String string2 = string;
        return new AudienceCriteriaGroupDO(string2, list);
    }

    /*
     * WARNING - void declaration
     */
    private final AudienceCriteriaDO toCriteriaDO(AudienceCriteriaVO from) {
        void $this$mapTo$iv$iv;
        Iterable $this$map$iv = from.getConditions();
        boolean $i$f$map = false;
        Iterable iterable = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            void it;
            AudienceCriterionVO audienceCriterionVO = (AudienceCriterionVO)item$iv$iv;
            Collection collection = destination$iv$iv;
            boolean bl = false;
            collection.add(this.toCriterionDO((AudienceCriterionVO)it));
        }
        List list = (List)destination$iv$iv;
        return new AudienceCriteriaDO(list);
    }

    private final AudienceCriterionDO toCriterionDO(AudienceCriterionVO from) {
        return new AudienceCriterionDO(from.getType().name(), from.getOperator().name(), from.getValue());
    }

    @NotNull
    public final AudienceDataDO toPersistenceEntity(@NotNull AudienceEventVO from, @NotNull String storeId, @NotNull String dataKey) {
        Intrinsics.checkNotNullParameter((Object)from, (String)"from");
        Intrinsics.checkNotNullParameter((Object)storeId, (String)"storeId");
        Intrinsics.checkNotNullParameter((Object)dataKey, (String)"dataKey");
        Instant currentTimeStamp = Instant.now();
        AudienceEventDataDO eventEntity = this.toPersistenceEntityEvent(from);
        List eventList = CollectionsKt.listOf((Object)eventEntity);
        String string = from.getEmail();
        String string2 = from.getPhone();
        Intrinsics.checkNotNull((Object)currentTimeStamp);
        return new AudienceDataDO(dataKey, storeId, string, string2, eventList, currentTimeStamp, currentTimeStamp, 1);
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    public final AudienceDataDO toPersistenceEntity(@NotNull AudienceEventVO from, @NotNull AudienceDataDO to) {
        void $this$toPersistenceEntity_u24lambda_u246;
        List list;
        String string;
        Intrinsics.checkNotNullParameter((Object)from, (String)"from");
        Intrinsics.checkNotNullParameter((Object)to, (String)"to");
        AudienceEventDataDO eventEntity = this.toPersistenceEntityEvent(from);
        String string2 = to.getDataKey();
        String string3 = from.getEmail();
        if (string3 == null) {
            string3 = to.getEmail();
        }
        if ((string = from.getPhone()) == null) {
            string = to.getPhone();
        }
        List list2 = list = CollectionsKt.toMutableList((Collection)to.getEvents());
        String string4 = string;
        String string5 = string3;
        String string6 = null;
        String string7 = string2;
        AudienceDataDO audienceDataDO = to;
        boolean bl = false;
        $this$toPersistenceEntity_u24lambda_u246.add(eventEntity);
        Unit unit = Unit.INSTANCE;
        Instant instant = Instant.now();
        Intrinsics.checkNotNullExpressionValue((Object)instant, (String)"now(...)");
        return AudienceDataDO.copy$default(audienceDataDO, string7, string6, string5, string4, list, instant, null, 0, 194, null);
    }

    private final AudienceEventDataDO toPersistenceEntityEvent(AudienceEventVO from) {
        String deviceType = this.toPersistenceDeviceType(from);
        Instant currentTimeStamp = Instant.now();
        String string = from.getEventName();
        Map<String, Object> map = from.getCustomData();
        String string2 = from.getEmail();
        String string3 = from.getPhone();
        String string4 = from.getGender();
        Integer n = from.getBirthYear();
        Integer n2 = from.getBirthMonth();
        Integer n3 = from.getBirthDay();
        String string5 = from.getLastname();
        String string6 = from.getFirstname();
        String string7 = from.getFirstInitial();
        String string8 = from.getUsState();
        String string9 = from.getCity();
        String string10 = from.getZipCode();
        String string11 = from.getCountry();
        String string12 = from.getMadid();
        String string13 = from.getExternalId();
        String string14 = from.getClickId();
        String string15 = from.getCampaignId();
        String string16 = from.getSgwEntityId();
        String string17 = from.getClientSessionId();
        String string18 = from.getAnonId();
        Instant instant = from.getEventTime();
        Intrinsics.checkNotNull((Object)currentTimeStamp);
        return new AudienceEventDataDO(null, string, map, string2, string3, string4, n, n2, n3, string6, string5, string7, string8, string9, string10, string11, string12, string13, deviceType, string14, string15, string16, string17, string18, instant, currentTimeStamp);
    }

    private final String toPersistenceDeviceType(AudienceEventVO from) {
        return "TBD";
    }

    @NotNull
    public final AudienceRecordDO toPersistenceRecordEntity(@NotNull AudienceDataDO from, @Nullable AudienceRecordDO to) {
        Intrinsics.checkNotNullParameter((Object)from, (String)"from");
        AudienceRecordBuilder builder = new AudienceRecordBuilder(from.getDataKey(), to);
        Iterable $this$forEach$iv = CollectionsKt.asReversed(from.getEvents());
        boolean $i$f$forEach = false;
        for (Object element$iv : $this$forEach$iv) {
            AudienceEventDataDO event = (AudienceEventDataDO)element$iv;
            boolean bl = false;
            if (builder.updateWithEvent(event)) continue;
        }
        return builder.build();
    }

    public static /* synthetic */ AudienceRecordDO toPersistenceRecordEntity$default(AudienceDataObjectMapper audienceDataObjectMapper, AudienceDataDO audienceDataDO, AudienceRecordDO audienceRecordDO, int n, Object object) {
        if ((n & 2) != 0) {
            audienceRecordDO = null;
        }
        return audienceDataObjectMapper.toPersistenceRecordEntity(audienceDataDO, audienceRecordDO);
    }

    public static final /* synthetic */ AudienceRecordVO access$fromPersistenceEntity(AudienceDataObjectMapper $this, AudienceRecordDO from) {
        return $this.fromPersistenceEntity(from);
    }
}

