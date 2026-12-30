package seu.seunlock.client;

import com.mojang.blaze3d.vertex.PoseStack;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.ForgeRegistries;
import seu.seunlock.RainbowCrystalRecipe;
import seu.seunlock.SeUnlock;

/**
 * 游戏内《SE 合成手册》：左页目录（点名字/滚轮/方向键翻），右页看该 SE 的效果与配方。
 * 界面按 416x232 的虚拟画布画，再等比缩放到实际 GUI 尺寸，所以小窗口大窗口都能看全。
 */
public class ManualScreen extends Screen {
    private static final int VW = 416;
    private static final int VH = 232;
    private static final int PAPER_L = 8, PAPER_R = 205;
    private static final int PAPER_LX = 211, PAPER_RX = 408;
    private static final int PAPER_T = 8, PAPER_B = 216;
    private static final int LIST_START = 32;
    private static final float ROW_H = 9.25f;

    private static final int INK = 0xFF2B2938;
    private static final int MUTED = 0xFF84786A;
    private static final int PAPER = 0xFFF8F1E1;

    private int selected = 0;

    public ManualScreen() {
        super(Component.m_237113_("SE 合成手册"));
    }

    // ------------------------------------------------------------ data
    private static final class Entry {
        final String name;
        final String id;
        final int accent;       // RGB
        final String badge;
        final String body;
        final String recipeLabel;
        final String recipe;
        final String note;
        final ItemStack icon;

        Entry(String name, String id, int accent, String badge, String body, String recipeLabel, String recipe, String note, ItemStack icon) {
            this.name = name;
            this.id = id;
            this.accent = accent;
            this.badge = badge;
            this.body = body;
            this.recipeLabel = recipeLabel;
            this.recipe = recipe;
            this.note = note;
            this.icon = icon;
        }
    }

    private static ItemStack crystal(String path) {
        ItemStack stack = new ItemStack(ForgeRegistries.ITEMS.getValue(RainbowCrystalRecipe.CRYSTAL_ID));
        stack.m_41784_().m_128359_(RainbowCrystalRecipe.TAG_SE, "se_unlock:" + path);
        return stack;
    }

    private static Entry se(String name, String path, int accent, String effect, String recipe, String note) {
        return new Entry(name, "se_unlock:" + path, accent, "30 级", effect, "合成配方 · 无序合成", recipe, note, crystal(path));
    }

    private static Entry obtain(String name, String path, int accent, String effect, String how, String note) {
        return new Entry(name, "se_unlock:" + path, accent, "30 级", effect, "获取方式", how, note, crystal(path));
    }

    private static final Entry[] ENTRIES = new Entry[] {
        new Entry("使用说明", "先看这里，三步上手", 0xB8863B, "", 
            "1. 照配方合出带 SE 的耀魂结晶。\n2. 把要附魔的拔刀剑放到刀挂台上。\n3. 手持带 SE 的结晶，左键点刀挂台：消耗 1 颗，SE 就刻进刀里（创造不消耗）。",
            "小贴士",
            "· 全部 SE 都要 30 级起效，可复制、可移除。\n· 配方均无序；写「全部消耗」的合成后都不剩。\n· 调色盘：右键设 RGB，与任意刀无序合成可改刀光色（盘不消耗）；Shift+右键切复制模式，盘 + 带 SE 的结晶 -> 同款×2（盘不耗，1 颗换 2 颗）。\n· 指令：/setse <id> 给主手刀加 SE；/love sleep 有彩蛋。\n· 点左边名字翻看；<- -> 或滚轮翻页；Esc 合上。",
            "", new ItemStack(SeUnlock.SE_MANUAL.get())),
        new Entry("基础材料", "四样东西先认全", 0x2F9E98, "",
            "无 SE 的耀魂结晶 = 拔刀剑普通的耀魂结晶，不带任何 SE；所有配方都要用它打底。\n彩虹可附的魔：抢夺（最高 III）、爆炸保护、消失诅咒、经验修补、保护、亡灵杀手、节肢杀手。",
            "基础材料 · 全部无序合成",
            "彩虹 = 六色染色玻璃各×1（红橙黄绿蓝紫）\n合金彩虹 = 下界合金块×8 + 彩虹\n眠的核心 = 合金彩虹 + 下界之星×4\n次元调色盘 = 耀魂碎片×4 + 樱花木板",
            "手册自己 = 书 + 耀魂碎片（无序）。",
            new ItemStack(SeUnlock.RAINBOW.get())),

        se("彩虹剑", "rainbow_sword", 0xE05272,
            "挥刀（空挥也算）时，60 格内每个活着的生物身旁各凝出一把随机颜色的幻影剑刺向它，5 秒后消失。",
            "抢夺 III 的彩虹 + 无 SE 耀魂结晶 -> 彩虹剑结晶",
            "无序合成 · 两样都消耗。抢夺 I / II / III 分别对应战利品回收、彩虹飞刀、彩虹剑。"),
        se("彩虹飞刀", "rainbow_knife_rain", 0xD24592,
            "每次挥刀掷出一把随机颜色的幻影飞刀，追向 60 格内最近的生物；越飞越快。",
            "抢夺 II 的彩虹 + 无 SE 耀魂结晶 -> 彩虹飞刀结晶",
            "无序合成 · 两样都消耗。彩虹的抢夺等级要求恰好是 II。"),
        se("战利品回收", "loot_recycle", 0xC07728,
            "主手或副手拿着带此 SE 的刀击杀生物，掉落物直接进背包；塞不下的掉在脚边。",
            "抢夺 I 的彩虹 + 无 SE 耀魂结晶 -> 战利品回收结晶",
            "无序合成 · 两样都消耗。身上带着精妙背包时，掉落物会优先塞进背包。"),
        se("黄盾", "yellow_shield", 0xD2A116,
            "你造成伤害的 1% 会化作伤害吸收黄心，黄心最多不超过生命上限。",
            "爆炸保护 IV 及以上的彩虹 + 无 SE 耀魂结晶 -> 黄盾结晶",
            "无序合成 · 两样都消耗。"),
        se("残烛", "fading_candle", 0xA9794B,
            "持刀时生命值只能维持在 1 点；最大生命上限不变，所以能和黄盾叠。",
            "带消失诅咒的彩虹 + 无 SE 耀魂结晶 -> 残烛结晶",
            "无序合成 · 两样都消耗。"),
        se("幸运一发", "lucky_shot", 0xCF9412,
            "每次近战攻击命中时有 10% 概率直接发动这把刀当前的 SA；不扣耀魂，破刀或封印时不发。",
            "带经验修补的彩虹 + 无 SE 耀魂结晶 -> 幸运一发结晶",
            "无序合成 · 两样都消耗。"),
        se("神圣加伤", "holy_damage", 0xC9971C,
            "对亡灵生物造成的伤害 +25%。",
            "亡灵杀手 V 的彩虹 + 无 SE 耀魂结晶 -> 神圣加伤结晶",
            "无序合成 · 两样都消耗。加伤乘在最终伤害上。"),
        se("节肢加伤", "arthropod_damage", 0x4E8F4A,
            "对节肢生物造成的伤害 +25%。",
            "节肢杀手 V 的彩虹 + 无 SE 耀魂结晶 -> 节肢加伤结晶",
            "无序合成 · 两样都消耗。"),
        se("通用加伤", "universal_damage", 0xCF554A,
            "对所有生物造成的伤害 +50%。",
            "亡灵杀手 V 的彩虹 + 节肢杀手 V 的彩虹 + 无 SE 耀魂结晶 -> 通用加伤结晶",
            "无序合成 · 三样全部消耗；要两张 V 彩虹。"),
        se("死亡庇佑", "death_ward", 0xB34E73,
            "受到致命伤害时免死并复活一次，冷却 60 秒，触发时会有一行提示。",
            "保护 V 的彩虹 + 无 SE 耀魂结晶 -> 死亡庇佑结晶",
            "无序合成 · 两样都消耗。"),
        se("经验吸取", "xp_absorb", 0x4F9748,
            "获得的经验值直接结算到你身上，不再变成经验球；60 格内新出现的经验球也会被你吸走。",
            "粘液球 + 任意彩虹 + 无 SE 耀魂结晶 -> 经验吸取结晶",
            "无序合成 · 三样都消耗；这里的彩虹不挑附魔。"),
        se("飞行", "flight", 0x2E93D6,
            "只要背包里带着有飞行 SE 的刀，就可以飞行，不用拿在手上；刀离开背包或 SE 失效后收回。",
            "下界之星×4 + 无 SE 耀魂结晶 -> 飞行结晶",
            "无序合成 · 五样都消耗；不需要彩虹。可以和其他 SE 共存于同一把刀。"),
        se("幽灵之眼", "spectral_eye", 0x1098A6,
            "快捷栏前 9 格里有带此 SE 的拔刀剑时（不用拿在手里），周围 60 格内生物透出发光轮廓：被动生物绿色、敌对生物红色、其余非玩家蓝色；玩家会亮但不染色。",
            "彩虹×4（不限附魔）+ 末影之眼×1 + 无 SE 耀魂结晶 -> 幽灵之眼结晶",
            "无序合成 · 四颗彩虹、末影之眼、底结晶全部消耗。放背包其它格、精妙背包或副手都不算。"),
        se("强追踪", "strong_tracking", 0x4D5EDC,
            "SA 剑气和幻影剑会被 12 格内最近的活物轻轻带弯（大天使之视同款手感，不是硬拐）；带此 SE 的刀放副手、主手拿弓或弩时，射出的箭也会被带着追。",
            "眠的核心 + 无 SE 耀魂结晶 -> 强追踪结晶",
            "无序合成 · 两样都消耗。追踪强度：12 格内最近目标，每 tick 新速度 =（旧速度 + 朝目标方向）× 0.75。彩虹飞刀和「？？？」本来就会追。"),
        obtain("？？？", "rainbow_knife", 0x7756D2,
            "挥刀时，60 格内每只生物一把幻影剑，先绕着你转半圈（0.6 秒），再追向它。",
            "无合成配方。\n指令：/setse rainbow_knife\n也可从创造分页「SE Unlock」拿带此 SE 的结晶。",
            "没有配方。"),
        obtain("饱和", "saturation", 0xDD8329,
            "持刀时，饱食度与饱和度始终保持满值。",
            "无合成配方。\n指令：/setse saturation\n创造分页「SE Unlock」可直接拿带此 SE 的结晶。",
            "没有配方。"),
        obtain("deepsleep", "deepsleep", 0x26798B,
            "持刀时，周围 100 格内的生物会陷入沉睡、失去 AI；不再持剑 1 秒后恢复。",
            "彩蛋指令：/love sleep\n会给你一颗带 deepsleep 的耀魂结晶。\n也可用：/setse deepsleep\n不在创造分页里。",
            "没有配方；只有叫对名字的人才拿得到。"),
    };

    // ------------------------------------------------------------ helpers
    private static int rgb(int hex) { return 0xFF000000 | hex; }

    private static int mix(int rgbA, int rgbB, float t) {
        int r = (int) (((rgbA >> 16) & 255) * (1 - t) + ((rgbB >> 16) & 255) * t);
        int g = (int) (((rgbA >> 8) & 255) * (1 - t) + ((rgbB >> 8) & 255) * t);
        int b = (int) ((rgbA & 255) * (1 - t) + (rgbB & 255) * t);
        return (r << 16) | (g << 8) | b;
    }

    private static int darken(int rgb, float t) { return mix(rgb, 0x000000, t); }

    private static int rowY(int i) { return LIST_START + Math.round(i * ROW_H); }

    private static List<String> wrap(Font font, String text, int maxWidth) {
        List<String> out = new ArrayList<>();
        String noStart = "，。；：、！？）》」』】”’·";
        for (String para : text.split("\n", -1)) {
            if (para.isEmpty()) { out.add(""); continue; }
            StringBuilder cur = new StringBuilder();
            int i = 0;
            while (i < para.length()) {
                int cp = para.codePointAt(i);
                String ch = new String(Character.toChars(cp));
                i += Character.charCount(cp);
                if (cur.length() > 0 && font.m_92895_(cur.toString() + ch) > maxWidth) {
                    if (noStart.indexOf(ch) >= 0) {
                        cur.append(ch);
                        out.add(cur.toString());
                        cur.setLength(0);
                        continue;
                    }
                    out.add(cur.toString());
                    cur.setLength(0);
                    if (ch.equals(" ")) continue;
                }
                cur.append(ch);
            }
            out.add(cur.toString());
        }
        return out;
    }

    private void drawScaled(GuiGraphics gg, String text, int x, int y, int color, float scale) {
        PoseStack ps = gg.m_280168_();
        ps.m_85836_();
        ps.m_85837_(x, y, 0);
        ps.m_85841_(scale, scale, 1.0f);
        gg.m_280056_(this.f_96547_, text, 0, 0, color, false);
        ps.m_85849_();
    }

    private void center(GuiGraphics gg, String text, int cx, int y, int color, boolean shadow) {
        int x = cx - this.f_96547_.m_92895_(text) / 2;
        gg.m_280056_(this.f_96547_, text, x, y, color, shadow);
    }

    private int drawWrapped(GuiGraphics gg, List<String> lines, int x, int y, int lineH, int color) {
        int cy = y;
        for (String line : lines) {
            if (!line.isEmpty()) gg.m_280056_(this.f_96547_, line, x, cy, color, false);
            cy += lineH;
        }
        return cy;
    }

    // ------------------------------------------------------------ input
    private static final class View {
        final float scale, ox, oy;
        View(Screen scr) {
            this.scale = Math.max(0.1f, Math.min(scr.f_96543_ / (float) VW, scr.f_96544_ / (float) VH));
            this.ox = (scr.f_96543_ - VW * this.scale) / 2.0f;
            this.oy = (scr.f_96544_ - VH * this.scale) / 2.0f;
        }
        float x(double raw) { return (float) ((raw - this.ox) / this.scale); }
        float y(double raw) { return (float) ((raw - this.oy) / this.scale); }
    }

    private void selectDelta(int d) {
        int n = ENTRIES.length;
        this.selected = ((this.selected + d) % n + n) % n;
    }

    @Override
    public boolean m_6375_(double mx, double my, int button) {
        if (button != 0) return super.m_6375_(mx, my, button);
        View v = new View(this);
        float vx = v.x(mx), vy = v.y(my);
        if (vy >= 218 && vy <= 230) {
            if (vx >= 10 && vx <= 70) { this.selectDelta(-1); return true; }
            if (vx >= 74 && vx <= 134) { this.selectDelta(1); return true; }
            if (vx >= 346 && vx <= 408) { this.m_7379_(); return true; }
        }
        if (vx >= 12 && vx <= 202) {
            for (int i = 0; i < ENTRIES.length; i++) {
                int y = rowY(i);
                if (vy >= y - 1 && vy <= y + 8) {
                    this.selected = i;
                    return true;
                }
            }
        }
        return super.m_6375_(mx, my, button);
    }

    @Override
    public boolean m_6050_(double mx, double my, double delta) {
        if (delta != 0) { this.selectDelta(delta > 0 ? -1 : 1); return true; }
        return super.m_6050_(mx, my, delta);
    }

    @Override
    public boolean m_7933_(int key, int scan, int mods) {
        if (key == 256) { this.m_7379_(); return true; }            // Esc
        if (key == 263 || key == 265 || key == 266) { this.selectDelta(-1); return true; } // Left / Up / PgUp
        if (key == 262 || key == 264 || key == 267) { this.selectDelta(1); return true; }  // Right / Down / PgDn
        return super.m_7933_(key, scan, mods);
    }

    @Override
    public boolean m_7043_() {
        return true;
    }

    // ------------------------------------------------------------ render
    @Override
    public void m_88315_(GuiGraphics gg, int mx, int my, float pt) {
        View v = new View(this);
        gg.m_280509_(0, 0, this.f_96543_, this.f_96544_, 0xC8101222);

        PoseStack ps = gg.m_280168_();
        ps.m_85836_();
        ps.m_85837_(v.ox, v.oy, 0);
        ps.m_85841_(v.scale, v.scale, 1.0f);
        int vmx = Math.round(v.x(mx));
        int vmy = Math.round(v.y(my));

        // cover
        gg.m_280509_(0, 0, VW, VH, 0xFF10131F);
        gg.m_280509_(1, 1, VW - 1, VH - 1, 0xFF302D4C);
        gg.m_280509_(2, 2, VW - 2, VH - 2, 0xFF171B31);
        gg.m_280509_(4, 4, VW - 4, 5, 0xFFC7A35E);
        gg.m_280509_(4, VH - 5, VW - 4, VH - 4, 0xFFC7A35E);
        // page shadows + paper
        gg.m_280509_(PAPER_L + 1, PAPER_T + 2, PAPER_R + 1, PAPER_B + 2, 0xFF090B16);
        gg.m_280509_(PAPER_LX + 1, PAPER_T + 2, PAPER_RX + 1, PAPER_B + 2, 0xFF090B16);
        gg.m_280509_(PAPER_L, PAPER_T, PAPER_R, PAPER_B, PAPER);
        gg.m_280509_(PAPER_LX, PAPER_T, PAPER_RX, PAPER_B, PAPER);
        // soft page edges
        gg.m_280509_(PAPER_L, PAPER_B - 1, PAPER_R, PAPER_B, 0xFFE6D8BE);
        gg.m_280509_(PAPER_LX, PAPER_B - 1, PAPER_RX, PAPER_B, 0xFFE6D8BE);

        drawIndex(gg, vmx, vmy);
        drawDetail(gg, ENTRIES[this.selected], vmx, vmy);
        drawNav(gg, vmx, vmy);

        ps.m_85849_();
    }

    private void drawIndex(GuiGraphics gg, int vmx, int vmy) {
        // top ribbon + heading
        gg.m_280509_(PAPER_L, PAPER_T, PAPER_R, 14, 0xFF272B49);
        gg.m_280509_(PAPER_L, 14, PAPER_R, 15, 0xFFC7A35E);
        gg.m_280056_(this.f_96547_, "SE 合成手册", 17, 17, 0xFF262A44, false);
        String idxLabel = "目录 · 共" + ENTRIES.length + "项";
        gg.m_280056_(this.f_96547_, idxLabel, PAPER_R - 7 - this.f_96547_.m_92895_(idxLabel), 17, 0xFF7B6B55, false);

        for (int i = 0; i < ENTRIES.length; i++) {
            Entry e = ENTRIES[i];
            int y = rowY(i);
            boolean sel = i == this.selected;
            boolean hover = vmx >= 12 && vmx <= 202 && vmy >= y - 1 && vmy <= y + 8;
            if (sel) {
                gg.m_280509_(12, y - 1, 202, y + 8, 0xFF2A2D4C);
            } else if (hover) {
                gg.m_280509_(12, y - 1, 202, y + 8, rgb(mix(e.accent, 0xFFFFFF, 0.80f)));
            }
            gg.m_280509_(18, y + 2, 21, y + 5, rgb(e.accent));
            gg.m_280056_(this.f_96547_, e.name, 26, y, sel ? 0xFFFFF3D6 : INK, false);
            if (sel) {
                gg.m_280056_(this.f_96547_, ">", 192, y, rgb(mix(e.accent, 0xFFFFFF, 0.35f)), false);
            }
        }
    }

    private void drawDetail(GuiGraphics gg, Entry e, int vmx, int vmy) {
        int x = PAPER_LX + 10;
        int right = PAPER_RX - 10;
        int width = right - x;
        int accentLight = mix(e.accent, 0xFFFFFF, 0.55f);
        int accentDark = darken(e.accent, 0.52f);

        // accent top ribbon
        gg.m_280509_(PAPER_LX, PAPER_T, PAPER_RX, 13, rgb(e.accent));
        // icon
        gg.m_280480_(e.icon, right - 16, 16);
        // title (slightly bigger)
        drawScaled(gg, e.name, x, 18, rgb(accentDark), 1.28f);
        if (!e.badge.isEmpty()) {
            String b = e.badge;
            gg.m_280056_(this.f_96547_, b, right - 22 - this.f_96547_.m_92895_(b), 21, rgb(accentDark), false);
        }
        gg.m_280056_(this.f_96547_, e.id, x, 34, MUTED, false);
        gg.m_280509_(x, 45, right, 46, rgb(accentLight));

        List<String> bodyLines = wrap(this.f_96547_, e.body, width);
        boolean hasRecipe = e.recipe != null && !e.recipe.isEmpty();
        List<String> recipeLines = hasRecipe ? wrap(this.f_96547_, e.recipe, width - 14) : new ArrayList<>();
        List<String> noteLines = (e.note == null || e.note.isEmpty()) ? new ArrayList<>() : wrap(this.f_96547_, e.note, width);

        // fit check: normally line height 10; if too tall, use 9 to keep it on the page
        int lineH = 10;
        int needed = 50 + bodyLines.size() * lineH + 3
            + (hasRecipe ? 16 + recipeLines.size() * lineH + 5 : 0)
            + noteLines.size() * lineH + 3;
        if (needed > 216) lineH = 9;

        int textColor = INK;
        int y = drawWrapped(gg, bodyLines, x, 51, lineH, textColor);

        if (hasRecipe) {
            int top = y + 3;
            int bottom = top + 16 + recipeLines.size() * lineH;
            gg.m_280509_(x, top, right, bottom, rgb(mix(e.accent, 0xFFFFFF, 0.86f)));
            gg.m_280509_(x, top, x + 2, bottom, rgb(e.accent));
            gg.m_280056_(this.f_96547_, e.recipeLabel, x + 7, top + 4, rgb(accentDark), false);
            int ly = top + 15;
            for (String line : recipeLines) {
                if (!line.isEmpty()) gg.m_280056_(this.f_96547_, line, x + 7, ly, 0xFF2F344F, false);
                ly += lineH;
            }
            y = bottom + 5;
        }
        if (!noteLines.isEmpty()) {
            drawWrapped(gg, noteLines, x, y, lineH, 0xFF6C6356);
        }
    }

    private void drawNav(GuiGraphics gg, int vmx, int vmy) {
        int y = 219, h = 10;
        drawButton(gg, 10, y, 60, h, "< 上一种", vmx, vmy, ENTRIES[this.selected].accent);
        drawButton(gg, 74, y, 60, h, "下一种 >", vmx, vmy, ENTRIES[this.selected].accent);
        center(gg, "</> 或滚轮翻页", 240, y + 1, 0xFFB8B4D6, false);
        drawButton(gg, 348, y, 58, h, "合上 Esc", vmx, vmy, 0xC7A35E);
    }

    private void drawButton(GuiGraphics gg, int x, int y, int w, int h, String label, int vmx, int vmy, int accent) {
        boolean hover = vmx >= x && vmx <= x + w && vmy >= y && vmy <= y + h;
        int bg = hover ? 0xFF3B4072 : 0xFF2A2E4C;
        gg.m_280509_(x, y, x + w, y + h, bg);
        gg.m_280509_(x, y, x + w, y + 1, hover ? 0xFFFFF3D6 : rgb(mix(accent, 0xFFFFFF, 0.25f)));
        center(gg, label, x + w / 2, y + 1, hover ? 0xFFFFF3D6 : 0xFFF3E7D0, false);
    }
}
