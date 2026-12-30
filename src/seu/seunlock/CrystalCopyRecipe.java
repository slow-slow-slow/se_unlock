package seu.seunlock;

import net.minecraft.core.NonNullList;
import net.minecraft.core.RegistryAccess;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.inventory.CraftingContainer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.world.item.crafting.CustomRecipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.Level;
import net.minecraftforge.registries.ForgeRegistries;

public class CrystalCopyRecipe extends CustomRecipe {
    public static final ResourceLocation CRYSTAL_ID = new ResourceLocation("slashblade", "proudsoul_crystal");
    public static final String TAG_SE = "SpecialEffectType";

    public CrystalCopyRecipe(ResourceLocation id, CraftingBookCategory category) {
        super(id, category);
    }

    private static boolean isSeCrystal(ItemStack s) {
        if (s.m_41619_() || s.m_41720_() != ForgeRegistries.ITEMS.getValue(CRYSTAL_ID)) return false;
        CompoundTag tag = s.m_41783_();
        return tag != null && tag.m_128441_(TAG_SE);
    }

    @Override
    public boolean m_5818_(CraftingContainer container, Level level) {
        ItemStack palette = ItemStack.f_41583_;
        ItemStack crystal = ItemStack.f_41583_;
        for (int i = 0; i < container.m_6643_(); i++) {
            ItemStack s = container.m_8020_(i);
            if (s.m_41619_()) continue;
            if (s.m_41720_() instanceof PaletteItem) {
                if (!palette.m_41619_()) return false;
                palette = s;
            } else if (isSeCrystal(s)) {
                if (!crystal.m_41619_()) return false;
                crystal = s;
            } else {
                return false;
            }
        }
        return !palette.m_41619_() && !crystal.m_41619_() && PaletteItem.isCopyMode(palette);
    }

    @Override
    public ItemStack m_5874_(CraftingContainer container, RegistryAccess ra) {
        ItemStack crystal = ItemStack.f_41583_;
        for (int i = 0; i < container.m_6643_(); i++) {
            ItemStack s = container.m_8020_(i);
            if (!s.m_41619_() && isSeCrystal(s)) { crystal = s; break; }
        }
        ItemStack out = crystal.m_41777_();
        out.m_41764_(2);
        return out;
    }

    @Override
    public NonNullList<ItemStack> m_7457_(CraftingContainer container) {
        NonNullList<ItemStack> list = NonNullList.m_122780_(container.m_6643_(), ItemStack.f_41583_);
        for (int i = 0; i < container.m_6643_(); i++) {
            ItemStack s = container.m_8020_(i);
            if (!s.m_41619_() && s.m_41720_() instanceof PaletteItem) list.set(i, s.m_41777_());
        }
        return list;
    }

    @Override
    public boolean m_8004_(int w, int h) {
        return w * h >= 2;
    }

    @Override
    public RecipeSerializer<?> m_7707_() {
        return SeUnlock.CRYSTAL_COPY.get();
    }

    @Override
    public boolean m_5598_() {
        return true;
    }
}
