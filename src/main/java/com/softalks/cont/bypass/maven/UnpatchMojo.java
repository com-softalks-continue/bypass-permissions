package com.softalks.cont.bypass.maven;

import com.softalks.cont.patches.PatchResult;

import org.apache.maven.plugin.MojoExecutionException;
import org.apache.maven.plugins.annotations.LifecyclePhase;
import org.apache.maven.plugins.annotations.Mojo;

import java.io.IOException;

/** Restores the bundle from the .bak created by the patch goal. */
@Mojo(
        name = "unpatch",
        requiresProject = false,
        requiresDirectInvocation = true,
        threadSafe = true,
        defaultPhase = LifecyclePhase.NONE
)
public class UnpatchMojo extends AbstractBypassMojo {

    @Override
    public void execute() throws MojoExecutionException {
        try {
            PatchResult r = newPatch().unpatch(resolveTarget());
            getLog().info("Result: " + r.status() + " (version " + r.version() + ")");
        } catch (IOException e) {
            throw new MojoExecutionException("I/O failure", e);
        }
    }
}
