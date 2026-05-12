package com.softalks.cont.bypass.maven;

import com.softalks.cont.bypass.BypassPermissionsPatch;
import com.softalks.cont.patches.BundleInfo;
import com.softalks.cont.patches.ContinuePatcher;
import com.softalks.cont.patches.PatchLogger;

import org.apache.maven.plugin.AbstractMojo;
import org.apache.maven.plugin.MojoExecutionException;
import org.apache.maven.plugins.annotations.Parameter;

import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;

/** Shared parameter and helper plumbing for the bypass-permissions plugin. */
abstract class AbstractBypassMojo extends AbstractMojo {

    /** Explicit path to extension.js. If unset, autodetect under ~/.vscode/extensions/. */
    @Parameter(property = "bundle")
    protected String bundle;

    protected Path resolveTarget() throws IOException, MojoExecutionException {
        if (bundle != null && !bundle.isBlank()) {
            return Paths.get(bundle);
        }
        BundleInfo info = ContinuePatcher.autodetect();
        if (info == null) {
            throw new MojoExecutionException(
                    "No extension.js found under ~/.vscode/extensions/. Pass -Dbundle=...");
        }
        return info.bundle();
    }

    protected BypassPermissionsPatch newPatch() {
        PatchLogger log = new PatchLogger() {
            @Override public void info(String msg) { getLog().info(msg); }
            @Override public void warn(String msg) { getLog().warn(msg); }
        };
        return new BypassPermissionsPatch(log);
    }
}
