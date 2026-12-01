package dev.tocraft.gradle.preprocess.tasks;

import org.gradle.api.DefaultTask;
import org.gradle.api.provider.ListProperty;
import org.gradle.api.tasks.Input;
import org.gradle.api.tasks.TaskAction;

public abstract class PrintPreProcessorProjectsTask extends DefaultTask {
    @Input
    public abstract ListProperty<String> getProjectPaths();

    @TaskAction
    public void printProjects() {
        getProjectPaths().get().forEach(path ->
                System.out.println("[PREPROCESSOR_PROJECT]" + path)
        );
    }
}
