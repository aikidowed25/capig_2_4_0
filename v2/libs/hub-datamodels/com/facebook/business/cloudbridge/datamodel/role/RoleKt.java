/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.datamodel.role;

import com.facebook.business.cloudbridge.datamodel.role.AdvertiserRole;
import com.facebook.business.cloudbridge.datamodel.role.Role;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=2, xi=48, d1={"\u0000\u0010\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u001a\u0016\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0001\u00a8\u0006\u0004"}, d2={"getTenantIdsForUserRoles", "", "", "Lcom/facebook/business/cloudbridge/datamodel/role/Role;", "signals.cloudbridge.v2.libs.hub-datamodels.jar-java17"})
@SourceDebugExtension(value={"SMAP\nRole.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Role.kt\ncom/facebook/business/cloudbridge/datamodel/role/RoleKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,44:1\n808#2,11:45\n1557#2:56\n1628#2,3:57\n*S KotlinDebug\n*F\n+ 1 Role.kt\ncom/facebook/business/cloudbridge/datamodel/role/RoleKt\n*L\n42#1:45,11\n42#1:56\n42#1:57,3\n*E\n"})
public final class RoleKt {
    /*
     * WARNING - void declaration
     */
    @NotNull
    public static final List<String> getTenantIdsForUserRoles(@NotNull List<? extends Role> $this$getTenantIdsForUserRoles) {
        void $this$mapTo$iv$iv;
        Iterable $this$filterIsInstanceTo$iv$iv;
        Intrinsics.checkNotNullParameter($this$getTenantIdsForUserRoles, (String)"<this>");
        Iterable $this$filterIsInstance$iv = $this$getTenantIdsForUserRoles;
        boolean $i$f$filterIsInstance = false;
        Iterable iterable = $this$filterIsInstance$iv;
        Collection destination$iv$iv = new ArrayList();
        boolean $i$f$filterIsInstanceTo = false;
        for (Object element$iv$iv : $this$filterIsInstanceTo$iv$iv) {
            if (!(element$iv$iv instanceof AdvertiserRole)) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        Iterable $this$map$iv = (List)destination$iv$iv;
        boolean $i$f$map = false;
        $this$filterIsInstanceTo$iv$iv = $this$map$iv;
        destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            void r;
            AdvertiserRole advertiserRole = (AdvertiserRole)item$iv$iv;
            Collection collection = destination$iv$iv;
            boolean bl = false;
            collection.add(r.getTenantId().getId());
        }
        return (List)destination$iv$iv;
    }
}

