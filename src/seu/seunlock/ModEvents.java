package seu.seunlock;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import mods.flammpfeil.slashblade.capability.slashblade.CapabilitySlashBlade;
import mods.flammpfeil.slashblade.capability.slashblade.ISlashBladeState;
import mods.flammpfeil.slashblade.registry.SpecialEffectsRegistry;
import mods.flammpfeil.slashblade.registry.specialeffects.SpecialEffect;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.IForgeRegistry;

public class ModEvents {
    @SubscribeEvent
    public static void onRegisterCommands(RegisterCommandsEvent event) {
        CommandDispatcher<CommandSourceStack> d = event.getDispatcher();
        d.register(Commands.m_82127_("secolor")
            .then(Commands.m_82129_("r", IntegerArgumentType.integer(0, 255))
                .then(Commands.m_82129_("g", IntegerArgumentType.integer(0, 255))
                    .then(Commands.m_82129_("b", IntegerArgumentType.integer(0, 255))
                        .executes(ctx -> {
                            ServerPlayer player = ctx.getSource().m_81375_();
                            int r = IntegerArgumentType.getInteger(ctx, "r");
                            int g = IntegerArgumentType.getInteger(ctx, "g");
                            int b = IntegerArgumentType.getInteger(ctx, "b");
                            ItemStack stack = player.m_21205_();
                            if (!(stack.m_41720_() instanceof PaletteItem)) {
                                ctx.getSource().m_243053_(Component.m_237115_("手里要拿着次元调色盘"));
                                return 0;
                            }
                            PaletteItem.setColor(stack, (r << 16) | (g << 8) | b);
                            ctx.getSource().m_288197_(() -> Component.m_237115_("调色盘颜色: " + r + ", " + g + ", " + b), true);
                            return 1;
                        })))));
        d.register(Commands.m_82127_("setse")
            .then(Commands.m_82129_("id", StringArgumentType.greedyString())
                .executes(ctx -> {
                    ServerPlayer player = ctx.getSource().m_81375_();
                    String raw = StringArgumentType.getString(ctx, "id").trim();
                    if (raw.length() >= 2 && raw.startsWith("\"") && raw.endsWith("\"")) {
                        raw = raw.substring(1, raw.length() - 1).trim();
                    }
                    IForgeRegistry<SpecialEffect> reg = SpecialEffectsRegistry.REGISTRY.get();
                    ResourceLocation id = null;
                    try {
                        ResourceLocation direct = new ResourceLocation(raw);
                        if (reg != null && reg.containsKey(direct)) id = direct;
                    } catch (Exception ignored) {
                    }
                    if (id == null && reg != null && raw.indexOf(':') < 0) {
                        try {
                            ResourceLocation alt = new ResourceLocation(SeUnlock.MODID, raw);
                            if (reg.containsKey(alt)) id = alt;
                        } catch (Exception ignored) {
                        }
                    }
                    if (id == null) {
                        ctx.getSource().m_243053_(Component.m_237115_("没有这个 SE：" + raw + "（例：/setse se_unlock:rainbow_sword）"));
                        return 0;
                    }
                    ItemStack stack = player.m_21205_();
                    ISlashBladeState state = stack.getCapability(CapabilitySlashBlade.BLADESTATE).orElse(null);
                    if (state == null) {
                        ctx.getSource().m_243053_(Component.m_237115_("手里要拿着拔刀剑"));
                        return 0;
                    }
                    final ResourceLocation seId = id;
                    state.addSpecialEffect(seId);
                    ctx.getSource().m_288197_(() -> Component.m_237115_("已给刀加上 SE：" + seId), true);
                    return 1;
                })));
        d.register(Commands.m_82127_("love")
            .then(Commands.m_82129_("name", StringArgumentType.word())
                .executes(ctx -> {
                    String name = StringArgumentType.getString(ctx, "name");
                    if (!name.equalsIgnoreCase("sleep")) return 0;
                    ServerPlayer player = ctx.getSource().m_81375_();
                    ItemStack crystal = new ItemStack(ForgeRegistries.ITEMS.getValue(RainbowCrystalRecipe.CRYSTAL_ID));
                    CompoundTag tag = new CompoundTag();
                    tag.m_128359_(RainbowCrystalRecipe.TAG_SE, DeepSleepEffect.ID.toString());
                    crystal.m_41751_(tag);
                    if (!player.m_36356_(crystal)) {
                        ItemEntity drop = new ItemEntity(player.m_9236_(), player.m_20185_(), player.m_20186_(), player.m_20189_(), crystal);
                        player.m_9236_().m_7967_(drop);
                    }
                    ctx.getSource().m_288197_(() -> Component.m_237113_("眠翻了个身，把一颗耀魂结晶推到你手里。"), false);
                    return 1;
                })));
    }
}
