package com.fffairplay.app.data

object HackEncyclopedia {
    val ALL_HACKS = listOf(
        HackTypeInfo(
            id = "aimbot",
            name = "Aimbot / Auto-Headshot",
            category = HackCategory.AIM,
            severity = "Critical",
            summary = "Automatically locks crosshair onto the enemy's head or chest, often snapping instantly even while moving or jumping.",
            signsToSpot = listOf(
                "Back-to-back 100% headshots at long range with SMGs or ARs",
                "Crosshair snaps unnaturally straight onto enemies behind corners",
                "Kills enemies while spinning or jumping in mid-air"
            ),
            legitVsHack = "Legit drag-headshot players still miss shots, body-shot first, and aim near head height. Aimbot locks with robotic consistency.",
            evidenceTip = "Spectate 20–30s showing enemy kills and crosshair snapping from their POV.",
            garenaReportTag = "Auto-Aim / Aimbot"
        ),
        HackTypeInfo(
            id = "silent_aim",
            name = "Silent Aim",
            category = HackCategory.AIM,
            severity = "Critical",
            summary = "Shots register on the opponent even when the cheater's crosshair is visibly pointing away from the target.",
            signsToSpot = listOf(
                "Bullets hit you while the enemy faces a completely different angle",
                "Zero tracking adjustment during fast lateral strafing"
            ),
            legitVsHack = "High ping causes minor desync in death-cam, whereas Silent Aim repeats consistently across multiple engagements.",
            evidenceTip = "Record spectator view showing crosshair clearly off-target while damage numbers pop.",
            garenaReportTag = "Auto-Aim / Aimbot"
        ),
        HackTypeInfo(
            id = "magic_bullet",
            name = "Magic Bullet",
            category = HackCategory.AIM,
            severity = "Critical",
            summary = "Alters bullet trajectory/hitboxes so shots bend around obstacles or hit inside oversized invisible hitboxes.",
            signsToSpot = listOf(
                "Taking full damage well after stepping behind solid hard cover",
                "Shots near your shadow or far beside your character count as hits"
            ),
            legitVsHack = "Brief peek desync happens once at 150ms+ ping; Magic Bullet lands repeated impossible shots.",
            evidenceTip = "Show both your cover position and spectator angle where line-of-sight is blocked.",
            garenaReportTag = "Magic Bullet / Hitbox Hack"
        ),
        HackTypeInfo(
            id = "no_recoil",
            name = "No Recoil / Zero Spread",
            category = HackCategory.AIM,
            severity = "High",
            summary = "Removes weapon kickback and bullet dispersion so full-auto sprays behave like a laser beam.",
            signsToSpot = listOf(
                "Rapid full-auto MP40/M1014/AK spray at long range with zero bloom",
                "Every single bullet hits the exact same spot"
            ),
            legitVsHack = "Legit players tap-fire or burst-fire at distance; No Recoil sprays continuously without lifting finger.",
            evidenceTip = "Capture a long continuous full-auto spray in spectator mode.",
            garenaReportTag = "No Recoil / Gun Hack"
        ),
        HackTypeInfo(
            id = "esp",
            name = "ESP (Box / Line / Health)",
            category = HackCategory.VISION,
            severity = "High",
            summary = "Draws visual boxes, skeletons, line tracers, distance, and HP bars through walls and smoke.",
            signsToSpot = listOf(
                "Pre-aims or throws exact grenades at silent hiding players with no UAV/sound",
                "Rotates directly toward hidden lone survivors without scanning angles"
            ),
            legitVsHack = "Good players use headphones, UAV, Clu, Moco, and map awareness. ESP tracks silent campers consistently.",
            evidenceTip = "Record spectator mode showing repeated direct pushes to silent hidden enemies.",
            garenaReportTag = "Wallhack / ESP"
        ),
        HackTypeInfo(
            id = "wallhack",
            name = "Wallhack (Shoot Through Walls)",
            category = HackCategory.VISION,
            severity = "Critical",
            summary = "Lets cheaters see or fire directly through solid buildings, rocks, gloo walls, or terrain.",
            signsToSpot = listOf(
                "Shots pass straight through solid concrete walls (not breakable gloo walls)",
                "Player walks/glitches partly inside rocks or walls"
            ),
            legitVsHack = "Remember: standard gloo walls can be broken/damaged by guns like M82B or grenades; solid map buildings cannot.",
            evidenceTip = "Keep the solid building/rock clearly visible between shooter and target.",
            garenaReportTag = "Wallhack / Terrain Glitch"
        ),
        HackTypeInfo(
            id = "antenna",
            name = "Antenna Hack",
            category = HackCategory.VISION,
            severity = "High",
            summary = "Renders tall vertical lines above enemy heads/bodies so they are visible across hills and behind cover.",
            signsToSpot = listOf(
                "Immediately spots prone or crouched enemies hidden in tall grass/behind ridges",
                "Tracks exact vertical position before peeking"
            ),
            legitVsHack = "Similar to ESP—focus on repeated impossible spots across multiple circles.",
            evidenceTip = "Note distance + lack of line-of-sight before the pre-fire.",
            garenaReportTag = "Wallhack / Antenna"
        ),
        HackTypeInfo(
            id = "speed_hack",
            name = "Speed Hack",
            category = HackCategory.MOVEMENT,
            severity = "Critical",
            summary = "Accelerates running, healing, reviving, or reload animations far beyond game character limits.",
            signsToSpot = listOf(
                "Sprinting across open fields faster than Kelly/Joseph/Alok combos combined",
                "Instant medkit/reload/revive faster than any skill allows"
            ),
            legitVsHack = "Check active speed skills (Kelly, Joseph, Alok, Tatsuya) before flagging speed hack.",
            evidenceTip = "Easy to prove on video—record continuous running next to normal teammates.",
            garenaReportTag = "Speed Hack"
        ),
        HackTypeInfo(
            id = "teleport_fly",
            name = "Teleport / Fly Hack",
            category = HackCategory.MOVEMENT,
            severity = "Critical",
            summary = "Manipulates player coordinates to blink across the map, float in mid-air, or shoot down from the sky.",
            signsToSpot = listOf(
                "Character hovers in the air without gliders/launchers",
                "Instantly disappears from one spot and kills you from behind meters away"
            ),
            legitVsHack = "Launch pads and Santino teleport skills have visible animations/mannequins; hacks do not.",
            evidenceTip = "Clearly capture the player floating or blinking on screen.",
            garenaReportTag = "Teleport / Fly Hack"
        ),
        HackTypeInfo(
            id = "fake_lag",
            name = "Fake Lag / Ping Manipulation",
            category = HackCategory.MOVEMENT,
            severity = "High",
            summary = "Artificially pauses or delays outbound packets so the user freezes, moves behind you, and deals instant burst damage.",
            signsToSpot = listOf(
                "Enemy freezes briefly while you dump a clip, then teleports and knocks you instantly",
                "Repeats specifically during close-range 1v1 fights (not during looting)"
            ),
            legitVsHack = "Real bad internet lags all match and hurts the lagging player too; Fake Lag activates tactically on push.",
            evidenceTip = "Show your own green/stable ping bar while the opponent freezes repeatedly in fights.",
            garenaReportTag = "Network / Fake Lag Exploit"
        ),
        HackTypeInfo(
            id = "ghost_hack",
            name = "Ghost Hack / Invisibility",
            category = HackCategory.MOVEMENT,
            severity = "Critical",
            summary = "Attempts to make the cheater invisible or desynced from normal server position checks temporarily.",
            signsToSpot = listOf(
                "Receiving damage with no player model visible anywhere in open sightlines",
                "Weapon gunfire/loot disappears with nobody nearby"
            ),
            legitVsHack = "Always rule out suppressed snipers from far range first.",
            evidenceTip = "Show 360-degree view during spectator/death-cam.",
            garenaReportTag = "Ghost / Invisibility Hack"
        ),
        HackTypeInfo(
            id = "panel_modmenu",
            name = "Mod Menu / Cheat Panel",
            category = HackCategory.CLIENT,
            severity = "Critical",
            summary = "Floating overlay menu installed on mobile or PC emulator that lets cheaters toggle aimbot, ESP, speed, and other hacks mid-match.",
            signsToSpot = listOf(
                "Low-level fresh/guest account suddenly wiping top-rank squads effortlessly",
                "Switches from playing normal to impossible rage-hacking in final round"
            ),
            legitVsHack = "Smurf accounts can still play well—judge by impossible gameplay, not level alone.",
            evidenceTip = "Record the suspect's UID, level, and the sudden switch to blatant aim/vision behavior.",
            garenaReportTag = "Third-Party Cheat Panel / Mod Menu"
        ),
        HackTypeInfo(
            id = "regedit_config",
            name = "Regedit / Config File Tampering",
            category = HackCategory.CLIENT,
            severity = "High",
            summary = "Modified config/script files or 'regedit' tools marketed to force auto-headshots, zero recoil, or altered hit detection.",
            signsToSpot = listOf(
                "Unnaturally sticky vertical lock straight to the head on every gun",
                "Player openly advertises 'panel/regedit/config' in bio or chat"
            ),
            legitVsHack = "Normal phone DPI/sensitivity settings inside Android/game are fine; downloaded config/regedit APKs violate Garena ToS.",
            evidenceTip = "Screenshot bio/chat admissions along with gameplay proof.",
            garenaReportTag = "Modified Client / Config File"
        )
    )

    val BEHAVIOR_SIGNALS = listOf(
        BehaviorSignal("s_hs", "Repeated instant headshots at long range", 28, "aimbot", "Aim"),
        BehaviorSignal("s_offtarget", "Hits landing while crosshair points off-target", 35, "silent_aim", "Aim"),
        BehaviorSignal("s_cover", "Killed completely behind solid building/rock", 35, "wallhack", "Vision"),
        BehaviorSignal("s_preaim", "Pre-aims / grenades silent hidden enemies with no UAV", 22, "esp", "Vision"),
        BehaviorSignal("s_norecoil", "Zero-recoil laser full-auto spray across distance", 18, "no_recoil", "Aim"),
        BehaviorSignal("s_speed", "Runs/heals/reloads visibly faster than game skills", 32, "speed_hack", "Move"),
        BehaviorSignal("s_fly", "Floating mid-air or blinking without skill/launcher", 40, "teleport_fly", "Move"),
        BehaviorSignal("s_fakelag", "Freezes only during fights while your ping is green", 22, "fake_lag", "Net"),
        BehaviorSignal("s_fresh", "Brand-new / low-level account wiping full ranked squad", 15, "panel_modmenu", "Info"),
        BehaviorSignal("s_bio", "Admits using 'panel / regedit / config' in chat or bio", 25, "regedit_config", "Info")
    )

    val GAME_MODES = listOf("BR Ranked", "CS Ranked", "Clash Squad", "Battle Royale", "Lone Wolf", "Custom Room")
    val SERVERS = listOf("India", "Singapore", "Pakistan", "Bangladesh", "Middle East", "Europe", "Other")
}
