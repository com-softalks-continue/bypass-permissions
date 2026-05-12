package com.softalks.cont.bypass.maven;

import com.softalks.cont.patches.PatchResult;

import org.apache.maven.plugin.MojoExecutionException;
import org.apache.maven.plugins.annotations.LifecyclePhase;
import org.apache.maven.plugins.annotations.Mojo;

import java.io.IOException;

/** Applies the bypass-permissions patch to the Continue bundle. */
@Mojo(
        name = "patch",
        requiresProject = false,
        requiresDirectInvocation = true,
        threadSafe = true,
        defaultPhase = LifecyclePhase.NONE
)
public class PatchMojo extends AbstractBypassMojo {

    @Override
    public void execute() throws MojoExecutionException {
        try {
            PatchResult r = newPatch().patch(resolveTarget());
            getLog().info("Result: " + r.status() + " (version " + r.version() + ")");
        } catch (IOException e) {
            throw new MojoExecutionException("I/O failure", e);
        }
    }
}
