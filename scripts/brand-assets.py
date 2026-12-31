#!/usr/bin/env python3
"""Draws the brand files from the radar mark ("Das Zeichen" in docs/styleguide.md).

    python3 scripts/brand-assets.py

Writes into src/main/resources/META-INF/resources/:
  favicon.svg, favicon.ico (16, 32, 48),
  apple-touch-icon.png, icon-192.png, icon-512.png  (PIL, from the mark's geometry)
  og-image.png                                       (headless Chrome, for the self-hosted fonts)

The mark is the one in base.html: a ring, a sweep from twelve o'clock to the hand, the hand,
a centre dot and one blip — on the turf green of the header.
"""
import pathlib
import subprocess
import tempfile

from PIL import Image, ImageDraw

ROOT = pathlib.Path(__file__).resolve().parent.parent
OUT = ROOT / "src/main/resources/META-INF/resources"
CHROME = "/Applications/Google Chrome.app/Contents/MacOS/Google Chrome"

TURF = "#1C5530"      # --turf-a (light), the header
TURF_B = "#24653A"    # --turf-b, the second mowing stripe of the stage
CHALK = "#F3F5EE"     # --turf-ink

# viewBox 0 0 24 24, as in base.html
MARK_SVG = (
    '<path d="M12 12 L12 3 A9 9 0 0 1 19.8 7.5 Z" fill="currentColor" fill-opacity=".38"/>'
    '<circle cx="12" cy="12" r="9" fill="none" stroke="currentColor" stroke-width="2"/>'
    '<path d="M12 12 L19.8 7.5" stroke="currentColor" stroke-width="2" stroke-linecap="round"/>'
    '<circle cx="12" cy="12" r="1.6" fill="currentColor"/>'
    '<circle cx="15.6" cy="6.9" r="1.3" fill="currentColor"/>'
)


def hex_rgb(h):
    return tuple(int(h[i:i + 2], 16) for i in (1, 3, 5))


def icon(size, mark_share, stroke=2.0, radius_share=0.0):
    """A square icon: turf ground, the mark centred and `mark_share` of the edge wide.
    Small sizes get a thicker stroke so the ring does not dissolve."""
    ss = 8  # supersampling
    s = size * ss
    img = Image.new("RGBA", (s, s), (0, 0, 0, 0))
    d = ImageDraw.Draw(img)
    r = round(s * radius_share)
    d.rounded_rectangle((0, 0, s - 1, s - 1), radius=r, fill=hex_rgb(TURF))

    unit = s * mark_share / 24          # one viewBox unit in pixels
    ox = oy = (s - 24 * unit) / 2
    P = lambda x, y: (ox + x * unit, oy + y * unit)
    chalk = hex_rgb(CHALK)

    # sweep: twelve o'clock (-90°) to the hand at (19.8, 7.5), i.e. -30°
    sweep = Image.new("RGBA", (s, s), (0, 0, 0, 0))
    ImageDraw.Draw(sweep).pieslice((*P(3, 3), *P(21, 21)), -90, -30, fill=(*chalk, round(.38 * 255)))
    img = Image.alpha_composite(img, sweep)
    d = ImageDraw.Draw(img)

    w = stroke * unit
    cx, cy = P(12, 12)
    ro = 9 * unit + w / 2
    d.ellipse((cx - ro, cy - ro, cx + ro, cy + ro), outline=chalk, width=round(w))
    hx, hy = P(19.8, 7.5)
    d.line((cx, cy, hx, hy), fill=chalk, width=round(w))
    for x, y, rad in ((cx, cy, w / 2), (hx, hy, w / 2), (cx, cy, 1.6 * unit), (*P(15.6, 6.9), 1.3 * unit)):
        d.ellipse((x - rad, y - rad, x + rad, y + rad), fill=chalk)
    return img.resize((size, size), Image.LANCZOS)


def favicon_svg():
    return (
        '<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 32 32">'
        f'<rect width="32" height="32" rx="7" fill="{TURF}"/>'
        f'<g transform="translate(3 3) scale(1.0833)" color="{CHALK}">{MARK_SVG}</g>'
        '</svg>\n'
    )


OG_HTML = """<!DOCTYPE html><html><head><meta charset="utf-8"><style>
@font-face {{ font-family: "Sofia Sans"; src: url("{fonts}/sofia-sans-latin.woff2") format("woff2"); font-weight: 1 1000; }}
@font-face {{ font-family: "Sofia Sans Extra Condensed"; src: url("{fonts}/sofia-sans-extra-condensed-latin.woff2") format("woff2"); font-weight: 1 1000; }}
html, body {{ margin: 0; width: 1200px; height: 630px; overflow: hidden; }}
body {{ color: {chalk}; font-family: "Sofia Sans", sans-serif;
  background: repeating-linear-gradient(90deg, {turf} 0 100px, {turf_b} 100px 200px); }}
.frame {{ position: absolute; inset: 40px; border: 3px solid rgba(243,245,238,.55); }}
.halfway {{ position: absolute; left: 0; right: 0; bottom: 140px; border-top: 3px solid rgba(243,245,238,.55); }}
.lockup {{ position: absolute; left: 110px; top: 150px; display: flex; align-items: center; gap: 44px; }}
svg {{ width: 230px; height: 230px; flex: none; color: {chalk}; }}
h1 {{ margin: 0; font-family: "Sofia Sans Extra Condensed", sans-serif; font-weight: 800;
  font-size: 190px; line-height: .9; letter-spacing: -.01em; }}
p {{ position: absolute; left: 110px; bottom: 90px; margin: 0; font-size: 34px; font-weight: 500; }}
</style></head><body>
<div class="frame"><div class="halfway"></div></div>
<div class="lockup"><svg viewBox="0 0 24 24">{mark}</svg><h1>Rasen-Radar</h1></div>
<p>Ergebnisse, Tabellen und eine KI-Vorschau – 1. und 2. Bundesliga</p>
</body></html>"""


def og_image():
    html = OG_HTML.format(fonts=(OUT / "fonts").as_uri(), chalk=CHALK, turf=TURF, turf_b=TURF_B, mark=MARK_SVG)
    with tempfile.TemporaryDirectory() as tmp:
        page = pathlib.Path(tmp) / "og.html"
        page.write_text(html, encoding="utf-8")
        shot = pathlib.Path(tmp) / "og.png"
        subprocess.run([CHROME, "--headless", "--disable-gpu", "--hide-scrollbars", "--force-device-scale-factor=1",
                        "--window-size=1200,630", "--virtual-time-budget=2000",
                        f"--screenshot={shot}", page.as_uri()], check=True, capture_output=True)
        Image.open(shot).convert("RGB").save(OUT / "og-image.png", optimize=True)


def main():
    (OUT / "favicon.svg").write_text(favicon_svg(), encoding="utf-8")
    # tiny sizes: the mark fills more of the square and the ring is thicker
    small = {16: icon(16, .94, stroke=2.6, radius_share=.18), 32: icon(32, .88, stroke=2.3, radius_share=.2),
             48: icon(48, .84, stroke=2.2, radius_share=.2)}
    small[48].save(OUT / "favicon.ico", sizes=[(16, 16), (32, 32), (48, 48)],
                   append_images=[small[16], small[32]])
    # iOS rounds the corners itself; the manifest icons are full-bleed so they also work maskable
    # (mark inside the 80 % safe circle)
    icon(180, .62).convert("RGB").save(OUT / "apple-touch-icon.png", optimize=True)
    icon(192, .58).convert("RGB").save(OUT / "icon-192.png", optimize=True)
    icon(512, .58).convert("RGB").save(OUT / "icon-512.png", optimize=True)
    og_image()
    print("written to", OUT)


if __name__ == "__main__":
    main()
