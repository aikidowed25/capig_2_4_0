/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.datamodels.tenant.Tenant
 *  com.facebook.business.cloudbridge.diagnostic.DiagnosticEventData
 *  com.facebook.business.cloudbridge.diagnostic.DiagnosticResult
 *  com.facebook.business.cloudbridge.diagnostic.DiagnosticResultStatus
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationSeverity
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationSubjectType
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics;

import com.facebook.business.cloudbridge.datamodels.tenant.Tenant;
import com.facebook.business.cloudbridge.diagnostic.DiagnosticEventData;
import com.facebook.business.cloudbridge.diagnostic.DiagnosticResult;
import com.facebook.business.cloudbridge.diagnostic.DiagnosticResultStatus;
import com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationSeverity;
import com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationSubjectType;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010\u00a2\u0006\u0002\u0010\u0011J\t\u0010 \u001a\u00020\u0003H\u00c6\u0003J\t\u0010!\u001a\u00020\u0005H\u00c6\u0003J\u000f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u00c6\u0003J\t\u0010#\u001a\u00020\u0005H\u00c6\u0003J\t\u0010$\u001a\u00020\u0005H\u00c6\u0003J\t\u0010%\u001a\u00020\fH\u00c6\u0003J\t\u0010&\u001a\u00020\u000eH\u00c6\u0003J\t\u0010'\u001a\u00020\u0010H\u00c6\u0003J_\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u00c6\u0001J\u0013\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010,H\u00d6\u0003J\t\u0010-\u001a\u00020.H\u00d6\u0001J\t\u0010/\u001a\u00020\u0005H\u00d6\u0001R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\t\u001a\u00020\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\r\u001a\u00020\u000eX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u000f\u001a\u00020\u0010X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\n\u001a\u00020\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015R\u0014\u0010\u000b\u001a\u00020\fX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f\u00a8\u00060"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/CapigDiagnosticResult;", "Lcom/facebook/business/cloudbridge/diagnostic/DiagnosticResult;", "tenant", "Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;", "subjectName", "", "eventData", "", "Lcom/facebook/business/cloudbridge/diagnostic/DiagnosticEventData;", "name", "subjectId", "subjectType", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSubjectType;", "severity", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSeverity;", "status", "Lcom/facebook/business/cloudbridge/diagnostic/DiagnosticResultStatus;", "(Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSubjectType;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSeverity;Lcom/facebook/business/cloudbridge/diagnostic/DiagnosticResultStatus;)V", "getEventData", "()Ljava/util/List;", "getName", "()Ljava/lang/String;", "getSeverity", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSeverity;", "getStatus", "()Lcom/facebook/business/cloudbridge/diagnostic/DiagnosticResultStatus;", "getSubjectId", "getSubjectName", "getSubjectType", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSubjectType;", "getTenant", "()Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class CapigDiagnosticResult
extends DiagnosticResult {
    @NotNull
    private final Tenant tenant;
    @NotNull
    private final String subjectName;
    @NotNull
    private final List<DiagnosticEventData> eventData;
    @NotNull
    private final String name;
    @NotNull
    private final String subjectId;
    @NotNull
    private final NotificationSubjectType subjectType;
    @NotNull
    private final NotificationSeverity severity;
    @NotNull
    private final DiagnosticResultStatus status;

    public CapigDiagnosticResult(@NotNull Tenant tenant, @NotNull String subjectName, @NotNull List<DiagnosticEventData> eventData, @NotNull String name, @NotNull String subjectId, @NotNull NotificationSubjectType subjectType, @NotNull NotificationSeverity severity, @NotNull DiagnosticResultStatus status) {
        Intrinsics.checkNotNullParameter((Object)tenant, (String)"tenant");
        Intrinsics.checkNotNullParameter((Object)subjectName, (String)"subjectName");
        Intrinsics.checkNotNullParameter(eventData, (String)"eventData");
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)subjectId, (String)"subjectId");
        Intrinsics.checkNotNullParameter((Object)subjectType, (String)"subjectType");
        Intrinsics.checkNotNullParameter((Object)severity, (String)"severity");
        Intrinsics.checkNotNullParameter((Object)status, (String)"status");
        super(name, subjectId, subjectType, severity, status);
        this.tenant = tenant;
        this.subjectName = subjectName;
        this.eventData = eventData;
        this.name = name;
        this.subjectId = subjectId;
        this.subjectType = subjectType;
        this.severity = severity;
        this.status = status;
    }

    public /* synthetic */ CapigDiagnosticResult(Tenant tenant, String string, List list, String string2, String string3, NotificationSubjectType notificationSubjectType, NotificationSeverity notificationSeverity, DiagnosticResultStatus diagnosticResultStatus, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 4) != 0) {
            list = CollectionsKt.emptyList();
        }
        if ((n & 0x80) != 0) {
            diagnosticResultStatus = DiagnosticResultStatus.UNKNOWN;
        }
        this(tenant, string, list, string2, string3, notificationSubjectType, notificationSeverity, diagnosticResultStatus);
    }

    @NotNull
    public final Tenant getTenant() {
        return this.tenant;
    }

    @NotNull
    public final String getSubjectName() {
        return this.subjectName;
    }

    @NotNull
    public final List<DiagnosticEventData> getEventData() {
        return this.eventData;
    }

    @NotNull
    public String getName() {
        return this.name;
    }

    @NotNull
    public String getSubjectId() {
        return this.subjectId;
    }

    @NotNull
    public NotificationSubjectType getSubjectType() {
        return this.subjectType;
    }

    @NotNull
    public NotificationSeverity getSeverity() {
        return this.severity;
    }

    @NotNull
    public DiagnosticResultStatus getStatus() {
        return this.status;
    }

    @NotNull
    public final Tenant component1() {
        return this.tenant;
    }

    @NotNull
    public final String component2() {
        return this.subjectName;
    }

    @NotNull
    public final List<DiagnosticEventData> component3() {
        return this.eventData;
    }

    @NotNull
    public final String component4() {
        return this.name;
    }

    @NotNull
    public final String component5() {
        return this.subjectId;
    }

    @NotNull
    public final NotificationSubjectType component6() {
        return this.subjectType;
    }

    @NotNull
    public final NotificationSeverity component7() {
        return this.severity;
    }

    @NotNull
    public final DiagnosticResultStatus component8() {
        return this.status;
    }

    @NotNull
    public final CapigDiagnosticResult copy(@NotNull Tenant tenant, @NotNull String subjectName, @NotNull List<DiagnosticEventData> eventData, @NotNull String name, @NotNull String subjectId, @NotNull NotificationSubjectType subjectType, @NotNull NotificationSeverity severity, @NotNull DiagnosticResultStatus status) {
        Intrinsics.checkNotNullParameter((Object)tenant, (String)"tenant");
        Intrinsics.checkNotNullParameter((Object)subjectName, (String)"subjectName");
        Intrinsics.checkNotNullParameter(eventData, (String)"eventData");
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)subjectId, (String)"subjectId");
        Intrinsics.checkNotNullParameter((Object)subjectType, (String)"subjectType");
        Intrinsics.checkNotNullParameter((Object)severity, (String)"severity");
        Intrinsics.checkNotNullParameter((Object)status, (String)"status");
        return new CapigDiagnosticResult(tenant, subjectName, eventData, name, subjectId, subjectType, severity, status);
    }

    public static /* synthetic */ CapigDiagnosticResult copy$default(CapigDiagnosticResult capigDiagnosticResult, Tenant tenant, String string, List list, String string2, String string3, NotificationSubjectType notificationSubjectType, NotificationSeverity notificationSeverity, DiagnosticResultStatus diagnosticResultStatus, int n, Object object) {
        if ((n & 1) != 0) {
            tenant = capigDiagnosticResult.tenant;
        }
        if ((n & 2) != 0) {
            string = capigDiagnosticResult.subjectName;
        }
        if ((n & 4) != 0) {
            list = capigDiagnosticResult.eventData;
        }
        if ((n & 8) != 0) {
            string2 = capigDiagnosticResult.name;
        }
        if ((n & 0x10) != 0) {
            string3 = capigDiagnosticResult.subjectId;
        }
        if ((n & 0x20) != 0) {
            notificationSubjectType = capigDiagnosticResult.subjectType;
        }
        if ((n & 0x40) != 0) {
            notificationSeverity = capigDiagnosticResult.severity;
        }
        if ((n & 0x80) != 0) {
            diagnosticResultStatus = capigDiagnosticResult.status;
        }
        return capigDiagnosticResult.copy(tenant, string, list, string2, string3, notificationSubjectType, notificationSeverity, diagnosticResultStatus);
    }

    @NotNull
    public String toString() {
        return "CapigDiagnosticResult(tenant=" + this.tenant + ", subjectName=" + this.subjectName + ", eventData=" + this.eventData + ", name=" + this.name + ", subjectId=" + this.subjectId + ", subjectType=" + this.subjectType + ", severity=" + this.severity + ", status=" + this.status + ")";
    }

    public int hashCode() {
        int result = this.tenant.hashCode();
        result = result * 31 + this.subjectName.hashCode();
        result = result * 31 + ((Object)this.eventData).hashCode();
        result = result * 31 + this.name.hashCode();
        result = result * 31 + this.subjectId.hashCode();
        result = result * 31 + this.subjectType.hashCode();
        result = result * 31 + this.severity.hashCode();
        result = result * 31 + this.status.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CapigDiagnosticResult)) {
            return false;
        }
        CapigDiagnosticResult capigDiagnosticResult = (CapigDiagnosticResult)((Object)other);
        if (!Intrinsics.areEqual((Object)this.tenant, (Object)capigDiagnosticResult.tenant)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.subjectName, (Object)capigDiagnosticResult.subjectName)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.eventData, capigDiagnosticResult.eventData)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.name, (Object)capigDiagnosticResult.name)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.subjectId, (Object)capigDiagnosticResult.subjectId)) {
            return false;
        }
        if (this.subjectType != capigDiagnosticResult.subjectType) {
            return false;
        }
        if (this.severity != capigDiagnosticResult.severity) {
            return false;
        }
        return this.status == capigDiagnosticResult.status;
    }
}

