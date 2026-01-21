/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.databind.JsonDeserializer$None
 *  com.fasterxml.jackson.databind.annotation.JsonDeserialize
 *  io.fabric8.kubernetes.api.model.KubernetesResource
 *  io.vertx.core.json.JsonObject
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.infra.core.impl.k8s.dsl;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import io.fabric8.kubernetes.api.model.KubernetesResource;
import io.vertx.core.json.JsonObject;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonDeserialize(using=JsonDeserializer.None.class)
@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001aB\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0019\u001a\u00020\u0004H\u0016R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR \u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018\u00a8\u0006\u001b"}, d2={"Lcom/facebook/business/cloudbridge/infra/core/impl/k8s/dsl/ManagedCertificateStatus;", "Lio/fabric8/kubernetes/api/model/KubernetesResource;", "()V", "certificateName", "", "getCertificateName", "()Ljava/lang/String;", "setCertificateName", "(Ljava/lang/String;)V", "certificateStatus", "getCertificateStatus", "setCertificateStatus", "domainStatus", "", "Lcom/facebook/business/cloudbridge/infra/core/impl/k8s/dsl/ManagedCertificateStatus$DomainStatus;", "getDomainStatus", "()Ljava/util/List;", "setDomainStatus", "(Ljava/util/List;)V", "expireTime", "Ljava/util/Date;", "getExpireTime", "()Ljava/util/Date;", "setExpireTime", "(Ljava/util/Date;)V", "toString", "DomainStatus", "signals.cloudbridge.v2.libs.infra-core.jar-java17"})
public final class ManagedCertificateStatus
implements KubernetesResource {
    @Nullable
    private String certificateName;
    @Nullable
    private String certificateStatus;
    @Nullable
    private Date expireTime;
    @NotNull
    private List<DomainStatus> domainStatus = CollectionsKt.emptyList();

    @Nullable
    public final String getCertificateName() {
        return this.certificateName;
    }

    public final void setCertificateName(@Nullable String string) {
        this.certificateName = string;
    }

    @Nullable
    public final String getCertificateStatus() {
        return this.certificateStatus;
    }

    public final void setCertificateStatus(@Nullable String string) {
        this.certificateStatus = string;
    }

    @Nullable
    public final Date getExpireTime() {
        return this.expireTime;
    }

    public final void setExpireTime(@Nullable Date date) {
        this.expireTime = date;
    }

    @NotNull
    public final List<DomainStatus> getDomainStatus() {
        return this.domainStatus;
    }

    public final void setDomainStatus(@NotNull List<DomainStatus> list) {
        Intrinsics.checkNotNullParameter(list, (String)"<set-?>");
        this.domainStatus = list;
    }

    @NotNull
    public String toString() {
        String string = JsonObject.mapFrom((Object)this).encodePrettily();
        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"encodePrettily(...)");
        return string;
    }

    @JsonDeserialize(using=JsonDeserializer.None.class)
    @JsonIgnoreProperties(ignoreUnknown=true)
    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\b\u00a8\u0006\f"}, d2={"Lcom/facebook/business/cloudbridge/infra/core/impl/k8s/dsl/ManagedCertificateStatus$DomainStatus;", "", "()V", "domain", "", "getDomain", "()Ljava/lang/String;", "setDomain", "(Ljava/lang/String;)V", "status", "getStatus", "setStatus", "signals.cloudbridge.v2.libs.infra-core.jar-java17"})
    public static final class DomainStatus {
        @Nullable
        private String domain;
        @Nullable
        private String status;

        @Nullable
        public final String getDomain() {
            return this.domain;
        }

        public final void setDomain(@Nullable String string) {
            this.domain = string;
        }

        @Nullable
        public final String getStatus() {
            return this.status;
        }

        public final void setStatus(@Nullable String string) {
            this.status = string;
        }
    }
}

