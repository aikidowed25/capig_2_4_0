/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.access.AudienceBaseAccessPatterns$Entry
 *  com.facebook.business.cloudbridge.config.access.AudienceStoreAccessPatterns
 *  com.facebook.business.cloudbridge.config.access.AudienceStoreData
 *  com.facebook.business.cloudbridge.config.access.AudienceStoreKey
 *  com.facebook.business.cloudbridge.config.access.ConfigKey
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.BaseConfigObject
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.audience.daos.impl;

import com.facebook.business.audience.daos.interfaces.AudienceStoreDao;
import com.facebook.business.audience.dos.AudienceStoreDO;
import com.facebook.business.cloudbridge.config.access.AudienceBaseAccessPatterns;
import com.facebook.business.cloudbridge.config.access.AudienceStoreAccessPatterns;
import com.facebook.business.cloudbridge.config.access.AudienceStoreData;
import com.facebook.business.cloudbridge.config.access.AudienceStoreKey;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J \u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006j\u0002`\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002J \u0010\f\u001a\u00020\u000b2\u0016\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006j\u0002`\tH\u0002J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0016\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00132\u0006\u0010\u0014\u001a\u00020\u0011H\u0016J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0019"}, d2={"Lcom/facebook/business/audience/daos/impl/AudienceStoreDaoImpl;", "Lcom/facebook/business/audience/daos/interfaces/AudienceStoreDao;", "accessPatterns", "Lcom/facebook/business/cloudbridge/config/access/AudienceStoreAccessPatterns;", "(Lcom/facebook/business/cloudbridge/config/access/AudienceStoreAccessPatterns;)V", "convertDoToEntry", "Lcom/facebook/business/cloudbridge/config/access/AudienceBaseAccessPatterns$Entry;", "Lcom/facebook/business/cloudbridge/config/access/AudienceStoreKey;", "Lcom/facebook/business/cloudbridge/config/access/AudienceStoreData;", "Lcom/facebook/business/cloudbridge/config/access/AudienceStoreEntry;", "audienceStoreDO", "Lcom/facebook/business/audience/dos/AudienceStoreDO;", "convertEntryToDo", "entry", "exists", "", "storeId", "", "findAllByTenantId", "", "tenantId", "findById", "remove", "", "saveOrUpdate", "signals.cloudbridge.v2.audience.jar-java17"})
@SourceDebugExtension(value={"SMAP\nAudienceStoreDaoImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AudienceStoreDaoImpl.kt\ncom/facebook/business/audience/daos/impl/AudienceStoreDaoImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,68:1\n1557#2:69\n1628#2,3:70\n1#3:73\n*S KotlinDebug\n*F\n+ 1 AudienceStoreDaoImpl.kt\ncom/facebook/business/audience/daos/impl/AudienceStoreDaoImpl\n*L\n52#1:69\n52#1:70,3\n*E\n"})
public final class AudienceStoreDaoImpl
implements AudienceStoreDao {
    @NotNull
    private final AudienceStoreAccessPatterns accessPatterns;

    @Inject
    public AudienceStoreDaoImpl(@NotNull AudienceStoreAccessPatterns accessPatterns) {
        Intrinsics.checkNotNullParameter((Object)accessPatterns, (String)"accessPatterns");
        this.accessPatterns = accessPatterns;
    }

    private final AudienceBaseAccessPatterns.Entry<AudienceStoreKey, AudienceStoreData> convertDoToEntry(AudienceStoreDO audienceStoreDO) {
        String string = audienceStoreDO.getId();
        if (string == null) {
            string = AudienceStoreKey.Companion.createStoreId(audienceStoreDO.getTenantId());
        }
        String storeId = string;
        return new AudienceBaseAccessPatterns.Entry((Object)new AudienceStoreKey(storeId), (Object)new AudienceStoreData(audienceStoreDO.getName(), audienceStoreDO.getRetention(), audienceStoreDO.getDestinationId(), audienceStoreDO.getCreatedOn(), audienceStoreDO.getLastModifiedOn()));
    }

    private final AudienceStoreDO convertEntryToDo(AudienceBaseAccessPatterns.Entry<AudienceStoreKey, AudienceStoreData> entry) {
        String string = ((AudienceStoreKey)entry.getKey()).getStoreId();
        String string2 = ((AudienceStoreKey)entry.getKey()).tenantId();
        String string3 = ((AudienceStoreData)entry.getData()).getName();
        long l = ((AudienceStoreData)entry.getData()).getRetention();
        String string4 = ((AudienceStoreData)entry.getData()).getDestinationId();
        Instant instant = ((AudienceStoreData)entry.getData()).getCreateTime();
        Instant instant2 = ((AudienceStoreData)entry.getData()).getModifyTime();
        return new AudienceStoreDO(string, string2, string4, string3, l, instant2, instant);
    }

    @Override
    @NotNull
    public AudienceStoreDO saveOrUpdate(@NotNull AudienceStoreDO audienceStoreDO) {
        Intrinsics.checkNotNullParameter((Object)audienceStoreDO, (String)"audienceStoreDO");
        AudienceBaseAccessPatterns.Entry<AudienceStoreKey, AudienceStoreData> entry = this.convertDoToEntry(audienceStoreDO);
        AudienceBaseAccessPatterns.Entry saved = this.accessPatterns.save((ConfigKey)entry.getKey(), (BaseConfigObject)entry.getData());
        return this.convertEntryToDo((AudienceBaseAccessPatterns.Entry<AudienceStoreKey, AudienceStoreData>)saved);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    @NotNull
    public List<AudienceStoreDO> findAllByTenantId(@NotNull String tenantId) {
        void $this$mapTo$iv$iv;
        Intrinsics.checkNotNullParameter((Object)tenantId, (String)"tenantId");
        List entries = this.accessPatterns.getByTenant(tenantId);
        Iterable $this$map$iv = entries;
        boolean $i$f$map = false;
        Iterable iterable = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            void entry;
            AudienceBaseAccessPatterns.Entry entry2 = (AudienceBaseAccessPatterns.Entry)item$iv$iv;
            Collection collection = destination$iv$iv;
            boolean bl = false;
            collection.add(this.convertEntryToDo((AudienceBaseAccessPatterns.Entry<AudienceStoreKey, AudienceStoreData>)entry));
        }
        return (List)destination$iv$iv;
    }

    @Override
    @Nullable
    public AudienceStoreDO findById(@NotNull String storeId) {
        AudienceStoreDO audienceStoreDO;
        Intrinsics.checkNotNullParameter((Object)storeId, (String)"storeId");
        AudienceBaseAccessPatterns.Entry entry = this.accessPatterns.get((ConfigKey)new AudienceStoreKey(storeId));
        if (entry != null) {
            AudienceBaseAccessPatterns.Entry entry2 = entry;
            boolean bl = false;
            audienceStoreDO = this.convertEntryToDo((AudienceBaseAccessPatterns.Entry<AudienceStoreKey, AudienceStoreData>)entry2);
        } else {
            audienceStoreDO = null;
        }
        return audienceStoreDO;
    }

    @Override
    public boolean exists(@NotNull String storeId) {
        Intrinsics.checkNotNullParameter((Object)storeId, (String)"storeId");
        return this.accessPatterns.get((ConfigKey)new AudienceStoreKey(storeId)) != null;
    }

    @Override
    public void remove(@NotNull String storeId) {
        Intrinsics.checkNotNullParameter((Object)storeId, (String)"storeId");
        this.accessPatterns.delete((ConfigKey)new AudienceStoreKey(storeId));
    }
}

