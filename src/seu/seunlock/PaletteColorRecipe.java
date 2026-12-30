package seu.seunlock;

import java.awt.Color;
import mods.flammpfeil.slashblade.capability.slashblade.CapabilitySlashBlade;
import mods.flammpfeil.slashblade.item.ItemSlashBlade;
import net.minecraft.core.NonNullList;
import net.minecraft.core.RegistryAccess;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.inventory.CraftingContainer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.world.item.crafting.CustomRecipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.Level;

public class PaletteColorRecipe extends CustomRecipe {
    public PaletteColorRecipe(ResourceLocation id, CraftingBookCategory category) {
        super(id, category);
    }

    @Override
    public boolean m_5818_(CraftingContainer container, Level level) {
        ItemStack palette = ItemStack.f_41583_;
        ItemStack blade = ItemStack.f_41583_;
        for (int i = 0; i < container.m_6643_(); i++) {
            ItemStack s = container.m_8020_(i);
            if (s.m_41619_()) continue;
            if (s.m_41720_() instanceof PaletteItem) {
                if (!palette.m_41619_()) return false;
                palette = s;
            } else if (s.m_41720_() instanceof ItemSlashBlade) {
                if (!blade.m_41619_()) return false;
                blade = s;
            } else {
                return false;
            }
        }
        return !palette.m_41619_() && !blade.m_41619_() && PaletteItem.getColor(palette) >= 0;
    }

    @Override
    public ItemStack m_5874_(CraftingContainer container, RegistryAccess ra) {
        ItemStack palette = ItemStack.f_41583_;
        ItemStack blade = ItemStack.f_41583_;
        for (int i = 0; i < container.m_6643_(); i++) {
            ItemStack s = container.m_8020_(i);
            if (s.m_41619_()) continue;
            if (s.m_41720_() instanceof PaletteItem) palette = s;
            else if (s.m_41720_() instanceof ItemSlashBlade) blade = s;
        }
        ItemStack out = blade.m_41777_();
        int rgb = PaletteItem.getColor(palette);
        out.getCapability(CapabilitySlashBlade.BLADESTATE).ifPresent(state ->
            state.setEffectColor(new Color((rgb >> 16) & 255, (rgb >> 8) & 255, rgb & 255)));
        return out;
    }

    @Override
    public boolean m_8004_(int w, int h) {
        return w * h >= 2;
    }

    @Override
    public RecipeSerializer<?> m_7707_() {
        return SeUnlock.PALETTE_COLOR.get();
    }

    @Override
    public boolean m_5598_() {
        return true;
    }

    @Override
    public NonNullList<ItemStack> m_7457_(CraftingContainer container) {
        NonNullList<ItemStack> list = NonNullList.m_122780_(container.m_6643_(), ItemStack.f_41583_);
        for (int i = 0; i < container.m_6643_(); i++) {
            ItemStack s = container.m_8020_(i);
            if (!s.m_41619_() && s.m_41720_() instanceof PaletteItem) {
                list.set(i, s.m_41777_());
            }
        }
        return list;
    }
}
