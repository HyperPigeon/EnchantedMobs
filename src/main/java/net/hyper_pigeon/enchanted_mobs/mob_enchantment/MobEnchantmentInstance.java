package net.hyper_pigeon.enchanted_mobs.mob_enchantment;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import net.minecraft.core.Holder;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.util.StringRepresentable;
import org.jspecify.annotations.NonNull;

public record MobEnchantmentInstance(Holder<MobEnchantment> enchantment, Source source, CompoundTag data) {
    public enum Source implements StringRepresentable {
        SPAWN("spawn"),
        KILL("kill"),
        TOME("tome");

        public static final Codec<Source> CODEC = StringRepresentable.fromEnum(Source::values);
        public static final StreamCodec<ByteBuf, Source> STREAM_CODEC =
                ByteBufCodecs.VAR_INT.map(id -> values()[id], Source::ordinal);

        private final String name;

        Source(String name) {
            this.name = name;
        }


        @Override
        public @NonNull String getSerializedName() {
            return this.name;
        }
    }

    public static final Codec<MobEnchantmentInstance> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            MobEnchantment.CODEC.fieldOf("enchantment").forGetter(MobEnchantmentInstance::enchantment),
            Source.CODEC.fieldOf("source").forGetter(MobEnchantmentInstance::source),
            CompoundTag.CODEC.optionalFieldOf("data", new CompoundTag()).forGetter(MobEnchantmentInstance::data)
    ).apply(instance, MobEnchantmentInstance::new));

    public static final StreamCodec<RegistryFriendlyByteBuf, MobEnchantmentInstance> STREAM_CODEC = StreamCodec.composite(
            MobEnchantment.STREAM_CODEC, MobEnchantmentInstance::enchantment,
            Source.STREAM_CODEC, MobEnchantmentInstance::source,
            ByteBufCodecs.COMPOUND_TAG, MobEnchantmentInstance::data,
            MobEnchantmentInstance::new);

    public MobEnchantmentInstance(Holder<MobEnchantment> enchantment,  Source source) {
        this(enchantment, source, new CompoundTag());
    }

}
