NO PROB OS — AOSP Base Plan

Version: 0.1beta-close-beta-v4
Date: 2026-12-01
Owner: dantumec
Organization: USERMITE CODEX

1. Base system

- Official clean Android Open Source Project (AOSP).
- Target: Android 17.
- Edition: NO PROB OS Extreme.
- No LineageOS or other third-party ROM base.

2. Development constraints

- Development workflow: smartphone-first.
- No local PC required from the user.
- First target: Android Emulator.
- Future device target: OnePlus 16.
- Device compatibility must be verified before claiming support.

3. Development strategy

1. Establish the official AOSP source baseline.
2. Select a remote Linux build environment.
3. Build an unmodified AOSP emulator image.
4. Boot and test the baseline.
5. Introduce NO PROB OS branding and product configuration.
6. Develop NO PROB System UI and NO PROB Settings.
7. Add ALEGIS components in later milestones.

4. Important technical distinction

A prebuilt emulator image can be used for initial testing. Full platform customization requires matching AOSP source code and a suitable build environment.

5. Initial milestone

AOSP Baseline — not yet completed.

Required results:

- Official AOSP release branch selected.
- Remote build environment selected.
- Baseline emulator image produced.
- Baseline successfully booted and tested.

6. Status

Planning stage. No custom Android image has been built yet.

USERMITE CODEX — USER FIRST.
