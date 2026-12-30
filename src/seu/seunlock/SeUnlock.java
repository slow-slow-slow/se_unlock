package seu.seunlock;

import mods.flammpfeil.slashblade.capability.slashblade.CapabilitySlashBlade;
import mods.flammpfeil.slashblade.capability.slashblade.ISlashBladeState;
import mods.flammpfeil.slashblade.registry.specialeffects.SpecialEffect;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

@Mod("se_unlock")
public class SeUnlock {
    public static final String MODID = "se_unlock";
    public static final String KNIFE_MODEL = MODID + ":model/phantom_knife";
    public static final String TAG_BONUS_DMG = "se_unlock_bonus_dmg";
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, MODID);
    public static final DeferredRegister<RecipeSerializer<?>> RECIPE_SERIALIZERS = DeferredRegister.create(ForgeRegistries.RECIPE_SERIALIZERS, MODID);

    public static final DeferredRegister<CreativeModeTab> TABS = DeferredRegister.create(Registries.f_279569_, MODID);

    public static final RegistryObject<Item> SE_MANUAL = ITEMS.register("se_manual", SeManualItem::new);
    public static final RegistryObject<Item> DIM_PALETTE = ITEMS.register("dim_palette", PaletteItem::new);
    public static final RegistryObject<Item> RAINBOW = ITEMS.register("rainbow", () -> new RainbowItem(new Item.Properties().m_41487_(1)));
    public static final RegistryObject<Item> ALLOY_RAINBOW = ITEMS.register("alloy_rainbow", () -> new Item(new Item.Properties().m_41487_(16)));
    public static final RegistryObject<Item> SLEEP_CORE = ITEMS.register("sleep_core", () -> new Item(new Item.Properties().m_41487_(1)));
    public static final DeferredRegister<SpecialEffect> SPECIAL_EFFECTS = DeferredRegister.create(SpecialEffect.REGISTRY_KEY, MODID);
    public static final DeferredRegister<MobEffect> MOB_EFFECTS = DeferredRegister.create(ForgeRegistries.MOB_EFFECTS, MODID);
    public static final RegistryObject<MobEffect> SPECTRAL_VISION = MOB_EFFECTS.register("spectral_vision", SpectralVisionEffect::new);
    public static final RegistryObject<SpecialEffect> RAINBOW_SWORD = SPECIAL_EFFECTS.register("rainbow_sword", RainbowSwordEffect::new);
    public static final RegistryObject<SpecialEffect> RAINBOW_KNIFE = SPECIAL_EFFECTS.register("rainbow_knife", RainbowKnifeEffect::new);
    public static final RegistryObject<SpecialEffect> RAINBOW_KNIFE_RAIN = SPECIAL_EFFECTS.register("rainbow_knife_rain", RainbowKnifeRainEffect::new);
    public static final RegistryObject<SpecialEffect> YELLOW_SHIELD = SPECIAL_EFFECTS.register("yellow_shield", YellowShieldEffect::new);
    public static final RegistryObject<SpecialEffect> FADING_CANDLE = SPECIAL_EFFECTS.register("fading_candle", FadingCandleEffect::new);
    public static final RegistryObject<SpecialEffect> DEEPSLEEP = SPECIAL_EFFECTS.register("deepsleep", DeepSleepEffect::new);
    public static final RegistryObject<SpecialEffect> LOOT_RECYCLE = SPECIAL_EFFECTS.register("loot_recycle", LootRecycleEffect::new);
    public static final RegistryObject<SpecialEffect> XP_ABSORB = SPECIAL_EFFECTS.register("xp_absorb", XpAbsorbEffect::new);
    public static final RegistryObject<SpecialEffect> YUTORI_NATSU = SPECIAL_EFFECTS.register("yutori_natsu", YutoriNatsuEffect::new);
    public static final RegistryObject<SpecialEffect> LUCKY_SHOT = SPECIAL_EFFECTS.register("lucky_shot", LuckyShotEffect::new);
    public static final RegistryObject<SpecialEffect> FLIGHT = SPECIAL_EFFECTS.register("flight", FlightEffect::new);
    public static final RegistryObject<SpecialEffect> HOLY_DAMAGE = SPECIAL_EFFECTS.register("holy_damage", HolyDamageEffect::new);
    public static final RegistryObject<SpecialEffect> ARTHROPOD_DAMAGE = SPECIAL_EFFECTS.register("arthropod_damage", ArthropodDamageEffect::new);
    public static final RegistryObject<SpecialEffect> UNIVERSAL_DAMAGE = SPECIAL_EFFECTS.register("universal_damage", UniversalDamageEffect::new);
    public static final RegistryObject<SpecialEffect> DEATH_WARD = SPECIAL_EFFECTS.register("death_ward", DeathWardEffect::new);
    public static final RegistryObject<SpecialEffect> SATURATION = SPECIAL_EFFECTS.register("saturation", SaturationEffect::new);
    public static final RegistryObject<SpecialEffect> SPECTRAL_EYE = SPECIAL_EFFECTS.register("spectral_eye", SpectralEyeEffect::new);
    public static final RegistryObject<SpecialEffect> STRONG_TRACKING = SPECIAL_EFFECTS.register("strong_tracking", StrongTrackingEffect::new);
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES = DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, MODID);
    public static final RegistryObject<EntityType<RainbowKnifeEntity>> RAINBOW_KNIFE_ENTITY = ENTITY_TYPES.register("rainbow_knife",
        () -> EntityType.Builder.<RainbowKnifeEntity>m_20704_(RainbowKnifeEntity::new, MobCategory.MISC)
            .m_20699_(0.5F, 0.5F)
            .m_20702_(8)
            .m_20717_(1)
            .m_20712_(new ResourceLocation(MODID, "rainbow_knife").toString()));
    public static final RegistryObject<EntityType<RainbowHomingKnifeEntity>> RAINBOW_HOMING_KNIFE_ENTITY = ENTITY_TYPES.register("rainbow_homing_knife",
        () -> EntityType.Builder.<RainbowHomingKnifeEntity>m_20704_(RainbowHomingKnifeEntity::new, MobCategory.MISC)
            .m_20699_(0.5F, 0.5F)
            .m_20702_(8)
            .m_20717_(1)
            .m_20712_(new ResourceLocation(MODID, "rainbow_homing_knife").toString()));
    public static final RegistryObject<RecipeSerializer<?>> PALETTE_COLOR = RECIPE_SERIALIZERS.register("palette_color", PaletteColorRecipeSerializer::new);
    public static final RegistryObject<RecipeSerializer<?>> CRYSTAL_COPY = RECIPE_SERIALIZERS.register("crystal_copy", CrystalCopyRecipeSerializer::new);
    public static final RegistryObject<RecipeSerializer<?>> RAINBOW_CRYSTAL = RECIPE_SERIALIZERS.register("rainbow_crystal", RainbowCrystalRecipeSerializer::new);
    public static final RegistryObject<CreativeModeTab> TAB = TABS.register("se_unlock", () -> CreativeModeTab.builder()
        .m_257941_(Component.m_237115_("SE Unlock"))
        .m_257737_(() -> new ItemStack(RAINBOW.get()))
        .m_257501_((params, out) -> {
            out.m_246326_(SE_MANUAL.get());
            out.m_246326_(DIM_PALETTE.get());
            out.m_246326_(RAINBOW.get());
            out.m_246326_(ALLOY_RAINBOW.get());
            out.m_246326_(SLEEP_CORE.get());
            ItemStack crystal = new ItemStack(ForgeRegistries.ITEMS.getValue(RainbowCrystalRecipe.CRYSTAL_ID));
            crystal.m_41784_().m_128359_(RainbowCrystalRecipe.TAG_SE, RainbowSwordEffect.ID.toString());
            out.m_246342_(crystal);
            ItemStack knifeCrystal = new ItemStack(ForgeRegistries.ITEMS.getValue(RainbowCrystalRecipe.CRYSTAL_ID));
            knifeCrystal.m_41784_().m_128359_(RainbowCrystalRecipe.TAG_SE, RainbowKnifeEffect.ID.toString());
            out.m_246342_(knifeCrystal);
            ItemStack knifeRainCrystal = new ItemStack(ForgeRegistries.ITEMS.getValue(RainbowCrystalRecipe.CRYSTAL_ID));
            knifeRainCrystal.m_41784_().m_128359_(RainbowCrystalRecipe.TAG_SE, RainbowKnifeRainEffect.ID.toString());
            out.m_246342_(knifeRainCrystal);
            ItemStack yellowShieldCrystal = new ItemStack(ForgeRegistries.ITEMS.getValue(RainbowCrystalRecipe.CRYSTAL_ID));
            yellowShieldCrystal.m_41784_().m_128359_(RainbowCrystalRecipe.TAG_SE, YellowShieldEffect.ID.toString());
            out.m_246342_(yellowShieldCrystal);
            ItemStack fadingCandleCrystal = new ItemStack(ForgeRegistries.ITEMS.getValue(RainbowCrystalRecipe.CRYSTAL_ID));
            fadingCandleCrystal.m_41784_().m_128359_(RainbowCrystalRecipe.TAG_SE, FadingCandleEffect.ID.toString());
            out.m_246342_(fadingCandleCrystal);
            ItemStack lootRecycleCrystal = new ItemStack(ForgeRegistries.ITEMS.getValue(RainbowCrystalRecipe.CRYSTAL_ID));
            lootRecycleCrystal.m_41784_().m_128359_(RainbowCrystalRecipe.TAG_SE, LootRecycleEffect.ID.toString());
            out.m_246342_(lootRecycleCrystal);
            ItemStack xpAbsorbCrystal = new ItemStack(ForgeRegistries.ITEMS.getValue(RainbowCrystalRecipe.CRYSTAL_ID));
            xpAbsorbCrystal.m_41784_().m_128359_(RainbowCrystalRecipe.TAG_SE, XpAbsorbEffect.ID.toString());
            out.m_246342_(xpAbsorbCrystal);
            ItemStack luckyShotCrystal = new ItemStack(ForgeRegistries.ITEMS.getValue(RainbowCrystalRecipe.CRYSTAL_ID));
            luckyShotCrystal.m_41784_().m_128359_(RainbowCrystalRecipe.TAG_SE, LuckyShotEffect.ID.toString());
            out.m_246342_(luckyShotCrystal);
            ItemStack flightCrystal = new ItemStack(ForgeRegistries.ITEMS.getValue(RainbowCrystalRecipe.CRYSTAL_ID));
            flightCrystal.m_41784_().m_128359_(RainbowCrystalRecipe.TAG_SE, FlightEffect.ID.toString());
            out.m_246342_(flightCrystal);
            ItemStack holyDamageCrystal = new ItemStack(ForgeRegistries.ITEMS.getValue(RainbowCrystalRecipe.CRYSTAL_ID));
            holyDamageCrystal.m_41784_().m_128359_(RainbowCrystalRecipe.TAG_SE, HolyDamageEffect.ID.toString());
            out.m_246342_(holyDamageCrystal);
            ItemStack arthropodDamageCrystal = new ItemStack(ForgeRegistries.ITEMS.getValue(RainbowCrystalRecipe.CRYSTAL_ID));
            arthropodDamageCrystal.m_41784_().m_128359_(RainbowCrystalRecipe.TAG_SE, ArthropodDamageEffect.ID.toString());
            out.m_246342_(arthropodDamageCrystal);
            ItemStack universalDamageCrystal = new ItemStack(ForgeRegistries.ITEMS.getValue(RainbowCrystalRecipe.CRYSTAL_ID));
            universalDamageCrystal.m_41784_().m_128359_(RainbowCrystalRecipe.TAG_SE, UniversalDamageEffect.ID.toString());
            out.m_246342_(universalDamageCrystal);
            ItemStack deathWardCrystal = new ItemStack(ForgeRegistries.ITEMS.getValue(RainbowCrystalRecipe.CRYSTAL_ID));
            deathWardCrystal.m_41784_().m_128359_(RainbowCrystalRecipe.TAG_SE, DeathWardEffect.ID.toString());
            out.m_246342_(deathWardCrystal);
            ItemStack saturationCrystal = new ItemStack(ForgeRegistries.ITEMS.getValue(RainbowCrystalRecipe.CRYSTAL_ID));
            saturationCrystal.m_41784_().m_128359_(RainbowCrystalRecipe.TAG_SE, SaturationEffect.ID.toString());
            out.m_246342_(saturationCrystal);
            ItemStack spectralEyeCrystal = new ItemStack(ForgeRegistries.ITEMS.getValue(RainbowCrystalRecipe.CRYSTAL_ID));
            spectralEyeCrystal.m_41784_().m_128359_(RainbowCrystalRecipe.TAG_SE, SpectralEyeEffect.ID.toString());
            out.m_246342_(spectralEyeCrystal);
            ItemStack strongTrackingCrystal = new ItemStack(ForgeRegistries.ITEMS.getValue(RainbowCrystalRecipe.CRYSTAL_ID));
            strongTrackingCrystal.m_41784_().m_128359_(RainbowCrystalRecipe.TAG_SE, StrongTrackingEffect.ID.toString());
            out.m_246342_(strongTrackingCrystal);
        })
        .m_257652_());

    public SeUnlock() {
        ITEMS.register(FMLJavaModLoadingContext.get().getModEventBus());
        RECIPE_SERIALIZERS.register(FMLJavaModLoadingContext.get().getModEventBus());
        TABS.register(FMLJavaModLoadingContext.get().getModEventBus());
        SPECIAL_EFFECTS.register(FMLJavaModLoadingContext.get().getModEventBus());
        MOB_EFFECTS.register(FMLJavaModLoadingContext.get().getModEventBus());
        ENTITY_TYPES.register(FMLJavaModLoadingContext.get().getModEventBus());
        PaletteNetwork.init();
        MinecraftForge.EVENT_BUS.register(ModEvents.class);
        MinecraftForge.EVENT_BUS.register(RainbowSwordEffect.class);
        MinecraftForge.EVENT_BUS.register(YellowShieldEffect.class);
        MinecraftForge.EVENT_BUS.register(FadingCandleEffect.class);
        MinecraftForge.EVENT_BUS.register(DeepSleepEffect.class);
        MinecraftForge.EVENT_BUS.register(LootRecycleEffect.class);
        MinecraftForge.EVENT_BUS.register(XpAbsorbEffect.class);
        MinecraftForge.EVENT_BUS.register(LuckyShotEffect.class);
        MinecraftForge.EVENT_BUS.register(FlightEffect.class);
        MinecraftForge.EVENT_BUS.register(HolyDamageEffect.class);
        MinecraftForge.EVENT_BUS.register(ArthropodDamageEffect.class);
        MinecraftForge.EVENT_BUS.register(UniversalDamageEffect.class);
        MinecraftForge.EVENT_BUS.register(DeathWardEffect.class);
        MinecraftForge.EVENT_BUS.register(SaturationEffect.class);
        MinecraftForge.EVENT_BUS.register(SpectralEyeEffect.class);
        MinecraftForge.EVENT_BUS.register(StrongTrackingEffect.class);
    }

    public static boolean hasActiveSe(Player player, ResourceLocation id) {
        return !getActiveSeStack(player, id).m_41619_();
    }

    public static ItemStack getActiveSeStack(Player player, ResourceLocation id) {
        if (isActive(player.m_21205_(), player, id)) return player.m_21205_();
        if (isActive(player.m_21206_(), player, id)) return player.m_21206_();
        return ItemStack.f_41583_;
    }

    private static boolean isActive(ItemStack stack, Player player, ResourceLocation id) {
        if (stack.m_41619_()) return false;
        ISlashBladeState state = stack.getCapability(CapabilitySlashBlade.BLADESTATE).orElse(null);
        return state != null && state.hasSpecialEffect(id) && SpecialEffect.isEffective(id, player.f_36078_);
    }
}
