# libs/ - optional local Modern Industrialization jar

This directory is where Gradle looks for an optional, local Modern Industrialization
jar (`libs/mi.jar`) when compiling the optional MI adapter
(`com.compat.neoforgehammer.compat.mi.MiHammerRecipeSource`).

- `libs/*.jar` is ignored by git and must never be committed or redistributed by this
  repository. No third-party mod jar is bundled in this project.
- Supply the jar in either of these ways:
  1. copy your own legally obtained Modern Industrialization 1.21.1 jar (2.5.x) to
     `libs/mi.jar`, or
  2. run Gradle with `-PmiJar=<absolute-or-relative-path-to-MI.jar>`.
- The jar is used as `compileOnly` only: it is not put on the runtime classpath and none
  of its classes are packaged into this mod's jar.
- Without a local MI jar (or with `-PwithoutMi=true`) the build still succeeds, but the
  optional `compat/mi` adapter is excluded from the jar. That core-only jar loads without
  MI but cannot read MI's `forge_hammer` recipes even when MI is installed; the hammer
  GUI simply shows an empty recipe list.
- The full jar built for 0.1.0 was compiled locally against MI 2.5.12 and was not run in
  game; the reference integration target in the modpack is MI 2.5.14.
