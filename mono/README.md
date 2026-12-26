# Mono

A white-on-black icon pack for Android 8.0 and newer, with five matching wallpapers.
It works on the Pixel Launcher through home screen shortcuts, and as a full icon pack in
launchers that support them, such as Nova and Lawnchair.

![The Mono app](preview.png)

## Install

1. Download [`Mono.apk`](Mono.apk) on the phone and open it. Allow installs from that app if Android asks.
2. Open Mono and tap a wallpaper to set it.
3. Add the icons:
   - **Pixel Launcher:** it doesn't accept icon packs, so under **Your apps** tap one app
     or **Add all**, and confirm each icon. To put one exactly where the old icon was, remove the
     old icon first (don't uninstall the app), then hold the new one in the pop-up and drag it there.
     For the rest, use Wallpaper & style › Icons › Minimal.
   - **Nova:** tap **Apply in Nova**, or go to Nova Settings › Look & feel › Icon style › Icon theme.
   - **Lawnchair:** Home settings › General › Icon pack › Mono.

## Build

`./build.sh` writes `build/Mono.apk`. Copy it over `Mono.apk` to publish a new version. It needs Ubuntu; on Windows, run it inside WSL.
The packages to install are listed at the top of the script.

The first build creates `mono.keystore`, which git ignores. Keep a copy: Android only
installs an update over the old version if both were signed with the same key.

| Path | What it does |
|---|---|
| `tools/convert_icons.py` | Turns the Lawnicons SVGs into white-on-black Android icons and writes the app list |
| `tools/make_wallpapers.py` | Draws the wallpapers |
| `app/java` | The app: shows your apps, adds home screen shortcuts, applies the pack in Nova, sets wallpapers |

## Credits

The icon line art and the app list come from
[Lawnicons](https://github.com/LawnchairLauncher/lawnicons), used under the Apache License 2.0
(see `LICENSE-lawnicons.txt`) and recolored to white on black. App logos belong to their owners.
