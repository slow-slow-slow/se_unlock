# -*- coding: utf-8 -*-
# 把 res/ 和 classes/ 打包成可放进 mods 的 jar。只依赖 Python 标准库。
# 用法：python build.py [输出路径]（默认在脚本旁边生成 se_unlock-1.0.0.jar）
import os, sys, zipfile

base = os.path.dirname(os.path.abspath(__file__))
res = os.path.join(base, "res")
classes = os.path.join(base, "classes")
out = sys.argv[1] if len(sys.argv) > 1 else os.path.join(base, "se_unlock-1.0.0.jar")
if os.path.exists(out):
    os.remove(out)
os.makedirs(os.path.dirname(os.path.abspath(out)), exist_ok=True)
count = 0
with zipfile.ZipFile(out, "w", zipfile.ZIP_DEFLATED) as z:
    for root, arcroot in ((res, "res"), (classes, "classes")):
        if not os.path.isdir(root):
            sys.exit("缺目录：%s（先运行 compile.sh）" % root)
        for dp, dn, fn in os.walk(root):
            dn.sort()
            for f in sorted(fn):
                p = os.path.join(dp, f)
                z.write(p, os.path.relpath(p, root).replace("\\", "/"))
                count += 1
with zipfile.ZipFile(out) as z:
    bad = z.testzip()
if bad is not None:
    sys.exit("打包校验失败：" + bad)
print("jar:", out, "entries:", count, "size:", os.path.getsize(out))
