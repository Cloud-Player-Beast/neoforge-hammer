# libs/ - local Modern Industrialization jar (required for building)

This directory is where Gradle looks for the local Modern Industrialization (MI)
jar (`libs/mi.jar`) that the mod compiles against. **MI 2.5+ is a hard prerequisite**:
the build has no MI-less / core-only mode.

- `libs/*.jar` is ignored by git and must never be committed or redistributed by this
  repository. No third-party mod jar is bundled in this project.
- Supply the jar in either of these ways:
  1. copy your own legally obtained Modern Industrialization 1.21.1 jar (2.5.x) to
     `libs/mi.jar`, or
  2. run Gradle with `-PmiJar=<absolute-or-relative-path-to-MI.jar>`.
- If neither is present, configuration fails with a `GradleException` telling you to
  provide MI 2.5.x at `libs/mi.jar` or via `-PmiJar`.
- The jar is used as `compileOnly` only: it is not put on the runtime classpath and none
  of its classes are packaged into this mod's jar. The published mod declares MI as a
  `required` runtime dependency `[2.5.0,)` in `META-INF/neoforge.mods.toml`.
- The 0.1.1 jar was compiled locally against MI 2.5.12 and was only built and statically
  inspected; it was not run in game. The reference integration target in the modpack is
  MI 2.5.14.
