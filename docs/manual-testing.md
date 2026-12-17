# Spear animation regression checks

Use a local world with a spear and a non-spear item in adjacent hotbar slots. Record the game, Fabric Loader and mod versions. Start with other animation mods disabled.

Run each check in first person and third person. Choose the camera view before starting the stab so that changing perspective cannot affect the result.

| Action | Expected result |
| --- | --- |
| Stab once and keep the spear selected. | The normal stab plays to completion. |
| Switch to the other item while the stab is visible. | The replacement item does not continue the spear movement. |
| Switch away mid-stab, then return to the spear and stab again. | The next stab starts normally without resuming the interrupted motion. |

If a check fails, repeat with the hotbar number keys and the scroll wheel separately. Note which input and camera view reproduce it. Compare with the same steps in an otherwise identical instance without the fix.

In a [bug report](https://github.com/cxebbxd-blip/Spear-Animation-Fix/issues/new), include the versions, replacement item, input, view and number of failures in five attempts. A short clip showing the hotbar helps pinpoint the switch.
