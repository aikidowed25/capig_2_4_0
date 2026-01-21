/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.access.AudienceBaseAccessPatterns$Entry
 *  com.facebook.business.cloudbridge.config.access.AudienceCriteria
 *  com.facebook.business.cloudbridge.config.access.AudienceCriteriaGroup
 *  com.facebook.business.cloudbridge.config.access.AudienceCriterion
 *  com.facebook.business.cloudbridge.config.access.AudienceRuleAccessPatterns
 *  com.facebook.business.cloudbridge.config.access.AudienceRuleData
 *  com.facebook.business.cloudbridge.config.access.AudienceRuleKey
 *  com.facebook.business.cloudbridge.config.access.ConfigKey
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.BaseConfigObject
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.audience.daos.impl;

import com.facebook.business.audience.daos.interfaces.AudienceRuleDao;
import com.facebook.business.audience.dos.AudienceCriteriaDO;
import com.facebook.business.audience.dos.AudienceCriteriaGroupDO;
import com.facebook.business.audience.dos.AudienceCriterionDO;
import com.facebook.business.audience.dos.AudienceRuleDO;
import com.facebook.business.cloudbridge.config.access.AudienceBaseAccessPatterns;
import com.facebook.business.cloudbridge.config.access.AudienceCriteria;
import com.facebook.business.cloudbridge.config.access.AudienceCriteriaGroup;
import com.facebook.business.cloudbridge.config.access.AudienceCriterion;
import com.facebook.business.cloudbridge.config.access.AudienceRuleAccessPatterns;
import com.facebook.business.cloudbridge.config.access.AudienceRuleData;
import com.facebook.business.cloudbridge.config.access.AudienceRuleKey;
import com.facebook.business.cloudbridge.config.access.ConfigKey;
import com.facebook.business.cloudbridge.storage.config.dataobjects.BaseConfigObject;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0010\t\n\u0000\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u000bH\u0002J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u000eH\u0002J \u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0010j\u0002`\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J \u0010\u0016\u001a\u00020\u00152\u0016\u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0010j\u0002`\u0013H\u0002J\u0010\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0010\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\nH\u0002J\u0010\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\rH\u0002J\u0018\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0016J\u0016\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00150\"2\u0006\u0010#\u001a\u00020\u001eH\u0016J\u0016\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00150\"2\u0006\u0010%\u001a\u00020\u001eH\u0016J\u0012\u0010&\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\u0018\u0010'\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0016J\u0010\u0010(\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\u0010\u0010)\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0018\u0010*\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010+\u001a\u00020,H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006-"}, d2={"Lcom/facebook/business/audience/daos/impl/AudienceRuleDaoImpl;", "Lcom/facebook/business/audience/daos/interfaces/AudienceRuleDao;", "accessPatterns", "Lcom/facebook/business/cloudbridge/config/access/AudienceRuleAccessPatterns;", "(Lcom/facebook/business/cloudbridge/config/access/AudienceRuleAccessPatterns;)V", "convertCriteria", "Lcom/facebook/business/cloudbridge/config/access/AudienceCriteria;", "from", "Lcom/facebook/business/audience/dos/AudienceCriteriaDO;", "convertCriteriaGroup", "Lcom/facebook/business/cloudbridge/config/access/AudienceCriteriaGroup;", "Lcom/facebook/business/audience/dos/AudienceCriteriaGroupDO;", "convertCriterion", "Lcom/facebook/business/cloudbridge/config/access/AudienceCriterion;", "Lcom/facebook/business/audience/dos/AudienceCriterionDO;", "convertDoToEntry", "Lcom/facebook/business/cloudbridge/config/access/AudienceBaseAccessPatterns$Entry;", "Lcom/facebook/business/cloudbridge/config/access/AudienceRuleKey;", "Lcom/facebook/business/cloudbridge/config/access/AudienceRuleData;", "Lcom/facebook/business/cloudbridge/config/access/AudienceRuleEntry;", "audienceRuleDO", "Lcom/facebook/business/audience/dos/AudienceRuleDO;", "convertEntryToDo", "entry", "convertToCriteriaDO", "convertToCriteriaGroupDO", "convertToCriterionDO", "decrementNumRecords", "", "ruleId", "", "delta", "", "findAllByStoreId", "", "storeId", "findAllByTenantId", "tenantId", "findRuleById", "incrementNumRecords", "remove", "saveOrUpdate", "setNumRecords", "numRecords", "", "signals.cloudbridge.v2.audience.jar-java17"})
@SourceDebugExtension(value={"SMAP\nAudienceRuleDaoImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AudienceRuleDaoImpl.kt\ncom/facebook/business/audience/daos/impl/AudienceRuleDaoImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,133:1\n1#2:134\n1557#3:135\n1628#3,3:136\n1557#3:139\n1628#3,3:140\n1557#3:143\n1628#3,3:144\n1557#3:147\n1628#3,3:148\n1557#3:151\n1628#3,3:152\n1557#3:155\n1628#3,3:156\n*S KotlinDebug\n*F\n+ 1 AudienceRuleDaoImpl.kt\ncom/facebook/business/audience/daos/impl/AudienceRuleDaoImpl\n*L\n61#1:135\n61#1:136,3\n66#1:139\n66#1:140,3\n76#1:143\n76#1:144,3\n81#1:147\n81#1:148,3\n95#1:151\n95#1:152,3\n99#1:155\n99#1:156,3\n*E\n"})
public final class AudienceRuleDaoImpl
implements AudienceRuleDao {
    @NotNull
    private final AudienceRuleAccessPatterns accessPatterns;

    @Inject
    public AudienceRuleDaoImpl(@NotNull AudienceRuleAccessPatterns accessPatterns) {
        Intrinsics.checkNotNullParameter((Object)accessPatterns, (String)"accessPatterns");
        this.accessPatterns = accessPatterns;
    }

    private final AudienceBaseAccessPatterns.Entry<AudienceRuleKey, AudienceRuleData> convertDoToEntry(AudienceRuleDO audienceRuleDO) {
        String string = audienceRuleDO.getId();
        if (string == null) {
            string = AudienceRuleKey.Companion.createRuleId(audienceRuleDO.getStoreId());
        }
        String ruleId = string;
        return new AudienceBaseAccessPatterns.Entry((Object)new AudienceRuleKey(ruleId), (Object)new AudienceRuleData(audienceRuleDO.getName(), audienceRuleDO.getStatus(), audienceRuleDO.getNumRecords(), CollectionsKt.toList((Iterable)audienceRuleDO.getConsumerIds()), audienceRuleDO.getCreatedOn(), audienceRuleDO.getLastScannedTimestamp(), audienceRuleDO.getDescription(), this.convertCriteriaGroup(audienceRuleDO.getCriteriaGroup())));
    }

    private final AudienceRuleDO convertEntryToDo(AudienceBaseAccessPatterns.Entry<AudienceRuleKey, AudienceRuleData> entry) {
        Object object;
        String string;
        Instant instant;
        Instant instant2;
        List list;
        long l;
        String string2;
        String string3;
        String string4;
        String string5;
        block3: {
            block2: {
                string5 = ((AudienceRuleKey)entry.getKey()).getRuleId();
                string4 = ((AudienceRuleKey)entry.getKey()).storeId();
                string3 = ((AudienceRuleData)entry.getData()).getName();
                string2 = ((AudienceRuleData)entry.getData()).getStatus();
                l = ((AudienceRuleData)entry.getData()).getNumRecords();
                list = CollectionsKt.toList((Iterable)((AudienceRuleData)entry.getData()).getConsumerIds());
                instant2 = ((AudienceRuleData)entry.getData()).getCreateTime();
                instant = ((AudienceRuleData)entry.getData()).getLastEventTime();
                string = ((AudienceRuleData)entry.getData()).getDescription();
                object = ((AudienceRuleData)entry.getData()).getCriteriaGroup();
                if (object == null) break block2;
                AudienceCriteriaGroup it = object;
                boolean bl = false;
                AudienceCriteriaGroupDO audienceCriteriaGroupDO = this.convertToCriteriaGroupDO(it);
                object = audienceCriteriaGroupDO;
                if (audienceCriteriaGroupDO != null) break block3;
            }
            object = new AudienceCriteriaGroupDO("NO_CRITERIA", CollectionsKt.emptyList());
        }
        Object object2 = object;
        return new AudienceRuleDO(string5, string4, string3, string2, list, l, instant, instant2, string, (AudienceCriteriaGroupDO)object2);
    }

    /*
     * WARNING - void declaration
     */
    private final AudienceCriteriaGroupDO convertToCriteriaGroupDO(AudienceCriteriaGroup from) {
        void $this$mapTo$iv$iv;
        void $this$map$iv;
        Iterable iterable = from.getCriteriaList();
        String string = from.getOperator();
        boolean $i$f$map = false;
        void var4_5 = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            void it;
            AudienceCriteria audienceCriteria = (AudienceCriteria)item$iv$iv;
            Collection collection = destination$iv$iv;
            boolean bl = false;
            collection.add(this.convertToCriteriaDO((AudienceCriteria)it));
        }
        List list = (List)destination$iv$iv;
        String string2 = string;
        return new AudienceCriteriaGroupDO(string2, list);
    }

    /*
     * WARNING - void declaration
     */
    private final AudienceCriteriaDO convertToCriteriaDO(AudienceCriteria from) {
        void $this$mapTo$iv$iv;
        Iterable $this$map$iv = from.getConditions();
        boolean $i$f$map = false;
        Iterable iterable = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            void it;
            AudienceCriterion audienceCriterion = (AudienceCriterion)item$iv$iv;
            Collection collection = destination$iv$iv;
            boolean bl = false;
            collection.add(this.convertToCriterionDO((AudienceCriterion)it));
        }
        List list = (List)destination$iv$iv;
        return new AudienceCriteriaDO(list);
    }

    private final AudienceCriterionDO convertToCriterionDO(AudienceCriterion from) {
        return new AudienceCriterionDO(from.getType(), from.getOperator(), from.getValue());
    }

    /*
     * WARNING - void declaration
     */
    private final AudienceCriteriaGroup convertCriteriaGroup(AudienceCriteriaGroupDO from) {
        void $this$mapTo$iv$iv;
        void $this$map$iv;
        Iterable iterable = from.getCriteriaList();
        String string = from.getOperator();
        boolean $i$f$map = false;
        void var4_5 = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            void it;
            AudienceCriteriaDO audienceCriteriaDO = (AudienceCriteriaDO)item$iv$iv;
            Collection collection = destination$iv$iv;
            boolean bl = false;
            collection.add(this.convertCriteria((AudienceCriteriaDO)it));
        }
        List list = (List)destination$iv$iv;
        String string2 = string;
        return new AudienceCriteriaGroup(string2, list);
    }

    /*
     * WARNING - void declaration
     */
    private final AudienceCriteria convertCriteria(AudienceCriteriaDO from) {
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
            collection.add(this.convertCriterion((AudienceCriterionDO)it));
        }
        List list = (List)destination$iv$iv;
        return new AudienceCriteria(list);
    }

    private final AudienceCriterion convertCriterion(AudienceCriterionDO from) {
        return new AudienceCriterion(from.getType(), from.getOperator(), from.getValue());
    }

    @Override
    @NotNull
    public AudienceRuleDO saveOrUpdate(@NotNull AudienceRuleDO audienceRuleDO) {
        Intrinsics.checkNotNullParameter((Object)audienceRuleDO, (String)"audienceRuleDO");
        AudienceBaseAccessPatterns.Entry<AudienceRuleKey, AudienceRuleData> entry = this.convertDoToEntry(audienceRuleDO);
        AudienceBaseAccessPatterns.Entry saved = this.accessPatterns.save((ConfigKey)entry.getKey(), (BaseConfigObject)entry.getData());
        return this.convertEntryToDo((AudienceBaseAccessPatterns.Entry<AudienceRuleKey, AudienceRuleData>)saved);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    @NotNull
    public List<AudienceRuleDO> findAllByTenantId(@NotNull String tenantId) {
        void $this$mapTo$iv$iv;
        Intrinsics.checkNotNullParameter((Object)tenantId, (String)"tenantId");
        Iterable $this$map$iv = this.accessPatterns.getByTenant(tenantId);
        boolean $i$f$map = false;
        Iterable iterable = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            void entry;
            AudienceBaseAccessPatterns.Entry entry2 = (AudienceBaseAccessPatterns.Entry)item$iv$iv;
            Collection collection = destination$iv$iv;
            boolean bl = false;
            collection.add(this.convertEntryToDo((AudienceBaseAccessPatterns.Entry<AudienceRuleKey, AudienceRuleData>)entry));
        }
        return (List)destination$iv$iv;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    @NotNull
    public List<AudienceRuleDO> findAllByStoreId(@NotNull String storeId) {
        void $this$mapTo$iv$iv;
        Intrinsics.checkNotNullParameter((Object)storeId, (String)"storeId");
        Iterable $this$map$iv = this.accessPatterns.getByStoreId(storeId);
        boolean $i$f$map = false;
        Iterable iterable = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            void entry;
            AudienceBaseAccessPatterns.Entry entry2 = (AudienceBaseAccessPatterns.Entry)item$iv$iv;
            Collection collection = destination$iv$iv;
            boolean bl = false;
            collection.add(this.convertEntryToDo((AudienceBaseAccessPatterns.Entry<AudienceRuleKey, AudienceRuleData>)entry));
        }
        return (List)destination$iv$iv;
    }

    @Override
    @Nullable
    public AudienceRuleDO findRuleById(@NotNull String ruleId) {
        AudienceRuleDO audienceRuleDO;
        Intrinsics.checkNotNullParameter((Object)ruleId, (String)"ruleId");
        AudienceBaseAccessPatterns.Entry entry = this.accessPatterns.get((ConfigKey)new AudienceRuleKey(ruleId));
        if (entry != null) {
            AudienceBaseAccessPatterns.Entry entry2 = entry;
            boolean bl = false;
            audienceRuleDO = this.convertEntryToDo((AudienceBaseAccessPatterns.Entry<AudienceRuleKey, AudienceRuleData>)entry2);
        } else {
            audienceRuleDO = null;
        }
        return audienceRuleDO;
    }

    @Override
    public void remove(@NotNull String ruleId) {
        Intrinsics.checkNotNullParameter((Object)ruleId, (String)"ruleId");
        this.accessPatterns.delete((ConfigKey)new AudienceRuleKey(ruleId));
    }

    @Override
    public void incrementNumRecords(@NotNull String ruleId, int delta) {
        AudienceRuleData ruleData;
        Intrinsics.checkNotNullParameter((Object)ruleId, (String)"ruleId");
        AudienceRuleKey key = new AudienceRuleKey(ruleId);
        AudienceBaseAccessPatterns.Entry entry = this.accessPatterns.get((ConfigKey)key);
        Object object = ruleData = entry != null ? (AudienceRuleData)entry.getData() : null;
        if (ruleData != null) {
            long newNumRecords = RangesKt.coerceAtLeast((long)(ruleData.getNumRecords() + (long)delta), (long)0L);
            AudienceRuleData updatedData = AudienceRuleData.copy$default((AudienceRuleData)ruleData, null, null, (long)newNumRecords, null, null, null, null, null, (int)251, null);
            this.accessPatterns.save((ConfigKey)key, (BaseConfigObject)updatedData);
        }
    }

    @Override
    public void decrementNumRecords(@NotNull String ruleId, int delta) {
        Intrinsics.checkNotNullParameter((Object)ruleId, (String)"ruleId");
        this.incrementNumRecords(ruleId, -delta);
    }

    @Override
    public void setNumRecords(@NotNull String ruleId, long numRecords) {
        AudienceRuleData ruleData;
        Intrinsics.checkNotNullParameter((Object)ruleId, (String)"ruleId");
        AudienceRuleKey key = new AudienceRuleKey(ruleId);
        AudienceBaseAccessPatterns.Entry entry = this.accessPatterns.get((ConfigKey)key);
        Object object = ruleData = entry != null ? (AudienceRuleData)entry.getData() : null;
        if (ruleData != null) {
            AudienceRuleData updatedData = AudienceRuleData.copy$default((AudienceRuleData)ruleData, null, null, (long)numRecords, null, null, null, null, null, (int)251, null);
            this.accessPatterns.save((ConfigKey)key, (BaseConfigObject)updatedData);
        }
    }
}

