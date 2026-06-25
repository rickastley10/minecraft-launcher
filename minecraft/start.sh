#!/bin/bash
# Move into the script's directory
cd "$(dirname "$0")"

# Run Alpha 1.2.3_04 using your Java 8 path and Linux-formatted classpath
/usr/lib/jvm/java-1.8-openjdk/bin/java -Xmx1G \
  -Djava.library.path=natives \
  -noverify \
  -cp "libs/lwjgl.jar:libs/lwjgl_util.jar:libs/CodecJOrbis.jar:libs/CodecWav.jar:libs/SoundSystem.jar:libs/LibraryLWJGLOpenAL.jar:libs/jinput.jar:minecraft.jar" \
  net.minecraft.client.Minecraft "Player"

