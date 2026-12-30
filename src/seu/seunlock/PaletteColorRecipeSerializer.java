package seu.seunlock;

import com.google.gson.JsonObject;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.world.item.crafting.RecipeSerializer;

public class PaletteColorRecipeSerializer implements RecipeSerializer<PaletteColorRecipe> {
    @Override
    public PaletteColorRecipe m_6729_(ResourceLocation id, JsonObject json) {
        return new PaletteColorRecipe(id, CraftingBookCategory.MISC);
    }

    @Override
    public PaletteColorRecipe m_8005_(ResourceLocation id, FriendlyByteBuf buf) {
        return new PaletteColorRecipe(id, CraftingBookCategory.MISC);
    }

    @Override
    public void m_6178_(FriendlyByteBuf buf, PaletteColorRecipe recipe) {
    }
}
