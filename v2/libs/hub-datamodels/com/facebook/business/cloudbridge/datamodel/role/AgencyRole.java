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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004B\u000f\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0001\u00a2\u0006\u0002\u0010\u0006J\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00000\fJ\b\u0010\r\u001a\u00020\u0003H\u0016R\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u000f"}, d2={"Lcom/facebook/business/cloudbridge/datamodel/role/AgencyRole;", "Lcom/facebook/business/cloudbridge/datamodel/role/Role;", "roleName", "", "(Ljava/lang/String;)V", "role", "(Lcom/facebook/business/cloudbridge/datamodel/role/Role;)V", "action", "Lcom/facebook/business/cloudbridge/datamodel/role/RoleAction;", "getAction", "()Lcom/facebook/business/cloudbridge/datamodel/role/RoleAction;", "getChildRoles", "", "getDisplayName", "Companion", "signals.cloudbridge.v2.libs.hub-datamodels.jar-java17"})
@SourceDebugExtension(value={"SMAP\nAgencyRole.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AgencyRole.kt\ncom/facebook/business/cloudbridge/datamodel/role/AgencyRole\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,38:1\n1557#2:39\n1628#2,3:40\n*S KotlinDebug\n*F\n+ 1 AgencyRole.kt\ncom/facebook/business/cloudbridge/datamodel/role/AgencyRole\n*L\n35#1:39\n35#1:40,3\n*E\n"})
public final class AgencyRole
extends Role {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final RoleAction action;

    @NotNull
    public final RoleAction getAction() {
        return this.action;
    }

    public AgencyRole(@NotNull String roleName) {
        Intrinsics.checkNotNullParameter((Object)roleName, (String)"roleName");
        super(roleName);
        String[] stringArray = new String[]{"-"};
        List items = StringsKt.split$default((CharSequence)roleName, (String[])stringArray, (boolean)false, (int)0, (int)6, null);
        if (items.size() != 2) {
            throw new IllegalArgumentException("Malformed agency role name: " + roleName);
        }
        String string = ((String)items.get(1)).toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"toUpperCase(...)");
        this.action = RoleAction.valueOf(string);
    }

    public AgencyRole(@NotNull Role role) {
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
    public final List<AgencyRole> getChildRoles() {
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
            collection.add(Companion.fromRoleAction((RoleAction)it));
        }
        return (List)destination$iv$iv;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0006\u00a8\u0006\t"}, d2={"Lcom/facebook/business/cloudbridge/datamodel/role/AgencyRole$Companion;", "", "()V", "buildAgencyRoleName", "", "action", "Lcom/facebook/business/cloudbridge/datamodel/role/RoleAction;", "fromRoleAction", "Lcom/facebook/business/cloudbridge/datamodel/role/AgencyRole;", "signals.cloudbridge.v2.libs.hub-datamodels.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final String buildAgencyRoleName(@NotNull RoleAction action) {
            Intrinsics.checkNotNullParameter((Object)((Object)action), (String)"action");
            return "agency-" + action.getAction();
        }

        @NotNull
        public final AgencyRole fromRoleAction(@NotNull RoleAction action) {
            Intrinsics.checkNotNullParameter((Object)((Object)action), (String)"action");
            String roleName = this.buildAgencyRoleName(action);
            return new AgencyRole(roleName);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

