package net.minecraftforge.mcmaven.impl.repo.forge;

import net.minecraftforge.mcmaven.impl.repo.mcpconfig.MinecraftTasks;
import net.minecraftforge.mcmaven.impl.util.*;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class PythonUserdev extends FG2Userdev {
    PythonUserdev(File build, ForgeRepo forge, Artifact name, FGVersion fgVersion) {
        super(build, forge, name, fgVersion, false);
    }

    @Override
    public List<Artifact> getLibraries() {
        List<Artifact> classpath = new ArrayList<>();
        List<Artifact> pre16Deps = StupidHacks.getPre16Deps(getMinecraftVersion());
        for (Artifact pre16Dep : pre16Deps) {
            Artifact artifact = StupidHacks.fixLegacyForgeDeps(pre16Dep);
            if (artifact == null)
                continue;
            if (pre16Dep != artifact)
                classpath.add(artifact);
            else
                classpath.add(pre16Dep);
        }

        return classpath;
    }

    @Override
    public List<File> getClasspath() {
        List<File> classpath = super.getClasspath();
        classpath.add(this.getMCP().getMinecraftTasks().versionFile(MinecraftTasks.MCFile.CLIENT_JAR).execute());
        List<Artifact> pre16Deps = StupidHacks.getPre16Deps(getMinecraftVersion());
        for (Artifact pre16Dep : pre16Deps) {
            Artifact artifact = StupidHacks.fixLegacyForgeDeps(pre16Dep);
            if (artifact == null)
                continue;
            if (pre16Dep != artifact)
                classpath.add(Util.getArtifact(getCache(), artifact, true));
            else
                classpath.add(Util.getArtifact(getCache(), pre16Dep, true));
        }

        return classpath;
    }
}
