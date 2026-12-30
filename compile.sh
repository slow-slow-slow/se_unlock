#!/bin/bash
# se_unlock 编译脚本（Minecraft 1.20.1 Forge 47.3.22 + SlashBlade Resharped 1.9.65）
# 依赖的 jar 不入库，编译前自行准备：
#   MC_LIBS        必填，Minecraft 的 .minecraft/libraries 目录
#   SLASHBLADE_JAR 默认 $BASE/libs/SlashBladeResharped-1.20.1-1.9.65.jar
#   SB_JAR         默认 $BASE/libs/sophisticatedbackpacks-1.20.1-3.20.10.1109.jar（编译期依赖）
#   SC_JAR         默认 $BASE/libs/sophisticatedcore-1.20.1-0.6.26.668.jar（编译期依赖）
#   JAVAC          默认使用 PATH 里的 javac（JDK 17）
set -e
BASE="$(cd "$(dirname "$0")" && pwd)"
L="${MC_LIBS:?请设置 MC_LIBS 指向 .minecraft/libraries}"
SLASHBLADE_JAR="${SLASHBLADE_JAR:-$BASE/libs/SlashBladeResharped-1.20.1-1.9.65.jar}"
SB_JAR="${SB_JAR:-$BASE/libs/sophisticatedbackpacks-1.20.1-3.20.10.1109.jar}"
SC_JAR="${SC_JAR:-$BASE/libs/sophisticatedcore-1.20.1-0.6.26.668.jar}"
MC=1.20.1-20230612.114412
FG=1.20.1-47.3.22
CP="$L/net/minecraftforge/forge/$FG/forge-$FG-client.jar"
CP="$CP:$L/net/minecraftforge/forge/$FG/forge-$FG-universal.jar"
CP="$CP:$L/net/minecraft/client/$MC/client-$MC-srg.jar"
CP="$CP:$L/net/minecraftforge/fmlloader/$FG/fmlloader-$FG.jar"
CP="$CP:$L/net/minecraftforge/javafmllanguage/$FG/javafmllanguage-$FG.jar"
CP="$CP:$L/net/minecraftforge/fmlcore/$FG/fmlcore-$FG.jar"
CP="$CP:$L/org/spongepowered/mixin/0.8.5/mixin-0.8.5.jar"
CP="$CP:$L/net/minecraftforge/forgespi/4.0.15-4.x/forgespi-4.0.15-4.x.jar"
CP="$CP:$L/net/minecraftforge/eventbus/6.0.5/eventbus-6.0.5.jar"
CP="$CP:$L/net/minecraftforge/coremods/5.2.4/coremods-5.2.4.jar"
CP="$CP:$L/com/electronwill/night-config/core/3.6.4/core-3.6.4.jar"
CP="$CP:$L/com/electronwill/night-config/toml/3.6.4/toml-3.6.4.jar"
CP="$CP:$L/com/mojang/datafixerupper/6.0.8/datafixerupper-6.0.8.jar"
CP="$CP:$L/com/mojang/logging/1.1.1/logging-1.1.1.jar"
CP="$CP:$L/com/mojang/brigadier/1.1.8/brigadier-1.1.8.jar"
CP="$CP:$L/com/google/code/gson/gson/2.10/gson-2.10.jar"
CP="$CP:$L/org/slf4j/slf4j-api/2.0.1/slf4j-api-2.0.1.jar"
CP="$CP:$L/io/netty/netty-buffer/4.1.82.Final/netty-buffer-4.1.82.Final.jar"
CP="$CP:$L/io/netty/netty-common/4.1.82.Final/netty-common-4.1.82.Final.jar"
CP="$CP:$L/org/joml/joml/1.10.8/joml-1.10.8.jar"
CP="$CP:$SLASHBLADE_JAR:$SB_JAR:$SC_JAR"
cd "$BASE"
rm -rf classes && mkdir -p classes
JAVAC="${JAVAC:-javac}"
javac_cmd() { "$JAVAC" -proc:none --release 17 -encoding UTF-8 -cp "$CP" -d classes "$@"; }
javac_cmd $(find src -name '*.java') 2> javac.log && ec=0 || ec=$?
cat javac.log
echo "javac exit: $ec"
exit "$ec"
