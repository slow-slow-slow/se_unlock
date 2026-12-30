# -*- coding: utf-8 -*-
# 生成 alloy_rainbow.png 和 sleep_core.png
import math
import numpy as np
from PIL import Image, ImageDraw, ImageFilter

import os
base = os.path.dirname(os.path.abspath(__file__))
tex = os.path.join(base, "res", "assets", "se_unlock", "textures", "item")

# ---------- 合金彩虹：带金属光泽的彩虹 ----------
S = 512
img = Image.new("RGBA", (S, S), (0, 0, 0, 0))
d = ImageDraw.Draw(img)
colors = ["#FF5252", "#FFA03E", "#FFE14D", "#58C958", "#4DA6FF", "#7A6BFF", "#C44DFF"]
cx, cy = S / 2, S / 2 + 46
BW = 26
R0 = 170
for i, c in enumerate(colors):
    rc = R0 - i * BW - BW / 2
    bbox = (cx - rc, cy - rc, cx + rc, cy + rc)
    d.arc(bbox, 180, 360, fill=c, width=BW)
    for sgn in (-1, 1):
        ex, ey = cx + sgn * rc, cy
        d.ellipse((ex - BW / 2, ey - BW / 2, ex + BW / 2, ey + BW / 2), fill=c)


def cloud(x, y, s, col=(235, 245, 255, 255)):
    d.ellipse((x - 52 * s, y - 14 * s, x + 52 * s, y + 38 * s), fill=col)
    d.ellipse((x - 30 * s, y + 10 * s, x + 30 * s, y + 52 * s), fill=col)
    d.ellipse((x - 84 * s, y + 4 * s, x - 8 * s, y + 40 * s), fill=col)
    d.ellipse((x + 8 * s, y + 4 * s, x + 84 * s, y + 40 * s), fill=col)


cloud(cx - (R0 - 40), cy - 4, 0.8)
cloud(cx + (R0 - 40), cy - 4, 0.8)

# 金属斜向高光
arr = np.asarray(img).astype(np.float32)
yy, xx = np.mgrid[0:S, 0:S]
band = np.clip(1.0 - np.abs((xx + yy) - 420) / 46.0, 0, 1)
mask = (arr[:, :, 3] > 0).astype(np.float32)
for c in range(3):
    arr[:, :, c] = arr[:, :, c] * (1 - 0.42 * band * mask) + 255 * 0.42 * band * mask
img = Image.fromarray(np.clip(arr, 0, 255).astype(np.uint8), "RGBA")
d = ImageDraw.Draw(img)


def sparkle(x, y, r, col=(255, 255, 255, 255)):
    pts = []
    for i in range(8):
        ang = math.pi / 4 * i
        rr = r if i % 2 == 0 else r * 0.32
        pts.append((x + math.cos(ang) * rr, y + math.sin(ang) * rr))
    d.polygon(pts, fill=col)


sparkle(120, 120, 30, (255, 255, 255, 255))
sparkle(392, 110, 24, (255, 244, 180, 255))
sparkle(90, 300, 18, (200, 240, 255, 255))
# 底部一块深灰紫的合金锭
d.polygon([(190, 400), (322, 400), (300, 458), (212, 458)], fill=(74, 68, 92, 255))
d.polygon([(190, 400), (322, 400), (310, 420), (202, 420)], fill=(150, 142, 178, 255))
d.line([(212, 458), (300, 458)], fill=(40, 36, 52, 255), width=6)
img = img.resize((128, 128), Image.LANCZOS)
img.save(tex + r"\alloy_rainbow.png")
print("alloy_rainbow saved")

# ---------- 眠的核心：蓝白猫耳小鲸鱼核心 ----------
S = 512
core = Image.new("RGBA", (S, S), (0, 0, 0, 0))
d = ImageDraw.Draw(core)
cx, cy, R = 256, 285, 150
# 猫耳
for sgn in (-1, 1):
    ex = cx + sgn * 92
    d.polygon([(ex - 46, cy - 118), (ex + 4, cy - 188), (ex + 46, cy - 106)], fill=(226, 242, 255, 255), outline=(44, 78, 140, 255))
    d.polygon([(ex - 24, cy - 118), (ex + 2, cy - 160), (ex + 26, cy - 110)], fill=(255, 178, 206, 255))
# 小鲸鱼尾巴（右下，两片尾鳍）
d.line((cx + 96, cy + 96, cx + 156, cy + 122), fill=(92, 144, 226, 255), width=30)
d.ellipse((cx + 142, cy + 76, cx + 206, cy + 126), fill=(92, 144, 226, 255))
d.ellipse((cx + 142, cy + 114, cx + 206, cy + 164), fill=(92, 144, 226, 255))
# 球体渐变
yy, xx = np.mgrid[0:S, 0:S]
dist = np.sqrt((xx - cx) ** 2 + (yy - cy) ** 2)
rr = np.clip(dist / R, 0, 1)
t = np.clip(1 - rr, 0, 1) ** 0.6
# 从边缘亮冰蓝到中心海蓝
col = np.zeros((S, S, 4), np.float32)
edge = np.array([176, 224, 255])
mid = np.array([72, 118, 214])
for c in range(3):
    col[:, :, c] = edge[c] * (1 - t) + mid[c] * t
# 左上高光
hl = np.clip(1 - np.sqrt((xx - 200) ** 2 + (yy - 216) ** 2) / 90.0, 0, 1) ** 2
for c in range(3):
    col[:, :, c] = np.clip(col[:, :, c] + 120 * hl, 0, 255)
alpha = np.clip((R - dist) * 2.0, 0, 255)
col[:, :, 3] = alpha
sphere = Image.fromarray(col.astype(np.uint8), "RGBA")
core.alpha_composite(sphere)
d = ImageDraw.Draw(core)
# 闭着的眼睛和腮红
for sgn in (-1, 1):
    ex = cx + sgn * 54
    d.arc((ex - 26, cy - 26, ex + 26, cy + 20), 15, 165, fill=(28, 46, 104, 255), width=10)
    d.ellipse((ex - 40 + sgn * 6, cy + 20, ex - 12 + sgn * 6, cy + 44), fill=(255, 168, 196, 210))
# 小嘴
d.arc((cx - 16, cy + 8, cx + 4, cy + 30), 20, 160, fill=(28, 46, 104, 255), width=6)
d.arc((cx - 4, cy + 8, cx + 16, cy + 30), 20, 160, fill=(28, 46, 104, 255), width=6)
# 小星星
for x, y, r in ((110, 140, 16), (404, 200, 12), (386, 94, 20)):
    pts = []
    for i in range(8):
        ang = math.pi / 4 * i
        rr2 = r if i % 2 == 0 else r * 0.3
        pts.append((x + math.cos(ang) * rr2, y + math.sin(ang) * rr2))
    d.polygon(pts, fill=(255, 255, 255, 255))
core = core.resize((128, 128), Image.LANCZOS)
core.save(tex + r"\sleep_core.png")
print("sleep_core saved")
