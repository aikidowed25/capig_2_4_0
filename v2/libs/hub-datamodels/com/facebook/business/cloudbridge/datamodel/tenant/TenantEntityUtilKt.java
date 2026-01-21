/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.controlplane.account.tenant.TenantStatus
 *  com.facebook.business.cloudbridge.datamodels.tenant.Tenant
 *  com.facebook.business.cloudbridge.datamodels.tenant.TenantIngressDomain
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.datamodel.tenant;

import com.facebook.business.cloudbridge.controlplane.account.tenant.TenantStatus;
import com.facebook.business.cloudbridge.datamodel.tenant.Tenant;
import com.facebook.business.cloudbridge.datamodels.tenant.TenantIngressDomain;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=2, xi=48, d1={"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u00a8\u0006\u0003"}, d2={"toTenant", "Lcom/facebook/business/cloudbridge/datamodel/tenant/Tenant;", "Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;", "signals.cloudbridge.v2.libs.hub-datamodels.jar-java17"})
@SourceDebugExtension(value={"SMAP\nTenantEntityUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TenantEntityUtil.kt\ncom/facebook/business/cloudbridge/datamodel/tenant/TenantEntityUtilKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,14:1\n1557#2:15\n1628#2,3:16\n*S KotlinDebug\n*F\n+ 1 TenantEntityUtil.kt\ncom/facebook/business/cloudbridge/datamodel/tenant/TenantEntityUtilKt\n*L\n11#1:15\n11#1:16,3\n*E\n"})
public final class TenantEntityUtilKt {
    /*
     * WARNING - void declaration
     */
    @NotNull
    public static final Tenant toTenant(@NotNull com.facebook.business.cloudbridge.datamodels.tenant.Tenant $this$toTenant) {
        Collection<String> collection;
        void $this$mapTo$iv$iv;
        void $this$map$iv;
        Intrinsics.checkNotNullParameter((Object)$this$toTenant, (String)"<this>");
        String string = $this$toTenant.getId();
        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"getId(...)");
        String string2 = $this$toTenant.getName();
        Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"getName(...)");
        TenantStatus tenantStatus = TenantStatus.fromInt((int)$this$toTenant.getStatus());
        Intrinsics.checkNotNullExpressionValue((Object)tenantStatus, (String)"fromInt(...)");
        boolean bl = $this$toTenant.getCanPartnerManage();
        List list = $this$toTenant.getIngressDomains();
        Intrinsics.checkNotNullExpressionValue((Object)list, (String)"getIngressDomains(...)");
        Iterable iterable = list;
        boolean bl2 = bl;
        TenantStatus tenantStatus2 = tenantStatus;
        String string3 = string2;
        String string4 = string;
        boolean $i$f$map = false;
        void var3_7 = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            void it;
            TenantIngressDomain tenantIngressDomain = (TenantIngressDomain)item$iv$iv;
            collection = destination$iv$iv;
            boolean bl3 = false;
            collection.add(it.getIngressDomain());
        }
        collection = (List)destination$iv$iv;
        boolean bl4 = $this$toTenant.getIsSGWTermsAccepted();
        Collection<String> collection2 = collection;
        boolean bl5 = bl2;
        TenantStatus tenantStatus3 = tenantStatus2;
        String string5 = string3;
        String string6 = string4;
        return new Tenant(string6, string5, tenantStatus3, bl5, (List<String>)collection2, bl4);
    }
}

