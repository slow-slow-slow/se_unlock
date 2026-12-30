# SE Unlock & 次元调色盘（se_unlock）

Minecraft 1.20.1 · Forge 47.x · 需要 SlashBlade Resharped（拔刀剑：重锋）1.9+
可选：精妙背包（Sophisticated Backpacks），装了会在「战利品回收」上多一条隐藏联动。

作者：眠（sleep） · 许可：MIT · 版本：1.0.0

游戏内物品 **SE 合成手册** `se_unlock:se_manual`：书 + 耀魂碎片（无序）合成，创造分页「SE Unlock」第一格也有。右键翻开：左页是目录（使用说明、基础材料 + 17 个 SE），右页看该 SE 的效果、配方或拿法；点名字、按方向键、滚轮都能翻，Esc 合上。

## 安装

把 `se_unlock-1.0.0.jar` 放进 `mods` 文件夹即可。

## 内容

### 次元调色盘 `se_unlock:dim_palette`

- 合成：4 个耀魂碎片 + 1 个樱花木板（无序）。
- 右键：打开 RGB 输入框（`255 128 0` 或 `#FF8000` 都行）。
- 调色盘 + 任意拔刀剑（无序）：把刀光 / 幻影剑的颜色改成调色盘的颜色，调色盘不消耗。
- Shift + 右键：切换「复制」模式。
- 复制模式下，调色盘 + 带 SE 的耀魂结晶（无序）：得到 2 个同样的 SE 结晶。调色盘不消耗；带 SE 的结晶会被换成 2 颗同款（1 颗底结晶换 2 颗，净赚 1 颗）。
- 备用指令：手持调色盘 `/secolor r g b`。

本 mod 把全包的 SE 都放开了复制和移除限制。

### SE 合成手册 `se_unlock:se_manual`

- 合成：书 + 1 个耀魂碎片（`slashblade:proudsoul`，无序）；创造分页「SE Unlock」第一格也有。
- 右键翻开：左页目录可选「使用说明 / 基础材料」和 17 个 SE，右页显示选中的效果、配方或获取方式；点目录名字、`←`/`→`、上下键、PageUp/PageDown、滚轮翻页，`Esc` 或右下角「合上」关闭。
- 界面会跟着 GUI 尺寸等比缩放；内嵌小图标是物品本身。

### SE 一览（均为 30 级）

| 名称 | id | 效果 | 获取 |
|---|---|---|---|
| 彩虹剑 | `se_unlock:rainbow_sword` | 挥刀（空挥也算）时，60 格内每个活着的生物周围各凝出一把随机颜色的幻影剑刺向它，5 秒后消失 | 抢夺 III 的彩虹 + 无 SE 耀魂结晶 |
| ？？？ | `se_unlock:rainbow_knife` | 挥刀时 60 格内每只生物一把幻影剑，先绕着你转半圈，再追向它 | 无配方；`/setse rainbow_knife` 或创造分页 |
| 彩虹飞刀 | `se_unlock:rainbow_knife_rain` | 每次挥刀掷出一把随机颜色的追踪飞刀，追 60 格内最近的生物 | 抢夺 II 的彩虹 + 无 SE 耀魂结晶 |
| 黄盾 | `se_unlock:yellow_shield` | 你造成伤害的 1% 化作伤害吸收黄心，最多不超过生命上限 | 爆炸保护 IV 的彩虹 + 无 SE 耀魂结晶 |
| 残烛 | `se_unlock:fading_candle` | 持刀时生命值只能维持在 1 点 | 消失诅咒的彩虹 + 无 SE 耀魂结晶 |
| deepsleep | `se_unlock:deepsleep` | 持刀时周围 100 格内的生物失去 AI；不再持剑 1 秒后恢复 | 彩蛋指令 `/love sleep`（创造分页里没有） |
| 战利品回收 | `se_unlock:loot_recycle` | 主手或副手拿着带此 SE 的刀击杀生物，掉落物直接进背包，塞不下的掉在脚边 | 抢夺 I 的彩虹 + 无 SE 耀魂结晶 |
| 经验吸取 | `se_unlock:xp_absorb` | 持刀时获得的经验值直接结算到你身上，不再变成经验球 | 粘液球 + 彩虹 + 无 SE 耀魂结晶（无序） |
| 幸运一发 | `se_unlock:lucky_shot` | 每次近战攻击命中时有 10% 概率立刻发动这把刀当前的 SA | 经验修补的彩虹 + 无 SE 耀魂结晶 |
| 飞行 | `se_unlock:flight` | 只要背包里带着有飞行 SE 的刀就可以飞行，不用拿在手上；背包里没有后收回飞行能力 | 4 个下界之星 + 无 SE 耀魂结晶 |
| 神圣加伤 | `se_unlock:holy_damage` | 对亡灵生物造成的伤害 +25% | 亡灵杀手 V 的彩虹 + 无 SE 耀魂结晶 |
| 节肢加伤 | `se_unlock:arthropod_damage` | 对节肢生物造成的伤害 +25% | 节肢杀手 V 的彩虹 + 无 SE 耀魂结晶 |
| 通用加伤 | `se_unlock:universal_damage` | 对所有生物造成的伤害 +50% | 亡灵杀手 V 的彩虹 + 节肢杀手 V 的彩虹 + 无 SE 耀魂结晶（两个彩虹都消耗） |
| 死亡庇佑 | `se_unlock:death_ward` | 受到致命伤害时免死并复活一次，冷却 60 秒，触发时有提示 | 保护 V 的彩虹 + 无 SE 耀魂结晶 |
| 饱和 | `se_unlock:saturation` | 持刀时饱食度与饱和度始终保持满值 | 暂无配方；`/setse saturation` 或创造分页 |
| 幽灵之眼 | `se_unlock:spectral_eye` | 只要快捷栏里放着带此 SE 的拔刀剑（不用拿在手里），就能看见周围 60 格内生物发光的轮廓：被动生物绿色、敌对生物红色、其余非玩家蓝色 | 无 SE 的耀魂结晶 + 4 个彩虹 + 1 个末影之眼（无序，全部消耗）；也能 `/setse spectral_eye` 或从创造分页拿 |
| 强追踪 | `se_unlock:strong_tracking` | 你的 SA 剑气和幻影剑会被附近 12 格内最近的活物轻轻带弯（手感照「大天使之视」）；把带此 SE 的刀放在副手、主手拿弓时，射出的箭也会被带着追踪 | 眠的核心 + 无 SE 的耀魂结晶（无序，两样都消耗）；也能 `/setse strong_tracking` 或从创造分页拿 |

### 材料物品

- **合金彩虹** `se_unlock:alloy_rainbow`：8 个下界合金块 + 彩虹（无序）→ 合金彩虹 ×1。
- **眠的核心** `se_unlock:sleep_core`：合金彩虹 + 4 个下界之星（无序）→ 眠的核心 ×1。眠的核心 + 无 SE 耀魂结晶可以合出「强追踪」SE 结晶。

说明：

- 「彩虹剑」「？？？」「彩虹飞刀」共用同一套伤害公式：`floor(max(2, 刀基础攻击) × 力量药水倍率) × 拔刀剑伤害属性 × slashblade_damage_multiplier + 玩家攻击伤害`。锋利不加成幻影剑，玩家近战那一下另算。
- deepsleep 只影响 Mob（不分敌我），原本就没有 AI 的不受影响；走出 100 格也会在 1 秒后恢复。
- 战利品回收的隐藏联动：只要身上（主背包、副手、胸甲、饰品栏任意格子）带着精妙背包，掉落物会先塞进精妙背包，塞不下再进普通背包、最后掉在脚边。这条不写在游戏内描述里，没装精妙背包就跳过。
- 经验吸取除了击杀经验直接进账，还会把 60 格内新出现的经验球（挖矿、熔炉等来源）直接吸给你。
- 幸运一发只在主/副手拿着带此 SE 的刀、近战攻击命中时判定；触发后会立刻发动该刀当前的 SA（会切换进 SA 动作），不扣耀魂，破刀或封印状态不触发。
- 三种加伤 SE 在 `LivingDamageEvent` 里乘最终伤害，和幻影剑、SA、近战都叠；同时带多个加伤 SE 会连乘。
- 通用加伤要用两个彩虹：一把亡灵杀手 V 的彩虹 + 一把节肢杀手 V 的彩虹 + 无 SE 耀魂结晶，无序合成，两个彩虹和结晶都消耗。
- 死亡庇佑靠玩家身上的持久数据记冷却（1200 tick = 60 秒），复活后回满血；`/kill` 这类伤害也会被挡下。
- 幽灵之眼看的是快捷栏最前面 9 格，放在背包其余格、精妙背包或副手都不算；刀放在快捷栏里哪怕正拿在手里也照常生效。效果每 tick 刷新 40 tick，刀离开快捷栏后约 2 秒轮廓才褪掉。记分板队伍用 `se_spec_*`。合成不挑彩虹的附魔，四颗彩虹和末影之眼、底结晶全部消耗。
- 强追踪管的是**飞出去的东西**：SA 的飞行剑气（Drive／Wave Edge 打出的 `EntityDrive`）、SlashBlade 的幻影剑（拿力量附魔触发的召唤剑，以及螺旋/风暴/突刺/剑雨那几套召唤剑）、以及彩虹剑放出的幻影剑。追踪手感和 Eidolon Repraised 的「大天使之视」戒指一样：**只找弹体附近 12 格内最近的活物，每 tick `新速度 = (旧速度 + 朝目标单位向量) × 0.75`**，像被风轻轻带过去，不是瞬间掰直；每次重新挑最近的，不记死目标。彩虹飞刀和「？？？」本来就是逐 tick 追踪的，照旧。
- 强追踪对弓：带此 SE 的刀放在**副手**、**主手**拿着弓（或弩）时射出的箭会被盖上有追踪的印记，之后就算切了武器也会继续被带；绕圈的召剑、已经插地的箭、命中钉住的剑不再带。箭只认 12 格内最近的非队友活物，被墙挡住仍会撞墙。

### 「彩虹」物品 `se_unlock:rainbow`

- 合成：红、橙、黄、绿、蓝、紫 6 种染色玻璃各 1 块（无序）→ 彩虹 ×1。
- 可附魔：抢夺（最高 III）、爆炸保护、消失诅咒、经验修补、保护、亡灵杀手、节肢杀手。
- 用途：和耀魂结晶合成 SE 结晶（见上表）。

### 指令

- `/setse <id>`：给主手的拔刀剑添加 SE，例如 `/setse rainbow_sword`；不写命名空间会自动补 `se_unlock:`，带引号也能识别。
- `/secolor r g b`：给主手的次元调色盘设置颜色。
- `/love sleep`：彩蛋指令；别的名字没有反应。


## 从源码构建

需要 JDK 17、Python 3（打包脚本只用标准库），以及本机 Minecraft 的 `libraries` 目录和 SlashBlade Resharped 的 jar。精妙背包与精妙核心只在编译期用于「战利品回收」的联动代码。

把下面三个 jar 放进 `libs/`（已在 `.gitignore` 里，不会进仓库），或用环境变量指定路径：

| 文件 | 默认位置 | 环境变量 |
|---|---|---|
| SlashBlade Resharped 1.20.1-1.9.65 | `libs/SlashBladeResharped-1.20.1-1.9.65.jar` | `SLASHBLADE_JAR` |
| Sophisticated Backpacks 1.20.1-3.20.10.1109 | `libs/sophisticatedbackpacks-1.20.1-3.20.10.1109.jar` | `SB_JAR` |
| Sophisticated Core 1.20.1-0.6.26.668 | `libs/sophisticatedcore-1.20.1-0.6.26.668.jar` | `SC_JAR` |

在 Git Bash 里：

```bash
export MC_LIBS="/path/to/.minecraft/libraries"
export SLASHBLADE_JAR="/path/to/SlashBladeResharped-1.20.1-1.9.65.jar"
export SB_JAR="/path/to/sophisticatedbackpacks-1.20.1-3.20.10.1109.jar"
export SC_JAR="/path/to/sophisticatedcore-1.20.1-0.6.26.668.jar"
bash compile.sh      # 编译到 classes/
python build.py      # 打包成 se_unlock-1.0.0.jar
```

- `JAVAC` 可指定 javac 的路径；不设就用 PATH 里的。
- `python make_item_icons.py` 是可选的自制贴图生成脚本（合金彩虹、眠的核心），需要 Pillow 和 numpy，平时不必运行。

## 许可

MIT，见 [LICENSE](LICENSE)。
