/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.access.partner.PartnerAccessPatterns
 *  com.facebook.business.cloudbridge.dao.partner.PartnerUsageDbDao
 *  com.facebook.business.cloudbridge.datamodels.partner.PartnerUsage
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.PartnerSpecificConfigObject
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.config.access.partner;

import com.facebook.business.cloudbridge.config.access.partner.PartnerAccessPatterns;
import com.facebook.business.cloudbridge.config.access.partner.PartnerUsageValue;
import com.facebook.business.cloudbridge.dao.partner.PartnerUsageDbDao;
import com.facebook.business.cloudbridge.datamodels.partner.PartnerUsage;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PartnerSpecificConfigObject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0096@\u00a2\u0006\u0002\u0010\tJ\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0006H\u0096@\u00a2\u0006\u0002\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000e"}, d2={"Lcom/facebook/business/cloudbridge/config/access/partner/PartnerUsageAccessDaoImpl;", "Lcom/facebook/business/cloudbridge/dao/partner/PartnerUsageDbDao;", "partnerAccessPatterns", "Lcom/facebook/business/cloudbridge/config/access/partner/PartnerAccessPatterns;", "(Lcom/facebook/business/cloudbridge/config/access/partner/PartnerAccessPatterns;)V", "get", "Lcom/facebook/business/cloudbridge/datamodels/partner/PartnerUsage;", "partnerId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveOrUpdate", "", "dbObject", "(Lcom/facebook/business/cloudbridge/datamodels/partner/PartnerUsage;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.v2.libs.db.cloudbridge-access-dao.jar-java17"})
@SourceDebugExtension(value={"SMAP\nPartnerUsageAccessDaoImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PartnerUsageAccessDaoImpl.kt\ncom/facebook/business/cloudbridge/config/access/partner/PartnerUsageAccessDaoImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,23:1\n1611#2,9:24\n1863#2:33\n1864#2:35\n1620#2:36\n295#2,2:37\n1#3:34\n*S KotlinDebug\n*F\n+ 1 PartnerUsageAccessDaoImpl.kt\ncom/facebook/business/cloudbridge/config/access/partner/PartnerUsageAccessDaoImpl\n*L\n15#1:24,9\n15#1:33\n15#1:35\n15#1:36\n16#1:37,2\n15#1:34\n*E\n"})
public final class PartnerUsageAccessDaoImpl
implements PartnerUsageDbDao {
    @NotNull
    private final PartnerAccessPatterns partnerAccessPatterns;

    @Inject
    public PartnerUsageAccessDaoImpl(@NotNull PartnerAccessPatterns partnerAccessPatterns) {
        Intrinsics.checkNotNullParameter((Object)partnerAccessPatterns, (String)"partnerAccessPatterns");
        this.partnerAccessPatterns = partnerAccessPatterns;
    }

    /*
     * WARNING - void declaration
     */
    @Nullable
    public Object get(@NotNull String partnerId, @NotNull Continuation<? super PartnerUsage> $completion) {
        Object v0;
        block2: {
            void $this$mapNotNullTo$iv$iv;
            Iterable $this$mapNotNull$iv = this.partnerAccessPatterns.loadAll(Reflection.getOrCreateKotlinClass(PartnerUsageValue.class));
            boolean $i$f$mapNotNull = false;
            Iterable iterable = $this$mapNotNull$iv;
            Collection destination$iv$iv = new ArrayList();
            boolean $i$f$mapNotNullTo = false;
            void $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv;
            boolean $i$f$forEach = false;
            Iterator iterator = $this$forEach$iv$iv$iv.iterator();
            while (iterator.hasNext()) {
                PartnerUsage it$iv$iv;
                Object element$iv$iv$iv;
                Object element$iv$iv = element$iv$iv$iv = iterator.next();
                boolean bl = false;
                PartnerUsageValue it = (PartnerUsageValue)((Object)element$iv$iv);
                boolean bl2 = false;
                if (it.getPartnerUsage() == null) continue;
                boolean bl3 = false;
                destination$iv$iv.add(it$iv$iv);
            }
            Iterable $this$firstOrNull$iv = (List)destination$iv$iv;
            boolean $i$f$firstOrNull = false;
            for (Object element$iv : $this$firstOrNull$iv) {
                PartnerUsage it = (PartnerUsage)element$iv;
                boolean bl = false;
                if (!Intrinsics.areEqual((Object)it.getPartnerId(), (Object)partnerId)) continue;
                v0 = element$iv;
                break block2;
            }
            v0 = null;
        }
        return v0;
    }

    @Nullable
    public Object saveOrUpdate(@NotNull PartnerUsage dbObject, @NotNull Continuation<? super Unit> $completion) {
        this.partnerAccessPatterns.store((PartnerSpecificConfigObject)new PartnerUsageValue(dbObject), dbObject.getPartnerId().toString());
        return Unit.INSTANCE;
    }
}

