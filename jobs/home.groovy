import javaposse.jobdsl.dsl.DslFactory
import javaposse.jobdsl.dsl.Job
import javaposse.jobdsl.dsl.*

import jenkins.jenkinsjobs.builders.JobBuilder
import jenkins.jenkinsjobs.builders.BuildMonitorViewBuilder

import static jenkins.jenkinsjobs.steps.ShellStep.shellStep
import static jenkins.jenkinsjobs.steps.GradleStep.gradleStep

new JobBuilder("No Steps", "Test constructor without step")
        .build(this)

new JobBuilder("With Step", "Test constructor with one call of withStep")
        .withStep(shellStep("echo 'withStep'"))
        .build(this)

new JobBuilder("With Step 2", "Test constructor with two calls of withStep")
        .withStep(shellStep("echo 'withStep 1'"))
        .withStep(shellStep("echo 'withStep 2'"))
        .build(this)

new JobBuilder("With Steps", "Test constructor with two calls of withStep")
        .withSteps([shellStep("echo 'withSteps 1'"), shellStep("echo 'withSteps 2'")])
        .build(this)

new JobBuilder("With Gradle Step", "Test constructor with one call of withStep<GradleStep>")
        .withStep(gradleStep('check'))
        .build(this)

new BuildMonitorViewBuilder("withStep(s) Jobs", "A view for withStep(s) test jobs",
        ["No Steps", "With Step", "With Step 2", "With Steps"]).build(this)
