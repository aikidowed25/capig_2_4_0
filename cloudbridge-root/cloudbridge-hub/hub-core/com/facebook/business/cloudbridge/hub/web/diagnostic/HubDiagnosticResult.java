/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.diagnostic.DiagnosticResult
 *  com.facebook.business.cloudbridge.diagnostic.DiagnosticResultStatus
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationSeverity
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationSubjectType
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.web.diagnostic;

import com.facebook.business.cloudbridge.diagnostic.DiagnosticResult;
import com.facebook.business.cloudbridge.diagnostic.DiagnosticResultStatus;
import com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationSeverity;
import com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationSubjectType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\fJ\t\u0010\u0017\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0019\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001a\u001a\u00020\u0007H\u00c6\u0003J\t\u0010\u001b\u001a\u00020\tH\u00c6\u0003J\t\u0010\u001c\u001a\u00020\u000bH\u00c6\u0003JE\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bH\u00c6\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!H\u00d6\u0003J\t\u0010\"\u001a\u00020#H\u00d6\u0001J\t\u0010$\u001a\u00020\u0003H\u00d6\u0001R\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\b\u001a\u00020\tX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u0003X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000e\u00a8\u0006%"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/diagnostic/HubDiagnosticResult;", "Lcom/facebook/business/cloudbridge/diagnostic/DiagnosticResult;", "tenantId", "", "name", "subjectId", "subjectType", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSubjectType;", "severity", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSeverity;", "status", "Lcom/facebook/business/cloudbridge/diagnostic/DiagnosticResultStatus;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSubjectType;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSeverity;Lcom/facebook/business/cloudbridge/diagnostic/DiagnosticResultStatus;)V", "getName", "()Ljava/lang/String;", "getSeverity", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSeverity;", "getStatus", "()Lcom/facebook/business/cloudbridge/diagnostic/DiagnosticResultStatus;", "getSubjectId", "getSubjectType", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSubjectType;", "getTenantId", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class HubDiagnosticResult
extends DiagnosticResult {
    @NotNull
    private final String tenantId;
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

    public HubDiagnosticResult(@NotNull String tenantId, @NotNull String name, @NotNull String subjectId, @NotNull NotificationSubjectType subjectType, @NotNull NotificationSeverity severity, @NotNull DiagnosticResultStatus status2) {
        Intrinsics.checkNotNullParameter((Object)tenantId, (String)"tenantId");
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)subjectId, (String)"subjectId");
        Intrinsics.checkNotNullParameter((Object)subjectType, (String)"subjectType");
        Intrinsics.checkNotNullParameter((Object)severity, (String)"severity");
        Intrinsics.checkNotNullParameter((Object)status2, (String)"status");
        super(name, subjectId, subjectType, severity, status2);
        this.tenantId = tenantId;
        this.name = name;
        this.subjectId = subjectId;
        this.subjectType = subjectType;
        this.severity = severity;
        this.status = status2;
    }

    public /* synthetic */ HubDiagnosticResult(String string, String string2, String string3, NotificationSubjectType notificationSubjectType, NotificationSeverity notificationSeverity, DiagnosticResultStatus diagnosticResultStatus, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 0x20) != 0) {
            diagnosticResultStatus = DiagnosticResultStatus.UNKNOWN;
        }
        this(string, string2, string3, notificationSubjectType, notificationSeverity, diagnosticResultStatus);
    }

    @NotNull
    public final String getTenantId() {
        return this.tenantId;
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
    public final String component1() {
        return this.tenantId;
    }

    @NotNull
    public final String component2() {
        return this.name;
    }

    @NotNull
    public final String component3() {
        return this.subjectId;
    }

    @NotNull
    public final NotificationSubjectType component4() {
        return this.subjectType;
    }

    @NotNull
    public final NotificationSeverity component5() {
        return this.severity;
    }

    @NotNull
    public final DiagnosticResultStatus component6() {
        return this.status;
    }

    @NotNull
    public final HubDiagnosticResult copy(@NotNull String tenantId, @NotNull String name, @NotNull String subjectId, @NotNull NotificationSubjectType subjectType, @NotNull NotificationSeverity severity, @NotNull DiagnosticResultStatus status2) {
        Intrinsics.checkNotNullParameter((Object)tenantId, (String)"tenantId");
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)subjectId, (String)"subjectId");
        Intrinsics.checkNotNullParameter((Object)subjectType, (String)"subjectType");
        Intrinsics.checkNotNullParameter((Object)severity, (String)"severity");
        Intrinsics.checkNotNullParameter((Object)status2, (String)"status");
        return new HubDiagnosticResult(tenantId, name, subjectId, subjectType, severity, status2);
    }

    public static /* synthetic */ HubDiagnosticResult copy$default(HubDiagnosticResult hubDiagnosticResult, String string, String string2, String string3, NotificationSubjectType notificationSubjectType, NotificationSeverity notificationSeverity, DiagnosticResultStatus diagnosticResultStatus, int n, Object object) {
        if ((n & 1) != 0) {
            string = hubDiagnosticResult.tenantId;
        }
        if ((n & 2) != 0) {
            string2 = hubDiagnosticResult.name;
        }
        if ((n & 4) != 0) {
            string3 = hubDiagnosticResult.subjectId;
        }
        if ((n & 8) != 0) {
            notificationSubjectType = hubDiagnosticResult.subjectType;
        }
        if ((n & 0x10) != 0) {
            notificationSeverity = hubDiagnosticResult.severity;
        }
        if ((n & 0x20) != 0) {
            diagnosticResultStatus = hubDiagnosticResult.status;
        }
        return hubDiagnosticResult.copy(string, string2, string3, notificationSubjectType, notificationSeverity, diagnosticResultStatus);
    }

    @NotNull
    public String toString() {
        return "HubDiagnosticResult(tenantId=" + this.tenantId + ", name=" + this.name + ", subjectId=" + this.subjectId + ", subjectType=" + this.subjectType + ", severity=" + this.severity + ", status=" + this.status + ")";
    }

    public int hashCode() {
        int result2 = this.tenantId.hashCode();
        result2 = result2 * 31 + this.name.hashCode();
        result2 = result2 * 31 + this.subjectId.hashCode();
        result2 = result2 * 31 + this.subjectType.hashCode();
        result2 = result2 * 31 + this.severity.hashCode();
        result2 = result2 * 31 + this.status.hashCode();
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HubDiagnosticResult)) {
            return false;
        }
        HubDiagnosticResult hubDiagnosticResult = (HubDiagnosticResult)((Object)other);
        if (!Intrinsics.areEqual((Object)this.tenantId, (Object)hubDiagnosticResult.tenantId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.name, (Object)hubDiagnosticResult.name)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.subjectId, (Object)hubDiagnosticResult.subjectId)) {
            return false;
        }
        if (this.subjectType != hubDiagnosticResult.subjectType) {
            return false;
        }
        if (this.severity != hubDiagnosticResult.severity) {
            return false;
        }
        return this.status == hubDiagnosticResult.status;
    }
}

