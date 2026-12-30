package seu.seunlock;

import net.minecraft.core.RegistryAccess;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.inventory.CraftingContainer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.world.item.crafting.CustomRecipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.Level;
import net.minecraftforge.registries.ForgeRegistries;

public class RainbowCrystalRecipe extends CustomRecipe {
    public static final ResourceLocation CRYSTAL_ID = new ResourceLocation("slashblade", "proudsoul_crystal");
    public static final ResourceLocation SLIME_BALL_ID = new ResourceLocation("minecraft", "slime_ball");
    public static final ResourceLocation NETHER_STAR_ID = new ResourceLocation("minecraft", "nether_star");
    public static final ResourceLocation ENDER_EYE_ID = new ResourceLocation("minecraft", "ender_eye");
    public static final String TAG_SE = "SpecialEffectType";

    private final ResourceLocation resultSe;

    public RainbowCrystalRecipe(ResourceLocation id, CraftingBookCategory category, ResourceLocation resultSe) {
        super(id, category);
        this.resultSe = resultSe;
    }

    private boolean lootingMatches(ItemStack rainbow) {
        if (resultSe.equals(RainbowSwordEffect.ID)) {
            return EnchantmentHelper.m_44843_(Enchantments.f_44982_, rainbow) >= 3;
        }
        if (resultSe.equals(RainbowKnifeRainEffect.ID)) {
            return EnchantmentHelper.m_44843_(Enchantments.f_44982_, rainbow) == 2;
        }
        if (resultSe.equals(YellowShieldEffect.ID)) {
            return EnchantmentHelper.m_44843_(Enchantments.f_44968_, rainbow) >= 4;
        }
        if (resultSe.equals(FadingCandleEffect.ID)) {
            return EnchantmentHelper.m_44843_(Enchantments.f_44963_, rainbow) >= 1;
        }
        if (resultSe.equals(LootRecycleEffect.ID)) {
            return EnchantmentHelper.m_44843_(Enchantments.f_44982_, rainbow) == 1;
        }
        if (resultSe.equals(LuckyShotEffect.ID)) {
            return EnchantmentHelper.m_44843_(Enchantments.f_44962_, rainbow) >= 1;
        }
        if (resultSe.equals(HolyDamageEffect.ID)) {
            return EnchantmentHelper.m_44843_(Enchantments.f_44978_, rainbow) >= 5;
        }
        if (resultSe.equals(ArthropodDamageEffect.ID)) {
            return EnchantmentHelper.m_44843_(Enchantments.f_44979_, rainbow) >= 5;
        }
        if (resultSe.equals(DeathWardEffect.ID)) {
            return EnchantmentHelper.m_44843_(Enchantments.f_44965_, rainbow) >= 5;
        }
        return false;
    }

    private static boolean isPlainCrystal(ItemStack s) {
        if (s.m_41619_() || s.m_41720_() != ForgeRegistries.ITEMS.getValue(CRYSTAL_ID)) return false;
        CompoundTag tag = s.m_41783_();
        return tag == null || !tag.m_128441_(TAG_SE);
    }

    @Override
    public boolean m_5818_(CraftingContainer container, Level level) {
        ItemStack rainbow = ItemStack.f_41583_;
        ItemStack rainbow2 = ItemStack.f_41583_;
        ItemStack crystal = ItemStack.f_41583_;
        int rainbowCount = 0;
        int enderEyes = 0;
        int sleepCores = 0;
        boolean hasSlimeBall = false;
        int netherStars = 0;
        for (int i = 0; i < container.m_6643_(); i++) {
            ItemStack s = container.m_8020_(i);
            if (s.m_41619_()) continue;
            if (s.m_41720_() instanceof RainbowItem) {
                rainbowCount++;
                if (rainbowCount == 1) {
                    rainbow = s;
                } else if (rainbowCount == 2) {
                    rainbow2 = s;
                } else if (rainbowCount > 4) {
                    return false;
                }
            } else if (s.m_41720_() == ForgeRegistries.ITEMS.getValue(SLIME_BALL_ID)) {
                if (hasSlimeBall) return false;
                hasSlimeBall = true;
            } else if (s.m_41720_() == ForgeRegistries.ITEMS.getValue(NETHER_STAR_ID)) {
                if (++netherStars > 4) return false;
            } else if (s.m_41720_() == ForgeRegistries.ITEMS.getValue(ENDER_EYE_ID)) {
                if (++enderEyes > 1) return false;
            } else if (s.m_41720_() == SeUnlock.SLEEP_CORE.get()) {
                if (++sleepCores > 1) return false;
            } else if (s.m_41720_() == ForgeRegistries.ITEMS.getValue(CRYSTAL_ID)) {
                if (!crystal.m_41619_()) return false;
                crystal = s;
            } else {
                return false;
            }
        }
        if (crystal.m_41619_() || !isPlainCrystal(crystal)) return false;
        if (resultSe.equals(StrongTrackingEffect.ID)) {
            // 强追踪：无 SE 耀魂结晶 + 1 个眠的核心（无序，两样都消耗）。
            return sleepCores == 1 && rainbowCount == 0 && enderEyes == 0 && netherStars == 0 && !hasSlimeBall;
        }
        if (sleepCores != 0) return false;
        if (resultSe.equals(SpectralEyeEffect.ID)) {
            // 幽灵之眼：无 SE 耀魂结晶 + 4 个彩虹 + 1 个末影之眼（无序，全部消耗）。
            return rainbowCount == 4 && enderEyes == 1 && netherStars == 0 && !hasSlimeBall;
        }
        if (rainbowCount > 2 || enderEyes != 0) return false;
        if (resultSe.equals(FlightEffect.ID)) {
            return netherStars == 4 && rainbow.m_41619_() && !hasSlimeBall;
        }
        if (netherStars != 0) return false;
        if (resultSe.equals(UniversalDamageEffect.ID)) {
            if (rainbow.m_41619_() || rainbow2.m_41619_() || hasSlimeBall) return false;
            boolean firstHoly = EnchantmentHelper.m_44843_(Enchantments.f_44978_, rainbow) >= 5;
            boolean firstArth = EnchantmentHelper.m_44843_(Enchantments.f_44979_, rainbow) >= 5;
            boolean secondHoly = EnchantmentHelper.m_44843_(Enchantments.f_44978_, rainbow2) >= 5;
            boolean secondArth = EnchantmentHelper.m_44843_(Enchantments.f_44979_, rainbow2) >= 5;
            return (firstHoly && secondArth) || (firstArth && secondHoly);
        }
        if (!rainbow2.m_41619_() || rainbow.m_41619_()) return false;
        if (resultSe.equals(XpAbsorbEffect.ID)) {
            return hasSlimeBall;
        }
        return !hasSlimeBall && lootingMatches(rainbow);
    }

    @Override
    public ItemStack m_5874_(CraftingContainer container, RegistryAccess ra) {
        ItemStack out = new ItemStack(ForgeRegistries.ITEMS.getValue(CRYSTAL_ID));
        CompoundTag tag = new CompoundTag();
        tag.m_128359_(TAG_SE, resultSe.toString());
        out.m_41751_(tag);
        return out;
    }

    public ResourceLocation getResultSe() {
        return resultSe;
    }

    @Override
    public boolean m_8004_(int w, int h) {
        return w * h >= 3;
    }

    @Override
    public RecipeSerializer<?> m_7707_() {
        return SeUnlock.RAINBOW_CRYSTAL.get();
    }

    @Override
    public boolean m_5598_() {
        return true;
    }
}
