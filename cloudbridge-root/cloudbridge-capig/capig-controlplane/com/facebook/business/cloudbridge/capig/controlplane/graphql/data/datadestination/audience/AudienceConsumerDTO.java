/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.audience.consumer.vos.AudienceConsumerTypeVO
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datadestination.audience;

import com.facebook.business.audience.consumer.vos.AudienceConsumerTypeVO;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000f\u001a\u00020\u0006H\u00c6\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006H\u00c6\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001J\t\u0010\u0016\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0017"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/audience/AudienceConsumerDTO;", "", "id", "", "name", "type", "Lcom/facebook/business/audience/consumer/vos/AudienceConsumerTypeVO;", "(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/audience/consumer/vos/AudienceConsumerTypeVO;)V", "getId", "()Ljava/lang/String;", "getName", "getType", "()Lcom/facebook/business/audience/consumer/vos/AudienceConsumerTypeVO;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class AudienceConsumerDTO {
    @NotNull
    private final String id;
    @NotNull
    private final String name;
    @NotNull
    private final AudienceConsumerTypeVO type;

    public AudienceConsumerDTO(@NotNull String id, @NotNull String name, @NotNull AudienceConsumerTypeVO type) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)type, (String)"type");
        this.id = id;
        this.name = name;
        this.type = type;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final AudienceConsumerTypeVO getType() {
        return this.type;
    }

    @NotNull
    public final String component1() {
        return this.id;
    }

    @NotNull
    public final String component2() {
        return this.name;
    }

    @NotNull
    public final AudienceConsumerTypeVO component3() {
        return this.type;
    }

    @NotNull
    public final AudienceConsumerDTO copy(@NotNull String id, @NotNull String name, @NotNull AudienceConsumerTypeVO type) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)type, (String)"type");
        return new AudienceConsumerDTO(id, name, type);
    }

    public static /* synthetic */ AudienceConsumerDTO copy$default(AudienceConsumerDTO audienceConsumerDTO, String string, String string2, AudienceConsumerTypeVO audienceConsumerTypeVO, int n, Object object) {
        if ((n & 1) != 0) {
            string = audienceConsumerDTO.id;
        }
        if ((n & 2) != 0) {
            string2 = audienceConsumerDTO.name;
        }
        if ((n & 4) != 0) {
            audienceConsumerTypeVO = audienceConsumerDTO.type;
        }
        return audienceConsumerDTO.copy(string, string2, audienceConsumerTypeVO);
    }

    @NotNull
    public String toString() {
        return "AudienceConsumerDTO(id=" + this.id + ", name=" + this.name + ", type=" + this.type + ")";
    }

    public int hashCode() {
        int result = this.id.hashCode();
        result = result * 31 + this.name.hashCode();
        result = result * 31 + this.type.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AudienceConsumerDTO)) {
            return false;
        }
        AudienceConsumerDTO audienceConsumerDTO = (AudienceConsumerDTO)other;
        if (!Intrinsics.areEqual((Object)this.id, (Object)audienceConsumerDTO.id)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.name, (Object)audienceConsumerDTO.name)) {
            return false;
        }
        return this.type == audienceConsumerDTO.type;
    }
}

