/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.TuplesKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.audience.managers.impls;

import com.facebook.business.audience.dos.AudienceDataDO;
import com.facebook.business.audience.managers.interfaces.AudienceDataManager;
import com.facebook.business.audience.managers.interfaces.AudienceRuleManager;
import com.facebook.business.audience.mapping.AudienceDataObjectMapper;
import com.facebook.business.audience.vos.AudienceEventVO;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u001e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0016J\u0010\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\rH\u0002J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\rH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0012"}, d2={"Lcom/facebook/business/audience/managers/impls/AudienceDataManagerImpl;", "Lcom/facebook/business/audience/managers/interfaces/AudienceDataManager;", "dataObjectMapper", "Lcom/facebook/business/audience/mapping/AudienceDataObjectMapper;", "audienceRuleManager", "Lcom/facebook/business/audience/managers/interfaces/AudienceRuleManager;", "(Lcom/facebook/business/audience/mapping/AudienceDataObjectMapper;Lcom/facebook/business/audience/managers/interfaces/AudienceRuleManager;)V", "addEventsToStore", "", "storeId", "", "events", "", "Lcom/facebook/business/audience/vos/AudienceEventVO;", "getDataKey", "event", "hasKeyIdentifier", "", "signals.cloudbridge.v2.audience.jar-java17"})
@SourceDebugExtension(value={"SMAP\nAudienceDataManagerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AudienceDataManagerImpl.kt\ncom/facebook/business/audience/managers/impls/AudienceDataManagerImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 5 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,82:1\n1611#2,9:83\n1863#2:92\n1864#2:94\n1620#2:95\n1498#2:96\n1528#2,3:97\n1531#2,3:107\n1797#2,3:113\n1755#2,3:117\n1755#2,3:120\n1#3:93\n381#4,7:100\n126#5:110\n153#5,2:111\n155#5:116\n*S KotlinDebug\n*F\n+ 1 AudienceDataManagerImpl.kt\ncom/facebook/business/audience/managers/impls/AudienceDataManagerImpl\n*L\n20#1:83,9\n20#1:92\n20#1:94\n20#1:95\n28#1:96\n28#1:97,3\n28#1:107,3\n41#1:113,3\n78#1:117,3\n79#1:120,3\n20#1:93\n28#1:100,7\n31#1:110\n31#1:111,2\n31#1:116\n*E\n"})
public final class AudienceDataManagerImpl
implements AudienceDataManager {
    @NotNull
    private final AudienceDataObjectMapper dataObjectMapper;
    @NotNull
    private final AudienceRuleManager audienceRuleManager;

    @Inject
    public AudienceDataManagerImpl(@NotNull AudienceDataObjectMapper dataObjectMapper, @NotNull AudienceRuleManager audienceRuleManager) {
        Intrinsics.checkNotNullParameter((Object)dataObjectMapper, (String)"dataObjectMapper");
        Intrinsics.checkNotNullParameter((Object)audienceRuleManager, (String)"audienceRuleManager");
        this.dataObjectMapper = dataObjectMapper;
        this.audienceRuleManager = audienceRuleManager;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void addEventsToStore(@NotNull String storeId, @NotNull List<AudienceEventVO> events) {
        void $this$mapTo$iv$iv;
        Object audienceDataDOMap;
        Collection<AudienceDataDO> collection;
        void $this$groupByTo$iv$iv;
        void $this$groupBy$iv;
        void $this$mapNotNullTo$iv$iv;
        Iterable $this$mapNotNull$iv;
        Intrinsics.checkNotNullParameter((Object)storeId, (String)"storeId");
        Intrinsics.checkNotNullParameter(events, (String)"events");
        Iterable iterable = events;
        boolean $i$f$mapNotNull = false;
        void var6_6 = $this$mapNotNull$iv;
        Object destination$iv$iv = new ArrayList();
        boolean $i$f$mapNotNullTo = false;
        Iterator $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv;
        boolean $i$f$forEach = false;
        Iterator iterator = $this$forEach$iv$iv$iv.iterator();
        while (iterator.hasNext()) {
            Pair it$iv$iv;
            Object element$iv$iv$iv;
            Object element$iv$iv = element$iv$iv$iv = iterator.next();
            boolean bl = false;
            AudienceEventVO event = (AudienceEventVO)element$iv$iv;
            boolean bl2 = false;
            String dataKey = this.getDataKey(event);
            if ((StringsKt.isBlank((CharSequence)dataKey) ? null : TuplesKt.to((Object)dataKey, (Object)event)) == null) continue;
            it$iv$iv = it$iv$iv;
            boolean bl3 = false;
            destination$iv$iv.add(it$iv$iv);
        }
        $this$mapNotNull$iv = (List)destination$iv$iv;
        boolean $i$f$groupBy = false;
        $this$mapNotNullTo$iv$iv = $this$groupBy$iv;
        destination$iv$iv = new LinkedHashMap();
        boolean $i$f$groupByTo = false;
        for (Object element$iv$iv : $this$groupByTo$iv$iv) {
            void it;
            Object object;
            Pair it2 = (Pair)element$iv$iv;
            boolean $i$a$-groupBy-AudienceDataManagerImpl$addEventsToStore$audienceDataDOMap$42 = false;
            String key$iv$iv = (String)it2.getFirst();
            Object $this$getOrPut$iv$iv$iv = destination$iv$iv;
            boolean $i$f$getOrPut = false;
            Object value$iv$iv$iv = $this$getOrPut$iv$iv$iv.get(key$iv$iv);
            if (value$iv$iv$iv == null) {
                boolean bl = false;
                List answer$iv$iv$iv = new ArrayList();
                $this$getOrPut$iv$iv$iv.put(key$iv$iv, answer$iv$iv$iv);
                object = answer$iv$iv$iv;
            } else {
                object = value$iv$iv$iv;
            }
            List list$iv$iv = (List)object;
            Pair $i$a$-groupBy-AudienceDataManagerImpl$addEventsToStore$audienceDataDOMap$42 = (Pair)element$iv$iv;
            collection = list$iv$iv;
            boolean bl = false;
            collection.add((AudienceDataDO)((Object)((AudienceEventVO)it.getSecond())));
        }
        Object $this$map$iv = audienceDataDOMap = destination$iv$iv;
        boolean $i$f$map = false;
        destination$iv$iv = $this$map$iv;
        Collection destination$iv$iv2 = new ArrayList($this$map$iv.size());
        boolean $i$f$mapTo = false;
        Iterator iterator2 = $this$mapTo$iv$iv.entrySet().iterator();
        while (iterator2.hasNext()) {
            Map.Entry item$iv$iv;
            Map.Entry entry = item$iv$iv = iterator2.next();
            collection = destination$iv$iv2;
            boolean bl = false;
            String dataKey = (String)entry.getKey();
            List events2 = (List)entry.getValue();
            AudienceDataDO initialEntity = this.dataObjectMapper.toPersistenceEntity((AudienceEventVO)CollectionsKt.first((List)events2), storeId, dataKey);
            Iterable $this$fold$iv = CollectionsKt.drop((Iterable)events2, (int)1);
            boolean $i$f$fold = false;
            AudienceDataDO accumulator$iv = initialEntity;
            for (Object element$iv : $this$fold$iv) {
                void event;
                AudienceEventVO audienceEventVO = (AudienceEventVO)element$iv;
                AudienceDataDO acc = accumulator$iv;
                boolean bl4 = false;
                accumulator$iv = this.dataObjectMapper.toPersistenceEntity((AudienceEventVO)event, acc);
            }
            collection.add(accumulator$iv);
        }
        List audienceDataDOList = (List)destination$iv$iv2;
        this.audienceRuleManager.onAudiencesUpdate(storeId, audienceDataDOList);
    }

    private final String getDataKey(AudienceEventVO event) {
        CharSequence charSequence = event.getExternalId();
        return !(charSequence == null || StringsKt.isBlank((CharSequence)charSequence)) ? "exId_" + event.getExternalId() : (!((charSequence = (CharSequence)event.getMadid()) == null || StringsKt.isBlank((CharSequence)charSequence)) ? "madId_" + event.getMadid() : (!((charSequence = (CharSequence)event.getAnonId()) == null || StringsKt.isBlank((CharSequence)charSequence)) ? "anId_" + event.getAnonId() : (!((charSequence = (CharSequence)event.getClientSessionId()) == null || StringsKt.isBlank((CharSequence)charSequence)) ? "csId_" + event.getClientSessionId() : (!((charSequence = (CharSequence)event.getSgwEntityId()) == null || StringsKt.isBlank((CharSequence)charSequence)) ? "sgwId_" + event.getSgwEntityId() : ""))));
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private final boolean hasKeyIdentifier(AudienceEventVO event) {
        boolean bl;
        Object it;
        Object element$iv;
        Iterator iterator;
        boolean bl2;
        Object[] objectArray = new String[]{event.getEmail(), event.getExternalId(), event.getPhone(), event.getGender(), event.getFirstname(), event.getLastname(), event.getFirstInitial(), event.getCity(), event.getUsState(), event.getZipCode(), event.getMadid(), event.getCountry()};
        Object $this$any$iv = (Object[])CollectionsKt.listOf((Object[])objectArray);
        boolean $i$f$any = false;
        if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
            bl2 = false;
        } else {
            iterator = $this$any$iv.iterator();
            while (iterator.hasNext()) {
                element$iv = iterator.next();
                it = (String)element$iv;
                boolean bl3 = false;
                CharSequence charSequence = (CharSequence)it;
                if (charSequence != null) {
                    if (!StringsKt.isBlank((CharSequence)charSequence)) return true;
                }
                boolean bl4 = true;
                if (!bl4) {
                    return true;
                }
                boolean bl5 = false;
                if (!bl5) continue;
                return true;
            }
            bl2 = false;
        }
        if (bl2) return true;
        $this$any$iv = new Integer[]{event.getBirthYear(), event.getBirthMonth(), event.getBirthDay()};
        $this$any$iv = CollectionsKt.listOf((Object[])$this$any$iv);
        $i$f$any = false;
        if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
            return false;
        }
        iterator = $this$any$iv.iterator();
        do {
            if (!iterator.hasNext()) return false;
            element$iv = iterator.next();
            it = (Integer)element$iv;
            boolean bl6 = false;
            if (it != null) {
                return true;
            }
            bl = false;
        } while (!bl);
        return true;
    }
}

