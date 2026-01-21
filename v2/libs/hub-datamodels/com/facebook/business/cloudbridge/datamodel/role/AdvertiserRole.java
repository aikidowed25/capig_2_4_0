/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.datamodel.role;

import com.facebook.business.cloudbridge.datamodel.role.Role;
import com.facebook.business.cloudbridge.datamodel.role.RoleAction;
import com.facebook.business.cloudbridge.datamodel.tenant.TenantId;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004B\u000f\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0001\u00a2\u0006\u0002\u0010\u0006J\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00000\u0010J\b\u0010\u0011\u001a\u00020\u0003H\u0016R\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u000b\u001a\u00020\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u0013"}, d2={"Lcom/facebook/business/cloudbridge/datamodel/role/AdvertiserRole;", "Lcom/facebook/business/cloudbridge/datamodel/role/Role;", "roleName", "", "(Ljava/lang/String;)V", "role", "(Lcom/facebook/business/cloudbridge/datamodel/role/Role;)V", "action", "Lcom/facebook/business/cloudbridge/datamodel/role/RoleAction;", "getAction", "()Lcom/facebook/business/cloudbridge/datamodel/role/RoleAction;", "tenantId", "Lcom/facebook/business/cloudbridge/datamodel/tenant/TenantId;", "getTenantId", "()Lcom/facebook/business/cloudbridge/datamodel/tenant/TenantId;", "getChildRoles", "", "getDisplayName", "Companion", "signals.cloudbridge.v2.libs.hub-datamodels.jar-java17"})
@SourceDebugExtension(value={"SMAP\nAdvertiserRole.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdvertiserRole.kt\ncom/facebook/business/cloudbridge/datamodel/role/AdvertiserRole\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,42:1\n1557#2:43\n1628#2,3:44\n*S KotlinDebug\n*F\n+ 1 AdvertiserRole.kt\ncom/facebook/business/cloudbridge/datamodel/role/AdvertiserRole\n*L\n39#1:43\n39#1:44,3\n*E\n"})
public final class AdvertiserRole
extends Role {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final RoleAction action;
    @NotNull
    private final TenantId tenantId;

    @NotNull
    public final RoleAction getAction() {
        return this.action;
    }

    @NotNull
    public final TenantId getTenantId() {
        return this.tenantId;
    }

    public AdvertiserRole(@NotNull String roleName) {
        Intrinsics.checkNotNullParameter((Object)roleName, (String)"roleName");
        super(roleName);
        String[] stringArray = new String[]{"-"};
        List items = StringsKt.split$default((CharSequence)roleName, (String[])stringArray, (boolean)false, (int)0, (int)6, null);
        if (items.size() != 3) {
            throw new IllegalArgumentException("Malformed advertiser role name: " + roleName);
        }
        String string = ((String)items.get(1)).toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"toUpperCase(...)");
        this.action = RoleAction.valueOf(string);
        this.tenantId = new TenantId((String)items.get(2));
    }

    public AdvertiserRole(@NotNull Role role) {
        Intrinsics.checkNotNullParameter((Object)role, (String)"role");
        this(role.getName());
    }

    @Override
    @NotNull
    public String getDisplayName() {
        return this.action.getAction();
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    public final List<AdvertiserRole> getChildRoles() {
        void $this$mapTo$iv$iv;
        Iterable $this$map$iv = this.action.getChildActions();
        boolean $i$f$map = false;
        Iterable iterable = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            void it;
            RoleAction roleAction = (RoleAction)((Object)item$iv$iv);
            Collection collection = destination$iv$iv;
            boolean bl = false;
            collection.add(Companion.fromRoleAction((RoleAction)it, this.tenantId));
        }
        return (List)destination$iv$iv;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b\u00a8\u0006\u000b"}, d2={"Lcom/facebook/business/cloudbridge/datamodel/role/AdvertiserRole$Companion;", "", "()V", "buildAdvertiserRoleName", "", "action", "Lcom/facebook/business/cloudbridge/datamodel/role/RoleAction;", "tenantId", "Lcom/facebook/business/cloudbridge/datamodel/tenant/TenantId;", "fromRoleAction", "Lcom/facebook/business/cloudbridge/datamodel/role/AdvertiserRole;", "signals.cloudbridge.v2.libs.hub-datamodels.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final String buildAdvertiserRoleName(@NotNull RoleAction action, @NotNull TenantId tenantId) {
            Intrinsics.checkNotNullParameter((Object)((Object)action), (String)"action");
            Intrinsics.checkNotNullParameter((Object)tenantId, (String)"tenantId");
            return "advertiser-" + action.getAction() + "-" + tenantId.getId();
        }

        @NotNull
        public final AdvertiserRole fromRoleAction(@NotNull RoleAction action, @NotNull TenantId tenantId) {
            Intrinsics.checkNotNullParameter((Object)((Object)action), (String)"action");
            Intrinsics.checkNotNullParameter((Object)tenantId, (String)"tenantId");
            String roleName = this.buildAdvertiserRoleName(action, tenantId);
            return new AdvertiserRole(roleName);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

